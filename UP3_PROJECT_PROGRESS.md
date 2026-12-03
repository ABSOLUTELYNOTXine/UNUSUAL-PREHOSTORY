# UP3 project progress

Last reconciled: 2026-12-03  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Current count

The UP2 2.0.0 migration denominator is 34 actual mob species: 36 new active entity registrations compared with UP2 1.4.3, excluding multipart helper arthropleura_part and supporting egg entity austroraptor_egg.

| Measure | Count | Meaning |
|---|---:|---|
| Directly integrated from the 34-species set | **24 / 34 (70.6%)** | Active entity registration plus connected entity/model/renderer implementation |
| Content slots represented including Mosasaurus replacement | **25 / 34 (73.5%)** | Mosasaurus replaces excluded Prognathodon but is sourced from AP |
| Not yet ported | **6** | Remaining candidates not currently integrated |
| Removed/paused/excluded from original set | **3** | Antarctopelta, Dire Wolf and Austroraptor |
| Prognathodon | **1 replacement** | Excluded; Mosasaurus fills its former content slot |

## 24 integrated species

Ammonite, Ampyx, Aquilolamna, Arthropleura, Brontoscorpio, Cameroceras, Concavenator, Cotylorhynchus, Cryptoclidus, Giant Campanile, Henodus, Hesperornis, Hynerpeton, Ichthyosaurus, Leedsichthys, Lorrainosaurus, Nihohae, Pachyrhinosaurus, Rhizodus, Saltopus, Setapedites, Therizinosaurus, Thylacine and Woolly Mammoth.

## 6 remaining species in the inventory

Gastric Brooding Frog, King Lingcod, Lingcod, Shringasaurus, Spike-Toothed Salmon and Tusoteuthis. These are inventory statuses, not automatic approvals.

## Additional integrations outside the 34

- Anurognathus — separate historical old-future-stuff port; user accepted in-game.
- Coelophysis — historical integration; development paused.
- Mosasaurus — scoped AP replacement for Prognathodon; user accepted in-game.

Overall UP3 migration roster: 27 integrated species when counting the 24 direct members plus these three additional integrations. This excludes mobs already present in the UP2 1.4.3 Forge base.

## Runtime status

Developer-confirmed in-game acceptance: Ichthyosaurus, Mosasaurus, Woolly Mammoth, Brontoscorpio, Rhizodus, Thylacine and Anurognathus. Ammonite and Tranquility were also reported working and are closed. Hesperornis is accepted with the known brief whole-body snap during sideways walking; do not reopen unless asked.

Cotylorhynchus and Henodus are source-integrated. Their core source passed Build #377, and post-removal source passed Build #383. Client/server/in-world acceptance remains pending.

## Latest verified build — Build #383

Build #383 (Actions run 47112902690) completed successfully on GitHub-hosted windows-2022 / Java 17 using tested source commit 22dbd3b8c2eb289fdf6d8b0ef4abc11446e5b3b8. It is the first successful full build after global plushie removal.

Passed: pinned-source checks, DataGen/generated resources, strict JSON/model/sound references, UV audit, Forge compilation, distributable JAR/checksum verification, artifact upload and private Release publication.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47112902690
- Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-47112902690-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47112902690-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47112902690-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- SHA-256 manifest: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47112902690-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt

Lorrainosaurus original model/renderer/atlas parity passed run #32 (47112902525) on the same tested source commit. That was a focused atlas parity workflow, not a gameplay test.

Build #383 validates source and packaging only, not dedicated-server startup, client model bake or in-game behavior.

## Parked, excluded and deferred projects

| Species | State | Reason / boundary |
|---|---|---|
| Coelophysis | Integrated but paused | Do not resume until explicitly requested |
| Austroraptor | Paused; not integrated | Persistent 360-degree wandering/turning problem |
| Bananogmius | Excluded | No complete usable donor implementation |
| Eryon | Retired | Explicit developer decision |
| Dimorphodon | Deferred | Resume only when its existing working 1.20.1 source is supplied |
| Kimmeridgebrachypteraeschnidium | Far-future reserve | Not in near-term queue |

## Counting and verification rules

- Count one species once regardless of variants, model layers or helper entities.
- Do not count multipart helpers, thrown eggs, projectiles, Spawn Eggs, fossils, embryos or egg/roe blocks as species.
- Mosasaurus is an AP-sourced replacement for Prognathodon, not a direct member of the UP2 2.0.0 34-species set.
- Source integration, CI, package checks, client model bake, dedicated-server startup and in-world acceptance are separate evidence states.
- Normal new creature ports use only old-future-stuff at dee4e3a02a5ef460f213090be8ae4e10f58b3f1e.
- The AP exception is limited to Triceratops then Tyrannosaurus at 34c67daacb9e93ccbd1aaceec12a53b13e608fda.
- Plushie content is prohibited everywhere in UP3.
- GitHub Actions use GitHub-hosted windows-2022 / Java 17 only.
