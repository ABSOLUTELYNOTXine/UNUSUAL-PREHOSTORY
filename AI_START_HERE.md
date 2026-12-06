**ADDITIONAL DEVELOPER-CONFIRMED IN-GAME ACCEPTANCE — COTYLORHYNCHUS + HENODUS (2026-12-06):** The developer has now confirmed that Cotylorhynchus and Henodus are also ready and working in-game. This supersedes the earlier pending runtime-acceptance notes for these two species. Keep their content scope exactly as documented in `UP3_COTYLORHYNCHUS_HENODUS_PORT_AUDIT.md`: Cotylorhynchus has its approved Rotund Fossil, Grog content and hatchable egg; Henodus remains limited to the donor Spawn Egg, with no invented fossil, egg, archaeology drop or bucket feature. Do not reopen these species unless a regression is reported.

**DEVELOPER-CONFIRMED IN-GAME ACCEPTANCE — BUILD #166 (2026-12-06):** The developer installed and tested the exact Forge 1.20.1 JAR from GitHub Actions run [#166](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47679299307), source commit `fea25f47c93043781fbb68aceee8d77712b2627e`, and explicitly confirmed that everything in this change set works in-game. This closes the current test pass for this branch; do not ask to repeat these checks unless a regression is reported.

Accepted scope:
- **Dromaeosaurus:** one appearance only, using the original 64x64 `yellow.png` from the pinned `old-future-stuff` source. Red/green recolors and registrations are removed. Rendering through movement and sleep works.
- **Tyrannosaurus:** current port, player control/turning, attacks and death behavior tested and accepted.
- **Triceratops:** current port, warning-to-charge timing, attacks/hit sounds and saddle/riding removal tested and accepted.
- **Footprint Fossil:** supplied 16x16 icon is packaged; existing item ID/model, creative-tab entry, fossil tag and Hesperornis Transmogrifier recipe continue working.
- **Cotylorhynchus and Henodus:** additionally confirmed ready and working in-game by the developer on 2026-12-06. Their approved content boundaries remain unchanged; see `UP3_COTYLORHYNCHUS_HENODUS_PORT_AUDIT.md`.

Build #166 passed DataGen, strict resource validation, Forge compilation, packaged-item/model/texture checks and artifact upload on GitHub-hosted `windows-2022` / Java 17. Cotylorhynchus and Henodus have separate developer-confirmed in-game acceptance; this record does not accept unrelated UP3 species or systems.

**DROMAEOSAURUS SINGLE YELLOW VARIANT — 2026-12-06:** Dromaeosaurus now has only the original `yellow.png` atlas from the pinned `old-future-stuff` donor (`dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`). The red/green hue-shift recolors and their variant definitions are removed; the sole default variant and renderer resolve to `yellow.png`. The existing 64x64 model/UV, animations, AI and sounds are unchanged. This current state supersedes older multi-variant/atlas notes below.

**TYRANNOSAURUS SHAKE-OFF REVISION — 2026-12-06:** The ambient shake no longer reuses the generic `IDLE_STATE`; it has its own synchronized `SHAKING_OFF` flag. The goal claims MOVE and LOOK, starts only while standing and stationary, and does not re-check navigation/running state during the clip. It allows 105 ticks for the 4.5-second client animation plus a synchronization margin; only a real interruption such as combat, knockout, sitting, water or mounting can stop it early. The existing authored `SHAKE_BLEND` timeline and CATMULLROM interpolation are retained, while the overly large jaw/neck/head/body/dewlap movement is reduced to make the shake less exaggerated and less crooked.

**TYRANNOSAURUS AMBIENT SHAKE — 2026-12-06:** Wired the existing 4.5-second `TyrannosaurusIdleAnimations.SHAKE_BLEND` as a rare adult idle action. A dedicated `TyrannosaurusIdleShakeGoal` follows the Triceratops idle-state pattern but does not reuse or modify Triceratops animation data. It runs only while the Rex is standing, stationary, out of water, not sitting/sleeping, not mounted, not knocked out and without a target or active attack. The goal holds inherited idle-state 1 for 90 ticks, stops movement/look interference, and enforces a 400–799 tick cooldown before the next eligible roll. The model suppresses normal head-look offsets and the regular idle loop during the shake. The clip's `jaw`, `neck`, `head`, `tail1`, `tail2`, `body` and `dewlap` tracks all match existing Rex model bones. No hunting, attack, Triceratops animation or HOLD clip behavior changed.

**DROMAEOSAURUS RESTORED FROM OLD-FUTURE-STUFF — 2026-12-06:** Replaced the mixed UP3 Dromaeosaurus body model with the complete model from `original-mods` / `Unusual-Prehistory-2-old-future-stuff` (donor branch snapshot `0ab62883e51efbc4ed2438dbae7b395903bb338e`, model blob `be740b3`). The model is back to its matching 64x64 UV layout and includes both eye parts. Replaced its animation class with the matching donor set (including eye-close channels) and uses UP3's Forge annotations and partial-tick smooth-state APIs. The renderer now uses only the donor's `yellow.png`; it no longer switches to a separate sleep atlas. Removed the mixed red/green/yellow/default/sleep atlases and their old variant definitions; a single default Dromaeosaurus variant points to the donor yellow texture. Existing saved entities with old variant IDs fall back to the donor texture. No Dromaeosaurus AI/attributes or sounds were replaced.

**TRICERATOPS SITTING CROSSFADE — 2026-12-06:** The sit-start, sitting-loop and sit-end animation states are now `SmoothAnimationState` instances, blended using the UP3 smooth-state partial-tick helper. Their activation is updated through `animateWhen`, so the sitting loop fades out while sit-end fades in instead of stopping instantly; sit-start and sit-loop also crossfade. The inherited idle state now uses the same gradual activation and model-side smooth idle blending. The existing 20-tick sitting transition, animation definitions, swipe timing and charge logic are unchanged. Attack/charge animation states remain normal `AnimationState` to preserve their existing visual timing against combat windows.

**TYRANNOSAURUS SEGMENTED TAIL PHYSICS — 2026-12-06:** The Rex uses the inherited UP2 `PrehistoricMob` tail-yaw history (`tickTailYaw` / interpolated `getTailYaw`). Its model now applies the existing three-segment smoothing pattern used by Megalania and Mosasaurus: `Mth.lerp(0.2F, currentYRot, tailYaw * 0.35F / 0.30F / 0.25F)` from the base to the tip. The existing `partialTicks` value is used; all attack/idle animation definitions and entity physics remain unchanged. As in the UP2 base behavior, `getTailYaw` returns zero while the entity is a passenger. Compile validation and in-game visual testing are separate gates.

**LATEST REX PLAYER CONTROL / TRIKE SADDLE REMOVAL / DROMAEOSAURUS UV REMAP — 2026-12-06:** Tyrannosaurus player steering now uses the same 10-tick movement-history body-turn smoothing as Triceratops while preserving its knocked-out rotation gate. Mounted bite input no longer depends on the client-local bite cooldown, which was never decremented client-side; the server now authoritatively rejects key packets during the existing 12/16-tick bite cooldown. Triceratops saddle support was deleted from the species implementation: no saddle synced-data field/accessors, saddle/shears interactions, player-mount interaction, saddle NBT, or saddle death drop remain. Generic riding support in the shared PrehistoricMob base is untouched for other rideable species. Dromaeosaurus red/green/yellow 64x64 variant pixels were repacked by matching all 27 current cuboids and their exact dimensions to the corresponding 64x64 donor UV face rectangles and current 128x128 model UV rectangles; a follow-up geometry audit corrected a right-arm cuboid depth mismatch; the model, 128x128 default/sleep atlases and variant sleep-selection logic remain unchanged. Windows 2022 / Java 17 CI and the developer's in-game rendering/steering/attack checks remain separate evidence gates.

**TRICERATOPS WARNING TIMER / RAM TRANSITION CORRECTION — 2026-12-06:** The latest `debug_up3.log` trace showed that attack-goal callbacks were spaced two entity ticks apart (`CHARGE_PHASE` at entity ticks 79, 81, 83, etc.). A goal-local `animTime++` therefore stretched the 80-step `WARN_BLEND` period to roughly 8 seconds while the visual animation itself ended after 4 seconds. The timer now uses elapsed entity ticks (`triceratops.tickCount - chargeStartTick`), so the warning boundary is 80 real game ticks (4.0 seconds). Since an AI callback can advance from 79 to 81 and skip the exact value 80, the escape check, direction lock and warning/stomp sound cues use threshold-crossing checks. On the first AI update at or after 80 ticks, `WARN_BLEND` ends and `CHARGE` starts immediately; the charge direction is locked exactly once, movement is commanded forward, and the existing ram window remains ticks 80–95. If the retained target has exceeded the existing 32-block `FOLLOW_RANGE`, the ram is cancelled and the target is cleared; otherwise the target is restored and the ram proceeds. Build #105 predates this tick-clock/boundary correction and is not evidence for this source state. Exact-HEAD Windows 2022 / Java 17 CI and in-game acceptance are separate verification gates.

**TRICERATOPS PER-TICK TRACE — 2026-12-06:** Temporary server-side diagnostics remain wired into the shared `port/tyrannosaurus-ap` branch. Search `logs/latest.log` for `[UP3-TRIKE-TRACE]`. The trace records one end-of-tick entity snapshot, MoveControl state before/after each controller tick, and Triceratops goal readiness/start/tick/stop events with priorities and flags. Attack traces include the 80-tick warning boundary, the 16-tick ram window, charge direction and cooldown. Tracing starts while a living target/attack state exists and continues for 200 ticks after combat ends. See `UP3_TRICERATOPS_TRACE.md`.

**ACTIVE SHARED PORT — TYRANNOSAURUS + TRICERATOPS (2026-12-05):** Both creatures stay together on `port/tyrannosaurus-ap`, PR #4 targeting `main`. Triceratops tame commands now follow the shared semantics: command 0 = Wandering, command 1 = Staying/Sitting, command 2 = Following. The entity uses the base command-cycle implementation (0→1→2→0); `isFollowingOwner()` and the follow goal both use command 2; the ordered-sit flag is set by the base implementation only for command 1. The custom wander goal is allowed for untamed mobs and tamed command 0 only, so it cannot compete with sitting/following. Follow is registered at a higher priority than wander. This correction is scoped to Triceratops; apply the same verified semantics to Tyrannosaurus only in the later shared-control pass. Left/right swipe clips are 1.0 second long and play at `1.6x` (the previous `1.8x` speed reduced by `0.2x`). The `0.45`-second animation-time impact point resolves on server tick 6; the swipe state clears after 13 ticks. The swipe start now calls the exact `PACHYRHINOSAURUS_ATTACK` event used by Pachyrhinosaurus. On a successful hit, it additionally calls `PACHYRHINOSAURUS_HEADBUTT`, matching Pachyrhinosaurus's own hitbox behavior. The ram sequence is `WARN_BLEND` first, then `CHARGE`: the warning clip plays at `1.0x` for its full 4.0 seconds (80 game ticks). During this phase navigation and horizontal velocity are stopped while the Triceratops turns to face the target. On tick 80 it locks direction and immediately starts `CHARGE`. The charge MoveControl now receives a forward target and nonzero movement input instead of a zero-speed target at the Triceratops's current position; the ram hitbox runs in the same goal update. The active ram window is ticks 80–95 (16 ticks); the 0.5-second looping `CHARGE` clip at `1.25x` completes two cycles across it. Warning sound cues remain at ticks 3 and 26, with stomp/step cues at ticks 10 and 33. The swipe hitbox remains expanded by an additional 0.5 block on each AABB axis. The ram hitbox is evaluated every active ram tick without per-target cooldown; repeated contact damage remains to be checked against Alpha. `ATTACK_STOMP` remains authored but unwired. These are source corrections, not in-game acceptance or proof of complete Alpha parity. Exact-HEAD Windows 2022 / Java 17 CI and in-game testing remain separate verification gates.

**TRICERATOPS BEDROCK PREVIEW EXPORT — 2026-12-05:** The current Java Triceratops model and animation definitions have standalone Bedrock-format inspection exports at `src/main/resources/assets/unusual_prehistory/geo/triceratops.geo.json` and `src/main/resources/assets/unusual_prehistory/animations/triceratops.animation.json`. The geometry export contains 18 bones / 39 cubes; the animation export contains 16 definitions, 321 channels and 2,682 keyframes. Animation data is converted from Java's Y-down model coordinates to the Y-up geometry export (position Y and rotation X/Z signs are converted); interpolation modes and declared clip lengths/loop flags are retained. **Known source mismatch:** animation tracks refer to `left_leg3` and `right_leg3`, but neither bone exists in the Java model or exported geometry. Those tracks are preserved rather than guessed/remapped, so they have no matching geometry bone in a preview until the model source is corrected. These Bedrock files are for external inspection/editing only; UP3's in-game renderer and animation playback remain the Java classes.

**ARCHELON — REMOVED 2026-12-04:** The developer rejected this port because the donor texture is too outdated and the required behavior work is not worth continuing. The Archelon entity, spawn egg, attributes, renderer/model, geometry, animations and textures have been removed from active UP3 source. Do not restore this species unless the developer explicitly reauthorizes it. `UP3_ARCHELON_PORT_AUDIT.md` is retained as historical documentation only.

**CONFIRMED UPSTREAM REPOSITORY — 2026-12-04:** The developer explicitly re-found and highlighted `https://github.com/Peeko32213/Unusual-Prehistory`. Keep this repository visible in UP3 source research. Its default branch is `main-final`; the verified pinned reference is `c49f49a5075fa66bb58668344c2c46e25ec68238` (branch head when checked on 2026-12-04). This is the same UP1 source already used for the scoped Velociraptor exception. Treat the repository as a confirmed source-reference/archive for future archaeology and asset discovery. Always pin the exact branch/commit before extracting anything. This confirmation does not silently select another species or authorize a bulk merge; retain the existing per-species scope decisions until the developer names the next import.

**LATEST GROOGED PRESENTATION PASS — 2026-12-04:** Disabled and removed all world-distortion presentation: no post-processing shader, fog override/tint, camera drift, or global ambient-sound pitch shifting. Removed the portal/end-rod rings around the player and all particles emitted while apparitions disappear. The sheep opening and dynamically selected vanilla/UP2 mob apparitions remain detached client-only render objects; they fade away cleanly over 16 ticks with no particles or gameplay/world interaction. Local apparition calls and distant sheep echoes remain. The post-chain accessor mixin and obsolete Grooged shader assets were removed. Exact-HEAD Windows CI and in-game visual acceptance are pending.

**LATEST COTYLORHYNCHUS EGG HATCH/STAGE INTEGRATION — 2026-12-03:** The egg is no longer a static placeable block. It is registered through the common egg-block path, including EGG_BLOCKS / EXTRA_DATA_BLOCK_ENTITY, with an UP3 CotylorhynchusEggBlock subclass that explicitly schedules all three incubation stages. HATCH 0/1/2 selects the pinned donor normal/cracked/very-cracked block textures; the particle texture uses the donor particle atlas. Normal incubation is approximately 24,000 ticks (three 8,000-tick stages), accelerated blocks reduce it to approximately 12,000 ticks, and blocks tagged as preventing hatching pause progression. Completion spawns a baby Cotylorhynchus and marks it as egg-born. The selection/collision shape matches the donor's 3D model. The pinned donor supplies all five egg resource files and a generic egg implementation, but no Cotylorhynchus-specific egg registration/hatch hookup; this is an explicit UP3 integration of that shared system. Exact-HEAD CI and in-game acceptance were later completed on the active feature branch: Build #166 passed CI, and the developer confirmed both Cotylorhynchus and Henodus ready and working in-game on 2026-12-06. Dedicated-server-only startup remains a separate check.

**PREVIOUS VERIFIED BUILD — #395:** Build #395 (Actions run 47155512593) passed on GitHub-hosted windows-2022 / Java 17 at exact source commit 78c6aec6f48afdaa5ba6b60bf43a26317a9281a4, validating the static placement correction before incubation was wired. It is superseded for current testing by feature-branch Build #166, which includes the completed hatch integration and passed DataGen, strict resource validation and Forge compilation.

- Build #395 Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47155512593
- Build #395 Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-47155512593-attempt-1
- Previous main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47155512593-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- Previous all-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47155512593-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

**PREVIOUS VERIFIED BUILD — #393:** Build #393 (Actions run `47146488386`) passed on GitHub-hosted `windows-2022` / Java 17 at exact source commit `feddaafe3403f49c70841e8a5adc15108723164c`, validating the Henodus cleanup and earlier Cotylorhynchus acquisition change. At that historical checkpoint, the placeable Cotylorhynchus egg correction was newer than the tested commit. This pending status was superseded by feature-branch Build #166; the developer later confirmed Cotylorhynchus and Henodus ready and working in-game on 2026-12-06. Dedicated-server-only startup remains a separate gate.

- Build #393 Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47146488386
- Build #393 Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-47146488386-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47146488386-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47146488386-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- SHA-256 manifest: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47146488386-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt
- Main JAR SHA-256: `2f009bae1f0ef7c3bd2b0b922c3417c004ddb49466231d387c3fcbe708cb4656`
- All-in-one JAR SHA-256: `08e73095d7bdf6ff1dae05de4bb1990ef5fe5782709b2a0b0e892816d28b5795`

Lorrainosaurus is already source-integrated; its land-pursuit corrections are in main. Original-model/renderer/atlas parity run #32 also passed on the same tested source commit. Neither that nor Build #383 proves in-world pursuit/combat acceptance.

**ANIMATION POLICY — TRICERATOPS + TYRANNOSAURUS:** retain all 40 definitions from the pinned AP commit. Model-call counts are wiring facts, not a dead-code/deletion judgement. A separate Animation Lab will preview every clip so the developer can decide its intended use. See docs/UP3_ANIMATION_LAB_SPEC.md and UP3_TRICERATOPS_TYRANNOSAURUS_ANIMATION_AUDIT.md.

**PROGNATHODON — EXCLUDED:** The developer explicitly removed Prognathodon from the mod's planned content. **Mosasaurus occupies its place and is already integrated** as the existing approved exception. Do not port or re-add Prognathodon, and do not duplicate Mosasaurus.

**WOOLLY MAMMOTH COMBAT AUDIT — 2026-12-01:** The donor itself has no adult melee/attack goal. Its `registerGoals()` adds Float, baby-only panic, herbivore temptation, wandering, parent following, look/random-look, and `HurtByTargetGoal`. The latter only selects the entity that hurt the mammoth; no melee goal or `doHurtTarget` call is supplied by this species or the shared `PrehistoricMob` path. Consequently its `ATTACK_DAMAGE = 9` is not used by an autonomous adult attack. `PrehistoricBabyPanicGoal` explicitly requires `isBaby()`, so only babies flee when hurt; adults do not attack or panic-run. No attack animation is missing from the port: the pinned donor animation class itself contains only `WALK`, `IDLE` and static `BABY_TRANSFORM`. Knockback resistance `1.0` prevents normal hit knockback and can make hits look as though they are absorbed, but it does not reduce the damage amount; the shared damage path still delegates to vanilla `super.actuallyHurt`. This is a donor behavior/content gap, not a Forge port regression. No new combat mechanics or animations have been added.

**WOOLLY MAMMOTH ANIMATION AUDIT — 2026-12-01:** The active Woolly Mammoth has exactly three animation definitions: `WALK`, `IDLE` and `BABY_TRANSFORM`. All three are used by the active model. There are no unused animation definitions in the active Woolly Mammoth animation class. The separate `future/Mammoth` WIP has its own `WALK` and `IDLE` definitions, but its entity registration, renderer registration and model-layer bake are commented out; it is not the active Woolly Mammoth. Full details: `UP3_WOOLLY_MAMMOTH_PORT_AUDIT.md`.

**CURRENT STARTING BASELINE — BUILD #360 — 2026-11-30:** Build #360 (Actions run `46478942945`) completed successfully on GitHub-hosted `windows-2022` / Java 17 from tested source commit `588ea0a8f257ee28e19593eccc4b25b9d89fdf21`. It passed source/model/texture/animation parity, DataGen and generated-resource verification, strict JSON/model/sound/texture checks, UV audit, Forge compilation, distributable JAR/checksum inspection, artifact upload and Release publication. Both distributable JARs contain all 22 required item/block model and blockstate JSON files.
- Actions run: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46478942945
- Test Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46478942945-attempt-1
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- Standard JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- SHA-256 manifest: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt

Build #311 remains the prior validated base for the previously accepted Ichthyosaurus, Mosasaurus and Woolly Mammoth integrations. Build #360 is the latest exact-source CI build for the subsequent three-species source/resource update. The new trio's visual/gameplay runtime acceptance remains separate.
**LATEST MOSASAURUS FULL WATER-MOVEMENT + SWIM-ANIMATION REAUDIT — 2026-11-29:** Against the developer-supplied UP2 1.4.3 Forge JAR (SHA `9da01cd8c77b17735a2b5f59d2581f044afa9adaf74b129bdc1e88e42de4d84a`), UP3 now matches movement controls, 4-degree look, body rotation, vanilla water navigation, travel physics, movement speed, baby panic, leap, BreathAirGoal, exact free-swim destination/radius/interval/proximity and the donor food lure tag. The model also matches water/bubble swim animation gates, normal/fast swim animation multipliers, smooth swim idle blending and body pitch; UP3's manual head rotation was removed. AP bite/grab, target selection and attack code remain unchanged. This correction passed the full exact-HEAD CI pipeline in Build #311; the developer subsequently confirmed Mosasaurus's in-game behavior, including the corrected aquatic movement and animations. See `UP3_MOSASAURUS_PORT_AUDIT.md`.

**PREVIOUS MOSASAURUS TAIL FIX — 2026-11-29:** The supplied UP2 1.4.3 JAR shows that the visible tail must consume `PrehistoricMob.getTailYaw(partialTicks)` and blend the result into tail1/tail2/tail3 using 0.35/0.30/0.25 weights with a 0.2 blend. UP3 had multipart yaw-buffer collision segments but did not apply the visible model tail yaw. The AP random-target movement controller was replaced by a scoped `SmoothSwimmingMoveControl` wrapper with UP2 1.4.3 parameters. The model's authored head-look mapping and animation clips were left unchanged.
**LATEST ICHTHYOSAURUS TAMING CORRECTION — 2026-11-29:** The body atlas is pinned to the requested old-future-stuff source (`dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`), and the rider's visible model offset is lowered without changing player coordinates or hitbox. Bone taming now follows the basic vanilla wolf pattern: every survival interaction directly consumes one bone and rolls a 1-in-3 chance, with inherited `TamableAnimal` event `6` producing failure smoke and event `7` producing success hearts. The 25-tick no-op cooldown, custom attempt counter and eating-item particle branch are removed. Cod/tropical-fish buckets remain excluded; the piscivore tag is for ordinary diet/feeding only; owner-only adult mounting is unchanged. This source correction passed Build #311 CI; the developer subsequently confirmed bone consumption, smoke/hearts particles and rider behavior in-game.
**LATEST CLIENT-STARTUP FIX — 2026-11-29:** The user reported a first-ever client startup crash while testing the UP3 test JAR. The crash report identifies `InvalidInjectionException` in `unusual_prehistory.mixins.json:client.LivingEntityRendererMixin`: Minecraft 1.20.1's `LivingEntityRenderer.setupRotations` descriptor is `(LivingEntity, PoseStack, float, float, float)V`, but the handler had an extra fourth float parameter. The handler now has exactly three floats and the injection names the exact 1.20.1 descriptor. This is a client renderer-mixin signature bug, not a Mosasaurus multipart/tail-physics failure. The downloadable-build workflow now watches `src/main/java/com/barlinc/unusual_prehistory/mixins/**` so future mixin edits trigger CI. The fix passed exact-HEAD Windows CI in Build #311. The developer subsequently confirmed in-game operation; the original client-startup crash is considered resolved. 
**LATEST SOURCE UPDATE — 2026-11-29:** Build #293 (run `46267840270`, source `b34e0dfa29b85d4797a64b55b15d0250463da625`) passed the full GitHub-hosted `windows-2022` / Java 17 pipeline and published test JARs. The user then identified three source/runtime integration defects: Mosasaurus was isolated under the `average_prehistory` registry namespace and duplicated the existing `SURGE_FOSSIL`; Ichthyosaurus lost the donor's custom player-rider pose hooks; Mammoth's animation helper did not preserve the donor's near-zero walk deadzone. The corrective source update moves Mosasaurus registry IDs and assets into `unusual_prehistory`, reuses the existing Surge Fossil as the Transmogrifier input, restores the Ichthyosaurus client rider pose, adds Ichthyosaurus/Mammoth to their era tags, and restores donor animation thresholds. The earlier bucket-only Ichthyosaurus taming attempt was superseded by bone-only taming. The supplied 1.4.3 JAR, not the AP source, is authoritative for Mosasaurus water controls and navigation. The later combined source state passed exact-HEAD CI in Build #311. Historical atlas note: the Build #293-era source update described the Ichthyosaurus atlas as matching pinned `old-main`; the subsequent taming correction above explicitly changed its provenance to the requested `old-future-stuff` source. The developer subsequently confirmed the three mobs work in-game. The dated implementation notes above are historical detail; the opening baseline block is authoritative for current runtime status. See the three species port audits.
**PREVIOUS SOURCE UPDATE — 2026-11-29:** Build #284 (run `46257189455`, tested source commit `050b4eed72093a9176924bf288c7c66abfeda2ae`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline and published test JARs. This build contains the corrective Brontoscorpio/Rhizodus/Thylacine fixes after the user's rejection of Build #283 in-game. Rhizodus now uses its exact historical `old-future-stuff` body atlas and original flat renderer path; all three models use `animateSmoothWithPartialTicks` instead of accidentally passing partial ticks as playback speed. All 14 active species-related PNGs checked against the historical archive match byte-for-byte; model geometry/UV rectangles, layer sizes and resource registrations were verified. The user subsequently confirmed in-game that Brontoscorpio, Rhizodus and Thylacine all work in the current baseline. Treat those three as runtime-accepted based on the user's report; Build #284 remains the CI evidence for its earlier source commit. See `UP3_BRONTOSCORPIO_RHIZODUS_THYLACINE_PORT_AUDIT.md`.

**PREVIOUS SOURCE UPDATE — 2026-11-28:** Build #253 (run `46163153606`, source `4d3c69eff103e655edcea7f9194ecbd7d412a152`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline. The user tested it in-game and accepted the Coelophysis chase → stop → tail-whip sequence. On 2026-11-28 the developer then paused Coelophysis and rejected its custom revival content: Long Fossil, ordinary Coelophysis Egg, recipe, projectile registration/renderer and both item textures have been removed. The Coelophysis mob and its Spawn Egg remain. Build #284 later passed the exact-HEAD pipeline for source `050b4eed72093a9176924bf288c7c66abfeda2ae`; this verifies compilation and resources, not in-world behavior. See `UP3_COELOPHYSIS_REVIVAL_AUDIT.md` and `UP3_PROJECT_PROGRESS.md`.

**PREVIOUS SUCCESSFUL BUILD BEFORE BASELINE #311 — 2026-11-29:** Build #293 (run `46267840270`, tested source commit `b34e0dfa29b85d4797a64b55b15d0250463da625`) passed CI and published its test JARs. It is historical validation only; Build #311 is the current baseline. Its former artifact/release links and checksums are superseded for current testing. Run: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46267840270

Build #284 contains the corrected Rhizodus historical atlas/resource path and the partial-tick animation adapter fix in all three species. It passed CI, and the user subsequently confirmed the three species work in-game. Build #283 was the rejected pre-correction test build and must not be used for further acceptance checks. Build #284 has passed exact-HEAD CI; its runtime behavior still needs the user's in-game verification.
Last reconciled: 2026-12-05  
Repository: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Working branch: `port/tyrannosaurus-ap` (PR #4 targets `main`)

**Read this file first on every new AI session. It overrides contradictory status, priority, branch, runner and progress statements in older documents.** The detailed migration/resource/runtime journals are historical evidence, not live project instructions.

## 1. Current project

UP3 is the single-mod Forge 1.20.1 implementation based on UP2 1.4.3, with the gameplay/content of UP2 2.0.0 being ported back from NeoForge 1.21.1.

- Minecraft 1.20.1
- Forge 47.2.x (project baseline 47.2.0)
- Java 17
- Mod ID: unusual_prehistory
- Default/base branch: `main`
- Current working branch: `port/tyrannosaurus-ap`
- Repository is public.

Do not work on an old branch name such as up3/forge-1.20.1. Do not use the former Xinees/up2-recap location as the active repository.

## 2. Source-of-truth boundaries

There are separate sources for the target platform and for future creature content.

**Forge target/template:** the official UP2 1.4.3 Forge 1.20.1 source, upstream branch `1.20.1`, commit `650280961b9d1c294bb5a2c1d210d977e0be5d09`. It supplies the target platform, Forge lifecycle, mappings and legacy compatibility structure only.

**SOLE SOURCE FOR ALL FUTURE CREATURE PORTS — old-future-stuff:** use the read-only archive `original-mods/Unusual-Prehistory-2-old-future-stuff/`, pinned at `original-mods@dee4e3a02a5ef460f213090be8ae4e10f58b3f1e` (UP2 2.0.0, Minecraft 1.21.1, NeoForge 21.1.234, Java 21). This is the only authorized donor for newly selected creature ports. Do not source new mobs from `old-main`, AP, another branch, an external fork or an unpinned checkout. Adapt its implementation to Forge 1.20.1; do not copy NeoForge APIs or build configuration directly.

Before selecting a creature, inspect the complete old-future-stuff implementation and its available resources: entity behavior/AI, model geometry and UVs, renderer/layers, all animation definitions, textures, sounds, registrations and acquisition content. A partial class or leftover model is not a complete port. Do not invent missing behavior or assets to make an incomplete candidate appear ready.

**SCOPED DEVELOPER-AUTHORIZED EXCEPTION — VELOCIRAPTOR (2026-12-04):** Velociraptor is explicitly authorized from `Peeko32213/Unusual-Prehistory`, branch `main-final`, commit `c49f49a5075fa66bb58668344c2c46e25ec68238`. This exception is only for Velociraptor. Port its entity behavior, AI, animations, geometry, skins, sounds and requested items into Forge 1.20.1. Primary animation runtime: use the UP3 in-mod Bedrock geometry/animation reader and native `ModelPart` animation path. The developer has explicitly authorized GeckoLib as a fallback if the native parser/player cannot pass compile or in-client animation validation; the repository is private. Do not add GeckoLib unless that fallback is actually needed. Do not source any other new species from this repository or UP1. The requested `Petrified Egg` icon is separately pinned to the read-only `old-future-stuff` commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`; it is an item only, not a block. This scoped exception does not weaken the standard source rule for other creature ports.

**Historical old-main provenance:** the pinned UP2 2.0.0 `old-main` subtree (`534107f09cf3b3ade3b0a29057ef3a5b63389e69`) remains recorded in `UP3_REFERENCE_LOCK.json` because several creatures already integrated into UP3 came from it and CI may still use it to validate those existing ports. It is historical provenance and a read-only comparison source only. It is **not** an authorized source for any new creature port. Do not rewrite, remove or disturb already accepted content merely because its historical source was old-main.

**Never edit `original-mods`:** both source archives are read-only. The old-future-stuff archive is the sole future creature donor.

**Explicit exclusions and pauses still apply:** Bananogmius remains excluded even though residual/incomplete files exist; do not revive it automatically. Coelophysis and Austroraptor remain paused. Eryon remains retired. Dimorphodon remains deferred. These decisions are not overridden by the new donor-source rule.

**PLUSHIES — GLOBALLY PROHIBITED:** Do not add plushie items, blocks, kits, drop hooks, mob interfaces, renderers, recipes, registrations, tags, models, textures or any other plushie content anywhere in UP3. The Cotylorhynchus Plushie/Kit experiment was explicitly rejected and completely removed. Do not restore it from an earlier commit, donor archive or stale document.

**AP:** Mosasaurus remains the existing AP replacement for Prognathodon. The user has separately authorized Triceratops and Tyrannosaurus from pinned AP commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`; no other AP species or systems are authorized.

## 3. Current work order

1. **Mosasaurus / Woolly Mammoth / Ichthyosaurus — accepted:** Build #311 passed CI and the developer subsequently confirmed all three in-game.
   - **Mosasaurus** from AP only, pinned source 34c67daacb9e93ccbd1aaceec12a53b13e608fda. Preserves bite/grab, held-target rendering, leap, aquatic movement, idle animations, embryo, Spawn Egg and Surge Fossil recipe. The uploaded UP2 1.4.3 JAR is authoritative for water movement: 4-degree look control, the JAR's body-turn parameters and vanilla WaterBound navigation. AP bite/grab and current UP3 attack behavior remain unchanged.
   - **Woolly Mammoth** from pinned UP2 2.0.0 old-main, subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69. Preserves herbivore food, baby panic/wander/follow-parent, breeding/variant inheritance, baby scale, original model/animations, sounds, Spawn Egg, Molar Fossil and Embryo.
   - **Ichthyosaurus** from the same pinned UP2 2.0.0 old-main snapshot. Preserves schooling, swimming/deep-water behavior, leap, underwater player riding and dash, passenger water breathing, roll animations, sounds, Spawn Egg, Fish-Reptile Fossil and Embryo. Taming uses the basic vanilla wolf pattern: one bone consumed per survival attempt, a 1-in-3 success roll, smoke on failure and hearts on success, with no taming cooldown. Fish buckets are not accepted.
   Build #286 (run 46261314027) failed at compileJava only because AP's GRAB_END pose calls lacked a Pose adapter in UP3Poses. The source correction is included in the current combined source update. The combined update passed exact-HEAD Windows CI in Build #311. The developer has since confirmed client loading and in-world behavior for all three; treat them as runtime-accepted unless a regression is reported.

2. **Three-mob runtime acceptance:** completed by the developer. Do not schedule more testing or changes for these mobs unless a regression is reported.

3. **Hesperornis — accepted with a known minor limitation.** The user says its egg and other functionality work, but sideways walking can produce a brief whole-body snap. Do not spend further time trying to fix it; keep this as a known limitation unless explicitly reopened.

4. **Ammonite and Tranquility — closed.** The user confirmed Ammonite works without bugs and Tranquility was fixed earlier and works. Do not reopen either issue.

5. **Kimmeridgebrachypteraeschnidium — far-future reserve.** Do not schedule it in the near-term port queue.

6. Continue to keep source integration, exact-HEAD CI, dedicated-server/client loading and user in-world acceptance as separate evidence states.

7. **Cotylorhynchus and Henodus — developer-confirmed ready/in-game accepted (2026-12-06):** Cotylorhynchus has the approved donor Rotund Fossil, Grog content and hatchable egg. Henodus remains limited to its donor Spawn Egg; the target-only Fossil/Egg experiment stays removed. The current feature-branch Build #166 passed CI and the developer confirmed both species working in-game. Dedicated-server-only startup remains a separate check. The global no-plushie rule remains absolute.

8. **Current combined AP / Triceratops work:** Tyrannosaurus and Triceratops are both active on `port/tyrannosaurus-ap`; do not create a separate Trike branch. Tyrannosaurus assets/implementation use AP commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`. Triceratops visuals and retained animation definitions use the AP assets, while its gameplay AI and sound behavior must match the Alpha donor inside `ABSOLUTELYNOTXine/UP-old`. The current Trike combat corrections are provisional and do not establish full Alpha parity. Audit the complete Alpha goal/target-goal set, priorities, controls, movement speeds, state lifecycle and sound triggers before marking the Trike port complete.

## 4. Current implementation and verification state

### Recount of the UP2 2.0.0 34-species migration set — 2026-12-03

The denominator is the **34 actual mob species** represented by 36 new active UP2 2.0.0 entity registrations compared with UP2 1.4.3. The two non-species registrations are `arthropleura_part` (multipart helper) and `austroraptor_egg` (supporting egg entity).

<badge color="success">24 / 34 directly integrated (70.6%)</badge>

The following 24 species from that exact 34-species set have active UP3 entity registrations and connected entity/model/renderer implementation:

1. Ammonite
2. Ampyx
3. Aquilolamna
4. Arthropleura
5. Brontoscorpio
6. Cameroceras
7. Concavenator
8. Cotylorhynchus
9. Cryptoclidus
10. Giant Campanile
11. Henodus
12. Hesperornis
13. Hynerpeton
14. Ichthyosaurus
15. Leedsichthys
16. Lorrainosaurus
17. Nihohae
18. Pachyrhinosaurus
19. Rhizodus
20. Saltopus
21. Setapedites
22. Therizinosaurus
23. Thylacine
24. Woolly Mammoth

**6 species from the 34 remain unported:**
- Gastric Brooding Frog
- King Lingcod
- Lingcod
- Shringasaurus
- Spike-Toothed Salmon
- Tusoteuthis

**4 of the original 34 are not in the active port set:**
- Antarctopelta (removed)
- Austroraptor (paused)
- Dire Wolf (removed)
- Prognathodon (excluded; replaced by Mosasaurus)

**Prognathodon replacement accounting:** Mosasaurus is already integrated from the separately authorized AP source and occupies Prognathodon's former content slot. It does not count as a direct UP2 2.0.0 donor port. Therefore the strict donor-port count is **24/34**, while the intended roster has **25/34 slots represented** when the Mosasaurus substitution is included (73.5%).

Three additional integrations sit outside the original 34 denominator:
- **Anurognathus** — separate historical `old-future-stuff` port.
- **Coelophysis** — existing historical integration, currently paused.
- **Mosasaurus** — AP replacement for Prognathodon.

That makes **27 ported species integrated into UP3 overall** when counting the 24 direct members of the 34 plus these three separate integrations. This is a source-integration count, not a claim that all 25 have individually completed client, dedicated-server and in-world acceptance.

**Latest code/build validation:** Cotylorhynchus and Henodus core passed Build #377. After the rejected Plushie/Kit experiment and resource cleanup, the donor-alignment acquisition correction passed exact-HEAD Build #393 (Actions run `47146488386`, tested source `feddaafe3403f49c70841e8a5adc15108723164c`) on GitHub-hosted `windows-2022` / Java 17. The later active feature-branch Build #166 passed DataGen, strict resource validation, Forge compilation, packaged-resource checks and artifact upload; the developer then confirmed both species ready and working in-game on 2026-12-06. Dedicated-server-only startup remains a separate gate.

**Other project-state distinctions:**
- Austroraptor is paused and not counted as ported.
- Coelophysis remains integrated but paused; it is outside the 34-species set.
- Bananogmius is excluded because the donor implementation is incomplete; it is outside the 34-species set.
- Eryon is retired; Dimorphodon is deferred; neither belongs to the 34-species set.
- Kimmeridgebrachypteraeschnidium remains a far-future reserve.

Source-integrated does not mean runtime-accepted. Preserve the separate evidence gates: source integration, exact-HEAD CI, JAR/package checks, dedicated-server startup, client/model bake, and user in-world acceptance.

### Current Arthropleura build state

Exact-HEAD Build #79 (run `45079994139`) passed on GitHub-hosted `windows-2022`, Java 17, source HEAD `d543e1868092f81f7fac3d47840a8a0d431b3add`.

- Private test Release: [UP3 Forge 1.20.1 test build #79](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45079994139-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- Main JAR SHA-256: `74a6a4313183b9c43099a89ff3c9be1511efd6a38076c396aa9434c98756f49c`.
- All-in-one JAR SHA-256: `b1afe0c88481a0e264361e7067efd72af768c3d6f2dce9eec88a7e4957e3e2b1`.
- Supporting audit: [MODEL_TEXTURE_PAIR_AUDIT.json](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/MODEL_TEXTURE_PAIR_AUDIT.json) and [DISTRIBUTABLE_SHA256SUMS.txt](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt).

The CI gate verified 12 model/renderer pairs (14 tracked models, including the Arthropleura multipart head/body/tail set), 10 source files against the pinned donor after documented Forge 1.20.1 normalization, five 128x128 variant atlases, all 17 locked Arthropleura resources, DataGen, strict resources, UV bounds, Forge compilation and packaged JARs. This verifies source/build/resource/package acceptance only.

Still pending: dedicated-server startup and multipart entity lifecycle/synchronization; Forge client launch and all three model-layer bakes; five-variant segment rendering, frustum behavior, animations and audio; AI, feeding, mounting/boost, collision/damage forwarding and save/reload behavior. No in-world acceptance has yet been recorded.

### Current Cryptoclidus build state

The previous downloadable build, run 45015849915, tested pre-fix source HEAD a67862b95a836c582b90e527d05491e246b7eaff and failed at compileJava. Its five unresolved-symbol diagnostics came from three causes, all now corrected:

1. `Cryptoclidus.java` imports `SmoothAnimationState` from the actual target package `com.barlinc.unusual_prehistory.utils`.
2. `Cryptoclidus.java` uses Forge 1.20.1 `BlockPathTypes.WATER` instead of donor-side `PathType.WATER`.
3. `CryptoclidusGlowLayer.java` now uses the target model RGBA render overload and no longer imports absent `UP2ColorUtils`.

The species was also compared against the pinned donor across AI/targets, controls/navigation, inherited amphibious behavior, model/UV, animations, renderer, sounds, entity/items/attributes, item tags, recipe, advancements and Paleopedia. Detailed results and donor absences are in `UP3_CRYPTOCLIDUS_PORT_AUDIT.md`.

Full downloadable build #19, run `45030104648`, completed successfully on exact source commit `7496723cba28ee2d437b7bf59e49e0ac5be26518`, using GitHub-hosted `windows-2022`. It passed the strict source-pair gate, generated-resource verification, strict JSON/resource validation, broad UV audit, Java 17 Forge build, AP compatibility compile, JAR inspection, checksums and private Release publication. The `runData` Gradle daemon exited after all providers and HashCache completed; the workflow verified generated outputs on disk and continued. The Cryptoclidus body and glow assets were then confirmed byte-for-byte inside the JAR. Source commit `6827c16822962bce65088b3d61bd817dc87d39ba` adds mandatory renderer-layer wiring tests and a post-package check for every manifest PNG in each distributable JAR. Build #21 (run `45033353207`) completed successfully on GitHub-hosted `windows-2022`; the strict renderer-layer wiring and post-package texture-byte checks passed. Its tested source commit was `6827c16822962bce65088b3d61bd817dc87d39ba`. Cryptoclidus client rendering and dedicated-server runtime acceptance remain open.

Content clarification: the donor has a spawn egg, `cryptic_fossil` and `cryptoclidus_embryo`. The embryo is the revival item classified as an egg; there is no Cryptoclidus placed egg block or throwable egg entity. The four donor Mesozoic fossil archaeology rarity tables do not list `cryptic_fossil`; do not invent a drop weight. Archaeology loot-table work remains deferred to the final archaeology stage.

### Lorrainosaurus state

Lorrainosaurus source integration and the latest land-pursuit source changes are present. The exact Lorrainosaurus test build run 45013454622 succeeded on earlier commit 43efb0cb23d8504f489c7aa33ac4861e366e082d, before the Cryptoclidus commits. It does not verify the current branch HEAD.

The user confirmed the corrected Lorrainosaurus texture renders correctly in the Forge client. Preserve its current renderer path, canonical atlas and model UV layout. Land-pursuit, swimming, attack/grab and other behavior checks remain separate runtime tasks.

## 5. CI and runner policy — mandatory

All GitHub Actions workflows use GitHub-hosted windows-2022 runners only.

- Bash steps use shell: bash (Git for Windows).
- PowerShell is allowed only for Windows-specific process handling.
- Never use Ubuntu, Linux, WSL2, self-hosted runners or local runner infrastructure.
- Do not reconfigure workflows or runners unless explicitly requested.
- Do not touch UP3_TEST_BUILD.flag unless a build is deliberately requested.
- The normal downloadable test build is .github/workflows/up3-test-build.yml, triggered by its flag or manual dispatch.
- A successful build proves compilation/packaging only, not correct client rendering or gameplay.

When a fresh build succeeds, give the user the direct downloadable JAR asset link, not only the Actions run page. Never claim that a new artifact exists unless the exact Release asset has been verified.

## Hesperornis acquisition extension — source and Build #284 CI verified; runtime pending

Historical `old-future-stuff` contains the Hesperornis egg PNG only as orphan art; no egg entity/block or hatch lifecycle is available. UP3 registers it as a plain item and restores the historical Fossilized Footprint relic (66–237 MYA), adds the footprint to Mesozoic archaeology, and connects Footprint → Hesperornis Egg through the Transmogrifier (1 XP / 1,200 ticks). Item models, localization, tags, recipe mapping and Creative Tab entries are included. Do not claim the egg can be placed, thrown or hatched.

## 6. Rules for every port and audit

- Read the complete donor species implementation and all dependencies before changing code.
- Audit its AI goals, target filters, attack transitions, movement/navigation, state synchronization, attributes, dimensions, breeding/variants, sounds, model/animations and all acquisition/content links.
- Treat registrations, class names, method names and resource filenames as navigation aids, not proof of behavior.
- Treat user observations and diagnoses as investigation leads, not as proven root causes or acceptance evidence. Do not automatically agree with, dismiss or repeat a user's conclusion. Independently inspect the exact live source, compare it with the pinned donor, trace inherited behavior and distinguish confirmed code differences from hypotheses and runtime-confirmed results.
- Do not claim source parity from method-name or API-name normalization alone. Check the effective values, call paths, control flow and which conditions actually execute each branch.
- Compare inherited base behavior, not only the species subclass.
- Preserve donor behavior and constants except for necessary Forge 1.20.1 API adaptation or a confirmed/documented donor defect.
- Keep compatibility changes species-local unless a shared change has been audited against every dependent species.
- Do not fabricate fossils, eggs, placed-egg systems, loot, drops, recipes, spawn rules, sounds or mechanics. Record donor absence explicitly.
- Keep source parity, compile/resource validation, dedicated-server startup, client model bake/rendering and actual in-world behavior as separate evidence states.
- Never call a mob runtime-verified merely because its class, registration, model, resource JSON or JAR entry exists.
- Keep commits small and focused. Do not modify code during a documentation-only task.

For model/texture work, UP3_UV_MAPPING_RULES.md is the current formula reference. The original renderer ResourceLocation is the source of truth for the atlas path; do not redraw or remap donor models by eye.

## 7. Current documentation map

Read in this order:

1. AI_START_HERE.md — authoritative current state and policies (this file).
2. docs/UP3_DEVELOPER_HANDBOOK.md — repository structure, Forge basics, source/port rules and build workflow.
3. UP3_NEXT_PRIORITY.md — exact current species/system order.
3. UP3_PROJECT_PROGRESS.md — current integration and pause/defer counters.
4. UP3_PORT_STATUS.md — source-integration and build status.
5. UP3_MOB_CONTENT_AUDIT.md — full 49-mob source, model/renderer/animation, texture, sound, clutch/fossil, recipe/tag, Creative Tab and Paleopedia audit.
6. UP3_RUNTIME_AUDIT_TASKS.md — current outstanding QA gates.
7. UP3_ANUROGNATHUS_PORT_AUDIT.md — historical donor source, UP3 implementation and explicit behavior boundary.
8. UP3_CRYPTOCLIDUS_PORT_AUDIT.md — current Cryptoclidus implementation and donor comparison.
9. UP3_ARTHROPLEURA_PORT_AUDIT.md — Arthropleura donor comparison, content boundary and open acceptance gates.
10. UP3_KIMMERIDGE_PORT_AUDIT.md — current target versus pinned UP2 2.0.0 wall-attachment and life-cycle behavior.
11. UP3_REFERENCE_LOCK.json
12. UP3_UV_MAPPING_RULES.md
13. UP3_TRICERATOPS_TYRANNOSAURUS_ANIMATION_AUDIT.md — 40-clip source inventory and model-wiring facts.
14. docs/UP3_ANIMATION_LAB_SPEC.md — standalone animation-preview project requirements.

UP3_HANDOFF.md is only a pointer to this file. UP3_MIGRATION_LOG.md, UP3_MIGRATION_AUDIT.md, UP3_RESOURCE_AUDIT.md and UP3_RUNTIME_TEST_FINDINGS.md are historical technical records; their old branch names, counts, priority orders, runner notes and pending/successful build statements are not current status unless independently confirmed against live main and Actions.

General AP preparation documents are technical references, not permission for a general AP merge. Current AP content authorization is Mosasaurus (already integrated), plus the separately authorized Triceratops and Tyrannosaurus from the pinned commit. The latest explicit task selects Tyrannosaurus first. Every other AP species/system remains deferred.

## 8. Documentation maintenance

After a source, build or runtime milestone, update the appropriate current status document in the same focused commit. Put historical detail in the migration/resource journal, but keep the current status and next action only in the authoritative documents above. Do not append a new contradictory "current state" section to the bottom of an already stale file.

Antarctopelta is removed from the active UP3 target. The former mob and UP3-only revival experiment are historical and must not be restored implicitly. See the historical audit documents only when investigating the deletion.


## Coelophysis combat implementation

See `UP3_COELOPHYSIS_COMBAT_AUDIT.md` for the species-local target rules, randomized tail-whip implementation, damage/cooldowns, animation wiring and remaining verification gates.
