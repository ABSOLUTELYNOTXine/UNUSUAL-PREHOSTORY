# UP2 + Average Prehistory integration handoff

Last reviewed: 2026-11-22 (repository metadata migration; this is not a new build result)

## Repository and target

- Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY` (private).
- Active implementation branch: `main`.
- The `original-mods` branch is read-only and contains `Unusual-Prehistory-2-old-main/` (UP2 2.0.0 donor) and `Average-Prehistory-main/` (AP reference). Use the UP2 donor source at [`original-mods/Unusual-Prehistory-2-old-main/`](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/tree/original-mods/Unusual-Prehistory-2-old-main). Do not edit the donor snapshots.
- The Forge 1.20.1 implementation is on `main`; do not follow older instructions in this file that identify `main` as the active branch.
- Target: one combined mod for Minecraft 1.20.1, Forge 47.2.0, Java 17.
- Build properties: `mod_id=unusual_prehistory`, `mod_version=1.4.3`, Parchment `2023.09.03-1.20.1`.
- Build system: ForgeGradle 5.1.x, Sponge Mixin Gradle 0.7.x, Mixin AP 0.8.5, Gradle wrapper 7.5.1.
- Current source/API compatibility work is tracked in this document. CI status is recorded separately from source review; no branch is considered ready from source inspection alone.

## Upstream version constraints

The local build runner is hosted by the developer's Windows 10 machine through WSL2 at `~/actions-runner` and is started with `./run.sh`. Java 17 is used. The project itself targets Forge 1.20.1; Linux is only the self-hosted Runner environment.

### Unusual Prehistory 2

Current upstream UP2 2.0.0 is a different target: Minecraft 1.21.1, NeoForge 21.1.235, Java 21, with Sinew as a dependency. Do not transplant its build configuration into this Forge 1.20.1 port.

The UP2 upstream README does not contain an engineering or migration guide. Source code and resources are the reference.

### Average Prehistory

AP 1.0.0 targets Minecraft 1.20.1 / Forge 47.2.0 / Java 17, but its build dependency references UP2 1.3.0. This branch uses UP2 1.4.3 code. Matching Minecraft/Forge versions do not make the source APIs identical.

The AP README is also only a short project description. AP compatibility was therefore checked against the actual AP entity sources and the current UP3 source, not inferred from README text.

## Single-mod bootstrap and namespace plan

The combined deliverable is intended to remain one Forge mod with the existing `unusual_prehistory` mod ID. AP 1.0.0 is currently structured as a separate Forge mod named `average_prehistory` and declares a dependency on `unusual_prehistory`. Its main `@Mod` entry point and the AP mod metadata cannot simply be copied unchanged into a single-mod jar.

When AP is merged:
- Keep one actual `@Mod("unusual_prehistory")` entry point and one corresponding mod entry in `mods.toml`.
- Attach AP's `DeferredRegister` instances to the existing main mod event bus from that entry point.
- Preserve the `average_prehistory` resource/registry namespace initially for AP entity, item, block, effect, sound, tag, loot, and data IDs. A namespace used by resources/registries does not need to equal the one Forge mod ID; preserving AP IDs is preferable for existing world data and resource links.
- Remove the AP self-dependency on `unusual_prehistory` from its separate `mods.toml` entry; do not declare the combined mod as depending on itself.
- Fold AP common/client proxy initialization into the existing bootstrap. The inspected AP `AveragePrehistory`, `CommonProxy`, `ClientProxy`, and `APEntities` use AP mod-ID annotations, while the proxies and registry are also explicitly initialized/registered from the AP entry point. Audit every remaining AP `@Mod.EventBusSubscriber` before removing or changing it; do not assume the inspected classes are the only subscribers.
- Do not keep a second `@Mod("average_prehistory")` entry point merely to make annotations work. Register required listeners explicitly on the appropriate mod/game event bus under the single main mod.

The AP integration bootstrap has these concrete requirements:
- AP entity registries use the resource namespace `average_prehistory`, and the generic UP2 variant registry keys are based on entity path. Register the three names `mosasaurus`, `triceratops`, and `tyrannosaurus` with `UP2MobVariants.register(name)` before `DataPackRegistryEvent.NewRegistry` fires.
- AP has two egg blocks: `TRICERATOPS_EGG` and `TYRANNOSAURUS_EGG`. Add both RegistryObjects to `UP2Blocks.registerExternalEggBlock(...)` after APBlocks is initialized but before `UP2BlockEntities.EXTRA_DATA_BLOCK_ENTITY` is initialized/registered. The shared `ExtraDataBlockEntity` whitelist is built from `UP2Blocks.EGG_BLOCKS`.
- Keep AP's existing IDs and resource namespace; the one mod ID remains `unusual_prehistory`.

- Register AP DeferredRegisters from the existing mod constructor: `APEntities.ENTITY_TYPE`, `APBlocks.BLOCKS`, `APItems.ITEMS`, `APMobEffects.MOB_EFFECTS`, `APSoundEvents.SOUND_EVENTS`, and `AveragePrehistoryTab.CREATIVE_TABS`.
- Integrate AP data providers from `GatherDataEvent` into the existing `UnusualPrehistory2.dataSetup`; do not keep a second datagen entry point.
- Integrate AP proxy initialization into the current side-safe bootstrap. AP `ClientProxy.clientInit()` explicitly registers `ClientForgeEvents` on the Forge game event bus; preserve this registration on the client.
- The inspected AP `CommonProxy`, `ClientProxy`, and `APEntities` carry `@Mod.EventBusSubscriber(modid = "average_prehistory")` annotations but do not declare static subscribed event methods. Remove/adjust those annotations as part of the one-mod conversion, and audit the rest of AP sources for any other subscriber annotations before removing the AP mod ID.


### AP event subscribers found in the source audit

The AP source tree contains four actual event-subscriber classes:
- `events/ClientEvents`: static client-only mod-bus handlers for renderer and model-layer registration.
- `events/ModEvents`: static mod-bus entity-attribute registration.
- `events/ForgeEvents`: static Forge-bus living-hurt and living-death handlers.
- `events/ClientForgeEvents`: an instance Forge-bus camera event handler. AP `ClientProxy.clientInit()` explicitly registers an instance with `MinecraftForge.EVENT_BUS.register(new ClientForgeEvents())`.

When merging, update the three static subscriber classes' `modid` from `average_prehistory` to `unusual_prehistory` (or register those handlers explicitly on the correct buses). Keep the instance camera handler registered exactly once from the client bootstrap; it is not a static auto-subscriber method. The `APEntities`, `CommonProxy`, and `ClientProxy` annotations also reference `average_prehistory`, but the inspected classes have no static `@SubscribeEvent` methods; remove those obsolete annotations during the single-mod conversion rather than retaining a nonexistent mod ID.


The AP source project's license marks `assets/average_prehistory/textures/` and `assets/average_prehistory/sounds/music/` as All Rights Reserved, while other files are MIT-licensed. Confirm redistribution permission for those reserved assets before packaging them in the combined release. Do not treat the code license as permission to redistribute the reserved textures/music.

## AP API audit: source-confirmed compatibility layer

AP source entities inspected:
- `entity/Triceratops.java`
- `entity/Mosasaurus.java`
- `entity/Tyrannosaurus.java`

### Legacy base-package adapters

AP imports the old packages `com.barlinc.unusual_prehistory.entity.base.PrehistoricMob` and `PrehistoricAquaticMob`. The active port stores the implementations under `entity.mob.base`.

The following adapters now exist:
- `entity.base.PrehistoricMob` extends `entity.mob.base.PrehistoricMob`.
- `entity.base.PrehistoricAquaticMob` extends `entity.mob.base.PrehistoricAquaticMob`.

These classes intentionally contain no duplicate mob implementation. Their purpose is to preserve AP's old source-level API while keeping one current UP3 implementation underneath.

### AP hooks restored on the current base

The active `entity.mob.base.PrehistoricMob` provides the common `setupAnimationCooldowns()` hook, called once from the entity tick after `tickCooldowns()`. This hook is required by AP Mosasaurus and AP Tyrannosaurus.

AP-only legacy helpers are kept in the old-package adapter `entity.base.PrehistoricMob`, not in the shared UP2 base. That adapter provides `setPacified(boolean)` (true maps to permanent pacification, `-1`), plus AP Tyrannosaurus sitting methods: `isMobSitting()`, `isMobVisuallySitting()`, `getSitPoseTime()`, `isInSitPoseTransition()`, `isVisuallySitting()`, `startSitting()`, and `stopSitting()`.

The sitting adapter now follows the historical UP2 representation instead of using a newly invented tick counter: a synchronized signed `long SitPoseTicks` stores the world-game-time timestamp; negative means sitting, positive means standing, and elapsed transition time is calculated from `Level.getGameTime()`. It is persisted under NBT key `SitPoseTicks`. The default transition time is 20 ticks. AP Tyrannosaurus overrides this to 20 ticks entering sitting and 30 ticks leaving it. The shared UP2 base does not gain AP-only synced data. This is source-reviewed, not runtime-tested.

The adapter additionally exposes AP Tyrannosaurus's `AnimationState sitStartAnimationState` and `AnimationState sitEndAnimationState` fields. They are AP-specific animation state and are deliberately kept out of the shared UP2 base.

The old AP constructor `PrehistoricFollowOwnerGoal(PrehistoricMob, double, float, float, boolean)` is restored as a compatibility overload. It retains the original single-speed following behavior, 12-block teleport threshold, water path-malus restoration, and `canFly` handling. Newer UP2 constructors and their separate walking/sprinting speeds retain their current behavior.

AP Mosasaurus also depends on the legacy `entity.ai.goals.AnimationGoal` class. The file was absent from the active branch, but its original UP2 implementation was recovered from the pre-1.4 source history and restored in commit `d3eea437169d39522e1f63520ce4660cdf4169e0`. The restored version preserves the original goal timing, idle-state lock, start/stop entity events, movement/water interruption options, and per-tick scheduling, while adapting the old `isMobEepy()` call to the current `isEepy()` API. It is source-reviewed, not yet build-verified.

### Existing APIs used by AP

The following symbols referenced by the inspected AP entity sources already exist in this branch:
- `UP2Poses`, `GrabbingMob`, `LeapingMob`, `KeybindUsingMount`
- `UP2Network`, `MountedEntityKeyPacket`, `ScreenShakeEvent`
- Mosasaurus tags: `METRIORHYNCHUS_CANT_GRAB`, `METRIORHYNCHUS_CAN_GRAB`, `METRIORHYNCHUS_FOOD`, `PACIFIES_METRIORHYNCHUS`
- Mosasaurus sounds: `METRIORHYNCHUS_IDLE`, `METRIORHYNCHUS_HURT`, `METRIORHYNCHUS_DEATH`

AP's own `MosasaurusMoveControl`, entity classes, models, animations, items, sounds, tags and data files still belong to AP and have not been merged by these base-compatibility changes.

### Additional AP package adapters

The current tree also preserves three AP-facing legacy package paths without forking the implementation:
- `client.models.entity.base.UP2Model` delegates to the current `client.models.entity.UP2Model`.
- `client.renderer.layers.RiderLayer` delegates to the current `client.renderer.entity.layers.RiderLayer`.
- `blocks.EggBlock` delegates to the current `blocks.egg.EggBlock`.

AP egg blocks use the shared `ExtraDataBlockEntity` for placer ownership. The UP2 registry exposes `UP2Blocks.registerExternalEggBlock(Supplier<? extends Block>)` so AP egg block registry objects can be added to `UP2Blocks.EGG_BLOCKS` before `UP2BlockEntities.EXTRA_DATA_BLOCK_ENTITY` is built. This registration is required for AP eggs to create the correct block entity; merely compiling the legacy class adapter is not sufficient.

The legacy `EggBlock` adapter introduces a simple-name collision with the UP2 package wildcard imports. All ten core UP2 egg constructors in `UP2Blocks` now explicitly instantiate `blocks.egg.EggBlock`, keeping core registration unambiguous while preserving AP's old import path.

### Legacy smooth ground navigation

`entity.ai.navigation.SmoothGroundPathNavigation` already exists in the branch. It is the retained UP2 1.4.3 implementation, not a newly created wrapper. AP Tyrannosaurus imports it and calls `setCanWalkOverFences(true)`. Keep this class available during AP integration.

The current UP3 `PrehistoricMob` defaults to `SmoothGroundNavigation`. The two implementations should not be collapsed until behavior and fence handling are compared in-game.

## Unified custom Pose values

One common `PoseMixin` is configured in `unusual_prehistory.mixins.json`. It extends `Pose.$VALUES` using `UP3Poses`, assigns each added enum ID from the resulting list size, and skips names already present.

All AP pose names are already represented in `UP3Poses`:
- `KNOCKOUT`, `REVIVE`, `STOMPING`, `TACKLING`
- `MAUL_START`, `MAUL_CHARGE`, `MAULING`, `MAUL_FAIL`
- `GRAB_START`, `GRAB`, `GRAB_END`

Do not add a second AP-specific `PoseMixin`.

AP 1.0.0 ships its own `average_prehistory.mixins.json` containing only an AP-specific `PoseMixin`. Do not copy that config or mixin into the combined mod: the AP pose names are already included in `UP3Poses`, and the existing common UP2 `PoseMixin` is the one source of custom `Pose` enum values.

### Mixin warning: runtime verification still required

A preceding build log reportedly showed that the annotation processor could not locate the synthetic enum field `$VALUES`. This warning alone does not prove that runtime transformation fails, but compilation alone does not prove the custom poses are installed.

Required checks:
1. Launch a Forge 1.20.1 development client and confirm each required custom pose can be resolved.
2. Launch a dedicated server and confirm the common Mixin applies there.
3. Review complete client and server logs for Mixin application failures, invalid ordinals, or duplicate enum values.

Do not silence the warning with an unverified `remap=false` change.

## Variant registry and fixes

The branch has per-mob datapack registries for `UP2MobVariant`, registered through Forge's `DataPackRegistryEvent.NewRegistry`. Variant definitions support adult/baby texture IDs, biome constraints, weight, priority, time, weather, spawn-height limits, and an optional model key.

Variant entities synchronize the selected ID as a string resource location and persist it under the NBT key `Variant`. Legacy integer variant values are stored separately as `LegacyVariant` by the base mob. The loader does not convert an old integer `Variant` tag to a resource ID; it reads the string form only when the tag type is `TAG_STRING`.

The base entity initializes its synchronized raw variant ID to its default registry key, not to an empty string. Therefore, fresh-spawn selection must not use an empty-string test as its eligibility condition. The spawn hook now calls `pickVariantForSpawn` for every non-bucket spawn without an explicit NBT variant, while preserving explicit string IDs, legacy integer IDs, and bucket data. This matters because a default string key is present before registry selection even when a weighted non-default variant should be selected.

Source-reviewed fixes on this branch:
- `b594b57b3fad24b4a436a5c960a442ef336bf12e`: raw baby texture now uses the configured baby texture instead of always returning the adult texture.
- `5121ec5bcb26da7414cb515cad2f50a71db77059`: when no baby texture is configured, the full baby texture path now falls back to the full adult texture path rather than returning a raw resource ID.
- `32cc6676988838ced33e7c47a081b3b971b41fe3`: generic no-biome fallback variants now still obey time, weather, and spawn-height restrictions.
- `119597a206dbd7586a2c8cd4e82378a11a51d39d`: weighted selection uses a `long` total and bounded-long selection to avoid integer overflow when many high-weight variants are registered.

`PrehistoricAquaticMob.saveToBucketTag()` now explicitly calls `saveVariant`, and `loadFromBucketTag()` calls `loadVariant` after restoring the legacy integer `BucketVariantTag`. This preserves registry-backed string IDs through bucket pickup while keeping the old integer field for existing variants. Commit: `e4762bd4bcffd45d8976bad71cac42d2fc18ac7e`.

The datapack registry, entity NBT persistence, texture resource resolution, bucket round-trip, and reload behavior still need runtime tests with representative variant JSON files.

A spawn/render audit found that the registry selection helper was not connected to the shared spawn path and the two variant-bearing renderers still used their legacy static/enum texture selection. This change batch connects it:
- `PrehistoricMob.finalizeSpawn` calls `pickVariantForSpawn` for non-bucket spawns without an explicit variant, while preserving explicit string IDs and old integer IDs.
- `DromaeosaurusRenderer` uses data-driven adult/baby textures and retains its separate sleeping texture.
- Jawless Fish resolves `model_key` to the legacy `JawlessFishVariant` integer. This keeps existing model selection and schooling comparisons intact.
- Jawless Fish uses registry textures when a data-driven holder is present and retains its integer-based texture as fallback.
- Jawless Fish offspring inherit a variant ID from one of their parents.

The code is source-reviewed; spawn selection, model/texture alignment, breeding inheritance, and bucket round-trip still need runtime validation.

The eight bundled datapack variant JSON entries were also checked against the resource tree: all eight adult texture IDs resolve to existing PNG files (three Dromaeosaurus and five Jawless Fish). All five Jawless Fish `model_key` values resolve to the current `JawlessFishVariant` enum. None of the current JSON entries defines `baby_texture`, so the tested source path falls back to the adult texture. This confirms resource-path consistency, not runtime rendering.

A follow-up audit caught and fixed two edge cases in the variant integration:
- The default raw registry ID is pre-populated on construction, so checking `getVariantRawId().isEmpty()` prevented fresh-spawn selection. The selection now runs for all non-bucket spawns without explicit NBT variants.
- Jawless Fish uses a legacy integer both for model choice and schooling. Its renderer now uses registry textures only if `model_key` resolves to a known `JawlessFishVariant`; missing/invalid model keys fall back to the matching legacy texture instead of mixing a random model with an unrelated datapack texture.

These fixes are source-reviewed but await their own Java 17 compile-gate run and runtime tests.

## Navigation change source-reviewed

The common `ExtendedNavigator` collision sweep previously tested every block as `PathComputationType.LAND`. It now selects `WATER` for blocks whose fluid state has the water tag and `LAND` otherwise.

`SmoothWaterNavigation` and `SmoothAmphibiousNavigation` now allow `BlockPathTypes.WATER` as a pathable surface while preserving the default land-navigation rule that rejects water. This is intended to make the shared shortcut/collision code compatible with the corresponding water node evaluators.

This is source-reviewed only. Water route traversal and transitions between water/land still need an in-game test with aquatic and amphibious mobs.

## Build and CI

The manual Forge workflow at `.github/workflows/forge-1.20.1-build.yml`:

The proxy uses `unsafeRunForDist` intentionally: Forge 1.20.1's `safeRunForDist` validates the nested suppliers in development and was observed eagerly resolving client-only types on a dedicated server. The nested suppliers remain required to ensure only the selected side's proxy constructor is invoked.
- Runs only through manual dispatch; its job is guarded to the `main` branch and this repository.
- Runs on the self-hosted runner with labels `self-hosted, linux, x64` (WSL2 on Windows 10); these labels describe the runner host only.
- Uses Temurin Java 17.
- Checks out AP 1.0.0 Java sources at pinned commit `bb1bc81dec178482fb407e9bdb73a574118cc1b5` into a separate reference directory, without fetching AP textures or music.
- Removes two obsolete wildcard imports from AP `ClientEvents` and `ModEvents` in that temporary reference checkout.
- Compiles those AP classes in a separate `apCompatibility` source set, excluding AP's duplicate `PoseMixin`. This output is not part of the main mod JAR.
- Runs `./gradlew --no-daemon build -PverifyApCompatibility=true`.
- Starts the dedicated Forge server with `runServer --nogui` after the build, accepts the EULA in the temporary CI run directory, and requires the server's `Done (` marker.
- Runs a load-complete invariant check that resolves every name in `UP3Poses` with `Pose.valueOf`; the server smoke step requires the success log line and fails on critical Mixin errors.
- Fails if no distributable JAR is produced. Artifact upload is best-effort (`continue-on-error`) because the repository previously exhausted its GitHub Actions artifact-storage quota; the preceding JAR-existence check remains mandatory.

The Gradle source set is inert for ordinary local builds unless `-PverifyApCompatibility=true` is supplied. When enabled, it fails early if the pinned AP sources were not checked out. A successful AP compile proves Java API compatibility only; it does not prove AP registration, rendering, datagen, resources, or gameplay integration. The dedicated server smoke test covers common-side startup and custom Pose availability only; it does not test client rendering or full mob gameplay.

The first smoke run `44646145280` for commit `68889a9e88736f1b23e81f5fa66dbcc1ea7855b7` passed main compilation, AP compilation, and JAR validation, then failed during dedicated-server construction. The second run `44647437409` for commit `60b414b9e81f31fe3c96ca0c6fc157f6ea95d7f6` reproduced the issue: `DistExecutor.safeRunForDist` validates the client referent before choosing a physical side, causing Forge's `RuntimeDistCleaner` to load `ClientProxy` and then its client-only `AbstractTickableSoundInstance` dependency on `DEDICATED_SERVER`. The previous annotation-removal note was incomplete; the actual cause is the safe referent validation. The proxy factory now uses `DistExecutor.unsafeRunForDist` with the same nested client/server suppliers. This keeps the lazy side-specific class loading, skips the development-only referent validation that caused the eager load, and still creates `CommonProxy` on a dedicated server. A new dedicated-server run must confirm the fix; do not mark server startup runtime-tested until it passes.

The same run also reported that GitHub Actions artifact storage quota was exhausted. Artifact upload is configured with `continue-on-error: true`; the main compile/assemble/JAR checks had already passed, and that quota message was not the reason the job failed. The actual blocking failure was the dedicated-server mod-loading error described above.


Do not combine `clean` and `build` in one ForgeGradle 5.1 invocation on this setup. The previous investigation found that Gradle configuration creates mapped files under `build/fg_cache`, then `clean` deletes them before compilation, causing false missing Minecraft/Forge class errors. Use `./gradlew build`.

A Java 17 CI run for commit `5d721fef3096014a6da2a70d6134691182743997` completed the Gradle `build` task successfully and confirmed all three JAR outputs existed. The workflow was marked failed only at `actions/upload-artifact`: GitHub reported that the repository had exhausted its Actions artifact-storage quota. This proves the compile/package stages at that older commit only.

A later Java 17 run for commit `061345acdb0b19c1d392c018ba62afdc17df50e8` completed successfully. The main Gradle build, distributable-JAR existence check, and artifact upload all passed. This verifies the EggBlock import-collision fix and the main UP2 source set at that commit. It does not yet verify the AP compatibility source set added in the following change batch.

The AP compatibility-gate run `44642828993` for commit `3a085a4a792f1ad5a957e7f575a10930f3752870` failed only in `compileApCompatibilityJava`; the errors were the legacy Tyrannosaurus follow-owner constructor and its two sit animation states. These were restored in commit `5720b220e5bf3f6c93ad7ca6dddc7ad774b659d2`.

The following Java 17 run `44644258647` for commit `5720b220e5bf3f6c93ad7ca6dddc7ad774b659d2` passed completely: main `compileJava`, main `assemble`, the pinned AP `compileApCompatibilityJava` source-set compile, distributable JAR check, and artifact upload. This is the first confirmed compile/API-compatibility milestone for the UP2 base plus the pinned AP Java source tree. It is not a runtime or full AP registration/resource integration test.

The subsequent Java 17 run `44645081384` for commit `0374d3d9909c85b586cb4d4b143b8d0c4d2119c3` also passed the complete workflow: main compilation/assembly, the pinned AP compatibility compile, JAR existence check, and artifact upload. This verified the default-raw-ID spawn selection fix and the Jawless Fish legacy texture fallback at compile time. The server startup smoke and runtime Pose assertion are added in the next change batch and do not yet have a CI result.

## Remaining acceptance checks before calling the base ready

1. Verify the new dedicated-server smoke step completes and the `UP3Poses` runtime invariant passes. This validates common Mixin startup on a server, not client rendering.
2. Launch a Forge 1.20.1 development client and inspect the full client log. Confirm custom Pose values are available and client-only classes/registers load without classloading failures.
3. Exercise one ground mob, one aquatic mob, one amphibious mob, and one flying mob through spawn, navigation, persistence, unload/reload, and chunk reload.
4. Test water route shortcuts and land/water navigation switching.
5. Test datapack variant selection in-game for Dromaeosaurus and Jawless Fish across weights, time/weather/height/biome conditions, NBT persistence, breeding inheritance, texture/model alignment, bucket round-trip where applicable, and datapack reload.
6. Integrate AP registries, bootstrap, events, datagen, renderers, and resources only after the UP2 base runtime checks pass. AP Java source compatibility is compile-verified, but its content is not yet part of the main JAR.
7. Audit every AP resource ID against actual file paths: entity model/animation JSON, textures, sounds, loot tables, tags, recipes, and advancements. Do not redistribute the AP All-Rights-Reserved texture or music directories without permission.

## Rules for future contributors

- Source code and resource JSON are the authority. File names and summaries are not proof of behavior.
- Preserve UP2 1.20.1 mechanics unless a verified AP integration requirement needs a change.
- Keep one implementation of each core system; compatibility adapters should delegate to the current implementation rather than fork behavior.
- Do not silently migrate this branch to 1.21.1/NeoForge/Java 21.
- Label work honestly as source-reviewed, compile-verified, or runtime-tested. Never call a source-only change fully verified.
- Register AP DeferredRegisters from the existing mod constructor: `APEntities.ENTITY_TYPE`, `APBlocks.BLOCKS`, `APItems.ITEMS`, `APMobEffects.MOB_EFFECTS`, `APSoundEvents.SOUND_EVENTS`, and `AveragePrehistoryTab.CREATIVE_TABS`.
- Integrate AP data providers from `GatherDataEvent` into the existing `UnusualPrehistory2.dataSetup`; do not keep a second datagen entry point.
- Integrate AP proxy initialization into the current side-safe bootstrap. AP `ClientProxy.clientInit()` explicitly registers `ClientForgeEvents` on the Forge game event bus; preserve this registration on the client.
- The inspected AP `CommonProxy`, `ClientProxy`, and `APEntities` carry `@Mod.EventBusSubscriber(modid = "average_prehistory")` annotations but do not declare static subscribed event methods. Remove/adjust those annotations as part of the one-mod conversion, and audit the rest of AP sources for any other subscriber annotations before removing the AP mod ID.


### AP event subscribers found in the source audit

The AP source tree contains four actual event-subscriber classes:
- `events/ClientEvents`: static client-only mod-bus handlers for renderer and model-layer registration.
- `events/ModEvents`: static mod-bus entity-attribute registration.
- `events/ForgeEvents`: static Forge-bus living-hurt and living-death handlers.
- `events/ClientForgeEvents`: an instance Forge-bus camera event handler. AP `ClientProxy.clientInit()` explicitly registers an instance with `MinecraftForge.EVENT_BUS.register(new ClientForgeEvents())`.

When merging, update the three static subscriber classes' `modid` from `average_prehistory` to `unusual_prehistory` (or register those handlers explicitly on the correct buses). Keep the instance camera handler registered exactly once from the client bootstrap; it is not a static auto-subscriber method. The `APEntities`, `CommonProxy`, and `ClientProxy` annotations also reference `average_prehistory`, but the inspected classes have no static `@SubscribeEvent` methods; remove those obsolete annotations during the single-mod conversion rather than retaining a nonexistent mod ID.


The AP source project's license marks `assets/average_prehistory/textures/` and `assets/average_prehistory/sounds/music/` as All Rights Reserved, while other files are MIT-licensed. Confirm redistribution permission for those reserved assets before packaging them in the combined release. Do not treat the code license as permission to redistribute the reserved textures/music.

## AP API audit: source-confirmed compatibility layer

AP source entities inspected:
- `entity/Triceratops.java`
- `entity/Mosasaurus.java`
- `entity/Tyrannosaurus.java`

### Legacy base-package adapters

AP imports the old packages `com.barlinc.unusual_prehistory.entity.base.PrehistoricMob` and `PrehistoricAquaticMob`. The active port stores the implementations under `entity.mob.base`.

The following adapters now exist:
- `entity.base.PrehistoricMob` extends `entity.mob.base.PrehistoricMob`.
- `entity.base.PrehistoricAquaticMob` extends `entity.mob.base.PrehistoricAquaticMob`.

These classes intentionally contain no duplicate mob implementation. Their purpose is to preserve AP's old source-level API while keeping one current UP3 implementation underneath.

### AP hooks restored on the current base

The active `entity.mob.base.PrehistoricMob` provides the common `setupAnimationCooldowns()` hook, called once from the entity tick after `tickCooldowns()`. This hook is required by AP Mosasaurus and AP Tyrannosaurus.

AP-only legacy helpers are kept in the old-package adapter `entity.base.PrehistoricMob`, not in the shared UP2 base. That adapter provides `setPacified(boolean)` (true maps to permanent pacification, `-1`), plus AP Tyrannosaurus sitting methods: `isMobSitting()`, `isMobVisuallySitting()`, `getSitPoseTime()`, `isInSitPoseTransition()`, `isVisuallySitting()`, `startSitting()`, and `stopSitting()`.

The sitting adapter now follows the historical UP2 representation instead of using a newly invented tick counter: a synchronized signed `long SitPoseTicks` stores the world-game-time timestamp; negative means sitting, positive means standing, and elapsed transition time is calculated from `Level.getGameTime()`. It is persisted under NBT key `SitPoseTicks`. The default transition time is 20 ticks. AP Tyrannosaurus overrides this to 20 ticks entering sitting and 30 ticks leaving it. The shared UP2 base does not gain AP-only synced data. This is source-reviewed, not runtime-tested.

The adapter additionally exposes AP Tyrannosaurus's `AnimationState sitStartAnimationState` and `AnimationState sitEndAnimationState` fields. They are AP-specific animation state and are deliberately kept out of the shared UP2 base.

The old AP constructor `PrehistoricFollowOwnerGoal(PrehistoricMob, double, float, float, boolean)` is restored as a compatibility overload. It retains the original single-speed following behavior, 12-block teleport threshold, water path-malus restoration, and `canFly` handling. Newer UP2 constructors and their separate walking/sprinting speeds retain their current behavior.

AP Mosasaurus also depends on the legacy `entity.ai.goals.AnimationGoal` class. The file was absent from the active branch, but its original UP2 implementation was recovered from the pre-1.4 source history and restored in commit `d3eea437169d39522e1f63520ce4660cdf4169e0`. The restored version preserves the original goal timing, idle-state lock, start/stop entity events, movement/water interruption options, and per-tick scheduling, while adapting the old `isMobEepy()` call to the current `isEepy()` API. It is source-reviewed, not yet build-verified.

### Existing APIs used by AP

The following symbols referenced by the inspected AP entity sources already exist in this branch:
- `UP2Poses`, `GrabbingMob`, `LeapingMob`, `KeybindUsingMount`
- `UP2Network`, `MountedEntityKeyPacket`, `ScreenShakeEvent`
- Mosasaurus tags: `METRIORHYNCHUS_CANT_GRAB`, `METRIORHYNCHUS_CAN_GRAB`, `METRIORHYNCHUS_FOOD`, `PACIFIES_METRIORHYNCHUS`
- Mosasaurus sounds: `METRIORHYNCHUS_IDLE`, `METRIORHYNCHUS_HURT`, `METRIORHYNCHUS_DEATH`

AP's own `MosasaurusMoveControl`, entity classes, models, animations, items, sounds, tags and data files still belong to AP and have not been merged by these base-compatibility changes.

### Additional AP package adapters

The current tree also preserves three AP-facing legacy package paths without forking the implementation:
- `client.models.entity.base.UP2Model` delegates to the current `client.models.entity.UP2Model`.
- `client.renderer.layers.RiderLayer` delegates to the current `client.renderer.entity.layers.RiderLayer`.
- `blocks.EggBlock` delegates to the current `blocks.egg.EggBlock`.

AP egg blocks use the shared `ExtraDataBlockEntity` for placer ownership. The UP2 registry exposes `UP2Blocks.registerExternalEggBlock(Supplier<? extends Block>)` so AP egg block registry objects can be added to `UP2Blocks.EGG_BLOCKS` before `UP2BlockEntities.EXTRA_DATA_BLOCK_ENTITY` is built. This registration is required for AP eggs to create the correct block entity; merely compiling the legacy class adapter is not sufficient.

The legacy `EggBlock` adapter introduces a simple-name collision with the UP2 package wildcard imports. All ten core UP2 egg constructors in `UP2Blocks` now explicitly instantiate `blocks.egg.EggBlock`, keeping core registration unambiguous while preserving AP's old import path.

### Legacy smooth ground navigation

`entity.ai.navigation.SmoothGroundPathNavigation` already exists in the branch. It is the retained UP2 1.4.3 implementation, not a newly created wrapper. AP Tyrannosaurus imports it and calls `setCanWalkOverFences(true)`. Keep this class available during AP integration.

The current UP3 `PrehistoricMob` defaults to `SmoothGroundNavigation`. The two implementations should not be collapsed until behavior and fence handling are compared in-game.

## Unified custom Pose values

One common `PoseMixin` is configured in `unusual_prehistory.mixins.json`. It extends `Pose.$VALUES` using `UP3Poses`, assigns each added enum ID from the resulting list size, and skips names already present.

All AP pose names are already represented in `UP3Poses`:
- `KNOCKOUT`, `REVIVE`, `STOMPING`, `TACKLING`
- `MAUL_START`, `MAUL_CHARGE`, `MAULING`, `MAUL_FAIL`
- `GRAB_START`, `GRAB`, `GRAB_END`

Do not add a second AP-specific `PoseMixin`.

AP 1.0.0 ships its own `average_prehistory.mixins.json` containing only an AP-specific `PoseMixin`. Do not copy that config or mixin into the combined mod: the AP pose names are already included in `UP3Poses`, and the existing common UP2 `PoseMixin` is the one source of custom `Pose` enum values.

### Mixin warning: runtime verification still required

A preceding build log reportedly showed that the annotation processor could not locate the synthetic enum field `$VALUES`. This warning alone does not prove that runtime transformation fails, but compilation alone does not prove the custom poses are installed.

Required checks:
1. Launch a Forge 1.20.1 development client and confirm each required custom pose can be resolved.
2. Launch a dedicated server and confirm the common Mixin applies there.
3. Review complete client and server logs for Mixin application failures, invalid ordinals, or duplicate enum values.

Do not silence the warning with an unverified `remap=false` change.

## Variant registry and fixes

The branch has per-mob datapack registries for `UP2MobVariant`, registered through Forge's `DataPackRegistryEvent.NewRegistry`. Variant definitions support adult/baby texture IDs, biome constraints, weight, priority, time, weather, spawn-height limits, and an optional model key.

Variant entities synchronize the selected ID as a string resource location and persist it under the NBT key `Variant`. Legacy integer variant values are stored separately as `LegacyVariant` by the base mob. The loader does not convert an old integer `Variant` tag to a resource ID; it reads the string form only when the tag type is `TAG_STRING`.

The base entity initializes its synchronized raw variant ID to its default registry key, not to an empty string. Therefore, fresh-spawn selection must not use an empty-string test as its eligibility condition. The spawn hook now calls `pickVariantForSpawn` for every non-bucket spawn without an explicit NBT variant, while preserving explicit string IDs, legacy integer IDs, and bucket data. This matters because a default string key is present before registry selection even when a weighted non-default variant should be selected.

Source-reviewed fixes on this branch:
- `b594b57b3fad24b4a436a5c960a442ef336bf12e`: raw baby texture now uses the configured baby texture instead of always returning the adult texture.
- `5121ec5bcb26da7414cb515cad2f50a71db77059`: when no baby texture is configured, the full baby texture path now falls back to the full adult texture path rather than returning a raw resource ID.
- `32cc6676988838ced33e7c47a081b3b971b41fe3`: generic no-biome fallback variants now still obey time, weather, and spawn-height restrictions.
- `119597a206dbd7586a2c8cd4e82378a11a51d39d`: weighted selection uses a `long` total and bounded-long selection to avoid integer overflow when many high-weight variants are registered.

`PrehistoricAquaticMob.saveToBucketTag()` now explicitly calls `saveVariant`, and `loadFromBucketTag()` calls `loadVariant` after restoring the legacy integer `BucketVariantTag`. This preserves registry-backed string IDs through bucket pickup while keeping the old integer field for existing variants. Commit: `e4762bd4bcffd45d8976bad71cac42d2fc18ac7e`.

The datapack registry, entity NBT persistence, texture resource resolution, bucket round-trip, and reload behavior still need runtime tests with representative variant JSON files.

A spawn/render audit found that the registry selection helper was not connected to the shared spawn path and the two variant-bearing renderers still used their legacy static/enum texture selection. This change batch connects it:
- `PrehistoricMob.finalizeSpawn` calls `pickVariantForSpawn` for non-bucket spawns without an explicit variant, while preserving explicit string IDs and old integer IDs.
- `DromaeosaurusRenderer` uses data-driven adult/baby textures and retains its separate sleeping texture.
- Jawless Fish resolves `model_key` to the legacy `JawlessFishVariant` integer. This keeps existing model selection and schooling comparisons intact.
- Jawless Fish uses registry textures when a data-driven holder is present and retains its integer-based texture as fallback.
- Jawless Fish offspring inherit a variant ID from one of their parents.

The code is source-reviewed; spawn selection, model/texture alignment, breeding inheritance, and bucket round-trip still need runtime validation.

A follow-up audit caught and fixed two edge cases in the variant integration:
- The default raw registry ID is pre-populated on construction, so checking `getVariantRawId().isEmpty()` prevented fresh-spawn selection. The selection now runs for all non-bucket spawns without explicit NBT variants.
- Jawless Fish uses a legacy integer both for model choice and schooling. Its renderer now uses registry textures only if `model_key` resolves to a known `JawlessFishVariant`; missing/invalid model keys fall back to the matching legacy texture instead of mixing a random model with an unrelated datapack texture.

These fixes are source-reviewed but await their own Java 17 compile-gate run and runtime tests.

## Navigation change source-reviewed

The common `ExtendedNavigator` collision sweep previously tested every block as `PathComputationType.LAND`. It now selects `WATER` for blocks whose fluid state has the water tag and `LAND` otherwise.

`SmoothWaterNavigation` and `SmoothAmphibiousNavigation` now allow `BlockPathTypes.WATER` as a pathable surface while preserving the default land-navigation rule that rejects water. This is intended to make the shared shortcut/collision code compatible with the corresponding water node evaluators.

This is source-reviewed only. Water route traversal and transitions between water/land still need an in-game test with aquatic and amphibious mobs.

## Build and CI

The manual Forge workflow at `.github/workflows/forge-1.20.1-build.yml`:
- Runs only through manual dispatch; its job is guarded to the `main` branch and this repository.
- Runs on the self-hosted runner with labels `self-hosted, linux, x64` (WSL2 on Windows 10); these labels describe the runner host only.
- Uses Temurin Java 17.
- Checks out AP 1.0.0 Java sources at pinned commit `bb1bc81dec178482fb407e9bdb73a574118cc1b5` into a separate reference directory, without fetching AP textures or music.
- Removes two obsolete wildcard imports from AP `ClientEvents` and `ModEvents` in that temporary reference checkout.
- Compiles those AP classes in a separate `apCompatibility` source set, excluding AP's duplicate `PoseMixin`. This output is not part of the main mod JAR.
- Runs `./gradlew --no-daemon build -PverifyApCompatibility=true`.
- Fails if no distributable JAR is produced. Artifact upload is best-effort (`continue-on-error`) because the repository previously exhausted its GitHub Actions artifact-storage quota; the preceding JAR-existence check remains mandatory.

The Gradle source set is inert for ordinary local builds unless `-PverifyApCompatibility=true` is supplied. When enabled, it fails early if the pinned AP sources were not checked out. A successful AP compile proves Java API compatibility only; it does not prove AP registration, rendering, datagen, resources, or gameplay integration.


Do not combine `clean` and `build` in one ForgeGradle 5.1 invocation on this setup. The previous investigation found that Gradle configuration creates mapped files under `build/fg_cache`, then `clean` deletes them before compilation, causing false missing Minecraft/Forge class errors. Use `./gradlew build`.

A Java 17 CI run for commit `5d721fef3096014a6da2a70d6134691182743997` completed the Gradle `build` task successfully and confirmed all three JAR outputs existed. The workflow was marked failed only at `actions/upload-artifact`: GitHub reported that the repository had exhausted its Actions artifact-storage quota. This proves the compile/package stages at that older commit only.

A later Java 17 run for commit `061345acdb0b19c1d392c018ba62afdc17df50e8` completed successfully. The main Gradle build, distributable-JAR existence check, and artifact upload all passed. This verifies the EggBlock import-collision fix and the main UP2 source set at that commit. It does not yet verify the AP compatibility source set added in the following change batch.

The AP compatibility-gate run `44642828993` for commit `3a085a4a792f1ad5a957e7f575a10930f3752870` failed only in `compileApCompatibilityJava`; the errors were the legacy Tyrannosaurus follow-owner constructor and its two sit animation states. These were restored in commit `5720b220e5bf3f6c93ad7ca6dddc7ad774b659d2`.

The following Java 17 run `44644258647` for commit `5720b220e5bf3f6c93ad7ca6dddc7ad774b659d2` passed completely: main `compileJava`, main `assemble`, the pinned AP `compileApCompatibilityJava` source-set compile, distributable JAR check, and artifact upload. This is the first confirmed compile/API-compatibility milestone for the UP2 base plus the pinned AP Java source tree. It is not a runtime or full AP registration/resource integration test.

## Remaining acceptance checks before calling the base ready

1. Run the latest branch through the Java 17 Forge build and inspect the complete log, not just the final Gradle exit code.
2. Start a development client and dedicated server. Confirm custom Pose values, common mixins, client-only registration separation, and no classloading failures.
3. Exercise one ground mob, one aquatic mob, one amphibious mob, and one flying mob through spawn, navigation, persistence, and unload/reload.
4. Test water route shortcuts and land/water navigation switching.
5. Test variant datapack loading, biome/time/weather/height selection, baby texture fallback, NBT save/load, bucket save/load where applicable, and datapack reload.
6. Compile AP source entities against these compatibility adapters without adding AP entities to the final registry yet. Then test AP renderers/models/animations and runtime behavior as a separate integration stage.
7. Audit every AP resource ID against actual file paths: entity model/animation JSON, textures, sounds, loot tables, tags, recipes, and advancements.

## Rules for future contributors

- Source code and resource JSON are the authority. File names and summaries are not proof of behavior.
- Preserve UP2 1.20.1 mechanics unless a verified AP integration requirement needs a change.
- Keep one implementation of each core system; compatibility adapters should delegate to the current implementation rather than fork behavior.
- Do not silently migrate this branch to 1.21.1/NeoForge/Java 21.
- Label work honestly as source-reviewed, compile-verified, or runtime-tested. Never call a source-only change fully verified.
