# UP3 outstanding runtime and acceptance tasks

Last reconciled: 2026-11-22  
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

## P1 — Austroraptor (build #37 passed; first yaw mitigation failed runtime test; path look-ahead replacement pending)

- [x] Exact-HEAD build #27 (run `45043892836`, source HEAD `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`) passed on GitHub-hosted `windows-2022`: donor subtree lock, 17 exact binary assets, strict model/renderer/atlas/UV source-pair gate, DataGen/generated resources, strict JSON/model/sound validation, exact ModelPart UV audit, Forge build, AP compatibility compile, JAR structure/checksums, Actions artifact upload and private Release publication. Main JAR: [build #27](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45043892836-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- [x] Exact-HEAD build #37 (run `45056554389`, source HEAD `8e27df50e06c598cfd2b7afda679e81fbf05cb06`) passed DataGen, strict resource/UV checks, Forge build, JAR checksums and private Release publication on GitHub-hosted `windows-2022`. The user tested its 30-degree/three-tick waypoint reversal filter and confirmed that full-turn yaw swings and lateral jitter still occurred during both wandering and pursuit. The #37 JAR is therefore not an accepted behavioral fix. Release: [build #37](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45056554389-attempt-1).
- [ ] Dedicated-server startup and common Mixin smoke with Austroraptor entity and throwable egg registrations.
- [ ] Forge client startup, Austroraptor model-layer bake, 128x128 atlas lookup, held-item layer and item model registration.
- [ ] Compare body/neck/head/jaw/crest/eyes/arms/wings/tail/legs texture regions against the source atlas; model geometry and UVs must remain donor-identical.
- [ ] Verify walk/run/swim/fall/bite/fishing/preen/shake/eat/sleep animations, including baby scale and sheared overlay.
- [ ] Verify Austroraptor head/body rotation and yaw stability during idle player-look, random wandering, target acquisition, moving-player chase, attack wind-up, path-node transitions and obstacle turns. Current `AustroraptorMoveControl` aims at a 1.25-block look-ahead point along the active path and caps shortest-angle yaw correction at 30 degrees per movement tick. Confirm that normal walking and pursuit no longer jerk left/right or spin, while corners, genuine U-turns and obstacle navigation still work.
- [ ] Verify the 1.20.1 chase-path recalculation interval (4–10 ticks, immediate on one-block target displacement) prevents land-path oscillation without creating noticeable pursuit lag; compare stationary and sprinting targets on open ground and around obstacles.
- [ ] Verify piscivore food temptation, main-hand eating, healing, breeding and variant inheritance.
- [ ] Verify bite wind-up, strike timing/range/damage, sound and attack cooldown.
- [ ] Verify fishing cooldown, in-water fishing position, splash event/sound, vanilla fishing loot, hand placement for piscivore food and ground drops for other loot. Preserve the donor `findWater()` behavior: it returns null outside water.
- [ ] Verify shearing with adult only, 4–8 feathers, saved sheared timer, hiss/idle sound switch and hated-player target filter.
- [ ] Verify spawn egg and throwable egg, including baby spawn, item consumption, spawn criteria and the generic rare multi-baby behavior.
- [ ] Verify Gracile Fossil classification, egg tag membership, transmogrification recipe (1 XP / 1200 ticks) and recipe-mapping tag.
- [ ] Verify all donor Austroraptor audio resources and subtitles, including the idle subtitle ("Austroraptor chirps"); the donor has no dedicated step sound.
- [ ] Verify Paleopedia icon and creative-tab item placement. Do not add a dedicated revival advancement or natural-spawn rule absent from the pinned donor.
