package fuzs.sneakycurses.fabric.services;

import com.mojang.blaze3d.vertex.VertexConsumer;
import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.services.ClientAbstractions;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;

public final class FabricClientAbstractions implements ClientAbstractions {
    private static final RenderStateDataKey<Boolean> CURSED_KEY = RenderStateDataKey.create(SneakyCurses.id("cursed")::toString);

    /**
     * Copied from {@code OutlineBufferSource.EntityOutlineGenerator} on Minecraft 26.1.
     */
    @Override
    public VertexConsumer getEntityOutlineGenerator(VertexConsumer vertexConsumer, int color) {
        return new VertexConsumer() {
            @Override
            public VertexConsumer addVertex(float x, float y, float z) {
                vertexConsumer.addVertex(x, y, z).setColor(color);
                return this;
            }

            @Override
            public VertexConsumer setColor(int r, int g, int b, int a) {
                return this;
            }

            @Override
            public VertexConsumer setColor(int color) {
                return this;
            }

            @Override
            public VertexConsumer setUv(float u, float v) {
                vertexConsumer.setUv(u, v);
                return this;
            }

            @Override
            public VertexConsumer setUv1(int u, int v) {
                vertexConsumer.setUv1(u, v);
                return this;
            }

            @Override
            public VertexConsumer setUv2(int u, int v) {
                vertexConsumer.setUv2(u, v);
                return this;
            }

            @Override
            public VertexConsumer setUv3(float u, float v) {
                vertexConsumer.setUv3(u, v);
                return this;
            }

            @Override
            public VertexConsumer setNormal(float x, float y, float z) {
                vertexConsumer.setNormal(x, y, z);
                return this;
            }

            @Override
            public VertexConsumer setLineWidth(float width) {
                vertexConsumer.setLineWidth(width);
                return this;
            }
        };
    }

    @Override
    public boolean isCursed(Object renderState) {
        return ((FabricRenderState) renderState).getDataOrDefault(CURSED_KEY, false);
    }

    @Override
    public void setCursed(Object renderState, boolean cursed) {
        ((FabricRenderState) renderState).setData(CURSED_KEY, cursed);
    }
}
