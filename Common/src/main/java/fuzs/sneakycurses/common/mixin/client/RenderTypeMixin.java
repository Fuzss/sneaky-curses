package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.renderer.DynamicGpuData;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RenderType.class)
abstract class RenderTypeMixin {
    @WrapOperation(method = "writeDynamicTransforms(Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/DynamicGpuData;writeTransform(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"))
    private GpuBufferSlice writeDynamicTransforms$applyCursedGlintColor(DynamicGpuData gpuData, Matrix4f modelView, Matrix4f textureMatrix, Operation<GpuBufferSlice> original) {
        if (ModRenderTypes.isCursedGlintPipeline(this.pipeline())) {
            return gpuData.writeTransform(modelView,
                    CustomItemFeatureRenderer.getCursedGlintColor(),
                    new Vector3f(),
                    textureMatrix);
        } else {
            return original.call(gpuData, modelView, textureMatrix);
        }
    }

    @Shadow
    public abstract RenderPipeline pipeline();
}
