> **Historical base-class comparison — verify against live source.** This audit began against the imported UP2 1.4.3 Forge base and includes statements about what had or had not yet been ported at that time. Those progress claims are stale. Do not assume the current PrehistoricMob, PrehistoricAquaticMob, PrehistoricAmphibiousMob, controllers or goals still match the snapshot described below. Inspect current main and the pinned donor before changing shared base behavior. Current continuation rules are in AI_START_HERE.md.

# UP3 core mob base API audit

## Compared source files

**Forge base:**
- UP2 1.4.3, MC 1.20.1 Forge 47.2.0
- `src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java`
- 33,170 characters

**Donor source:**
- UP2 2.0.0, MC 1.21.1 NeoForge 21.1.235
- Repository snapshot: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY` / `original-mods` (read-only)
- Source root: [`Unusual-Prehistory-2-old-main/`](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/tree/original-mods/Unusual-Prehistory-2-old-main)
- File: `Unusual-Prehistory-2-old-main/src/main/java/com/barl_inc/unusual_prehistory/entity/mob/base/PrehistoricMob.java`
- This is the donor implementation to adapt; the active target is the Forge 1.20.1 implementation on `main`.
- 27,557 characters

The package path is `com.barlinc...` in 1.4.3 and `com.barl_inc...` in 2.0.0. The active UP3 base currently remains 1.4.3 with only its default navigation changed to `SmoothGroundNavigation`. It has not yet been replaced with the 2.0.0 base.

## Synched entity data differences

| State | 1.4.3 | 2.0.0 | Port consideration |
|---|---|---|---|
| Variant | integer `VARIANT` | string `VARIANT` via raw ID | Must preserve old saved values or supply migration mapping. Do not simply change serializer. |
| Pacification | integer `PACIFIED_TICKS` | boolean `PACIFIED` | Different model. Determine old time-based pacification vs new boolean semantics before merging. |
| Baby lock | boolean `FOREVER_BABY` | boolean `AGE_LOCKED` | Similar purpose but audit command/item interactions and persisted NBT keys. |
| Eating animation | cooldown plus local timer | cooldown plus synced `EAT_TICKS` | New eat progress must synchronize to clients. |
| Dancing | synced `DANCING` plus jukebox listener | no equivalent public synced field in new base | Do not accidentally remove old dancing behavior from retained creatures; port jukebox integration deliberately. |
| Tail animation | tail yaw and previous tail yaw | body yaw, previous body yaw, tail yaw and previous tail yaw | New smoothing state is part of renderer behavior. |

New base data fields also include idle animation cooldown control and a PACIFIED boolean. The old base stores a jukebox position and a `DynamicGameEventListener<JukeboxListener>`; the new source no longer exposes the same dancing lifecycle in the same shape.

## Important 2.0.0 APIs absent from the old base

- `getEatTicks()` / `setEatTicks(int)`
- `isAgeLocked()` / `setAgeLocked(boolean)`
- `setPacified(boolean)`
- `getVariantRawId()` / `setVariantRawId(String)`
- `getIdleAnimationCooldown()`, `getIdleAnimationCooldown(int)`, `setIdleAnimationCooldown(int)`
- `getBaseExperienceReward()`
- `killedEntity(ServerLevel, LivingEntity)`
- `getKilledEntityHealMultiplier()`
- `getRiddenRotation(LivingEntity)`
- leash-distance handling through `handleLeashAtDistance(Entity, float)`

The following 1.4.3 APIs do not exist in the 2.0.0 base under the same signatures:
- `getVariant()` / `setVariant(int)` / `getVariantCount()`
- `pacifiedTicks()`, `getPacifiedTicks()`, `setPacifiedTicks(int)`
- `isForeverBaby()` / `setForeverBaby(boolean)`
- `isPacifyItem(ItemStack)`, `isPermanentPacifyItem(ItemStack)`, `canPacify()`
- `feedItemToMob(Player, InteractionHand, ItemStack)`
- `interactTameCommands(Player, InteractionHand)`
- `applyFoodEffects(ItemStack, Level, LivingEntity)`
- `getEatingSound()`
- `getRiderOffset()`
- `canOwnerMount(Player)` / `canOwnerCommand(Player)` without the new hand parameter
- `floatInWaterWhileRidden()` / `floatWhileRidden(Vec3)`
- `danceToJukebox(BlockPos, boolean)`, `shouldStopDancing()`, `canDanceToJukebox()` and the old dynamic jukebox-listener registration

## Behavior changes requiring explicit decisions

### Variants
1.4.3 stores an integer variant. 2.0.0 stores a namespaced raw variant ID string and implements the UP2 variant abstraction. This affects NBT, spawn data, entity sync, random/default variants, renderer texture selection, and future data-driven variants.

When porting:
1. Inventory every 2.0.0 `UP2VariantMob` implementation and variant registry.
2. Keep a legacy integer-to-resource-ID conversion only where old saved entities require it.
3. Preserve entity-specific defaults, variant counts and texture/model selection.
4. Test saving and reloading an old world with old variant integers.

### Pacification
Old time-based pacification and new boolean pacification are not interchangeable. Keep the old public API available to species not yet ported, and map to the new semantics only after examining all callers, item tags and tick logic.

### Food/eating
2.0.0 exposes synced eat ticks. Old code includes local `eatTimer`, `feedItemToMob` and custom food-effect processing. Do not simply alias `eatTimer` to synced `EAT_TICKS`: ensure server authority, one-time item consumption, food effects, animation synchronization, sound and particle parity.

### Age locking
The new `AGE_LOCKED` concept replaces the old `FOREVER_BABY` naming. Review NBT save keys, item use and growth tick logic before renaming or mapping it.

### Riding
2.0.0 changes owner mount/command methods to accept `InteractionHand`, introduces a ridden rotation helper and changes rider placement/vehicle lifecycle methods. AP's Tyrannosaurus uses mount controls, so this needs to be settled before AP integration.

### Jukebox behavior
1.4.3 explicitly manages `DynamicGameEventListener<JukeboxListener>`, dancing state, jukebox position and dance animation. The 2.0.0 base inspected here no longer exposes that API in the same shape. Compare all 2.0.0 species and any replacement jukebox logic before deciding whether the old feature is intentionally removed or moved.

### XP and combat callbacks
2.0.0 adds `getBaseExperienceReward()`, `killedEntity(...)` and `getKilledEntityHealMultiplier()`. The target 1.20.1 Forge API may use different base method names/signatures; adapt to Forge/Minecraft 1.20.1 while preserving the 2.0.0 behavior.

## UP3 migration policy for PrehistoricMob

Do not overwrite the whole 1.4.3 class in one operation. Its 1.4.3 class also contains behavior used by legacy species and AP 1.0.0. Prefer:
1. Build a complete call-site inventory for every old-only API.
2. Port the 2.0.0 core behavior in coherent groups: entity data/save-load, AI/lifecycle, riding, food/pacification, animation, variant, combat/XP.
3. Keep compatibility methods only where old entities still call them, with explicit mapping and tests.
4. Migrate entities and AP to the new API group by group.
5. Remove legacy fields and shims only after all call sites, resources and old-world data have been checked.

**Current implementation state:** only navigation selection in the active UP3 `PrehistoricMob` has been changed so far. The rest of this audit is not yet implemented.


## Ambient water-crawling hierarchy from UP2 2.0.0

The active source migration adds the missing shared `AmbientWaterCrawlingMob` base because both Ampyx and Setapedites extend it in UP2 2.0.0. Do not reimplement crawling independently inside either species.

Its 1.20.1 Forge adaptation retains:
- synchronized crawling boolean and randomized cooldown;
- server-side random crawl/swim transitions, movement damping and vertical drift;
- amphibious navigation;
- separate grounded-water strolling, airborne-water swimming and find-water goals;
- no water-fluid push and water FluidType drowning immunity.

The old Forge `AmbientMob` base also differed from the UP2 2.0.0 base: it installed `SmoothBodyRotationControl`, whereas the donor did not, and did not explicitly disable leashing. The target ambient base is aligned to the donor for those two behaviors while preserving its shared despawn timer/restriction persistence and other matching ambient lifecycle behavior.
