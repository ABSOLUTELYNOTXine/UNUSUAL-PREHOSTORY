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


## Follow-up: water movement and navigation from the supplied UP2 1.4.3 JAR

The developer clarified that the uploaded Forge 1.4.3 JAR is the reference for Mosasaurus water movement only. Its SHA-256 is `9da01cd8c77b17735a2b5f59d2581f044afa9adaf74b129bdc1e88e42de4d84a`. The AP-main comparison previously used for head look is not authoritative for this task; the supplied 1.4.3 class bytecode was inspected directly.

Verified water-behavior differences:

- The 1.4.3 Mosasaurus constructor installs `PrehistoricSwimmingMoveControl(this, 1000, 5, 0.02F)`. In UP3, the species-scoped `MosasaurusMoveControl` already wraps Minecraft's `SmoothSwimmingMoveControl` with the same constructor parameters, outside-water factor `1.0F`, `buoyant=false`, and `refuseToMove()` guard. This control was therefore retained rather than rewritten.
- The 1.4.3 Mosasaurus uses `PrehistoricSwimmingLookControl(this, 4)`, not 10. UP3 now matches the JAR's 4-degree look controller.
- The 1.4.3 aquatic base creates vanilla `WaterBoundPathNavigation`. UP3's shared aquatic base instead creates `SmoothWaterNavigation`, which patches waypoint positioning through `ExtendedNavigator` and a mob-width-derived lateral offset. That custom waypoint path is not present in the 1.4.3 Mosasaurus. UP3 now overrides navigation only for Mosasaurus to use vanilla `WaterBoundPathNavigation`; other aquatic species keep their existing navigation.
- The 1.4.3 Mosasaurus applies water drag `0.9D`, a small upward correction when horizontally colliding while its eyes remain underwater and it is pathfinding, and a small downward correction when its eyes are above the water surface. UP3 lacked the last correction; it is now restored.
- The 1.4.3 Mosasaurus has its own body-rotation parameters `0.4F, 25.0F, 0.2F, 20.0F, 0.8F, getMaxHeadYRot()`. The species override is restored instead of relying on the shared base defaults.
- `CustomizableRandomSwimGoal`'s constructor defaults and random swimmable-position lookup match the supplied JAR. It remains unchanged.

Scope guard: the attack goal, target goals, leap goal, bite/grab state machine, attack cooldowns, held-target code, and animation definitions are intentionally untouched. In particular, the current `MosasaurusAttackGoal` remains registered as before.

Regression tests now check the 1.4.3 navigation/control/travel settings and assert the attack registration remains intact. The user must still test corner traversal, turns, surface transitions and free swimming in-game; a passing source/build test is not runtime acceptance.
