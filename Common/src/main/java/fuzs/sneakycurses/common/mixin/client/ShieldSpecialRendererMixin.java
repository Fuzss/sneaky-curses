package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.core.component.DataComponentMap;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ShieldSpecialRenderer.class)
abstract class ShieldSpecialRendererMixin {
    @WrapOperation(method = "submit(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"))
    private void submitEntityGlint(SubmitNodeCollector instance, Model<?> model, Object state, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int tintedColor, UvMapping uvMapping, int outlineColor, Operation<Void> original, @Local(
            argsOnly = true) @Nullable DataComponentMap components) {
        if (components != null && CustomItemFeatureRenderer.isItemStackCursed(components)
                && renderType.pipeline() == RenderPipelines.ENTITY_SOLID_GLINT) {
            RenderType baseRenderType = RenderTypes.entitySolid(((TextureAtlasSprite) uvMapping).atlasLocation());
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    baseRenderType,
                    lightCoords,
                    overlayCoords,
                    tintedColor,
                    uvMapping,
                    outlineColor);
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    ModRenderTypes.entityGlint(),
                    lightCoords,
                    overlayCoords,
                    -1,
                    uvMapping,
                    outlineColor);
        } else {
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    renderType,
                    lightCoords,
                    overlayCoords,
                    tintedColor,
                    uvMapping,
                    outlineColor);
        }
    }

    @WrapOperation(method = "submit(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"))
    private void submitPatternedGlint(OrderedSubmitNodeCollector instance, Model<?> model, Object state, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int tintedColor, UvMapping uvMapping, int outlineColor, Operation<Void> original, @Local(
            argsOnly = true) @Nullable DataComponentMap components) {
        if (components != null && CustomItemFeatureRenderer.isItemStackCursed(components)
                && renderType.pipeline() == RenderPipelines.GLINT) {
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    ModRenderTypes.entityGlint(),
                    lightCoords,
                    overlayCoords,
                    tintedColor,
                    uvMapping,
                    outlineColor);
        } else {
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    renderType,
                    lightCoords,
                    overlayCoords,
                    tintedColor,
                    uvMapping,
                    outlineColor);
        }
    }
}
