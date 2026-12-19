package fuzs.sneakycurses.common.client.handler;

import com.google.common.collect.MapMaker;
import fuzs.puzzleslib.common.api.util.v1.CommonHelper;
import fuzs.puzzleslib.common.api.util.v1.ComponentHelper;
import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.config.ServerConfig;
import fuzs.sneakycurses.common.handler.CurseRevealHandler;
import fuzs.sneakycurses.common.init.ModTags;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.EnchantmentNames;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.ListIterator;
import java.util.Map;

public class ItemTooltipHandler {
    private static final Map<Enchantment, Integer> ENCHANTMENT_IDS = new MapMaker().weakKeys()
            .concurrencyLevel(1)
            .makeMap();
    private static final RandomSource RANDOM = RandomSource.create();

    private static int currentScreenSeed;

    public static void onAfterInit(Screen screen, int screenWidth, int screenHeight) {
        setFreshSeed();
    }

    private static void setFreshSeed() {
        currentScreenSeed = RANDOM.nextInt();
    }

    public static void onItemTooltip(ItemStack itemStack, List<Component> lines, Item.TooltipContext tooltipContext, @Nullable Player player, TooltipFlag tooltipFlag) {
        if (tooltipFlag.isCreative() || tooltipContext.registries() == null) {
            return;
        }

        if (!SneakyCurses.CONFIG.getHolder(ServerConfig.class).isAvailable()
                || !SneakyCurses.CONFIG.get(ServerConfig.class).obfuscateCurses) {
            return;
        }

        if (!isAffected(player, itemStack)) {
            return;
        }

        ListIterator<Component> iterator = lines.listIterator();
        while (iterator.hasNext()) {
            if (iterator.next().getContents() instanceof TranslatableContents contents && contents.getKey()
                    .startsWith("enchantment.")) {
                String[] enchantmentKey = contents.getKey().split("\\.");
                Holder<Enchantment> enchantment = null;
                if (enchantmentKey.length >= 3) {
                    HolderLookup.RegistryLookup<Enchantment> enchantments = tooltipContext.registries()
                            .lookupOrThrow(Registries.ENCHANTMENT);
                    Identifier identifier = Identifier.fromNamespaceAndPath(enchantmentKey[1], enchantmentKey[2]);
                    enchantment = enchantments.get(ResourceKey.create(Registries.ENCHANTMENT, identifier)).orElse(null);
                }

                if (enchantment != null && enchantment.is(ModTags.Enchantments.OBFUSCATED_CURSE)) {
                    if (enchantmentKey.length == 3) {
                        int enchantmentId = ENCHANTMENT_IDS.computeIfAbsent(enchantment.value(), $ -> RANDOM.nextInt());
                        initSeed(currentScreenSeed + enchantmentId);
                        Component component = getLoreForWidth(Minecraft.getInstance().font);
                        iterator.set(Component.empty().append(component).withStyle(ChatFormatting.RED));
                    } else {
                        // remove descriptions from the enchantment descriptions mod, this matches their format
                        iterator.remove();
                    }
                }
            }
        }
    }

    private static boolean isAffected(@Nullable Player player, ItemStack itemStack) {
        if (player != null && player.level().isClientSide()) {
            if (itemStack.isEmpty()) {
                return false;
            }

            // show when holding shift in creative mode
            if (player.hasInfiniteMaterials() && CommonHelper.hasShiftDown()
                    && SneakyCurses.CONFIG.get(ServerConfig.class).shiftShows) {
                return false;
            } else if (itemStack.is(Items.ENCHANTED_BOOK) && !SneakyCurses.CONFIG.get(ServerConfig.class).affectBooks) {
                return false;
            }

            // don't show in anvil output slot, since it would reveal curses without actually having to apply the operation
            if (Minecraft.getInstance().gui.screen() instanceof AnvilScreen screen) {
                SlotWidget hoveredSlotWidget = screen.getHoveredSlot();
                Slot hoveredSlot = hoveredSlotWidget != null ? hoveredSlotWidget.slot() : null;
                if (hoveredSlot != null && screen.getMenu().getResultSlot() == hoveredSlot.index
                        && hoveredSlot.getItem() == itemStack) {
                    Slot inputSlot = screen.getMenu().getSlot(0);
                    if (!CurseRevealHandler.allCursesRevealed(inputSlot.getItem())) {
                        return true;
                    }
                }
            }

            return CurseRevealHandler.isAffected(itemStack) && !CurseRevealHandler.allCursesRevealed(itemStack);
        }

        return false;
    }

    private static void initSeed(long seed) {
        RANDOM.setSeed(seed);
        EnchantmentNames.getInstance().initSeed(seed);
    }

    private static Component getLoreForWidth(Font font) {
        double maxWidth = 100.0 + 20.0 * RANDOM.nextGaussian();
        FormattedText formattedText = EnchantmentNames.getInstance().getRandomName(font, (int) maxWidth);
        return ComponentHelper.getAsComponent(formattedText);
    }
}
