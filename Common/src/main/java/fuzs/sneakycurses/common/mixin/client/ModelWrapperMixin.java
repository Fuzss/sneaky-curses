package fuzs.sneakycurses.common.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import fuzs.sneakycurses.common.services.ClientAbstractions;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.SpecialModelWrapper;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({CuboidItemModelWrapper.class, SpecialModelWrapper.class})
abstract class ModelWrapperMixin {
    /**
     * The item renderer cannot detect that an item stack is cursed, so the flag is attached to the render state here
     * and read back in a spearate mixin on
     * {@link net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState}.
     * <p>
     * The vanilla item render state has no such field on either loader, so it is provided through
     * {@link ClientAbstractions}.
     * <p>
     * The curse state is also appended to the model identity, as the GUI item atlas caches rendered items by that
     * identity. Without this element cursed and non-cursed items sharing the same model would share one cached glint.
     */
    @WrapOperation(method = "update",
                   at = @At(value = "INVOKE",
                            target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;newLayer()Lnet/minecraft/client/renderer/item/ItemStackRenderState$LayerRenderState;"))
    private ItemStackRenderState.LayerRenderState update(ItemStackRenderState output, Operation<ItemStackRenderState.LayerRenderState> original, @Local(
            argsOnly = true) ItemStack item) {
        ItemStackRenderState.LayerRenderState state = original.call(output);
        boolean cursed = CustomItemFeatureRenderer.isItemStackCursed(item);
        ClientAbstractions.INSTANCE.setCursed(state, cursed);
        output.appendModelIdentityElement(
                cursed ? CustomItemFeatureRenderer.CURSED_IDENTITY : CustomItemFeatureRenderer.NOT_CURSED_IDENTITY);
        return state;
    }
}
