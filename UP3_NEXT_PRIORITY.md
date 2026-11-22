# UP3 next priority — authoritative task order

Last reconciled: 2026-11-22  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree in original-mods/Unusual-Prehistory-2-old-main/ (read-only)

This file contains the current requested order only. It supersedes all older priority lists and "next task" statements in historical documents.

## 1. Finish Cryptoclidus

The species source and content package are already integrated. Do not restart the port or add another parallel implementation.

Immediate work:
- Fix the five compiler diagnostics from test-build run 45015849915.
- SmoothAnimationState belongs to the target package com.barlinc.unusual_prehistory.utils.
- Use the Forge 1.20.1 pathfinding type BlockPathTypes, not donor PathType.
- UP2ColorUtils does not exist in the target; replace the glow-layer color call with the correct existing target-side equivalent.
- Reinspect the full Cryptoclidus source for any additional 1.21.1-only assumptions, including attribute/API mappings, before rerunning CI.
- Run the exact-current-HEAD downloadable test build, generated-resource checks, strict resource validation, UV/model audit, AP compatibility compilation, JAR inspection and checksum generation.
- Confirm the build uses GitHub-hosted windows-2022 only.
- Then separately test dedicated-server startup, client launch/model bake and every item in UP3_RUNTIME_AUDIT_TASKS.md.

Run 45015849915 failed at compileJava on source HEAD a67862b95a836c582b90e527d05491e246b7eaff. No fresh JAR was published. The failure is not a passed build, and no runtime test has been accepted.

## 2. Austroraptor

Start only after Cryptoclidus passes its required source/build/resource gates. Port the complete donor-backed feature, not merely the entity class:
- Entity behavior, AI, target filters, attributes, dimensions, breeding/variants and spawn behavior.
- Required supporting/helper entity, including austroraptor_egg, as a dependency of the species rather than a separate species count.
- Every donor-backed egg, item, fossil, recipe, tag, advancement, loot/drop, sound, translation, Paleopedia and creative-tab link.
- Model, animations, renderer, texture, layer registration and client assets.
- Record every donor-absent feature explicitly. Do not invent one.

Read the complete donor entity, dependencies and resource closure first. Keep all 1.20.1 Forge adaptations explicit.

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