# UP3 runtime QA and acceptance gates

Last reconciled: 2026-12-03  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Latest build: #383, source 22dbd3b8c2eb289fdf6d8b0ef4abc11446e5b3b8

## Evidence rules

Track these independently:
1. Donor/source comparison.
2. Exact-HEAD DataGen, strict resource validation and Forge compilation.
3. Packaged JAR contents and checksums.
4. Dedicated-server startup and common/server Mixin smoke.
5. Forge client startup and model-layer bake.
6. In-world visuals, animation, AI, movement, interactions, save/reload and multiplayer behavior.

Build #383 passed source/resource/package checks for its tested commit. It is not evidence that every entity has passed client/server or in-world testing.

## Current focus

### Cotylorhynchus and Henodus — source/build accepted, runtime acceptance pending

- [ ] Forge client launch and model-layer bake for both species.
- [ ] Confirm correct texture/model/animation playback in-world.
- [ ] Check adult/baby rendering, dimensions, attributes and Spawn Eggs.
- [ ] Check preserved donor AI, movement, interactions and sounds.
- [ ] Verify Cotylorhynchus revival/acquisition content and Paleopedia links.
- [ ] Henodus extension: excavate Henodus Fossil from rare Mesozoic archaeology; verify Transmogrifier output; place Henodus Eggs underwater; confirm the block survives/reloads and hatches one baby Henodus; verify owner advancement and Paleopedia recipe mapping.
- [ ] Henodus animation: verify land walk/run transition, swimming, idle and swim-idle on the exact current JAR. Confirm corrected partial-tick blending removes visible snapping without changing donor WALK/SWIM motion.
- [ ] Dedicated-server startup and save/reload smoke for both entities.

Their core source passed Build #377. Post-removal builds #383 and #384 passed before the latest Henodus correction/acquisition additions. Build #385 exposed a strict model-parity validator gap for the two-call Henodus partial-tick adapter; do not revert the source correction to satisfy the old validator. A targeted normalizer and full acquisition extension are included in the next exact-HEAD build. No plushie content is allowed or expected.

### Triceratops and Tyrannosaurus — not yet ported

Prepare the separate Animation Lab specified in docs/UP3_ANIMATION_LAB_SPEC.md. Preview all 40 definitions and let the developer decide their uses before connecting clips to gameplay states. Do not delete clips or invent intended behavior from names.

After the preview/design step, the authorized port order is Triceratops, then Tyrannosaurus. Use only AP commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda.

## Parked runtime follow-up — not the current port queue

### Lorrainosaurus

- [x] Source integration exists in main.
- [x] Land-pursuit quality changes exist in main: bounded path refresh, line-of-sight before attack start, tighter attack-start thresholds and a species-only land movement controller that reduces speed during sharp heading corrections.
- [x] Corrected canonical body atlas was confirmed by the developer in the Forge client.
- [x] Original model geometry, layer registration, renderer path and atlas bytes passed focused parity run #32 on source 22dbd3b8c2eb289fdf6d8b0ef4abc11446e5b3b8.
- [ ] Optional in-world recheck: land pursuit around corners, player circling, water transition, bite/grab/release and target carry.

Do not describe Lorrainosaurus as unported or an active P1 task. Reopen parked runtime checks only when requested or if a regression appears.

### Other source-integrated species

Use each species audit for the full test matrix. Major parked acceptance groups:
- Cryptoclidus — client model/glow bake, land/water/day/night AI, swimming, feeding/breeding, bite timing, embryo revival and Paleopedia.
- Arthropleura — dedicated server, multipart synchronization/persistence, segment rendering/culling, five variants, movement, rider control, damage forwarding and egg extension.
- Pachyrhinosaurus — server/client startup, headbutt, herd behavior, land/water movement, breeding/variant inheritance and egg lifecycle.
- Kimmeridgebrachypteraeschnidium — UP2 2.0.0 wall-attachment and single-entity baby-stage update is not implemented; see UP3_KIMMERIDGE_PORT_AUDIT.md.
- Other imported roster members — inspect individual audits before broad testing. Do not reopen accepted Ammonite or Tranquility without a reported regression.

## Previously accepted / closed reports

- Ichthyosaurus, Mosasaurus and Woolly Mammoth — developer-confirmed in-game acceptance.
- Brontoscorpio, Rhizodus and Thylacine — developer-confirmed in-game acceptance.
- Anurognathus — developer-confirmed in-game acceptance.
- Ammonite and Tranquility — developer confirmed working; closed unless a regression appears.
- Hesperornis egg functionality — developer-confirmed working. Preserve the known brief whole-body snap during sideways walking; do not spend more time on it unless reopened.

## Parked or excluded content

- Coelophysis — integrated but development paused.
- Austroraptor — paused.
- Bananogmius — excluded due incomplete donor implementation.
- Eryon — retired.
- Dimorphodon — deferred.
- Prognathodon — excluded; Mosasaurus fills its intended slot.
- Antarctopelta and Dire Wolf — removed.
- Plushies — globally prohibited in UP3, including donor-derived hooks and assets.

## Shared checks for a new exact-HEAD build

- [ ] Dedicated-server startup.
- [ ] Forge client startup without registry, Mixin, renderer or model-layer errors.
- [ ] Existing-world load and new-world creation.
- [ ] Save/reload tested entities and relevant block entities.
- [ ] Multiplayer check for synchronized state where applicable.
- [ ] Review latest.log and crash reports.
- [ ] Confirm the tested JAR is the exact asset from the reported Release, not an older file with the same display name.

Update this file when evidence changes. Put donor/source details in the species audit or historical migration log; do not restore superseded P0/P1 headings.
