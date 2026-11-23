# UP3 outstanding runtime and acceptance tasks

**CURRENT CORRECTION — 2026-11-24:** The user reports Austroraptor's ordinary wandering still fails on Build #133. The build passed compilation/package checks; this is not runtime acceptance. Do not mark the wander task complete. The prior local MoveControl's no-target branch already delegated to `super.rotateBody()`, so its later removal does not explain the un-targeted wander defect. Root cause is unresolved.


Last reconciled: 2026-11-23  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Working branch: main  
Pinned donor: UP2 2.0.0 source subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69 (original-mods, read-only)

This is the current actionable QA list. Old dated observations and historical checkboxes were removed; see UP3_RUNTIME_TEST_FINDINGS.md for archived user-log evidence.

## Acceptance rules

Track each of these independently:
1. Donor/source behavior comparison.
2. Exact-HEAD DataGen, strict resource checks and Java/Forge build.
3. Packaged JAR inspection and checksums.
4. Dedicated-server startup/common-Mixin smoke.
5. Forge client startup and model-layer bake.
6. In-world interaction, AI, animation, movement and rendering.

Passing one gate never implies another has passed. Never mark a test complete without a current exact-commit build or user-side evidence matching the test.

## P0 — unblock Cryptoclidus

- [x] Fix the five compiler errors from run 45015849915: correct `SmoothAnimationState` package, Forge `BlockPathTypes`, and target RGBA glow render overload (source commits `becd958d5d81b7b1a5cb5a4e984d9b13b82a1d8a`, `e75f3f812fd1a8e147c2b5aeefcd6c9435a3d692`).
- [x] Compare entity and inherited amphibious base, controls, goals, navigation, model/UV, animations, renderer, resources, registrations and content links against the pinned donor; no further Cryptoclidus-specific NeoForge-only behavior code was identified.
- [x] Build #17 (`45023962694`, source HEAD `7f92de13cda0269a6a3563248f9400d5e2c31dfc`) completed the Java 17 Forge build, DataGen, generated-resource checks, broad UV diagnostics, AP compatibility compile, JAR inspection and checksums. It predates the corrected Cryptoclidus atlases and the strict per-species pair gate.
- [x] Exact-current-HEAD build #19 passed after the corrected Cryptoclidus atlas pair and strict model/renderer/atlas gate. Run `45030104648`, HEAD `7496723cba28ee2d437b7bf59e49e0ac5be26518`, GitHub-hosted `windows-2022`; direct JAR and checksum assets are present in the [private build #19 Release](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45030104648-attempt-1). The DataGen daemon exited only after all providers and HashCache completed; on-disk generated-resource validation passed before the workflow continued.
- [ ] Dedicated-server startup and common Mixin smoke.
- [ ] Forge client launch, Cryptoclidus model-layer bake, no missing registry/attribute/model/resource errors.
- [ ] Spawn egg: adult/baby dimensions, health, hitbox and render.
- [ ] Daylight player acquisition/pursuit and target filters for squid, glow squid, cod and tropical fish.
- [ ] Night behavior: player aggression disabled and donor land-gathering behavior active.
- [ ] Day/night water transitions and preferred water depth/surface conditions.
- [ ] Piscivore temptation, breeding and offspring variant inheritance.
- [ ] Attack wind-up sound, donor attack timing, strike range and damage.
- [ ] Cryptic Fossil transmogrification to one embryo, donor XP/time, egg-tag classification and revival.

Donor boundary: Cryptoclidus has a spawn egg and `cryptoclidus_embryo` revival item, but no placed egg block or throwable egg entity. The four donor Mesozoic fossil archaeology rarity tables omit `cryptic_fossil`; do not invent a drop or weight during this species pass. Archaeology loot-table integration remains deferred.
- [ ] All custom idle/hurt/death/attack sounds and frog-derived step sounds.
- [ ] Emissive glow layer and corrected body/glow texture alignment under bright and dark lighting.
- [ ] Paleopedia entry, icon/render textures, obtain/revive advancement and recipe-mapping unlock chain.

## P1 — Lorrainosaurus

- [x] User confirmed the corrected Lorrainosaurus texture renders correctly in the Forge client. Preserve the verified renderer path, canonical atlas and model UV layout; see UP3_UV_MAPPING_RULES.md.
- [x] The Lorrainosaurus-only downloadable build for source HEAD 43efb0cb23d8504f489c7aa33ac4861e366e082d passed in run 45013454622.
- [ ] Rebuild the current full source HEAD after Cryptoclidus compile fixes; the earlier build does not include Cryptoclidus.
- [ ] Test land pursuit against stationary and sprinting players, corners and obstacles; check for in-place turning, sideways movement or starting attacks too far away.
- [ ] Test heading correction and turning when a player circles around it.
- [ ] Verify bite range/damage and grab eligibility, held-target sync, mouth positioning, periodic damage, underwater carry, release and cleanup.
- [ ] Verify land/water transitions, deep/mid/shallow swimming and stationary water-idle vertical stability.
- [ ] Recheck feeding, healing, baby growth, Eepy wake-up, kill-heal and breeding/variant inheritance.
- [ ] Check spawn egg, embryo/fossil recipe, recipe unlock and Paleopedia acquisition in game.

## P1 — Arthropleura (Build #79 passed; runtime acceptance pending)

- [x] Full root/segment source, model, animation, renderer and rider-layer comparison against pinned UP2 2.0.0 donor, including all species dependencies.
- [x] Compare and compensate inherited `PrehistoricMob` behavior differences locally: donor food interactions for non-edible Dirt/Mushrooms; donor Eepy cooldown damage behavior; disable target-only auto-eating; donor baby walk-animation speed and Eepy particle position; donor rider yaw behavior; donor vanilla body rotation control. No shared controller/base class was changed.
- [x] Preserve Arthropleura's own donor `isPushable() == false` override; no conflicting compatibility override remains.
- [x] Restore missing `SaddlelessItemBasedSteering.getBoostProgress()` from donor; preserve the helper's existing boost timing/math.
- [x] Integrate Spawn Egg, Forcipule Fossil, Brown Mushroom on a Stick, item/entity tags, sounds, model layers, renderers, creative-tab entries and Paleopedia page.
- [x] Lock 19 actual donor resources by Git blob SHA-1 and size for Windows CI restoration.
- [x] Exact-HEAD Build #85 (run `45179100900`, source HEAD `d0e6da1ec469b405c2d5672a369afb1d12d99e82`) passed before the target egg extension on GitHub-hosted `windows-2022`, Java 17: pinned donor identity, asset restores, strict multipart model/renderer/atlas/UV and source-parity gates, DataGen/generated resources, strict JSON/model/sound validation, exact ModelPart UV audit, Forge compilation, JAR inspection/checksums, Actions artifact upload and private Release publication.
- [ ] The egg extension is newer than Build #85 and still needs an exact-HEAD build and runtime acceptance.

- [ ] Dedicated-server startup and common Mixin smoke; spawn from Spawn Egg and verify root entity attributes/size/health.
- [ ] Verify 3–7 multipart body segments spawn, remain linked to the correct head, maintain order and synchronize IDs/UUIDs.
- [ ] Verify donor multipart spacing, not a constant interval: new links begin at `0.9 × living scale`; every server tick uses the original `1.35 × scale` base offset, final-link `0.19 × scale` shortening, smoothed `prevHeadSpeed` (`Mth.lerp(0.5D, ...)`) and clamped acceleration/index adjustment (`speedDelta * 6`, `1 + index * 0.08`). Compare head/body and every body/body interval against the pinned UP2 2.0.0 original during spawn, acceleration, steady movement, deceleration and stopping.
- [ ] Save/reload, chunk unload/reload, dimension transfer, death/removal and entity cleanup: no detached, duplicated or orphaned parts; verify the root's donor-backed `Variant`/`Segments` values and every part's head/front/back UUID chain. The root NBT overrides intentionally match the donor and do not call `super`; do not add parent serialization casually because UP3's parent variant system also uses the `Variant` key.
- [ ] Forge client startup and model-layer bake for head/body/tail; verify each segment selects body vs tail model correctly and is not culled when the head/adjacent segment is outside the frustum.
- [ ] Verify all five variants (royal, crimson, golden, scarab, trilobite) render consistently on the root and every segment; check atlas alignment/UV and full walk/idle/Eepy/sit animations.
- [ ] Test natural AI: wandering path shape, panic response, temptation using Dirt/Mushrooms and rider-control item, feeding/healing, baby growth and Eepy/sitting transitions.
- [ ] Test mounting and steering: Brown Mushroom on a Stick in main hand and offhand, forward/look steering, boost start/duration/cooldown, speed/turn easing, item damage and conversion to Fishing Rod on break, dismount and remount.
- [ ] Verify rider pose/position, player head-look while mounted and smooth segment passenger positioning; ensure target's generic rider clamp does not restrict the donor's view.
- [ ] Turn continuity: compare smooth segment rotation and dynamic multipart spacing against the pinned donor. Test sharp 90-degree turns, tight reversals and turning in place; every segment must retain smooth following with no first-segment pitch/yaw snap. Compare the complete chain against donor behavior, adult and baby.
- [ ] Entity dimensions: verify the root retains the donor's 1.5 x 0.75 dimensions and every part retains its donor per-segment living-scale calculation. Do not expect or add 0.5-block/2/3 vertical hitbox scaling.
- [ ] Collision behavior: verify root and parts retain donor `isPushable() == false`, no self-collision, and no unwanted multipart displacement. Do not test for half-slab support.
- [ ] Recheck rider attachment, steering and dismount against the exact Build #79 offsets; there must be no passenger-height multiplier or extra dismount-height compensation.
- [ ] Verify collision, damage forwarding from segments to root, no self-collision, invulnerability to fall/in-wall damage, water floating and step/jump behavior.
- [ ] Verify ambient/hurt/death/step sounds, all donor audio variants, Forcipule Fossil classification, Spawn Egg and Brown Mushroom item models, creative tab and Paleopedia mapping/page.

Target-only Arthropleura egg extension (separate from donor parity):
- [ ] Confirm `forcipule_fossil` produces one `arthropleura_eggs` item in the Transmogrifier, with the recipe registered as 1.0 XP / 1,200 processing ticks.
- [ ] Place the egg on dirt-family blocks, podzol, grass block, moss block, mud/packed mud and the mod's `MOSSY_DIRT`; confirm placement is rejected on stone and other non-whitelisted surfaces.
- [ ] Break/replace the supporting block and confirm the egg is removed rather than left floating.
- [ ] Confirm all three scheduled hatch phases complete (~24,000 ticks total; ~12,000 on existing accelerators such as moss, hay or wool) and spawn baby Arthropleura with normal egg/owner handling.
- [ ] Confirm the clutch drops itself, appears in the creative tab, Paleozoic egg tag and Paleopedia, and unlocks the new `revive_arthropleura` advancement.

Donor boundary: the pinned donor registers **Arthropleura Spawn Egg** and **Forcipule Fossil**, not a laid-egg item/block, throwable egg, embryo or revival recipe. The two egg PNGs are unregistered donor artwork there. The `recipe_mappings/arthropleura` tag contains the Spawn Egg and Forcipule Fossil for Paleopedia unlock only; it is not a Transmogrifier recipe. There is no donor natural-spawn registration or Arthropleura revival advancement. The egg workflow above is an explicit UP3 target extension and must not be counted as donor parity.

## P1 — prior source-integrated species runtime QA

The following species have source integrations but their complete in-world behavior/render/resource matrix is not accepted merely from source presence:

- [ ] Antarctopelta: health loss and hurt sound on valid survival melee hit; state interruption; separately confirm no retaliatory melee goal (this absence matches the donor).
- [ ] Aquilolamna: water steering, pitch/yaw, path following, deep/mid/shallow water behavior.
- [ ] Ampyx and Setapedites: water crawling, idle, movement, collision and render.
- [ ] Saltopus: normal land movement, random leap behavior and smooth navigation stability.
- [ ] Nihohae: aquatic movement/breach, day/night, feeding/boat behavior, breeding and donor no-drowning-on-land behavior.
- [ ] Hesperornis: land/water navigator switching, swimming, panic/target behavior, dimensions and animations.
- [ ] Hynerpeton: reduced water movement speed, land/water transitions, basking, bucket capture/placement with ownership/pacification, raft-egg placement/incubation pause/bubble acceleration/hatching.
- [ ] Verify spawn/acquisition content, models, animations, sounds, subtitles, Paleopedia, creative-tab entries and resource links for each applicable species.

## P1 — Transmogrifier and prior user-reported issues

- [ ] Test the Transmogrifier block from all four horizontal orientations, inactive/active states and item rendering in inventory, hotbar, hand and creative tab.
- [ ] Test the Transmogrifier screen separately; item gui_light does not validate screen lighting/background.
- [ ] Reproduce the previously reported Antarctopelta hit-response issue and record health/sound/state independently from retaliation behavior.

## P2 — shared regression and world QA

- [ ] Run current exact-HEAD dedicated server and client builds before broad testing.
- [ ] Open an existing world and create a new world.
- [ ] Save/reload all tested entities and containers; inspect latest.log and crash reports.
- [ ] Audit each retained species' full donor content closure: fossils, spawn/summon eggs, laid eggs where donor-backed, drops/loot, recipe mapping, tags, spawn conditions, sounds, particles, animations, models, textures, language and Paleopedia.
- [ ] Keep every donor-absent feature explicitly recorded; do not fabricate missing content.

Update this file and UP3_PORT_STATUS.md when evidence changes. Add detailed donor/source comparisons to UP3_MIGRATION_LOG.md, but do not append an obsolete priority order or stale build status.

## P1 — Austroraptor (ordinary-wander defect unresolved; Build #133 passed compile/package only)

- [x] Exact-HEAD build #27 (run `45043892836`, source HEAD `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`) passed on GitHub-hosted `windows-2022`: donor subtree lock, 17 exact binary assets, strict model/renderer/atlas/UV source-pair gate, DataGen/generated resources, strict JSON/model/sound validation, exact ModelPart UV audit, Forge build, AP compatibility compile, JAR structure/checksums, Actions artifact upload and private Release publication. Main JAR: [build #27](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45043892836-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- [x] Exact-HEAD build #40 (run `45061498187`, source HEAD `3d320eb65db2eeca76a4c2e2cf4607155e288ca5`) passed donor identity/assets, strict model/renderer/atlas/UV checks, DataGen/generated-resource verification, strict resources, Forge build, JAR/checksum validation and private Release publication on GitHub-hosted `windows-2022`. It contains the stale-target guard, not the newest wandering-specific steering change. Main JAR: [build #40](${jar}).
- [x] Exact-HEAD build #41 (run `45066376570`, source HEAD `1410516431b7a6319f8223b2e6dd30693fd06717`) passed the full pinned-donor, asset, model/renderer/atlas/UV, DataGen/resource, Forge build, JAR/checksum and private Release workflow on GitHub-hosted `windows-2022`, Java 17. Main JAR: [build #41](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45066376570-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar). SHA-256: `b688703807de1475ae5cda7337cc9b2e0699079879a9a55a64153a6622ca029e`.
- [x] Exact-HEAD Build #133 (run `45281824479`, source HEAD `fd22b720189b0dd22d19f1458f96136379aaa4f3`) passed on GitHub-hosted `windows-2022`, Java 17: donor identity, asset restore, strict model/renderer/atlas/UV source-pair gate, DataGen/generated resources, strict JSON/model/sound validation, exact ModelPart UV audit, Forge build, JAR inspection/checksums and private Release publication. Compile/package success only; the user reports ordinary wandering remains faulty.
- [ ] Dedicated-server startup and common Mixin smoke with Austroraptor entity and throwable egg registrations.
- [ ] Forge client startup, Austroraptor model-layer bake, 128x128 atlas lookup, held-item layer and item model registration.
- [ ] Compare body/neck/head/jaw/crest/eyes/arms/wings/tail/legs texture regions against the source atlas; model geometry and UVs must remain donor-identical.
- [ ] Verify walk/run/swim/fall/bite/fishing/preen/shake/eat/sleep animations, including baby scale and sheared overlay.
- [x] User tested Build #41 in game and confirmed the earlier in-place-spin symptom was fixed on that custom-control revision, with smooth pursuit. This does not validate the current source, which restores inherited donor-equivalent controls.
- [ ] Verify ordinary wandering in game against UP2 2.0.0: Austroraptor follows its active navigation waypoint and holds a constant heading on straight sections, changing yaw only when the path actually turns.
- [ ] Diagnose ordinary wandering against UP2 2.0.0 with matched flat-ground tests. Compare active goal, navigation path node list/index/replanning, `wantedX/wantedZ`, entity `yRot`, `yBodyRot` and `yHeadRot`. The old local controller called `super.rotateBody()` whenever no target existed, so its removal alone is not a sufficient explanation for the un-targeted wander defect.
- [ ] Verify inherited `PrehistoricMoveControl` on straight paths, corners, stop/start transitions, target acquisition and target loss. Confirm there is no species-local target-yaw override, path-node yaw oscillation or in-place spinning; verify pursuit independently.
- [ ] Additional movement edge-case QA: idle player-look, repeated wander completion/restart, short paths, target acquisition, stationary/sprinting-player path transitions, attack wind-up and obstacle turns. Do not treat this expanded check as complete unless those cases are explicitly tested.
- [ ] Verify Austroraptor pursuit on the exact donor cadence: `AustroraptorAttackGoal` requests `moveTo(target, 1.8D)` every AI tick, with no 4–10 tick throttle or last-target cache. Compare stationary and sprinting targets on open ground and around obstacles against UP2 2.0.0.
- [ ] Verify piscivore food temptation, main-hand eating, healing, breeding and variant inheritance.
- [ ] Verify bite wind-up, strike timing/range/damage, sound and attack cooldown.
- [ ] Verify fishing cooldown, in-water fishing position, splash event/sound, vanilla fishing loot, hand placement for piscivore food and ground drops for other loot. Preserve the donor `findWater()` behavior: it returns null outside water.
- [ ] Verify shearing with adult only, 4–8 feathers, saved sheared timer, hiss/idle sound switch and hated-player target filter.
- [ ] Verify spawn egg and throwable egg, including baby spawn, item consumption, spawn criteria and the generic rare multi-baby behavior.
- [ ] Verify Gracile Fossil classification, egg tag membership, transmogrification recipe (1 XP / 1200 ticks) and recipe-mapping tag.
- [ ] Verify all donor Austroraptor audio resources and subtitles, including the idle subtitle ("Austroraptor chirps"); the donor has no dedicated step sound.
- [ ] Verify Paleopedia icon and creative-tab item placement. Do not add a dedicated revival advancement or natural-spawn rule absent from the pinned donor.
