package fuzs.sneakycurses.neoforge.services;

import com.mojang.blaze3d.vertex.VertexConsumer;
import fuzs.sneakycurses.common.services.ClientAbstractions;
import fuzs.sneakycurses.neoforge.client.renderer.item.CursedLayerRenderState;
import net.neoforged.neoforge.client.model.pipeline.VertexConsumerWrapper;

public final class NeoForgeClientAbstractions implements ClientAbstractions {
    /**
     * Copied from {@code OutlineBufferSource.EntityOutlineGenerator} on Minecraft 26.1.
     */
    @Override
    public VertexConsumer getEntityOutlineGenerator(VertexConsumer vertexConsumer, int color) {
        return new VertexConsumerWrapper(vertexConsumer) {
            @Override
            public VertexConsumer addVertex(float x, float y, float z) {
                this.parent.addVertex(x, y, z).setColor(color);
                return this;
            }

            @Override
            public VertexConsumer setColor(int color) {
                return this;
            }

            @Override
            public VertexConsumer setColor(int r, int g, int b, int a) {
                return this;
            }
        };
    }

    @Override
    public boolean isCursed(Object renderState) {
        return ((CursedLayerRenderState) renderState).sneakycurses$isCursed();
    }

    @Override
    public void setCursed(Object renderState, boolean cursed) {
        ((CursedLayerRenderState) renderState).sneakycurses$setCursed(cursed);
    }
}
