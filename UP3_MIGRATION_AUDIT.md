> **CURRENT RECOUNT — 2026-12-02:** Against the 34-species denominator defined below, 22 are now directly source-integrated in UP3 (64.7%): Ammonite, Ampyx, Aquilolamna, Arthropleura, Brontoscorpio, Cameroceras, Concavenator, Cryptoclidus, Giant Campanile, Hesperornis, Hynerpeton, Ichthyosaurus, Leedsichthys, Lorrainosaurus, Nihohae, Pachyrhinosaurus, Rhizodus, Saltopus, Setapedites, Therizinosaurus, Thylacine and Woolly Mammoth. Eight remain unported: Cotylorhynchus, Gastric Brooding Frog, Henodus, King Lingcod, Lingcod, Shringasaurus, Spike-Toothed Salmon and Tusoteuthis. Antarctopelta and Dire Wolf are removed; Austroraptor is paused. Prognathodon is excluded and replaced in the content roster by the already-integrated AP Mosasaurus, which is outside the direct 34-species donor count. Thus 23/34 intended content slots are represented when the replacement is included. The older 11/34 and 21-unported numbers below are historical snapshots only.

> **Historical inventory, not current task status.** The registry/source-structure analysis below records the original migration baseline. Its old 6/34, 8/34 and batch-progress statements are historical and must not be reused. At the 2026-11-24 reconciliation, 11 of the 34 pinned donor species were source-integrated; Austroraptor and Dire Wolf are intentionally removed, leaving 21 unported donor species. Anurognathus is a separate historical-archive port and is outside that denominator. For live task order and build/runtime state, read AI_START_HERE.md, UP3_NEXT_PRIORITY.md and UP3_PORT_STATUS.md. The current working branch is main; original-mods is read-only.

# UP3 migration audit: UP2 1.4.3 Forge (target template) <- UP2 2.0.0 NeoForge (mob/content donor)

This is a source-structure audit for the UP3 1.20.1 Forge port. Counts below were collected from the two pinned Git trees, not guessed from package names.

**Repository migration (2026-11-22):** the implementation now lives on `main` in `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`. The UP2 2.0.0 donor is preserved read-only on `original-mods`; its source subtree hash remains `534107f09cf3b3ade3b0a29057ef3a5b63389e69`. References to the former `Xinees/up2-recap` location below are historical provenance, not the current source location.

## Pinned inputs and their roles

**Target/template: UP2 1.4.3 Forge**
- Repository: https://github.com/platypushasnohat/Unusual-Prehistory-2-old
- Branch: `1.20.1`
- Commit: `650280961b9d1c294bb5a2c1d210d977e0be5d09`
- Tree: `53b7cda1b43325a9b06721b03d9e9fa4c339494e`
- Minecraft 1.20.1, Forge 47.2.0, Java 17, ForgeGradle 5.1.x, MixinGradle 0.7.x.
- Role: the **Forge 1.20.1 target/template**. The active `main` branch is built on this platform.

**Donor source: UP2 2.0.0 NeoForge mobs and content**
- Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`
- Branch: `original-mods` (read-only)
- Exact directory: [`Unusual-Prehistory-2-old-main/`](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/tree/original-mods/Unusual-Prehistory-2-old-main)
- Current mirror branch commit: `34c67daacb9e93ccbd1aaceec12a53b13e608fda`
- Source directory tree: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`
- Original source import commit in the former repository: `1130eda9daf841486721cdb4c955009e5c3dadb9` (historical provenance)
- Minecraft 1.21.1, NeoForge 21.1.235, Java 21, ModDevGradle 2.0.107, mod version 2.0.0.
- Role: the **read-only donor/source of truth for the 2.0.0 mob implementations, their mechanics and supporting content/resources**.

The donor directory's own `gradle.properties` identifies it as Minecraft 1.21.1 / NeoForge 21.1.235 / Java 21 / UP2 2.0.0. Its `UP2Entities.java` is the 2.0.0 entity registry to audit when establishing the complete mob migration list.

**Do not conflate these inputs:** the external `Unusual-Prehistory-2-old/tree/1.20.1` repository branch is the old Forge target template; it is **not** the donor for new 2.0.0 mobs. New UP2 2.0.0 mob code must be read from `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/original-mods/Unusual-Prehistory-2-old-main/`, then deliberately adapted to Forge 1.20.1. Do not modify the donor snapshot or copy its NeoForge build/API setup directly.

## Tree statistics

| Metric | UP2 1.4.3 Forge | UP2 2.0.0 NeoForge |
|---|---:|---:|
| Git tree entries | 4,261 | 5,047 |
| Blob files | 3,938 | 4,665 |
| Java sources | 491 | 660 |
| Main resource files | source tree includes resources | 2,507 |
| Generated resource files | source tree includes generated data | 1,486 |
| Distinct shared blob SHAs | `2,349` common objects |

The 2,349 identical blob objects correspond to about 16.4 MB reused by content hash. This does not establish path identity or semantic parity. Only 1,889 blobs were found at exactly the same path in the two trees.

Basename mapping of Java source files:
- 365 Java basenames exist in both trees.
- Each of those 365 has a unique basename match, but all 365 are at different relative paths due to package/layout reorganization.
- 295 Java basenames exist only in the 2.0.0 tree.
- 126 Java basenames exist only in the 1.4.3 tree.
- The counts are file mapping signals, not a definitive count of added/removed gameplay mechanics. Files may have been split, merged, renamed, or replaced.

## Active entity type registry ID audit

The IDs below were extracted from active (non-commented) registration calls in each `UP2Entities.java`. Commented future registrations were excluded.

- 1.4.3 active entity registrations: **43**
- 2.0.0 active entity registrations: **75**
- New active IDs in 2.0.0: **36**
- IDs present in 1.4.3 but no longer active in 2.0.0: **4**
- Active IDs shared by both: **39**

### New active IDs in UP2 2.0.0

`ammonite`, `ampyx`, `antarctopelta`, `aquilolamna`, `arthropleura`, `arthropleura_part`, `austroraptor`, `austroraptor_egg`, `brontoscorpio`, `cameroceras`, `concavenator`, `cotylorhynchus`, `cryptoclidus`, `dire_wolf`, `gastric_brooding_frog`, `giant_campanile`, `henodus`, `hesperornis`, `hynerpeton`, `ichthyosaurus`, `king_lingcod`, `leedsichthys`, `lingcod`, `lorrainosaurus`, `nihohae`, `pachyrhinosaurus`, `prognathodon`, `rhizodus`, `saltopus`, `setapedites`, `shringasaurus`, `spike_toothed_salmon`, `therizinosaurus`, `thylacine`, `tusoteuthis`, `woolly_mammoth`.

**Species count:** the 36 new registrations represent **34 actual mob species**. `arthropleura_part` is a multipart body-part entity and `austroraptor_egg` is a supporting egg entity, not a separate species. The migration denominator is therefore **34 species**, not 36 registry IDs. Initial UP3 progress after batch 004: 6/34 species had been ported into the target source (Antarctopelta, Aquilolamna, Dire Wolf, Ampyx, Setapedites and Saltopus).

### Legacy IDs requiring explicit handling

| ID | 1.4.3 | 2.0.0 | Current interpretation / action |
|---|---|---|---|
| `boat` | custom UP2 entity type | no UP2 custom entity registration | 2.0.0 uses vanilla boat types extended through NeoForge enum extensions. Port its boat behavior/wood types to 1.20.1 Forge without blindly re-registering duplicate boat entity types. |
| `chest_boat` | custom UP2 entity type | no UP2 custom entity registration | Same as above; check compatibility for worlds containing legacy custom entities. |
| `kimmeridgebrachypteraeschnidium_nymph` | active | absent | Confirmed: 2.0.0 removes the standalone nymph entity type and represents the nymph as the baby stage of the single Kimmeridge entity. The donor still has a dedicated nymph model/texture. The existing UP3 nymph registration needs a world/item compatibility plan before removal; see `UP3_KIMMERIDGE_PORT_AUDIT.md`. |
| `mosasaurus` | active in the old Forge template | absent | The old UP2 Mosasaurus implementation has been removed from this target branch. Integrate only AP 1.0.0's implementation later under `average_prehistory:mosasaurus`; do not restore the legacy `unusual_prehistory:mosasaurus` implementation. |

Other commented future entities in the old source are not part of the active 1.4.3 entity registry count and should not be mistaken for removals.

## Structural/API changes established from source

### Core project and mod lifecycle
- 1.4.3 uses ForgeGradle 5.1.x, Java 17, Parchment 2023.09.03-1.20.1, Forge 47.2.0.
- 2.0.0 uses NeoForge ModDevGradle 2.0.107, Java 21, Parchment 2024.11.17, NeoForge 21.1.235.
- 1.4.3 entrypoint obtains the Forge mod bus through `FMLJavaModLoadingContext.get().getModEventBus()` and registers runtime events with `MinecraftForge.EVENT_BUS`.
- 2.0.0 entrypoint receives NeoForge `IEventBus` and `ModContainer` constructor arguments.
- Keep Forge 1.20.1 lifecycle and registration semantics. Do not import NeoForge bootstrap code directly.

### Registries
- 1.4.3 uses Forge `DeferredRegister` and `RegistryObject`.
- 2.0.0 uses NeoForge `DeferredRegister` and `DeferredHolder`, with registries accessed via `Registries.*`.
- Port each registry family to Forge 1.20.1 with stable IDs: entity types, blocks, items, fluids and fluid types, block entities, mob effects, menus, recipes/serializers, features, tree decorators/placers, structures/processors, loot modifiers, sounds, particles, creative tabs, banner patterns and triggers.
- Audit registry families against their actual source and data references. Similar class names are not proof of equal registration contents.

### Networking
- Forge 1.4.3 uses `SimpleChannel` in `UP2Network`, message discriminators, `FriendlyByteBuf` codecs and `NetworkEvent.Context`.
- NeoForge 2.0.0 uses `CustomPacketPayload`, `StreamCodec`, `RegisterPayloadHandlersEvent` and `IPayloadContext`.
- The Forge target should retain 2.0.0 packet behavior, serialization order, direction, validation and authority while using the Forge 1.20.1 transport API.
- AP's old mount controls depended on the 1.20.1 `UP2Network` shape; AP compatibility must be addressed after the UP2 transport is implemented.

### Mixin inventory
The 1.4.3 common config has 7 common mixins and 1 client mixin. The 2.0.0 config has 14 common mixins and 9 client mixins.

2.0.0-only common additions include:
- BrushItemMixin
- CarvedPumpkinBlockMixin
- EntityMixin
- LandRandomPosMixin
- ServerLevelMixin
- ShearsItemMixin
- Patchouli ComponentTooltipMixin

2.0.0 client additions include:
- CameraAccessor
- CameraMixin
- GameRendererAccessor
- HumanoidModelMixin
- LivingEntityRendererMixin
- LocalPlayerMixin
- SoundEngineAccessor
- SoundManagerAccessor

The existing common mixins for Evoker, LivingEntity, Mob, Pose, Snowball, StructureTemplateAccessor and SweetBerryBushBlock have conceptual counterparts, but they live in reorganized packages and may target changed methods. Copying the JSON names is not enough; each target class, injection point, remapping and side must be inspected against 1.20.1.

### Enum extensions
2.0.0 declares `META-INF/enumextensions.json` and has `UP2EnumProxy` entries extending:
- `Boat.Type`: ginkgo, lepidodendron, dryophyllum and metasequoia.
- `Gui.HeartType`: paralysis hearts.
- `Rarity`: fossil and relic.

The 1.20.1 Forge base does not have the same NeoForge enum-extension bootstrap. Port these behaviors using a verified Forge 1.20.1-compatible mechanism, likely carefully targeted mixins/enum extension support. Pay special attention to client-only `Gui.HeartType` references and dedicated-server classloading. Do not leave items referring to missing enum constants.

### World generation and datagen
- 2.0.0 has 19 Java worldgen source files and 18 datagen source files (source counts from its tree).
- Both versions define configured/placed features and datapack entries, but their source classes and registry wiring differ.
- Validate 1.20.1 codec types, registry lookup behavior, configured/placed feature registration, structure/processor registries, biome modifiers, NBT templates and resource folder names independently.
- Resource folder and datapack schema migrations from 1.20.1 to 1.21.1 must not be applied blindly in reverse.

### Rendering
The 2.0.0 snapshot contains 97 model source files, 98 renderer source files and 72 animation source files under its reorganized client source layout. It contains 23 mixin classes in total. Preserve rendering and behavior parity together; an entity registration without renderer/model/animation/texture/layer wiring is incomplete.

## Known build signal requiring runtime investigation

The first clean baseline build completed successfully on Java 17 and Forge 1.20.1. Mixin annotation processing emitted:

`PoseMixin.java: Cannot find target for @Shadow field in net.minecraft.world.entity.Pose`

This warning existed during a successful compile. It is **not** proof of a runtime mixin failure, but the Pose mixin is critical and must be validated in a Forge 1.20.1 game launch before AP poses are merged. Do not silence the warning or change the mixin signature without proving the actual runtime field/constructor mapping.

## Port sequence

1. Freeze the imported 1.4.3 Forge baseline and protect original snapshots.
2. Produce a complete Java/resource/path/entity/registry/API change inventory.
3. Port 2.0.0 common infrastructure and registries using Forge APIs.
4. Port all active entities and their AI/behavior/sync/persistence by family.
5. Port blocks/items/fluids/effects/menus/recipes/loot/tags/structures/worldgen and generated resources.
6. Port networking and common/client mixins individually.
7. Port renderer/model/layer/animation/particle/sound/client integration.
8. Build cleanly, inspect JAR contents, launch client and dedicated server, validate new and existing worlds, and run behavior parity checks.
9. After UP2 2.0.0 parity and stability are accepted, integrate AP per `UP3_AP_INTEGRATION_PREP.md`.

## Port status caveat

This document is an inventory and implementation map, not a claim that 2.0.0 has been ported. The current `main` branch is based on the 1.4.3 Forge template and contains selected Forge 1.20.1 infrastructure adaptations from the 2.0.0 donor. It does **not** yet represent complete 2.0.0 mob/content parity.


## First implemented 2.0.0 subsystem: shared entity navigation

The first actual 2.0.0 code port is the navigation layer. The new code is deliberately based on the 2.0.0 implementations rather than retaining the 1.4.3 path follower as the active base behavior.

Ported files:
- `ExtendedNavigator.java`
- `SmoothGroundNavigation.java`
- `SmoothWaterNavigation.java`
- `SmoothAmphibiousNavigation.java`

Changed base classes:
- `PrehistoricMob.createNavigation(Level)` now creates `SmoothGroundNavigation`.
- `PrehistoricAquaticMob.createNavigation(Level)` now creates `SmoothWaterNavigation`.
- The aquatic base supports a 2.0-style shallow-water navigation switch to `SmoothAmphibiousNavigation`; the opt-in hook defaults to false so a species does not change to amphibious routing without a deliberate override.

### Forge 1.20.1 adaptations checked

- `PathFinder.findPath(PathNavigationRegion, Mob, Set<BlockPos>, float, int, float)` exists in the Forge 1.20.1 API.
- `Path.getEntityPosAtNode(Entity, int)` and the path constructor are available in the target API.
- `BulkSectionAccess` is available in the Forge 1.20.1 API line.
- The original 1.4.3 `accesstransformer.cfg` already makes the `Path.nodes` field accessible, which the 2.0.0 helper uses to wrap a path.
- The NeoForge-side `mob.isInLiquid()` call in `SmoothWaterNavigation` was adapted to Forge 1.20.1's `mob.isInFluidType()`.

### Compatibility decisions still open

- The older `SmoothGroundPathNavigation` class remains in source until all direct usages are audited. The common prehistoric base uses the new 2.0.0 implementation now.
- The old Forge aquatic base's `Bucketable` and bucket NBT behavior remains temporarily preserved. UP2 2.0.0 no longer has this behavior on its common aquatic base. Before removing it, inspect all 2.0.0 aquatic species and determine whether bucket support was intentionally removed or relocated to specific entities.
- No specific aquatic species currently opts into shallow-water navigation by default. Check the 2.0.0 entity implementations for overrides of `shouldUseShallowNavigation()` and port only those deliberate opt-ins.
- New pathfinding has not yet been tested in a running client/server world.

### Build verification blocker

A failed CI run confirmed that `clean build` is not safe with this ForgeGradle 5.1 layout: ForgeGradle prepares its mapped Forge JAR during project configuration under `build/fg_cache`, then Gradle's `:clean` task deletes that path before `:compileJava`. The resulting missing Minecraft/Forge imports are caused by an invalidated classpath. The workflow has been corrected to use `build` on a fresh runner, with no `clean` task. See `UP3_PORT_STATUS.md`.


## Aquatic species navigation opt-ins from UP2 2.0.0

A direct inspection of 2.0.0 species source confirms that the base `PrehistoricAquaticMob.shouldUseShallowNavigation()` defaults to false and only specific aquatic species opt in.

Verified overrides returning true:
- `Aegirocassis`
- `Leedsichthys`
- `Prognathodon`
- `Tusoteuthis`

The following inspected species use custom navigation state or do not opt into the common shallow-water switch:
- `Cameroceras` overrides `switchShallowNavigation(boolean)` to toggle between `SmoothGroundNavigation` when crawling and `SmoothAmphibiousNavigation` otherwise.
- `Dunkleosteus` and `Aegirocassis` initialize the standard navigator with `switchShallowNavigation(false)`; Aegirocassis then opts into shallow switching through the override.
- `Coelacanthus`, `Aquilolamna`, `Onchopristis` do not override the default opt-in in the inspected source.
- `Rhizodus`, `Metriorhynchus`, `Lorrainosaurus` and `Hesperornis` extend the separate `PrehistoricAmphibiousMob` base instead.
- `Ichthyosaurus` extends `PrehistoricSchoolingAquaticMob` and supplies its own `SmoothWaterNavigation(this, level, true)` construction.
- `Stethacanthus` is based on `PrehistoricSchoolingAquaticMob`.

Do not enable shallow navigation globally. Preserve these exact species-level distinctions when their entity classes are ported.

## New base classes from UP2 2.0.0

The UP3 branch now contains Forge 1.20.1 adaptations of `PrehistoricAmphibiousMob` and `PrehistoricSchoolingAquaticMob`, which are absent from the 1.4.3 source base. The classes retain UP2 2.0.0 behavior but use 1.20.1 SynchedEntityData initialization APIs (`defineSynchedData()`, not the 1.21.1 builder signature).

The original 1.4.3 `PrehistoricFlyingMob` exists and must not be overwritten blindly. It exposes legacy fields used by old 1.4.3 creature code. The 2.0.0 hierarchy adds `PrehistoricClimbingFlyingMob`, `PrehistoricWallAttachingFlyingMob`, and `AmbientFlyingMob`, so flight migration must include those distinct bases and the affected entity classes rather than changing the shared class in isolation.


## Species migration batch 001: Antarctopelta

The first 2.0.0 species batch stages the donor entity implementation, its three AI goals, model, renderer and complete animation definitions in the Forge target. Its attributes, entity dimensions, eye height, tracking range, spawn egg, fossil item and four sound events are retained. The entity and fossil are included in the target's existing `mesozoic_mobs` and `mesozoic_fossils` item tags respectively. Resource JSON files were merged rather than replaced.

The 1.21.1 builder eye-height property is represented by the target's native `getStandingEyeHeight(Pose, EntityDimensions)` override returning the exact donor 1.1F. The donor step-height 1.1 is mapped to Forge 1.20.1 `STEP_HEIGHT_ADDITION=0.5` on top of vanilla 0.6F. See `UP3_MIGRATION_LOG.md` for the full exact file/blob map.

No natural biome spawn is invented: the pinned donor's biome modifier bootstrap is empty and its species class has no custom spawn predicate. The donor's Patchouli page is withheld because the required two advancement definitions are absent from the pinned source tree.

Source/resource integration is prepared as one batch; compilation, JAR checks and client/server runtime tests remain pending.


Eye-height API note: in Forge 1.20.1 `Entity.getEyeHeight(Pose, EntityDimensions)` is final on `LivingEntity`; the override point is the protected `LivingEntity.getStandingEyeHeight(Pose, EntityDimensions)`. Antarctopelta overrides that method and returns the donor value 1.1F. Do not change it to `getEyeHeight`.
