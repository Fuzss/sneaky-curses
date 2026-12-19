package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.pipeline.ModRenderPipelines;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EquipmentLayerRenderer.class)
abstract class EquipmentLayerRendererMixin {
    @ModifyExpressionValue(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)I",
                           at = @At(value = "INVOKE",
                                    target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCullGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    public RenderType renderLayers$renderArmorGlint(RenderType renderType, @Local(argsOnly = true) ItemStack itemStack, @Local(
            ordinal = 1) Identifier texture) {
        return CustomItemFeatureRenderer.isItemStackCursed(itemStack) ?
                ModRenderPipelines.armorCutoutNoCullCursedGlint(texture) : renderType;
    }

    @ModifyArg(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)I",
               at = @At(value = "INVOKE",
                        target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"),
               index = 3)
    public RenderType renderLayers$submitArmor(RenderType renderType, @Local(argsOnly = true) ItemStack itemStack) {
        if (CustomItemFeatureRenderer.isItemStackCursed(itemStack) && renderType == RenderTypes.trimmedArmorGlint()) {
            return ModRenderPipelines.trimmedArmorGlintCursed();
        } else {
            return renderType;
        }
    }
}
