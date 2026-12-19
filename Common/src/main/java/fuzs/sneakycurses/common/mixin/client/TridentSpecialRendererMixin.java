package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.pipeline.ModRenderPipelines;
import net.minecraft.client.model.object.projectile.TridentModel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.special.TridentSpecialRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TridentSpecialRenderer.class)
abstract class TridentSpecialRendererMixin {
    @ModifyExpressionValue(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V",
                           at = @At(value = "INVOKE",
                                    target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;entitySolidGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    public RenderType submit$entitySolidGlint(RenderType renderType) {
        return CustomItemFeatureRenderer.CURSED_SUBMIT.orElse(false) ? ModRenderPipelines.entitySolidGlintCursed(TridentModel.TEXTURE) :
                renderType;
    }
}
