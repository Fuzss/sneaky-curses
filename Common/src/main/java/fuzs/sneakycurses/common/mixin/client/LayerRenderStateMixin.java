package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.item.CursedLayerRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStackRenderState.LayerRenderState.class)
abstract class LayerRenderStateMixin implements CursedLayerRenderState {
    @Unique
    private boolean sneakycurses$cursed;

    @Override
    public boolean sneakycurses$isCursed() {
        return this.sneakycurses$cursed;
    }

    @Override
    public void sneakycurses$setCursed(boolean cursed) {
        this.sneakycurses$cursed = cursed;
    }

    @Inject(method = "clear", at = @At("TAIL"))
    public void clear$resetCursed(CallbackInfo callbackInfo) {
        this.sneakycurses$cursed = false;
    }

    @WrapOperation(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILnet/minecraft/client/resources/model/geometry/ItemQuads;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"))
    private void submit$submitItem(SubmitNodeCollector instance, PoseStack poseStack, ItemDisplayContext displayContext, int lightCoords, int overlayCoords, int outlineColor, int[] tintLayers, ItemQuads quads, ItemStackRenderState.FoilType foilType, Operation<Void> original) {
        ScopedValue.where(CustomItemFeatureRenderer.CURSED_SUBMIT, this.sneakycurses$isCursed())
                .run(() -> original.call(instance,
                        poseStack,
                        displayContext,
                        lightCoords,
                        overlayCoords,
                        outlineColor,
                        tintLayers,
                        quads,
                        foilType));
    }

    @WrapOperation(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/special/SpecialModelRenderer;submit(Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V"))
    private void submit$submitSpecialModel(SpecialModelRenderer<?> instance, Object argument, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor, Operation<Void> original) {
        ScopedValue.where(CustomItemFeatureRenderer.CURSED_SUBMIT, this.sneakycurses$isCursed())
                .run(() -> original.call(instance,
                        argument,
                        poseStack,
                        submitNodeCollector,
                        lightCoords,
                        overlayCoords,
                        hasFoil,
                        outlineColor));
    }
}
