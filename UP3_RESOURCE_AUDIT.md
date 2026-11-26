> **Detailed historical resource evidence.** The species records below were written at different commits and may describe paths, hashes or pending checks that were later corrected. They are useful as provenance and audit leads, not as a declaration of current resource state. Resolve every path against the live main tree and pinned original-mods donor before editing. The current UV/atlas rules are in UP3_UV_MAPPING_RULES.md; current species/build state is in UP3_PORT_STATUS.md and UP3_CRYPTOCLIDUS_PORT_AUDIT.md.

# UP3 resource audit

Purpose: keep every model, texture, sound, particle, item model, blockstate and generated-data reference connected to a real target resource. A Java class compiling does not prove that a model bakes or that a texture/audio path resolves.

## Required audit procedure for each new entity

1. Read the pinned donor renderer(s), model layer IDs, model constructors, model part names and all texture locations. Do not infer texture paths from class names.
2. Resolve every texture location to an actual file in the donor tree and record the donor blob SHA. Check case, nested folder structure and the complete namespace-relative path.
3. For every model layer, verify there is exactly one matching target registration and that the renderer bakes that exact layer ID.
4. Verify every animated model part name exists in the model hierarchy. Keep the entire donor animation definition class; inspect every animation referenced by model code. Map 1.21.1 animation helper calls to the correct 1.20.1 partial-tick or speed method explicitly.
5. Resolve all sound event IDs from entity methods to registered sound events and then through `sounds.json` to actual OGG resources. Distinguish reused sounds from species-specific sounds. Do not add duplicate events or fictitious audio files.
6. Verify spawn-egg / embryo / bucket item models, blockstates, block/item models, particle textures, loot/recipe/advancement tags and language keys.
7. Validate all JSON and compare resource references against actual files before marking the content complete.
8. Run Forge 1.20.1 build and dedicated-server smoke. Separately run client renderer/model-layer bake and in-world visual checks; server startup does not validate textures.

## Verified record: Saltopus

Donor: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/original-mods/Unusual-Prehistory-2-old-main/`, mirror branch commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`, source tree `534107f09cf3b3ade3b0a29057ef3a5b63389e69` (original import commit `1130eda9daf841486721cdb4c955009e5c3dadb9` is provenance).

| Resource / registration | Target path or ID | Verification |
|---|---|---|
| Entity texture | `assets/unusual_prehistory/textures/entity/mob/saltopus/saltopus.png` | Exists in donor tree; donor blob `142826fe28bfcb0a7769834b3791c2ed0576e940`, 1,881 bytes |
| Model class | `client/models/entity/mob/mesozoic/SaltopusModel.java` | Full donor model copied; layer `unusual_prehistory:saltopus#main` |
| Renderer class | `client/renderer/entity/mob/mesozoic/SaltopusRenderer.java` | Registered once; bakes Saltopus model layer |
| Model layer registration | `UP2ModelLayers.SALTOPUS` | Registered once in client layer event |
| Animation definitions | `client/animations/entity/mob/mesozoic/SaltopusAnimations.java` | Full source retained (66,676 bytes); model binds IDLE, HOP_LOOP, LEAP_LOOP, BABY_TRANSFORM and TONGUE_OVERLAY |
| Spawn egg model | `assets/unusual_prehistory/models/item/saltopus_spawn_egg.json` | Generic `minecraft:item/template_spawn_egg` parent |
| Sound events | `DROMAEOSAURUS_IDLE`, `DROMAEOSAURUS_HURT`, `DROMAEOSAURUS_DEATH` | Reuses already registered events and existing Dromaeosaurus OGG paths; jump uses vanilla Rabbit Jump |
| Item tags | `diet/insectivore`, `recipe_mappings/saltopus` | Provider and generated plural `tags/items` JSON are present |
| Entity tag | `entity_types/mesozoic_mobs` | Saltopus included |
| Language | `entity.unusual_prehistory.saltopus`, `item.unusual_prehistory.saltopus_spawn_egg` | Generated `en_us.json` keys present |

### Corrected upstream missing-texture defect

The donor renderer constructs `textures/entity/mob/saltopus.png`, but no file exists at that path. The actual body texture and the entity's fallback variant texture are both nested at `textures/entity/mob/saltopus/saltopus.png`. The target renderer uses the real nested path. A later AI must not copy the renderer's flat path back into the target.

Saltopus has no new OGG files or unique sound events. All three entity sound methods intentionally reuse Dromaeosaurus sounds, while leap uses vanilla `RABBIT_JUMP`. No Saltopus embryo/egg/fossil, loot table, structure, natural-spawn modifier or species advancement exists in the pinned donor.

### Current visual verification status

Static tree validation confirms the texture file exists at the path used by the target renderer and that the layer/model/animation registrations are wired. This is **not** a claim that the client has been launched or the model rendered in-world. Client bake/render and visual inspection remain pending.


### Nihohae donor-resource audit

Copied exact pinned-donor PNGs for entity texture, paleopedia icon, embryo and dolphin fossil. Added generated item models for spawn egg, embryo and fossil, plus exact transmogrification recipe, advancement and recipe-mapping tag JSON. Renderer texture path matches the copied file. Nihohae uses vanilla dolphin sound events and has no dedicated OGG assets. No donor model/texture references were renamed beyond the target code namespace mapping.


### Forge 1.20.1 tag-path and generated-localization mapping

The donor UP2 2.0.0 JSON uses 1.21 singular `tags/item/`; the Forge 1.20.1 target uses plural `tags/items/`. Nihohae's `recipe_mappings` JSON is stored only under the target plural path. Its Cenozoic fossil, Cenozoic egg and Cenozoic mob generated tag JSONs were also updated to match the edited data providers. Generated `en_us.json` now includes the entity, spawn egg, embryo and fossil names; source language-provider loops continue to produce these keys on future datagen runs.


### Hesperornis donor-resource audit

Donor: pinned UP2 2.0.0 tree `Unusual-Prehistory-2-old-main`, snapshot commit `1130eda9daf841486721cdb4c955009e5c3dadb9`.

| Resource | Target path / ID | Donor blob SHA / status |
|---|---|---|
| Body texture (fallback) | `assets/unusual_prehistory/textures/entity/mob/hesperornis/hesperornis_orange.png` | `59374301caaf5a04d691d068695c87a215e41ac5` |
| Alternate body texture | `assets/unusual_prehistory/textures/entity/mob/hesperornis/hesperornis_red.png` | `efbee6e8d28cc23074b369ad3cce90e15202410d`; no donor variant JSON exists |
| Paleopedia icon | `assets/unusual_prehistory/textures/gui/paleopedia/icons/hesperornis.png` | `2c67992b2ec9f24ef4b2c99ee914384a23d94c84` |
| Egg UI texture | `assets/unusual_prehistory/textures/item/hesperornis_egg.png` | `33274d538d726b4a47648975d23f4d0936b082d2`; donor has no matching item registration/model |
| Model / renderer / layer | `HesperornisModel`, `HesperornisRenderer`, `UP2ModelLayers.HESPERORNIS` | Full donor model preserved; exact renderer layer reference is registered once |
| Animation definitions | `client/animations/entity/mob/mesozoic/HesperornisAnimations.java` | Donor blob `88b4aeb99aed3052ae1c49061145de30ed7a5999`, 253,575 bytes, full source retained |
| Hurt OGGs | `sounds/entity/mob/hesperornis/hurt1.ogg`, `hurt2.ogg` | `42e3d0007bb1107788b928b056efc51e93eeeae9`, `2e9878825c5609f869d5fb676314f6aaa8e1a2e6` |
| Death OGG | `sounds/entity/mob/hesperornis/death1.ogg` | `acdca534cd89d0c3065f21da3f0da049c01313da` |
| Idle OGGs | `sounds/entity/mob/hesperornis/idle1.ogg`, `idle2.ogg`, `idle3.ogg` | `2c3f819e4167bffa571f5718ce58a2c602eac6a6`, `68c2c3d19f96cbf70f57db245b0b3e2ef5511bd1`, `c58a17976c9270f479756495f16a2b4c41589249` |
| Step sound | `hesperornis_step` | Reuses frog-step set at pitch 0.9; no Hesperornis OGG files |
| Spawn egg model | `assets/unusual_prehistory/models/item/hesperornis_spawn_egg.json` | Donor generated model `d1aaa9d6efdd855226de4eaa4f770bde2465d5fb` |
| Recipe-mapping tag | `data/unusual_prehistory/tags/items/recipe_mappings/hesperornis.json` | Mapped from donor 1.21 `tags/item` to Forge 1.20.1 `tags/items`; contains spawn egg only |
| Mesozoic entity tag | `data/unusual_prehistory/tags/entity_types/mesozoic_mobs.json` | Updated target plural entity-type tag and corresponding provider |
| Sounds/localization | `assets/unusual_prehistory/sounds.json`, `lang/en_us.json` | Four event definitions and subtitle strings added; entity and spawn-egg localization generated |

Static reference audit after commit: confirm the fallback texture exactly matches renderer fallback, all six custom OGGs resolve from `sounds.json`, frog-step assets resolve through the existing shared sound set, and every model layer/animation binding exists. Client rendering and in-world visuals remain separate from static validation.


### Hynerpeton donor-resource audit

Donor snapshot: `1130eda9daf841486721cdb4c955009e5c3dadb9`.

| Resource | Target path / ID | Donor blob SHA / verification |
|---|---|---|
| Body texture | `assets/unusual_prehistory/textures/entity/mob/hynerpeton/hynerpeton.png` | `895e615c82308315893d00b252b5e0e57b4ac118`; renderer resolves this nested path |
| Raft-egg block texture | `assets/unusual_prehistory/textures/block/hynerpeton_eggs.png` | `8b4c8dac06c68e53b149c4d87f3893d7c2ba2b28` |
| Egg inventory texture | `assets/unusual_prehistory/textures/item/hynerpeton_eggs.png` | `9e274b6d1720ce3957f2f4fbe073da2470bac3b8` |
| Bucket item texture | `assets/unusual_prehistory/textures/item/hynerpeton_bucket.png` | `4b83dcfc98f2c6c14576cb74bc723c475324f730` |
| Paleopedia icon | `assets/unusual_prehistory/textures/gui/paleopedia/icons/hynerpeton.png` | `c7a49285f513ffbadb0ace9723fffb9cebe64c26` |
| Tail image | `textures/item/hynerpeton_tail.png` | Donor blob `dc6165bbdc292c2c5726f673aacd70b0e70152f2`; deliberately not registered or copied as a feature because no runnable code references it |
| Blockstate | `assets/unusual_prehistory/blockstates/hynerpeton_eggs.json` | Donor blob `3a27e10abdb3180f7dd2beb3052bb0f6cd2d7307`; retains empty variant selector for shared HATCH property |
| Block model | `assets/unusual_prehistory/models/block/hynerpeton_eggs.json` | Donor blob `1dd0332ce6147bbd7fa3cace29e27998cd1c6004`; texture resolves to block texture above |
| Egg/bucket/spawn-egg item models | `models/item/hynerpeton_eggs.json`, `hynerpeton_bucket.json`, `hynerpeton_spawn_egg.json` | Egg/bucket generated from target item model provider; spawn egg uses `minecraft:item/template_spawn_egg` |
| Model / renderer / animations | `HynerpetonModel`, `HynerpetonRenderer`, `UP2ModelLayers.HYNERPETON`, `HynerpetonAnimations` | Full donor model and full animation-definition class retained; model helper calls mapped to target partial-tick methods |
| Reused custom OGGs | `sounds/entity/mob/diplocaulus/{death1,hurt1,hurt2,idle1,idle2,idle3,idle4}.ogg` | All seven files already exist in the target tree; sound IDs retain donor volume values |
| Step sound | `hynerpeton_step` | Reuses vanilla frog step1-4 at pitch 0.9; no custom OGG expected |
| Spawn egg and bucket | `hynerpeton_spawn_egg`, `hynerpeton_bucket` | Donor spawn egg colors `0x292623` / `0xefa32b`; bucket NBT includes `Pacified` and `Owner` |
| Egg acquisition | `recipes/transmogrification/hynerpeton_eggs.json` | `combustible_fossil → hynerpeton_eggs`, 1,200 processing ticks |
| Data tags | `tags/items/paleozoic_eggs.json`, `tags/items/recipe_mappings/hynerpeton.json`, `tags/entity_types/paleozoic_mobs.json` | Provider and checked-in JSON entries updated |
| Paleopedia | `patchouli_books/paleopedia/en_us/entries/mobs/hynerpeton.json` | Copy adapted to remove unsupported tail-autotomy claims and describe code-backed traits only |

Static CI must verify all model, texture, sound, tag, recipe and advancement links. Client renderer/model bake and in-world appearance remain separately pending; server smoke cannot certify textures.

### Hynerpeton compile fixes and exact fossil registration

The first Forge 1.20.1 compile reported API and missing-registry errors. The package now maps eye height through `getStandingEyeHeight(Pose, EntityDimensions)` instead of the unavailable 1.21+ `EntityType.Builder.eyeHeight`, calls the target one-argument `TamableAnimal#setTame(boolean)`, uses public visibility for the Block API overrides, and uses the existing static item-registry import in the model provider.

The fossil dependency was not replaced with a different existing fossil. Donor UP2 registers the specific `COMBUSTIBLE_FOSSIL` for Hynerpeton; the target branch lacked that registration. Added it through the existing `registerFossilItem("combustible")` helper, its item model provider entry, exact donor texture, generated model, language key, and retained it as the input in the existing 1,200-tick transmogrification recipe and recipe-mapping tag.

The exact source build after these changes remains pending. Do not mark Hynerpeton verified or increase the 8/34 counter until the resulting HEAD passes compile, JAR verification, resource-reference audit and dedicated-server smoke; client model/render checks are also separate.


## Runtime resource follow-up from user test (2026-11-20)

Two confirmed issues were fixed in source: malformed Simplified Chinese Kaprosuchus Paleopedia JSON (`image_tooltip` quote) and impossible `facing=up/down` variants in Transmogrifier blockstate. Transmogrifier's actual block property is horizontal facing only.

Generated output is now refreshed by `runData` in both UP3 CI workflows before packaging. This is required because the Java providers already contained updated Onchopristis advancement parentage, Mosasaurus-free avoidance tags and `gastric_brooding_frog_step` definition, while the checked-in generated JSON lagged behind.

Outstanding: Hynerpeton Patchouli entry requests `textures/gui/paleopedia/images/hynerpeton.png`, but both the target and pinned donor trees only provide the Paleopedia icon and no matching page image; do not claim the image path is fixed. Lystrosaurus egg fourth-stack model references are present in both pinned donor and old Forge template and lack corresponding model JSONs in both; classify as inherited upstream issue until intended fourth-stack visuals are established. The runtime tar-fluid blockstate warning also remains under investigation; there is no corresponding tracked `blockstates/tar.json` in the active target or pinned donor trees.

### Lystrosaurus egg state reachability

`UP2Blocks.LYSTROSAURUS_EGG` constructs `MultipleEggBlock` with `maxEggs=3`. The blockstate previously contained `eggs=4` selectors despite no corresponding model JSONs. The unreachable `eggs=4,hatch=0/1/2` selectors have been removed; valid 1–3 egg model sets remain unchanged.

## Strict source-resource audit correction (2026-11-20)

The first full audit after removing Transmogrifier's invalid vertical variants found that the JSON still had a trailing comma. This is now removed and the file parses as standard JSON. `potted_metasequoia_sapling.json` now uses explicit `minecraft:block/flower_pot` and `minecraft:block/dirt` textures rather than incorrectly resolving them in the mod namespace.

The two orphan item models `clathrodictyon_coral_fan.json` and `dead_clathrodictyon_coral_fan.json` have no corresponding item/block registration, model-provider entry or Java reference anywhere in the active target tree, and their referenced PNG files do not exist. They are removed instead of being given fabricated textures.

Both UP3 build workflows now run `tools/validate_resources.py --strict src/main/resources` before compilation. This enforces valid JSON and resolved target model/texture/sound references, in addition to the generated-resource semantic checks.


## Transmogrifier follow-up after user runtime test (2026-11-21)

The user's purple/black Transmogrifier report prompted a donor-versus-target model-parent audit. The original UP2 1.21.1 donor and the prior target both assigned face textures with `down/east/north/south/up/west`, but both inherited `minecraft:block/orientable`, whose inherited texture variables do not match those directional keys. This is why all PNGs could exist and still produce an unresolved-texture checkerboard.

Target source correction:
- `models/block/transmogrifier.json`: parent `minecraft:block/cube`.
- `models/block/transmogrifier_active.json`: parent `minecraft:block/cube`.
- `models/item/transmogrifier.json`: `gui_light=front` for item presentation.

Verified static texture closure:
- Inactive: `transmogrifier_bottom`, `left`, `front`, `back`, `top`, `right`.
- Active: `transmogrifier_bottom_active`, `left_active`, `front_active`, `back_active`, `top_active`; the active model intentionally reuses the ordinary `transmogrifier_right` texture.
- All listed PNGs exist in donor and target and have matching blob hashes.

The target blockstate already uses only valid horizontal facing values; preserve its eight facing/lit variants. The donor's up/down facing variants are invalid for the registered horizontal property and must not be restored.

Static source correction is not runtime acceptance. Test all four horizontal placements, active/inactive state, block item icon and held rendering. Investigate Transmogrifier screen darkness separately from item model lighting.


### Lorrainosaurus donor-resource audit

Donor: pinned UP2 2.0.0 snapshot 1130eda9daf841486721cdb4c955009e5c3dadb9.

| Resource / registration | Forge target path or ID | Donor blob SHA / result |
|---|---|---|
| Body texture | textures/entity/mob/lorrainosaurus/lorrainosaurus.png | Donor SHA 4fce3416b10e5876398208bf6a022cb5bb253c18; repaired target PNG SHA 631f129cc9ab4fed6fc873049140150b68d55381. Intentional target-side pixel repair; model UV offsets remain donor-identical. |
| Clamp Jaw Fossil item texture | textures/item/clamp_jaw_fossil.png | cea0677cd80b62df45f06a50afcaa180c865e481, exact target match |
| Embryo item texture | textures/item/lorrainosaurus_embryo.png | ba0b7d7833e9a7788752e073ed724529c05776fb, exact target match |
| Paleopedia icon | textures/gui/paleopedia/icons/lorrainosaurus.png | 7b2921144e6430682e0c06f5fce190b92172dca6, exact target match |
| Paleopedia render | textures/gui/paleopedia/images/mob_renders/lorrainosaurus.png | 77fe636ceeac12c5ba94b3304e833ed493adbe71, exact target match |
| Paleopedia unknown render | textures/gui/paleopedia/images/mob_renders/lorrainosaurus_unknown.png | 7a0de92f3fbfd2c39cba5d4fbb0e637efd242787, exact target match |
| Paleopedia entry | patchouli_books/paleopedia/en_us/entries/mobs/lorrainosaurus.json | 79293e92fbe4f84a69c0d08d714675e3a6a1bb10, exact target match |
| Death OGG | sounds/entity/mob/lorrainosaurus/death1.ogg | 1989530b820969ff95a1036fae16f7faae2aaf8c, exact target match |
| Hurt OGGs | sounds/entity/mob/lorrainosaurus/hurt1.ogg, hurt2.ogg | 2d83e9864b2d3f61f6fe30bc6b852379a8dea7c3, ad7c81b3140f31f6fe30bc6b852379a8dea7c3, exact target matches |
| Idle OGGs | sounds/entity/mob/lorrainosaurus/idle1.ogg–idle4.ogg | 14045fc46944c5f5b9912bcb5c673e1d2375e757, 4421673c1fa4a3e89a3c9a9993d68367f8b4cd04, 93c729acd66f61f3b791632e7c27dd66c212b12d, 6522525909ef859139851330f3e9a4b2f4fb6db5, exact target matches |
| Reused attack OGGs | sounds/entity/mob/prognathodon/attack1.ogg, attack2.ogg | c36da2c98abbc7ccf3d29faa83ed076c514830a9, 7acffdf1e0ce860735cc8370b532924b3bd4ce9a, exact target matches |
| Item models | models/item/clamp_jaw_fossil.json, lorrainosaurus_embryo.json, lorrainosaurus_spawn_egg.json | All three generated model files are byte-identical to donor blobs |
| Entity tags | tags/entity_types/lorrainosaurus_targets.json, lorrainosaurus_cant_grab.json | Both target plural-path JSONs are byte-identical to donor blobs |
| Recipe mapping | tags/items/recipe_mappings/lorrainosaurus.json | Target plural-path JSON is byte-identical to donor blob |

The donor entity's sound callbacks resolve to four registered sound events. Hurt/death/idle use the seven Lorrainosaurus OGGs; attack intentionally reuses the two donor Prognathodon attack OGGs with pitch 1.13. The renderer texture, model layer ID, animation bindings and held-target layer are source-wired; actual client model bake and in-world rendering remain pending.

The 2,400-tick recipe now carries the donor 1.5 experience value using the Forge 1.20.1 recipe schema. DataGen must regenerate the plural-path recipe and its recipe-unlocked advancement. The separate obtain_lorrainosaurus_embryo and revive_lorrainosaurus advancements are generated from the target advancement provider.

Static SHA matching verifies copied bytes and JSON provenance; it does not prove the game has loaded or rendered the assets. Complete exact-HEAD strict resource validation and a client-side model/render/audio test before acceptance.


### Lorrainosaurus inherited behavior/resource boundary

Lorrainosaurus has no donor bucket item, so the target's shared legacy Forge `Bucketable` compatibility interface remains inactive for this species (`canBucket()` is false). It has no placed egg block, natural-spawn placement, loot table or species-specific drop resource in the pinned UP2 2.0.0 donor. The species-local persistence, MobType and flop overrides are code-behavior parity fixes and require the separate in-world checks listed in `UP3_RUNTIME_AUDIT_TASKS.md`; they do not add resource files.


### Recipe-unlock generated data

The transmog recipe builder emits its unlock advancement under the Forge 1.20.1 plural `advancements/recipes/transmogrification` path. The input inventory criterion name is derived from the concrete ingredient item path to match UP2 2.0.0 donor naming (e.g. `has_clamp_jaw_fossil`), while the criterion predicate uses the Forge 1.20.1 plural item-list schema. Confirm the generated Lorrainosaurus and shared recipe unlock JSON after DataGen; source builder parity alone does not validate serialized output.


### Generated data assertions added

The full UP3 verification workflow now runs explicit assertions after `runData` for the Lorrainosaurus recipe, its generated recipe-unlock advancement, obtain/revive advancements, mesozoic fossil tag, Lorrainosaurus target/cant-grab tags, recipe-mapping tag and four sound definitions. The validator also checks donor XP values for all 32 donor-backed animal transmogrification recipes shared by target and pinned UP2 2.0.0, including Nihohae. These checks validate generated data, not successful in-game recipe interaction or sound playback.


### Lorrainosaurus inherited interaction closure

The Lorrainosaurus source port now restores donor manual food interactions, age-lock item behavior, creative golden-apple pacification, kill-heal, Eepy damage cooldown and cooldown ticking through species-specific target hooks. Mainhand auto-eating is disabled only for Lorrainosaurus. These code changes do not add new resource IDs or assets; the existing carnivore diet and STOP_MOB_AGING tags are reused. In-world interaction and animation testing remains pending.


### Nihohae recipe path and XP parity correction

Pinned UP2 2.0.0 defines the Nihohae recipe as Dolphin Fossil -> Nihohae Embryo, 1.0 XP, 1,200 processing ticks. The Forge target previously had no provider call and retained only an obsolete generated JSON under singular `recipe/` and `advancement/` paths. The source provider now creates the recipe, and the checked-in generated resources use the Forge 1.20.1 plural paths:

- `data/unusual_prehistory/recipes/transmogrification/nihohae_embryo.json`
- `data/unusual_prehistory/advancements/recipes/transmogrification/nihohae_embryo.json`

The generated unlock has `has_dolphin_fossil` and `has_the_recipe` criteria, OR requirements and the recipe reward, matching donor behavior with the Forge 1.20.1 item-list JSON schema. Both obsolete singular-path generated files were removed. CI explicitly validates the complete recipe and unlock structure and rejects either stale singular-path file.


### Nihohae recipe and generated unlock audit

The restored Nihohae generated recipe uses the pinned donor values: Dolphin Fossil input, Nihohae Embryo output, 1.0 XP and 1,200 processing ticks. Its generated builder advancement contains `has_dolphin_fossil` and `has_the_recipe`, requires either criterion, and rewards the transmogrification recipe. The existing Nihohae recipe-mapping tag contains exactly the donor-backed relevant items: Nihohae Spawn Egg, Dolphin Fossil and Nihohae Embryo. The validator now asserts this mapping and requires exactly 32 donor-backed animal XP entries.


### Lorrainosaurus embryo era tag

The donor places `unusual_prehistory:lorrainosaurus_embryo` in `tags/item/mesozoic_eggs.json`. The Forge target now places the same item in `tags/items/mesozoic_eggs.json`, using the 1.20.1 plural tag path. The validator checks this membership after DataGen. The global eggs tag aggregates mesozoic and cenozoic egg tags, so no separate duplicate addition to the aggregate tag is required.


### Creative-tab category and order

The Lorrainosaurus Spawn Egg remains in the spawn-egg section. Clamp Jaw Fossil is listed before Dolphin Fossil in the fossil section, matching the donor order. Lorrainosaurus Embryo is listed in the Mesozoic embryo sequence before Metriorhynchus and before later Cenozoic Leptictidium/Nihohae entries. This preserves the separate eggs/fossils/embryos groups while matching the new entries' donor-relative positions.

### Lorrainosaurus UV-atlas rendering correction

The donor body texture path and PNG bytes are correct and unchanged (256×256 RGBA; exact donor SHA retained). A pixel-alpha audit found donor-derived model UV islands sampling transparent regions: upper jaw at (138,150), upper-jaw secondary at (136,167), upper front tooth plane at (176,80), lower jaw at (176,72) and (50,164), tail fin at (102,164), and both rear flippers at (72,150).

The first repair iteration briefly remapped model UVs, but that approach was superseded. The final target restores the model's original donor UV offsets and geometry, and instead copies existing painted atlas pixels into the transparent destination rectangles in the target PNG. The patched PNG intentionally differs from the pinned donor; the pinned donor model and PNG remain read-only. This is a texture-atlas pixel repair, not a missing-resource/path fix.

Static atlas inspection is not enough to accept it. Bake the client model and verify neck/jaw, tooth line, rear flippers and tail fin in-world; keep the Lorrainosaurus runtime gate open until that is recorded.


### Lorrainosaurus final atlas repair and UV parity correction (2026-11-21)

The final implementation keeps the model's original donor UV offsets and geometry unchanged. Transparent destinations in the target 256×256 RGBA body PNG were filled from existing painted atlas regions. The final target PNG blob is `631f129cc9ab4fed6fc873049140150b68d55381`; pinned donor PNG blob remains `4fce3416b10e5876398208bf6a022cb5bb253c18`.

Per-face alpha audit reports 100% non-transparent pixels for every face of the upper/lower jaw boxes, upper/lower snout strips, lower-jaw connector/base, throat, tail body/fin and both front/rear flipper pairs. Zero-width tooth planes have intentional individual tooth gaps; their copied pixels remain separated. Do not replace the repaired target PNG with the donor PNG, and do not apply the superseded UV remap experiment.

### UV mapping audit correction (2026-11-22; supersedes alpha-only acceptance above)

The exact `ModelPart.Cube` face mapping is documented in [UP3_UV_MAPPING_RULES.md](UP3_UV_MAPPING_RULES.md) and implemented by `tools/verify_model_uvs.py`. The earlier exploratory formula mislabeled the `UP` and `DOWN` rectangles. The corrected vanilla mapping is:

- `DOWN`: `(u + d, v, w, d)`
- `UP`: `(u + d + w, v, w, d)`
- `NORTH`: `(u + d, v + d, w, h)`
- `SOUTH`: `(u + 2*d + w, v + d, w, h)`
- `WEST`: `(u, v + d, d, h)`
- `EAST`: `(u + d + w, v + d, d, h)`

Mirroring reverses polygon vertex order but does not move a face's UV rectangle. Zero-area faces on planar cuboids are excluded from visible-face checks.

The previous target PNG pixel-copy operation is **not accepted as a semantic UV fix**. Its reported alpha coverage only established that sampled pixels were non-transparent; it did not prove that the upper/lower jaw, tail surfaces or flippers sampled the intended painted regions. The target Lorrainosaurus PNG remains the patched blob `631f129cc9ab4fed6fc873049140150b68d55381` at this point. Its visual acceptance is open. Do not infer correct mapping from this patch's opaque pixels.

The nine active new-species models (Antarctopelta, Aquilolamna, Hesperornis, Lorrainosaurus, Hynerpeton, Nihohae, Ampyx, Setapedites and Saltopus) were compared against their pinned UP2 2.0.0 donor source. Their `.texOffs` / `.addBox` UV and geometry sequences match. No global coordinate translation introduced by the Forge port was found.

A deterministic audit and regression tests now run in the UP3 downloadable test-build workflow. That audit checks model-layer dimensions, renderer texture paths, face rectangles, non-degenerate faces and atlas bounds. Alpha is retained as a diagnostic only; it is not a correctness oracle. The final Lorrainosaurus mouth/tail correction still requires selecting the intended atlas islands and confirming them in a Forge client render.