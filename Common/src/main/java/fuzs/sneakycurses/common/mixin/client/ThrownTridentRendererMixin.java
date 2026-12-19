package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import fuzs.puzzleslib.common.api.client.renderer.v2.RenderStateExtraData;
import fuzs.sneakycurses.common.client.handler.TridentGlintHandler;
import fuzs.sneakycurses.common.client.renderer.pipeline.ModRenderPipelines;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownTridentRenderer;
import net.minecraft.client.renderer.entity.state.ThrownTridentRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.Optional;

@Mixin(ThrownTridentRenderer.class)
abstract class ThrownTridentRendererMixin extends EntityRenderer<ThrownTrident, ThrownTridentRenderState> {
    protected ThrownTridentRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }

    @ModifyArg(method = "submit(Lnet/minecraft/client/renderer/entity/state/ThrownTridentRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
               at = @At(value = "INVOKE",
                        target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;III)V"),
               index = 3)
    public RenderType submit$entitySolidGlint(RenderType renderType, @Local(argsOnly = true) ThrownTridentRenderState tridentState) {
        if (RenderStateExtraData.getOrDefault(tridentState, TridentGlintHandler.IS_TRIDENT_CURSED_KEY, Optional.empty())
                .orElse(false) && renderType == RenderTypes.entitySolidGlint(ThrownTridentRenderer.TRIDENT_LOCATION)) {
            return ModRenderPipelines.entitySolidGlintCursed(ThrownTridentRenderer.TRIDENT_LOCATION);
        } else {
            return renderType;
        }
    }
}
