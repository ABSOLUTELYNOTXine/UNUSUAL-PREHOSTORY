## Current user-reported regressions — 2026-11-26

- [ ] Ammonite: verify all five new data records select the corresponding existing model and texture; check school separation and persisted variant ID after save/reload.
- [ ] Hesperornis: verify orange-default/red selection, renderer texture and persisted variant after save/reload.
- [ ] Hesperornis Egg: verify the Talpanas-style item throw, projectile renderer, hit particles and baby Hesperornis spawn on impact. It is not a placeable egg.
- [ ] Hesperornis ground wandering: verify the new species-local vanilla `BodyRotationControl` prevents abrupt whole-body yaw snaps while keeping sleep/sit look suppression; source correction and regression assertion are present, but exact-HEAD CI and in-world acceptance are pending.
- [x] Footprint Fossil source: common rarity removes blue title formatting; generated display name is "Footprint Fossil"; age NBT and gray MYA tooltip are retained. Exact-HEAD Build #224 passed; item display/tooltip runtime verification remains pending.
- [ ] Tranquility: compare the active client effect path with the user's working JAR and verify the restored post-processing shader loads while the effect is active and is removed when the effect ends. `ClientProxy.clientInit()` registers the `ClientForgeEvents` instance; do not assume the event listener is unregistered.

**CURRENT BUILD — 2026-11-28:** Build #231 (run 46140324323, exact source `55cc44f823cb3d2fbdc45770181ef778810cfc47`) passed on GitHub-hosted `windows-2022` / Java 17. Coelophysis combat tests passed 7/7; user-reported regressions passed 5/5; strict model/renderer/atlas validation passed 27/27; packaged-texture checks 5/5; UV tests 5/5. DataGen, strict resource checks, Forge build, JAR/checksum verification, Actions artifact upload and private Release publication all passed. In-world client/server acceptance remains open. Bananogmius remains excluded, Dimorphodon deferred and Eryon retired.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46140324323
- Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46140324323-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

Last reconciled: 2026-11-28  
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

## P1 — Coelophysis return to active work (2026-11-26)

- [x] Source-reviewed the existing Coelophysis entity, shared `PrehistoricMob` state, generic `AttackGoal`, panic/target goals, model and both historical tail-whip definitions before adding species-local combat.
- [x] Added passive prey selection for rabbits only; removed Coelophysis' use of the shared Dromaeosaurus target tag so no other species' targets change.
- [x] Added player retaliation only through `HurtByTargetGoal` after the player is the last attacker; creative/spectator players and baby, tamed or pacified Coelophysis are excluded. The existing panic goal remains active for non-player damage.
- [x] Connected both synchronized attack states to `TAIL_WHIP_BLEND1` and `TAIL_WHIP_BLEND2`; attacks are randomly selected, with one server-side hit at tick 3, 17-tick animation duration, distinct damage/knockback/recovery and a 32-block player chase limit.
- [x] Developer-supplied 128x128 `coelophysis.png` and `coelophysis_eepy.png` atlases; Build #204 verified their renderer wiring and package inclusion.
- [x] Exact-HEAD Build #209 and distributable package verification passed; all five focused Coelophysis combat regressions passed.
- [ ] Dedicated-server startup, Forge client model bake/animation playback and in-world rabbit hunting, player retaliation, hit range/damage and attack randomization.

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
- [x] Exact-HEAD Build #158 (run `45491828173`, source HEAD `bcb6f2349944ab0f27f52bc4e2285910b4411418`) passed strict donor parity, egg-hatch lifecycle regression tests, DataGen, strict resources/UV, Forge compilation, JAR checksums, Actions artifact upload and private Release publication.
- [ ] The egg extension still needs in-game confirmation: hatch a clutch through all three phases and verify complete 3–7-part Arthropleura creation across all five variants.

- [ ] Dedicated-server startup and common Mixin smoke; spawn from Spawn Egg and verify root entity attributes/size/health.
- [ ] Verify 3–7 multipart body segments spawn, remain linked to the correct head, maintain order and synchronize IDs/UUIDs from a ground-laid egg as well as normal Spawn Egg/spawn paths.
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

## Accepted — Anurognathus

- [x] Build #145 (run `45466586505`, exact source HEAD `f6df2be0063b9e021078c23270bdcf2bf6e29be8`) passed all source/resource/UV/Forge/JAR gates.
- [x] User confirmed that Anurognathus works correctly in game after the final nighttime-only YAWN update (2026-11-24). Its in-world behavior is accepted.
- [ ] Dedicated-server startup has not been separately reported; keep it within the shared dedicated-server smoke checks rather than treating the client/in-world report as server evidence.

## P1 — Kimmeridgebrachypteraeschnidium UP2 2.0.0 behavior update (not yet implemented)

Source audit: `UP3_KIMMERIDGE_PORT_AUDIT.md`. These are post-port runtime checks; they are not claims that the new code already exists.

- [ ] Adult flight-to-wall approach: attach only to sturdy vertical block faces; confirm renderer alignment to each horizontal face normal and correct approach/attachment transition. Floors and ceilings are not valid donor attachment faces.
- [ ] Attachment lifecycle: stationary attached state, synced face/position/attached flag, detach on damage, target acquisition, invalid support face and donor timeout; verify re-flight and randomized cooldown.
- [ ] Multiplayer and persistence: attachment state/pose synchronization between server and clients; chunk unload/reload and save/reload while attached or approaching a wall; no stuck, rotated or invisible entities.
- [ ] Adult locomotion: donor ground walking, flight navigation, collision/stuck handling, normal landing fallback, panic flight, preening, hover/fly/attached animation transitions.
- [ ] Baby/nymph stage on the same entity type: ground movement, panic/avoidance, food temptation, water-seeking, swimming, no flight and correct automatic transition to the adult stage.
- [ ] Baby/adult rendering: baby model and nymph texture selected from `isBaby()`; adult base/pattern/wing layers and wall-facing orientation remain correct.
- [ ] Bucket interactions and stored data for both life stages; ensure the adult bottle and baby capture behavior preserve names, health, age and appearance.
- [ ] Legacy-world compatibility: existing `kimmeridgebrachypteraeschnidium_nymph` entities and any related item IDs must not be silently orphaned when moving to the donor single entity type.
- [ ] Compare adult/baby dimensions, attributes, step height, water handling and food tags against the pinned donor after Forge 1.20.1 adaptation.


## P1 — prior source-integrated species runtime QA

The following species have source integrations but their complete in-world behavior/render/resource matrix is not accepted merely from source presence:

- [ ] Antarctopelta: health loss and hurt sound on valid survival melee hit; state interruption; separately confirm no retaliatory melee goal (this absence matches the donor). The UP3-only Snow Shovel Fossil → egg extension additionally needs item rendering, block placement, all three hatch-stage renders, incubation timing/acceleration, owner tracking, save/reload and baby hatching checked.
- [ ] Aquilolamna: water steering, pitch/yaw, path following, deep/mid/shallow water behavior.
- [ ] Ampyx and Setapedites: water crawling, idle, movement, collision and render.
- [ ] Saltopus: normal land movement, random leap behavior and smooth navigation stability.
- [ ] Nihohae: aquatic movement/breach, day/night, feeding/boat behavior, breeding and donor no-drowning-on-land behavior.
- [ ] Hesperornis: land/water navigator switching, swimming, panic/target behavior, dimensions and animations.
- [ ] Hesperornis: verify ground wandering reaches changing land waypoints and no longer walks in circles with the standard 90-degree `PrehistoricMoveControl`; also check sharp direction reversals and head yaw. Swimming remains separate.
- [ ] Coelophysis: observe chase → immediate stop → IDLE body/limb pose with one tail-whip overlay; verify it does not switch back to RUN or reselect while the 17-tick clip is active, no horizontal sliding occurs, one hit is applied on attack tick 3 to the locked target if still in reach, and recovery then resumes chase.
- [ ] Hesperornis acquisition extension: verify Footprint Fossil model/texture and randomized 66–237 MYA tooltip; excavate it from Mesozoic rare archaeology loot; verify the Transmogrifier consumes one footprint and outputs one Hesperornis Egg at 1 XP / 1,200 ticks; check item rendering, Creative Tab, Mesozoic item tags and recipe mapping. Then throw the egg and verify the projectile renderer and baby spawn on impact; do not expect a placeable incubation block.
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


## Pachyrhinosaurus — runtime acceptance

- [x] Exact-HEAD Build #158 passed donor/source parity, restored and byte-locked resources, strict model/renderer/atlas/UV checks, DataGen, strict resource validation, Forge compilation and distributable JAR integrity.
- Confirm server startup, Spawn Egg creation, 2.9 × 3.8 entity dimensions and model-layer bake.
- Verify adult headbutt target acquisition, donor reach equation, forward attack box, maximum three targets, damage, shield disable and knockback.
- Verify baby panic/follow-parent, herbivore temptation, six-member herd regrouping and far-herd movement speed.
- Verify land/water movement, swim threshold, adult/baby locomotion, idle, sleep and attack animations, and each sound event.
- Verify breeding, variant inheritance and save/reload. Confirm natural spawn is absent unless a donor spawn rule is added separately.

## P1 — mollusk follow-up corrections (source changed; exact-HEAD build pending)

- [ ] Ammonite schools form only among identical variant IDs; unlike variants in the same 10-block search area must form and maintain separate groups.
- [ ] Verify a school reaches the configured maximum of five, including when mixed variants and the leader occur first in entity-query order; candidate filtering must not waste free slots.
- [ ] Place two established same-variant schools within the 10-block search radius; their leaders must not become followers of one another, and every school member must retain one consistent leader.
- [ ] Remove one or more followers while another remains, then verify the periodic 200-tick recount corrects the exact school size and allows new followers to fill the freed capacity.
- [ ] Verify a follower remains counted at 8–11 blocks while inRangeOfLeader() remains true, then leaves cleanly beyond 11 blocks; the leader's school count must never fall below one.
- [ ] Verify babies can follow an adult leader but cannot become school leaders; save/reload and chunk unload/reload must not leave phantom school counts.
- [ ] Bucket an Ammonite owned by a player, release it, and verify its owner/tame state, variant, age, FromEgg and PacifiedTicks survive the round-trip.
- [ ] Spawn Cameroceras repeatedly and confirm it begins with the donor's crawl cooldown range (800–1599 ticks) and rocket cooldown range (1200–2399 ticks), rather than attempting those transitions immediately.
- [ ] Click each Giant Campanile shell section with both hands and verify the server forwards the interaction to the parent exactly once and validates the sending player.
- [ ] Verify shell-part pick/collision matches the parent, pushing affects the parent, culling does not clip the shell, parts are fire-immune and are never saved as standalone entities.
- [ ] Hit shell sections and confirm the original sound-only response remains: the parent receives no shell-part damage.
- [ ] Test Giant Campanile shell interactions/hit sounds in multiplayer; check packet handling while the player targets different shell sections near the 16-block boundary.
- [ ] Verify Ammonite and Giant Campanile retain explicitly assigned variant NBT through spawn and bucket paths; no second random selection may overwrite it.

Donor-only content note: the pinned Giant Campanile also implements PlushableMob and returns a plushie block item. The target currently has no corresponding Forge plushie infrastructure/registration; keep this visible as an outstanding content gap rather than treating the current multipart code as complete donor content.

- [ ] Verify the Tranquility effect icon renders from textures/mob_effect/tranquility.png and the generated en_us.json contains both its display name and description.
