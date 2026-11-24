**CURRENT CORRECTION — 2026-11-24:** Austroraptor was dropped and completely removed from active UP3 at the user's request; it is not a pending runtime fix. Anurognathus has been ported from the historical `old-future-stuff` archive as a separate legacy species. Its exact-HEAD build and in-world checks are the immediate acceptance task. The pinned UP2 2.0.0 `old-main` donor lock remains unchanged and read-only.

Last reconciled: 2026-11-24  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree in original-mods/Unusual-Prehistory-2-old-main/ (read-only)

This file contains the current requested order only. It supersedes all older priority lists and "next task" statements in historical documents.

## 1. Anurognathus — historical port integrated; exact-HEAD build and runtime acceptance pending

Anurognathus is adapted from `original-mods/Unusual-Prehistory-2-old-future-stuff`, a separate archived source tree. Do not confuse it with the pinned `old-main` donor, where the full species source is absent. The old-future entity, flight AI, model, animation definitions and renderer were inspected directly.

- Land movement and wandering, random flight initiation, collision-aware air wandering, landing search and water/bubble takeoff are integrated using the UP3 Forge flight base.
- Panic response activates flight and chooses an escape direction away from a nearby attacker. There is no target acquisition or chase goal.
- Daytime rest and insectivore temptation/feeding are wired to existing UP3 systems; poison immunity is preserved.
- All five archived skins use the standard UP3 data-pack variant registry and NBT inheritance. Emissive eyes use the separate archived glow texture.
- Short Wing Fossil, Anurognathus egg, Transmogrifier recipe, recipe-mapping tag, egg/spawn-egg models and the three archived advancements are ported.
- YAWN has a randomized 2,000–4,000 tick interval (100–200 seconds at 20 TPS) and only runs while grounded, in daytime and calm. A close successful hit can trigger a short 1 HP defensive bite with HISS, then the existing panic response flees.
- The archived donor contains no working hive-entry goal, taming system or melee hunting AI; the defensive response and rare YAWN are explicit target additions. Do not expand them into hunting, pursuit or hive behavior without a separate request.

Next: exact-HEAD Windows build, DataGen, model/atlas/resource/JAR gates, then dedicated-server/client startup and in-world tests. Do not mark runtime-accepted from compilation alone.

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

After Anurognathus acceptance and Arthropleura runtime acceptance, the user's preferred next donor ports remain **Pachyrhinosaurus**, then **Woolly Mammoth**, then **Ammonite**. Their source/content availability is recorded in UP3_LEGACY_ASSET_INTAKE.md. Cryptoclidus client/server runtime acceptance remains a separate open QA item; do not restart its port or mark it complete.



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

- Pachyrhinosaurus is promoted to the first new pinned-donor species port after the current Anurognathus and Arthropleura acceptance work.
- Woolly Mammoth follows it. Port the donor's distinct woolly_mammoth entity; do not reuse the unregistered legacy Mammoth.java stub.
- Anurognathus is no longer an asset-only candidate: its entity/model/animation/renderer source was found in the historical old-future archive and is now integrated. The pinned old-main donor remains a separate, unchanged source snapshot.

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