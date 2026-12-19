package fuzs.sneakycurses.common.client.renderer.rendertype;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.*;
import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.client.packs.TransformingPackResources;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public final class ModRenderTypes {
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#ARMOR_CUTOUT_NO_CULL_GLINT
     */
    public static final RenderPipeline CURSED_ARMOR_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.ENTITY_SNIPPET,
                    RenderPipelines.GLINT_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_armor_glint"))
            .withFragmentShader(SneakyCurses.id("core/entity_cursed_glint"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withShaderDefine("NO_OVERLAY")
            .withShaderDefine("PER_FACE_LIGHTING")
            .withCull(false)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#ENTITY_SOLID_GLINT
     */
    public static final RenderPipeline CURSED_ENTITY_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.ENTITY_SNIPPET,
                    RenderPipelines.GLINT_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_entity_glint"))
            .withFragmentShader(SneakyCurses.id("core/entity_cursed_glint"))
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#GLINT
     */
    public static final RenderPipeline CURSED_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withBindGroupLayout(BindGroupLayouts.FOG)
            .withLocation(SneakyCurses.id("pipeline/cursed_glint"))
            .withVertexShader(Identifier.withDefaultNamespace("core/glint"))
            .withFragmentShader(Identifier.withDefaultNamespace("core/glint"))
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withCull(false)
            .withColorTargetState(new ColorTargetState(BlendFunction.GLINT))
            .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#ITEM_CUTOUT_GLINT
     */
    public static final RenderPipeline CURSED_ITEM_CUTOUT_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.ITEM_SNIPPET,
                    RenderPipelines.GLINT_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_item_cutout_glint"))
            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#ITEM_CUTOUT_GLINT_SPECIAL
     */
    public static final RenderPipeline CURSED_ITEM_CUTOUT_GLINT_SPECIAL_PIPELINE = RenderPipeline.builder(
                    RenderPipelines.ITEM_SNIPPET,
                    RenderPipelines.GLINT_SPECIAL_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_item_cutout_glint_special"))
            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withVertexBinding(0, DefaultVertexFormat.ENTITY_GLINT_SPECIAL)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#ITEM_TRANSLUCENT_GLINT
     */
    public static final RenderPipeline CURSED_ITEM_TRANSLUCENT_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.ITEM_SNIPPET,
                    RenderPipelines.GLINT_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_item_translucent_glint"))
            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#ITEM_TRANSLUCENT_GLINT_SPECIAL
     */
    public static final RenderPipeline CURSED_ITEM_TRANSLUCENT_GLINT_SPECIAL_PIPELINE = RenderPipeline.builder(
                    RenderPipelines.ITEM_SNIPPET,
                    RenderPipelines.GLINT_SPECIAL_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_item_translucent_glint_special"))
            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withVertexBinding(0, DefaultVertexFormat.ENTITY_GLINT_SPECIAL)
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#OIT_ITEM_GLINT
     */
    public static final OitPipelineSet CURSED_OIT_ITEM_GLINT = OitPipelineSet.builder(
                    "cursed_item_glint/" + SneakyCurses.MOD_ID,
                    RenderPipeline.builder(RenderPipelines.OIT_ITEM_SNIPPET)
                            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint")))
            .withAccumulateModifier(accumulate -> accumulate.withSnippet(RenderPipelines.GLINT_SNIPPET)
                    .withBindGroupLayout(BindGroupLayouts.GLOBALS)
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER2))
            .build();
    /**
     * @see net.minecraft.client.renderer.RenderPipelines#OIT_ITEM_GLINT_SPECIAL
     */
    public static final OitPipelineSet CURSED_OIT_ITEM_GLINT_SPECIAL = OitPipelineSet.builder(
                    "cursed_item_glint_special/" + SneakyCurses.MOD_ID,
                    RenderPipeline.builder(RenderPipelines.OIT_ITEM_SNIPPET)
                            .withVertexBinding(0, DefaultVertexFormat.ENTITY_GLINT_SPECIAL)
                            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint")))
            .withAccumulateModifier(accumulate -> accumulate.withSnippet(RenderPipelines.GLINT_SPECIAL_SNIPPET)
                    .withBindGroupLayout(BindGroupLayouts.GLOBALS)
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER2))
            .build();
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#ARMOR_CUTOUT_NO_CULL_GLINT
     */
    private static final Function<Identifier, RenderType> CURSED_ARMOR_CUTOUT_NO_CULL_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_armor_cutout_no_cull_glint").toString(),
            RenderSetup.builder(CURSED_ARMOR_GLINT_PIPELINE)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#ENTITY_SOLID_GLINT
     */
    private static final Function<Identifier, RenderType> CURSED_ENTITY_SOLID_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_entity_solid_glint").toString(),
            RenderSetup.builder(CURSED_ENTITY_GLINT_PIPELINE)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#TRIMMED_ARMOR_GLINT
     */
    private static final RenderType CURSED_TRIMMED_ARMOR_GLINT = RenderType.create(SneakyCurses.id(
                    "cursed_trimmed_armor_glint").toString(),
            RenderSetup.builder(CURSED_GLINT_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING)
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .withForcedSolidModelPhase()
                    .createRenderSetup());
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#PATTERNED_SHIELD_GLINT
     */
    private static final RenderType CURSED_PATTERNED_SHIELD_GLINT = RenderType.create(SneakyCurses.id(
                    "cursed_patterned_shield_glint").toString(),
            RenderSetup.builder(CURSED_GLINT_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING)
                    .withForcedSolidModelPhase()
                    .createRenderSetup());
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#ITEM_CUTOUT_GLINT
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_CUTOUT_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_cutout_glint").toString(),
            RenderSetup.builder(CURSED_ITEM_CUTOUT_GLINT_PIPELINE)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#ITEM_CUTOUT_GLINT_SPECIAL
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_CUTOUT_GLINT_SPECIAL = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_cutout_glint_special").toString(),
            RenderSetup.builder(CURSED_ITEM_CUTOUT_GLINT_SPECIAL_PIPELINE)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#ITEM_TRANSLUCENT_GLINT
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_TRANSLUCENT_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_translucent_glint").toString(),
            RenderSetup.builder(CURSED_ITEM_TRANSLUCENT_GLINT_PIPELINE)
                    .setOitPipelines(CURSED_OIT_ITEM_GLINT)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .sortOnUpload()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#ITEM_TRANSLUCENT_GLINT_SPECIAL
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_TRANSLUCENT_GLINT_SPECIAL = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_translucent_glint_special").toString(),
            RenderSetup.builder(CURSED_ITEM_TRANSLUCENT_GLINT_SPECIAL_PIPELINE)
                    .setOitPipelines(CURSED_OIT_ITEM_GLINT_SPECIAL)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .sortOnUpload()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    private static final Set<RenderPipeline> CURSED_ITEM_GLINT_PIPELINES = ImmutableSet.of(CURSED_ARMOR_GLINT_PIPELINE,
            CURSED_ENTITY_GLINT_PIPELINE,
            CURSED_GLINT_PIPELINE,
            CURSED_ITEM_CUTOUT_GLINT_PIPELINE,
            CURSED_ITEM_CUTOUT_GLINT_SPECIAL_PIPELINE,
            CURSED_ITEM_TRANSLUCENT_GLINT_PIPELINE,
            CURSED_ITEM_TRANSLUCENT_GLINT_SPECIAL_PIPELINE);
    private static final Map<RenderType, RenderType> CURSED_ITEM_GLINT_RENDER_TYPES = ImmutableMap.<RenderType, RenderType>builder()
            .put(Sheets.cutoutBlockItemGlintSheet(), itemCutoutGlintCursed(TextureAtlas.LOCATION_BLOCKS))
            .put(Sheets.translucentBlockItemGlintSheet(), itemTranslucentGlintCursed(TextureAtlas.LOCATION_BLOCKS))
            .put(Sheets.cutoutBlockItemGlintSpecialSheet(), itemCutoutGlintSpecialCursed(TextureAtlas.LOCATION_BLOCKS))
            .put(Sheets.translucentBlockItemGlintSpecialSheet(),
                    itemTranslucentGlintSpecialCursed(TextureAtlas.LOCATION_BLOCKS))
            .put(Sheets.cutoutItemGlintSheet(), itemCutoutGlintCursed(TextureAtlas.LOCATION_ITEMS))
            .put(Sheets.translucentItemGlintSheet(), itemTranslucentGlintCursed(TextureAtlas.LOCATION_ITEMS))
            .put(Sheets.cutoutItemGlintSpecialSheet(), itemCutoutGlintSpecialCursed(TextureAtlas.LOCATION_ITEMS))
            .put(Sheets.translucentItemGlintSpecialSheet(),
                    itemTranslucentGlintSpecialCursed(TextureAtlas.LOCATION_ITEMS))
            .build();

    private ModRenderTypes() {
        // NO-OP
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#armorCutoutNoCullGlint(Identifier)
     */
    public static RenderType armorCutoutNoCullCursedGlint(Identifier texture) {
        return CURSED_ARMOR_CUTOUT_NO_CULL_GLINT.apply(texture);
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#entitySolidGlint(Identifier)
     */
    public static RenderType entitySolidGlintCursed(Identifier texture) {
        return CURSED_ENTITY_SOLID_GLINT.apply(texture);
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#trimmedArmorGlint()
     */
    public static RenderType trimmedArmorGlintCursed() {
        return CURSED_TRIMMED_ARMOR_GLINT;
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#patternedShieldGlint()
     */
    public static RenderType patternedShieldGlintCursed() {
        return CURSED_PATTERNED_SHIELD_GLINT;
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemCutoutGlint(Identifier)
     */
    public static RenderType itemCutoutGlintCursed(Identifier atlas) {
        return CURSED_ITEM_CUTOUT_GLINT.apply(atlas);
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemCutoutGlintSpecial(Identifier)
     */
    public static RenderType itemCutoutGlintSpecialCursed(Identifier atlas) {
        return CURSED_ITEM_CUTOUT_GLINT_SPECIAL.apply(atlas);
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemTranslucentGlint(Identifier)
     */
    public static RenderType itemTranslucentGlintCursed(Identifier atlas) {
        return CURSED_ITEM_TRANSLUCENT_GLINT.apply(atlas);
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemTranslucentGlintSpecial(Identifier)
     */
    public static RenderType itemTranslucentGlintSpecialCursed(Identifier atlas) {
        return CURSED_ITEM_TRANSLUCENT_GLINT_SPECIAL.apply(atlas);
    }

    public static RenderType getCursedItemGlintRenderType(RenderType renderType) {
        return CURSED_ITEM_GLINT_RENDER_TYPES.getOrDefault(renderType, renderType);
    }

    public static boolean isCursedGlintPipeline(RenderPipeline pipeline) {
        return CURSED_ITEM_GLINT_PIPELINES.contains(pipeline);
    }

    public static Collection<RenderPipeline> getCursedPipelines() {
        return CURSED_ITEM_GLINT_PIPELINES;
    }
}
