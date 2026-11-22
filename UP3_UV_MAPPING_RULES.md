# UP3 entity-model UV mapping rules

## Scope

This document records the exact UV rectangle calculation used by vanilla Minecraft 1.20.1 `ModelPart.Cube` for `CubeListBuilder` cuboids. It is the reference for auditing the Forge 1.20.1 models and for comparing them with the UP2 2.0.0 donor.

It does **not** claim that every cuboid in a model is assigned to the semantically correct region of its texture atlas. The formula calculates where Minecraft samples each face after a `.texOffs(u, v).addBox(...)` declaration. It cannot infer which painted area the model author intended.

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
- The target Lorrainosaurus body PNG does not match the pinned donor PNG. It contains a previous target-side pixel-copy repair. The old report that every affected face had "100% alpha coverage" did not prove that each face sampled the correct species part.
- The previous alpha-fill repair is not accepted as a semantic UV fix. Preserve the donor snapshot unchanged. Do not generate another atlas patch by copying arbitrary opaque pixels.
- The Lorrainosaurus mouth, tail and flipper atlas mapping remains open until each visible face is assigned to an intended painted island and checked against an actual client render.
- Future species whose renderer/layer registration is commented out are not active runtime evidence for the currently visible texture problem.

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
