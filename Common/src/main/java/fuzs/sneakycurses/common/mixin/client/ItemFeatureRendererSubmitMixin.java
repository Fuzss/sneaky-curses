package fuzs.sneakycurses.common.mixin.client;

import fuzs.sneakycurses.common.client.renderer.feature.CursedItemSubmit;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * {@link ItemFeatureRenderer.Submit} has no field for our cursed marker, so it is provided here. The value is read from
 * the scoped value bound by a separate mixin on {@link net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState} around the
 * {@link net.minecraft.client.renderer.SubmitNodeCollector#submitItem} call that creates the submit, as
 * {@link net.minecraft.client.renderer.SubmitNodeCollection#submitItem} cannot see the item layer itself.
 */
@Mixin(ItemFeatureRenderer.Submit.class)
abstract class ItemFeatureRendererSubmitMixin implements CursedItemSubmit {
    @Unique
    private boolean sneakycurses$cursed;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void sneakycurses$init(CallbackInfo callbackInfo) {
        this.sneakycurses$cursed = CustomItemFeatureRenderer.CURSED_SUBMIT.orElse(false);
    }

    @Override
    public boolean sneakycurses$isCursed() {
        return this.sneakycurses$cursed;
    }
}
