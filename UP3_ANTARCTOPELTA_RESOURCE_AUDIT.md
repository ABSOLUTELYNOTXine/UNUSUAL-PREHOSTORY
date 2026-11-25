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

## UP3-only placed-egg extension — 2026-11-25

The earlier donor audit remains correct: pinned UP2 2.0.0 has orphan Antarctopelta egg artwork but no egg item/block registration, placed-egg lifecycle, block models, loot table or Snow Shovel Fossil recipe. On 2026-11-25 the developer explicitly requested that UP3 wire this unused artwork into an Antarctopelta egg. That request supersedes the earlier "do not port" recommendation for the UP3 target only. The read-only donor tree remains untouched.

- Reuses the already-registered \`SNOW_SHOVEL_FOSSIL\` (\`snow_shovel\`), which is already mapped to Antarctopelta in \`ANTARCTOPELTA_RECIPE_MAPPINGS\`.
- The Transmogrifier converts one Snow Shovel Fossil into \`antarctopelta_egg\` in 2,400 ticks with 1.0 recipe experience.
- \`ANTARCTOPELTA_EGG\` is a placeable \`EggBlock\` for \`UP2Entities.ANTARCTOPELTA\`, using an 8×14 collision/model footprint. All three model cuboids end at Y=14; their four side-face UVs end at V=11.0 so the unused one-pixel atlas strip is not stretched onto the shorter geometry. The top/bottom UV islands and source PNGs are unchanged and no trampling.
- The registered block automatically registers its \`BlockItem\`; the item-model provider uses the donor's separate 16×16 egg icon. It is added to the creative tab, Mesozoic egg tag and recipe-mapping tag.
- The shared incubation lifecycle provides three hatch stages, 24,000-tick normal incubation (12,000 ticks on an accelerating substrate), owner tracking, and baby initialization. The egg uses standard block loot, cutout rendering and a Cretaceous revival advancement.
- Three 32×32 stage textures, the 16×16 particle texture and the 16×16 item icon are committed byte-for-byte from the pinned donor. The donor's cracked source filename contains a literal space; UP3 normalizes only the target filename to \`antarctopelta_egg_cracked.png\`. The donor's \`antarctopelta_very_cracked.png\` is mapped to \`antarctopelta_egg_very_cracked.png\`.

This is a UP3 acquisition extension, not donor behavior parity. It does not change Antarctopelta's mob AI, breeding, natural spawning, entity or renderer. Build verification and client/server in-world egg placement, rendering, incubation, save/reload and hatching remain separate acceptance gates.
