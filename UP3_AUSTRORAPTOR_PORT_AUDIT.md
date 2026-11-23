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
- The target base class routes Austroraptor through `SmoothBodyRotationControl`, which differs from the donor by steering body yaw and head yaw toward instantaneous movement. Austroraptor overrides only its body controller with vanilla `BodyRotationControl` and the donor `refuseToLook()` guard, matching the donor's `PrehistoricBodyRotationControl` behavior.
- **Follow-up donor/runtime re-audit (2026-11-23):** the pinned UP2 donor's inherited `PrehistoricMoveControl` defaults to a 90-degree maximum yaw change. Build #41 used a 30-degree UP3 controller and was tested in-game: ordinary wandering no longer spun in place and pursuit remained smooth. A later source-only change raised the no-target wandering limit to 90 degrees to match the donor. The user subsequently clarified that the renewed 360-degree turning occurs specifically during ordinary wandering; target pursuit remains smooth. The current target therefore keeps the 30-degree limit for ordinary path following and leaves the separate target-pursuit look-ahead/30-degree steering unchanged. This is an intentional UP3 runtime-stability divergence from the donor, based on the last in-game-confirmed ordinary-wander behavior. The restored exact-HEAD build and wandering-only runtime recheck remain pending.
- The species-local target-pursuit look-ahead (1.25 blocks) and 30-degree steering remain intentional UP3 smoothing adaptations. The target attack goal also intentionally refreshes navigation every 4–10 ticks, or earlier when its target moves at least one block; the donor requests `moveTo(target, 1.8D)` every tick. This cadence difference must not be described as 1:1 donor parity. Preserve it as a documented performance adaptation unless runtime tests demonstrate lag or the user requests strict donor timing.
- The remaining goal registration and priorities, `PrehistoricWanderGoal` sampling/radius/interval, baby panic, surface swim, Eepy, look-at-player/random-look and amphibious navigation implementations match the donor after package/API mappings. The local Austroraptor idle-animation goal preserves the donor's chance, cooldown, predicate and stop/cancel behavior. The `AttackGoal.chargeAtTarget` helper has a shared 0.5 vs donor 0.25 interpolation difference, but Austroraptor's current attack goal does not call that helper; it is not an active behavior delta for this species.
- The donor attack goal requests `navigation.moveTo(target, 1.8D)` every tick. Carried unchanged from 1.21.1 into the 1.20.1 target, that causes a fresh path request on every AI update. The Austroraptor-local chase goal now recalculates every 4–10 ticks, or sooner when the target moves at least one block from the last path target. The target, movement-speed modifier, attack distance/timing, and look updates remain unchanged. This avoids replacing the land path every tick without modifying shared navigation or move-control code; runtime chase behavior still requires verification.
- The user tested the exact-HEAD build #37 and confirmed that the full-turn yaw swings and left-right jitter persisted during both ordinary walking and player pursuit. The earlier three-tick reversal filter was therefore not accepted as a fix. The replacement `AustroraptorMoveControl` calculates a 1.25-block look-ahead point along the active navigation path and steers toward that point using wrapped shortest-angle interpolation capped at 30 degrees per movement tick. This is intended to smooth heading across path-node transitions rather than merely delaying abrupt reversals. The new source is not yet build-verified or runtime-accepted; inspect ordinary wandering and pursuit separately, including corners and legitimate U-turns.
- The target 1.20.1 lookup uses `MinecraftServer.getLootData().getLootTable(ResourceLocation)` via `austroraptor.level().getServer()`; this replaces the donor 1.21.1 reloadable-registry lookup.

## Explicit donor absences / limitations

- The pinned donor `ModEvents` registers Austroraptor attributes only; it has no Austroraptor spawn-placement registration. The donor biome-modifier bootstrap is empty. No natural-spawn rule was invented.
- The donor fish goal's `findWater()` scans candidate positions but never tests or returns a water position; it always returns `null`. Consequently, the donor goal only starts fishing when Austroraptor is already in water. The port preserves this exact donor behavior rather than implementing a new land-to-water search.
- No dedicated Austroraptor revival advancement was found in the pinned donor advancement provider. None was invented.
- No dedicated step sound or extra loot/drop behavior beyond the shearing loot table was found. The donor does define the idle subtitle `Austroraptor chirps`; the Forge language provider now supplies it explicitly.

## Verification state

**Build #41's 30-degree ordinary-wander and pursuit behavior was runtime-confirmed to avoid the reported spin. The later 90-degree donor-parity change was not runtime-tested; the user has clarified that the renewed 360-degree turning is confined to ordinary wandering, while pursuit remains excellent. The current source restores the 30-degree ordinary-wander cap without changing the already-working target-pursuit branch.** This restored revision still needs an exact-HEAD build and wandering-only runtime confirmation. This does not imply that the full Austroraptor server/client and behavior matrix has passed.

- Build #27 (run `45043892836`) completed successfully on GitHub-hosted `windows-2022`, Java 17, exact source HEAD `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`.
- Build #37 (run `45056554389`) passed build/package checks, but its first three-tick heading filter did not fix the reported yaw instability.
- Build #39 (run `45059180560`) passed on exact source HEAD `8b9b0f32b8e2ac850229ad00d5ecd881fa40b9c7`. The user confirmed that player pursuit became smooth, while a residual in-place spin remained during ordinary wandering.
- Build #40 (run `45061498187`) passed on exact source HEAD `3d320eb65db2eeca76a4c2e2cf4607155e288ca5`; it included the stale-navigation-target guard.
- Build #41 (run `45066376570`) passed on exact source HEAD `1410516431b7a6319f8223b2e6dd30693fd06717`, GitHub-hosted `windows-2022`, Java 17. It passed pinned donor identity/assets, strict model/renderer/atlas/UV validation, DataGen/generated resources, strict JSON/model/sound validation, Forge compilation, JAR inspection, checksum generation and private Release publication.
- Build #41 Release: [UP3 Forge 1.20.1 test build #41](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45066376570-attempt-1). Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45066376570-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar). SHA-256: `b688703807de1475ae5cda7337cc9b2e0699079879a9a55a64153a6622ca029e`.
- The donor's ordinary no-target waypoint turn uses the inherited 90-degree default. UP3 deliberately retains the 30-degree cap for no-target wandering because that is the last revision with user-confirmed in-game stability. The target-pursuit branch is already confirmed smooth by the user and is left unchanged: it retains its existing 1.25-block look-ahead and 30-degree steering. This is an explicit, species-local runtime-stability exception for wandering, not donor parity. The exact-HEAD build and wandering-only in-game recheck remain pending.
- User-side runtime confirmation: ordinary wandering works without in-place spinning, and player pursuit remains smooth. The originally reported rotation defect is closed.

Still open as separate acceptance gates:
- Dedicated-server startup and common Mixin smoke with Austroraptor entity and throwable egg registrations.
- Forge client startup, Austroraptor model-layer bake, atlas lookup, held-item layer and item model registration.
- Full client inspection of texture regions, animations and overlays.
- Remaining food, attack, fishing, shearing, egg/fossil, audio, Paleopedia and acquisition behavior checks listed in `UP3_RUNTIME_AUDIT_TASKS.md`.
