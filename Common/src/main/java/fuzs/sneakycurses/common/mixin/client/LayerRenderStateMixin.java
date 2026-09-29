package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.services.ClientAbstractions;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStackRenderState.LayerRenderState.class)
abstract class LayerRenderStateMixin {
    /**
     * {@link net.minecraft.client.renderer.feature.ItemFeatureRenderer.Submit} is created inside
     * {@link net.minecraft.client.renderer.SubmitNodeCollection#submitItem}, which cannot see this layer. The cursed
     * flag is therefore bound to a scoped value for the duration of the call, from where another mixin reads it when
     * constructing the submit.
     */
    @WrapOperation(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILnet/minecraft/client/resources/model/geometry/ItemQuads;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"))
    private void submitItem(SubmitNodeCollector instance, PoseStack poseStack, ItemDisplayContext displayContext, int lightCoords, int overlayCoords, int outlineColor, int[] tintLayers, ItemQuads quads, ItemStackRenderState.FoilType foilType, Operation<Void> original) {
        boolean cursed = ClientAbstractions.INSTANCE.isCursed(this);
        ScopedValue.where(CustomItemFeatureRenderer.CURSED_SUBMIT, cursed)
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
}
