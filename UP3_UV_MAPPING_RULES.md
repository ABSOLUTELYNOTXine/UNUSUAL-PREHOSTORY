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


## Strict source-pair gate for every transferred species

The broad `tools/verify_model_uvs.py` sweep remains a diagnostic report, not the acceptance gate for a newly transferred species. Existing legacy renderers can expose multiple adult, baby, emissive or alternate atlases; blindly validating every related PNG against one model layer creates false cross-pair size and bounds findings. Do not make that legacy sweep globally fatal without first modeling those relationships.

The required gate is `tools/verify_model_texture_pairs.py`, driven by `tools/model_texture_pair_manifest.json`. The manifest is an explicit inventory of every model under the tracked UP3 species categories (`ambient`, `cenozoic`, `mesozoic`, `paleozoic`). A new Java model in one of these folders without a manifest entry fails the downloadable build.

For each entry the gate requires:

1. Target and pinned donor `createBodyLayer()` to match after whitespace normalization, including cuboid declarations, `.texOffs`, `.mirror()`, hierarchy and atlas dimensions.
2. The target and donor `ModelLayerLocation` identifiers and `ClientModEvents` registration to point to the named model's `createBodyLayer()`.
3. Renderer generic types and `context.bakeLayer(...)` to match the named entity/model layer. Static renderers must resolve the exact manifest path; variant renderers must call `entity.getVariantTexture()` and have a mapped fallback atlas.
4. Every runtime PNG to be byte-identical to its explicitly pinned source, a valid PNG, and the exact dimensions declared by `LayerDefinition.create(...)`.
5. Every non-degenerate face rectangle produced by the vanilla 1.20.1 UV formula to stay inside the paired atlas. Alpha coverage is reported only as a diagnostic signal and is never treated as proof that an image island is semantically correct.
6. Any renderer-path exception from the pinned source must be explicitly documented in the manifest. The gate verifies that the old referenced file is absent, the replacement file exists and matches the pinned source, and the target renderer points to the replacement.

The build workflow checks out the pinned read-only donor snapshot and the separately pinned UP2 2.0.0 visual reference on GitHub-hosted `windows-2022`. It runs this strict gate before DataGen and packaging. The general UV CSV/JSON remains attached as supporting diagnostics, not a substitute for the exact source-pair gate.

### Current audited exceptions and Cryptoclidus correction

- The pinned donor renderer path is inconsistent with the actual nested PNG location for Antarctopelta, Aquilolamna and Saltopus. The target renderers use the nested path where the byte-identical donor atlas actually exists. These explicit exceptions are recorded and enforced in the manifest; a future change to the donor must trigger review rather than silently redirecting textures.
- Hynerpeton uses the target's shared variant renderer and the generic `PrehistoricMob.fallbackVariantTexture()` path, which resolves to its nested PNG. The pinned donor renderer hard-codes an absent flat path, so that migration is recorded separately.
- Cryptoclidus' old pinned-donor body and glow PNGs were not kept as the target atlas pair even though the Java model builder matched. Both textures are now taken from `YoussefMEGA/Unusual-Prehistory-2@bf77ca04a6910892b09b7b6cf07ce7b2d4e1c42a`, the independent UP2 2.0.0 reference. Its Cryptoclidus `createBodyLayer()` and renderer resource path match the target exactly, and its atlases are both 128x128. The model/UV declarations are unchanged; no hand-painted UV or synthetic pixel repair is used. The PNG blob IDs are `30f0c81a7c1d16bd2ed80adc379b4c0afda5bf7b` (body) and `8b98f6d6820b6f680e31586e0b3f5d375ee0dbcc` (glow).
- Lorrainosaurus remains paired with its independent UP2 2.0.0 body atlas using the already user-confirmed flat renderer path.

Passing the strict source-pair gate proves the exact model/renderer/resource relationship and source-byte parity. It still does not prove the rendered result in Minecraft; client model bake and in-world visual acceptance remain separate gates.


## Practical workflow: identifying texture fragments from a model's Java source

When a texture atlas looks like a collection of disconnected painted islands, do not try to identify and move islands by appearance alone. Read the donor model and use the code to label the atlas.

1. Start at the renderer. Its literal `ResourceLocation` identifies the one atlas Minecraft actually samples. Resolve the path under `assets/unusual_prehistory/`. A similarly named image elsewhere is not automatically the right texture.
2. Open the matching model's `createBodyLayer()`. Follow each `addOrReplaceChild("part_name", ...)` call and the constructor's `getChild("part_name")` calls. This hierarchy tells you whether a cuboid belongs to the body, neck, eye, jaw, crest, wing, tail or leg. A variable name alone is not enough; follow the parent-child chain.
3. For every `CubeListBuilder` entry, record `texOffs(u, v)`, the next `addBox(x, y, z, width, height, depth)`, the current `mirror()` state, and the owning part name. The `addBox` values describe model-space geometry. `texOffs` is the starting UV origin for the vanilla six-face cuboid layout. Neither set of coordinates translates the actual texture image.
4. Calculate each non-zero-area face rectangle with the matrix in this document. Label the rectangle with both the owning part and face direction. A cuboid can use six different atlas rectangles, while a zero-thickness plane may have only one visible pair of faces.
5. Inspect the pixels in those calculated rectangles. This is the point where you identify which painted island supplies the body side, top, underside, eye, feather, claw, etc. Use a temporary labelled overlay or CSV/JSON report for inspection only; never treat the overlay as a replacement texture.
6. Preserve `mirror()` as orientation information. It changes face winding/orientation, not the calculated rectangle origin. Preserve the exact atlas dimensions from `LayerDefinition.create(mesh, width, height)`.
7. If the target `createBodyLayer()` matches the pinned donor and the PNG bytes match the exact donor atlas, do not move the islands or rewrite the UVs to compensate for a wrong renderer path. Correct the resource path or file placement instead, and record any donor path inconsistency in the texture-pair manifest.

### Example: Austroraptor

The pinned Austroraptor model declares a 128x128 atlas and names the body parts in its hierarchy. The first UV origins are:

| Java model part / geometry | `texOffs(u, v)` origin |
|---|---:|
| `body` | `(0, 56)` |
| `neck1` | `(26, 80)` |
| `neck2` | `(56, 84)` |
| `head` main cube | `(84, 26)` |
| `head` muzzle cube | `(0, 80)` |
| `head` brow/details cube | `(12, 92)` |
| `eye_left` / `eye_right` | `(100, 28)` |
| `jaw` | `(80, 0)` |
| `crest` | `(58, 27)` |
| `crest_top` | `(84, 37)` |
| `crest_left` / `crest_right` | `(44, 84)` |
| `arm_left1` / `arm_right1` | `(72, 91)`, `(0, 92)`, `(90, 68)` |
| `arm_left2` / `arm_right2` | `(94, 55)` |
| `wing_left` / `wing_right` | `(74, 68)` |
| `tail1` | `(44, 68)` |
| `tail2` | `(0, 27)` |
| `tail3` feather planes | `(44, 56)` |
| tail feather planes on `tail1` / `tail2` | `(58, 47)`, `(3, 3)` |
| `leg_left1` / `leg_right1` | `(80, 11)` |
| `leg_left2` / `leg_right2` | `(90, 79)` |
| `leg_left3` / `leg_right3` | `(82, 91)`, `(82, 41)` |

These are UV origins, not whole rectangles and not model-space positions. Use each matching `addBox` width/height/depth to derive its face rectangles. The right-side parts use mirrored builders; their rectangles remain in the same atlas locations but their orientation is mirrored.

This workflow was used to verify the Austroraptor model against the pinned donor. The port keeps its Java geometry and UV declarations unchanged and uses the exact donor atlas from the path that actually exists in the donor resources.
