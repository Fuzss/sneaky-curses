package fuzs.sneakycurses.neoforge.mixin.client;

import fuzs.sneakycurses.neoforge.client.renderer.item.CursedLayerRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Fabric gets render state data for free from {@code FabricRenderState}, NeoForge does not have an equivalent
 * implemented by default for item layer render states, so the cursed marker is stored in a plain field here.
 */
@Mixin(ItemStackRenderState.LayerRenderState.class)
abstract class CursedLayerRenderStateMixin implements CursedLayerRenderState {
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
    private void clear(CallbackInfo callbackInfo) {
        this.sneakycurses$cursed = false;
    }
}
