# Cryptoclidus — current Forge port audit

Last reconciled: 2026-11-22  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Donor: UP2 2.0.0 / Minecraft 1.21.1 / NeoForge 21.1.235  
Pinned donor source: `original-mods/Unusual-Prehistory-2-old-main/` (read-only), subtree SHA `534107f09cf3b3ade3b0a29057ef3a5b63389e69`.

## Current status

**Source integration, Forge compile corrections, corrected body/glow atlases and the strict source-pair gate are present. Exact-current-HEAD build #19 passed and its private Release JAR is verified. Client rendering, dedicated-server startup and in-world runtime acceptance remain open.**

The two correction commits are `becd958d5d81b7b1a5cb5a4e984d9b13b82a1d8a` (entity imports/path type) and `e75f3f812fd1a8e147c2b5aeefcd6c9435a3d692` (glow render call). They are narrow Forge 1.20.1 adaptations; no donor gameplay constants or goal logic were intentionally changed.

## Compile corrections applied

1. `Cryptoclidus.java` now imports `com.barlinc.unusual_prehistory.utils.SmoothAnimationState`, the actual target package used by the Forge-side base/model APIs.
2. `Cryptoclidus.java` now uses `BlockPathTypes.WATER` instead of the donor-side `PathType.WATER` spelling.
3. `CryptoclidusGlowLayer.java` no longer imports the absent `UP2ColorUtils`. It uses the target `UP2Model.renderToBuffer` overload with explicit white RGBA values `(1, 1, 1, 1)` while retaining `RenderType.eyes`, the same glow texture and the same overlay/light values.

The fixes directly address the five unresolved-symbol diagnostics from run `45015849915`. The old failed run tested source HEAD `a67862b95a836c582b90e527d05491e246b7eaff`, not the corrected source. The new full workflow is required to confirm that these were the only compile blockers and that DataGen/resource validation complete.

## Donor behavior parity audit

- Entity ID `unusual_prehistory:cryptoclidus`; `WATER_CREATURE`; dimensions `1.7 x 1.25`; eye height `1.1`; tracking range `10`.
- Attributes: health `20`, movement speed `0.15`, attack damage `6`, step height `1.1`.
- Land navigation: `PrehistoricMoveControl` + `PrehistoricLookControl`, ground navigation and WATER malus `8`. Water navigation: `PrehistoricSwimmingMoveControl(1000, 6, 0.55F)`, `PrehistoricSwimmingLookControl(5)`, `SmoothAmphibiousNavigation` and WATER malus `0`.
- The target's inline `travelInWater` method preserves the donor `UP2MobUtils.travelInWater` operations: relative movement, self move, `0.9` velocity damping and the `0.005` upward collision correction. The target's inherited depth/surface path-favor methods use the same donor formulas.
- Goal priorities and parameters remain donor-backed: baby panic `(2.0, 16, 8)`; species attack; piscivore temptation `(1.2)`; day/night enter/leave water goals `(1.0, 100 ticks)`; amphibious wander `(1.0)`; swim wander `(1.0, 50, 30, 15, 3, true)`; player look and random look.
- Targeting retains `HurtByTargetGoal`, daylight player targeting with interval `100`, and `CRYPTOCLIDUS_TARGETS` with interval `100`. The pinned tag contains exactly squid, glow squid, cod and tropical fish.
- The attack sequence retains navigation speed `1.5`, attack wind-up at timer `1`, strike check at timer `10`, donor attack reach `2.0`, sequence reset after timer `20` and cooldown `5`.
- Day/night navigation and hunting conditions, sand-preferred land path value, water depth/surface preference and water head-rotation limits remain donor-derived.
- Breeding uses `getBreedOffspring`, creating another Cryptoclidus and inheriting the donor variant. The fallback texture and culling-box inflation remain unchanged.
- Shared controls/goals were compared with the pinned donor. Differences found are namespace/mapping changes, Forge 1.20.1 API adaptations and small target-interface compatibility adjustments; no Cryptoclidus-specific behavior fork was introduced.

## Model, animation, renderer and sound parity

- The model atlas remains `128 x 128`. The target model geometry, part hierarchy and UV rectangles match the donor; do not redraw or remap them.
- Animation definitions/keyframes match the donor apart from package and Forge `Dist` annotations. The target model uses `animateSmoothWithPartialTicks` for the bite blend because that is the corresponding API in the target `UP2Model`/`SmoothAnimationState` implementation.
- Renderer model layer, texture resource path and render scale remain donor-derived. The glow pass uses the same emissive texture and `RenderType.eyes`; only the target's RGBA render signature differs.
- All nine custom OGG files (attack1, death1, hurt1, hurt2, idle1-idle5) are present and their Git blob IDs match the pinned donor assets. There is no dedicated step OGG.
- The step sound event uses vanilla frog step1-step4 at pitch `0.8`; the entity plays it on land at volume `0.25`. Water suppresses step sounds.
- The Paleopedia icon/render/unknown-render images, embryo sprite and Cryptic Fossil sprite remain donor-backed. The body and glow atlases are now replaced from the independently pinned UP2 2.0.0 source because the old pinned-donor PNG pair was inconsistent with the same-model UV layout.

## Fossil, embryo and egg content

These are three distinct things; do not conflate them:

- `cryptoclidus_spawn_egg`: the ordinary spawn-egg item.
- `cryptic_fossil`: the Cryptic Fossil item. It is registered, has its item model/texture, creative-tab entry, fossil/mob tags and Cryptoclidus recipe mapping.
- `cryptoclidus_embryo`: the donor's EmbryoItem. This is the revival output and is classified by the donor in the Mesozoic/general egg tags. It is not a placed egg block.

The pinned donor does **not** register a Cryptoclidus egg block, a laid-egg lifecycle or a Cryptoclidus throwable-egg entity. Do not invent one. The target's transmogrification recipe is donor-backed: one Cryptic Fossil -> one Cryptoclidus Embryo, `1.0` XP and `1200` ticks. Obtain-embryo and revive-Cryptoclidus advancements, recipe-mapping tag, creative-tab entries and Paleopedia item references are present.

**Fossil acquisition caveat:** the donor's four standard Mesozoic archaeology fossil rarity tables (`common`, `uncommon`, `rare`, `epic`) do not list `cryptic_fossil`. The item and recipe exist in the donor, but those tables do not currently provide a world-loot source for it. Do not fabricate a weight or add an archaeology drop during this species pass; the project explicitly reserves archaeology loot-table edits for the later archaeology stage. The item remains registered and visible in the relevant creative/item-tag paths.

The target Paleopedia entry correctly references `obtain_cryptoclidus_embryo`. The donor's entry refers to `obtain_cryptoclidus_egg`, but the actual donor advancement is named `obtain_cryptoclidus_embryo`; do not reintroduce that dangling donor reference.

The pinned donor has no Cryptoclidus biome spawn placement rule. Do not invent one.

## Remaining acceptance gates

1. Pass the exact-HEAD `windows-2022` Java 17 Forge build, DataGen completion checks, generated-resource verification, strict JSON/model/sound-reference validation, UV regression/model audit, AP compatibility compile, JAR inspection and checksums.
2. Verify the published private Release contains the JAR and checksum assets; do not treat a green compile without a verified artifact as a downloadable build.
3. Start a dedicated server and verify entity/attribute/registration loading.
4. Launch Forge client and verify model-layer bake, texture atlas path, model geometry, bite/swim/land animations, and the emissive glow pass.
5. Run the full in-world matrix in `UP3_RUNTIME_AUDIT_TASKS.md`: adult/baby, land/water/day/night, player and prey targeting, pathing, piscivore feeding, breeding/variant inheritance, attack timing/damage, sounds, Transmogrifier, advancement unlock chain and Paleopedia.

Do not mark Cryptoclidus complete after source integration or compilation alone.


## Body/glow atlas correction and reusable gate (2026-11-22)

The target `CryptoclidusModel.createBodyLayer()` was compared with both the pinned `original-mods` donor and the independent UP2 2.0.0 source at `YoussefMEGA/Unusual-Prehistory-2@bf77ca04a6910892b09b7b6cf07ce7b2d4e1c42a`. The complete model-layer method, hierarchy, UV offsets, mirror flags, cuboid dimensions and 128x128 atlas declaration match. The independent renderer also uses the target resource path.

The old target body/glow PNGs matched the older pinned donor files, so copying the same old donor files again could not fix the problem. The target body and glow PNGs are therefore replaced with the independent UP2 2.0.0 assets at the same resource paths. Their Git blob IDs are `30f0c81a7c1d16bd2ed80adc379b4c0afda5bf7b` and `8b98f6d6820b6f680e31586e0b3f5d375ee0dbcc`, respectively. The exact SHA-256 values verified by build #19 are `8914f46ec428782f1f39ce91f3dd13ef22f62e0e5a84e120c0da620c1c5a65b3` (body) and `cc14fc80ac0fb17a9055975a4c003ecaffdea5a1297edccd050a288083522215` (glow). Both are PNGs at `128 x 128`. No model Java code, geometry, UV coordinates, animation or renderer scale was changed.

The `tools/model_texture_pair_manifest.json` and `tools/verify_model_texture_pairs.py` gate passed in build #19 (run `45030104648`, exact HEAD `7496723cba28ee2d437b7bf59e49e0ac5be26518`, `windows-2022`). The report records Cryptoclidus with 38 cuboids, 140 visible faces, matching target/pinned-donor/independent `createBodyLayer()`, matching renderer body path, exact source-byte equality for body and glow PNGs, and matching 128x128 dimensions.

The gate discovers all model classes in tracked mob-model categories and requires every discovered model to have a manifest entry. For each entry it compares the complete normalized `createBodyLayer()` with the pinned donor (and any declared independent model), verifies target/donor model-layer IDs and registrations, extracts renderer texture paths, checks documented path exceptions, checks exact declared PNG bytes and dimensions, validates the resource owner, and rejects non-degenerate UV faces outside atlas bounds. Its regression tests include unregistered future model discovery, UV mismatch/out-of-bounds, Windows texture paths and parent-directory traversal. The build workflow runs this strict gate before DataGen and packaging.

Build #19 also published the exact-current-HEAD JAR and checksum files to the [private test Release](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45030104648-attempt-1). This is static/source/resource and packaging evidence only. The in-game client model bake, visible body texture, glow alignment, dedicated-server startup and behavior matrix remain unchecked.
