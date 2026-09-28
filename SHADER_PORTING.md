# Porting custom core shaders to a new Minecraft version

This guide is for the small, hand-maintained shaders under
`Common/src/main/resources/assets/sneakycurses/shaders/core/`.
Each of these is a copy of a vanilla `minecraft:core/<name>` shader with a few intentional
modifications. When Minecraft updates, the vanilla shader is reformatted and the copy must be
regenerated *without losing the modifications*.

The `glint` shader is the reference example: the mod adds per-vertex color so the enchantment
glint can be tinted (the cursed-red glint).

> **Golden rule:** never port a custom shader by copying the new vanilla file. Port it by
> re-applying the *diff* that the mod adds on top of vanilla. A mod shader that is byte-identical
> to the vanilla shader means the custom feature was silently deleted.

## 1. Locate the vanilla shader and the mod's version

The mod resource path mirrors the vanilla path:

```
<mod>/shaders/core/glint.vsh   ->   assets/minecraft/shaders/core/glint.vsh
```

Extract the vanilla source for the relevant versions from the Fabric Loom cache:

```sh
JAR=~/.gradle/caches/fabric-loom/minecraftMaven/net/minecraft/minecraft-merged-deobf/<version>/minecraft-merged-deobf-<version>.jar

unzip -p "$JAR" assets/minecraft/shaders/core/glint.vsh
unzip -p "$JAR" assets/minecraft/shaders/core/glint.fsh
```

`<version>` is the Minecraft version from `metadata.json` (e.g. `26.2`, `26.3`). If the exact
version is missing, `minecraft-clientonly-deobf` next to it also contains the shader assets.

## 2. Reconstruct the intent from the previous version

Diff the *old mod* shader against the *old vanilla* shader. That delta is the intent that must
survive the port:

```sh
diff <old-mod>/glint.vsh <old-vanilla>/glint.vsh
diff <old-mod>/glint.fsh <old-vanilla>/glint.fsh
```

For `glint` (26.2), the intended delta is:

```diff
+ in vec4 Color;            // vsh
+ out vec4 vertexColor;     // vsh
+ vertexColor = Color;      // vsh
+ in vec4 vertexColor;      // fsh
- vec4 color = texture(Sampler0, texCoord0) * ColorModulator;
+ vec4 color = texture(Sampler0, texCoord0) * vertexColor;
- fragColor = vec4(color.rgb * fade, color.a);
+ fragColor = vec4(color.rgb * fade, color.a) * ColorModulator;
```

This matches the render code, which is the source of truth for *why* the shader exists:

- `ModRenderTypes.GLINT_RENDER_PIPELINE` binds `DefaultVertexFormat.POSITION_TEX_COLOR`, so the
  vertex buffer actually carries a color attribute.
- `CustomItemFeatureRenderer.applyFoilBufferColor` wraps the buffer with
  `ClientAbstractions#getEntityOutlineGenerator`, which forces the COLOR attribute to the
  configured `cursedGlintColor` (later `setColor` calls are ignored).

If you change the intent, update both the shader and this reasoning together.

## 3. Diff vanilla N-1 vs vanilla N to learn the format migration

This tells you the mechanical rewrite that is independent of the mod's intent:

```sh
diff <old-vanilla>/glint.vsh <new-vanilla>/glint.vsh
diff <old-vanilla>/glint.fsh <new-vanilla>/glint.fsh
```

26.2 -> 26.3 migration:

| Concern              | 26.2                                      | 26.3                                                       |
| -------------------- | ----------------------------------------- | ---------------------------------------------------------- |
| GLSL version         | `#version 330` (older files used `150`)   | `#version 330`                                             |
| Separate shader objs | not used                                  | `#extension GL_ARB_separate_shader_objects : require`      |
| Include directive    | `#moj_import <minecraft:...>`             | `#include <minecraft:...>`                                 |
| Attribute/varyings   | implicit locations                        | explicit `layout(location = N)` on every `in`/`out`        |

Confirm the migration held across the whole directory:

```sh
cd <extracted>/assets/minecraft/shaders/core
grep -rl "#version 150" . | wc -l          # expect 0 in 26.3
grep -rl "GL_ARB_separate_shader_objects" . | wc -l
```

## 4. Derive explicit `layout(location = N)` values

Attribute locations follow **the element order of the pipeline's vertex format** (not an
arbitrary choice). Find the format in code:

```java
.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)   // ModRenderTypes
```

Then confirm the mapping with a vanilla shader that uses the same format. For
`POSITION_TEX_COLOR`, see `core/position_tex_color.vsh`:

```
layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec4 Color;
```

Rules for varyings:

- `in`/`out` locations are the linking contract between `.vsh` and `.fsh` and must match exactly.
- Locations must be unique within a stage.
- Append new varyings after the existing ones. Vanilla `glint` already uses `0..2`, so the mod's
  `vertexColor` becomes `layout(location = 3)`.

## 5. Re-apply the intent on top of the new vanilla format

Take the new vanilla file (step 3) and re-apply the delta from step 2, using the locations from
step 4. Keep the vanilla directives and the mod additions together; do not reorder unrelated
lines.

## 6. Verify

```sh
# 1. The result must differ from vanilla by exactly the intended delta:
diff <new-mod>/glint.vsh <new-vanilla>/glint.vsh
diff <new-mod>/glint.fsh <new-vanilla>/glint.fsh

# 2. The intent must still be present (grep for the custom symbols):
grep -n "vertexColor\|in vec4 Color" <new-mod>/glint.vsh <new-mod>/glint.fsh
```

Then build so the platform resource outputs are refreshed:

```sh
./gradlew build
```

Finally, launch the client and confirm the feature visually (cursed items should render with the
`cursedGlintColor`, default red).

## Checklist

- [ ] Extracted the new vanilla `.vsh`/`.fsh` from the Loom cache.
- [ ] Computed the old mod-vs-vanilla diff (= intent to preserve).
- [ ] Computed the old-vanilla-vs-new-vanilla diff (= format migration).
- [ ] Applied explicit `layout(location)` values matching the pipeline's `DefaultVertexFormat`.
- [ ] Re-applied the intent; result is **not** byte-identical to vanilla.
- [ ] `diff` vs vanilla shows only the intended delta.
- [ ] Built and visually verified the feature in-game.
