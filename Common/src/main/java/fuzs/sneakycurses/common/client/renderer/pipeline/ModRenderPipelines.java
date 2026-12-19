package fuzs.sneakycurses.common.client.renderer.pipeline;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import fuzs.sneakycurses.common.SneakyCurses;
import fuzs.sneakycurses.common.client.packs.TransformingPackResources;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public final class ModRenderPipelines {
    /**
     * @see net.minecraft.client.renderer.pipeline.RenderPipelines#entity(RenderPipelines.EntityParameters)
     */
    public static final RenderPipeline CURSED_ARMOR_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_armor_glint"))
            .withVertexShader("core/entity")
            .withFragmentShader(SneakyCurses.id("core/entity_cursed_glint"))
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withBindGroupLayout(BindGroupLayouts.FOG)
            .withBindGroupLayout(BindGroupLayouts.LIGHTING)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
            .withVertexBinding(0, DefaultVertexFormat.ENTITY)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withShaderDefine("NO_OVERLAY")
            .withShaderDefine("PER_FACE_LIGHTING")
            .withSnippet(RenderPipelines.GLINT_SNIPPET)
            .withCull(false)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.pipeline.RenderPipelines#entity(RenderPipelines.EntityParameters)
     */
    public static final RenderPipeline CURSED_ENTITY_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_entity_glint"))
            .withVertexShader("core/entity")
            .withFragmentShader(SneakyCurses.id("core/entity_cursed_glint"))
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withBindGroupLayout(BindGroupLayouts.FOG)
            .withBindGroupLayout(BindGroupLayouts.LIGHTING)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
            .withVertexBinding(0, DefaultVertexFormat.ENTITY)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withSnippet(RenderPipelines.GLINT_SNIPPET)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.pipeline.RenderPipelines#GLINT
     */
    public static final RenderPipeline CURSED_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withBindGroupLayout(BindGroupLayouts.FOG)
            .withLocation(SneakyCurses.id("pipeline/cursed_glint"))
            .withVertexShader("core/glint")
            .withFragmentShader("core/glint")
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withCull(false)
            .withColorTargetState(new ColorTargetState(BlendFunction.GLINT))
            .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withDepthStencilState(new DepthStencilState(CompareOp.EQUAL, false))
            .build();
    /**
     * @see net.minecraft.client.renderer.pipeline.RenderPipelines#item(RenderPipelines.ItemParameters)
     */
    public static final RenderPipeline CURSED_ITEM_CUTOUT_GLINT_PIPELINE = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_item_cutout_glint"))
            .withVertexShader("core/item")
            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
            .withBindGroupLayout(BindGroupLayouts.LIGHTING)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
            .withVertexBinding(0, DefaultVertexFormat.ENTITY)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withSnippet(RenderPipelines.GLINT_SNIPPET)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.pipeline.RenderPipelines#item(RenderPipelines.ItemParameters)
     */
    public static final RenderPipeline CURSED_ITEM_CUTOUT_GLINT_SPECIAL_PIPELINE = RenderPipeline.builder(
                    RenderPipelines.MATRICES_FOG_SNIPPET)
            .withLocation(SneakyCurses.id("pipeline/cursed_item_cutout_glint_special"))
            .withVertexShader("core/item")
            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
            .withBindGroupLayout(BindGroupLayouts.LIGHTING)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withSnippet(RenderPipelines.GLINT_SNIPPET)
            .withShaderDefine("GLINT_SPECIAL")
            .withVertexBinding(0, DefaultVertexFormat.ENTITY_GLINT_SPECIAL)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .build();
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#armorCutoutNoCullGlint(Identifier)
     */
    private static final Function<Identifier, RenderType> CURSED_ARMOR_CUTOUT_NO_CULL_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_armor_cutout_no_cull_glint").toString(),
            RenderSetup.nonOitBuilder(CURSED_ARMOR_GLINT_PIPELINE)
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
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#entitySolidGlint(Identifier)
     */
    private static final Function<Identifier, RenderType> CURSED_ENTITY_SOLID_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_entity_solid_glint").toString(),
            RenderSetup.nonOitBuilder(CURSED_ENTITY_GLINT_PIPELINE)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#trimmedArmorGlint()
     */
    private static final RenderType CURSED_TRIMMED_ARMOR_GLINT = RenderType.create(SneakyCurses.id(
                    "cursed_trimmed_armor_glint").toString(),
            RenderSetup.nonOitBuilder(CURSED_GLINT_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING)
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .withForcedSolidModelPhase()
                    .createRenderSetup());
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#patternedShieldGlint()
     */
    private static final RenderType CURSED_PATTERNED_SHIELD_GLINT = RenderType.create(SneakyCurses.id(
                    "cursed_patterned_shield_glint").toString(),
            RenderSetup.nonOitBuilder(CURSED_GLINT_PIPELINE)
                    .withTexture("Sampler0", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING)
                    .withForcedSolidModelPhase()
                    .createRenderSetup());
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemCutoutGlint(Identifier)
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_CUTOUT_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_cutout_glint").toString(),
            RenderSetup.nonOitBuilder(CURSED_ITEM_CUTOUT_GLINT_PIPELINE)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemCutoutGlintSpecial(Identifier)
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_CUTOUT_GLINT_SPECIAL = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_cutout_glint_special").toString(),
            RenderSetup.nonOitBuilder(CURSED_ITEM_CUTOUT_GLINT_SPECIAL_PIPELINE)
                    .withTexture("Sampler0", texture)
                    .withTexture("GlintSampler", TransformingPackResources.ENCHANTED_GLINT_ITEM)
                    .setTextureTransform(TextureTransform.GLINT_TEXTURING)
                    .useLightmap()
                    .useOverlay()
                    .affectsCrumbling()
                    .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                    .createRenderSetup()));
    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemTranslucentGlint(Identifier)
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_TRANSLUCENT_GLINT = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_translucent_glint").toString(),
            RenderSetup.builder(ModRenderPipelines::cursedItemTranslucentGlintPipeline)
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
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemTranslucentGlintSpecial(Identifier)
     */
    private static final Function<Identifier, RenderType> CURSED_ITEM_TRANSLUCENT_GLINT_SPECIAL = Util.memoize(texture -> RenderType.create(
            SneakyCurses.id("cursed_item_translucent_glint_special").toString(),
            RenderSetup.builder(ModRenderPipelines::cursedItemTranslucentGlintSpecialPipeline)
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
            cursedItemTranslucentGlintPipeline(null),
            cursedItemTranslucentGlintSpecialPipeline(null));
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

    private ModRenderPipelines() {
        // NO-OP
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemTranslucentGlint(Identifier)
     */
    public static RenderPipeline cursedItemTranslucentGlintPipeline(@Nullable OitStage stage) {
        return RenderPipelines.dynamicPipeline(stage,
                SneakyCurses.id("cursed_item_translucent_glint").toString(),
                (@Nullable OitStage oitStage) -> {
                    RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
                            .withVertexShader("core/item")
                            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
                            .withBindGroupLayout(BindGroupLayouts.LIGHTING)
                            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                            .withVertexBinding(0, DefaultVertexFormat.ENTITY)
                            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
                            .withPrimitiveTopology(PrimitiveTopology.QUADS)
                            .withSnippet(RenderPipelines.GLINT_SNIPPET);
                    return RenderPipelines.finishDynamicPipeline(builder,
                            "cursed_item_translucent_glint",
                            true,
                            oitStage,
                            (RenderPipeline.Builder nonOitBuilder) -> nonOitBuilder.withColorTargetState(
                                            new ColorTargetState(BlendFunction.TRANSLUCENT))
                                    .withDepthStencilState(DepthStencilState.DEFAULT),
                            null,
                            null,
                            (RenderPipeline.Builder colorOutputBuilder) -> colorOutputBuilder.withBindGroupLayout(
                                            BindGroupLayouts.SAMPLER1)
                                    .withBindGroupLayout(BindGroupLayouts.SAMPLER2),
                            SneakyCurses.MOD_ID);
                });
    }

    /**
     * @see net.minecraft.client.renderer.rendertype.RenderTypes#itemTranslucentGlintSpecial(Identifier)
     */
    public static RenderPipeline cursedItemTranslucentGlintSpecialPipeline(@Nullable OitStage stage) {
        return RenderPipelines.dynamicPipeline(stage,
                SneakyCurses.id("cursed_item_translucent_glint_special").toString(),
                (@Nullable OitStage oitStage) -> {
                    RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
                            .withVertexShader("core/item")
                            .withFragmentShader(SneakyCurses.id("core/item_cursed_glint"))
                            .withBindGroupLayout(BindGroupLayouts.LIGHTING)
                            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
                            .withSnippet(RenderPipelines.GLINT_SNIPPET)
                            .withShaderDefine("GLINT_SPECIAL")
                            .withVertexBinding(0, DefaultVertexFormat.ENTITY_GLINT_SPECIAL)
                            .withPrimitiveTopology(PrimitiveTopology.QUADS);
                    return RenderPipelines.finishDynamicPipeline(builder,
                            "cursed_item_translucent_glint_special",
                            true,
                            oitStage,
                            (RenderPipeline.Builder nonOitBuilder) -> nonOitBuilder.withColorTargetState(
                                            new ColorTargetState(BlendFunction.TRANSLUCENT))
                                    .withDepthStencilState(DepthStencilState.DEFAULT),
                            null,
                            null,
                            (RenderPipeline.Builder colorOutputBuilder) -> colorOutputBuilder.withBindGroupLayout(
                                            BindGroupLayouts.SAMPLER1)
                                    .withBindGroupLayout(BindGroupLayouts.SAMPLER2),
                            SneakyCurses.MOD_ID);
                });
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
}
