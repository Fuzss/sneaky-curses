package fuzs.sneakycurses.common.client.renderer.rendertype;

import com.google.common.collect.ImmutableMap;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.*;
import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.client.packs.TransformingPackResources;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.rendertype.*;

import java.util.Map;

/**
 * Our render pipeline uses a custom glint shader that respects the color parameters passed to a vertex consumer.
 * <p>
 * The render types use a dynamically generated copy of the glint textures that is converted to grayscale and brightened
 * to support dying via a custom vertex consumer implementation at
 * {@link fuzs.sneakycurses.common.services.ClientAbstractions#getEntityOutlineGenerator(VertexConsumer, int)}.
 * <p>
 * On Minecraft 26.3 base layers are drawn together with the glint in a single pass. We draw the base without a glint
 * instead and append a separate glint overlay that respects the color parameters of the vertex consumer.
 */
public final class ModRenderTypes {
    /**
     * @see RenderPipelines#GLINT
     */
    public static final RenderPipeline GLINT_RENDER_PIPELINE = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withBindGroupLayout(BindGroupLayouts.FOG)
            .withLocation(SneakyCurses.id("pipeline/glint"))
            .withVertexShader(SneakyCurses.id("core/glint"))
            .withFragmentShader(SneakyCurses.id("core/glint"))
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withCull(false)
            .withColorTargetState(new ColorTargetState(BlendFunction.GLINT))
            .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
            .build();
    /**
     * We use the item glint texture as it looks much better.
     *
     * @see RenderTypes#ARMOR_ENTITY_GLINT
     */
    private static final RenderType ARMOR_ENTITY_GLINT = RenderType.create(SneakyCurses.id("armor_entity_glint")
                    .toString(),
            RenderSetup.builder(GLINT_RENDER_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING)
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .withForcedSolidModelPhase()
                    .createRenderSetup());
    /**
     * @see RenderTypes#GLINT_TRANSLUCENT
     */
    private static final RenderType GLINT_TRANSLUCENT = RenderType.create(SneakyCurses.id("glint_translucent")
                    .toString(),
            RenderSetup.builder(GLINT_RENDER_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .createRenderSetup());
    /**
     * @see RenderTypes#GLINT
     */
    private static final RenderType GLINT = RenderType.create(SneakyCurses.id("glint").toString(),
            RenderSetup.builder(GLINT_RENDER_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .createRenderSetup());
    /**
     * @see RenderTypes#ENTITY_GLINT
     */
    private static final RenderType ENTITY_GLINT = RenderType.create(SneakyCurses.id("entity_glint").toString(),
            RenderSetup.builder(GLINT_RENDER_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING)
                    .withForcedSolidModelPhase()
                    .createRenderSetup());
    public static final Map<RenderType, RenderType> GLINT_RENDER_TYPES = ImmutableMap.<RenderType, RenderType>builder()
            .put(Sheets.cutoutBlockItemGlintSheet(), glint())
            .put(Sheets.translucentBlockItemGlintSheet(), glintTranslucent())
            .put(Sheets.cutoutBlockItemGlintSpecialSheet(), glint())
            .put(Sheets.translucentBlockItemGlintSpecialSheet(), glintTranslucent())
            .put(Sheets.cutoutItemGlintSheet(), glint())
            .put(Sheets.translucentItemGlintSheet(), glintTranslucent())
            .put(Sheets.cutoutItemGlintSpecialSheet(), glint())
            .put(Sheets.translucentItemGlintSpecialSheet(), glintTranslucent())
            .put(RenderTypes.trimmedArmorGlint(), armorEntityGlint())
            .put(RenderTypes.patternedShieldGlint(), entityGlint())
            .build();

    private ModRenderTypes() {
        // NO-OP
    }

    public static RenderType armorEntityGlint() {
        return ARMOR_ENTITY_GLINT;
    }

    public static RenderType glintTranslucent() {
        return GLINT_TRANSLUCENT;
    }

    public static RenderType glint() {
        return GLINT;
    }

    public static RenderType entityGlint() {
        return ENTITY_GLINT;
    }
}
