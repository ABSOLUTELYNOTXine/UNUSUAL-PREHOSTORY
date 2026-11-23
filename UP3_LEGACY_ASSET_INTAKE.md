# UP3 legacy asset intake — Anurognathus, Pachyrhinosaurus and Woolly Mammoth

**CURRENT EVIDENCE BOUNDARY — 2026-11-24:** The user clarified that a separate older file with potentially relevant Anurognathus content exists but is unpublished and has not been attached or inspected in this conversation. The 11 sounds and icon described below are findings from the pinned public UP2 2.0.0 donor only. They do **not** establish whether the separate file contains Anurognathus Java code, models, animations or other assets. Do not conclude that the user's separate file lacks code. Inspect that exact file once attached; it does not need to be publicly published first.


Last reconciled: 2026-11-24
Target: Minecraft 1.20.1 / Forge 47.x / Java 17
Behavior donor: pinned UP2 2.0.0 snapshot in original-mods/Unusual-Prehistory-2-old-main/ (read-only)

## Scope and evidence boundary

This note records a repository-wide check of the available main, up3/austroraptor-port, up3/austroraptor-asset-lock-fix and original-mods trees. It distinguishes files actually present in the repository from the separate older asset archive mentioned by the user.

The user clarified that a separate older file containing potentially relevant Anurognathus material exists but is unpublished and has not been attached or inspected in this conversation. The repository findings below apply only to the pinned public UP2 2.0.0 donor and current UP3 branches; they do not establish what the separate file contains. The `original-mods` donor snapshot remains read-only.

## Anurognathus — published donor contents only; separate file uninspected

The pinned UP2 2.0.0 source tree contains the following Anurognathus assets:

- Sounds under src/main/resources/assets/unusual_prehistory/sounds/entity/mob/anurognathus/:
  - death1.ogg
  - hiss1.ogg, hiss2.ogg, hiss3.ogg
  - hurt1.ogg, hurt2.ogg
  - idle1.ogg through idle5.ogg
- Paleopedia icon: src/main/resources/assets/unusual_prehistory/textures/gui/paleopedia/icons/anurognathus.png

That is 11 sound files and one 188-byte icon **in the pinned public UP2 2.0.0 donor snapshot**. That donor tree has no Anurognathus Java entity, model, animation class, renderer, main entity texture or registration. This result does not apply to the separate older file the user has found.

**Decision for the public donor only:** do not create or register an Anurognathus mob from these orphan assets. The separate unpublished file remains unknown until its actual bytes are attached and inspected for Java sources, model geometry, animations, texture atlases, registry/data files and dependencies.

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

**Priority:** promote Pachyrhinosaurus to the first new species port after the current Austroraptor and Arthropleura acceptance work.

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

1. Finish the exact-HEAD Austroraptor movement verification.
2. Complete Arthropleura runtime acceptance.
3. Port Pachyrhinosaurus from the pinned UP2 2.0.0 donor.
4. Port Woolly Mammoth from the pinned UP2 2.0.0 donor.
5. Continue with Ammonite and the remaining UP2 2.0.0 queue.
6. Revisit Anurognathus only after the separate oldest asset/source archive has been supplied and inspected.

Source integration, successful Forge compilation, dedicated-server startup, client model bake/rendering and in-world behavior remain separate acceptance gates.
