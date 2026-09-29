package fuzs.sneakycurses.common.client.renderer.feature;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.config.ClientConfig;
import fuzs.sneakycurses.common.config.ServerConfig;
import fuzs.sneakycurses.common.handler.CurseRevealHandler;
import fuzs.sneakycurses.common.services.ClientAbstractions;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class CustomItemFeatureRenderer {
    /**
     * {@link ItemFeatureRenderer.Submit} carries no cursed marker, and it is created inside
     * {@link net.minecraft.client.renderer.SubmitNodeCollection#submitItem}, which has no access to the item layer the
     * flag is stored on. The flag is therefore bound to this scoped value in a separate mixin on
     * {@link net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState#submit(PoseStack,
     * SubmitNodeCollector, int, int, int)}, from where a mixin on {@link ItemFeatureRenderer.Submit} picks it up when
     * the submit is constructed.
     */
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
     * @see ItemStack#hasFoil()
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

    /**
     * Copied from {@code OutlineBufferSource.EntityOutlineGenerator} on Minecraft 26.1.
     */
    public static VertexConsumer applyFoilBufferColor(VertexConsumer vertexConsumer) {
        return ClientAbstractions.INSTANCE.getEntityOutlineGenerator(vertexConsumer,
                ARGB.opaque(SneakyCurses.CONFIG.get(ClientConfig.class).cursedGlintColor.getTextureDiffuseColor()));
    }
}
