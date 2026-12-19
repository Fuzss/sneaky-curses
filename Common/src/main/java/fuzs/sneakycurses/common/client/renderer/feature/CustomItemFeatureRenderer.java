package fuzs.sneakycurses.common.client.renderer.feature;

import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.config.ClientConfig;
import fuzs.sneakycurses.common.config.ServerConfig;
import fuzs.sneakycurses.common.handler.CurseRevealHandler;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.joml.Vector4f;

public class CustomItemFeatureRenderer {
    public static final ScopedValue<Boolean> CURSED_SUBMIT = ScopedValue.newInstance();
    public static final String CURSED_IDENTITY = SneakyCurses.id("cursed").toString();
    public static final String NOT_CURSED_IDENTITY = SneakyCurses.id("not_cursed").toString();

    public static boolean isCursed(ItemFeatureRenderer.Submit submit) {
        return ((CursedItemSubmit) (Object) submit).sneakycurses$isCursed();
    }

    public static boolean isItemStackCursed(DataComponentMap components) {
        if (!hasItemStackFoil(components)) {
            return false;
        } else if (!SneakyCurses.CONFIG.getHolder(ServerConfig.class).isAvailable() || !SneakyCurses.CONFIG.get(
                ServerConfig.class).cursedItemGlint) {
            return false;
        } else {
            return CurseRevealHandler.isItemStackCursed(components, true);
        }
    }

    /**
     * @see net.minecraft.world.item.ItemStack#hasFoil()
     */
    public static boolean hasItemStackFoil(DataComponentMap components) {
        return components.getOrDefault(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, Boolean.FALSE)
                || !components.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY).isEmpty();
    }

    public static boolean isItemStackCursed(ItemStack itemStack) {
        if (itemStack.isEmpty() || !itemStack.hasFoil()) {
            return false;
        } else if (!SneakyCurses.CONFIG.getHolder(ServerConfig.class).isAvailable() || !SneakyCurses.CONFIG.get(
                ServerConfig.class).cursedItemGlint) {
            return false;
        } else {
            return CurseRevealHandler.isItemStackCursed(itemStack, true);
        }
    }

    public static Vector4f getCursedGlintColor() {
        int tintColor = CommonColors.TEXTURE_TINT_COLORS.pick(SneakyCurses.CONFIG.get(ClientConfig.class).cursedGlintColor);
        return ARGB.vector4fFromARGB32(ARGB.opaque(tintColor));
    }
}
