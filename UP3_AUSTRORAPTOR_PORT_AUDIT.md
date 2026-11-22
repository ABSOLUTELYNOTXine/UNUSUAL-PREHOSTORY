# Austroraptor UP3 port audit

Baseline: pinned UP2 2.0.0 source subtree in `original-mods/Unusual-Prehistory-2-old-main`, commit `aaa81c13796a0754745de3c67489fac787cb0e47`. Target: Minecraft 1.20.1 / Forge 47.x / Java 17. The donor remains read-only.

## Source integration

The target now contains the donor Austroraptor entity, `AustroraptorModel`, `AustroraptorAnimations`, renderer and held-item layer. The donor `createBodyLayer()` method is retained without geometry or UV edits. Its atlas is 128x128. The strict model texture manifest pairs the target renderer with the exact nested donor atlas.

The model hierarchy includes `body`, `neck1`, `neck2`, `head`, paired eyes, jaw, crest segments, two arm chains, two wings, three tail segments and paired leg chains. The UV origin map is documented in `UP3_UV_MAPPING_RULES.md`; use each `addBox` dimension with the six-face matrix, not the `texOffs` origin alone.

The donor renderer asks for `textures/entity/mob/austroraptor.png`, but the pinned donor resource tree has no file at that flat path. The exact atlas exists at `textures/entity/mob/austroraptor/austroraptor.png`. The Forge renderer resolves that existing atlas. The exception is recorded in `tools/model_texture_pair_manifest.json`; model geometry and UVs are unchanged.

## Donor-backed behavior and content

- Amphibious base, surface swimming, baby panic, land leaving, wandering, player look and Eepy behavior.
- Custom bite attack: 6 damage attribute, attack animation/voice, timed strike and cooldown.
- Hated-player targeting after shearing; the target UUID and sheared timer are synchronized and saved.
- Preening and shaking idle states with donor cooldowns/chances and alternate preen animation selection.
- Eating animation state and automatic consumption of piscivore food held in the main hand.
- Fishing goal with donor cooldown/timing, fishing sound/event and vanilla fishing loot table. Edible loot from the piscivore diet is placed in the hand; other items are dropped.
- Shearing with the donor loot table (4–8 feathers), scream and hiss/idle/hurt/death/attack sound sets.
- Variant registry integration and offspring variant inheritance.
- Spawn egg, Gracile Fossil, throwable Austroraptor Egg through the existing generic `ThrowableEgg`/`ThrowableEggItem` mechanism.
- Mesozoic mob, fossil and egg tags, plus the Austroraptor recipe-mapping tag and donor transmogrification recipe (Gracile Fossil -> one Austroraptor Egg, 1 XP, 1200 ticks).
- Creative-tab entries for the Austroraptor spawn egg, Gracile Fossil and throwable Austroraptor Egg.
- Donor body atlas, Paleopedia icon, egg/fossil item icons and all 13 Austroraptor OGG resources.
- The binary resources are byte-pinned in `tools/restore_austroraptor_assets.py`. The Windows-hosted build restores the exact files from the pinned donor checkout, checks every file size and SHA-256, commits the resulting binaries into `main` with `[skip ci]` before verification, and uses that post-asset commit SHA for the test Release. No PNG is repainted and no OGG is transcoded.

The donor does not define a dedicated `revive_austroraptor` advancement; none was invented. The Paleopedia-specific donor asset is the icon; no separate Austroraptor entry JSON was found.

## Forge 1.20.1 adaptations

- NeoForge package imports were changed to their Forge equivalents.
- Donor `Attributes.STEP_HEIGHT = 1.2` is represented using Forge's `ForgeMod.STEP_HEIGHT_ADDITION = 0.6`, added to the vanilla 0.6 step height.
- Donor shears tag check uses Forge 1.20.1 `Tags.Items.SHEARS`.
- The shearing loot table is looked up by `ResourceLocation`, which is the 1.20.1 `LootDataResolver#getLootTable` API; later dynamic-registry `ResourceKey` usage is not available here.
- Feather scatter uses the Austroraptor's random source because 1.20.1 `ItemEntity` does not expose the donor-version `getRandom()` method. The same five random float samples and velocity factors are retained.
- `PathType.WATER` became target `BlockPathTypes.WATER`.
- Synched-data registration uses the target 1.20.1 no-argument `defineSynchedData()` API.
- The donor base's `EAT_TICKS` and `eatAnimationState` were species-localized because the target 1.4.3 `PrehistoricMob` does not expose those donor 2.0.0 base fields. The timer is synchronized and ticked on the entity.
- The donor idle-goal constructor is not available in the target shared helper. An Austroraptor-local goal preserves the donor's chance, cooldown, predicate, movement stop, combat and Eepy cancellation rules. The target-only shared helper has extra water/dancing rules, so they are deliberately not inherited by Austroraptor.
- The target base class routes Austroraptor through `SmoothBodyRotationControl`, which is not the donor controller: while moving, it steers both body yaw and head yaw toward the instantaneous movement vector, competing with the active `LookControl` target. Austroraptor now overrides only its body controller with vanilla `BodyRotationControl` and the donor `refuseToLook()` guard, matching the pinned donor's `PrehistoricBodyRotationControl` behavior. No shared controller, path navigation, movement control, goals, model geometry or animations are changed. This is a rotation-control parity fix; client-side chase/wander behavior still requires runtime verification.
- The donor attack goal requests `navigation.moveTo(target, 1.8D)` every tick. Carried unchanged from 1.21.1 into the 1.20.1 target, that causes a fresh path request on every AI update. The Austroraptor-local chase goal now recalculates every 4–10 ticks, or sooner when the target moves at least one block from the last path target. The target, movement-speed modifier, attack distance/timing, and look updates remain unchanged. This avoids replacing the land path every tick without modifying shared navigation or move-control code; runtime chase behavior still requires verification.
- The user tested the exact-HEAD build #37 and confirmed that the full-turn yaw swings and left-right jitter persisted during both ordinary walking and player pursuit. The earlier three-tick reversal filter was therefore not accepted as a fix. The replacement `AustroraptorMoveControl` calculates a 1.25-block look-ahead point along the active navigation path and steers toward that point using wrapped shortest-angle interpolation capped at 30 degrees per movement tick. This is intended to smooth heading across path-node transitions rather than merely delaying abrupt reversals. The new source is not yet build-verified or runtime-accepted; inspect ordinary wandering and pursuit separately, including corners and legitimate U-turns.
- The target 1.20.1 lookup uses `MinecraftServer.getLootData().getLootTable(ResourceLocation)` via `austroraptor.level().getServer()`; this replaces the donor 1.21.1 reloadable-registry lookup.

## Explicit donor absences / limitations

- The pinned donor `ModEvents` registers Austroraptor attributes only; it has no Austroraptor spawn-placement registration. The donor biome-modifier bootstrap is empty. No natural-spawn rule was invented.
- The donor fish goal's `findWater()` scans candidate positions but never tests or returns a water position; it always returns `null`. Consequently, the donor goal only starts fishing when Austroraptor is already in water. The port preserves this exact donor behavior rather than implementing a new land-to-water search.
- No dedicated Austroraptor revival advancement was found in the pinned donor advancement provider. None was invented.
- No dedicated step sound or extra loot/drop behavior beyond the shearing loot table was found. The donor does define the idle subtitle `Austroraptor chirps`; the Forge language provider now supplies it explicitly.

## Verification state

**Build and runtime status are separate: build #37 passed, but its yaw fix failed the user's in-game test; the path look-ahead replacement is pending exact-HEAD build and runtime acceptance.**

- Build #27 (run `45043892836`) completed successfully on GitHub-hosted `windows-2022`, Java 17, exact source HEAD `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`. All 27 workflow steps succeeded; none failed.
- Build #37 (run `45056554389`) completed successfully on GitHub-hosted `windows-2022`, Java 17, source HEAD `8e27df50e06c598cfd2b7afda679e81fbf05cb06`. The new resource checks, Forge build, JAR/checksum validation and private Release publication all passed. Its JAR included the previous three-tick heading filter, not the current path look-ahead replacement. The user tested #37 and confirmed the rotation/jitter issue remained. Release: [UP3 Forge 1.20.1 test build #37](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45056554389-attempt-1).
- The build verified pinned donor subtree identity, restored all 17 exact donor binary assets, passed the strict model/renderer/atlas/UV source-pair gate, completed DataGen and generated-resource checks, passed strict JSON/model/sound-reference validation, audited every exact ModelPart UV rectangle against the atlas, compiled the Forge mod and AP compatibility sources, inspected distributable JARs and generated SHA-256 checksums.
- The private prerelease is [UP3 Forge 1.20.1 test build #27](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45043892836-attempt-1). Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45043892836-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar). Its SHA-256 is `1c8f7c39571aaf5e99b03bf199a6258da8941dba774842551b1930b1ed1e2091`; the Release includes the all-in-one JAR, checksum file, model/texture pair report and broad UV reports.
- The asset-lock typo for `idle4.ogg` was corrected. The restore utility now rejects malformed Git blob IDs, and unit tests validate all 17 entries as 40 lowercase hexadecimal characters.
- The initial build #24 compile failures were corrected with Forge 1.20.1 equivalents: `ForgeMod.STEP_HEIGHT_ADDITION`, `Tags.Items.SHEARS`, `MinecraftServer#getLootData()` with a `ResourceLocation`, and the mob random source for feather scatter.
- Follow-up parity checks also restored the donor's creative-tab items, Mesozoic mob tag and idle subtitle, and removed target-only dancing cancellation from the local idle animation goal.

Commit `61a6fe1abd45b5467081d78a70a4c5d1cb311971` replaces the failed reversal filter with 1.25-block look-ahead path steering. It requires a new exact-HEAD build before the new JAR can be tested. Dedicated-server startup, Forge client startup/model bake, visible texture inspection and the full in-world behavior matrix remain untested. These are runtime acceptance gates, not build gates. Do not describe the species as runtime-accepted until they have evidence. All GitHub Actions jobs must use GitHub-hosted `windows-2022` only.
