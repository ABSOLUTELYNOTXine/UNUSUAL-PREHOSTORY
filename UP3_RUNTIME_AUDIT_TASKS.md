# UP3 runtime QA and continuation task list

Updated: 2026-11-22  
Target: Minecraft 1.20.1 + Forge 47.x + Java 17  
Authoritative donor: UP2 2.0.0, Minecraft 1.21.1 + NeoForge 21.1.235, Java 21  
Pinned donor snapshot: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/original-mods/Unusual-Prehistory-2-old-main/` (read-only)  
Pinned mirror branch commit: `34c67daacb9e93ccbd1aaceec12a53b13e608fda`; source tree: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`; original import commit: `1130eda9daf841486721cdb4c955009e5c3dadb9` (provenance)  
Working branch: `main`

## Read this before continuing

1. `UP3_HANDOFF.md`
2. `UP3_MIGRATION_LOG.md`
3. This file: `UP3_RUNTIME_AUDIT_TASKS.md`
4. `UP3_RESOURCE_AUDIT.md`
5. `UP3_RUNTIME_TEST_FINDINGS.md`
6. `UP3_MOB_BASE_API_AUDIT.md`

The pinned UP2 2.0.0 donor tree on `original-mods` is read-only. Make changes only on `main`. Do not import NeoForge APIs into the Forge target. Do not claim a feature works because a class, registry entry, model or JSON file merely exists.

## Rules for future AI operators

- Compare behavior against the exact pinned 1.21.1 donor, not against memory, names, class counts or assumptions.
- For each creature, inspect its own `registerGoals()`, all custom goals, target selectors, the inherited base classes, damage handling, attack state transitions and animation consumers. A `HurtByTargetGoal` only selects the attacker as a target; it does not itself pathfind to or damage that target. A high `ATTACK_DAMAGE` attribute does not create an attack goal.
- Keep separate statuses for **source parity**, **successful compile/resource validation**, **dedicated-server startup**, **client model/render validation**, and **actual in-world behavior**. One does not prove the others.
- When the donor itself lacks a behavior, record that as donor behavior. Do not silently invent a new mechanic under the claim of a faithful port. Any intentional gameplay change needs an explicit decision and a separate task.
- Compare textures by exact file path and blob/hash, dimensions and model UV mapping. Static file equality does not prove that the model maps the texture correctly in a rendered scene.
- Do not fabricate fossils, eggs, drops, recipes, natural spawn rules, sounds or other content. If the donor has none, record "not present in donor" and retain that decision.
- Update this file and `UP3_MIGRATION_LOG.md` in the same commit as every completed audit/fix. Check off an item only when its stated evidence exists.

## User feedback captured on 2026-11-21

The user reported:
- Transmogrifier's world block renders as the purple/black missing-texture checkerboard.
- Its item representation is excessively dark.
- Dire Wolf still has an incorrect-looking pattern/texture on its back and does not attack back. The user suggested removing Dire Wolf from the mod.
- Antarctopelta appears not to react when hit by a player and does not attack back.
- The rest of the mobs appear mostly good, but their behavior has not been exhaustively confirmed.
- Every animal must include its complete donor-backed content: fossil(s), summon/spawn egg(s), natural/breeding egg content where applicable, drops/loot and all associated registrations, models, textures, tags, recipes, localization and related resources.

These are user observations and acceptance requirements. Do not recast them as already fixed.

## Verified source findings

## Initial combat and retaliation source scan across the eight integrated species

**Source-level comparison completed for this narrow question only. Runtime behavior and the rest of each species' mechanics remain unverified.** The inspected species classes and their donor/target base classes do not reveal a universal inherited melee AI.

| Species | Donor/target source behavior | What it means |
|---|---|---|
| Antarctopelta | Both have `HurtByTargetGoal`; baby-only panic; no melee goal in species or inspected `PrehistoricMob` base | Selects an attacker as a target, but does not pursue and hit it. The donor is non-retaliatory. |
| Aquilolamna | Panic, piscivore temptation, avoidance of the configured Stethacanthus tag, swimming; no target selector or melee goal | Defensive/passive, not a retaliatory predator in this source. |
| Dire Wolf | Both have a target selector using `DROMAEOSAURUS_TARGETS`; no `HurtByTargetGoal` and no melee goal. The generated tag on donor and target contains only `minecraft:chicken` | Does not select the player. It can acquire a chicken target but has no melee goal to pursue or damage it. User's current preference is complete removal. |
| Ampyx | Water-finding, water crawling and swimming goals; no species target selector or melee goal. Donor and target `AmbientMob`/`AmbientWaterCrawlingMob` bases add no combat goals | Passive ambient water crawler; no retaliation is defined by this source. |
| Setapedites | Same water-crawling/swimming pattern; no species target selector or melee goal. Same inspected ambient bases | Passive ambient water crawler; no retaliation is defined by this source. |
| Saltopus | Panic plus `RandomLeapGoal`; no target selector or melee goal. Donor and target `RandomLeapGoal` choose a random land position via `LandRandomPos`, not a living target, and do not deal damage | Its leap is locomotion, not a retaliatory attack. |
| Nihohae | Swim, look, aquatic leap and follow-boat goals; no target selector or melee goal. Inspected donor and target `PrehistoricAquaticMob` bases add no combat goals | No retaliation is defined by this source. |
| Hesperornis | Both have `HurtByTargetGoal`, but also panic and amphibious water-transition/swim goals; no melee goal. Inspected donor and target `PrehistoricAmphibiousMob` bases add no combat goals | Can acquire an attacker target, but its source behavior is evasive rather than a melee counterattack. |

This is not a blanket approval of the AI. It only answers the source-level "does it attack back?" question. For Antarctopelta and Hesperornis, test target assignment and fleeing separately from damage/hurt sound. For Dire Wolf, the chicken-only target tag plus missing melee goal makes its donor combat implementation incomplete; do not try to repair it if proceeding with the user's requested removal. For Saltopus, do not misread its leap animation/attack-state naming as proof of contact damage.


### Transmogrifier: missing block texture and dark item

**Root cause found and fixed in target source (runtime test still pending).**

The donor and target both used `minecraft:block/orientable` as the parent of the two block models while supplying directional texture variables `down/east/north/south/up/west`. The inherited `orientable` model expects the named variables `bottom/side/front/top`; the supplied aliases therefore do not satisfy its inherited faces. This is an upstream 1.21.1 donor defect copied into the 1.20.1 port, not a missing PNG problem.

Target changes made on this branch:
- `assets/unusual_prehistory/models/block/transmogrifier.json`: parent changed to `minecraft:block/cube`, retaining the six directional texture bindings.
- `assets/unusual_prehistory/models/block/transmogrifier_active.json`: same parent correction for the lit model.
- `assets/unusual_prehistory/models/item/transmogrifier.json`: set `"gui_light": "front"` so the item model is not lit with the default side-lighting intended for a 3D block representation.

Static asset comparison confirmed that all six inactive-side PNGs and all five active-side PNGs exist in both donor and target and have matching blob hashes. The target blockstate already correctly contains only north/south/east/west facing combinations; do not restore the donor's invalid up/down variants.

**Still required in game:** test the block from all four horizontal directions, both lit and unlit, and check the item in inventory, hotbar, hand and creative inventory. Also inspect the actual Transmogrifier screen separately: `gui_light` only addresses the item model's lighting; it does not prove the GUI's background or slot rendering is correct.

### Antarctopelta: being hit versus retaliating

**Source comparison completed; runtime hit-response test pending.**

Donor source:
- `entity/mob/mesozoic/Antarctopelta.java`, blob `ce73c4e0e283b1684a4c045717e019077690a2ee`.

Target source:
- `src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Antarctopelta.java`, blob at time of audit `76f9bcd15b25784f54ec1e1f685317a7715a9d4d`.

Both donor and target register:
- `HurtByTargetGoal` in `targetSelector`;
- no `MeleeAttackGoal` or species-specific melee goal in `goalSelector`;
- no generic melee goal is installed by either inspected donor or target `PrehistoricMob` base.

Therefore Antarctopelta is **not supposed to pursue and attack an attacker according to the pinned donor implementation**. The target matches that part of donor behavior. The donor also has `ATTACK_DAMAGE = 9`, but that attribute alone does not make the entity attack.

Both implementations expose a hurt-sound callback. In the target, `ANTARCTOPELTA_HURT` is registered in `UP2SoundEvents`; generated `sounds.json` maps `antarctopelta_hurt` to the existing `entity/mob/antarctopelta/hurt1.ogg` (asset blob `da857609af216daa1a2be7f5cb96ec6caff7ea94`). The target `isInvulnerableTo()` excludes projectile damage only, in addition to vanilla invulnerability checks. Ordinary player melee damage should therefore reach the normal damage path. If the user sees absolutely no hit response, test actual health loss and sound in survival mode separately from the absence of retaliatory AI; the source-level absence of a melee goal does not explain missing damage/audio.

This does **not** prove that the user-reported lack of reaction to a player hit is correct or intended. Both source versions provide `getHurtSound()`, and their damage immunity override blocks projectile damage, not ordinary player melee damage. In-game test must separately confirm:
1. health decreases after a valid survival-mode melee hit;
2. hurt sound is played;
3. the entity's sitting/eepy state is interrupted as expected by the base class;
4. target state is set to the attacking player;
5. no melee counterattack occurs, matching the donor.

Do not add melee combat to Antarctopelta just to make `HurtByTargetGoal` look meaningful. First decide whether the actual desired design should remain the original passive herbivore behavior or intentionally change.

### Dire Wolf: back texture and combat

**Source comparison completed; actual rendered back and removal are still unresolved.**

Donor and target:
- Donor entity: `entity/mob/cenozoic/DireWolf.java`, blob `74d0d25d16e148c832a1f2f13b3f1c3d009e4a62`.
- Target entity: `src/main/java/com/barlinc/unusual_prehistory/entity/mob/cenozoic/DireWolf.java`, blob at time of audit `8e06a3fc40865041906fee588029c35ecdbb67bb`.
- Donor and target model geometry/UV definitions are identical; the only non-namespace/API source differences are the Forge mapping and the target's renamed partial-tick animation helper calls.
- The donor and target 128x128 texture PNG are byte-identical (blob `2c1d2af431beb6b73ae8caca07d21bc2abfbd533`).
- The donor renderer points to a flat texture path that does not exist in the donor tree. The target renderer correctly points to the existing nested path `textures/entity/mob/dire_wolf/dire_wolf.png`. Do not revert the target path.

Both donor and target register a `PrehistoricNearestAttackableTargetGoal` filtered by `DROMAEOSAURUS_TARGETS`, but neither registers a `HurtByTargetGoal` or a melee attack goal. The pinned donor generated tag and target generated tag both contain only `minecraft:chicken` (donor blob `d60366198b82ebde53b41035712dde8bea578c3e`; target blob `bd81d67959dabeb5d9819b0ef92c885327afa28d`), so the wolf does not select a player as a target. Even for a chicken, no melee goal is installed to pursue and hit it. The attack damage attribute and attack animation states do not, by themselves, produce retaliation. The current no-retaliation result is therefore present in the original 1.21.1 implementation as well; this is not a Forge-only regression.

A prior static UV inspection identified a suspicious 10x24 body-top UV region with transverse dark markings. Since the donor and target use the same model UV and texture bytes, this is not a new 1.20.1 texture-path divergence. It still needs a rendered top/side comparison before any UV rotation or texture edit.

**User preference:** the user suggested removing Dire Wolf from UP3 because the back appearance and combat behavior are unsatisfactory. Treat complete removal as the current planned direction unless the user reverses it. Do not leave a half-removed species. The removal task must inventory and remove every Dire Wolf-only reference: entity registration and attributes, renderer and model layer, goals/AI and animation sources, texture and sounds, spawn egg/item model, tags, loot/spawn data, language/Paleopedia entries, recipes/advancements/creative-tab entries and any other direct references. Preserve shared assets or tags still used by other species. Run repository-wide stale-reference searches, resource validation, build and client launch afterward.

## Priority task list

### P0: immediate user-visible issues

- [x] Identify Transmogrifier block missing-texture root cause by comparing donor model JSON and parent texture bindings.
- [x] Correct inactive and active Transmogrifier block model parents in target source.
- [x] Set front GUI lighting on the Transmogrifier item model.
- [x] Build and strictly validate the Transmogrifier source fix; full UP3 verification passed on exact HEAD `c066eabef9cc16d39404d8969bf891ccee703114` in run `44837031173`, including DataGen, strict resource checks, Forge build, JAR inspection and source/reference audit. Client in-world visual validation remains pending.
- [ ] In-game test Transmogrifier block in all horizontal orientations and lit/unlit states.
- [ ] In-game test item lighting in inventory, hotbar, hand and creative inventory.
- [ ] Inspect the Transmogrifier screen separately for excessive darkening.
- [ ] Test Antarctopelta hit damage, hurt sound, sitting/eepy interruption and target assignment in survival mode.
- [ ] Record the intended design decision for Antarctopelta: retain donor-passive behavior or explicitly add retaliation as a gameplay change.
- [x] Complete the user's requested Dire Wolf removal on the active branch, including the entire resource/reference closure; do not alter the pinned donor snapshot.
- [x] Re-run full DataGen/resource/JAR validation after the final stale Grug reference in ClientProxy was removed; exact final HEAD `c066eabef9cc16d39404d8969bf891ccee703114` passed run `44837031173` and published verified release `up3-verified-44837031173-attempt-1`.

### P1: full behavior audit for every integrated species

For each species, compare the complete 1.21.1 donor implementation against target source and then test the behavior in game. Specifically audit:
- [x] Compare attack/retaliation goals and inherited combat AI in source for all eight integrated species (findings are in the source-scan table above).
- [ ] Runtime-test target acquisition, being hit, retaliation/evasion, attack hitboxes/damage, animation state transitions and damage/hurt sounds for every retained species.
- [ ] passive/neutral/aggressive temperament and prey/predator filters;
- [ ] panic, fleeing, freezing, fire, water escape, sitting, eepy/sleep and idle behavior;
- [ ] navigation, swimming/flying/climbing, pathfinding, collision, step height and movement controls;
- [ ] taming, feeding, healing, pacification, commands, riding, breeding, offspring and variants;
- [ ] natural spawning, spawn conditions, despawning and group/school behavior;
- [ ] health, armor, damage, speed, knockback resistance, eye height, dimensions and experience.

Species inventory (source integration count is not a runtime-verified count):
- [ ] Antarctopelta
- [ ] Aquilolamna
- [x] Dire Wolf (removed from the target; historical donor comparison retained in this file)
- [ ] Ampyx
- [ ] Setapedites
- [ ] Saltopus
- [ ] Nihohae
- [ ] Hesperornis

Hynerpeton is present in source but remains unverified; keep it separate from the integrated/verified count until its full acceptance checks pass.

### P1: complete per-animal content audit

For every retained animal, compare donor registrations, data providers, JSON and assets. Record either a matching implementation or an explicit "not present in donor" result for:
- [ ] fossil item(s), fossil block(s), fossil textures/models and paleopedia icons;
- [ ] summon/spawn egg item, colors, item model/texture and creative tab;
- [ ] placed egg/nest/sac/raft/underwater egg content, hatch states and block entity behavior where applicable;
- [ ] entity drops, loot tables, drop chances, conditions and special death/harvest interactions;
- [ ] transmogrification recipes and recipe-mapping tags;
- [ ] diet, entity target/avoidance, fossil/egg/mob category tags and other data tags;
- [ ] natural spawn rules/biome modifiers, attributes and spawn group behavior;
- [ ] sounds and subtitles, particles, animations, render layers, model/texture links and variants;
- [ ] localization, advancements, Patchouli/Paleopedia pages and cross-references.

Do not create a fossil, placed egg, loot table or recipe if the pinned donor contains none. The audit must distinguish "not implemented", "not present in donor", "source matched", "CI checked" and "runtime tested".

### P2: cross-cutting visual and regression audit

- [ ] Render every retained entity in a client world and inspect front, rear, left, right, top and underside where appropriate.
- [ ] Check every model's texture dimensions, UV bounds, part names, layer registration, renderer path and animation binding.
- [ ] Check item models in inventory/hand/creative tabs; check block models in each valid state.
- [ ] Check all sounds, particle locations, spawn eggs, fossils, placed eggs, loot and creative tab visibility.
- [ ] Run dedicated-server startup and integrated-client world tests on the exact same commit.
- [ ] Open an existing world, create a new world, save/reload entities and containers, and inspect latest.log/crash reports.
- [ ] Update this task file, the migration log and resource audit in the same commit as completed work.

## P0: aquatic and semi-aquatic movement parity (source audit 2026-11-21)

The user reports that aquatic mobs, including Aquilolamna, rise toward the surface in the Forge 1.20.1 port and do not behave like the pinned UP2 2.0.0 donor. The user also requested that Hynerpeton's water movement be reduced by at least half.

Source-level mismatches found and corrected in the target branch:
- Restored the donor's custom `PrehistoricSwimmingMoveControl` implementation instead of the target's thin wrapper around vanilla `SmoothSwimmingMoveControl`. The restored control includes donor-style pitch steering and speed handling.
- Switched donor-backed aquatic species that used vanilla or duplicated port-specific swimming controls to the shared custom control: Aquilolamna, Hesperornis, Nihohae, Dunkleosteus, Coelacanthus, Stethacanthus, Tartuosteus, JawlessFish, LobeFinnedFish and Onchopristis. Aegirocassis already used the shared class and now receives the restored implementation.
- Removed the target-only downward velocity correction from Dunkleosteus; it was not present in the pinned donor.
- Restored donor path-computation rules in `ExtendedNavigator` and `SmoothAmphibiousNavigation`; the target had introduced a water-specific pathability override not present in the donor.
- Rebased the target `SemiAquaticMob` compatibility class on `PrehistoricAmphibiousMob`, and the target `SchoolingAquaticMob` compatibility class on `PrehistoricSchoolingAquaticMob`, so the donor's amphibious time accounting, navigation and schooling behavior are used.
- Restored the donor water-transition and swim goals/timings for Diplocaulus, Kaprosuchus, Praepusa and Metriorhynchus. Their navigation now uses the donor amphibious navigation inherited from the correct base.
- Added the donor's `SurfaceSwimGoal` to Praepusa only while it is eepy, matching the donor's conditional surface stabilization; also replaced the target-only `WaterSleepingGoal(this, true)` with donor `EepyGoal(this, false)`. The previous water-sleep goal added its own upward velocity and compounded surface rise. This is not a global buoyancy goal and must not be added to unrelated species.
- Restored Hibbertopterus's donor swimming controller and water travel damping/vertical impulses; removed the target-only water slowdown override.
- Corrected Megalania's amphibious movement to donor settings: custom pitch controller/look controller, donor swim goal and 3000-tick water-exit timing, plus donor amphibious wandering and inherited amphibious navigation. Replaced target `SleepingGoal` with donor `EepyGoal`.
- Confirmed Brachiosaurus water travel's `-0.01D` sinking impulse and `0.9F` water slowdown match the donor; its `SmoothGroundPathNavigation` is the Forge-side counterpart of the donor `SmoothGroundNavigation`.
- Confirmed Ampyx and Setapedites use the same vanilla swimming controls and water-crawler goals in both target and donor; no changes were made to them.
- `KimmeridgebrachypteraeschnidiumNymph` has no matching class in the donor tree and remains a target-only addition; do not claim donor parity for its custom water travel. Its former 400-tick enter-water behavior is preserved by the dedicated `KimmeridgeNymphEnterWaterGoal`, rather than forcing the donor-backed amphibious goal API onto a species absent from the donor.
- Corrected Onchopristis's remaining swimming look controller to the donor's `PrehistoricSwimmingLookControl(10)`.
- Reduced Hynerpeton's water movement factor from `0.3F` to `0.15F` as an intentional user-requested change (half of the previous value). This is explicitly not donor parity.
- Corrected Tartuosteus and Onchopristis eye-height values to their donor values; eye position affects fluid-eye checks and therefore swimming behavior.

Compared and left unchanged:
- `AmbientWaterCrawlingMob`: target travel, crawling velocity damping, sinking/rising impulses, and water-crawler goals match the donor after Forge/NeoForge API adaptation.
- `UP2MobUtils.travelInWater` and the equivalent target travel paths: the common velocity scaling and wall-collision upward correction already match the donor.
- Palaeophis, Wonambi and Eryon have no matching species class in the pinned UP2 2.0.0 donor tree. They are target-only additions and cannot be certified as 2.0.0 behavior parity; they remain separate runtime checks.
- Other species-specific vertical corrections that also exist in the donor were retained.

**Required in-world retest (not source- or CI-proven):**
- Compare Aquilolamna and the other fully aquatic species in a deep tank, at mid-water depth and near the surface. Check idle swimming, random swimming, following/targeting, collisions, turning and whether they maintain depth instead of drifting upward.
- Test semi-aquatic transitions for Diplocaulus, Kaprosuchus, Metriorhynchus and Praepusa: time on land/in water, entering and leaving water, underwater wandering and sleep behavior.
- Test Hibbertopterus water damping and its jump/sink response separately from normal land movement.
- Test Hynerpeton in water and record its movement against the previous build; the requested half-speed adjustment is deliberate.
- Check schooling behavior for Stethacanthus, JawlessFish and LobeFinnedFish.
- Include a separate regression pass for target-only Palaeophis, Wonambi and Eryon; do not label these donor parity.

Do not mark these tests complete based on Java compilation, server startup or source inspection. Keep those evidence categories separate.

## Acceptance rule

A species or subsystem is not "done" just because it compiles, registers, spawns or has its expected files. Completion requires donor-source comparison, strict resource validation, a successful build, dedicated-server/client startup as relevant, and a documented in-world test for its actual mechanics and visuals.

## Extended aquatic source-parity sweep (2026-11-21)

A second class-by-class comparison found further divergences missed by the first pass. The following corrections are included in the current source patch:

- Added donor-equivalent `OpenWaterSwimGoal` and assigned it to Aegirocassis. Restored its donor swim-control limits (85/4), look limit (6), shallow-water navigation switching, WATER_BORDER malus, 0.9 water slowdown, day/depth versus night/surface pathfinding preference, and donor movement attributes (250 health / 0.6 movement speed / 8 armor). The target-only eye-height override was removed.
- Hesperornis now uses donor `EnterWaterGoal` and `LeaveWaterGoal` instead of the target wrapper classes, and its swimming dimensions use donor `withEyeHeight(0.9F)` rather than a target-only dynamic eye-height override.
- Replaced target `CustomizableRandomSwimGoal` calls with the donor `PrehistoricSwimGoal` for Dunkleosteus, Coelacanthus, Tartuosteus, Onchopristis, JawlessFish and LobeFinnedFish.
- Corrected LobeFinnedFish's swimming turn limit to donor 1000; corrected Praepusa and Metriorhynchus swimming look limits to donor 10.
- Removed target-only `getStandingEyeHeight` overrides on donor-backed aquatic/water-crawling classes where the pinned donor has no override: Aquilolamna, Dunkleosteus, Coelacanthus, Stethacanthus, Tartuosteus, Onchopristis, JawlessFish, LobeFinnedFish, Aegirocassis, Metriorhynchus, Brachiosaurus, Ampyx and Setapedites. Hesperornis now encodes the donor eye-height value in its swimming dimensions.
- Corrected donor movement-speed attributes for Diplocaulus (0.23) and Praepusa (0.17). Aegirocassis also receives donor speed 0.6 as part of its full donor attribute correction.
- Aligned Megalania's configurable wander-goal field type with the donor's `PrehistoricWanderGoal`, preserving its interval-adjustment behavior while allowing the donor `AmphibiousWanderGoal`.

The donor-equivalent controller/goal settings for the aquatic species are now compared at the class level. This still does not establish actual in-world correctness: the runtime matrix below must be run in a Forge client.

## Base prehistoric movement-control parity (2026-11-21)

A further base-class audit found that the target `PrehistoricMoveControl` was still the older port implementation, despite aquatic controllers having been restored. The donor base class differs in strafing (velocity-based rather than setting vanilla input axes), body rotation (configurable turn limit with wrapped angle), water detection (`isInWaterOrBubble`), and jump threshold handling. Replaced the target base logic with the donor implementation, adapting the 1.21 `maxUpStep()` call to the 1.20.1 Forge `getStepHeight()` API and retaining the donor default 90-degree turn limit. This affects amphibious mobs when moving on land and all donor-backed mobs using the shared base control.

This is source-level parity only. The latest Forge build must compile and the runtime matrix must still be tested in a client.

## Water navigation parity follow-up (2026-11-21)

The final navigation audit found a target-only override in `SmoothWaterNavigation.canPathOnto` that allowed WATER path types, while the pinned donor has no such override and uses the default `ExtendedNavigator.canPathOnto` rules. Removed that override. Also changed the Forge 1.20.1 fluid-state check in `canUpdatePath` from broad `isInFluidType()` to `isInWaterOrBubble()`, the closest target API equivalent for the donor's in-liquid path update condition in this aquatic navigator. This prevents the target from scheduling paths under broader fluid conditions than the donor.

## Forge 1.20.1 eye-height API adaptation

The first build on this commit failed because NeoForge 1.21.1 `EntityDimensions.withEyeHeight(float)` is not present in Forge 1.20.1. Hesperornis now represents the donor's 0.9F swimming eye height with the 1.20.1 `getStandingEyeHeight(Pose, EntityDimensions)` override, scaled for babies; land eye height delegates to the superclass. This is an API adaptation preserving the donor dimensions/eye position, not a behavior change.


## Lorrainosaurus source-port acceptance (2026-11-21)

Source and donor comparison completed for the full Lorrainosaurus package. Donor source files and asset SHA records are in UP3_MIGRATION_LOG.md and UP3_RESOURCE_AUDIT.md.

- [x] Compare donor entity, attack/grab goal, animation goal, model, renderer, held-target layer and complete animation definitions.
- [x] Map donor land/water movement, controller switching, rotation, hitbox/eye/step dimensions, bite/grab timing, held-target synchronization, mouth positioning, periodic damage and release behavior to Forge 1.20.1.
- [x] Add all donor-backed registrations, attributes, spawn egg, Clamp Jaw Fossil, embryo, tags, recipe mapping, sounds, Paleopedia, translations, recipe and progression advancement.
- [x] Confirm donor-absent placed egg block, natural spawn placement and loot/drop tables remain absent.
- [x] Preserve creative-tab grouping/order: spawn egg with spawn eggs, Clamp Jaw Fossil with fossils and embryo with embryos.
- [x] Compare and port the donor XP settings for all 32 donor-backed animal transmogrification recipes, including Nihohae. Restore the generic Transmogrifier recipe-XP/unlock path.
- [x] Correct the target Transmogrifier output-capacity check to use its actual three-slot inventory, matching the donor container layout.
- [ ] Pass exact-final-HEAD Forge build, DataGen, strict generated/main resource validation and archive/source-reference audits.
- [ ] Pass dedicated-server startup and common Mixin smoke.
- [ ] Launch a Forge client, bake the Lorrainosaurus model layer and confirm entity/item models and all referenced sounds/textures load.
- [ ] Test land walking, step-up and collision, water entry/exit, deep/mid/shallow swimming, heading/turning, pitch/roll, wall collision and pathfinding.
- [ ] Test target acquisition, bite reach and damage timing, grab eligibility, held-target synchronization, mouth positioning, periodic grab damage, underwater drag, release, death/removal cleanup and cooldown reset.
- [ ] Test adult/baby eye height and scale, baby pushability, breeding/offspring variant inheritance, spawn egg and Paleopedia acquisition progression.
- [ ] Record logs/video or reproducible observations for every runtime item before counting Lorrainosaurus as verified.

Do not mark Lorrainosaurus runtime-verified from source inspection or a successful Java compilation alone. Preserve the previously accepted eight-species baseline until this new species passes its own runtime tests.


### Lorrainosaurus inherited aquatic-base parity check (2026-11-21)

- [x] Compare the inherited aquatic base behavior against UP2 2.0.0.
- [x] Restore donor-default MobType semantics locally (`MobType.UNDEFINED`) rather than returning the legacy target's `MobType.WATER`.
- [x] Confirm both donor and target amphibious bases disable flopping for this species (shouldFlop() == false), so the underlying aquatic-base 0.25/0.30 yaw branch cannot execute and no local override is needed.
- [x] Restore donor always-persistent behavior locally with `requiresCustomPersistence() == true`.
- [x] Confirm no bucket pickup is enabled: Lorrainosaurus has no donor bucket item and inherited `canBucket()` remains false.
- [ ] Verify in-world land flop, water flotation, collision/push behavior and despawn persistence in a Forge client/world.

These local overrides intentionally leave the shared target aquatic base untouched.


### Lorrainosaurus recipe criterion and inherited base follow-up (2026-11-21)

- [x] Generate the recipe input advancement criterion from the actual fossil item path (donor-style `has_clamp_jaw_fossil`) rather than a generic criterion name.
- [x] Confirm XP drop behavior is already disabled in the target base exactly as in donor.
- [x] Confirm Lorrainosaurus pushability is the donor's baby-only override; no duplicate implementation needed.
- [x] Confirm donor's species-level variant selection maps to the target Forge 1.20.1 base finalization exactly once; do not restore the obsolete 4-argument 1.21 override.


### Lorrainosaurus generated-data verification

- [x] Add CI assertions for its transmogrification recipe, XP/time values, input and output.
- [x] Add CI assertions for recipe-unlock criteria/reward and obtain/revive advancement linkage.
- [x] Add CI assertions for Clamp Jaw Fossil membership, target/cant-grab tags, recipe mappings and sound event registrations.
- [x] Add CI assertions for donor XP values across all 32 donor-backed animal recipes, including Nihohae.
- [x] Restore the missing Nihohae Java recipe-provider call and plural-path recipe/unlock JSON; remove the obsolete singular-path generated pair.
- [ ] In game, confirm the Nihohae recipe unlocks from Dolphin Fossil and transmogrifies to the embryo with the donor 1,200-tick duration and XP.
- [ ] Pass the assertions on the exact final HEAD after DataGen; source/provider presence alone is not acceptance.


### Lorrainosaurus inherited interaction and cooldown parity

- [x] Restore donor manual carnivore feeding, including 2× nutrition healing and 10%-max-health fallback.
- [x] Restore donor baby growth, STOP_MOB_AGING item behavior and creative enchanted-golden-apple pacification.
- [x] Disable target-only automatic eating from mainhand without disabling manual feeding.
- [x] Restore donor heal cooldown (Eepy 50 / normal 150) and baby walk animation speed 5.0.
- [x] Restore donor 20%-max-health heal after killing an entity.
- [x] Restore donor Eepy hurt response (EepyCooldown 400), and guard base cooldown ticking with alive/NoAI; retain species bite/grab timers.
- [x] Disable target-only no-argument tail-yaw ticking for Lorrainosaurus.
- [ ] In-game test feeding with normal carnivore foods, damaged adult healing, baby growth, forever-baby item, creative pacification, Eepy wake-up timing, kill healing, and baby walk animation speed.


### Nihohae acquisition parity follow-up

- [x] Restore the donor Nihohae recipe provider call: Dolphin Fossil -> Nihohae Embryo, 1.0 XP, 1,200 ticks.
- [x] Restore the correct plural-path Forge 1.20.1 generated recipe and recipe-unlock advancement; remove obsolete singular-path files.
- [x] Assert the Nihohae recipe, unlock criteria/reward and recipe-mapping tag in generated-resource validation.
- [ ] In game, confirm the Nihohae recipe is available/unlocked from the Dolphin Fossil and produces an embryo after 1,200 ticks with the donor XP reward.


### Lorrainosaurus era-tag classification

- [x] Add Lorrainosaurus embryo to donor-equivalent `MESOZOIC_EGGS` provider and generated item tag.
- [x] Assert the embryo remains present in the mesozoic eggs tag after DataGen.
- [ ] Confirm the Paleopedia/general obtain-egg advancement recognizes it through the aggregate `EGGS` tag in game.


### Lorrainosaurus creative-tab ordering

- [x] Verify exact donor-relative position for the spawn egg, Clamp Jaw Fossil and embryo.
- [x] Place Clamp Jaw Fossil before Dolphin Fossil within the fossil group.
- [x] Place Lorrainosaurus Embryo in the Mesozoic embryo sequence before Metriorhynchus and before Cenozoic Leptictidium/Nihohae.
- [ ] Confirm client creative-tab rendering and item search in game.

### Lorrainosaurus model UV visual correction

- [x] Inspect body-texture alpha against the donor-derived model's cuboid UV islands.
- [x] Identify jaw/neck, front tooth, rear-flipper and tail-fin UV mappings that sampled transparent atlas regions.
- [x] Restore donor UV offsets/geometry and fill the affected transparent atlas destinations in the target PNG; preserve animation definitions and renderer.
- [ ] Rebuild the exact final HEAD and confirm the Lorrainosaurus model layer bakes on the Forge client.
- [ ] In-world close-up: confirm no transparent gaps on neck/jaw, tooth line, front/rear flippers and tail in idle, walking, swimming and bite/grab animations.
- [ ] Record client evidence before marking visual/runtime acceptance complete.

The target PNG intentionally differs from the pinned donor because transparent atlas destinations were filled. Model UV offsets and geometry remain donor-identical; donor snapshot remains immutable.


### Lorrainosaurus final in-water and texture repair acceptance (2026-11-21)

- [x] Trace whole-body bob to `body_main` Y POSITION keys in `SWIM`, `SWIM_FAST` and `SWIM_IDLE` (0–2 pixels = 0.125 block).
- [x] Hold all 24/24/33 corresponding Y keys at 1.0 pixel, preserving the Z stroke and all rotations/fin motion.
- [x] Keep the original donor model UV coordinates/geometry and repair transparent destination pixels in the target PNG.
- [x] Static per-face alpha audit: all faces of affected jaws, snout strips, throat, tail and flippers are 100% non-transparent.
- [ ] Exact-final-HEAD Forge build and client model-layer bake.
- [ ] Client: stationary water idle no longer bobs vertically; slow and fast swim do not move the whole body up/down.
- [ ] Client: check jaw/neck/throat, front/rear flippers and tail for visual continuity during idle, walk, swim and bite/grab.

These checks are still runtime gates; source/static validation is not a substitute for the Forge client test.


### Lorrainosaurus swim-model vertical jitter: partial-tick overload correction (2026-11-22)

- [x] Compare the target `LorrainosaurusModel.setupAnim()` call against the pinned donor and the target/donor `UP2Model` helper signatures.
- [x] Identify the compile-valid overload mismatch in the target's `SWIM_IDLE` call.
- [x] Pass the donor's explicit default animation scale (`1.5F`) so the call selects the partial-tick overload.
- [ ] Build the exact resulting HEAD and inspect the packaged JAR.
- [ ] In the Forge client, verify that the rendered Lorrainosaurus model no longer oscillates vertically while stationary in water and while swimming slowly/quickly; confirm entity position and hitbox remain unchanged.
- [ ] Recheck body, head, flippers and tail during swim-idle, swim, fast swim, and transitions.

**Root cause:** the donor has an `animateIdleSmooth(state, definition, ageInTicks, partialTicks, limbSwingAmount)` overload whose default movement-animation scale is `1.5F`. The Forge target's `UP2Model` instead has a same-arity, non-partial overload `animateIdleSmooth(state, definition, ageInTicks, limbSwingAmount, animationScaleFactor)`, and lacks the donor's partial-tick overload with the default scale. The unchanged five-argument model call therefore compiled but bound to the wrong overload: `partialTicks` was interpreted as `limbSwingAmount`, while the actual `limbSwingAmount` was interpreted as `animationScaleFactor`. That made the `SWIM_IDLE` POSITION channel's blend weight vary with the render partial tick, producing a render-only vertical shift.

**Correction:** the call now explicitly supplies `1.5F`, selecting the target's existing partial-tick overload `(ageInTicks, partialTicks, limbSwingAmount, animationScaleFactor)`. This restores the donor's intended factor calculation. No entity travel, physics, navigation, hitbox, renderer, geometry, UV, or animation-key data is changed by this fix. The earlier constant-Y-key edit remains in place, but was not sufficient to fix the overload error.

This is a source-level root-cause correction. Build success will verify compilation and packaging only; client/in-world visual acceptance remains pending.


### Lorrainosaurus terrestrial pursuit quality pass (2026-11-22)

- [x] Compare the target attack goal, land move control, amphibious navigation and inherited attack goal with the pinned 2.0.0 donor.
- [x] Stop reissuing the moving entity target path every tick; refresh after 8 ticks, an approximately 2-block target displacement, or when the current path is nearly complete.
- [x] Keep navigation active until the target is visible; only begin a bite/grab wind-up when line of sight is available.
- [x] Tighten the attack-start thresholds: grab multiplier 1.3 to 1.0; bite multiplier 1.6 to 1.3.
- [x] Add a Lorrainosaurus-only land move controller with a 30-degree per-tick turn cap and progressive speed reduction while facing away from the path. Other prehistoric mobs retain the shared controller.
- [x] When a land grab succeeds, select the nearest water candidate among the existing 10 random samples instead of using the first random water block.
- [ ] Build the exact resulting HEAD and inspect the Forge 1.20.1 JAR.
- [ ] In game, chase a stationary player on flat ground and confirm the creature closes the gap before beginning the grab.
- [ ] In game, chase a sprinting player in open ground and across corners/obstacles; confirm no repeated in-place path oscillation or prolonged sideways movement.
- [ ] In game, let the player circle around the Lorrainosaurus; confirm it turns toward the new route without spinning in place.
- [ ] Verify bite attacks still connect against targets that cannot be grabbed, and grab attacks still hold/release valid targets.
- [ ] Confirm a successful land grab still carries its target toward nearby water, now favoring the closest sampled water position.

**Source findings and rationale:** the donor and target land PrehistoricMoveControl, SmoothAmphibiousNavigation, base AttackGoal, and Lorrainosaurus goal structure are functionally aligned. The copied goal called navigation.moveTo(target, 1.5D) on every AI tick, repeatedly handing a moving target back to path creation. The goal also stopped navigation to start bite/grab using only center-distance thresholds; line of sight was checked later at the strike/grab frame, which could leave the animal stationary during a wind-up that had no clear target. For the 2.6-wide Lorrainosaurus and a 0.6-wide player, the old grab threshold was about 3.47 blocks center-to-center and the old bite threshold about 4.23 blocks. The new multipliers reduce both thresholds by roughly 0.76 blocks and require line of sight before stopping to attack.

The new land controller slows the animal while its yaw is misaligned with the next path node, then restores speed as it faces the route. This is specific to Lorrainosaurus; the shared prehistoric movement controller is unchanged. The land-grab retreat behavior is retained: after a successful grab, Lorrainosaurus intentionally tries to carry the target toward water. Only the choice among the existing 10 random nearby water samples changes, selecting the closest candidate to reduce abrupt, arbitrary reversals.

These are intentional species-level changes beyond strict donor parity. Build success validates source, resources and packaging only; client/world movement and combat acceptance remain pending.

### Lorrainosaurus land-controller compile correction (2026-11-22)

- [x] Inspect the failed exact-HEAD build log from run `45012573652`.
- [x] Correct the single Java type error in `LorrainosaurusLandMoveControl`: explicitly cast the wrapped `double` angle to `float`, matching the existing target/donor movement-control conversion.
- [ ] Re-run DataGen, strict resource validation, UV audit, Forge compilation, JAR checksums and private test Release on the corrected HEAD.
- [ ] Complete the Lorrainosaurus land-pursuit client tests already listed above.

**Build failure detail:** run `45012573652` reached `:compileJava`; the sole compiler error was `LorrainosaurusLandMoveControl.java:30`, where `Mth.wrapDegrees(...)` returned a `double` that was assigned to `float` without an explicit cast. This was a compile-time type mismatch, not a DataGen/resource/UV failure. The corrected line now uses `(float) Mth.wrapDegrees(...)`. No movement values, thresholds, path timing or AI behavior were changed by this compile-only correction.

### Cryptoclidus source/asset runtime checklist (2026-11-22)

- [ ] After exact-HEAD build, install the fresh Cryptoclidus test JAR and verify the mod reaches the title screen without missing registry/attribute/model/resource errors.
- [ ] Spawn Cryptoclidus with the registered spawn egg; verify 20 health, movement, hitbox and correct baby/adult rendering.
- [ ] In daylight, confirm player target acquisition and pursuit; confirm squid, glow squid, cod and tropical fish are valid targets.
- [ ] At night, confirm player aggression is disabled and the land-gathering behavior is active.
- [ ] Verify daytime water preference/depth and nighttime surface preference, including transition in and out of water.
- [ ] Verify it is tempted by piscivore-tag food and can breed; confirm offspring inherit variants as intended.
- [ ] Verify the attack sound plays at wind-up, the strike occurs on the donor tick, and damage/range behave as intended.
- [ ] Verify Cryptic Fossil transmogrifies into one embryo with donor XP/time, embryo appears in egg tags, and transmogrifier revival creates Cryptoclidus.
- [ ] Verify all idle/hurt/death/attack sounds and frog-derived step sound; no missing sound events.
- [ ] Inspect the emissive glow layer at normal light and darkness; verify model, texture alignment and UVs against donor.
- [ ] Verify Paleopedia icon/render/unknown render, acquisition advancement and recipe mapping unlock links.
- [ ] Record runtime findings before marking Cryptoclidus complete. The build alone is not runtime acceptance.
