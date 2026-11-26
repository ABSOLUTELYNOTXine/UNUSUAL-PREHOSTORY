# UP3 legacy asset intake — Anurognathus, Pachyrhinosaurus and Woolly Mammoth

**CURRENT EVIDENCE — 2026-11-24:** Anurognathus has now been directly inspected in the separate historical original-mods/Unusual-Prehistory-2-old-future-stuff source tree and integrated into UP3. This is distinct from the pinned UP2 2.0.0 old-main donor, which still contains only loose Anurognathus sounds and an icon. The pinned donor lock has not been changed.

Last reconciled: 2026-11-24  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Historical source: original-mods/Unusual-Prehistory-2-old-future-stuff (read-only)  
Historical source tree: 706c824aafe8197b688bbbed901aecccc302b908

## Anurognathus — historical source inspected and integrated

Directly inspected historical source files:
- Entity: src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Anurognathus.java
- Flight base: entity/mob/base/PrehistoricFlyingMob.java
- Goals: FlyingWanderGoal, FlyingGroundWanderGoal, FlyingPanicGoal, EepyGoal, LandFromFlightGoal
- Model: client/models/entity/mob/mesozoic/AnurognathusModel.java
- Animation source: client/animations/entity/mob/mesozoic/AnurognathusAnimations.java
- Renderer and emissive eye layer: AnurognathusRenderer.java, AnurognathusGlowLayer.java

Archived entity characteristics:
- 10 HP; ground movement speed 0.225; flying speed 0.65; attack attribute 4 (the archived class does not register a functional attack goal).
- Hitbox 0.9 × 0.575; five appearance variants: Grass, Hawk, Nightbird, Jungle and Spider.
- Autonomous ground/air wandering, random takeoff, collision-aware flight target adjustment, landing search after extended flight, automatic takeoff from water/bubble columns and panic flight.
- Daytime ground rest, insectivore-item temptation/feeding and poison immunity.
- Emissive eyes use a separate 64×64 texture and are hidden while invisible or resting.
- The archive contains five body textures, the eyes texture, model/animation source and 11 sound files.

Archived incompleteness preserved rather than disguised:
- Hive-related fields and predicates exist, but no goal actually locates/enters a hive.
- No taming goal or autonomous melee/hunting goal exists.
- A child factory exists, but the inherited base class disables ordinary mating; breeding is therefore not a working feature.
- Some animation definitions existed without being connected to the old model. UP3 explicitly connects YAWN and defensive BITE so the target additions play.

UP3 Forge adaptation:
- Uses the existing Forge PrehistoricFlyingMob, PrehistoricWanderGoal, PrehistoricPanicGoal, variant registry, NBT persistence and shared animation-state framework. NeoForge 1.21 base classes were not transplanted over the Forge target.
- Five skins use the standard UP3 data-pack variants and inherit/save through the existing variant implementation.
- Includes Anurognathus Spawn Egg, throwable egg, Short Wing Fossil, Transmogrifier recipe, recipe-mapping item tag, generated item models and three archived advancements.
- Rare nighttime-only YAWN makes an independent 1-in-30,000 roll per eligible stationary tick; it does not run during daytime rest. The existing 40-tick IDLE_YAWN_BLEND is reused and no new yawn sound was invented.
- A close, successful hit by a living non-allied attacker triggers a short HISS/BITE response and 1 HP retaliatory bite, then the existing panic behavior flees. It does not acquire or pursue a target. This is a small target-side defensive addition; the archive itself has no attack behavior.
- No natural spawn rule, dedicated Paleopedia article, working hive behavior or taming system has been invented.

**Acceptance state:** source integration and Build #145 exact-HEAD Windows/Java 17 source/resource/Forge/JAR gates are complete. The user confirmed that Anurognathus works correctly in game after the nighttime-only YAWN update (2026-11-24). Keep dedicated-server startup as a separate smoke check; do not re-open in-world acceptance without a regression.

## Pachyrhinosaurus — complete donor-backed port candidate

The pinned UP2 2.0.0 donor contains a complete species implementation:

- Entity: entity/mob/mesozoic/Pachyrhinosaurus.java
- Model: client/models/entity/mob/mesozoic/PachyrhinosaurusModel.java
- Renderer: client/renderer/entity/mob/mesozoic/PachyrhinosaurusRenderer.java
- Animation source: client/animations/entity/mob/mesozoic/PachyrhinosaurusAnimations.java
- Body atlas: textures/entity/mob/pachyrhinosaurus/pachyrhinosaurus.png
- Paleopedia icon: textures/gui/paleopedia/icons/pachyrhinosaurus.png
- Egg icon: textures/item/pachyrhinosaurus_egg.png
- Attack, death, hurt and idle sound set
- Generated spawn-egg model and recipe-mapping tag

The donor entity includes a dedicated headbutt attack goal, herd wandering, baby panic, follow-parent, herbivore temptation, swimming/idle states, breeding and variant inheritance. Its complete behavior and content dependencies still require a Forge 1.20.1 port audit; file presence alone is not runtime acceptance.

**Priority:** promote Pachyrhinosaurus to the first new pinned-donor species port after Anurognathus and Arthropleura acceptance work.

## Woolly Mammoth — complete donor-backed port candidate

The pinned UP2 2.0.0 donor contains a distinct WoollyMammoth implementation:

- Entity: entity/mob/cenozoic/WoollyMammoth.java
- Model: client/models/entity/mob/cenozoic/WoollyMammothModel.java
- Renderer: client/renderer/entity/mob/cenozoic/WoollyMammothRenderer.java
- Animation source: client/animations/entity/mob/cenozoic/WoollyMammothAnimations.java
- Body atlas: textures/entity/mob/woolly_mammoth/woolly_mammoth.png
- Paleopedia icon and mob-render images
- Embryo and tusk item icons, tusk block texture
- Death, hurt, idle and step sounds
- Generated spawn-egg/embryo models, revival/obtain advancements, Transmogrifier recipe and recipe-mapping tag
- Paleopedia entry

UP3 already has a legacy entity/mob/future/Mammoth.java, model, renderer, animation file and a single texture. That legacy class is not a functioning Woolly Mammoth port:

- The target entity registration is commented out in UP2Entities.java.
- Its AI-goal registration is entirely commented out.
- Its food predicate uses the Pachycephalosaurus food tag.
- Its ambient, hurt, death and step sounds point at Pachycephalosaurus sound events.
- Its breeding method returns a Lystrosaurus.

**Decision:** keep the legacy Mammoth stub untouched until its removal/replacement is explicitly audited. The donor port should be based on the actual WoollyMammoth class and its woolly_mammoth content IDs, not by simply enabling the legacy stub.

**Priority:** Woolly Mammoth follows Pachyrhinosaurus in the preferred new-port order.

## Current requested order

1. Complete Arthropleura runtime acceptance.
2. Upgrade the existing Kimmeridgebrachypteraeschnidium to pinned UP2 2.0.0 behavior, including wall attachment and the unified baby/nymph life cycle; see `UP3_KIMMERIDGE_PORT_AUDIT.md`.
3. Port Pachyrhinosaurus from the pinned UP2 2.0.0 donor.
4. Port Woolly Mammoth from the pinned UP2 2.0.0 donor.
5. Continue with Ammonite and the remaining UP2 2.0.0 queue.

Source integration, successful Forge compilation, dedicated-server startup, client model bake/rendering and in-world behavior remain separate acceptance gates.
