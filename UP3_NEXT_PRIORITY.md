# UP3 next priority — authoritative task order

Last reconciled: 2026-11-23  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree in original-mods/Unusual-Prehistory-2-old-main/ (read-only)

This file contains the current requested order only. It supersedes all older priority lists and "next task" statements in historical documents.

## 1. Austroraptor movement AI re-audit — source correction committed; runtime confirmation pending

Exact-HEAD Build #41 (run `45066376570`) passed on GitHub-hosted `windows-2022`, Java 17, source HEAD `1410516431b7a6319f8223b2e6dd30693fd06717`. It passed the donor identity/assets, strict model/renderer/atlas/UV, DataGen/generated-resource, strict resource, Forge build, packaged JAR, checksum and private Release gates.

- Private test Release: [UP3 Forge 1.20.1 test build #41](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45066376570-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45066376570-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- SHA-256: `b688703807de1475ae5cda7337cc9b2e0699079879a9a55a64153a6622ca029e`.

Build #41 was tested in game with a 30-degree turn limit and fixed the earlier ordinary-wander spin while preserving smooth pursuit. A later donor comparison established that UP2's inherited ordinary-wander limit is 90 degrees, but that target-only 90-degree change was not runtime-tested. The user has clarified that the renewed 360-degree turning occurs only during ordinary wandering; target pursuit remains smooth. The current source restores 30 degrees for ordinary path following and deliberately leaves the working pursuit branch unchanged. This is an intentional UP3 stability exception to the donor's 90-degree default. A fresh exact-HEAD build and ordinary-wandering-only confirmation are pending. Dedicated-server startup, client model bake/rendering, animation and the rest of the Austroraptor behavior matrix remain separate open QA gates.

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

After Arthropleura's runtime acceptance, **Ammonite** is the next planned donor species. Cryptoclidus client/server runtime acceptance remains a separate open QA item; do not restart its port or mark it complete.



## 3. Remaining 21 unported UP2 2.0.0 species

Arthropleura is now source-integrated and is not counted in this remaining set. The 21 other donor-backed species, in order, are:

1. Ammonite
2. Brontoscorpio
3. Cameroceras
4. Concavenator
5. Cotylorhynchus
6. Gastric Brooding Frog
7. Giant Campanile
8. Henodus
9. Ichthyosaurus
10. King Lingcod
11. Leedsichthys
12. Lingcod
13. Pachyrhinosaurus
14. Prognathodon
15. Rhizodus
16. Shringasaurus
17. Spike-Toothed Salmon
18. Therizinosaurus
19. Thylacine
20. Tusoteuthis
21. Woolly Mammoth

The complete remaining set, including Arthropleura, is 22 species. It is derived from the active donor registry compared with the target registry, not from stale progress counters. `arthropleura_part` is a multipart helper entity and is part of the Arthropleura feature, not a separate species.

Dire Wolf is intentionally removed and must not be reintroduced. Grug is also intentionally removed from the target. They are not pending ports.

## 4. Archaeology loot tables — last UP2 content task

Do this only after every remaining mob species has been ported and checked.

Current scope is limited to loot tables for existing archaeology content:
- Add the donor-backed new fossil item pool to the appropriate archaeology loot sources.
- Preserve the donor's actual rarity/weighting rules.
- Check all item IDs, loot conditions, tables and resource references.

Do not port/rebuild archaeology structures, brushable suspicious blocks, reveal-stage blocks or brush interaction. That broader system scope was superseded. Do not fabricate fossil IDs, rarity values or weights.

## 5. Average Prehistory

AP integration remains deferred until UP2 2.0.0 parity and stability are accepted. Do not start AP work or modify its read-only snapshot without an explicit developer instruction.

## Shared acceptance rules

- Work only on main. Keep original-mods read-only.
- Compare against the pinned UP2 2.0.0 donor, not class names or memory.
- Preserve behavior; isolate compatibility changes to the species unless a shared change is proven safe for all dependants.
- Do not invent fossils, eggs, drops, loot, recipes, sounds or spawn rules absent from the donor.
- Keep source parity, successful build, dedicated-server startup, client rendering and in-world behavior as separate gates.
- For each species, update the current status and runtime checklist. Keep historical details in UP3_MIGRATION_LOG.md without leaving contradictory priority instructions.
- All GitHub Actions must use GitHub-hosted windows-2022. Bash steps use shell: bash. Never use Ubuntu, Linux, WSL2, self-hosted or local runners.