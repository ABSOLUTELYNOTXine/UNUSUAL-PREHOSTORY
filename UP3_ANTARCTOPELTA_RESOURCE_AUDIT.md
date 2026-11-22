# UP3 Antarctopelta resource audit: egg remnants

Audit date: 2026-11-22
Target branch: main
Donor: UP2 2.0.0 on original-mods, commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda
Donor source root: Unusual-Prehistory-2-old-main/

## Active Antarctopelta content

Both donor and Forge target have a normal breedable mob, not an egg-laying species:
- Entity registration: antarctopelta, creature category, size 1.4 x 1.4.
- Spawn egg registration: antarctopelta_spawn_egg.
- Mob acquisition recipe mapping contains antarctopelta_spawn_egg and snow_shovel_fossil.
- The entity's offspring implementation uses getBreedOffspring and inherits a variant; there is no egg entity or placed egg lifecycle.
- Client model chain is active: AntarctopeltaModel -> AntarctopeltaRenderer -> registered ANTARCTOPELTA model layer. The animation class is referenced from the model.
- The entity texture and the death/hurt/idle/step sounds are referenced by the renderer/entity/sound registrations.
- Target-generated models/item/antarctopelta_spawn_egg.json correctly uses minecraft:item/template_spawn_egg.

## Donor-only orphan egg textures

The pinned UP2 2.0.0 donor tree contains these files:
- src/main/resources/assets/unusual_prehistory/textures/block/antarctopelta_egg.png
- src/main/resources/assets/unusual_prehistory/textures/block/antarctopelta_egg _cracked.png
- src/main/resources/assets/unusual_prehistory/textures/block/antarctopelta_egg_particle.png
- src/main/resources/assets/unusual_prehistory/textures/block/antarctopelta_very_cracked.png
- src/main/resources/assets/unusual_prehistory/textures/item/antarctopelta_egg.png

The block cracked texture's filename includes a literal space between egg and _cracked.

The full donor path inventory contains no Antarctopelta egg blockstate, egg block model, standalone egg item model or egg loot-table resource. Source inspection found no Antarctopelta egg block registration in UP2Blocks, no Antarctopelta egg entity registration in UP2Entities, no egg item registration in UP2Items, and no egg recipe in UP2RecipeProvider. Its recipe-mapping provider adds only its spawn egg and Snow Shovel Fossil.

The target main tree contains only the generated spawn-egg model, the recipe-mapping tag, the mob Java/model/renderer/animation sources, entity texture and sound files. None of the donor egg textures or an egg item/block chain is present.

## Conclusion

The five donor egg textures are orphaned legacy assets, not a partially implemented or missing Antarctopelta egg feature. Do not port them, do not invent an Antarctopelta egg/embryo, and do not remove or edit anything in the read-only donor snapshot.

The mob's Java model, renderer, animation, spawn egg item model and sound assets are used content, not unused files.