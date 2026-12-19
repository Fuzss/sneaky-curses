package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.pipeline.ModRenderPipelines;
import net.minecraft.client.renderer.DynamicGpuData;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RenderType.class)
abstract class RenderTypeMixin {
    @Shadow
    @Final
    private RenderPipeline nonOitPipeline;

    @WrapOperation(method = "writeDynamicTransforms(Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/DynamicGpuData;writeTransform(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"))
    private GpuBufferSlice writeDynamicTransforms$applyCursedGlintColor(DynamicGpuData gpuData, Matrix4f modelView, Matrix4f textureMatrix, Operation<GpuBufferSlice> original) {
        if (ModRenderPipelines.isCursedGlintPipeline(this.nonOitPipeline)) {
            return gpuData.writeTransform(modelView,
                    CustomItemFeatureRenderer.getCursedGlintColor(),
                    new Vector3f(),
                    textureMatrix);
        } else {
            return original.call(gpuData, modelView, textureMatrix);
        }
    }
}
