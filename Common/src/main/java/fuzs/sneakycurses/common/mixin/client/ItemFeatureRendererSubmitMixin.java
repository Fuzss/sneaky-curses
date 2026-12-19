package fuzs.sneakycurses.common.mixin.client;

import fuzs.sneakycurses.common.client.renderer.feature.CursedItemSubmit;
import fuzs.sneakycurses.common.client.renderer.feature.CustomItemFeatureRenderer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFeatureRenderer.Submit.class)
abstract class ItemFeatureRendererSubmitMixin implements CursedItemSubmit {
    @Unique
    private boolean sneakycurses$cursed;

    @Inject(method = "<init>", at = @At("TAIL"))
    public void init(CallbackInfo callbackInfo) {
        this.sneakycurses$cursed = CustomItemFeatureRenderer.CURSED_SUBMIT.orElse(false);
    }

    @Override
    public boolean sneakycurses$isCursed() {
        return this.sneakycurses$cursed;
    }
}
