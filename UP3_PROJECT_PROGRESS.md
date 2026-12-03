# UP3 project progress

Last reconciled: 2026-12-03  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Current count

The migration denominator is **34 actual mob species**: the 36 new active entity registrations in UP2 2.0.0 compared with UP2 1.4.3, excluding the multipart helper `arthropleura_part` and supporting egg entity `austroraptor_egg`.

| Measure | Count | Meaning |
|---|---:|---|
| Directly integrated from the 34-species set | **24 / 34 (70.6%)** | Active entity registration plus connected entity/model/renderer implementation |
| Content slots represented including Mosasaurus replacement | **25 / 34 (73.5%)** | Mosasaurus replaces excluded Prognathodon but is sourced from AP, not the 34-species donor set |
| Not yet ported | **6** | Remaining candidates not currently integrated |
| Removed/paused/excluded from original set | **3** | Antarctopelta, Dire Wolf and Austroraptor |
| Prognathodon | **1 replacement** | Explicitly excluded; Mosasaurus fills its former content slot |

### The 24 integrated species from the 34

1. Ammonite
2. Ampyx
3. Aquilolamna
4. Arthropleura
5. Brontoscorpio
6. Cameroceras
7. Concavenator
8. Cotylorhynchus
9. Cryptoclidus
10. Giant Campanile
11. Henodus
12. Hesperornis
13. Hynerpeton
14. Ichthyosaurus
15. Leedsichthys
16. Lorrainosaurus
17. Nihohae
18. Pachyrhinosaurus
19. Rhizodus
20. Saltopus
21. Setapedites
22. Therizinosaurus
23. Thylacine
24. Woolly Mammoth

### The 6 not yet ported from the 34

- Gastric Brooding Frog
- King Lingcod
- Lingcod
- Shringasaurus
- Spike-Toothed Salmon
- Tusoteuthis

These are inventory statuses, not an automatic approval to port all eight. Each candidate still needs a complete donor audit in the pinned `old-future-stuff` archive before selection.

### Removed, paused or replaced within the original 34

- **Antarctopelta** — removed from the active target at the developer's request.
- **Dire Wolf** — intentionally removed from the active target.
- **Austroraptor** — paused after persistent 360-degree turning/wandering problems; not counted as integrated.
- **Prognathodon** — explicitly excluded by the developer; **Mosasaurus** is the already-integrated AP replacement for its slot.

### Three integrations outside the 34-species denominator

These are included in the overall UP3 source-integration roster but are not members of the 34 newly registered UP2 2.0.0 species:

- **Anurognathus** — separate historical `old-future-stuff` source port; in-world behavior accepted by the developer.
- **Coelophysis** — historical source integration; currently paused. Its combat extension's chase/stop/tail-whip sequence was accepted, but development remains paused.
- **Mosasaurus** — scoped AP exception replacing Prognathodon; in-world behavior accepted by the developer.

Therefore, the overall UP3 port-integration roster currently contains **27 species**: 24 direct members of the 34 plus these three outside-denominator integrations. This does not count the many mobs already present in the original UP2 1.4.3 Forge base.

## Roster/runtime status notes

The developer has confirmed the following in-game: Ichthyosaurus, Mosasaurus, Woolly Mammoth, Brontoscorpio, Rhizodus, Thylacine and Anurognathus. The rest of the existing UP3 content is considered operational based on the developer's reports, with the known Hesperornis sideways-walking body snap retained as a minor accepted limitation.

Cotylorhynchus and Henodus are source-integrated, bringing the direct migration count to 24/34. Their core ports passed exact-HEAD Build #377 (run `47103181979`, tested source `7f094ede852bfdd101a17589ab2aa4f31d894aa7`). The later Cotylorhynchus Plushie/Kit experiment was explicitly rejected and completely removed from `main`; no plushie content is permitted anywhere in UP3. Build #381 (run `47108746024`) was cancelled during DataGen. Build #382 (run `47109571013`) failed strict resource validation on a missing particle texture referenced only by the now-deleted plushie model. Neither produced an artifact. Build #377 remains the latest successful CI build for the Cotylorhynchus/Henodus core ports; post-removal CI and in-game acceptance remain separate gates.

## Latest validated build

**Build #377** (GitHub Actions run `47103181979`) completed successfully on GitHub-hosted `windows-2022` / Java 17 at tested source commit `7f094ede852bfdd101a17589ab2aa4f31d894aa7`, validating the Cotylorhynchus and Henodus core ports. It remains the latest successful build for these two species. The later Plushie/Kit experiment was rejected and fully removed. Build #380 (run `47107372732`) failed at compileJava on the optional `PlushableMob` Forge API mismatch; Build #381 (run `47108746024`) was cancelled during DataGen; Build #382 (run `47109571013`) reached strict resource validation and failed on the missing particle texture from the subsequently removed plushie model. No JAR/Release was produced by #380, #381 or #382. A fresh post-removal exact-HEAD build has not yet been run.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46478942945
- Test Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46478942945-attempt-1
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- Standard JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- SHA-256 manifest: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt

Build #311 remains the earlier verified baseline for the accepted Ichthyosaurus, Mosasaurus and Woolly Mammoth integrations. Build #360 validates the earlier Therizinosaurus, Leedsichthys and Concavenator corrections. Build #377 validates the Cotylorhynchus and Henodus core ports and remains their latest successful CI/JAR baseline. Builds #380–#382 did not produce a usable artifact; the plushie experiment responsible for the last resource failure has been removed.

## Other paused, excluded and deferred projects

| Species | State | Reason / boundary |
|---|---|---|
| Coelophysis | Integrated but paused | Do not resume until explicitly requested; keep its existing accepted sequence and current assets |
| Austroraptor | Paused; not integrated | Persistent 360-degree wandering/turning issue |
| Bananogmius | Excluded | No complete usable donor implementation |
| Eryon | Retired | Explicit developer decision |
| Dimorphodon | Deferred | Resume only when the existing working 1.20.1 source is supplied |
| Kimmeridgebrachypteraeschnidium | Far-future reserve | Do not schedule in the near-term port queue |

## Counting and verification rules

- Count one species once regardless of variants, model layers or helper entities.
- Do not count `arthropleura_part`, thrown eggs, projectiles, Spawn Eggs, fossils, embryos or egg/roe blocks as species.
- Mosasaurus is not a direct port from the 34-species UP2 set. It is an AP-sourced replacement for Prognathodon; report both the direct 24/34 count and the roster-slot replacement count.
- Source integration, successful CI, client model bake, dedicated-server startup and in-world acceptance are separate evidence states.
- New creature ports must use only the pinned, read-only `old-future-stuff` archive at `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`. Historical `old-main` imports remain as-is; do not use it as a donor for new ports.
- Plushie content is prohibited everywhere in UP3; do not add or restore plushie items, blocks, kits, hooks, renderers, registrations or assets.
- GitHub Actions must use GitHub-hosted `windows-2022` / Java 17 only.
