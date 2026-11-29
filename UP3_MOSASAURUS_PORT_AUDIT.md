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
- Reuses existing UP2 METRIORHYNCHUS_IDLE/HURT/DEATH/BITE sounds exactly as AP does. AP does not define separate Mosasaurus sounds.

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
