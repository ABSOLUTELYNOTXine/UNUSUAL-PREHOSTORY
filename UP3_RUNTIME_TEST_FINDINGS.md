> **Archived user-log observations.** This file contains dated runtime reports and fixes from earlier builds. A finding may already have been fixed, superseded or retested. It is not the current task list and its old "still pending" statements are not current evidence. Use UP3_RUNTIME_AUDIT_TASKS.md for outstanding tests and UP3_PORT_STATUS.md for current acceptance state. Reproduce any old issue against the live main build before changing code.

# UP3 user runtime test findings

Date: 2026-11-20
Target: Minecraft 1.20.1, Forge 47.4.28, Java 17.0.15
Test: user-side client launch with the UP3 test JAR, integrated world `New World`.

## Confirmed runtime sequence

- Forge client startup completed and the title screen/world loaded.
- UP2 logged `Validated 39 custom entity pose names`.
- The integrated server crashed on a `Saltopus` entity tick.
- Root cause was the `ExtendedNavigator#getPath()` interface/superclass remapping collision. The active source fix renames the custom helper to `getNavigationPath()` and implements it in all four smooth navigation subclasses.
- The navigation fix is not accepted until the corrected build and a new in-game test pass.

## Separate resource/data issues seen in the same log

| Area | Runtime observation | Initial scope |
|---|---|---|
| Patchouli | Malformed `zh_cn/entries/mobs/kaprosuchus.json`; parse fails at `pages[0].image_tooltip`, line 23 | Locale book entry JSON |
| Paleopedia | Missing `textures/gui/paleopedia/images/hynerpeton.png` | Hynerpeton entry image path does not resolve to a packaged texture |
| Transmogrifier | Blockstate variants use `facing=up/down`, but the registered property accepts `north/south/east/west` | Old blockstate/model mismatch |
| Tar | Blockstate model variants missing for fluid levels 0 through 15 | Fluid block model coverage |
| Lystrosaurus egg | Blockstate references absent `lystrosaurus_egg_4`, `_4_cracked`, `_4_very_cracked` models | Egg model/resource completeness |
| Item tags | Fossil map tags reference missing `mesozoic_fossil`, `paleozoic_fossil`, `petrified_tree` items | Registry/tag consistency |
| Entity tags | Avoidance tags reference removed `mosasaurus` and currently absent `prognathodon` | Legacy cleanup / future-species dependency |
| Diet tags | References to missing `c:foods/*`, `unusual_prehistory:plants`, and `aquatic_plants` | Optional external tags and local tag files |
| Advancements | `revive_onchopristis` has parent `revive_mosasaurus`; following Pachycephalosaurus and Ulughbegsaurus entries fail as a consequence | Advancement graph after legacy Mosasaurus removal |
| Sound | `unusual_prehistory:gastric_brooding_frog_step` has no resolved sound definition | Sound event registration/definition mismatch |

These entries are observations from the supplied runtime log, not proof of the correct fix. Inspect the active 1.4.3 Forge template, current UP3 target code/resources and pinned UP2 2.0.0 donor before changing any legacy resource. In particular:

- Do not reintroduce the removed UP2 Mosasaurus implementation merely to satisfy stale tags or advancement parents.
- Do not invent missing models, sounds or Paleopedia features. Reuse verified donor assets or fix the relevant resource path/registration.
- Mark genuinely optional external tag references as optional only where the owning source intentionally treats the dependency as optional.
- Preserve entries and tags for species scheduled for later migration; distinguish those from stale references to content intentionally removed from this combined project.

## Test scope and non-findings

The log shows that client and integrated-server startup reached world entry before the Saltopus navigation tick. No GPU/driver failure appears in the fatal stack trace. The fatal exception points directly to the mod's navigation interface contract.

Pose validation logged 39 custom names, but this alone does not confirm every client model/renderer/animation is correct. Paleopedia texture loading and other resources still require separate fixes and retest.

## Progress accounting

Keep the source-integrated count at 8/34. Hynerpeton is present in source but remains unverified. Do not increment the verified count until the exact corrected HEAD builds, JAR/resource checks pass, dedicated-server smoke passes, and the relevant client/world tests succeed.

## Follow-up corrections after the first runtime log review

- **Fixed in active target source:** malformed Simplified Chinese Kaprosuchus `image_tooltip` JSON string now has its closing quote.
- **Fixed in active target source:** `transmogrifier.json` no longer declares `facing=up/down` because `TransmogrifierBlock.FACING` is `HORIZONTAL_FACING`.
- **Generated resource root cause established:** Onchopristis advancement parentage, three avoidance tags and gastric-brooding-frog step sound were already correct in Java data providers but stale/missing in committed `src/generated/resources`. Both UP3 CI build workflows now run `runData` before `build`.

Still unresolved: Hynerpeton Paleopedia page image is absent in both target and pinned donor; Lystrosaurus egg fourth-stack model references are inherited identically from both the old Forge template and the 2.0.0 donor; tar fluid's runtime blockstate warning still needs further source/runtime investigation.

## Lystrosaurus egg warning resolution

The user log's `lystrosaurus_egg_4*` missing-model warnings came from impossible block states. The registered `MultipleEggBlock` has `maxEggs=3`, so `EGGS=4` cannot occur. Removed only the three `eggs=4` selectors; no models were fabricated and valid 1–3 egg states remain.

## Generated output sync for immediate client retest (2026-11-20)

To avoid blocking the fast downloadable test build on the ForgeGradle `runData` daemon shutdown defect, the exact stale generated JSON implicated by the first client log was synchronized directly from current Java providers:

- `revive_onchopristis.json` parent is now `revive_majungasaurus`, matching `UP2AdvancementProvider`.
- `stethacanthus_avoids`, `praepusa_avoids` and `coelacanthus_avoids` now match `UP2EntityTagProvider`, with Dunkleosteus, Drowned and Guardian only.
- `sounds.json` now contains `gastric_brooding_frog_step`, reusing the four vanilla frog step sounds at pitch 0.93, matching `UP2SoundDefinitionsProvider`.

The fast downloadable test workflow now runs `tools/verify_generated_resources.py` directly against the checked-in generated tree and then builds; it no longer waits for `runData`. The full UP3 verification workflow retains runData, completion-marker detection and generated-output validation. This makes the fast build independent of the Gradle daemon shutdown defect without weakening the generated-resource correctness gate.

## Additional strict resource-audit fixes (2026-11-20)

- Removed the trailing comma left in `transmogrifier.json` after deleting impossible vertical-facing variants; the JSON now parses.
- Corrected `potted_metasequoia_sapling.json` vanilla texture namespace references to `minecraft:block/flower_pot` and `minecraft:block/dirt`.
- Removed `clathrodictyon_coral_fan.json` and `dead_clathrodictyon_coral_fan.json` item models because no corresponding item/block registration or provider entry exists in the active target and both referenced textures are absent.
- Both UP3 workflows now run strict target resource validation before packaging.


## Additional user runtime findings and source comparison (2026-11-21)

The user reports that the Transmogrifier block is purple/black, its item appearance is too dark, Dire Wolf's back pattern remains visually wrong and it does not attack back, and Antarctopelta does not appear to react to player hits or attack back. The user says other mobs seem mostly good but wants every animal audited rather than assumed correct.

Current source findings/fixes:
- Transmogrifier: donor and target model JSON used incompatible `orientable` parent texture aliases. Target block and active model parents have been changed to `minecraft:block/cube`; item model has `gui_light=front`. Standard and active PNGs all exist and match donor hashes. Client/in-world visual test is still required.
- Antarctopelta: donor and target both include `HurtByTargetGoal`, but neither includes a melee attack goal. Original donor does not retaliate. Both have a hurt sound callback and ordinary player melee is not excluded by projectile-only immunity. Test health loss, hurt sound, state reset and target assignment separately; do not confuse target acquisition with a melee attack.
- Dire Wolf: donor and target both lack retaliation and melee goals. Its target selector is filtered to `DROMAEOSAURUS_TARGETS`. The target renderer uses the valid nested texture path; donor renderer references a missing flat path. Target and donor model UV definitions and 128x128 texture are identical. Dorsal appearance therefore remains a render/UV inspection issue, not a missing target PNG path. User's current direction is complete removal; see `UP3_RUNTIME_AUDIT_TASKS.md`.

The user also requires a per-animal content check for fossils, summon/spawn eggs, placed egg content where applicable, drops/loot and all linked recipes, tags, models, textures, sounds, translations and related registrations. For each absence, compare the pinned donor and record "not present in donor"; never fabricate content.

Keep compile, resource validation, server smoke, client render and in-world behavior evidence separate. None of the above visual/gameplay checks is accepted as runtime-passed just because the JSON/source has been edited.

Antarctopelta hit-response detail: target `isInvulnerableTo()` blocks projectile damage only (plus vanilla checks); `ANTARCTOPELTA_HURT` is registered, generated `sounds.json` maps it to the existing `hurt1.ogg`, and the asset is present. Therefore normal player melee should use vanilla damage/hurt handling even though the species has no melee retaliation goal. A report of no health loss or no hurt sound remains a separate client/in-world regression to reproduce.

## Eight-species source-level combat scan (2026-11-21)

A targeted source pass compared the goal and target declarations of Antarctopelta, Aquilolamna, Dire Wolf, Ampyx, Setapedites, Saltopus, Nihohae and Hesperornis against the pinned 1.21.1 donor. The relevant common bases were also inspected; no generic melee goal is installed there. The scan found:
- Antarctopelta and Hesperornis use `HurtByTargetGoal` but no melee goal.
- Aquilolamna uses panic/avoid/swim behavior, not attack targeting.
- Ampyx and Setapedites use water-crawling/swimming AI only.
- Saltopus `RandomLeapGoal` chooses random terrain positions and applies movement; it is not a target-driven attack.
- Nihohae's aquatic leap is a surface-breach movement goal, not an attack.
- Dire Wolf's generated `DROMAEOSAURUS_TARGETS` tag contains only chicken; it has no retaliation goal or melee goal.

This source scan does not substitute for an actual in-world hit/health/sound/AI test. Full tasks and evidence categories are in `UP3_RUNTIME_AUDIT_TASKS.md`.

## Aquatic movement regression report (2026-11-21)

The user reports surface-seeking / rising behavior among aquatic and semi-aquatic mobs, specifically Aquilolamna, and asks for strict comparison with the 1.21.1 UP2 2.0.0 donor. They also requested that Hynerpeton's water movement be reduced by at least half.

Source audit found a real cross-cutting divergence: the target's `PrehistoricSwimmingMoveControl` was only a thin wrapper over vanilla `SmoothSwimmingMoveControl`, while the donor uses a custom pitch-steering controller. Related target divergences were found in amphibious navigation, the semi-aquatic base-class chain, schooling base-class usage and several individual swimming controllers/goals. Source fixes are prepared on the UP3 branch and are tracked in `UP3_RUNTIME_AUDIT_TASKS.md`.

Confirmed parity that did not need a behavior change:
- `AmbientWaterCrawlingMob` movement/crawling behavior matches the donor after API adaptation.
- Common water travel velocity damping and wall-collision correction match the donor.
- Praepusa's donor surface stabilization is conditional on eepy/sleep state; it is not a global aquatic behavior. The target's previous `WaterSleepingGoal(this, true)` also applied an upward velocity while asleep in water, unlike donor `EepyGoal(this, false)`. It has been replaced to avoid stacking an extra float impulse on top of `SurfaceSwimGoal`.
- Megalania's target swim controller, swim goal, water-exit delay, wandering goal, amphibious navigation and sleep goal differed from the donor. The target has been moved to donor `PrehistoricSwimmingMoveControl`, `PrehistoricSwimmingLookControl`, `PrehistoricSwimGoal`, `AmphibiousWanderGoal`, 3000-tick `LeaveWaterGoal`, inherited amphibious navigation and `EepyGoal`.
- Brachiosaurus's custom water travel impulse and slowdown match the donor. Ampyx and Setapedites also match the donor's vanilla swimming controls and water-crawler goals.
- `KimmeridgebrachypteraeschnidiumNymph` is absent from the pinned donor and remains a target-only water-movement implementation. Its former 400-tick EnterWaterGoal behavior is retained in a small target-specific goal to preserve that separate addition. Onchopristis's look controller has also been switched to the donor's custom swimming look controller.

The target-only species Palaeophis, Wonambi and Eryon are absent from the pinned UP2 2.0.0 donor tree, so donor behavior parity cannot be claimed for them.

**Runtime status: NOT TESTED.** The source audit and fixes do not prove in-world swimming is now correct. After the build passes, compare deep-water, mid-water and surface behavior for aquatic species, water-entry/exit and sleep for amphibious species, school following for schooling fish, Hibbertopterus's water physics, and the user-requested slower Hynerpeton. Record actual client logs or video observations before marking any behavior test passed.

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
