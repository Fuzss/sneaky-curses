package fuzs.sneakycurses.common.services;

import com.mojang.blaze3d.vertex.VertexConsumer;
import fuzs.puzzleslib.common.api.core.v1.ServiceProviderHelper;

public interface ClientAbstractions {
    ClientAbstractions INSTANCE = ServiceProviderHelper.load(ClientAbstractions.class);

    VertexConsumer getEntityOutlineGenerator(VertexConsumer vertexConsumer, int color);

    /**
     * Reads the cursed marker from an {@code ItemStackRenderState.LayerRenderState}.
     *
     * @param renderState the layer render state
     * @return is the item stack this layer belongs to cursed
     */
    boolean isCursed(Object renderState);

    /**
     * Marks an {@code ItemStackRenderState.LayerRenderState} as cursed.
     *
     * @param renderState the layer render state
     * @param cursed      is the item stack this layer belongs to cursed
     */
    void setCursed(Object renderState, boolean cursed);
}
