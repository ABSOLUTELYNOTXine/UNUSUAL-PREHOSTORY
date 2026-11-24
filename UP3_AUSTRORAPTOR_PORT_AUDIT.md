# Austroraptor UP3 port audit

**CURRENT UPDATE — 2026-11-24:** After the user reported that ordinary wandering remained faulty on Build #133, Austroraptor's wander behavior was rewritten locally. It now pauses and scans with the head for 40–60 ticks, samples one destination within an 18-block horizontal radius, rejects paths that are not reachable and nearly straight, aligns to the selected direction once, and holds entity/body/head yaw for the entire walk. The custom goal and MoveControl are species-local; the shared movement, navigation and base classes are not changed. Attack, fishing, idle animation, attributes, model and resources are left as they were. Exact-HEAD Forge build and in-game validation are pending; Build #133 is only the pre-rewrite baseline.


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
- The Forge target base class routes generic mobs through `SmoothBodyRotationControl`, while the pinned donor's `PrehistoricBodyRotationControl` extends vanilla `BodyRotationControl`. Austroraptor keeps a species-local vanilla `BodyRotationControl` adapter with the donor's `refuseToLook()` guard; this preserves the donor's body/head control behavior without changing the shared target base class.
- **User-requested wander rewrite (2026-11-24):** the old `PrehistoricWanderGoal` registration is replaced only for Austroraptor. Its local goal uses two states: a stationary head-scan lasting 40–60 ticks, followed by one selected destination at 1–18 horizontal blocks (search height 7). A candidate is accepted only when navigation can reach it and the complete path stays within a 1-block lateral tolerance of a single straight heading. The local MoveControl aligns once to that heading and holds yaw; the goal sends the path once and does not reselect or repath while walking. It returns to normal shared control after reaching/interruption. The synced lock suppresses body-rotation control on clients while the head is scanning or held forward during travel.
- The custom Austroraptor wander keeps the original movement speed modifier of 1.0 and the same 18-block search radius/7-block vertical range. It intentionally departs from donor random stroll only in the requested scan, single-target, straight-path and yaw-lock behavior. The CI source-pair gate validates this new state machine and rejects accidental return to generic RandomStrollGoal instead of enforcing the former donor wander implementation.
- The species-local vanilla `BodyRotationControl` adapter now also skips body rotation while the synchronized wander-heading lock is active. This lets the head scan independently while the body remains still, and prevents client-side body smoothing from undoing the fixed travel direction. Outside custom wandering, the adapter retains its previous `refuseToLook()` behavior.
- The complete `AustroraptorAttackGoal` body matches the donor: it requests `navigation.moveTo(target, 1.8D)` every AI tick, retains the donor attack range/timing and updates look-at toward the target. Target facing comes from the normal path waypoint controller, not a species-local yaw override.
- The Austroraptor attack/chase goal is restored to the pinned donor implementation: it calls `navigation.moveTo(target, 1.8D)` every AI tick. The UP3-only 4–10 tick throttle and last-target-position cache are removed; CI compares the complete inner attack-goal class directly with the donor.
- The remaining goal registration and priorities, `PrehistoricWanderGoal` sampling/radius/interval, baby panic, surface swim, Eepy, look-at-player/random-look and amphibious navigation implementations match the donor after package/API mappings. The local Austroraptor idle-animation goal preserves the donor's chance, cooldown, predicate and stop/cancel behavior. The `AttackGoal.chargeAtTarget` helper has a shared 0.5 vs donor 0.25 interpolation difference, but Austroraptor's current attack goal does not call that helper; it is not an active behavior delta for this species.
- The complete `AustroraptorAttackGoal` body now matches the pinned donor: pursuit requests a path every AI update, attack range and animation timing are unchanged, and the same target look updates run each tick. No target-only path cadence or target-position cache remains.
- The current yaw lock is deliberately limited to the custom ordinary-wander state. Once that goal stops because the destination is reached, a higher-priority goal interrupts it, or movement is otherwise cancelled, the local controller unlocks and delegates rotation to the unchanged shared `PrehistoricMoveControl`. Player pursuit/attack therefore keeps the existing donor-matched attack goal and normal target-facing behavior.
- The target 1.20.1 lookup uses `MinecraftServer.getLootData().getLootTable(ResourceLocation)` via `austroraptor.level().getServer()`; this replaces the donor 1.21.1 reloadable-registry lookup.

## Explicit donor absences / limitations

- The pinned donor `ModEvents` registers Austroraptor attributes only; it has no Austroraptor spawn-placement registration. The donor biome-modifier bootstrap is empty. No natural-spawn rule was invented.
- The donor fish goal's `findWater()` scans candidate positions but never tests or returns a water position; it always returns `null`. Consequently, the donor goal only starts fishing when Austroraptor is already in water. The port preserves this exact donor behavior rather than implementing a new land-to-water search.
- No dedicated Austroraptor revival advancement was found in the pinned donor advancement provider. None was invented.
- No dedicated step sound or extra loot/drop behavior beyond the shearing loot table was found. The donor does define the idle subtitle `Austroraptor chirps`; the Forge language provider now supplies it explicitly.

## Verification state

**Current source after Build #133 (2026-11-24):** ordinary wandering now uses the Austroraptor-local two-stage goal and yaw-locked MoveControl described above. After scanning, it selects one point 1–18 horizontal blocks away; unsuitable curved paths are discarded. The goal yields immediately to the existing idle-animation state and releases the heading lock when interrupted or completed. A failed batch of path candidates leads to another scan cycle after 40–60 ticks. The source edits and static regression tests are committed, but exact-HEAD Forge compilation and in-game verification have not yet been performed. Build #133 predates this rewrite. Dedicated-server startup, client rendering and the remaining interaction matrix also remain open.

- Build #27 (run `45043892836`) completed successfully on GitHub-hosted `windows-2022`, Java 17, exact source HEAD `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`.
- Build #37 (run `45056554389`) passed build/package checks, but its first three-tick heading filter did not fix the reported yaw instability.
- Build #39 (run `45059180560`) passed on exact source HEAD `8b9b0f32b8e2ac850229ad00d5ecd881fa40b9c7`. The user confirmed that player pursuit became smooth, while a residual in-place spin remained during ordinary wandering.
- Build #40 (run `45061498187`) passed on exact source HEAD `3d320eb65db2eeca76a4c2e2cf4607155e288ca5`; it included the stale-navigation-target guard.
- Build #41 (run `45066376570`) passed on exact source HEAD `1410516431b7a6319f8223b2e6dd30693fd06717`, GitHub-hosted `windows-2022`, Java 17. It passed pinned donor identity/assets, strict model/renderer/atlas/UV validation, DataGen/generated resources, strict JSON/model/sound validation, Forge compilation, JAR inspection, checksum generation and private Release publication.
- Build #41 Release: [UP3 Forge 1.20.1 test build #41](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45066376570-attempt-1). Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45066376570-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar). SHA-256: `b688703807de1475ae5cda7337cc9b2e0699079879a9a55a64153a6622ca029e`.
- Build #133 is the last verified pre-rewrite build and did not solve ordinary wandering in the user's in-game test. The current source replaces that wander goal with the species-local two-stage scan/one-destination/yaw-lock implementation; this newer source has not yet been included in a successful build.
- Historical user-side runtime confirmation applies to Build #41's earlier custom-control revision only. The user tested Build #133 and reports ordinary wandering remains faulty; current movement acceptance is still open.

Still open as separate acceptance gates:
- Dedicated-server startup and common Mixin smoke with Austroraptor entity and throwable egg registrations.
- Forge client startup, Austroraptor model-layer bake, atlas lookup, held-item layer and item model registration.
- Full client inspection of texture regions, animations and overlays.
- Remaining food, attack, fishing, shearing, egg/fossil, audio, Paleopedia and acquisition behavior checks listed in `UP3_RUNTIME_AUDIT_TASKS.md`.
