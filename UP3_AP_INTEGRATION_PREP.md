> **Scoped AP authorization — Mosasaurus, then Triceratops, then Tyrannosaurus only.** Mosasaurus was explicitly authorized and is already integrated. On 2026-12-03 the developer separately authorized Triceratops and Tyrannosaurus from AP commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda. This is not authorization for a general AP merge, other AP species, AP effects or AP-wide systems. Do not modify original-mods/Average-Prehistory-main/. Current order and animation-preservation rules are in AI_START_HERE.md, UP3_NEXT_PRIORITY.md and docs/UP3_ANIMATION_LAB_SPEC.md. Runner policy is GitHub-hosted windows-2022 only.

# UP3: Average Prehistory integration preparation

This document is a technical reference for AP-to-UP3 compatibility, not permission for a general AP merge. Mosasaurus is already integrated as the approved replacement for Prognathodon. The only additional AP species authorized are Triceratops and Tyrannosaurus, from the exact pinned commit in UP3_REFERENCE_LOCK.json. The developer's latest instruction prioritizes Tyrannosaurus first; Triceratops remains authorized as a separate later port. Their model/animation preview is a separate development tool; do not add its debug code to UP3 main. All unrelated AP species, effects and systems remain deferred; the Tyrannosaurus-scoped Tyrant Rampage and Tyrant Blade effects are included only because the authorized Rex implementation calls them.

**UP2 donor source reminder:** all UP2 2.0.0 mob and feature source comparisons for this port use the read-only snapshot [`original-mods/Unusual-Prehistory-2-old-main/`](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/tree/original-mods/Unusual-Prehistory-2-old-main). The official `platypushasnohat/Unusual-Prehistory-2-old` branch `1.20.1` is the Forge target/template, not the source of the new 2.0.0 mobs.

## Source facts verified

AP source in this repository:
- Root: `original-mods/Average-Prehistory-main/` (read-only reference)
- Minecraft: 1.20.1
- Forge: 47.2.0
- Java: 17
- AP mod ID: `average_prehistory`
- Package root: `com.platypushasnohat.average_prehistory`
- AP's Gradle dependency: `barlinc:Unusual-Prehistory-2:1.20.1-1.3.0`

Important: AP's declared binary dependency is UP2 1.3.0, not the 1.4.3 source baseline. Do not assume that AP compiles unchanged against UP2 1.4.3. First compare its actual imports and invoked methods against both 1.4.3 and the completed 2.0.0-to-1.20.1 port.

AP contains 50 Java files, including:
- Three creature implementations: Mosasaurus, Triceratops, Tyrannosaurus.
- Entity models, renderers, layers and animation controllers.
- AI controls and attack/maul goals.
- AP entity/item/block/effect/sound registries.
- Tyrant Rampage effect and Tyrant Blade item.
- Client/server event handlers and datagen providers.
- One AP mixin configuration containing a Pose mixin.

## Final single-mod integration model

The target is one Forge mod, not two mods that happen to ship in one distribution.

- Keep one actual Forge `@Mod` entry point.
- Keep the primary mod ID as `unusual_prehistory` unless a separately reviewed migration decision changes it.
- Keep AP resource namespace and registry identifiers under `average_prehistory` where those IDs already exist. One installed mod can own multiple resource namespaces; do not rename content merely to make every ID match the primary mod ID.
- AP must not remain as a mandatory runtime dependency in `mods.toml` or Gradle.
- AP's entry point/registration bootstrap must be converted into an internal content registrar invoked by the UP2 entry point. Do not keep a second `@Mod` entry point for the integrated content.
- All AP DeferredRegisters must attach to the correct Forge mod event bus and register exactly once.
- Event subscribers marked with `@Mod.EventBusSubscriber(modid = "average_prehistory")` must be reviewed. Once AP is no longer a separately loaded mod, do not assume the loader will treat `average_prehistory` as a standalone mod ID. Prefer explicit, centrally owned event registration where appropriate.
- Keep client-only setup isolated. AP renderers, model layers, camera hooks and client events must never be loaded on a dedicated server.

## Concrete AP-to-UP2 API dependencies found

### Entity base classes and behavior

AP Mosasaurus extends `com.barlinc.unusual_prehistory.entity.base.PrehistoricAquaticMob` and uses UP2 aquatic behavior, tags, sound events, animation goals, poses, and grabbing/leaping interfaces.

AP Triceratops and Tyrannosaurus use UP2 prehistoric base mob classes and shared goals. Tyrannosaurus additionally uses the mount keybind API, custom ground navigation, screen shake and UP2 networking.

The newer UP2 2.0.0 tree reorganizes base classes under `com.barl_inc.unusual_prehistory.entity.mob.base`. It has `PrehistoricMob` and `PrehistoricAquaticMob`, but their responsibilities and methods differ from the 1.20.1 addon-facing API. For example, the newer aquatic base uses smooth water/amphibious navigation and a changed aquatic lifecycle; the older Forge base also implements bucket persistence and Bucketable behavior. Do not replace one with the other solely because the class names match.

Before adapting AP entities, make a per-entity compatibility sheet:
- Base class and constructor signature.
- Synched entity data accessors and save/load data.
- Attributes, goals and target goals.
- Taming, owner commands, breeding, offspring and food/pacification.
- Riding controls and key packet flow.
- Navigation, fluid behavior, collision and dimensions.
- Attack/held-target state machines and entity events.
- Animation-state start/stop/cooldown behavior.
- Sound IDs, tags, loot, spawn rules and persistence.

### Renamed or moved API surfaces

Known differences between AP's old UP2 1.20.1 API and the UP2 2.0.0 snapshot:

| AP currently imports/uses | UP2 2.0.0 source location/shape | Integration action |
|---|---|---|
| `com.barlinc.unusual_prehistory...` | `com.barl_inc.unusual_prehistory...` | Do not bulk-rewrite packages; map each referenced class and API. |
| `entity.base.PrehistoricMob` | `entity.mob.base.PrehistoricMob` | Compare full base behavior and protected/public API. |
| `entity.base.PrehistoricAquaticMob` | `entity.mob.base.PrehistoricAquaticMob` | Compare aquatic lifecycle, navigation, bucket behavior and synced fields. |
| `SmoothGroundPathNavigation` | `SmoothGroundNavigation` | Compare path-following behavior, not just constructor names. |
| `events.ScreenShakeEvent` | `events.custom.ScreenShakeEvent` | Route through the final Forge client/common event mechanism. |
| `registry.UP2Network` + `SimpleChannel` | No `UP2Network` class; payload registration in the mod entry point | Rebuild one Forge 1.20.1 channel preserving packet semantics. |
| `MountedEntityKeyPacket` using Forge `NetworkEvent.Context` | 2.0.0 packet uses `CustomPacketPayload`, `StreamCodec`, `IPayloadContext` | Reimplement on Forge 1.20.1, preserving validation and server authority. |
| Older `UP2Poses`, tags and sound registry packages | New `entity.utils.UP2Poses`, `tags.UP2*Tags`, `registry.UP2SoundEvents` | Verify the final migrated registry and API names after the UP2 port. |

The package root and API changes are evidence that AP integration is an API adaptation, not a file-copy task.

## Pose enum conflict: do not merge both mixins

AP defines these values in `APPoses`:
`KNOCKOUT, REVIVE, STOMPING, TACKLING, MAUL_START, MAUL_CHARGE, MAULING, MAUL_FAIL, GRAB_START, GRAB, GRAB_END`.

UP2 2.0.0 defines these values in `UP2Poses`:
`ATTACKING, HEADBUTTING, TAIL_WHIPPING, START_CHARGING, CHARGING, STOP_CHARGING, GRABBING, GRAB_START, SPITTING, START_FLYING, WARNING, KICKING, POKING, FORAGING, MITOSIS, ALERTED, ENRAGED, STOMPING, RECOVERING, ROARING, BURPING, START_SWIMMING, STOP_SWIMMING, FISHING`.

At minimum, the exact duplicate names `STOMPING` and `GRAB_START` must not be independently injected by two enum-mutating mixins. `GRAB` and `GRABBING` are not the same identifier: inspect all state-machine call sites before deciding whether they represent one concept or distinct poses.

The 1.4.3 Forge baseline's `UP2Poses` also includes `GRAB`, `GRAB_START` and `STOMPING`; therefore AP's 1.3.0 dependency version, 1.4.3 baseline, and 2.0.0 target each need to be compared explicitly.

Required final approach:
1. Have exactly one owned Pose-extension mechanism for the combined mod.
2. Reuse existing UP2 poses where semantics really match.
3. Add only AP-specific names that are not already present.
4. Remove AP's separate Pose mixin from its mixin config once its values are handled centrally.
5. Check enum initialization order and IDs/ordinals on the actual Minecraft 1.20.1 runtime.
6. Search every `APPoses.*` and `UP2Poses.*` use before remapping any state.

The old 1.20.1 Pose constructor is two-argument `(String, int)`; the current 1.21.1 UP2 mixin uses a three-argument constructor. The final port must compile and run against the 1.20.1 constructor only. Do not copy the 1.21.1 invoker signature.

## Networking and synchronization

AP Tyrannosaurus uses `UP2Network`, `MountedEntityKeyPacket`, and the UP2 mount-key interface. The 2.0.0 snapshot migrated to NeoForge custom payloads. The target remains Forge 1.20.1, so the final combined implementation needs Forge networking.

- Maintain a single channel registry.
- Allocate packet discriminators centrally and deterministically.
- Register each packet once, with explicit direction.
- Preserve the serialized fields and their order.
- Preserve the mount/player/entity relationship validation before applying key actions.
- Do not trust client-supplied entity IDs without checking player, same vehicle, correct side, and ownership/authority.
- Keep screen shake visual effects client-side; common code must not reference client-only classes.
- Test integrated server and dedicated server with a remote player.

## Registration and datagen

AP currently owns separate DeferredRegisters for entities, items, blocks, effects and sounds, plus creative tab registration and data providers.

For the single mod:
- Attach all AP DeferredRegisters to the same mod loading bus as the main mod.
- Keep their existing `average_prehistory:<path>` registry names where possible.
- Ensure AP entity attributes are registered exactly once via `EntityAttributeCreationEvent`.
- Register AP renderer/model layers only on the physical client.
- Merge AP data providers into the central GatherDataEvent wiring, checking provider dependencies and tag lookups.
- Keep AP recipes, entity tags, language keys and sound definitions under the AP namespace.
- Validate every referenced texture/model/animation/sound/loot/recipe/tag after integration.

## Content inventory to preserve

- Mosasaurus and its aquatic movement, leap, grab/held-mob behavior, animation sequences and sounds.
- Triceratops and its own AI/animation behavior.
- Tyrannosaurus including mounted controls, attacks, maul behavior, knockout/revive behavior, stomp/tackle, held-mob state, screen shake and rider camera behavior.
- AP custom entity tags, item tags, sound events, effects and item/block content.
- All AP textures, models, animations, language, sounds, loot, recipes and generated resources.

The three entities are not a complete AP port by themselves. Every referenced resource and data file must be audited.

## Acceptance checks for AP integration

- No second mod entrypoint and no external UP2 jar dependency.
- No duplicate DeferredRegister attachments or registry IDs.
- No duplicate Pose enum injection; all AP pose state transitions resolve.
- No stale old-package import.
- No stale NeoForge API import in the final Forge sources.
- All AP entities spawn, render, animate, pathfind, save/load and synchronize correctly.
- Mounted Tyrannosaurus controls function on both integrated and dedicated servers.
- Server startup does not load client classes.
- AP tags, recipes, effects, sounds, item/block registrations and datagen validate.
- Existing worlds keep both namespaces and saved entity data.
- Build and runtime tests are performed only after the complete UP2 port is stable.

## Implementation state

The Tyrannosaurus-scoped AP implementation is now present on `port/tyrannosaurus-ap`; see the dated implementation record at the end of this file. It is not yet build-accepted or runtime-accepted. Triceratops and unrelated AP systems remain unported. The AP standalone entrypoint, second mixin, AP-wide datagen bootstrap and unrelated AP species are not copied.


## Additional base-class API drift verified by signature comparison

The following is a direct signature-level comparison of the 1.4.3 Forge `PrehistoricMob` / `PrehistoricAquaticMob` and the 2.0.0 NeoForge snapshot. This explains why AP 1.0.0 cannot simply be copied onto either base generation.

### Package and inheritance paths

AP 1.0.0 imports:
- `com.barlinc.unusual_prehistory.entity.base.PrehistoricMob`
- `com.barlinc.unusual_prehistory.entity.base.PrehistoricAquaticMob`

The 1.4.3 Forge source has:
- `com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricMob`
- `com.barlinc.unusual_prehistory.entity.mob.base.PrehistoricAquaticMob`

The 2.0.0 source also uses:
- `com.barl_inc.unusual_prehistory.entity.mob.base.PrehistoricMob`
- `com.barl_inc.unusual_prehistory.entity.mob.base.PrehistoricAquaticMob`

So AP's old package imports target its declared 1.3.0 artifact and are already stale against the selected 1.4.3 source base.

### Methods present in both 1.4.3 and 2.0.0 common mob bases

Examples of shared method names include:
- `getAttackState()` / `setAttackState(int)`
- `getIdleState()` / `setIdleState(int)`
- `isPacified()` / `setPacified(boolean)`
- `isFromEgg()` / `setFromEgg(boolean)`
- `wasShotFromOoze()` / `setShotFromOoze(boolean)`
- `isRunning()` / `setRunning(boolean)`
- `getEatCooldown()` / `setEatCooldown(int)`
- `getSitCooldown()` / `setSitCooldown(int)`
- `isSitting()` / `setSitting(boolean)`
- `getSittingTicks()` / `setSittingTicks(int)`
- `getEepyCooldown()` / `setEepyCooldown(int)`
- `isEepy()` / `setEepy(boolean)`
- `getCommand()` / `setCommand(int)`
- `createNavigation(Level)`
- `getWalkTargetValue(BlockPos, LevelReader)`
- `refuseToMove()`, `refuseToLook()`, `isInSittingPose()`
- `getDismountLocationForPassenger(...)`, `positionRider(...)`, `getRiddenInput(...)`, `tickRidden(...)`
- `setupAnimationStates()`, `calculateEntityAnimation(boolean)`
- `canFallInLove()`, `canMate(Animal)`
- `requiresCustomPersistence()`, `removeWhenFarAway(double)`

These shared names are not proof of identical semantics; argument types, state storage and call timing must still be compared.

### Material API changes that affect AP

1.4.3 has API members that are not present under the same signatures in 2.0.0:
- `isPacifyItem(ItemStack)`
- `isPermanentPacifyItem(ItemStack)`
- `feedItemToMob(Player, InteractionHand, ItemStack)`
- `interactTameCommands(Player, InteractionHand)`
- `spawnPacifyParticles(boolean)`
- `spawnEatParticles()`
- `getVariant()` / `setVariant(int)` / `getVariantCount()`
- `pacifiedTicks()`, `getPacifiedTicks()`, `setPacifiedTicks(int)`
- `isForeverBaby()` / `setForeverBaby(boolean)`
- `getRiderOffset()`
- `canOwnerMount(Player)` and `canOwnerCommand(Player)`

2.0.0 changes several of these concepts:
- Pacification state is represented by a boolean in the new base, not the same `PACIFIED_TICKS` interface. The old 1.4.3 base already has pacified tick methods, but not in AP's old package location.
- Variant storage changes from an integer `getVariant()` API to a raw ID string `getVariantRawId()` / `setVariantRawId(String)`, plus the UP2 variant abstraction.
- Owner mount/command methods add an `InteractionHand` parameter.
- Passenger motion adds `getRiddenRotation(LivingEntity)` in the new API; rider positioning behavior also changed.
- New base adds `getEatTicks()`, `isAgeLocked()`, `setAgeLocked(boolean)`, `getBaseExperienceReward()`, `killedEntity(ServerLevel, LivingEntity)`, `getKilledEntityHealMultiplier()`, and idle animation cooldown controls.
- Old jukebox listener and dancing API (`updateDynamicGameEventListener`, `danceToJukebox`, `shouldStopDancing`, `canDanceToJukebox`, `isDancing`, `setDancing`) is not exposed by the new base in the same way; the new lifecycle must be audited for equivalent behavior.

### Aquatic base differences

1.4.3 `PrehistoricAquaticMob`:
- Implements vanilla `Bucketable`.
- Has `FROM_BUCKET` synced data and bucket save/load hooks.
- Uses `WaterBoundPathNavigation`.
- Implements depth/surface pathfinding favors and `checkSpawnRules`.
- Provides `canBreatheUnderwater()`, water mob type and water spawn obstruction.

2.0.0 `PrehistoricAquaticMob`:
- Does not implement `Bucketable` at the base level in the inspected source.
- Uses `SmoothWaterNavigation` and can switch to `SmoothAmphibiousNavigation` in shallow water.
- Adds rotation/tilt/roll interpolation helpers.
- Uses NeoForge `FluidType` hooks for drowning/fluid push behavior.
- Does not expose the 1.4.3 bucket hooks, aquatic spawn rule helper, or depth/surface path favor methods under the same names.

AP Mosasaurus extends `PrehistoricAquaticMob` and is therefore a high-risk integration point. Its bucket-related overrides, land/water motion, held-mob interactions, animation timing and target goals must be reconciled against the final UP3 aquatic base explicitly.

### AP entity method dependency review

- **Triceratops** has a relatively small dependency surface: prehistoric mob base, its default taming/breeding lifecycle and animation setup. It is the best low-risk AP entity to integrate first after the shared APIs stabilize.
- **Mosasaurus** depends heavily on the aquatic base, AP pose states, UP2 attack goals, metriorhynchus tags/sounds, leaping and grabbing interfaces, held-mob synchronization and attack timing. Integrate it only after the aquatic, animation and attack state APIs are settled.
- **Tyrannosaurus** is the highest-risk AP entity. It depends on prehistoric mount behavior, owner commands/follow/sit goals, custom path navigation, pose states, held-mob state, networking, screen shake, rider camera behavior, client-side footstep hooks, custom damage/loot and many attack/knockout/maul transitions. Audit every override and referenced method before adapting it.

### AP registry helper class path changes verified

The following classes still exist in the 2.0.0 tree but under moved paths:
- AP's `com.barlinc.unusual_prehistory.blocks.EggBlock` -> `com.barl_inc.unusual_prehistory.blocks.egg.EggBlock`
- AP's `com.barlinc.unusual_prehistory.registry.UP2BlockProperties` -> `com.barl_inc.unusual_prehistory.registry.UP2BlockProperties`
- AP's `com.barlinc.unusual_prehistory.items.EmbryoItem` -> `com.barl_inc.unusual_prehistory.items.EmbryoItem`
- AP's `com.barlinc.unusual_prehistory.items.ThrowableEggItem` -> `com.barl_inc.unusual_prehistory.items.ThrowableEggItem`
- AP's `com.barlinc.unusual_prehistory.registry.UP2SoundEvents` -> `com.barl_inc.unusual_prehistory.registry.UP2SoundEvents`
- AP's `com.barlinc.unusual_prehistory.registry.tags.UP2EntityTags` -> `com.barl_inc.unusual_prehistory.tags.UP2EntityTags`
- AP's `com.barlinc.unusual_prehistory.registry.tags.UP2ItemTags` -> `com.barl_inc.unusual_prehistory.tags.UP2ItemTags`
- AP's `com.barlinc.unusual_prehistory.entity.ai.goals.AttackGoal` -> `com.barl_inc.unusual_prehistory.entity.ai.goals.AttackGoal`
- AP's `com.barlinc.unusual_prehistory.entity.utils.KeybindUsingMount` -> `com.barl_inc.unusual_prehistory.entity.utils.KeybindUsingMount`

Although most names remain, this is not a safe global package-prefix replace because several classes genuinely moved and base class APIs changed.

### Verified AP event/registry ownership problems

AP currently:
- Defines its own `@Mod(AveragePrehistory.MOD_ID)` entry point.
- Uses separate AP DeferredRegisters attached to its own mod bus.
- Registers mod-bus subscribers and Forge-bus subscribers through `@Mod.EventBusSubscriber(modid = "average_prehistory")`.
- Installs a second `PoseMixin` in `average_prehistory.mixins.json`.
- Creates AP resources under `average_prehistory` and expects UP2 shared helpers.

Final one-mod merge must not leave `@Mod("average_prehistory")`, duplicate pose mutation, duplicate event auto-discovery assumptions, or the UP2 artifact dependency. Use an explicit AP content bootstrap called by the UP3 entrypoint and centrally register AP mod-bus/Forge-bus listeners. Preserve `average_prehistory` as the resource/registry namespace.



## Implemented AP preparation: centralized UP3 pose registry

The UP3 branch now contains:
- `src/main/java/com/barlinc/unusual_prehistory/entity/utils/UP3Poses.java`
- Updated `src/main/java/com/barlinc/unusual_prehistory/mixins/PoseMixin.java`

The central enum contains the union of:
- Existing 1.4.3 pose names, retained for old entity code.
- 2.0.0 pose names not previously present.
- AP 1.0.0 unique pose names: `KNOCKOUT`, `REVIVE`, `TACKLING`, `MAUL_START`, `MAUL_CHARGE`, `MAULING`, `MAUL_FAIL`, `GRAB_END`.

Names already defined by vanilla `Pose` are detected and skipped by the mixin rather than being added as duplicate enum constants. This is important for names such as `SITTING`, `SLEEPING` and `ROARING`, which appear in legacy/custom pose lists but are already vanilla poses in the 1.20.1 target.

The mixin still uses the **1.20.1 two-argument Pose constructor**. The 1.21.1 three-argument invoker must not be copied to this branch.

This change only prepares the shared pose registry. It does not import AP entity classes, AP's second mixin, AP registries, or AP resources. Runtime verification of enum initialization and synchronized pose IDs remains required before accepting the pose subsystem.

## Additional core API reference

For the full `PrehistoricMob` state/API differences between UP2 1.4.3 Forge and UP2 2.0.0 NeoForge, read `UP3_MOB_BASE_API_AUDIT.md`. Do not integrate AP by changing only imports; its old base-class methods for variants, pacification, owner commands, rider positioning, bucket interactions and animation state have changed between these versions.

## AP client renderer and model audit

Source pin: `platypushasnohat/Average-Prehistory@bb1bc81dec178482fb407e9bdb73a574118cc1b5`. This is a static source audit. The AP compatibility source set compiles these classes, but the renderers are not part of the distributable JAR and have not been instantiated in an integrated client.

### Renderer and resource wiring verified

- `ClientEvents` registers exactly three AP entity renderers: Mosasaurus, Triceratops and Tyrannosaurus.
- `APModelLayers` defines the matching three `average_prehistory:<entity>#main` model layer IDs, and `ClientEvents` registers the matching model-layer factories.
- Each renderer bakes the corresponding AP model layer. The Tyrannosaurus renderer adds rider, held-mob and eyes layers; Mosasaurus adds its held-mob layer.
- All seven texture paths referenced by these renderers/layers exist in the pinned AP resource tree: Mosasaurus body, Triceratops body, Tyrannosaurus normal/eepy/enraged body and normal/enraged eyes.
- The AP models use the shared `UP2Model` wrapper and vanilla `AnimationDefinition` / `AnimationState` APIs; these are not GeckoLib models.
- The AP renderer and layer registration is client-only. When merging, its event subscriber must be moved from the separate `average_prehistory` mod ID to the host `unusual_prehistory` mod ID or explicitly registered by the AP client bootstrap. Keep all model-layer registration off the dedicated server.

### Source issues to preserve in the porting checklist

1. **Mosasaurus neck geometry is duplicated.** In `MosasaurusModel.createBodyLayer()`, the `neck` child adds the same box twice with identical UV origin `(204, 37)`, coordinates, dimensions `15 x 30 x 22` and zero deformation. This adds duplicate overlapping geometry and may cause z-fighting or unnecessary rendering work. Do not edit the pinned reference; compare with the model authoring/export source before removing the duplicate from the integrated copy.
2. **Held-mob/rider render blocking is not exception-safe.** `MosasaurusHeldMobLayer`, `TyrannosaurusHeldMobLayer` and `TyrannosaurusRiderLayer` temporarily call `PROXY.releaseRenderingEntity(...)`, invoke nested `renderPassenger(...)`, then call `PROXY.blockRenderingEntity(...)`. The current sequence has no `finally`; `RiderLayer.renderPassenger` can rethrow a `ReportedException`, bypassing restoration of the blocked-render state. The combined implementation should restore that state in `finally` while retaining the current recursion-prevention semantics.
3. **Preserve the T-Rex render-layer order unless a tested reason requires a change.** Rider, held-mob and eyes layers are attached in that order. Their model-part transforms and camera/rider behavior are coupled to the AP model hierarchy.
4. **Static compilation is not renderer verification.** The compatibility source set proves Java API compatibility only. Before marking AP rendering complete, run a client-side smoke test that instantiates all three renderers, bakes all three model layers, resolves every texture, exercises the held-mob layers and verifies rider rendering.

## Additional runtime-log audit: datapack tags and fossil-site map data

The successful dedicated-server smoke test on commit `4bf90b4` still emitted TagLoader errors. They were inspected rather than treating server startup as proof that all datapack resources are valid.

- `src/main/java/.../UP2BlockTagProvider.java` correctly uses Minecraft's `BlockTags.WOOL` for `UP2BlockTags.ACCELERATES_EGG_HATCHING`.
- The checked-in generated file `src/generated/resources/data/unusual_prehistory/tags/blocks/accelerates_egg_hatching.json` was stale and instead contained the self-reference `#unusual_prehistory:wool`. It is corrected to `#minecraft:wool` in the same commit as this audit. The next data-generation run should be checked to ensure generated output remains aligned with the provider.
- Three other unresolved worldgen references remain under `src/main/resources/data/unusual_prehistory/tags/worldgen/structure/on_*_maps.json`: `mesozoic_fossil`, `paleozoic_fossil` and `petrified_tree`. They are configured/placed-feature IDs in this branch, not registered `Structure` entries. `UP2Structures` only registers the `underground_structure` type; the fossil generation data is implemented as configured and placed features. These tag files therefore do not currently resolve as structure tags.
- The apparent fossil-site map path is incomplete as well: `loot_modifiers/fossil_site_map.json` declares `unusual_prehistory:fossil_site_map`, but `UP2LootModifiers` only registers `add_loot_table`, and the global loot modifier list does not include `fossil_site_map`. Do not delete or silently retarget the map tags to make the log quiet. First restore/verify the intended map-locator behavior and then point it at a registry that actually contains the generated sites.

The remaining three structure-tag errors are explicitly open. The smoke test still proves dedicated-server startup and common Mixin initialization; it does not prove clean worldgen tag loading or successful fossil-site map behavior.


## Explicit Mosasaurus source decision

The legacy UP2 1.4.3 Forge Mosasaurus has been removed from the UP3 target branch, including its registrations and species-specific resources. Do not restore it during UP2 migration or merge it alongside AP. The combined project must integrate the Mosasaurus from `Average-Prehistory-main/` only, preserving its `average_prehistory:mosasaurus` ID and AP behavior/resources. UP2 2.0.0's donor registry has no Mosasaurus entry.


## Tyrannosaurus scoped implementation status (2026-12-05)

The active branch `port/tyrannosaurus-ap` now contains the scoped Tyrannosaurus port from the exact `original-mods@34c67daacb9e93ccbd1aaceec12a53b13e608fda` AP snapshot. This is not a general AP merge.

Implemented in the branch:
- AP Tyrannosaurus entity and both species-specific goals, adapted to UP3 Forge 1.20.1 APIs and the centralized `UP3Poses` registry.
- Original model, renderer, three renderer layers and all AP Rex animation definitions.
- Original body/eyes variants, egg textures and all nine Rex OGG files.
- AP-namespaced entity, item, block, effect, sound, layer and pickup-tag registries, attached to the single UP3 mod event bus.
- Entity attributes, client renderer/model-layer wiring, existing UP3 mount-key packet/network path and Tyrannosaurus camera zoom.
- AP Tyrant Blade/Crown/Fossil, spawn egg, placeable EggBlock and their required recipe, language, loot and pickup-tag resources.
- Tyrant Blade's AP combat/death effects and its Tyrant Rampage effect.
- Tyrant Blade and Tyrant Crown are adjacent after `DIRT_ON_A_STICK` in the UP3 creative tab.

The old AP standalone `@Mod` entrypoint and AP-wide registry/event bootstrap were not copied. Only the APIs and support specifically required by Tyrannosaurus were adapted into the existing UP3 entrypoint/events. AP IDs remain under `average_prehistory`; the main UP3 mod ID remains `unusual_prehistory`.

The held-mob and rider render layers now use `finally` to restore render-blocking state even if nested passenger rendering throws. Static parsing of all imported Rex JSON files passed. The Windows 2022 / Java 17 compile gate is defined in `.github/workflows/up3-tyrannosaurus-check.yml`; do not call the port build-accepted until that job succeeds. Client model baking, dedicated-server startup, in-world behavior and JAR verification remain separate acceptance checks.
