# UP3 next priority — authoritative task order

Last reconciled: 2026-11-22  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree in original-mods/Unusual-Prehistory-2-old-main/ (read-only)

This file contains the current requested order only. It supersedes all older priority lists and "next task" statements in historical documents.

## 1. Finish Cryptoclidus

The Cryptoclidus source, Forge compile corrections, corrected body/glow atlas pair and build #19 JAR are verified on source commit `7496723cba28ee2d437b7bf59e49e0ac5be26518`. Build #21 (run `45033353207`) then passed the glow-layer wiring check and post-package byte-for-byte PNG checks on `6827c16822962bce65088b3d61bd817dc87d39ba` using GitHub-hosted `windows-2022`.

Verified by build #19, run `45030104648`, on GitHub-hosted `windows-2022`: the complete target `createBodyLayer()` matches both pinned model references; the model layer and both atlases are 128 x 128; the model has 38 cuboids and 140 non-degenerate UV faces; renderer body path, PNG hashes, model-layer registration, resource ownership and UV bounds passed. DataGen outputs, strict resources, broad UV audit, Java 17 Forge build, AP compatibility compile, JAR integrity/checksums and Release publication also passed. Run #21 adds mandatory proof that declared glow layers are wired into renderers and every manifest PNG is preserved inside the built JAR.

The DataGen Gradle daemon exited after logs confirmed all providers and HashCache completed. The workflow verified generated resources on disk and continued successfully.

**Remaining Cryptoclidus QA is runtime-only:** dedicated-server startup, Forge client startup/model bake, visible body/glow alignment, animations and the in-world interaction matrix remain unchecked. See `UP3_RUNTIME_AUDIT_TASKS.md`. A successful source/build gate does not establish in-game appearance.

The required Cryptoclidus source/build/resource gates are passed. Its client/server runtime checklist remains open. Austroraptor's exact-HEAD source/build/resource/package gates now also pass; complete its runtime checklist before treating the species as fully accepted.

## 2. Austroraptor (source integrated; yaw correction under runtime investigation)

The donor-backed Austroraptor port passed exact-HEAD build #27, and the later build #37 (run `45056554389`) also passed on GitHub-hosted `windows-2022`, Java 17, source HEAD `8e27df50e06c598cfd2b7afda679e81fbf05cb06`. The build #37 private test Release is [here](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45056554389-attempt-1). Its direct JAR asset was tested in game by the user, who confirmed that the first species-local yaw filter did not solve full-turn spins and left-right jitter during both wandering and pursuit.

The failed filter has been replaced in source commit `61a6fe1abd45b5467081d78a70a4c5d1cb311971` by look-ahead steering toward a point 1.25 blocks ahead along the current path. This aims to smooth yaw across path-node transitions while keeping the correction species-local. It is newer than build #37 and needs an exact-HEAD Windows build and another in-game test. Do not use the #37 JAR to validate the new controller.

Remaining work includes dedicated-server startup, client model-layer bake/rendering, and separate checks of ordinary wandering, stationary/sprinting-player chase, corner/obstacle handling, attack transitions, and legitimate U-turns. Do not mark runtime acceptance from CI evidence alone.

The port includes entity behavior/AI, attributes/dimensions/variant handling, the supporting throwable egg, spawn egg and fossil, recipe/unlock/tags, sounds/translations, creative-tab entries, model/animations/renderer/held-item layer and donor binary assets. The UV method and Austroraptor texture origins are documented in `UP3_UV_MAPPING_RULES.md` and the species audit.

Keep the pinned donor read-only. The donor fish-goal `findWater()` returns null while the animal is on land; preserve this behavior rather than inventing a new search algorithm unless the developer explicitly requests a behavior change.

## 3. Remaining 22 unported UP2 2.0.0 species

After Austroraptor, the remaining donor-backed species are:

1. Ammonite
2. Arthropleura
3. Brontoscorpio
4. Cameroceras
5. Concavenator
6. Cotylorhynchus
7. Gastric Brooding Frog
8. Giant Campanile
9. Henodus
10. Ichthyosaurus
11. King Lingcod
12. Leedsichthys
13. Lingcod
14. Pachyrhinosaurus
15. Prognathodon
16. Rhizodus
17. Shringasaurus
18. Spike-Toothed Salmon
19. Therizinosaurus
20. Thylacine
21. Tusoteuthis
22. Woolly Mammoth

This list comes from the active UP2 2.0.0 donor registry compared with the current target registry. It is not based on stale progress counters. arthropleura_part is a multipart helper entity and is part of the Arthropleura feature, not a separate species.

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