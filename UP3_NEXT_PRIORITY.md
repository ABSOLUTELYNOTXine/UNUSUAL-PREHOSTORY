# UP3 next priority — authoritative task order

Last reconciled: 2026-11-23  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree in original-mods/Unusual-Prehistory-2-old-main/ (read-only)

This file contains the current requested order only. It supersedes all older priority lists and "next task" statements in historical documents.

## 1. Austroraptor movement fix — runtime-confirmed

Exact-HEAD Build #41 (run `45066376570`) passed on GitHub-hosted `windows-2022`, Java 17, source HEAD `1410516431b7a6319f8223b2e6dd30693fd06717`. It passed the donor identity/assets, strict model/renderer/atlas/UV, DataGen/generated-resource, strict resource, Forge build, packaged JAR, checksum and private Release gates.

- Private test Release: [UP3 Forge 1.20.1 test build #41](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45066376570-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45066376570-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- SHA-256: `b688703807de1475ae5cda7337cc9b2e0699079879a9a55a64153a6622ca029e`.

The user tested Build #41 in game and confirmed that ordinary wandering now works without in-place spinning and player pursuit remains smooth. This accepts the reported movement/rotation issue. Dedicated-server startup, client model bake/rendering, animation and the rest of the Austroraptor behavior matrix remain separate open QA gates in `UP3_RUNTIME_AUDIT_TASKS.md`.

## 2. Arthropleura — source-integrated; exact build and runtime acceptance pending

The Arthropleura source integration is now present on `main` and has been compared against the pinned, read-only UP2 2.0.0 donor. It includes `arthropleura_part`, all five variants, the three separate head/body/tail model layers, the rider layer and the donor steering helper. Species-specific compatibility hooks compensate for documented differences in the target `PrehistoricMob` base without modifying shared controllers.

The content closure includes the donor Spawn Egg, Forcipule Fossil, Brown Mushroom on a Stick, detritivore/tempt/carry tags, donor sounds, all five 128x128 variant atlases, fossil/control item icons, Paleopedia icon/render, sound resources and the Paleopedia entry. The donor also contains `arthropleura_eggs.png` item/block textures, but no registered egg item/block or egg lifecycle. Do not create a laid egg, embryo, throwable egg or revival recipe. Forcipule's recipe-mapping tag is a Paleopedia mapping, not a Transmogrifier recipe.

Manual source parity passed for the root entity, multipart entity, all three models, animation file, both renderers, rider layer and `SaddlelessItemBasedSteering` after exact Forge 1.20.1 compatibility normalization. The strict automated gate and exact-HEAD Windows build still need to pass. Do not mark Arthropleura runtime-accepted before client/server and in-world checks. See `UP3_ARTHROPLEURA_PORT_AUDIT.md` and `UP3_RUNTIME_AUDIT_TASKS.md`.

After Arthropleura passes its exact-HEAD build/resource gate and required runtime acceptance, Brontoscorpio is next. Cryptoclidus remains source-integrated with its required source/build/resource gates passed, but its client/server runtime acceptance is still open. Keep that backlog in `UP3_RUNTIME_AUDIT_TASKS.md`; do not restart the Cryptoclidus port or silently mark its runtime QA complete.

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