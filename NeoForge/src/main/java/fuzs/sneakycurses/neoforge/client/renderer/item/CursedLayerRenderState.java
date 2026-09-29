package fuzs.sneakycurses.neoforge.client.renderer.item;

/**
 * @see net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState
 */
public interface CursedLayerRenderState {

    boolean sneakycurses$isCursed();

    void sneakycurses$setCursed(boolean cursed);
}
