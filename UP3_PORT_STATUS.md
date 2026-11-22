# UP3 Forge 1.20.1 port status

> Older dated entries below are historical records from the predecessor repository and branch. The current active target is `main`; the read-only donor is on `original-mods`.

## Target and pinned source baselines

- Working branch: `main` (post-migration active implementation branch)
- Target: Minecraft 1.20.1, Forge 47.2.x, Java 17
- Primary mod ID: `unusual_prehistory`
- **Target/template:** official UP2 1.4.3 Forge source, https://github.com/platypushasnohat/Unusual-Prehistory-2-old/tree/1.20.1
- **Target template commit:** `650280961b9d1c294bb5a2c1d210d977e0be5d09`
- **UP2 2.0.0 mob/content donor:** `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY` branch `original-mods` (read-only), exact directory [ `Unusual-Prehistory-2-old-main/` ](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/tree/original-mods/Unusual-Prehistory-2-old-main)
- **Mirror branch commit / donor source tree:** `34c67daacb9e93ccbd1aaceec12a53b13e608fda` / `534107f09cf3b3ade3b0a29057ef3a5b63389e69`
- **Original donor import commit:** `1130eda9daf841486721cdb4c955009e5c3dadb9` (historical provenance)
- **Donor platform:** UP2 2.0.0, Minecraft 1.21.1, NeoForge 21.1.235, Java 21
- **AP reference:** `original-mods/Average-Prehistory-main/`, intentionally deferred.

The roles are strict: the official 1.20.1 branch is the Forge target/template; `original-mods/Unusual-Prehistory-2-old-main/` is the read-only source from which UP2 2.0.0 mobs, supporting systems and resources are migrated. The active Forge target is `main`. Do not treat the donor snapshot as the target project or the old Forge template as the source of new 2.0.0 mobs.

## Imported baseline

The complete official 1.4.3 Forge source tree was imported into this branch. The `gradlew` Git mode was corrected from `100644` to `100755`.

The first build of the imported baseline succeeded:
- Workflow run: `44625772622`
- Commit: `d76cd7258681a8aa8d1ad1dd8c384da3d2c2c87f`
- Command: `./gradlew --no-daemon --stacktrace build`
- Result: `BUILD SUCCESSFUL`, 15 actionable tasks.

This result applies to the baseline before UP3 Pose/navigation changes. It is not evidence that the current UP3 code compiles.

## Implemented UP3 code

### Unified custom poses

Added:
- `src/main/java/com/barlinc/unusual_prehistory/entity/utils/UP3Poses.java`
- Updated `src/main/java/com/barlinc/unusual_prehistory/mixins/PoseMixin.java`

The unified pose list retains legacy UP2 1.4.3 names, adds new UP2 2.0.0 names and includes AP's unique names for the later one-mod integration. The mixin skips names already present in vanilla `Pose`, uses the Minecraft 1.20.1 two-argument enum constructor and adds only missing values.

Known caution:
- Mixin annotation processing reported that it could not resolve the synthetic `Pose.$VALUES` shadow field.
- This has not been runtime-verified. Do not silence the warning or claim Pose registration works until client and dedicated-server startup prove the mixin applied and every pose is available.
- The 1.21.1 three-argument constructor must not be used on this 1.20.1 target.

### Navigation subsystem ported from UP2 2.0.0

Added:
- `entity/ai/navigation/ExtendedNavigator.java`
- `entity/ai/navigation/SmoothGroundNavigation.java`
- `entity/ai/navigation/SmoothWaterNavigation.java`
- `entity/ai/navigation/SmoothAmphibiousNavigation.java`
- `entity/ai/navigation/SmoothFlyingNavigation.java`

Updated:
- `PrehistoricMob.createNavigation(Level)` uses `SmoothGroundNavigation`.
- `PrehistoricAquaticMob.createNavigation(Level)` uses `SmoothWaterNavigation`.
- The aquatic base has the 2.0-style shallow-water navigator switch. Its opt-in defaults to false.
- Water navigation adapts the 2.0.0 `mob.isInLiquid()` call to Forge 1.20.1 `mob.isInFluidType()`.

The original 1.4.3 Access Transformer already exposes `Path.nodes`, which the new `ExtendedNavigator` uses. The previous `SmoothGroundPathNavigation` remains in source for direct call sites and comparison. The new `SmoothFlyingNavigation` is added but is not yet wired into the active flying base.

### New common mob bases added

Added Forge 1.20.1 adaptations:
- `entity/mob/base/PrehistoricAmphibiousMob.java`
- `entity/mob/base/PrehistoricSchoolingAquaticMob.java`

These are present in UP2 2.0.0 but absent from the 1.4.3 source base. They provide amphibious navigation, synced time-on-land/time-in-water behavior, no aquatic flopping for amphibious species and schooling leader/follower behavior.

The old aquatic base's `Bucketable` and bucket NBT behavior remains preserved pending a deliberate species-by-species audit. It was not silently removed just because 2.0.0 has a different common base.

### AP integration preparation

No AP entity, registry, renderer, event or resource classes have been merged. Shared pose support is prepared, but the eventual integration still requires AP's old APIs to be adapted to the final UP3 bases.

Read:
- `UP3_AP_INTEGRATION_PREP.md`
- `UP3_MOB_BASE_API_AUDIT.md`

## Migration audits and handoff documents

- `UP3_HANDOFF.md`: pinned sources, branch rules, system-wide port policy and testing requirements.
- `UP3_MIGRATION_AUDIT.md`: UP2 1.4.3 vs 2.0.0 inventory, entity ID changes, API/registry/network/mixin changes, aquatic opt-ins and subsystem order.
- `UP3_MOB_BASE_API_AUDIT.md`: detailed differences in `PrehistoricMob` state, APIs, variants, pacification, riding, food and jukebox behavior.
- `UP3_AP_INTEGRATION_PREP.md`: AP dependencies, event/registry consolidation, pose/network collisions and per-entity risk.
- `UP3_REFERENCE_LOCK.json`: source baseline lock.
- `tools/validate_resources.py`: static JSON, model texture, blockstate model and sound-file reference validator.

## CI diagnosis and current validation state

### Problems found and fixed

1. The upstream `gradlew` was not executable on Linux. Its Git mode was changed to `100755`.
2. An initial workflow YAML was malformed by a string-edit operation. GitHub reported failures with zero jobs. The workflow was rewritten in full and checked by fetching the stored file.
3. A previous workflow used `clean build`. This is unsafe with ForgeGradle 5.1 in this project: ForgeGradle creates its mapped Forge JAR under `build/fg_cache` during project configuration, then Gradle's `:clean` task deletes that cache before `:compileJava`. This produced thousands of missing `net.minecraft.*` and `net.minecraftforge.*` imports. A separate failed run also hit `Invalid patcher dependency, could not resolve universal: null` during ForgeGradle configuration.

### Current workflow

`.github/workflows/up3-build.yml` has been rewritten and checked:
- Triggered manually or by changes to `UP3_BUILD.flag` on this branch.
- Checks out the exact pinned UP2 2.0.0 reference snapshot.
- Uses Java 17.
- Runs `./gradlew --no-daemon --stacktrace build` without `clean`.
- Checks the JAR, mods.toml, Access Transformer, mixin config, asset namespace and required UP3 pose/navigation classes.
- Rejects NeoForge API imports in target Forge source.
- Runs the resource-reference validator and uploads the JAR/report artifact.

A controlled run was started:
- Workflow run: `44630338507`
- Tested commit: `30663e15df2d61467f6ffeab5d7c11ec4946860a`
- At the last API check it remained `in_progress` on the Gradle build step, and job logs were not yet downloadable. No compile result is claimed.

The run started before `PrehistoricAmphibiousMob`, `PrehistoricSchoolingAquaticMob`, `SmoothFlyingNavigation` and subsequent audit updates were added. It completed on 2026-11-19 at 22:42:40 UTC and failed during `compileJava` with two real errors in `ExtendedNavigator`: Minecraft 1.20.1 has `BlockPathTypes`, while the copied 1.21.1 implementation referenced `PathType`. The source was corrected to `BlockPathTypes` in commit `9d14f8356871162f060a210794af9583205497c2`. This was a genuine version API mismatch, not a ForgeGradle cache issue. A new controlled build is required to validate the corrected navigation and the additional base/helper classes.

## Flying hierarchy: do not overwrite blindly

The 1.4.3 source already contains its own `PrehistoricFlyingMob`, with legacy fields used by old Pterodactylus and Kimmeridge code, including `flyProgress`, `groundTicks` and `landingFlag`.

UP2 2.0.0 reorganizes flying into:
- `PrehistoricFlyingMob`
- `PrehistoricClimbingFlyingMob`
- `PrehistoricWallAttachingFlyingMob`
- `AmbientFlyingMob`

The common 2.0.0 flying behavior also changes navigation, movement control, collision/fall logic and automatic flight/landing conditions. The old base has species-specific behavior that is not a one-to-one API match. Do not replace it before migrating its entity subclasses and animation consumers.

## Exact 2.0.0 shallow-water navigation opt-ins

Verified species overrides with `shouldUseShallowNavigation() == true`:
- Aegirocassis
- Leedsichthys
- Prognathodon
- Tusoteuthis

Cameroceras uses a custom switch between smooth ground navigation while crawling and smooth amphibious navigation otherwise. Several other species use the distinct amphibious or schooling aquatic bases. Keep the default shallow-water opt-in false.

## Remaining verification

- Controlled build run `44630338507` result is not yet available.
- The later-added amphibious/schooling/flying navigation helper files are not yet included in a completed CI build.
- JAR archive checks and resource reference audit have not completed successfully on a latest-source commit.
- Dedicated-server startup has not been tested.
- Client startup and actual Pose mixin application have not been tested.
- Pathfinding, school leader/follower behavior and aquatic shallow-water switching have not been tested in a world.
- UP2 2.0.0 parity is not complete.
- AP integration is not complete.

## Current truth

UP2 1.4.3 Forge is the imported source baseline. UP3 now has a unified Pose registry, first navigation ports, new amphibious/schooling aquatic bases and migration documents. It is not yet a verified playable port. Do not label it stable until the latest source compiles, the archive checks pass, and client/dedicated-server runtime tests succeed.


## UP2 2.0.0 species migration

### Batch 001: Antarctopelta staged

Added source for the new species, its three donor AI goals, full model/renderer/animation, Forge registration, attributes, spawn egg and four sound events. Supporting texture/sound assets, item models, recipe-mapping tag, fossil-category and mesozoic-entity tags, sound definitions and English translations are included.

Version-specific mappings preserve the donor's eye height 1.1F and total step height 1.1F using the target's Forge 1.20.1 APIs. Exact source IDs and resource details are in `UP3_MIGRATION_LOG.md`.

Compilation, archive checks, dedicated-server startup, client rendering and in-world behavior are still unverified. Do not call the species playable until the relevant tests pass.


A code review against Forge 47.2.0 JavaDocs confirmed the correct hook is `LivingEntity.getStandingEyeHeight(Pose, EntityDimensions)`, not `Entity.getEyeHeight`, which is final on LivingEntity. The branch has been restored to the correct override and requires a fresh build for the current HEAD.



### Batch 002: Aquilolamna integrated

Added the UP2 2.0.0 Aquilolamna source, custom swim goal, complete model/renderer/animation, texture, entity/item/model-layer/attribute/client registrations, spawn egg, piscivore and recipe-mapping tags, avoidance-tag merge and language entries.

Ported the required aquatic tilt/roll and parameterized tail-yaw support, plus partial-tick animation helpers. Existing 1.4.3 no-argument tail update remains available to legacy mobs.

The donor's Stethacanthus-bucket association is preserved and documented as a source oddity for developer review. No natural spawn rule or new Aquilolamna sound events were invented.

Compilation, resource validation, JAR checks, client/server startup and in-world behavior remain pending. Do not count this batch as playable until tested.



### Build-API correction

The first batch-001 compile identified a missing `DIET_HERBIVORE` tag key/data file and the 1.21.1 four-argument `finalizeSpawn` signature. The shared herbivore tag is now defined in the 1.20.1 plural tag path, and both migrated species forward the target's required `CompoundTag` argument. Rebuild the corrected HEAD before further species work.



### Animation API namespace correction

The first batch-002 build also exposed duplicate partial-tick overload signatures in the target animation helpers and stale donor tag-package imports in Aquilolamna. The partial-tick methods now have explicit names, preserving the old speed/factor overloads used by legacy models. Aquilolamna uses the target's `registry.tags` package. A new build is required to validate this correction.



### Shared behavior alignment from Dire Wolf audit

The shared Eepy particle algorithm now matches the pinned UP2 2.0.0 source (60+random(20) tick interval, donor particle position and zero velocity), and the shared nearest-attackable target goal now also blocks tame mobs in both acquisition and continuation checks. These were observed source-version divergences, not species-specific patches. Re-test affected existing species against the 2.0.0 donor after compilation.


The target `cenozoic_mobs` entity tag now includes Dire Wolf. The `cenozoic_eggs` tag intentionally remains unchanged because the donor does not classify its spawn egg there.


A final donor-vs-target base audit also suppressed the 1.4.3 automatic tail-yaw tick only for Dire Wolf and aligned shared passenger tail-yaw reads with the 2.0.0 base.


## Legacy Mosasaurus removal / AP ownership

The old UP2 1.4.3 Forge Mosasaurus is intentionally removed from the UP3 target. Its entity and multipart classes, spawn egg, embryo, model/renderer/animation/held-mob layer, sound registrations/assets, spawn/attribute/client registrations, species-specific entity/item tags, banner pattern, paleopedia entries and Mosasaurus-only generated resources are removed together.

The UP2 2.0.0 donor does not register a Mosasaurus. The planned combined project will use AP 1.0.0's Mosasaurus under the existing `average_prehistory` namespace after the UP2 port stabilizes. Do not restore the old `unusual_prehistory:mosasaurus` implementation. Shared mesozoic fossil/banner recipes and `surge_fossil` are retained; the UP2 2.0.0 donor associates `surge_fossil` with Prognathodon.


## Post-removal compile cleanup (2026-11-20)

The first CI run after removing the old UP2 Mosasaurus (commit `125c5be1a819d59bcb151a875b554d4364deae67`, run `44738132249`) reached `:compileJava` and identified stale datagen/creative-tab references to the removed registry symbols. The failed compilation is not evidence of a new species problem.

The follow-up cleanup removes those stale references from:
- `UP2LanguageProvider`
- `UP2ItemTagProvider`
- `UP2SoundDefinitionsProvider`
- `UP2ItemModelProvider`
- `UP2EntityTagProvider`
- `UP2RecipeProvider`
- `UP2AdvancementProvider`
- `UnusualPrehistory2Tab`

The Onchopristis revival advancement now follows Majungasaurus directly. Old Mosasaurus avoidance/target entries are no longer generated. The legacy `SURGE_FOSSIL` item remains; the 2.0.0 donor associates it with Prognathodon, so its old Mosasaurus embryo recipe was removed pending the Prognathodon port. The previous DireWolf `SmoothAnimationState` import was also corrected before the run; no compile result for that correction is claimed because the stale references stopped compilation.

A new controlled build is required after this cleanup commit. Do not start the next species batch until the shared source compiles again.


## CI correction after Mosasaurus removal

Workflow run `44739208411` on cleanup commit `5ea85173ff147f555547efc7924777da0fbf625e` failed at `:compileJava` because removing the legacy Mosasaurus advancement line also accidentally removed the declaration of `reviveOnchopristis`, while the Pachycephalosaurus advancement still referenced it. This was a dangling source-generation reference, not an entity migration/API error.

The declaration has been restored from the UP2 2.0.0 donor sequence using the existing Forge 1.20.1 mapping:
`reviveMajungasaurus -> reviveOnchopristis (ONCHOPRISTIS_SAC) -> revivePachycephalosaurus`.
Do not replace this with an invented predecessor or omit the Onchopristis entry.


### Forge 1.20.1 ambient leash API mapping

CI run `44741857690` for batch-003 commit `263a117a981b289bfdc00adf155ca826c052bc20` failed at `:compileJava` on the `AmbientMob.canBeLeashed()` override. The donor's 1.21.1 no-argument signature does not exist on the Forge 47.2 / Minecraft 1.20.1 target. Forge 1.20.1 exposes `Mob.canBeLeashed(Player)`; the target now overrides that exact signature and returns false, preserving donor no-leash behavior without an inert shim. The repeated build must validate this correction before batch 003 is considered compile-clean.


## Species migration batch 004: Saltopus

Saltopus source integration has been staged on the active branch, bringing the migrated species count to 6/34:
- Antarctopelta
- Aquilolamna
- Dire Wolf
- Ampyx
- Setapedites
- Saltopus

Saltopus includes its complete custom jump state machine/controllers, synchronized leap state, donor RandomLeapGoal, model/renderer/full animation definitions, spawn egg, diet and recipe-mapping tags, attributes and client registrations. Its renderer path was corrected to the actual donor texture location `textures/entity/mob/saltopus/saltopus.png`; the upstream flat path was wrong. It reuses existing Dromaeosaurus sound events and has no unique sound assets or biome spawn rule. See `UP3_MIGRATION_LOG.md` and `UP3_RESOURCE_AUDIT.md`.

The batch has not yet been CI-verified or client-render-tested at the point of this update.


### CI failure and correction for batch 004

The first CI run for Saltopus, `44747012855`, failed at `:compileJava` on `ab7351a03d3dd6661f50be4d801104253bd2cbf0`. The primary compiler error was an incorrect import in `Saltopus.java`: `UP2ItemTags` was imported from `com.barlinc.unusual_prehistory.tags`, while the target class package is `com.barlinc.unusual_prehistory.registry.tags`. The target import is corrected in the follow-up commit without changing any gameplay logic.

A `StackOverflowError` was also printed after the primary compile failure. Its relationship to the compiler failure is not yet established. Do not mark Saltopus build-clean or playable until the new exact-HEAD CI run passes. Client-side model bake, texture rendering and animation inspection remain distinct pending checks.


### Second Saltopus compile correction on 2026-11-20

The verification runs on commit `17b98bb777a83c0f0af1c20861914a982e2b37d3` (`44754119073`, `44754118845`) confirmed two further `:compileJava` errors after the tag import was corrected:

1. Forge 1.20.1 exposes only `LivingEntity.getJumpPower()`; UP2 2.0.0's 1.21.1 source calls the newer `getJumpPower(float)` overload. Saltopus passes `power / 0.42F` to scale the 0.42 base jump strength to the selected 0.4F/0.7F leap. The 1.20.1 equivalent is now `power + this.getJumpBoostPower()`, retaining the vanilla jump-boost contribution without using the unavailable 1.21 overload.
2. Saltopus landing behavior references the separate `gastric_brooding_frog_step` sound event. The donor definition uses four vanilla frog step sounds at pitch `0.93F`; no dedicated OGG files are required. The Forge target now registers the exact event, adds the matching sound-definition provider entry and subtitle translation. This preserves the donor event ID and pitch instead of substituting another sound.

The `StackOverflowError` appeared after the compiler reported source errors and is not yet classified as an independent failure. Re-evaluate it after a clean `:compileJava`. Saltopus is not accepted until the new commit passes compilation, JAR verification, resource-reference validation and dedicated-server smoke. Client model bake and in-world visuals remain separate acceptance checks.


### Species 007: Nihohae source/resource integration complete; CI pending

Added the Nihohae entity, isolated swimming and leap controllers, original model/animation/renderer, entity and item textures, paleopedia icon, spawn egg, embryo, dolphin fossil, recipe/advancement/tag JSON, entity/attribute/client registrations and item tags.

The existing Forge `PrehistoricAquaticMob` base was deliberately retained to avoid losing its 1.20.1 bucket/persistence/NBT behavior for other species. Shared water AI files were not overwritten. Current source-integrated count: **7/34**. Do not mark Nihohae build-verified until the new HEAD passes compile, JAR verification, resource validation and dedicated-server smoke; visual runtime checks are separate.


### Nihohae Forge 1.20.1 compile contract correction (2026-11-20)

CI run `44761882190` and UP3 run `44761881987` on `a09b9c29574a0491604c64ce77a2fb1684d405cc` reached `:compileJava` and reported six Java errors:

- The target Forge `PrehistoricAquaticMob` implements `Bucketable` for legacy aquatic species. Unlike the donor 2.0.0 base, the Forge base therefore needs the required `getBucketItemStack()` method even for species which do not opt into bucket capture. The base now returns `ItemStack.EMPTY` by default while `canBucket()` remains false; species with real bucket items override it. Nihohae does not gain a bucket item or pickup behavior.
- Forge 1.20.1's `PrehistoricMob.finalizeSpawn` signature includes the target `CompoundTag` argument. Nihohae now forwards that argument and keeps donor variant selection unchanged.
- The existing Forge `PrehistoricMoveControl` has a private `prehistoricMob` member and does not declare donor `doStrafing(boolean)`. Nihohae's isolated controller now stores its own entity reference and declares the donor helper overload without an invalid `@Override`; its movement algorithm is unchanged. The existing target control and other mobs remain untouched.

The same Gradle run printed a `StackOverflowError` after the compiler errors. Reassess only after the corrected Java sources compile. Do not count Nihohae as build-verified until the corrected exact HEAD passes JAR verification, resource validation and dedicated-server smoke; client rendering remains separate.


### Species 008: Hesperornis source/resource integration (CI pending)

Hesperornis is now added as an amphibious water creature with full donor entity/model/animation/renderer, its own amphibious water-transition goals, sound events/audio, two body textures, paleopedia icon, egg texture, spawn egg, tags and client/server registrations. The target `PrehistoricAmphibiousMob` base and old `SemiAquaticMob` goal implementations were kept separate.

Current source-integrated species count: **8/34** (six earlier species + Nihohae + Hesperornis). Nihohae's exact-HEAD Forge build and dedicated-server smoke passed in run `44763213754`; UP3 run `44763213666` passed build, JAR and resource-link validation but its artifact-upload step hit the GitHub storage quota. Hesperornis awaits its own current-HEAD CI and client visual verification.


### Hesperornis compile correction

Forge run `44768790699` on Hesperornis commit `4ed2544ca48644ce89e2c7288278aed5b8de1737` reached `:compileJava` and reported two invalid constructor declarations: the newly renamed classes `AmphibiousEnterWaterGoal` and `AmphibiousLeaveWaterGoal` still had constructor names `EnterWaterGoal` and `LeaveWaterGoal`. The constructors are now renamed to match their new classes. No goal conditions, thresholds, target selection or movement logic changed.

The same Gradle log reported `StackOverflowError` after those Java compiler errors. This remains unclassified; rerun the full build after the constructor correction to see whether it persists independently. Hesperornis is not build-verified until the corrected HEAD passes compile, JAR, resource audit and dedicated-server smoke.


### Hesperornis API mapping fix pending verification

The Hesperornis compile on commit `58f1899` reported a wrong SmoothAnimationState package and donor `PathType` enum name. Both are corrected in the next commit to the existing target `utils.SmoothAnimationState` and Forge 1.20.1 `BlockPathTypes.WATER`, preserving values and behavior. Wait for exact-HEAD CI before marking Hesperornis build-clean.


### Hesperornis: Forge 1.20.1 dimensions mapping updated, CI pending

The entity builder no longer calls the unavailable `eyeHeight(float)`; the entity overrides `getDimensions(Pose)` and `getStandingEyeHeight(Pose, EntityDimensions)` using the donor's land/water sizes and eye heights. Age scaling maps to 0.5 for babies, 1.0 for adults. The Forge step-height attribute uses its registered value `.get()`. New exact-HEAD CI is required.


### Species 009: Hynerpeton source/resource package added; verification pending

Hynerpeton has been added to the branch as a complete source/resource package: amphibious entity AI and controls, full model/animation/renderer, nested body texture and Paleopedia icon, bucket with owner/pacification NBT, raft egg block with persistent 24k/12k incubation timer, spawn egg, audio definitions, tags, transmogrification recipe and advancement.

The package preserves the donor's `hasStages=false` raft egg behavior; do not add crack-stage progression. Donor step sounds reuse vanilla frog steps at pitch 0.9 and the custom entity sounds reuse existing Diplocaulus OGGs. Donor renderer's flat texture path was incorrect; target resolves the nested body texture.

The donor's Paleopedia entry described tail autotomy/explosive tail behavior, but the pinned runnable source contains no implementation or registrations for this feature. The target Paleopedia page was corrected to describe only code-backed amphibious, piscivore and basking behavior. No new tail item or mechanics were invented.

**Verified species count remains 8/34** until the exact new branch head passes Forge compile, JAR/resource validation and dedicated-server smoke. Client model bake and in-game visual/behavior checks remain pending.

 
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


## User client runtime test: navigation contract crash (2026-11-20)

The user-side Forge 1.20.1 client loaded successfully, entered a new world, and logged `Validated 39 custom entity pose names`. The integrated server later crashed while ticking `unusual_prehistory:saltopus` with `AbstractMethodError` for `ExtendedNavigator.getPath(): Path`.

Root cause: the donor interface declared `Path getPath()`, colliding with vanilla `PathNavigation#getPath()`. Forge 1.20.1 reobfuscation renamed the concrete superclass override while the custom interface contract retained its unmapped name. The JVM therefore could not dispatch the interface call. This affects smooth navigation generally, not just Saltopus.

Fix staged on the active branch: rename the custom interface method to `getNavigationPath()` and implement it in `SmoothGroundNavigation`, `SmoothWaterNavigation`, `SmoothAmphibiousNavigation` and `SmoothFlyingNavigation`, each delegating to `super.getPath()`. The pathfinding and shortcut algorithms are unchanged. The UP3 CI workflow now guards this interface contract.

Acceptance is pending until the corrected exact HEAD passes compile, JAR checks, resource audit and dedicated-server smoke, followed by a new user-side client/world test. Verified species count remains **8/34**; Hynerpeton is not yet counted.

See `UP3_RUNTIME_TEST_FINDINGS.md` for additional data/resource errors observed in the same log. Those issues are tracked separately and are not fixed by the navigation correction.

## Resource runtime follow-up and datagen synchronization (2026-11-20)

Client log review showed that multiple generated JSON resources are stale relative to their current Java datagen providers. For example, `UP2AdvancementProvider` already chains `revive_onchopristis` after Majungasaurus, `UP2EntityTagProvider` already excludes removed Mosasaurus from the affected avoid tags, and `UP2SoundDefinitionsProvider` already defines `gastric_brooding_frog_step`; the checked-in generated JSON still contained old values or omitted the sound. Both UP3 build and test-build workflows now run ForgeGradle `runData` before `build`, so the distributable JAR contains current generated output.

Two definite manual resource errors were also corrected: the malformed `zh_cn/entries/mobs/kaprosuchus.json` `image_tooltip` string now closes correctly, and the impossible `facing=up/down` variants were removed from `transmogrifier.json` because `TransmogrifierBlock.FACING` is `HORIZONTAL_FACING`.

Remaining observations are tracked in `UP3_RUNTIME_TEST_FINDINGS.md`. Do not count resource validation as client visual verification.

## Additional inherited egg blockstate correction (2026-11-20)

The user runtime log showed missing model warnings for `lystrosaurus_egg_4`, `_4_cracked` and `_4_very_cracked`. `UP2Blocks.LYSTROSAURUS_EGG` registers `MultipleEggBlock(..., maxEggs=3, ...)`, so `EGGS=4` is unreachable. Removed only the three impossible `eggs=4,hatch=0/1/2` selectors from the target blockstate; valid 1–3 egg states and their models are unchanged.

## CI datagen memory adjustment (2026-11-20)

`runData` itself finished all providers, wrote 37 files and removed 9 stale outputs, but Gradle 7.5.1 then lost its single-use daemon immediately after the data-generator process exited. This reproduced in UP3 verified-build and downloadable-test-build jobs. The normal Forge build and dedicated-server smoke on the same source HEAD passed. Updated only the CI runData invocation to use `--max-workers=1` and `-Xmx2G -XX:MaxMetaspaceSize=512m`; project-local `gradle.properties` remains unchanged.

## Datagen completion fallback (2026-11-20)

Repeated ForgeGradle `runData` attempts completed every provider and wrote generated output (`All providers took`, `HashCache`, 37 files written, 9 stale removed), but the Gradle single-use daemon disappeared before it could report the task result. A reduced 2 GiB heap did not change this behavior. Both UP3 workflows now capture the runData log and accept a nonzero Gradle exit only when both completion markers are present and `tools/verify_generated_resources.py` confirms every generated JSON parses and the generated Onchopristis parent, three avoidance tags and gastric-brooding-frog step sound match their Java providers. A failure before those conditions still stops the build.

## Generated output sync for immediate client retest (2026-11-20)

To avoid blocking the fast downloadable test build on the ForgeGradle `runData` daemon shutdown defect, the exact stale generated JSON implicated by the first client log was synchronized directly from current Java providers:

- `revive_onchopristis.json` parent is now `revive_majungasaurus`, matching `UP2AdvancementProvider`.
- `stethacanthus_avoids`, `praepusa_avoids` and `coelacanthus_avoids` now match `UP2EntityTagProvider`, with Dunkleosteus, Drowned and Guardian only.
- `sounds.json` now contains `gastric_brooding_frog_step`, reusing the four vanilla frog step sounds at pitch 0.93, matching `UP2SoundDefinitionsProvider`.

The fast downloadable test workflow now runs `tools/verify_generated_resources.py` directly against the checked-in generated tree and then builds; it no longer waits for `runData`. The full UP3 verification workflow retains runData, completion-marker detection and generated-output validation. This makes the fast build independent of the Gradle daemon shutdown defect without weakening the generated-resource correctness gate.

## Strict source-resource audit correction (2026-11-20)

The first full audit after removing Transmogrifier's invalid vertical variants found that the JSON still had a trailing comma. This is now removed and the file parses as standard JSON. `potted_metasequoia_sapling.json` now uses explicit `minecraft:block/flower_pot` and `minecraft:block/dirt` textures rather than incorrectly resolving them in the mod namespace.

The two orphan item models `clathrodictyon_coral_fan.json` and `dead_clathrodictyon_coral_fan.json` have no corresponding item/block registration, model-provider entry or Java reference anywhere in the active target tree, and their referenced PNG files do not exist. They are removed instead of being given fabricated textures.

Both UP3 build workflows now run `tools/validate_resources.py --strict src/main/resources` before compilation. This enforces valid JSON and resolved target model/texture/sound references, in addition to the generated-resource semantic checks.


## User runtime QA follow-up (2026-11-21)

See `UP3_RUNTIME_AUDIT_TASKS.md` for the complete prioritized checklist and exact donor/target paths and hashes.

- **Transmogrifier:** static root cause of the purple/black block model found: both donor and target previously inherited `minecraft:block/orientable` while providing incompatible directional texture variable names. Target block model parents are now corrected to `minecraft:block/cube`; the item model now uses `gui_light=front`. All standard and active texture PNGs were confirmed present and hash-identical to donor. In-game validation is still pending.
- **Antarctopelta:** source comparison confirms that both donor and target have `HurtByTargetGoal` but no melee attack goal. The donor does not attack the player back. Its hurt sound callback exists and ordinary melee damage is not excluded by its projectile-only immunity override; actual health/sound/target-state response must be tested in game.
- **Dire Wolf:** both donor and target lack `HurtByTargetGoal` and melee attack goal. The target filter selects donor-defined Dromaeosaurus prey, not the attacking player. Target renderer uses the real nested texture path; donor renderer points to a missing flat path. Model UV geometry and texture bytes match donor, so the remaining dorsal appearance problem requires rendered comparison or complete species removal. The user's current direction is to remove Dire Wolf; removal closure is tracked in `UP3_RUNTIME_AUDIT_TASKS.md`.
- The current eight-species source-integration count is not a runtime acceptance count. Full behavior, appearance and fossil/egg/drop/resource parity audits remain open per species. Hynerpeton remains unverified.

The exact `DROMAEOSAURUS_TARGETS` generated tag is also compared: donor and target both contain only `minecraft:chicken`. Dire Wolf therefore does not target the player, and it still has no melee goal to hit its tagged prey. This evidence is recorded in `UP3_RUNTIME_AUDIT_TASKS.md`.

## Eight-species combat source scan (2026-11-21)

A narrow donor-versus-target source scan of combat goals and inherited AI is complete for all eight integrated species. Findings: Antarctopelta and Hesperornis select an attacker with `HurtByTargetGoal` but have no melee goal; Aquilolamna is defensive/passive; Ampyx and Setapedites use ambient water-crawler goals only; Nihohae uses aquatic movement/breach goals; Saltopus's `RandomLeapGoal` is random locomotion and not an attack; Dire Wolf only has a chicken prey tag and no melee goal. The inspected common bases do not supply a hidden generic attack goal.

This does **not** mean their behavior has been runtime-verified. Test damage/hurt sound, flee/target state, actual attacks and animation responses in game. The detailed species table and complete checklist live in `UP3_RUNTIME_AUDIT_TASKS.md`.

## Current QA changes (2026-11-21)

On the active `up3/forge-1.20.1` branch, the latest source batch:
- removes Dire Wolf and Grug entirely from the target while retaining the pinned donor snapshot and the independent Pummel and Snatch disc;
- restores Aquilolamna's donor-specific swimming controller without changing other aquatic species;
- replaces Transmogrifier's inherited block model with explicit six-face geometry for its active and inactive states;
- exposes all already-registered creature spawn eggs, fossils, embryos/throwable eggs, buckets and laid egg blocks in the creative tab; and
- fixes fossil-era tags and adds generated recipe-mapping provider entries for Antarctopelta and Aquilolamna.

Nihohae's no-drowning behavior on land matches its pinned donor implementation. Full DataGen, strict resource validation, Forge build, JAR inspection, stale-reference audit and client/runtime verification are still required for the exact latest HEAD.

The immediate future port sequence is recorded in `UP3_NEXT_PRIORITY.md`: Lorrainosaurus, Cryptoclidus, Austroraptor, then the archaeology structures/brushable-block/revealed-fossil-block system.

The first exact-HEAD verification after removal stopped during the `runData` task graph because `:compileJava` found a remaining Grug audio branch in `ClientProxy`. The branch is now removed. The generated cenozoic entity tag also had a stale Dire Wolf ID and was synchronized to the provider. Snow Shovel Fossil's item-model provider entry was added after a source-vs-generated-model audit. A new full verification is required on the corrected HEAD; no compile/JAR success is claimed for the preceding run.

The active entity-period provider now includes Antarctopelta and Aquilolamna in MESOZOIC_MOBS, matching the pinned 2.0.0 donor; checked-in generated JSON is synchronized. Full verification must run again on the corrected exact HEAD.

## Final exact-HEAD verification result (2026-11-21)

The latest code HEAD for this batch is `c066eabef9cc16d39404d8969bf891ccee703114`.

- Full UP3 verification run `44837031173` passed: ForgeGradle runData, generated-output verification, strict target JSON/model/sound validation, Forge 1.20.1 build, JAR archive verification and source/reference resource audit.
- Verified private Release: [`up3-verified-44837031173-attempt-1`](https://github.com/Xinees/up2-recap/releases/tag/up3-verified-44837031173-attempt-1) (historical release from the predecessor repository; it does not verify a build of the migrated repository).
- Separate normal Forge workflow `44837031175` has passed compilation and JAR existence checks. Its dedicated-server startup/common-Mixin smoke test was still running at the time of this document update; do not mark that step passed until its completed conclusion is available.
- Client-side Transmogrifier render/GUI and Aquilolamna swim appearance/path-following tests remain user-world checks. CI static validation is not visual/runtime proof.

This result supersedes the earlier pending-verification statements in this file for the listed code/resource batch. Older source-specific historical notes remain as provenance and must not be read as the latest build state.

## Lorrainosaurus source integration (2026-11-21)

The complete Lorrainosaurus source/resource package has been added from the pinned UP2 2.0.0 donor to the Forge 1.20.1 target. This is a source-integration result, not a runtime acceptance result.

- Added the amphibious entity, donor-specific bite/grab goal, held-mob synchronization and mouth positioning, animation states, breeding/variant inheritance, model, full animation definitions, renderer and held-mob layer.
- Registered the entity, donor-sized spawn egg, Clamp Jaw Fossil, embryo, model layer, renderer, attributes, sounds, entity/item tags, recipe mapping, recipe/advancement/Paleopedia entries and language.
- Preserved donor movement parameters: land/water controller switch, water controller parameters (85/5/0.8), swimming look limit 5, 0.9 water damping, wall/pathfinding upward correction, 45-degree tilt, 15-degree roll and 1.0 roll-per-yaw. Forge API adaptations preserve donor 1.1 eye height and total 1.1 step height.
- Donor Lorrainosaurus has no placed egg block, natural-spawn placement, loot table or species-specific drop table. None has been invented in the target.
- The Clamp Jaw Fossil is in the fossil group, the spawn egg is in the spawn-egg group and the Lorrainosaurus embryo is in the embryo group of the Unusual Prehistory creative tab, in donor-relative order.
- A cross-cutting target Transmogrifier omission was also corrected: recipe XP is now read, synchronized, retained against completed recipes in NBT and awarded when the output is taken. All 32 donor-backed animal transmogrification recipes now use the pinned donor's exact XP values. A later full donor-provider scan found that Nihohae's 1.0-XP / 1,200-tick Dolphin Fossil recipe was missing from the target provider and only existed as stale JSON in an obsolete singular path; the Java provider call and correct Forge 1.20.1 recipe/unlock resources are now restored. Target-only botanical recipes retain the zero default because no matching recipe exists in the pinned UP2 2.0.0 donor tree.
- The Transmogrification recipe builder now produces the donor-style recipe-unlock advancement. The target's invalid output-capacity access to slot 3 was corrected to use the actual three-slot container/output capacity.

The previous eight-species playable baseline is not being reclassified. Lorrainosaurus remains **pending exact-HEAD CI, JAR/resource validation, dedicated-server smoke, client model bake and in-world movement/combat/grab testing**. Do not count it as runtime-verified based on source presence or compilation alone.


### Lorrainosaurus inherited aquatic-base parity follow-up (2026-11-21)

A final species-specific pass compared the target's legacy Forge `PrehistoricAquaticMob` against the pinned donor base. The target base retains compatibility behavior for other species, so Lorrainosaurus now overrides only the divergent inherited points: `getMobType()` returns `MobType.UNDEFINED` like the donor (not target-only `MobType.WATER`); land flop yaw randomization uses the amphibious base disables flopping in both versions (so the base-class 0.25/0.30 yaw threshold is unreachable for this species); and `requiresCustomPersistence()` returns true, matching the donor's always-persistent prehistoric mobs. Lorrainosaurus has no donor bucket item and its inherited `canBucket()` is false, so no bucket pickup is introduced. These are source-level parity corrections; runtime checks remain pending.


### Recipe-unlock criterion parity and inherited base closure (2026-11-21)

The generic Forge recipe builder now names its input inventory criterion from the first concrete input item's registry path (for example, `has_clamp_jaw_fossil`) rather than a generic `has_input`. This matches donor criterion naming while retaining the Forge 1.20.1 item-predicate array schema. The donor recipe-unlocked trigger and OR requirements remain intact. The final inherited-base review also confirmed target XP drops are disabled and Lorrainosaurus pushability matches the donor through its `isBaby()` override; no duplicate subclass methods were added.


### Generated-resource verification strengthened for Lorrainosaurus (2026-11-21)

The full-verification resource checker now asserts Lorrainosaurus's generated 2,400-tick / 1.5-XP recipe, item-specific recipe-unlock criterion, obtain/revive advancements, fossil and entity tags, recipe mappings and four sound events. It also checks the donor-derived XP values for all 31 animal transmogrification recipes shared with the target. This check runs after ForgeGradle DataGen in the full UP3 verification workflow. The exact final HEAD must pass it before generated-resource parity is accepted.


### Lorrainosaurus inherited feeding, cooldown and combat-heal parity (2026-11-21)

A species-level audit of the pinned donor `PrehistoricMobInteractions` and base `PrehistoricMob` found additional behavior not present in the old Forge base. Lorrainosaurus now opts into donor-style manual feeding and disables the target-only automatic mainhand food consumption. Manual feeding retains healing (2× item nutrition, donor 10%-max-health fallback without a food component), baby growth, forever-baby item handling and creative enchanted-golden-apple pacification. It also restores donor heal intervals (50 ticks while Eepy / 150 normally), baby walk animation speed (5.0 vs legacy 3.0), and 20% max-health healing after a kill.

Lorrainosaurus now uses the donor cooldown guard and ordering for inherited eat/eepy/sit/idle timers while retaining its own server-side bite/grab cooldowns and grab-pose timers. Damage received while Eepy now resets the donor EepyCooldown (400 ticks), not the legacy target EatCooldown. The donor's base tail-yaw tick is disabled for this species because the pinned donor does not call the target-only no-argument tail-yaw routine.

These are source-level parity changes through narrow base hooks and species overrides; other existing animals retain their previous target defaults. All corresponding client/world interaction tests remain pending.


### Lorrainosaurus embryo era-tag parity (2026-11-21)

A further donor tag comparison found that `LORRAINOSAURUS_EMBRYO` belongs in `MESOZOIC_EGGS`. The entity, embryo item and creative-tab placement were already present, but the target provider/generated tag omitted this classification. Added the embryo to `UP2ItemTagProvider` and the checked-in generated `tags/items/mesozoic_eggs.json`; the generated-resource validator now asserts membership. Because `EGGS` aggregates the mesozoic and cenozoic tags, this also restores its membership in the overall eggs classification.


### Creative-tab donor ordering correction (2026-11-21)

Rechecked the actual pinned donor tab source and corrected target item order. Clamp Jaw Fossil now precedes Dolphin Fossil in the fossil group. Lorrainosaurus Embryo now appears in the Mesozoic embryo sequence before Metriorhynchus and before the later Cenozoic Leptictidium/Nihohae entries. The Lorrainosaurus Spawn Egg remains with other spawn eggs. No new tab entries were fabricated or moved into the wrong item category.


### Lorrainosaurus visual/runtime fix status (2026-11-21)

The target source now contains a final atlas-pixel repair with donor model UV offsets restored, plus a visual correction that holds the parent-body Y position constant in SWIM, SWIM_FAST and SWIM_IDLE. The physics, water travel, controllers and navigation have not been changed. Static alpha checks and keyframe counts pass. Exact-HEAD CI and in-world client verification remain pending.


## Self-hosted Gradle configuration follow-up (2026-11-22)

Build #204 on the WSL2 self-hosted runner was cancelled at the 45-minute job timeout while the Gradle build step was still in project configuration. Its log never reached a Gradle task. The previous hosted-runner build with the same Gradle 7.5.1 / Java 17 command reached `compileJava`, `jar`, `reobfJar`, `jarJar` and `compileApCompatibilityJava` successfully in 5m13s.

The target no longer downloads the optional Parchment Librarian plugin or Parchment parameter/Javadoc layer. It uses ForgeGradle's official Mojang mappings for Minecraft 1.20.1 instead. Parchment only augments official mappings with parameter names and Javadocs; class, field and method names remain the official Mojang names. The ForgeGradle 5.1 and MixinGradle versions are now pinned to the versions used by the supported 1.20.1 toolchain. This removes dynamic plugin-version lookups and an optional remote mapping service from the initial configuration path; it does not change mob code, resources, or runtime mechanics.

All three build workflows now use Gradle `--info --stacktrace --console=plain` with explicit 30-second connection and 120-second socket timeouts for Gradle HTTP dependency resolution. This should replace a silent long wait with the exact repository/request or a bounded resolution error if another endpoint stalls. Exact-HEAD compilation, JAR inspection and the normal dedicated-server smoke test are required before this build configuration is accepted.


## Repository migration and current CI status (2026-11-22)

- Active repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`, branch `main` (use the live branch ref for the current commit SHA).
- Read-only donor/reference branch: `original-mods`, branch commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`; UP2 2.0.0 source subtree `534107f09cf3b3ade3b0a29057ef3a5b63389e69`.
- The current main tree has 556 Java source files and 2,187 non-Java files under `src/main/resources`; there is no leftover `up2-recap-main/` nested project copy and no accidental root-level `main/java/` source tree.
- The three active build workflows target the self-hosted Runner with labels `self-hosted, linux, x64`. The Runner environment is WSL2 on Windows 10, Java 17; those Linux labels describe the runner host, not the mod's target platform.

- **Gradle wrapper permission correction (2026-11-22):** the imported `gradlew` blob was present but its Git tree mode was `100644`, contradicting the earlier baseline note. Restored the executable Git mode `100755` (commit `988332a3429a2565044ce829056f338bc5039818`) and added an explicit `chmod +x gradlew` to the manual `forge-1.20.1-build.yml` before execution (commit `92ce9a66677ef2d1b186ef161dc7441bab2259ad`). The other two active workflows already apply `chmod +x`.

- New-repository test-build run [#1](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/44971451128) was cancelled. Run [#2](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/44971520953) remains queued at `f9cad5581035d065e578359f4b0243732febe907` with no steps executed. No successful build on the migrated repository is recorded yet.
