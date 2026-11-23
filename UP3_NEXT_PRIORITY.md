# UP3 next priority — authoritative task order

**CURRENT CORRECTION — 2026-11-24:** Austroraptor remains an unresolved runtime defect. Build #133 passed compilation/package gates, but the user reports ordinary wandering is still faulty. The earlier MoveControl removal was not a demonstrated fix for no-target wandering; see the corrected explanation in `UP3_AUSTRORAPTOR_PORT_AUDIT.md`. Do not mark it complete or add more speculative yaw locks/clamps. Also, the Anurognathus finding applies only to the public pinned donor; the user's separate unpublished older file has not yet been inspected.


Last reconciled: 2026-11-23  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree in original-mods/Unusual-Prehistory-2-old-main/ (read-only)

This file contains the current requested order only. It supersedes all older priority lists and "next task" statements in historical documents.

## 1. Austroraptor ordinary-wander defect — unresolved; Build #133 passed compile/package only

The user reports that Austroraptor still does not wander correctly in game on Build #133. Do not mark this issue fixed from the successful source/build gates.

The previous diagnosis was overstated. Historical source at commit `c643f39` proves that the local `AustroraptorMoveControl.rotateBody()` branch behaved as follows:
- With a target, it faced the target directly.
- Without a target, it called `super.rotateBody()`, which derives yaw from the active navigation waypoint.
- The earlier `WANDER_DIRECTION_LOCKED` branch did freeze waypoint turning, but it had already been removed in `c643f39`.

Therefore removing the remaining local controller later was not a demonstrated fix for un-targeted wandering. It restores inherited donor structure and removes a target-yaw override, but cannot be credited with correcting the reported free-wander problem.

Static comparison currently shows the following source paths are substantially equivalent to the pinned UP2 2.0.0 donor after API/package mappings:
- `PrehistoricWanderGoal`: same 18/7/120 overload and random-position selection.
- `PrehistoricMoveControl`: same waypoint-based `wantedX/wantedZ` yaw calculation.
- `PrehistoricAmphibiousMob` and `SmoothAmphibiousNavigation`: same active navigation type and pathfinder construction.
- `ExtendedNavigator`: same smoothing/shortcut algorithm after navigation API mappings.
- Austroraptor goal registration and the target-side vanilla body-control adapter have been source-checked; runtime behavior is still not accepted.

Next diagnosis must compare actual donor/target in-world values on equivalent flat ground: active goal, navigation path node list/index, path replanning, `wantedX/wantedZ`, entity `yRot`, body yaw and head yaw. Capture the point where the paths diverge before editing. Do not add another heading lock, yaw clamp, path cache or species-specific MoveControl on speculation.

- Exact-HEAD Build #133 (run `45281824479`, source HEAD `fd22b720189b0dd22d19f1458f96136379aaa4f3`) passed the GitHub-hosted `windows-2022` source/resource gates, DataGen, Forge compilation, packaged-JAR checks and Release publication.
- The user reports the ordinary-wander defect remains on that build; runtime acceptance is **not passed**.
- Build #41's older runtime confirmation applies to a different custom-control revision and is not evidence for the current source.

## 2. Arthropleura — Build #79 passed; runtime acceptance pending

Arthropleura is source-integrated on `main`, including the multipart helper entity `arthropleura_part`. Manual source comparison and the strict CI parity gate confirm that the root entity, multipart entity, three models, animation file, both renderers, rider layer and `SaddlelessItemBasedSteering` match the pinned UP2 2.0.0 donor after only documented Forge 1.20.1/base-class compatibility normalization.

Exact-HEAD Build #79 passed on source HEAD `d543e1868092f81f7fac3d47840a8a0d431b3add` with GitHub-hosted `windows-2022`, Java 17. It passed pinned donor identity, the 17 locked Arthropleura resource restores and their unit tests, strict model/renderer/atlas/UV and multipart source-parity gate, DataGen/generated-resource validation, strict JSON/model/sound validation, exact ModelPart UV audit, Forge compilation, JAR structure/checksum checks, Actions artifact upload and private Release publication.

- Private test Release: [UP3 Forge 1.20.1 test build #79](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45079994139-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- Main JAR SHA-256: `74a6a4313183b9c43099a89ff3c9be1511efd6a38076c396aa9434c98756f49c`.
- All-in-one JAR SHA-256: `b1afe0c88481a0e264361e7067efd72af768c3d6f2dce9eec88a7e4957e3e2b1`.
- Multipart/model/resource audit: [MODEL_TEXTURE_PAIR_AUDIT.json](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/MODEL_TEXTURE_PAIR_AUDIT.json).
- Distribution checksums: [DISTRIBUTABLE_SHA256SUMS.txt](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt).

The port includes five 128x128 variants (royal, crimson, golden, scarab and trilobite), separate head/body/tail layers, multipart synchronization/rendering, the donor rider layer/helper, Spawn Egg, Forcipule Fossil, Brown Mushroom on a Stick, detritivore/tempt/carry tags, the donor sound set, original donor visual/audio assets and egg artwork, creative-tab entries and a revivable Paleopedia entry.

Donor boundary: the donor registers an **Arthropleura Spawn Egg** and **Forcipule Fossil**, not a laid-egg item/block, throwable egg, embryo or revival recipe. `arthropleura_eggs.png` is orphan artwork, not a donor egg lifecycle. The recipe-mapping tag unlocks the Paleopedia entry; it is not a donor Transmogrifier recipe. No donor natural-spawn registration or revival advancement is present.

**Explicit UP3 target exception requested by the user:** preserve the existing `forcipule_fossil` ID and add a target-only Transmogrifier recipe that produces `arthropleura_eggs`. The registered ground clutch uses the original orphaned donor egg artwork, the shared EggBlock timer (24,000 ticks normally / 12,000 accelerated), and a soil support whitelist including dirt-family blocks, podzol, grass, moss, mud and Mossy Dirt; stone is deliberately excluded. It is added to Paleozoic egg tags, a revival advancement, the creative tab and revivable Paleopedia entry. This is a documented gameplay extension, not donor parity.

**Runtime is not accepted yet.** The user still needs to test dedicated-server startup, Forge client/model-layer bake, the full multipart chain and save/reload lifecycle, five-variant rendering, animations/audio, natural AI/feeding, rider positioning and Brown Mushroom on a Stick boost/durability behavior. See `UP3_ARTHROPLEURA_PORT_AUDIT.md` and `UP3_RUNTIME_AUDIT_TASKS.md`.

After Arthropleura's runtime acceptance, the user's preferred next donor ports are **Pachyrhinosaurus**, then **Woolly Mammoth**, then **Ammonite**. Their source/content availability is recorded in UP3_LEGACY_ASSET_INTAKE.md. Anurognathus remains an asset-only legacy investigation until a separate archive containing its entity/model code is supplied. Cryptoclidus client/server runtime acceptance remains a separate open QA item; do not restart its port or mark it complete.



## 3. Remaining 21 unported UP2 2.0.0 species

Arthropleura is now source-integrated and is not counted in this remaining set. The 21 other donor-backed species, in the user's currently preferred order, are:

1. Pachyrhinosaurus
2. Woolly Mammoth
3. Ammonite
4. Brontoscorpio
5. Cameroceras
6. Concavenator
7. Cotylorhynchus
8. Gastric Brooding Frog
9. Giant Campanile
10. Henodus
11. Ichthyosaurus
12. King Lingcod
13. Leedsichthys
14. Lingcod
15. Prognathodon
16. Rhizodus
17. Shringasaurus
18. Spike-Toothed Salmon
19. Therizinosaurus
20. Thylacine
21. Tusoteuthis

The complete remaining set, including Arthropleura, is 22 species. It is derived from the active donor registry compared with the target registry, not from stale progress counters. `arthropleura_part` is a multipart helper entity and is part of the Arthropleura feature, not a separate species.

Dire Wolf is intentionally removed and must not be reintroduced. Grug is also intentionally removed from the target. They are not pending ports.

## 4. Legacy asset candidates — separate from the 21 donor-backed species

See UP3_LEGACY_ASSET_INTAKE.md for the source-tree audit of Anurognathus, Pachyrhinosaurus and Woolly Mammoth.

- Pachyrhinosaurus is promoted to the first new species port after the current Austroraptor/Arthropleura acceptance work.
- Woolly Mammoth follows it. Port the donor's distinct woolly_mammoth entity; do not reuse the unregistered legacy Mammoth.java stub.
- The pinned UP2 2.0.0 donor snapshot contains only 11 Anurognathus sound files and a Paleopedia icon, with no entity/model/animation/renderer Java source. The user has clarified that a different, unpublished older file exists and has not yet been attached here. The donor-only finding says nothing about that separate file. Inspect its actual contents when provided; do not invent a creature implementation from the public donor's loose assets.

The newly mentioned older asset archive was not present among the attachments available for this turn. The files attached here were image screenshots, not a ZIP/JAR/source bundle. Do not claim that missing archive contents have been added or processed.

## 5. Archaeology loot tables — last UP2 content task

Do this only after every remaining mob species has been ported and checked.

Current scope is limited to loot tables for existing archaeology content:
- Add the donor-backed new fossil item pool to the appropriate archaeology loot sources.
- Preserve the donor's actual rarity/weighting rules.
- Check all item IDs, loot conditions, tables and resource references.

Do not port/rebuild archaeology structures, brushable suspicious blocks, reveal-stage blocks or brush interaction. That broader system scope was superseded. Do not fabricate fossil IDs, rarity values or weights.

## 6. Average Prehistory

AP integration remains deferred until UP2 2.0.0 parity and stability are accepted. Do not start AP work or modify its read-only snapshot without an explicit developer instruction.

## Shared acceptance rules

- Work only on main. Keep original-mods read-only.
- Compare against the pinned UP2 2.0.0 donor, not class names or memory.
- Preserve behavior; isolate compatibility changes to the species unless a shared change is proven safe for all dependants.
- Do not invent fossils, eggs, drops, loot, recipes, sounds or spawn rules absent from the donor.
- Keep source parity, successful build, dedicated-server startup, client rendering and in-world behavior as separate gates.
- For each species, update the current status and runtime checklist. Keep historical details in UP3_MIGRATION_LOG.md without leaving contradictory priority instructions.
- All GitHub Actions must use GitHub-hosted windows-2022. Bash steps use shell: bash. Never use Ubuntu, Linux, WSL2, self-hosted or local runners.