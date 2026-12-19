package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.item.CursedLayerRenderState;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CuboidItemModelWrapper.class)
abstract class CuboidItemModelWrapperMixin {
    @ModifyExpressionValue(method = "update",
                           at = @At(value = "INVOKE",
                                    target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;newLayer()Lnet/minecraft/client/renderer/item/ItemStackRenderState$LayerRenderState;"))
    public ItemStackRenderState.LayerRenderState update$markCursed(ItemStackRenderState.LayerRenderState state, @Local(
            argsOnly = true) ItemStackRenderState output, @Local(argsOnly = true) ItemStack item) {
        boolean cursed = CustomItemFeatureRenderer.isItemStackCursed(item);
        ((CursedLayerRenderState) state).sneakycurses$setCursed(cursed);
        output.appendModelIdentityElement(
                cursed ? CustomItemFeatureRenderer.CURSED_IDENTITY : CustomItemFeatureRenderer.NOT_CURSED_IDENTITY);
        return state;
    }
}
