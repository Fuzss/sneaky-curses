package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import fuzs.puzzleslib.common.api.client.renderer.v2.RenderStateExtraData;
import fuzs.sneakycurses.common.client.handler.TridentGlintHandler;
import fuzs.sneakycurses.common.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownTridentRenderer;
import net.minecraft.client.renderer.entity.state.ThrownTridentRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(ThrownTridentRenderer.class)
abstract class ThrownTridentRendererMixin extends EntityRenderer<ThrownTrident, ThrownTridentRenderState> {

    protected ThrownTridentRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }

    @WrapOperation(method = "submit(Lnet/minecraft/client/renderer/entity/state/ThrownTridentRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;III)V"))
    private void submit(SubmitNodeCollector instance, Model<?> model, Object state, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int outlineColor, Operation<Void> original, @Local(
            argsOnly = true) ThrownTridentRenderState tridentState) {
        if (RenderStateExtraData.getOrDefault(tridentState, TridentGlintHandler.IS_TRIDENT_CURSED_KEY, Optional.empty())
                .orElse(false) && renderType.pipeline() == RenderPipelines.ENTITY_SOLID_GLINT) {
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    RenderTypes.entitySolid(ThrownTridentRenderer.TRIDENT_LOCATION),
                    lightCoords,
                    overlayCoords,
                    outlineColor);
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    ModRenderTypes.entityGlint(),
                    lightCoords,
                    overlayCoords,
                    outlineColor);
        } else {
            original.call(instance, model, state, poseStack, renderType, lightCoords, overlayCoords, outlineColor);
        }
    }
}
