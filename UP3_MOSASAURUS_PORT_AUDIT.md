# UP3 Mosasaurus port audit

Last updated: 2026-11-29  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Target repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY, branch main  
Source: read-only AP subtree original-mods/Average-Prehistory-main/  
Pinned AP source commit: 34c67daacb9e93ccbd1aaceec12a53b13e608fda

## Scope and authorization

The developer explicitly replaced Prognathodon with Mosasaurus from Average Prehistory. This is a one-species exception to the general AP integration deferral. It does not authorize Triceratops, Tyrannosaurus, Tyrant Rampage, AP systems or a general AP merge. The source subtree remains read-only.

AP itself targets Forge 1.20.1 / Java 17. Its Gradle dependency points at UP2 1.3.0, while UP3 is built on the Forge 1.20.1 UP2 1.4.3 baseline. The port therefore adapts AP source to the actual UP3 APIs rather than bringing in AP's binary dependency.

## Integrated source

- Mosasaurus.java: original entity behavior, stats and lifecycle.
- MosasaurusAttackGoal.java: bite/grab state machine.
- MosasaurusMoveControl.java: AP swimming movement control.
- MosasaurusModel.java and the complete MosasaurusAnimations.java definitions.
- MosasaurusRenderer.java and MosasaurusHeldMobLayer.java: original renderer and rendering of captured entities in the mouth.
- APEntities, APItems, APModelLayers: scoped internal registrars for this creature and its required items.

The entity keeps AP IDs average_prehistory:mosasaurus, average_prehistory:mosasaurus_spawn_egg, average_prehistory:mosasaurus_embryo and average_prehistory:surge_fossil. The registrars attach to the one existing UP3 Forge mod event bus. No second @Mod entry point or external AP runtime dependency is added.

## Behavior retained from AP

- Attributes: 240 health, 0.8 movement speed, 18 attack damage and 1.0 knockback resistance.
- Aquatic movement and AP's custom swimming move control; water leap via the existing UP3 AquaticLeapGoal.
- Original bite and grab attack branches, including their cooldowns and pose timing.
- Held-target synchronization and periodic damage while the target is held; original mouth positioning and held-entity rendering layer.
- AP's yawn, tongue and nip idle animation goals, alongside swimming, leap, bite, grab-start, grab-hold and grab-end animation states.
- Existing food and pacification tags shared with Metriorhynchus.
- Original offspring registration and tame/pacification behavior.

## Compatibility mapping

- AP's APPoses.GRAB_START maps to existing UP2Poses.GRAB_START.
- AP's APPoses.GRAB maps to existing UP2Poses.GRAB.
- AP's APPoses.GRAB_END maps to existing UP3Poses.GRAB_END.
- The current unified UP3 PoseMixin already registers UP3Poses; no AP mixin or duplicate Pose enum extension is included.
- Reuses UP3's current PrehistoricAquaticMob, GrabbingMob, LeapingMob, goals, tags, EmbryoItem and proxy rendering guard.
- The AP behavior port initially reused UP2 METRIORHYNCHUS_IDLE/HURT/DEATH/BITE events. The supplied UP2 1.4.3 Forge JAR provides the additional Mosasaurus-specific sound bank, now migrated into UP3 as MOSASAURUS_IDLE/HURT/DEATH/ATTACK with its original nine OGG resources and subtitle strings.

## Items and acquisition

The AP Spawn Egg colors are preserved (base 0x0a100d, spots 0x808584). The Mosasaurus Embryo uses the shared UP3 EmbryoItem. The AP Transmogrifier recipe is retained: average_prehistory:surge_fossil → average_prehistory:mosasaurus_embryo, processing time 2400.

AP does not define a natural-spawn placement for Mosasaurus. This port does not invent one; acquisition is through the Spawn Egg and Transmogrifier recipe, matching the donor's available content.

## Resources

- Body texture copied byte-for-byte from the pinned AP source into assets/average_prehistory/textures/entity/mosasaurus.png.
- Embryo and Surge Fossil textures copied byte-for-byte from the pinned AP source.
- AP item models and English translations added under the average_prehistory namespace.
- Recipe placed under UP3's data/unusual_prehistory/recipes/transmogrification/ resource tree and retains the AP input/output item IDs.

## Verification state

- Source integration: done.
- Resource and registration wiring: done in source.
- Build #286 reached `compileJava` and failed on three identical API errors because `UP3Poses.GRAB_END` did not expose `get()`. This is corrected in the combined source update by using the same `Pose.valueOf(name())` adapter as the existing UP2 pose enum.
- The combined source update also includes Woolly Mammoth and Ichthyosaurus and has not yet passed exact-HEAD CI.
- Dedicated-server startup, client model bake/renderer, spawn egg, Transmogrifier recipe and in-world AI/animation checks: pending.

Do not report runtime acceptance until the user tests the resulting build. This audit covers Mosasaurus only.


## User-supplied UP2 1.4.3 tail and sound supplement

On 2026-11-29 the developer supplied the UP2 1.4.3 Forge JAR and explicitly authorized direct transfer of the Mosasaurus multipart tail implementation and sound assets. The following behavior is copied from that exact JAR without replacing the AP behavior integration:

- Three multipart hit regions: head (2.5 × 2.1), tail segment 1 (2.3 × 2.4), and tail segment 2 (2.1 × 1.7).
- Two trailing yaw samples from a 128-tick circular buffer, using offsets 2 and 4, with the original 10-degree body-yaw catch-up and 0.33 pitch factor.
- Original adult/baby offsets, 0.25 baby part scale, per-part dimension refresh after age transitions, unique part entity IDs, parent damage forwarding, non-persistent parts, and the parent culling-bounds expansion.
- Original Mosasaurus-specific attack/idle/hurt/death sound events, subtitles, and all nine OGG samples from the supplied JAR.

The current AP bite/grab state machine, held-target positioning/rendering, aquatic movement controller, and animation goals remain in place. The new multipart system supplements that behavior; it does not replace the AP mob or merge the UP2 1.4.3 AI implementation into it.

Source transfer status: integrated in the current source update; exact-HEAD Windows 2022 CI and in-game multipart/collision/audio checks are pending.


## Follow-up: visible tail physics and movement controllers

The user reported that the tail physics was not visible and asked for the controllers to be audited. The supplied UP2 1.4.3 JAR was inspected directly (SHA-256: `9da01cd8c77b17735a2b5f59d2581f044afa9adaf74b129bdc1e88e42de4d84a`).

- Root cause: UP3 already updated the three multipart collision regions from a 128-sample yaw buffer, but `MosasaurusModel.setupAnim()` never read `entity.getTailYaw(partialTicks)`. The rendered body therefore used only the looping swim animation; the collision tail lag did not reach the visible model.
- Restored the UP2 visual tail blend: tail1 = 0.35, tail2 = 0.30, tail3 = 0.25 of the smoothed tail yaw, each blended with factor 0.2 after animation application.
- Replaced the AP random-target controller with a species-scoped wrapper around Minecraft's `SmoothSwimmingMoveControl`, matching the UP2 controller parameters and `refuseToMove()` guard. It no longer invents a target at (0,0,0) or uses a collision raycast that cannot reliably select water.
- Restored UP2 swimming look control and body rotation control parameters.
- Dedicated client runtime and in-world swimming/turning/tail acceptance are still pending; CI proves compile/source regressions only.


## Full follow-up: water movement and swim AI from the supplied UP2 1.4.3 JAR

The developer asked for a complete check of Mosasaurus water movement against the exact UP2 1.4.3 Forge JAR, without importing its attack implementation. Reference JAR SHA-256: `9da01cd8c77b17735a2b5f59d2581f044afa9adaf74b129bdc1e88e42de4d84a`.

### Verified behavior and source deltas

The core low-level water movement controls and physics already match the JAR in the latest source:

- `MosasaurusMoveControl` wraps Minecraft `SmoothSwimmingMoveControl` with `1000, 5, 0.02F, 1.0F, false` and the `refuseToMove()` guard, equivalent to the donor's `PrehistoricSwimmingMoveControl`.
- Swimming look control is `PrehistoricSwimmingLookControl(this, 4)`.
- Body rotation uses the donor's `0.4F, 25.0F, 0.2F, 20.0F, 0.8F, getMaxHeadYRot()` parameters.
- Mosa alone uses vanilla `WaterBoundPathNavigation`, not UP3's shared `SmoothWaterNavigation` waypoint patch. Other aquatic entities are untouched.
- Effective-AI water travel matches the JAR: relative movement, self movement, `0.9D` drag, conditional `+0.005` vertical correction at a horizontal collision while the eyes are underwater and pathfinding, and `-0.005` when the eyes are out of water.
- UP3's shared aquatic base still matches the JAR's water path malus (0) and depth/surface pathfinding-favor formulas. Mosa does not opt into UP3's shallow-water navigation switch.

The complete goal/attribute comparison exposed the remaining differences which could prevent normal swimming:

| Behavior | Uploaded 1.4.3 JAR | Previous UP3 source | Corrected UP3 |
|---|---:|---:|---:|
| Movement speed | 0.95 | 0.8 | 0.95 |
| Baby panic speed/radius/height | 2.7 / 16 / 8 | 2.0 / 10 / 4 | 2.7 / 16 / 8 |
| Aquatic leap distance/height | 1.0 / 1.25 | 1.0 / 1.3 | 1.0 / 1.25 |
| Breath-air goal | priority 3 | missing | priority 3 |
| Free-swim interval | 20 | 50 | 20 |
| Free-swim radius/height | 30 / 15 | 10 / 7 (default) | 30 / 15 |
| Free-swim stop proximity | 3 × mob width | none | 3 × mob width |
| Free-swim goal priority | 5 | 4 | 5 |
| Idle animation goals | priority 6 | 5 | 6 |
| Temptation item set | MOSASAURUS_FOOD | METRIORHYNCHUS_FOOD | exact MOSASAURUS_FOOD tag |

The new `MOSASAURUS_FOOD` data tag matches the JAR's six entries: cod, cooked cod, salmon, cooked salmon, tropical fish and pufferfish. The `CustomizableRandomSwimGoal` implementation itself was already equivalent; its constructor arguments in the Mosa registration were not.

### Swim animation and model behavior

A second pass against `MosasaurusModel.setupAnim` in the same supplied JAR found visual movement differences which also affected the swim result. UP3 now matches the donor's swim presentation:

- The locomotion animation gate uses `isInWaterOrBubble() || isLeaping()`, so water and bubble columns behave consistently.
- Fast swimming uses `isRunning()` directly and the donor's `SWIMFAST` values `0.8F, 1.0F`. Normal swimming uses `SWIM` values `1.5F, 2.0F`. The previous UP3 code incorrectly required a held target for the fast animation and used `1, 2` / `1.5F, 3`.
- The idle swimming loop now uses the donor's `animateIdleSmooth` path with the original limb-swing amount, rather than a non-smooth animation-state call with doubled limb swing.
- Body pitch follows the donor's `headPitch * degrees / 3` while in water/bubbles, instead of `/2`.
- Removed UP3's extra manual head X/Y rotation. The supplied model does not apply that extra head-look code; body direction is controlled by the donor-matching swimming look/body controls.
- The physical tail-yaw interpolation and its `0.35 / 0.30 / 0.25` segment weights already match the donor and remain unchanged.

The generic `SmoothAnimationState` and `UP2Model.animateIdleSmooth` implementations were separately inspected and match the helper behavior used by the JAR. Bite/grab/yawn/tongue/nip animation-state handling was not re-ported as part of the swimming correction.

### Deliberate combat boundary

The existing UP3 `MosasaurusAttackGoal`, priority 2, target selector, AP bite/grab state machine, held-target handling, animation states and AP-specific target-follow code in `tick()` are unchanged. The JAR's target-selection and attack goals were not ported. The JAR's movement-related panic/leap/breath/free-swim behavior was corrected separately from combat.

### Verification

Focused regression checks now lock the 1.4.3 movement speed, panic/leap settings, BreathAirGoal, free-swim search radius/height/proximity/interval, donor temptation tag, water controllers/navigation/travel physics and unchanged UP3 attack registration. These checks and exact-HEAD GitHub-hosted Windows CI establish source/build parity, not in-game acceptance. Runtime checks still need to confirm that Mosa freely explores deep water, selects distant swim destinations, surfaces when required, exits corners and resumes wandering after stopping.