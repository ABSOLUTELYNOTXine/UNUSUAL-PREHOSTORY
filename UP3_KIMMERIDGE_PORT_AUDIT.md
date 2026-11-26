# Kimmeridgebrachypteraeschnidium — UP2 2.0.0 behavior upgrade audit

Last reconciled: 2026-11-24  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: UP2 2.0.0, read-only `original-mods/Unusual-Prehistory-2-old-main/`  
Pinned donor subtree SHA: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`

This is a source comparison and implementation plan. **No Kimmeridge code has been changed by this documentation update.**

## Exact donor sources checked

Pinned donor files (blob SHA-1):
- Entity: `entity/mob/mesozoic/Kimmeridgebrachypteraeschnidium.java` — `287762b5614a65bb91ac17ea889d2d3ccc99922c`
- Wall-attaching flight base: `entity/mob/base/PrehistoricWallAttachingFlyingMob.java` — `70b07b86fc059548df11a14ca572744b6ceebaaa`
- Renderer: `client/renderer/entity/mob/mesozoic/KimmeridgebrachypteraeschnidiumRenderer.java` — `1948d537f35c36b09e872eac453dbec2161f30a3`
- Adult model: `client/models/entity/mob/mesozoic/KimmeridgebrachypteraeschnidiumModel.java` — `42c2c59f0aebe89c3695a8b0dd9e0ce81eeb3ca7`
- Baby/nymph model: `client/models/entity/mob/mesozoic/KimmeridgebrachypteraeschnidiumNymphModel.java` — `a8b8a6c34abc27cb3ee34ab0514b234907505d8a`
- Animation definitions: `client/animations/entity/mob/mesozoic/KimmeridgebrachypteraeschnidiumAnimations.java`.

The donor tree was checked through the `original-mods` branch; its `Unusual-Prehistory-2-old-main/` subtree SHA still exactly matches the pinned lock above. The separate old-future archive is not the source of truth for this upgrade.

## Current UP3 target implementation

The Forge target currently has two registered entity types:
- `kimmeridgebrachypteraeschnidium`
- `kimmeridgebrachypteraeschnidium_nymph`

The adult class extends the old target `PrehistoricFlyingMob`, not a wall-attaching base. Its current attributes are 6 HP, 0.01 ground movement speed and 1.3 flying speed. It constructs `NoSpinFlyingPathNavigation`, leaves `switchNavigator(boolean)` empty and suppresses horizontal movement while grounded in `travel()`. Its goals include the older random-flight/scatter behavior and do not contain the donor wall-landing/attachment goals.

The separate target nymph is a `SemiAquaticMob` with 4 HP and 0.2 movement speed. It owns a separate growth counter and a target-only 400-tick water-entry goal, and later creates an adult Kimmeridge entity. This differs from the donor life cycle.

The target does not currently contain `PrehistoricWallAttachingFlyingMob` or another equivalent wall-attachment base. The target `PrehistoricFlyingMob` also differs from its UP2 2.0.0 donor counterpart, so transplanting the new wall base without checking its inherited flight/navigation assumptions would be incomplete.

## Pinned UP2 2.0.0 behavior

### One entity type, two life stages

The donor registers only `kimmeridgebrachypteraeschnidium`, with dimensions 0.6 × 0.75, eye height 0.375 and tracking range 10. It does not register `kimmeridgebrachypteraeschnidium_nymph` as an entity type.

The same Kimmeridge entity acts as both baby and adult:
- `canFly()` returns false while `isBaby()` is true.
- `switchNavigator(true)` gives babies ground movement/navigation; adult navigation and controls switch between land and flight modes.
- The baby uses ground movement, panic/avoidance, wandering, random-look/player-look and a water-seeking goal.
- The baby has separate damped swimming movement in water/bubble columns, is not pushed by fluid, does not drown in water and receives a full air supply in `baseTick()`.
- When the entity reaches the adult age boundary, the same entity switches its navigation configuration. The donor does not discard the nymph and create a second adult entity.

The donor still includes `KimmeridgebrachypteraeschnidiumNymphModel` and `nymph.png`. These define the baby appearance, not a separate entity type.

### Adult movement and AI

Donor adult attributes are 6 HP, 0.15 movement speed, 0.75 flying speed and step height 1.0. The donor registers:
- Float and flying panic goals restricted to non-babies.
- Insectivore-diet temptation.
- `LandOrAttachFromFlightGoal(this, 300)`.
- A Kimmeridge-specific `AttachingFlyingWanderGoal`.
- Flying random-look behavior and the donor idle preen-animation goal.

The donor adult can walk with its ground navigator. Ground and flight movement use separate navigation/control configurations. The donor flying base also handles water takeoff, collision/stuck-flight transitions and navigator switching differently from the current target base; these inherited differences must be checked in the species port.

### Wall attachment mechanics

The core behavior lives in donor `PrehistoricWallAttachingFlyingMob`:

1. The land-or-attach goal searches up to five candidate blocks around the flying mob (approximately ±8 horizontally and a vertical offset from -2 to +7).
2. It ray-clips from the entity eye position toward each candidate. Misses and vertical-axis faces (floor/ceiling) are rejected; the hit block must expose a sturdy horizontal-axis face.
3. When the attachment cooldown is clear, a valid surface becomes an approach target. If no attachment target is selected, the inherited ordinary landing search remains the fallback.
4. The entity approaches the computed attachment position. Near the target it stops navigation; below the final distance threshold it enters the attached state, zeroes velocity and stops flying.
5. Attachment state, face and position are synchronized through entity data. The client renderer uses the face normal to orient the model against the wall and interpolates the pose while approaching.
6. It detaches after successful damage, invalidation of the supporting face, acquisition of a live target, or the donor maximum-attachment-time logic. The normal detach path resets attachment data and resumes flight.

Attachment cooldown is randomized to 150–299 ticks. Maximum attachment time is 800 ticks; after that threshold, the donor checks for randomized detachment each tick rather than applying one fixed hard timeout. The approach timer also has its own 300-tick guard.

Only side walls are valid in the donor scan. Do not silently expand this to floors or ceilings.

The attachment face/position/attached flag are synchronized entity data; target block and approach/timer fields are ordinary runtime fields. Save/chunk reload and multiplayer behavior therefore require explicit tests rather than assumptions.

### Baby behavior, rendering and animation

The adult Kimmeridge renderer chooses the adult model or baby/nymph model from `entity.isBaby()`, and uses `nymph.png` for babies. The adult uses its base-color texture plus base, pattern and wing render layers.

The adult renderer reads the attachment face, rotates/translates the model against the matching wall normal and interpolates the transform as the mob approaches the wall. This wall-facing transform is required; an attached flag alone is not visual parity.

The entity exposes a separate `attachedAnimationState`. The model connects it to donor `IDLE2`; hover, flight/overlay, ordinary idle and preen states are also driven separately. The current target has only simple idle/fly/preen state wiring.

## Required Forge 1.20.1 port scope

1. Add a Forge-compatible equivalent of `PrehistoricWallAttachingFlyingMob`, preserving attach-face selection, sturdy-face validation, approach, synchronized pose, detach conditions and cooldown.
2. Compare the donor and target `PrehistoricFlyingMob` behavior. Keep compatibility changes species-local unless a shared base change has been audited against all dependent flying species.
3. Port donor adult goals, attributes, grounded walking, flight navigation, landing fallback and water/collision/stuck transitions. Remove target movement shortcuts only where the donor comparison confirms they diverge.
4. Consolidate baby/nymph gameplay onto the same Kimmeridge entity type with donor baby goals, water-seeking/swimming, no-flight behavior, age-stage navigation switch and baby rendering.
5. Port the renderer wall-facing transform and approach interpolation, plus attached/hover/fly/preen animation-state wiring and the donor render layers.
6. Reconcile the existing target nymph entity registration, saved entities, spawn/capture items and related IDs. Do not remove the old registry ID or orphan existing worlds until a tested conversion/compatibility route is defined.
7. Compare water handling, air supply, fluid push, food tags, step height, adult/baby dimensions, bucket/bottle data, NBT and sound/resource wiring against the complete donor implementation.

## Acceptance gates after implementation

- [ ] Compare the complete entity, inherited flying base behavior, new wall base, goals, renderer, adult/baby models, animations, registrations and content dependencies against pinned donor source.
- [ ] Forge 1.20.1 compile, DataGen/resource validation, exact model-layer/renderer checks, UV audit and packaged-JAR verification.
- [ ] Dedicated-server startup with no client-only class linkage.
- [ ] Approach/attach from multiple directions; vertical wall faces accepted, floor/ceiling rejected, invalid/non-sturdy faces rejected.
- [ ] Multiplayer attached-pose sync; no jitter, incorrect wall orientation, collision clipping or stale attachment state.
- [ ] Detach on damage, target acquisition, support-block change and donor timeout; verify cooldown and return to flight.
- [ ] Adult land walking, flight navigation, obstacle/stuck handling and ordinary landing fallback.
- [ ] Baby ground movement, avoidance/panic, water seeking, swimming, feeding, growth and adult transition.
- [ ] Baby/adult model selection, base/pattern/wing layers, wall-facing transform and idle/hover/flight/preen/attached animations.
- [ ] Bottle/bucket capture data, age, appearance, health and custom-name preservation; compatibility for old nymph entities and worlds.

**Current state:** donor audit complete; source implementation not started. The next active behavior change after Arthropleura runtime acceptance is this Kimmeridge 2.0.0 upgrade.
