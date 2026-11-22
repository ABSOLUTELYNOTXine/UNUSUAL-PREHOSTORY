# UP3 entity-model UV mapping rules

## Scope

This document records the exact UV rectangle calculation used by vanilla Minecraft 1.20.1 `ModelPart.Cube` for `CubeListBuilder` cuboids. It is the reference for auditing the Forge 1.20.1 models and for comparing them with the UP2 2.0.0 donor.

It does **not** claim that every cuboid in a model is assigned to the semantically correct region of its texture atlas. The formula calculates where Minecraft samples each face after a `.texOffs(u, v).addBox(...)` declaration. It cannot infer which painted area the model author intended.

## Fast path for future texture fixes

Use this order before changing model geometry, UV offsets or image pixels:

1. Read the model renderer's literal texture `ResourceLocation`. Resolve it to `assets/<namespace>/<path>`; do not guess from the model or species folder name.
2. Open the donor model's `createBodyLayer()`. Record every `.texOffs(u, v).addBox(x, y, z, w, h, d)`, `mirror()` flag, part hierarchy and `LayerDefinition.create(mesh, atlasWidth, atlasHeight)` dimensions.
3. Compare the complete target model-layer method to the pinned donor. If the geometry and UV declarations match, do not rewrite its UVs.
4. For each cuboid, calculate the six non-degenerate face rectangles with the exact matrix below. Check the rectangles against the atlas dimensions. Ignore zero-area faces; retain `mirror()` as orientation metadata, not as a different rectangle origin.
5. Verify that the PNG at the renderer-resolved path is the exact donor atlas: dimensions and SHA-256 must match the pinned source revision. A same-named image in another directory is not a substitute.
6. If the model method matches, every visible face is in bounds, and the donor PNG hash matches, the first suspect is the renderer-to-resource path or a wrong atlas file, not the model. Correct the resource reference / file placement; do not paint over the symptom.
7. Run the repository UV audit and the Windows-hosted test-build workflow, then inspect the model in the actual client. Static UV checks prove mapping bounds and resource identity, not that a runtime render looks correct.

The six-rectangle matrix is the canonical calculation. Do not use hand-drawn UV guesses, texture overlays, or a JSON conversion for a donor that uses Java `LayerDefinition`.

## Exact face rectangles

For one cuboid:

- `u, v` are the pixel coordinates passed to `.texOffs(u, v)`.
- `w, h, d` are the cuboid's X, Y and Z dimensions from `addBox(x, y, z, w, h, d)`.
- The rectangle notation below is `(x, y, width, height)`, in atlas pixels.

| Minecraft direction | UV rectangle | Geometric face area |
|---|---|---:|
| `DOWN` | `(u + d, v, w, d)` | `abs(w * d)` |
| `UP` | `(u + d + w, v, w, d)` | `abs(w * d)` |
| `NORTH` | `(u + d, v + d, w, h)` | `abs(w * h)` |
| `SOUTH` | `(u + 2*d + w, v + d, w, h)` | `abs(w * h)` |
| `WEST` | `(u, v + d, d, h)` | `abs(d * h)` |
| `EAST` | `(u + d + w, v + d, d, h)` | `abs(d * h)` |

The top-row `DOWN` and `UP` rectangles are distinct. Do not interchange their direction labels: `DOWN` starts at `u + d`, while `UP` starts at `u + d + w`. This distinction was mislabeled in an earlier exploratory overlay and is corrected here.

The order above is based on the vanilla `Direction` enum and the vertex arrays supplied to the six `ModelPart.Polygon` instances in the 1.20.1 `ModelPart.Cube` constructor. The same constructor, polygon and vertex UV behaviour was bytecode-compared against the 1.21.1 client JAR; no cross-version UV conversion factor was found.

## `mirror()` behaviour

`CubeListBuilder.mirror()` does not translate the UV rectangle to a different atlas origin. Minecraft reverses polygon vertex order and flips the face normal for the mirrored cuboid. Therefore:

- calculate the same six rectangle origins for mirrored and non-mirrored cuboids;
- preserve the mirror flag in audits because it changes face winding and texture orientation;
- do not "fix" a mirrored part by changing its UV origin unless the target atlas actually requires a different painted island.

## Degenerate geometry

A face with zero geometric area is not a visible surface and must not be treated as a UV failure.

- If `w = 0`, the `DOWN`, `UP`, `NORTH` and `SOUTH` faces have zero area; only `WEST` / `EAST` can have area.
- If `h = 0`, only `DOWN` / `UP` can have area.
- If `d = 0`, only `NORTH` / `SOUTH` can have area.

A negative `texOffs` origin is therefore not, by itself, evidence of invalid UVs. Calculate the actual visible face rectangles and check those against the atlas bounds.

## Validation rules

The repository tool `tools/verify_model_uvs.py` records each non-degenerate face rectangle, resolves the corresponding renderer texture, checks texture-size parity against `LayerDefinition.create(mesh, width, height)`, and flags out-of-bounds UVs. It also records alpha coverage as diagnostic information.

Alpha coverage is not a semantic correctness test. A fully transparent face can be intentional for an interior or hidden surface; a fully opaque face can still sample the wrong painted body part. Do not automatically copy pixels into transparent atlas rectangles or declare a repair successful based only on alpha coverage.

## Current audit status (2026-11-22)

- The nine active UP3 species models added after the older baseline were compared with their pinned UP2 2.0.0 donor models: their `.texOffs` / `.addBox` UV and geometry sequences match.
- Lorrainosaurus' `createBodyLayer()` is byte-for-byte equivalent after whitespace normalization to both the pinned `original-mods` model and the independently pinned UP2 2.0.0 source model. Its hierarchy, geometry, UV offsets, mirror flags and 256x256 layer dimensions are already correct.
- The Lorrainosaurus renderer in both the pinned donor and the independent UP2 2.0.0 source references `textures/entity/mob/lorrainosaurus.png`. The Forge port had changed that reference to the nested `textures/entity/mob/lorrainosaurus/lorrainosaurus.png` path.
- The nested PNG present in the pinned donor source tree is not the image its own renderer requests. It is an orphaned resource for this renderer and must not be treated as the canonical Lorrainosaurus atlas.
- The canonical source atlas is pinned at `YoussefMEGA/Unusual-Prehistory-2@bf77ca04a6910892b09b7b6cf07ce7b2d4e1c42a`. Its `gradle.properties` identifies it as UP2 `2.0.0` for Minecraft `1.21.1`; its model builder and renderer path match the pinned donor. The exact atlas is 256x256 with SHA-256 `436a7d7a8d9db9a4a3904e1a3cd00dcfa02693992f664a671c27479b2bfaa117`.
- The Forge target now uses that original atlas at the renderer's original flat resource path. The incorrect nested target PNG is removed. No pixels are synthesized, copied between UV islands, recolored or re-laid out; the model UV declarations remain unchanged.
- The user has confirmed the corrected Lorrainosaurus texture renders correctly in the game client (2026-11-22). Preserve this renderer path, atlas file and model UV layout while fixing unrelated movement behavior.
- Static source, path, hash, atlas-size and UV-bounds checks are automated by `.github/workflows/up3-lorrain-reference.yml`. A successful build or static audit does not replace client-side model bake and in-world checks of the mouth, teeth, flippers and tail.
- Future species whose renderer/layer registration is commented out are not active runtime evidence for the currently visible texture problem.

## Source-first model and texture porting rule

For UP2 models implemented with `LayerDefinition`, the authoritative mesh is the original Java `createBodyLayer()` method. Preserve that method's part hierarchy, `CubeListBuilder` calls, `texOffs`, `addBox`, `mirror`, deformations and atlas dimensions. Port only the surrounding API/package/animation code needed by Forge. Do not recreate the model by eye, generate replacement UVs, or convert a Java model into JSON merely to avoid the normal Minecraft model-layer bake.

Use the original renderer's `ResourceLocation` as the source of truth for the atlas path. Copy the exact PNG at that path from the same pinned source revision or source JAR. A similarly named PNG in another directory is not interchangeable. Before accepting a species, automate these checks:

1. Compare the target `createBodyLayer()` against the exact donor method after whitespace normalization.
2. Confirm the target model layer identifier and registration event point to that target model's `createBodyLayer()`.
3. Extract the donor renderer's literal texture path and require the target renderer to use the same path.
4. Require exactly that PNG at the resolved asset path, verify dimensions against `LayerDefinition.create(...)`, and compare its SHA-256 against the pinned source asset.
5. Calculate all non-degenerate face rectangles with the vanilla formula above and check their bounds. This is a structural check, not a substitute for inspecting a client render.

Only use JSON/Geo models when the donor itself uses that model format. The vanilla runtime bake from `LayerDefinition` to `ModelPart` is the normal rendering pipeline, not a texture or UV conversion step.

## Example

For the Lorrainosaurus main body box, `texOffs(0, 0).addBox(..., 27, 34, 38)`, the six rectangle origins are:

| Direction | Rectangle |
|---|---|
| DOWN | `(38, 0, 27, 38)` |
| UP | `(65, 0, 27, 38)` |
| NORTH | `(38, 38, 27, 34)` |
| SOUTH | `(103, 38, 27, 34)` |
| WEST | `(0, 38, 38, 34)` |
| EAST | `(65, 38, 38, 34)` |

This example is covered by `tools/tests/test_verify_model_uvs.py`.
