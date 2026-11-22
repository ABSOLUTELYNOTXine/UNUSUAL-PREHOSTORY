# UP3 next-priority port plan

Target branch: `main`  
Target platform: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 snapshot on `original-mods/Unusual-Prehistory-2-old-main/` (read-only)

This is the developer's requested order for the next content work after the current runtime-fix/removal batch. Do not reorder without an explicit decision.

## 1. Lorrainosaurus

**Current status:** the complete source/resource package and donor comparison are now in the target branch. Exact-final-HEAD DataGen, strict resource validation, Forge/JAR checks, dedicated-server smoke and client/in-world tests remain acceptance gates. The final inherited-base audit now also covers donor manual feeding, pacification, kill-heal, Eepy cooldown, baby animation speed and cooldown ticking. The final source pass also adds Lorrainosaurus-specific parity for inherited aquatic MobType and persistence; the inherited flop branch is disabled in both amphibious bases. Recipe-unlock criterion naming now follows the donor input item path. Do not begin Cryptoclidus until these gates are resolved.

Port the complete species from the pinned UP2 2.0.0 donor to Forge 1.20.1. Treat the entity as a whole feature: base class dependencies, goals/AI, controls/navigation, attributes, spawn rules, breeding/offspring/variants if present, drops/loot, summon egg/fossil/egg content if present, tags, recipe mappings, advancements/Paleopedia, translations, model/renderer/animation resources, textures, sounds and every associated registration. Record any donor-absent feature instead of inventing it.

## 2. Cryptoclidus

Port after Lorrainosaurus is source-checked and build-checked. Preserve its full donor-backed aquatic behavior and required support classes/data/assets. Audit all acquisition content and all registries/resources; do not implement just the entity class or a partial renderer.

## 3. Austroraptor

Port after Cryptoclidus. Use the donor's actual mechanics and content. Include all donor-backed fossils, summon egg and any placed egg/embryo/drop/recipe/loot/spawn/advancement/translation/model/animation/sound resources. Anything absent from the donor remains absent.

## 4. Archaeology system

Port the new archaeology feature after the three species. The requested gameplay flow is:

1. Add the three archaeology structures.
2. Add the new brushable block with suspicious-sand-style brush interaction.
3. When the block is fully brushed, replace it with a second/revealed block.
4. The player must break that revealed block to receive its fossil drops.

Audit the donor for the exact structure IDs, placement/biomes, block IDs/states, brush-progress and block-entity behavior, loot tables, fossil pools, tags, model/texture resources, language and worldgen data. Preserve the two-stage interaction: brushing reveals the secondary block; breaking the secondary block yields the fossil. Do not shortcut it into direct fossil drops from the brush interaction.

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