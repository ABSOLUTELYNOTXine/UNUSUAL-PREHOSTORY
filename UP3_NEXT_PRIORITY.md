**FEATURE-BRANCH STATUS OVERRIDE — 2026-12-06:** On `port/tyrannosaurus-ap`, Build #166 at commit `fea25f47c93043781fbb68aceee8d77712b2627e` passed CI and was tested in-game by the developer, who confirmed the current change set works. Dromaeosaurus (yellow-only), Tyrannosaurus, Triceratops and the supplied Footprint Fossil icon/links are accepted. Do not follow older main-branch queue entries below as pending work for this feature branch, and do not repeat these tests unless a regression is reported. The acceptance record is in `AI_START_HERE.md` and `UP3_RUNTIME_AUDIT_TASKS.md`. No next port is started automatically; follow the developer's next explicit task.

**CURRENT DEVELOPER OVERRIDE — 2026-12-05:** The active request is Tyrannosaurus from the pinned AP snapshot, ahead of the older Animation Lab → Triceratops order. The scoped port is on `port/tyrannosaurus-ap`, draft PR #4. This does not authorize any other AP species or systems; Triceratops remains separately authorized after Rex.

# UP3 current work order

Last reconciled: 2026-12-03  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Latest verified checkpoint

Build #393 passed on GitHub-hosted windows-2022 / Java 17 at exact source commit feddaafe3403f49c70841e8a5adc15108723164c. It validates the Cotylorhynchus/Henodus donor-acquisition correction. DataGen, strict JSON/model/sound reference checks, UV validation, Forge compilation, distributable JAR/checksum verification, Actions artifact upload and private Release publication all passed.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47146488386
- Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-47146488386-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47146488386-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47146488386-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- SHA-256 manifest: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47146488386-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt
- Main JAR SHA-256: `2f009bae1f0ef7c3bd2b0b922c3417c004ddb49466231d387c3fcbe708cb4656`
- All-in-one JAR SHA-256: `08e73095d7bdf6ff1dae05de4bb1990ef5fe5782709b2a0b0e892816d28b5795`

Build #393 validates source/resources/package at its tested commit. Client model bake, dedicated-server startup and in-game acceptance remain separate.

## Scoped immediate port exception

**Velociraptor** is the developer-authorized one-species exception from UP1 `main-final` commit `c49f49a5075fa66bb58668344c2c46e25ec68238`. It takes priority for the current requested port only. Its source provenance, no-GeckoLib conversion, acquisition path and runtime checks are tracked in `UP3_VELOCIRAPTOR_PORT_AUDIT.md`. After this scoped port is built and checked, resume the separate AP Animation Lab / Triceratops work. This does not authorize additional UP1 content.

## Current work order

1. **Standalone animation preview project.** Prepare a separate Forge 1.20.1 debug repository for the Triceratops and Tyrannosaurus donor models. Requirements: docs/UP3_ANIMATION_LAB_SPEC.md. Preview every authored clip and let the developer decide its intended use. Do not put debug viewer code in UP3 main.
2. **Triceratops port.** First authorized new AP species. Use only AP commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda. Preserve all 16 definitions and use the Animation Lab to decide how they should be wired.
3. **Tyrannosaurus port.** Second authorized new AP species. Use the same pinned AP commit. Preserve all 24 definitions, including HOLD and SHAKE clips not currently referenced by the active model.
4. **Cotylorhynchus and Henodus runtime acceptance.** Their donor-acquisition correction passed Build #393. Finish client/server/in-world checks without reintroducing plushies.

## Animation policy

There are 40 authored definitions total: 16 Triceratops and 24 Tyrannosaurus. Model call counts are wiring facts, not usefulness/deletion scores.

- Triceratops: 4 definitions currently referenced by the active model; 12 more are in donor animation classes and await inspection.
- Tyrannosaurus: 20 definitions currently referenced by the active model; 4 more are present and await inspection.
- Do not create gameplay triggers just because a clip name sounds like a behavior.
- The developer decides intended roles after seeing the animations in the lab.
- Full inventory: UP3_TRICERATOPS_TYRANNOSAURUS_ANIMATION_AUDIT.md.
- Viewer requirements: docs/UP3_ANIMATION_LAB_SPEC.md.

## Current roster and count

The UP2 2.0.0 migration denominator is 34 actual species. Live main contains 24/34 direct integrations (70.6%). Mosasaurus is the separately approved AP replacement for excluded Prognathodon, so 25/34 content slots are represented. Overall UP3 migration integrations also include Anurognathus, Coelophysis and Mosasaurus outside the 34-species denominator.

Direct integrations: Ammonite, Ampyx, Aquilolamna, Arthropleura, Brontoscorpio, Cameroceras, Concavenator, Cotylorhynchus, Cryptoclidus, Giant Campanile, Henodus, Hesperornis, Hynerpeton, Ichthyosaurus, Leedsichthys, Lorrainosaurus, Nihohae, Pachyrhinosaurus, Rhizodus, Saltopus, Setapedites, Therizinosaurus, Thylacine and Woolly Mammoth.

Remaining inventory: Gastric Brooding Frog, King Lingcod, Lingcod, Shringasaurus, Spike-Toothed Salmon and Tusoteuthis. These are not automatically approved or prioritized ahead of the named AP sequence.

## Status and exclusions

- Cotylorhynchus and Henodus: source-integrated; donor-acquisition correction passed Build #393; runtime acceptance pending.
- Lorrainosaurus: already source-integrated. Land-pursuit changes are committed. Original atlas/model/renderer parity passed run #32 on the Build #383 source HEAD. Old Lorrainosaurus P1 notes are parked QA, not a new port.
- Ichthyosaurus, Mosasaurus and Woolly Mammoth: developer-confirmed in-game accepted.
- Brontoscorpio, Rhizodus and Thylacine: developer-confirmed in-game accepted.
- Anurognathus: developer-confirmed in-game accepted.
- Hesperornis: accepted with the known brief sideways-walking snap; do not reopen without a request.
- Ammonite and Tranquility: closed and accepted; do not reopen without a regression.
- Coelophysis: integrated but paused.
- Austroraptor: paused.
- Bananogmius: excluded.
- Eryon: retired.
- Dimorphodon: deferred.
- Kimmeridgebrachypteraeschnidium: far-future reserve.
- Prognathodon: excluded; Mosasaurus occupies its slot.
- Antarctopelta and Dire Wolf: removed.
- Plushie content: globally prohibited in UP3.

## Source and build rules

- Normal donor for new UP2 creature ports: old-future-stuff commit dee4e3a02a5ef460f213090be8ae4e10f58b3f1e.
- Only additional AP species authorized: Triceratops then Tyrannosaurus at commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda.
- Historical old-main is not a donor for new work.
- Keep original-mods read-only.
- GitHub Actions: GitHub-hosted windows-2022, Java 17 only.
- Preserve IDs, behavior and assets. No invented mechanics/content or unrelated refactors.
- Keep source comparison, CI, JAR checks, server smoke, client/model bake and in-game acceptance separate.
- Update AI_START_HERE.md and relevant audit/status docs when evidence changes.
