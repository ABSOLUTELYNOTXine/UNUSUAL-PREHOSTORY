**CURRENT CORRECTION — 2026-11-24:** Anurognathus is integrated from the separate historical `old-future-stuff` archive, not from the pinned `old-main` donor. Build #145 passed on exact source HEAD `f6df2be0063b9e021078c23270bdcf2bf6e29be8`; the user confirmed the final in-world behavior works correctly after the nighttime-only YAWN fix. Austroraptor, Dire Wolf and Grug remain intentionally removed. The pinned UP2 2.0.0 donor lock is unchanged.

Last reconciled: 2026-11-25  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree in `original-mods/Unusual-Prehistory-2-old-main/` (read-only)

This file is the sole current task order. Historical next-task statements in the migration journal do not override it.

## Current requested work — 2026-11-24

The shared egg lifecycle now calls Forge finalization before insertion, then applies an `EggHatchable` fallback when Arthropleura still has no pending/current segments. Its ordinary donor-equivalent `finalizeSpawn` remains intact; `onAddedToWorld` creates the multipart chain after root insertion. Exact-HEAD Build #158 passed all CI/source/resource/Forge/JAR checks. In-game hatching and runtime acceptance remain pending.

Pachyrhinosaurus is source-integrated from the pinned `old-main` donor and passed exact-HEAD Build #158, including model/renderer/atlas/UV, DataGen, strict resource, Forge compile and JAR gates. All in-game behavior checks remain pending; see `UP3_PACHYRHINOSAURUS_PORT_AUDIT.md`.

## Recently accepted — Anurognathus

The historical source integration, Build #145 source/resource/Forge/JAR gates and user-confirmed in-world behavior are complete. The user confirmation is dated 2026-11-24. Dedicated-server startup is not separately recorded and remains part of the shared server smoke checks. Do not return Anurognathus to the active port queue without a regression.

## 1. Arthropleura — runtime acceptance

Arthropleura is source-integrated, including the donor multipart root/segment behavior, models, renderer, rider layer and steering helper. Build #79 and later full-repository builds passed the relevant source/resource/package gates. Full runtime acceptance remains open.

Required tests cover dedicated-server startup, multipart chain creation/linkage and synchronization, save/chunk reload and cleanup, five-variant rendering, model-layer bake, segment frustum behavior, animations/audio, wandering/panic/feeding, rider mounting/steering/boost/durability, passenger pose, dynamic segment spacing/turning and collision/damage forwarding. The user-requested ground egg workflow is a target-only extension and must be tested separately from donor parity.

See `UP3_ARTHROPLEURA_PORT_AUDIT.md` and the Arthropleura section in `UP3_RUNTIME_AUDIT_TASKS.md`.

## 2. Kimmeridgebrachypteraeschnidium — upgrade existing behavior to UP2 2.0.0

This is an existing UP3 species modernization task, separate from the 34-new-species migration denominator. The current target retains the older flying adult and a separate nymph entity. The pinned 2.0.0 donor uses `PrehistoricWallAttachingFlyingMob`: adult Kimmeridge can land on sturdy vertical walls, align its renderer to the attachment face, stay attached, then detach and resume flight. The baby/nymph stage is the same Kimmeridge entity with `isBaby()`, land/water movement and a dedicated baby model/texture; the donor does not register a separate nymph entity type.

The port must include the wall-attachment base/state/goal/renderer integration, adult flight/landing behavior, baby movement/avoidance/water-seeking/growth lifecycle, animation state changes and Forge 1.20.1 adaptations. The current target has no wall-attaching base class, and its shared flying base differs from the 2.0.0 base; keep compatibility work species-local unless every shared flying-mob dependent has been audited.

Do not simply delete the old `kimmeridgebrachypteraeschnidium_nymph` registry ID or orphan old-world entities. Define and test a legacy conversion/compatibility path before removing the standalone target entity. Full comparison and acceptance scope: `UP3_KIMMERIDGE_PORT_AUDIT.md`.

## 3. New pinned-donor species queue

After Arthropleura runtime acceptance and the Kimmeridge 2.0.0 behavior update, continue the user preferred new-species order. Pachyrhinosaurus has already been source-integrated and passed exact-HEAD Build #158; its runtime checklist remains separate.

1. Woolly Mammoth
2. Ammonite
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
14. Prognathodon
15. Rhizodus
16. Shringasaurus
17. Spike-Toothed Salmon
18. Therizinosaurus
19. Thylacine
20. Tusoteuthis

These are the 20 not-yet-ported species from the pinned donor: 34 actual species total, minus 12 source-integrated species and two intentionally removed species (Austroraptor and Dire Wolf). Anurognathus is a separate historical-archive port; `arthropleura_part` is a helper entity, not a species.

### Candidate notes

- **Pachyrhinosaurus (source-integrated):** pinned-donor entity/model/renderer/animation and resources are integrated; exact-HEAD Build #158 passed. Its in-game runtime acceptance remains open. Preserved behavior includes headbutt, herd wandering, baby panic/follow-parent, herbivore temptation, swimming, breeding and variant inheritance.
- **Woolly Mammoth:** use the donor distinct `WoollyMammoth` implementation and `woolly_mammoth` IDs. Do not enable or reuse the old inert `Mammoth.java` stub; its registration/AI are commented and its food, sounds and breeding implementation point to unrelated species.
- **Ammonite:** second in the remaining user preferred order; audit the complete pinned-donor behavior and content closure before implementation.

## 4. Existing separate runtime QA

- **Cryptoclidus:** client model/render and dedicated-server acceptance remain open. Do not restart its source port.
- **Previously integrated species:** follow `UP3_RUNTIME_AUDIT_TASKS.md`; source presence or an old build does not imply in-world acceptance.

## 5. Archaeology loot tables — final UP2 content task

Only after all remaining mobs are ported and checked, add the donor-backed new fossil item pools to the appropriate existing archaeology loot sources and preserve their actual rarity/weighting. Do not port/rebuild archaeology structures, brushable suspicious blocks, reveal-stage blocks or brush interaction. Never invent fossil IDs or weights.

## 6. Average Prehistory

AP integration remains deferred until UP2 2.0.0 parity and stability are accepted and the developer explicitly starts AP work. Keep the AP snapshot read-only.

## Shared rules

- Work only on `main`; keep `original-mods` read-only.
- Read the complete pinned donor implementation and inherited base behavior before every port.
- Preserve donor mechanics and constants apart from necessary Forge 1.20.1 adaptation or a confirmed/documented donor defect.
- Keep species-specific fixes local until shared effects are audited across all dependants.
- Do not invent fossils, eggs, drops, loot, recipes, sounds, spawn rules or mechanics.
- Track source parity, build/package, dedicated-server startup, client model/render and in-world behavior as separate evidence gates.
- All GitHub Actions use GitHub-hosted `windows-2022` runners only; no Linux, Ubuntu, WSL2, self-hosted or local runners.