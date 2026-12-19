package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.client.renderer.rendertype.ModRenderTypes;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponentMap;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ShieldSpecialRenderer.class)
abstract class ShieldSpecialRendererMixin {
    @ModifyArg(method = "submit(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V",
               at = @At(value = "INVOKE",
                        target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"),
               index = 3)
    public RenderType submit$entitySolidGlint(RenderType renderType, @Local(argsOnly = true) @Nullable DataComponentMap components, @Local SpriteId base) {
        if (components != null && CustomItemFeatureRenderer.isItemStackCursed(components)
                && renderType.pipeline() == RenderPipelines.ENTITY_SOLID_GLINT) {
            return ModRenderTypes.entitySolidGlintCursed(base.atlasLocation());
        } else {
            return renderType;
        }
    }

    @ModifyArg(method = "submit(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V",
               at = @At(value = "INVOKE",
                        target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"),
               index = 3)
    public RenderType submit$patternedGlint(RenderType renderType, @Local(argsOnly = true) @Nullable DataComponentMap components) {
        if (components != null && CustomItemFeatureRenderer.isItemStackCursed(components)
                && renderType.pipeline() == RenderPipelines.GLINT) {
            return ModRenderTypes.patternedShieldGlintCursed();
        } else {
            return renderType;
        }
    }
}
