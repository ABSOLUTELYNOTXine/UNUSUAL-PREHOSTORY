# UP3 next-priority port plan

Target branch: `main`  
Target platform: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 snapshot on `original-mods/Unusual-Prehistory-2-old-main/` (read-only)

This is the developer's requested order for the next content work after the current runtime-fix/removal batch. Do not reorder without an explicit decision.

## 1. Cryptoclidus — active work

**Status:** begin immediately. This explicit user decision supersedes the earlier instruction to wait for all Lorrainosaurus acceptance gates before starting Cryptoclidus.

Port the complete UP2 2.0.0 donor-backed species to Forge 1.20.1. Treat it as a full feature, not just an entity class. Read the whole donor package and dependency/resource closure before implementation. Include:
- Entity behavior, attributes, breeding/variants, land/water switching, movement/look controls, navigation, target selection, day/night behavior and attack timing.
- Every required AI goal/helper and any existing shared dependency that differs between donor and target.
- Entity, model-layer, sound and item registrations.
- Spawn egg, Cryptic Fossil, Cryptoclidus Embryo, transmogrification recipe, recipe-mapping tag, target tag and all other donor-backed tags.
- Paleopedia entry, obtain/revive advancements, translations, item models, entity model/animation, renderer/glow layer, textures and all eight donor sound files.
- Spawn/biome data and any other registry/data/resource references used by the donor.

Preserve donor behavior and values unless a 1.20.1 Forge adaptation or a confirmed donor data defect requires a documented correction. Do not import NeoForge APIs. Do not silently change shared behavior for other species. Resolve the donor Paleopedia advancement reference mismatch before copying it: the entry points to obtain_cryptoclidus_egg, while the pinned donor tree contains obtain_cryptoclidus_embryo and no obtain_cryptoclidus_egg resource.

The previous Lorrainosaurus build/runtime checks remain pending and must not be marked accepted. They no longer block beginning Cryptoclidus; continue tracking them separately.

## 2. Austroraptor

Port after Cryptoclidus. Use the donor's actual mechanics and complete feature package. Include the entity, AI/support classes, spawn behavior, fossils, summon egg and any placed egg/embryo/drop/recipe/loot/spawn/advancement/translation/model/animation/sound resources. Anything absent from the donor remains absent.

## 3. Remaining UP2 2.0.0 mob species

After Cryptoclidus and Austroraptor, finish every other still-unported mob species in the active UP2 2.0.0 donor registry/migration inventory. Use the pinned donor registry as the source of the remaining list; do not assume that completing the three currently highlighted mobs means the full mob migration is complete. Keep multipart helper entities and supporting egg entities distinct from species counts.

## 4. Archaeology loot tables — strictly after all mobs

Archaeology is moved to the very end, after every mob species has been ported and checked. The current requested scope is **loot tables only** for the existing archaeology content: define the rarity/weighting and the list/pool of newly added fossil items for the appropriate archaeology loot sources.

The earlier proposal to port or rebuild archaeology structures, brushable blocks, reveal-stage blocks or brush interaction is superseded. Do not start that broader system work unless the user explicitly changes the scope. Do not invent fossil entries or rarity values; derive the eligible items and weights from the donor or an explicit user-supplied list.

## Implementation and verification constraints

- Read and compare the pinned donor source for each item before coding.
- Work only on `main`; never edit the donor snapshot in `original-mods`.
- Preserve Forge 1.20.1 APIs and the existing UP2 registry/resource namespaces.
- Do not fabricate species fossils, eggs, loot, recipes or spawn rules. Record "not present in donor" explicitly.
- Keep code, data providers, generated resources, tags, loot, worldgen, localization and client assets in the same reviewable feature batch.
- After each species/system batch: runData, strict resource validation, Java build, archive/resource inspection, dedicated-server startup and client launch. Runtime AI/visual/interaction checks remain separate acceptance steps.


**Acquisition parity follow-up (2026-11-21):** Restored the previously missing Nihohae Dolphin Fossil -> embryo recipe and its recipe-unlock advancement. The donor-backed animal transmogrification recipe parity inventory is now 32 entries; exact-HEAD DataGen and validator checks must pass before considering acquisition parity closed.


The donor-backed animal transmogrification inventory is now explicitly validated at 32 entries; the restored Nihohae Dolphin Fossil recipe is included in that inventory. Client/runtime acquisition checks remain separate from data-generation validation.


The Lorrainosaurus embryo is also included in the donor-equivalent `MESOZOIC_EGGS` tag; the generated-resource validator checks its presence. Nihohae's missing fossil-to-embryo recipe and unlock have been restored, bringing donor-matched animal transmogrification parity to 32 recipes.


The creative-tab positions for the new Lorrainosaurus items have also been aligned to the donor: Clamp Jaw before Dolphin Fossil, and the embryo in the Mesozoic embryo sequence before Metriorhynchus and later Cenozoic entries.


### Current Lorrainosaurus land-pursuit follow-up (2026-11-22)

Lorrainosaurus remains the active P0 task. Its land-pursuit quality pass is committed, but the first exact-HEAD test run (`45012573652`) exposed a single compile error in the new species-only land move controller (double-to-float angle conversion). The explicit cast is corrected in the following commit; exact-HEAD DataGen/build/JAR and in-world pursuit tests must pass before advancing.

**Next species after Lorrainosaurus is fully closed: Cryptoclidus.** Do not begin it during the current Lorrainosaurus compile/runtime-fix cycle. After acceptance, read the complete Cryptoclidus donor package and dependencies before porting.