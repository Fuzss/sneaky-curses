package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.SheetedDecalTextureGenerator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFeatureRenderer.class)
abstract class ItemFeatureRendererMixin extends RenderTypeFeatureRenderer<ItemFeatureRenderer.Submit> {
    @Shadow
    @Final
    private QuadInstance quadInstance;

    @WrapOperation(method = "prepareMainSubmit",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer$Submit;foilType()Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;"))
    private ItemStackRenderState.FoilType prepareMainSubmit(ItemFeatureRenderer.Submit submit, Operation<ItemStackRenderState.FoilType> original) {
        ItemStackRenderState.FoilType foilType = original.call(submit);
        return CustomItemFeatureRenderer.isCursed(submit) ? ItemStackRenderState.FoilType.NONE : foilType;
    }

    @Inject(method = "prepareMainSubmit", at = @At("TAIL"))
    private void prepareMainSubmit(ItemFeatureRenderer.Submit submit, CallbackInfo callbackInfo) {
        if (!CustomItemFeatureRenderer.isCursed(submit)) {
            return;
        }

        boolean special = submit.foilType() == ItemStackRenderState.FoilType.SPECIAL;
        PoseStack.Pose foilDecalPose = special ? computeFoilDecalPose(submit.displayContext(), submit.pose()) : null;
        for (BakedQuad quad : submit.quads()) {
            RenderType renderType = ModRenderTypes.GLINT_RENDER_TYPES.getOrDefault(quad.materialInfo()
                    .itemGlintRenderType(), ModRenderTypes.glint());
            VertexConsumer buffer = CustomItemFeatureRenderer.applyFoilBufferColor(this.getVertexBuilder(renderType));
            if (foilDecalPose != null) {
                buffer = new SheetedDecalTextureGenerator(buffer, foilDecalPose, 0.0078125F);
            }

            buffer.putBakedQuad(submit.pose(), quad, this.quadInstance);
        }
    }

    @Shadow
    private static PoseStack.Pose computeFoilDecalPose(ItemDisplayContext type, PoseStack.Pose pose) {
        throw new UnsupportedOperationException();
    }
}
