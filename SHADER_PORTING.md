# Porting custom core shaders to a new Minecraft version

The mod owns two hand-maintained fragment shaders under
`Common/src/main/resources/assets/sneakycurses/shaders/core/`. Each is a copy of a
vanilla `minecraft:core` fragment shader with a small intentional modification. Only
fragment stages are copied; the vertex shaders stay vanilla. When Minecraft updates,
the vanilla shader is reformatted and the copy must be regenerated *without losing the
modifications*.

> **Golden rule:** never port a custom shader by copying the new vanilla file. Port it
> by re-applying the *diff* that the mod adds on top of vanilla. A mod shader that is
> byte-identical to the vanilla shader means the custom feature was silently deleted.

## Current shader copies

- `entity_cursed_glint.fsh` — copy of vanilla `core/entity.fsh`. Backs
  `ModRenderPipelines.CURSED_ARMOR_GLINT_PIPELINE` (mirroring the
  `armor_cutout_no_cull_glint` entity variant) and
  `ModRenderPipelines.CURSED_ENTITY_GLINT_PIPELINE` (mirroring the
  `solid_glint` entity variant), using the vanilla `core/entity` vertex stage.
- `item_cursed_glint.fsh` — copy of vanilla `core/item.fsh`. Backs the two cutout
  `ModRenderPipelines.CURSED_ITEM_*_GLINT_PIPELINE`s (mirroring the vanilla item glint
  pipelines) and the per-stage OIT pipelines `cursedItemTranslucentGlintPipeline` /
  `cursedItemTranslucentGlintSpecialPipeline`, using the vanilla `core/item` vertex stage.
- Separate glint overlays (`CURSED_GLINT_PIPELINE`, used for trimmed armor and
  patterned shields) reuse the vanilla `core/glint` vertex and fragment shaders; only
  the pipeline copy in `ModRenderPipelines` is custom.

## Intent to preserve

Reasoning: vanilla writes a white `ColorModulator` for every render type, so the edits
are visually identical for vanilla. The mod repurposes `ColorModulator` as the
per-draw glint tint, written by `RenderTypeMixin` on `RenderType#writeDynamicTransforms`
for every cursed glint pipeline (`ModRenderPipelines.isCursedGlintPipeline`). The base
layer must **not** be multiplied by `ColorModulator`, otherwise the whole model would be
recolored.

Intent delta vs vanilla (26.3):

```diff
# entity.fsh (entity_cursed_glint.fsh)
-    color *= faceVertexColor * ColorModulator;
+    color *= faceVertexColor;
-    vec4 glintColor = GlintAlpha * texture(GlintSampler, texCoordGlint);
+    vec4 glintColor = GlintAlpha * texture(GlintSampler, texCoordGlint) * ColorModulator;

# item.fsh (item_cursed_glint.fsh)
-    color *= vertexColor * ColorModulator;
+    color *= vertexColor;
-    vec4 glintColor = GlintAlpha * texture(GlintSampler, texCoordGlint);
+    vec4 glintColor = GlintAlpha * texture(GlintSampler, texCoordGlint) * ColorModulator;
```

If you change the intent, update both shaders and this reasoning together.

## Porting method

1. Extract the vanilla source for the previous and new versions from the checkout's
   merged jar (`Common/build/moddev/artifacts/vanilla-<version>-*-merged.jar`):

   ```sh
   JAR=Common/build/moddev/artifacts/vanilla-<version>-*-merged.jar
   unzip -p "$JAR" assets/minecraft/shaders/core/entity.fsh
   unzip -p "$JAR" assets/minecraft/shaders/core/item.fsh
   ```

2. Diff the old mod shader against the old vanilla shader. That delta is the intent
   that must survive the port:

   ```sh
   diff <old-mod>/entity_cursed_glint.fsh <old-vanilla>/entity.fsh
   diff <old-mod>/item_cursed_glint.fsh <old-vanilla>/item.fsh
   ```

3. Diff old vanilla against new vanilla to learn the format migration:

   ```sh
   diff <old-vanilla>/entity.fsh <new-vanilla>/entity.fsh
   diff <old-vanilla>/item.fsh <new-vanilla>/item.fsh
   ```

   26.2 -> 26.3 migration:

   | Concern              | 26.2                                    | 26.3                                                  |
   | -------------------- | --------------------------------------- | ----------------------------------------------------- |
   | GLSL version         | `#version 330` (older files used `150`) | `#version 330`                                        |
   | Separate shader objs | not used                                | `#extension GL_ARB_separate_shader_objects : require` |
   | Include directive    | `#moj_import <minecraft:...>`           | `#include <minecraft:...>`                            |
   | Attribute/varyings   | implicit locations                      | explicit `layout(location = N)` on every `in`/`out`  |

   Confirm the migration held across the whole directory:

   ```sh
   cd <extracted>/assets/minecraft/shaders/core
   grep -rl "#version 150" . | wc -l          # expect 0 in 26.3
   grep -rl "GL_ARB_separate_shader_objects" . | wc -l
   ```

4. Re-derive any `layout(location = N)` for fragment inputs from the paired vanilla
   vertex shader and pipeline vertex format. Locations follow element order, and
   `in`/`out` locations are the linking contract between stages: they must match
   exactly and be unique within a stage. Append new varyings after the existing ones.

5. Re-apply the intent delta on top of the new vanilla file format. Keep the vanilla
   directives and mod additions together; do not reorder unrelated lines.

6. Verify and build:

   ```sh
   # 1. The result must differ from vanilla by exactly the intended delta:
   diff <new-mod>/entity_cursed_glint.fsh <new-vanilla>/entity.fsh
   diff <new-mod>/item_cursed_glint.fsh <new-vanilla>/item.fsh

   # 2. The tint must still be present (grep for the custom symbols):
   grep -n "ColorModulator\|glintColor" \
       <new-mod>/entity_cursed_glint.fsh <new-mod>/item_cursed_glint.fsh
   ```

   Then build with `./gradlew build`, launch the client and confirm cursed items
   render with the configured `cursedGlintColor` (default red).

## Checklist

- [ ] Extracted the new vanilla `.fsh` from the merged jar.
- [ ] Computed the old mod-vs-vanilla diff (= intent to preserve).
- [ ] Computed the old-vanilla-vs-new-vanilla diff (= format migration).
- [ ] Re-derived explicit `layout(location)` values matching the paired vanilla vertex shader and pipeline format.
- [ ] Re-applied the intent; result is **not** byte-identical to vanilla.
- [ ] `diff` vs vanilla shows only the intended delta.
- [ ] Built and visually verified the feature in-game.
