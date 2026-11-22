# UP3: engineering handoff

## Read this first

> **Repository migration (2026-11-22):** The active private repository is [ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY). Work on `main`. The read-only UP2 2.0.0 and AP source snapshots are on `original-mods`. Historical progress entries later in this file may retain the former repository and branch names that were current when those entries were written; the current state and rules in this opening section take precedence.


**Species migration journal:** read `UP3_MIGRATION_LOG.md` before modifying migration code. It contains the exact donor source blob IDs, target file map, Forge-version API mappings, resource/tag changes, upstream defects and verification state. Update it in the same commit as each migration batch.

This repository is the working area for **UP3**, the planned combined Unusual Prehistory 3 project.

The current target is **Minecraft 1.20.1 + Forge 47.x + Java 17**. The immediate technical objective is to bring the complete content and behavior of UP2 2.0.0 (Minecraft 1.21.1 + NeoForge) back to the Forge 1.20.1 platform.

**Average Prehistory is not to be merged yet.** It must be integrated only after the UP2 1.20.1 port is stable and reviewed. This handoff nevertheless records AP's integration constraints so that the UP2 architecture does not make a later merge unnecessarily difficult.

**Mosasaurus ownership is already decided:** the legacy UP2 1.4.3 Mosasaurus and its 1.20.1 registrations/resources are intentionally removed from the target branch. Later, add the AP 1.0.0 Mosasaurus under `average_prehistory:mosasaurus`. Do not restore or port the old `unusual_prehistory:mosasaurus` implementation.

The developer is the original project developer and is doing private development/testing. This is not a publication/release task.

## Branch policy

- Active working branch: `main`.
- Do not modify the read-only source snapshots on `original-mods`; use them only as donor/reference material.
- Do not create speculative parallel rewrites.
- Keep commits small and attributable to one subsystem or one verified migration step.
- Never report a baseline or port as complete unless the complete source tree, build, and relevant runtime behavior have been verified.

## CI and build runner policy

- Use GitHub-hosted Actions runners only. Do not use self-hosted runners for this project.
- The normal fresh downloadable Java 17 / Forge 1.20.1 test build is triggered through `UP3_TEST_BUILD.flag` or manual dispatch of `UP3 Forge downloadable test build`.
- That workflow is `.github/workflows/up3-test-build.yml` and must use the pinned `ubuntu-24.04` image.
- Do not trigger `up3-build.yml` by editing `UP3_BUILD.flag`; it is a separate legacy verified-build workflow and is manual-dispatch only. `forge-1.20.1-build.yml` is also manual-dispatch only. All manually dispatched builds must use GitHub-hosted `ubuntu-24.04`.

## Authoritative source baselines

There are **two different UP2 source snapshots with opposite roles**. They must never be interchanged.

### Target/template: UP2 1.4.3 Forge 1.20.1

Official UP2 1.4.3 Forge source:
- Repository: https://github.com/platypushasnohat/Unusual-Prehistory-2-old
- Branch: `1.20.1`
- Exact commit: `650280961b9d1c294bb5a2c1d210d977e0be5d09`
- Tree: `53b7cda1b43325a9b06721b03d9e9fa4c339494e`
- Minecraft: 1.20.1
- Forge: 47.2.0 baseline (project config)
- Java: 17
- Loader APIs: Forge, `SimpleChannel`, Forge event bus, Forge registry and capability systems.

This is the **target platform template**. The active working branch `main` is the Forge 1.20.1 project based on this source. Keep its Forge lifecycle, mappings, registries and compatibility constraints.

### Donor source: UP2 2.0.0 mobs, features and behavior

The authoritative donor for new UP2 2.0.0 mobs and their supporting implementation is the vendored source snapshot in this repository:
- Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`
- Branch: `original-mods` (read-only)
- Exact source directory: [`Unusual-Prehistory-2-old-main/`](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/tree/original-mods/Unusual-Prehistory-2-old-main)
- Current mirror branch commit: `34c67daacb9e93ccbd1aaceec12a53b13e608fda`
- Source directory tree: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`
- Original source import commit in the former repository: `1130eda9daf841486721cdb4c955009e5c3dadb9` (provenance only)
- Minecraft: 1.21.1
- Loader: NeoForge 21.1.235
- Java: 21
- Mod version: 2.0.0
- Package root: `com.barl_inc.unusual_prehistory`

The snapshot's own `gradle.properties` confirms Minecraft 1.21.1, NeoForge 21.1.235, Java 21 and mod version 2.0.0. Its `UP2Entities.java` is the donor registry for the 2.0.0 mob set.

**When adding or porting mobs from UP2 2.0.0, take their source implementation from `original-mods/Unusual-Prehistory-2-old-main/`**, including the relevant AI, base classes, animation/model/renderer code, assets, sounds, spawn/loot data and other dependencies. Then adapt those implementations to the Forge 1.20.1 target. Do not use the external 1.20.1 branch above as the source of the new 2.0.0 mobs: that external branch is the old Forge template, not the 2.0.0 donor.

The `Unusual-Prehistory-2-old-main/` directory is a read-only reference snapshot. Do not edit it while porting. Do not transplant its NeoForge build configuration or NeoForge APIs as-is; preserve its gameplay behavior while implementing against the Forge 1.20.1 target APIs.

### AP source

- Path: `original-mods/Average-Prehistory-main/` in this repository's read-only `original-mods` snapshot.
- AP 1.0.0 is a Forge 1.20.1 addon currently depending on UP2 1.20.1 artifact `barlinc:Unusual-Prehistory-2:1.20.1-1.3.0`.
- AP package root: `com.platypushasnohat.average_prehistory`.
- AP imports UP2 internals, including `PrehistoricMob`, navigation, riding/keybind support, pose support, goals, network packets and screen-shake events.
- It is therefore not standalone and must not be dropped into the port without integration work.
- AP's pose mixin and UP2's pose-enum extension are a known collision area.
- AP is deliberately deferred until UP2 parity and stability are established.
## What was established by source inspection

- UP2 1.4.3 Forge tree: 3,768 blob files, about 30.18 MB.
- UP2 2.0.0 NeoForge snapshot: 4,507 blob files, about 42.98 MB.
- The trees share 2,349 identical blob objects (about 16.4 MB) by SHA. This is a useful reuse/diff signal, not proof of functional equivalence.
- Only 1,889 files have both identical blob SHA and identical paths. The rest require careful path/content mapping.
- Extension overlap is particularly high for JSON, PNG and OGG, but path identity and behavior still require validation.
- The old tree contains 491 Java files; the newer source snapshot contains about 660 Java files. Many were reorganized, renamed, or split. Do not interpret filename counts as feature counts.

## Non-negotiable porting rules

1. **UP2 2.0.0 behavior is authoritative when the two generations disagree about mechanics.** The target must still use Forge 1.20.1 APIs.
2. Do not downgrade mechanics merely because their 1.21.1 implementation uses NeoForge. Reimplement the behavior against Forge APIs.
3. Do not solve API incompatibility by empty stubs, no-op methods, disabled registrations, hidden feature removal, or fake placeholder behavior.
4. Preserve stable registry IDs, entity/item/block IDs, data/resource namespaces, save compatibility, loot table names, tags, recipes, advancements and worldgen IDs wherever possible.
5. Treat Java, resources, generated resources, datapacks, structures, NBT, tags, worldgen, models, animations, sounds, particles, menus, recipes and mixin configs as one feature set. Do not port only Java classes.
6. Review client-only code and dedicated-server classloading separately. Common code must not eagerly load client classes.
7. Review all mixins against exact Forge 1.20.1 targets and mappings. A mixin that compiles but targets the wrong method is not a completed port.
8. Networking must be explicitly mapped from NeoForge payloads/codecs to Forge 1.20.1 networking. Verify both directions, server authority, packet registration and play/login phases.
9. Worldgen and datapack formats must be checked against 1.20.1. Do not assume JSON/NBT compatibility across versions.
10. Verify models, textures, atlases, animation controllers and GeckoLib versions at runtime. Existing UP2 assets that are present but render as missing/misaligned textures must be tracked separately from missing files.
11. No broad package rename or regex mass-rewrite without a reviewed mapping and compile/test evidence.
12. Never edit the only copy of an upstream baseline. Preserve source snapshots for comparison.

## Recommended subsystem order

A. Establish exact clean 1.4.3 Forge baseline and get a clean Gradle build.
B. Make an exhaustive inventory of 1.21.1 source files and resources and map each to 1.20.1: identical, renamed, modified, new, removed, generated, platform-specific.
C. Compare build configuration, dependencies, mappings, registries, entry point and lifecycle.
D. Port shared/common infrastructure: base entity systems, registries, data attachments/capabilities, attributes, AI helpers, navigation, effects, tags and common events.
E. Port entity mechanics one family at a time, including goals, attack state machines, taming, breeding, riding, animation state, sounds, loot and spawn conditions.
F. Port blocks/items/plants/fluids/block entities/menus/recipes.
G. Port worldgen, structures, features, placed/configured features, biomes, dimensions and datapack data.
H. Port networking and client/server synchronization.
I. Port rendering, models, layers, GeckoLib animations, particles, screens and client mixins.
J. Run automated checks plus dedicated-server and client tests. Repeat parity review against 2.0.0.
K. Only after acceptance, integrate AP and remove AP's external UP2 artifact dependency.

## AP integration preparation notes

Prepare for a clean internal API boundary while porting, but do not overengineer or create speculative compatibility wrappers.

Likely AP touchpoints that must be reviewed during the eventual merge:
- AP entity classes: Mosasaurus, Triceratops, Tyrannosaurus.
- AP goals, effects, items and blocks.
- AP imports from UP2 base classes, goals, navigation, keybind/riding classes, poses, network and screen shake.
- AP-specific mixins, especially pose enum mutation.
- Event bus and registry ownership.
- AP's `average_prehistory` resource namespace should remain stable; UP2's `unusual_prehistory` namespace should remain stable.
- AP textures/music are marked All Rights Reserved in the source's license notes. This is private developer work, but any redistribution or publication permission must be handled separately by the rights holder.

## Required verification for every meaningful phase

- Gradle build on Java 17 and Forge 1.20.1.
- No unresolved symbols, duplicate registrations, missing resources or invalid JSON.
- Dedicated server starts without client-only classloading errors.
- Client starts and reaches a world.
- Existing world opens and saves; new world creation works.
- Entity spawn, attributes, AI, navigation, breeding/taming, attacks, drops and sounds work.
- Models, textures, animation controllers and render layers work.
- Packets work in integrated and dedicated multiplayer contexts.
- Datapacks, tags, loot, recipes and worldgen load.
- Crash log and latest.log checked after tests.
- Performance regression checks for ticking entities and worldgen.

## State honesty

The initial preparation attempt in this branch added a workflow file but did **not** successfully populate the branch with the UP2 1.4.3 source. Its GitHub Actions run ended in failure with zero jobs reported by the available API. Do not mistake that workflow commit for a source baseline.

A local network clone from this execution environment was also unavailable (DNS could not resolve github.com). The source branch and commit were independently verified through GitHub metadata. The next operator must first establish the actual working tree and confirm the exact commit before proceeding with port work.


## Additional base classes already added from UP2 2.0.0

The branch now includes Forge 1.20.1 adaptations of:
- `PrehistoricAmphibiousMob`
- `PrehistoricSchoolingAquaticMob`

These were missing from the 1.4.3 base and are required by 2.0.0 aquatic species. The amphibious base uses the new amphibious navigator, tracks synchronized time in water/on land, disables aquatic flopping and preserves the 2.0.0 no-drowning behavior while on land. The schooling base preserves leader/follower grouping and swim sound volume scaling.

Before routing any existing 1.4.3 species through these new bases, compare their old aquatic/bucket behavior and all referenced methods. These classes have been added but still require a successful current-source Forge build and runtime validation.

## Flying hierarchy investigation

Do not replace the existing 1.4.3 `PrehistoricFlyingMob` merely because UP2 2.0.0 contains a class with the same name. The old base exposes additional legacy state and behavior, including hanging/landing/ground timing used by old Pterodactylus and Kimmeridge code. UP2 2.0.0 reorganizes this hierarchy into:
- `PrehistoricFlyingMob`
- `PrehistoricClimbingFlyingMob`
- `PrehistoricWallAttachingFlyingMob`
- `AmbientFlyingMob`

New 2.0.0 species include wall-attaching Kimmeridgebrachypteraeschnidium and ambient Zhangsolva; Pterodactylus and Telecrex use the common flying base. The old base also has custom logic that may not map one-to-one. Port these bases and migrate entities in a controlled order, preserving old-only behavior until its replacement or deliberate removal is proven.



## Current continuation: UP2 2.0.0 migration batch 002

Aquilolamna is now integrated as the second species batch. Before further changes, read the complete Aquilolamna section in `UP3_MIGRATION_LOG.md`.

The batch includes its own entity, swim goal, model, renderer, full animation definitions, texture, spawn egg, item tags, attributes and client/server registration. The shared aquatic rotation and partial-tick animation support it requires were ported into the existing Forge 1.20.1 bases without replacing legacy no-argument tail behavior for other old species.

Important source oddity to preserve until reviewed: donor Aquilolamna returns `STETHACANTHUS_BUCKET`, reports `fromBucket() == false`, and ignores `setFromBucket`. Do not silently substitute a new bucket item or rewrite that mechanic.

No Aquilolamna natural spawn was invented because the pinned donor snapshot contains no biome modifier/spawn rule for it. The species has a spawn egg.

The complete batch tree is integrated, but compilation, resource validation, JAR inspection, client/dedicated-server startup and in-world behavior are not yet verified. Run one controlled current-HEAD build before beginning another species batch. Do not launch repeated workflows or treat a queued build as evidence.

The active branch remains `up3/forge-1.20.1`; preserve the donor `original-mods/Unusual-Prehistory-2-old-main/` snapshot and do not touch AP yet.



## Current compile-fix note

Batch 002's first CI compile revealed duplicate float-signature overloads in the animation helper API and stale donor tag imports in Aquilolamna. The corrective commit renames the donor-specific calls to explicit partial-tick helpers, preserving the target's existing speed/factor methods. Do not rename or repurpose existing legacy overloads again. Check the next CI run against the exact updated HEAD before beginning further species work.



## Shared AI/base behavior note

The Dire Wolf comparison found and corrected two shared 1.4.3/2.0.0 behavior differences: the Eepy particle emission algorithm and tame checks in `PrehistoricNearestAttackableTargetGoal`. The current versions intentionally match the pinned UP2 2.0.0 donor. Do not revert them to the old template without a source-backed reason; check affected old species behavior when auditing.


Dire Wolf is included in the target `cenozoic_mobs` tag. Do not add its spawn egg to `cenozoic_eggs`: that is not how the pinned donor classifies the item.


Dire Wolf overrides the legacy no-argument tail-yaw update so it does not gain the old 1.4.3 tail animation absent from the donor. The common tail getter also returns zero for passengers, matching UP2 2.0.0. Preserve this species-level no-op unless later donor evidence shows a specific tail update.


### After legacy Mosasaurus removal

The removal commit initially left dangling references in datagen and creative-tab sources. These have now been removed from all affected providers; the next CI build must validate the repaired target. In particular, do not reintroduce the Mosasaurus embryo recipe, item model, sound registration, generated tags or advancement while porting other UP2 2.0.0 species.


## Current mob migration batch 003: Ampyx and Setapedites

The next source package migrates two small aquatic ambient species from UP2 2.0.0: Ampyx and Setapedites. Both depend on the missing shared `AmbientWaterCrawlingMob` base, which has been added as a Forge 1.20.1 adaptation rather than replacing the mechanics with per-species shortcuts.

For this package, read the full technical section in `UP3_MIGRATION_LOG.md` before editing. It records the synchronized crawl state/cooldown, exact movement and goal semantics, natural school spawn behavior, attributes, animation/model part names, texture paths, spawn eggs and shared bug audio mappings.

Important content decisions:
- Keep exact renderer texture paths: `textures/entity/mob/ambient/ampyx.png` and `textures/entity/mob/ambient/setapedites/pink.png`.
- Both models and complete animation definitions are copied from the pinned donor; only package/Forge imports and the target partial-tick helper argument are adapted.
- They reuse existing `BUG_HURT` / `BUG_DEATH`; do not add duplicate species-only sounds.
- Their unused donor bucket PNGs are not registrations or item content. Neither entity implements bucket pickup and no matching bucket registry/model exists, so do not invent buckets.
- The donor has no biome spawn modifier for these entities. Keep their spawn eggs and natural school spawning in `finalizeSpawn`; do not invent biome spawn rules.
- AP remains deferred and the UP2 donor snapshot remains read-only.


### Forge 1.20.1 ambient leash API mapping

CI run `44741857690` for batch-003 commit `263a117a981b289bfdc00adf155ca826c052bc20` failed at `:compileJava` on the `AmbientMob.canBeLeashed()` override. The donor's 1.21.1 no-argument signature does not exist on the Forge 47.2 / Minecraft 1.20.1 target. Forge 1.20.1 exposes `Mob.canBeLeashed(Player)`; the target now overrides that exact signature and returns false, preserving donor no-leash behavior without an inert shim. The repeated build must validate this correction before batch 003 is considered compile-clean.


## Current species migration batch 004: Saltopus

Saltopus is the sixth 2.0.0 species in the target. Read its complete section in `UP3_MIGRATION_LOG.md` and the resource checklist in `UP3_RESOURCE_AUDIT.md` before changing it.

Important handoff points:
- The renderer's donor path is wrong. Use the actual nested PNG path `textures/entity/mob/saltopus/saltopus.png`; the fallback texture already uses that correct path.
- Keep the complete `RandomLeapGoal` and `LeapingMob.onLeap()` default. Do not replace the jump controllers or synchronized `LEAPING` state with vanilla jumping.
- Use Forge 1.20.1 `defineSynchedData()`, five-argument `finalizeSpawn(..., CompoundTag)`, `getNextEntityPos(this)`, and `ForgeMod.STEP_HEIGHT_ADDITION=0.9D`.
- Saltopus reuses Dromaeosaurus hurt/idle/death sounds and Rabbit Jump; no dedicated sound registration or OGG is missing.
- Donor has no biome spawn modifier, embryo/egg/fossil, loot table or advancement for Saltopus. The spawn egg and recipe-mapping tag are its supplied acquisition content.
- All 66,676 bytes of Saltopus animation source have been preserved. `UP2Model` partial-tick calls use `animateSmoothWithPartialTicks`.
- CI/client verification is pending until this batch commit is run and inspected.


## Latest continuation state: Saltopus CI correction

Active target branch: `up3/forge-1.20.1`.

The Saltopus integration commit `ab7351a03d3dd6661f50be4d801104253bd2cbf0` failed CI run `44747012855` at `:compileJava`. The primary error was a donor package import accidentally retained in the target entity source. Forge target defines `UP2ItemTags` at `com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags`; `Saltopus.java` now imports that exact class. No mechanics or tag IDs were changed.

The run also printed a `StackOverflowError` after the compile error. Recheck it on the corrected HEAD rather than assuming it is harmless. The workflow trigger is a change to `UP3_BUILD.flag`; the flag has been updated in the corrective commit. Do not begin another species batch until the corrected HEAD has a clean build, JAR verification, resource validation and dedicated-server smoke test. Then do client renderer/model bake and in-world checks separately. The migrated source count remains 6/34; Saltopus is integrated but not yet accepted as runtime-verified.


### Second Saltopus compile correction on 2026-11-20

The verification runs on commit `17b98bb777a83c0f0af1c20861914a982e2b37d3` (`44754119073`, `44754118845`) confirmed two further `:compileJava` errors after the tag import was corrected:

1. Forge 1.20.1 exposes only `LivingEntity.getJumpPower()`; UP2 2.0.0's 1.21.1 source calls the newer `getJumpPower(float)` overload. Saltopus passes `power / 0.42F` to scale the 0.42 base jump strength to the selected 0.4F/0.7F leap. The 1.20.1 equivalent is now `power + this.getJumpBoostPower()`, retaining the vanilla jump-boost contribution without using the unavailable 1.21 overload.
2. Saltopus landing behavior references the separate `gastric_brooding_frog_step` sound event. The donor definition uses four vanilla frog step sounds at pitch `0.93F`; no dedicated OGG files are required. The Forge target now registers the exact event, adds the matching sound-definition provider entry and subtitle translation. This preserves the donor event ID and pitch instead of substituting another sound.

The `StackOverflowError` appeared after the compiler reported source errors and is not yet classified as an independent failure. Re-evaluate it after a clean `:compileJava`. Saltopus is not accepted until the new commit passes compilation, JAR verification, resource-reference validation and dedicated-server smoke. Client model bake and in-world visuals remain separate acceptance checks.


## Continuation handoff: Nihohae source-integrated (species 007)

Active branch: `up3/forge-1.20.1`. Source-integrated count is **7/34**; Nihohae is pending exact-HEAD CI and client runtime checks.

Key decisions:
- Keep target Forge `PrehistoricAquaticMob` intact. It adds bucket persistence/variant/age/pacification NBT absent from donor base; Nihohae does not opt into `canBucket()`, and donor contains no Nihohae bucket item.
- `NihohaeSwimmingMoveControl` and `NihohaeLeapGoal` are species-isolated copies, so donor swimming and leap clearance behavior do not mutate shared target systems. Do not replace shared `AquaticLeapGoal`.
- Water travel maps the donor utility movement sequence inline; do not copy its newer item-component bucket APIs into the 1.20.1 target.
- NihohaeModel uses target `animateSmoothWithPartialTicks` for flop, attack and airborne transitions. Do not change those back to `animateSmooth`, whose fourth argument means animation speed on the target version.
- Vanilla dolphin sounds/particles are intentional. No custom Nihohae sound files are missing.
- The pinned donor contains no Nihohae biome modifier/spawn placement, variant JSON or bucket item; do not fabricate one.

After CI, verify client layer bake, entity texture path `textures/entity/mob/nihohae/nihohae.png`, idle/swim/flop/bite/airborne blending, water steering, surface breach/leap, Cenozoic tags and fossil-to-embryo transmogrification. Count Nihohae as runtime-complete only after those checks. Next candidates: Hesperornis and Hynerpeton after their distinct swimming/bucket/AI dependencies are audited.


### Nihohae Forge 1.20.1 compile contract correction (2026-11-20)

CI run `44761882190` and UP3 run `44761881987` on `a09b9c29574a0491604c64ce77a2fb1684d405cc` reached `:compileJava` and reported six Java errors:

- The target Forge `PrehistoricAquaticMob` implements `Bucketable` for legacy aquatic species. Unlike the donor 2.0.0 base, the Forge base therefore needs the required `getBucketItemStack()` method even for species which do not opt into bucket capture. The base now returns `ItemStack.EMPTY` by default while `canBucket()` remains false; species with real bucket items override it. Nihohae does not gain a bucket item or pickup behavior.
- Forge 1.20.1's `PrehistoricMob.finalizeSpawn` signature includes the target `CompoundTag` argument. Nihohae now forwards that argument and keeps donor variant selection unchanged.
- The existing Forge `PrehistoricMoveControl` has a private `prehistoricMob` member and does not declare donor `doStrafing(boolean)`. Nihohae's isolated controller now stores its own entity reference and declares the donor helper overload without an invalid `@Override`; its movement algorithm is unchanged. The existing target control and other mobs remain untouched.

The same Gradle run printed a `StackOverflowError` after the compiler errors. Reassess only after the corrected Java sources compile. Do not count Nihohae as build-verified until the corrected exact HEAD passes JAR verification, resource validation and dedicated-server smoke; client rendering remains separate.


## Current continuation state: Hesperornis (species 008) integrated, CI pending

Active branch: `up3/forge-1.20.1`. Source-integrated count is **8/34**. Nihohae is build/JAR/dedicated-server verified by Forge run `44763213754`; Hesperornis is not yet CI-verified.

Hesperornis-specific requirements:
- Keep `PrehistoricAmphibiousMob` and its current extra Forge bucket/persistence behavior. Do not switch Hesperornis to legacy `SemiAquaticMob`.
- Hesperornis uses the new `AmphibiousEnterWaterGoal`, `AmphibiousLeaveWaterGoal` and `AmphibiousWanderGoal`. They are intentionally separate from existing `EnterWaterGoal` / `LeaveWaterGoal`, whose target constructors require `SemiAquaticMob`.
- Swimming switches to `NihohaeSwimmingMoveControl`, the existing verified donor-compatible water controller, with Hesperornis parameters 85/10/0.4F. Do not replace the control with vanilla `SmoothSwimmingMoveControl` or alter the global target water control.
- Water travel maps the donor `UP2MobUtils.travelInWater` sequence inline because the helper is not in the target tree. Preserve all four operations and constants.
- Keep the exact entity dimensions 0.8 × 1.9, eye height 1.7, 10 health, 0.25 movement, 2 attack and step height 1.2 (Forge mapping: `STEP_HEIGHT_ADDITION=0.6D)).
- No natural spawn, biome modifier, egg item/block, embryo, recipe, advancement, loot table, structure, or Hesperornis variant JSON is in the pinned donor. Only the spawn egg is registered. The copied `hesperornis_egg.png` remains a resource, not a registered item.
- Hesperornis uses six custom OGGs for hurt/death/idle. Steps reuse frog-step sounds at pitch 0.9. Sound definitions and subtitles are registered; do not add step OGGs.

Next checks on the exact new HEAD: compile, JAR, resource reference validator, dedicated-server smoke; then inspect renderer/model layer bake and in-world model/texture, swim animation types 0-3, land/water navigator switching, water steering/exit, particle and audio playback. Only after this should Hesperornis be considered complete. Next species to audit: Hynerpeton; it has distinct bucket NBT, bask and egg-block behavior, so do not copy it before reading its donor class/dependencies.


## Hesperornis compile correction at HEAD 4ed2544

The first standard Forge run for Hesperornis `44768790699` failed with two constructor names that were not renamed along with the amphibious goal classes. These are fixed in the immediate follow-up: `AmphibiousEnterWaterGoal(...)` and `AmphibiousLeaveWaterGoal(...)`. This changes no AI logic. Rerun and verify whether the trailing `StackOverflowError` persists after compile is clean. Do not start another species batch until the corrected Hesperornis HEAD passes compile/JAR/resource/dedicated-server smoke.


### Hesperornis compile correction after commit 58f1899

CI runs `44769754225` (UP3) and `44769754324` (regular Forge) found two compile mapping issues after the amphibious-goal constructor fix. `SmoothAnimationState` lives in target `com.barlinc.unusual_prehistory.utils`; water malus uses `BlockPathTypes.WATER` on Forge 1.20.1. Both are fixed in the immediate follow-up without changing entity behavior. The same run also ended with Gradle `StackOverflowError` after compiler diagnostics; check again once these source errors are gone. Do not start another species commit until the corrected Hesperornis HEAD passes build/JAR/resource/dedicated-server smoke.


### Hesperornis dimensions/attribute API mapping

After the import corrections, regular Forge run `44770803496` reported further 1.20.1 differences: EntityType.Builder has no `eyeHeight(float)`; EntityDimensions has no `withEyeHeight(float)`; Entity exposes `getDimensions(Pose)` rather than donor `getDefaultDimensions(Pose)`; no `getAgeScale()` on this target; ForgeMod.STEP_HEIGHT_ADDITION is a RegistryObject and needs `.get()`. The current fix removes builder eye height and supplies the donor land/water eye heights with `getStandingEyeHeight`, plus swimming dimensions with `getDimensions`. Preserve current API mappings and run both workflows again before the next species commit.


## Continuation handoff: Hynerpeton package added, CI pending (species 009)

Base HEAD before this package: `852f3a0e6fa7fca108466c5dbb9ce6677d528251`. Active branch remains `up3/forge-1.20.1`. The previously confirmed count remains **8/34** until the exact new HEAD passes compile, JAR verification, resource validation and dedicated-server smoke. Client model-layer bake and in-world rendering are still separate checks. AP remains deferred; do not mix the `average_prehistory` namespace into UP2.

Donor is the pinned UP2 2.0.0 tree at `Unusual-Prehistory-2-old-main/`, commit `1130eda9daf841486721cdb4c955009e5c3dadb9`.

### Hynerpeton behavior and Forge 1.20.1 mapping

- Entity type: `CREATURE`, size `0.8 × 0.5`, eye height `0.3`, tracking range 10. Attributes: 10 health, 0.24 movement speed, donor step height 1.1 mapped as Forge `STEP_HEIGHT_ADDITION +0.5` over vanilla 0.6.
- The entity extends target `PrehistoricAmphibiousMob`; it uses `SmoothAmphibiousNavigation`, land `PrehistoricMoveControl` / `PrehistoricLookControl`, and water `PrehistoricSwimmingMoveControl(85,10,0.3F)` / `PrehistoricSwimmingLookControl(10)`. Navigator switching remains local to Hynerpeton.
- Preserved AI: panic goal (1.6 speed, 10/4 search parameters, escape-to-water enabled), avoidance of the existing `DIPLOCAULUS_AVOIDS` entity tag (10-block range, 1.6 speed, water escape), piscivore temptation, amphibious enter/leave-water goals, swim and amphibious-wander goals, look-at-player, random look, and random bask/sit goal.
- Preserved water travel: relative movement, self movement, 0.9 velocity damping, and 0.005 upward correction on horizontal collision while the eye is submerged and a path remains. No shared water controller or common mob base was rewritten.
- Preserved animation state selection: land idle, water idle, and two alternating bask poses. The full donor model and animation-definition source were retained; the target renderer returns `entity.getVariantTexture()`.
- Hynerpeton is a piscivore. It uses the existing `DIET_PISCIVORE` tag and does not receive an invented diet or spawn condition.
- Bucket capture is enabled. The bucket item uses the donor empty-fish-bucket sound. The donor's `fromBucket()` false / no-op `setFromBucket` behavior is retained. The Forge parent still performs its normal variant/age/from-egg/pacification NBT handling; Hynerpeton adds donor `Pacified` boolean and `Owner` UUID persistence, including legacy string-owner conversion, then restores tame ownership.
- No natural-spawn/biome rule is present in the pinned donor. Do not invent one.

### Raft egg block

- A separate `RaftEggBlock` is used. It is a 16px-wide, 1.5px-high floating egg layer and survives only over water with empty fluid at the egg's own position.
- Donor passes `hasStages=false`; therefore this egg does **not** show the generic crack-stage progression or play `SNIFFER_EGG_CRACK`. Keep that distinction.
- Incubation is 24,000 ticks, shortened to 12,000 ticks when a bubble column is directly below. The timer pauses while the block below is tagged `PREVENTS_EGG_HATCHING`. A timer and total duration are persisted in the existing Forge `ExtraDataBlockEntity`; no separate new block-entity registry type was added.
- Hatching uses `FROGSPAWN_HATCH`, produces one hatchling plus a 1-in-5 chance of a second, marks offspring as babies and `fromEgg`, finalizes spawn via Forge 1.20.1 API, and triggers `SUMMONED_ENTITY` for the egg placer. Bubble-column and blocked-hatch particles are retained.
- The block uses the existing `EXTRA_DATA_BLOCK_ENTITY` type. The item is placed on water through the existing `registerWaterEggBlock` helper. Its block-state JSON deliberately uses the donor's empty selector, matching existing water-egg states despite the shared `HATCH` property.

### Acquisition, tags, audio and visual assets

- Added entity, attribute, client renderer/layer, spawn-egg and bucket registration.
- The spawn egg keeps donor colors `0x292623` and `0xefa32b`. Bucket is a separate one-stack item.
- Transmogrification maps `COMBUSTIBLE_FOSSIL` to `HYNERPETON_EGGS` in 1,200 processing ticks. The recipe-mapping tag contains the spawn egg, combustible fossil, egg block item and bucket. Hynerpeton is added to `PALEOZOIC_MOBS`, the egg to `PALEOZOIC_EGGS`.
- Donor does not ship Hynerpeton-specific OGGs. The exact donor sound definitions reuse the existing seven target Diplocaulus OGGs (death1, hurt1-2, idle1-4); step uses the existing vanilla frog-step set at pitch 0.9. Do not add duplicate OGG copies.
- The donor renderer's flat lookup `textures/entity/mob/hynerpeton.png` is wrong: the actual body PNG is nested at `textures/entity/mob/hynerpeton/hynerpeton.png`. The target renderer uses the base class's nested fallback texture location.
- Added the donor block texture, egg-item texture, bucket texture and Paleopedia icon at their exact namespace-relative paths. The item texture `hynerpeton_tail.png` exists in the donor but has no registration or code reference in the pinned runnable source; it is intentionally not turned into a new item.
- Donor Paleopedia text claimed tail autotomy and an exploding detached tail, but a full pinned-tree search found no corresponding entity method, AI goal, entity, projectile, item registration or reference. The target entry now documents only the code-backed amphibious, piscivore and basking behavior. Do not claim tail autotomy is implemented unless runnable donor code is found in a later authoritative source.

### Acceptance checklist

1. Run exact-HEAD Forge compile, JAR verification, resource-reference validation and dedicated-server smoke.
2. Check the Hynerpeton body texture path against the renderer fallback, egg block/item and bucket item model textures, Paleopedia icon, blockstate/model links, and all seven reused OGGs.
3. Run client model-layer bake, then inspect land idle, swim idle, both bask poses, water/land navigator switching, water steering, bucket pickup/placement with pacified/tamed ownership, raft placement on water, bubble-column acceleration, timer pause, and hatching.
4. Do not increase the verified count from 8/34 until steps 1-3 are appropriately recorded. Next species selection must be based on the live donor dependency audit, not stale conversation summaries.

 
### Hynerpeton raft egg correction after package commit

Follow-up commit `e127c7aec23b2228d3d799a52cfeb94947c6b623` corrects one parity issue found during post-commit source reinspection. The pinned donor constructs `RaftEggBlock` with `hasStages=false`, so the Forge target must not play `SNIFFER_EGG_CRACK` or increment the shared `HATCH` state. Both behaviors were removed. Hatchlings now appear centered at `pos.y + 0.5`, preserving the floating raft layer's placement. The dedicated Forge build and UP3 resource/build workflow must run on the corrected final HEAD; the first build triggered by package commit `b104027` predates this correction and must not be treated as final acceptance.

### Compile correction after the first Hynerpeton CI run

The first CI compile reported an unmatched method/class brace in the new `ExtraDataBlockEntity` hatch-time accessors. Corrected in the follow-up commit after `da7f96c`: `load(CompoundTag)` is closed before the hatch-time getters/setters, and the class now closes after those accessors. Do not treat the earlier build result as accepted. The final exact HEAD must pass compile, JAR verification, static resource validation and dedicated-server smoke.

### Paleopedia target-schema correction

The Hynerpeton entry now follows the live Forge branch's Paleopedia schema (`mob_entry_1` / `mob_entry_2`), matching existing `diplocaulus` and `hibbertopterus` entries. It uses the `revive_hynerpeton` unlock, existing Late Devonian era art, raft-egg clone display, and only code-backed bucket/piscivore/basking features. The older donor `mob_display` / `mob_features` entry format was not retained because it does not match this target branch's current entries.

### Hynerpeton compile fixes and exact fossil registration

The first Forge 1.20.1 compile reported API and missing-registry errors. The package now maps eye height through `getStandingEyeHeight(Pose, EntityDimensions)` instead of the unavailable 1.21+ `EntityType.Builder.eyeHeight`, calls the target one-argument `TamableAnimal#setTame(boolean)`, uses public visibility for the Block API overrides, and uses the existing static item-registry import in the model provider.

The fossil dependency was not replaced with a different existing fossil. Donor UP2 registers the specific `COMBUSTIBLE_FOSSIL` for Hynerpeton; the target branch lacked that registration. Added it through the existing `registerFossilItem("combustible")` helper, its item model provider entry, exact donor texture, generated model, language key, and retained it as the input in the existing 1,200-tick transmogrification recipe and recipe-mapping tag.

The exact source build after these changes remains pending. Do not mark Hynerpeton verified or increase the 8/34 counter until the resulting HEAD passes compile, JAR verification, resource-reference audit and dedicated-server smoke; client model/render checks are also separate.


## Forge 1.20.1 remapping constraint: custom navigation interfaces

Do not declare a custom interface method with the same name and descriptor as a Minecraft superclass method when the implementation extends that Minecraft class. Forge production reobfuscation can rename the concrete override as a Minecraft method while leaving the custom interface method unchanged, producing an `AbstractMethodError` even though the development compile succeeds.

Known case: do not use `ExtendedNavigator#getPath()`. Use the distinct `getNavigationPath()` contract and delegate from the concrete `PathNavigation` subclass to `super.getPath()`. All four smooth navigation implementations must keep the custom method. The UP3 build workflow guards this contract.

See `UP3_RUNTIME_TEST_FINDINGS.md` for the latest user-side runtime findings and unresolved resource/data issues.


## Current runtime QA continuation (2026-11-21)

Before making further species or runtime changes, read **`UP3_RUNTIME_AUDIT_TASKS.md`**. It contains the user's latest feedback, source-backed comparisons against the pinned UP2 2.0.0 / Minecraft 1.21.1 donor, current Transmogrifier model fixes, Antarctopelta and Dire Wolf behavior findings, and the prioritized task checklist. Update it as each task is completed.

Important current findings:
- Transmogrifier had a donor-inherited parent/texture-variable mismatch. The active target's base and lit block models are now changed to `minecraft:block/cube`; the item model now requests front GUI lighting. Runtime visual validation is still pending.
- Antarctopelta's donor and target both have `HurtByTargetGoal` but no melee attack goal. It is not designed to attack its attacker in the pinned donor. Its actual damage/hurt-sound response to a survival-player hit still needs an in-game test.
- Dire Wolf's donor and target both lack a retaliation/melee attack goal. Its model UV layout and 128x128 PNG are identical to the donor; the target renderer path is already corrected to the real nested PNG. The user asked to remove Dire Wolf; see the complete removal checklist in `UP3_RUNTIME_AUDIT_TASKS.md`. Do not leave stale registry, model, tag, loot, recipe or localization references.
- Every retained animal needs a full donor-backed content audit, including fossils, spawn/summon eggs, placed egg content where applicable, loot/drops and all associated data/assets. Absence in donor must be explicitly recorded rather than fabricated.

Do not mark these issues complete based only on a static inspection or successful build. Keep source comparison, CI, dedicated server, client rendering and in-world behavior as separate evidence states.

## Current continuation: runtime fixes and removal batch (2026-11-21)

The latest target commits supersede the older Dire Wolf state notes above: **Dire Wolf and Grug are removed from the active target**. Their pinned donor source remains read-only. The Pummel and Snatch disc is retained as an independent item/music feature.

Transmogrifier now has explicit six-face inactive and active block models instead of relying on inherited face-variable resolution. The item model's front-light setting remains. This is a static source correction; do not claim it is visually fixed until a client launch and in-world test confirm all four directions, lit/unlit states and item appearance.

Nihohae's lack of drowning on land matches the pinned donor's empty `handleAirSupply(int)` override. Aquilolamna now uses its own Forge-adapted copy of the donor swimming controller; other species retain their existing controllers.

The creative tab and fossil recipe mappings now expose all active registered mob acquisition content that had been omitted: spawn eggs, fossils, embryos/throwable eggs, buckets and laid egg blocks. The fossil/egg audit remains donor-driven; missing donor content is not fabricated.

## Next planned port priorities

Read `UP3_NEXT_PRIORITY.md` for the exact sequence requested by the developer:
1. Lorrainosaurus
2. Cryptoclidus
3. Austroraptor
4. Archaeology system: three structures, brushable suspicious-block-style discovery block, a revealed secondary block, and fossil drops when the revealed block is broken.

Do not start AP integration or change the donor snapshot while executing this sequence.

## Current continuation state (2026-11-21)

Latest batch is on `up3/forge-1.20.1` at `c066eabef9cc16d39404d8969bf891ccee703114`. The full UP3 exact-HEAD run `44837031173` passed DataGen, strict resource validation, Forge build, JAR inspection and source/reference resource audit. Verified private release: [UP3 verified build #41](https://github.com/Xinees/up2-recap/releases/tag/up3-verified-44837031173-attempt-1).

Dire Wolf and Grug are fully removed from the active target; donor snapshots are unchanged and the independent Pummel and Snatch disc remains. Transmogrifier's active/inactive six-face models now define explicit cube faces; Aquilolamna uses the dedicated donor-derived swimming controller; Nihohae's no-drowning-on-land behavior was confirmed to match its donor. Registered acquisition items/egg blocks are exposed in the creative tab and fossil/entity period tags are donor-aligned.

The normal Forge workflow `44837031175` passed compilation and JAR existence checks; dedicated-server/common-Mixin smoke was still in progress when this handoff was updated. User-side client tests for Transmogrifier appearance/item/screen lighting and Aquilolamna movement remain pending and must be recorded separately.

Next ports are explicitly ordered in `UP3_NEXT_PRIORITY.md`: Lorrainosaurus, Cryptoclidus, Austroraptor, then archaeology structures and the brush/reveal/break fossil block interaction. Do not start any of them until the developer gives the next command.


## Current repository continuation state (2026-11-22)

- Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY` (private).
- Active implementation branch: `main` (use the live branch ref for the current commit SHA).
- Read-only donor/reference branch: `original-mods`, current branch commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`; the UP2 2.0.0 donor source subtree remains `534107f09cf3b3ade3b0a29057ef3a5b63389e69`.
- The three active Forge build workflows use `[self-hosted, linux, x64]`. The runner executes on the developer's Windows 10 machine through WSL2, at `~/actions-runner`, started with `./run.sh`, using Java 17. The Linux labels describe the Runner host environment only; the project target remains Minecraft 1.20.1 / Forge / Java 17.
- New-repository Actions status: test-build run [#2](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/44971520953) is queued for source commit `f9cad5581035d065e578359f4b0243732febe907`; run #1 was cancelled. No successful build on the migrated repository has yet been established. Check that the self-hosted Runner is registered and online for this repository before treating CI as operational.
- The current `SmoothAnimationState` fade-out stop condition matches the donor's `factor < 0.001F` behavior. The misplaced duplicate under root-level `main/java/` has been removed; the current tree has no such duplicate.

The dated continuation notes above this section are historical records from the former repository layout. Use this section, `UP3_REFERENCE_LOCK.json`, and the current branch policy as the authoritative post-migration state.
