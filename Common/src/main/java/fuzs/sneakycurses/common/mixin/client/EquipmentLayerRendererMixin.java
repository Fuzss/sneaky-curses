package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.mojang.blaze3d.vertex.PoseStack;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EquipmentLayerRenderer.class)
abstract class EquipmentLayerRendererMixin {
    @Unique
    private boolean sneakycurses$addGlintOverlay;

    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCullGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType renderArmorGlint(Identifier texture, Operation<RenderType> original, @Local(argsOnly = true) ItemStack itemStack) {
        if (CustomItemFeatureRenderer.isItemStackCursed(itemStack)) {
            this.sneakycurses$addGlintOverlay = true;
            return RenderTypes.armorCutoutNoCull(texture);
        } else {
            return original.call(texture);
        }
    }

    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"))
    private void submitArmor(OrderedSubmitNodeCollector instance, Model<?> model, Object state, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int tintedColor, UvMapping uvMapping, int outlineColor, Operation<Void> original, @Local(
            argsOnly = true) ItemStack itemStack, @Local(argsOnly = true) SubmitNodeCollector submitNodeCollector, @Local(
            ordinal = 4) LocalIntRef nextOrder) {
        if (this.sneakycurses$addGlintOverlay) {
            this.sneakycurses$addGlintOverlay = false;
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
            // Make sure this does not append to the same submission bucket as the base model drawn before it.
            // Requires as it's yet another separate depth-EQUAL draw.
            // This is also required for other duplicate submit model calls, but is the most prevalent here.
            int order = nextOrder.get();
            nextOrder.set(order + 1);
            submitNodeCollector.order(order)
                    .submitModel((Model<Object>) model,
                            state,
                            poseStack,
                            ModRenderTypes.armorEntityGlint(),
                            lightCoords,
                            overlayCoords,
                            -1,
                            null,
                            outlineColor);
        } else if (CustomItemFeatureRenderer.isItemStackCursed(itemStack)
                && renderType.pipeline() == RenderPipelines.GLINT) {
            original.call(instance,
                    model,
                    state,
                    poseStack,
                    ModRenderTypes.armorEntityGlint(),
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
