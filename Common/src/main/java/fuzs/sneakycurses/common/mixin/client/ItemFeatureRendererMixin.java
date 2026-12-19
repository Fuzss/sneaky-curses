package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.pipeline.ModRenderPipelines;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemFeatureRenderer.class)
abstract class ItemFeatureRendererMixin extends RenderTypeFeatureRenderer<ItemFeatureRenderer.Submit> {
    @ModifyExpressionValue(method = "prepareMainSubmit",
                           at = @At(value = "INVOKE",
                                    target = "Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;itemGlintRenderType()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType prepareMainSubmit$itemGlintRenderType(RenderType renderType, @Local(
            argsOnly = true) ItemFeatureRenderer.Submit submit) {
        return CustomItemFeatureRenderer.isCursed(submit) ? ModRenderPipelines.getCursedItemGlintRenderType(renderType)
                : renderType;
    }

    @ModifyExpressionValue(method = "prepareMainSubmit",
                           at = @At(value = "INVOKE",
                                    target = "Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;itemGlintSpecialRenderType()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType prepareMainSubmit$itemGlintSpecialRenderType(RenderType renderType, @Local(
            argsOnly = true) ItemFeatureRenderer.Submit submit) {
        return CustomItemFeatureRenderer.isCursed(submit) ? ModRenderPipelines.getCursedItemGlintRenderType(renderType)
                : renderType;
    }
}
