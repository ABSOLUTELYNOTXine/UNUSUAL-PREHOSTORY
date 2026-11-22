# UP3 Cryptoclidus port audit

Status: **active species port**
Target: Minecraft 1.20.1 / Forge 47.x / Java 17
Donor: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY, branch original-mods, commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda, source root Unusual-Prehistory-2-old-main/ (UP2 2.0.0, Minecraft 1.21.1 / NeoForge 21.1.235). Donor is read-only.

## Donor feature inventory

### Entity and behavior

- Entity: entity/mob/mesozoic/Cryptoclidus.java.
- Registered as unusual_prehistory:cryptoclidus, MobCategory.WATER_CREATURE, size 1.7 x 1.25, eye height 1.1, tracking range 10.
- Attributes: 20 health, 0.15 movement speed, 6 attack damage, 1.1 step height.
- Extends the donor's amphibious prehistoric base and switches between land and water navigation/control. Land mode uses ground move/look control and a ground navigator with WATER path malus 8. Water mode uses swimming move/look controls and smooth amphibious navigation with WATER malus 0.
- Day/night-specific water entry/exit goal conditions are implemented as inner classes. The Paleopedia describes daytime deeper-water preference/player hostility and nighttime land gathering; preserve the actual source conditions and verify them in game rather than paraphrasing from labels alone.
- Targets players only when it is day and they can be attacked; also targets entity types in cryptoclidus_targets: squid, glow squid, cod and tropical fish.
- Piscivore diet and temptation use DIET_PISCIVORE.
- Attack goal is species-local: it tracks the target, moves at 1.5 speed, enters attack state inside the donor reach, plays attack sound at tick 1, checks strike range 2.0 at tick 10, and resets after the 20-tick attack sequence with cooldown 5.
- Has separate smooth animation states for bite and aquatic idle; breeds via donor variant inheritance.

Do not replace species behavior with another plesiosaur's implementation. In particular, audit the donor/target PrehistoricAmphibiousMob, movement controls, amphibious navigation, water travel helper, goals, pose IDs and smooth-animation APIs before coding. Keep any compatibility edits species-local unless a shared API change is strictly necessary and proven safe for every dependent species.

### Client assets

- Model: CryptoclidusModel.java, 128 x 128 texture atlas.
- Animation definitions: CryptoclidusAnimations.java (land idle/walk, swim idle/swim/fast swim and bite blend channels).
- Renderer: CryptoclidusRenderer.java.
- Additional emissive layer: layers/CryptoclidusGlowLayer.java.
- Textures: textures/entity/mob/cryptoclidus/cryptoclidus.png and cryptoclidus_glow.png.
- Paleopedia icon/render/unknown-render textures.
- Sounds: nine custom OGGs (attack1, death1, hurt1, hurt2, idle1 through idle5). The step event reuses the four vanilla frog step sounds at pitch 0.8; there is no dedicated Cryptoclidus step OGG.

### Acquisition and data resources

- Spawn egg: cryptoclidus_spawn_egg.
- Fossil: cryptic_fossil.
- Embryo: cryptoclidus_embryo.
- Transmogrification: Cryptic Fossil -> one Cryptoclidus Embryo, 1.0 XP, 1,200 ticks.
- Recipe-mapping tag: spawn egg + Cryptic Fossil + embryo.
- Entity target tag values: minecraft:squid, minecraft:glow_squid, minecraft:cod, minecraft:tropical_fish.
- Embryo must be included in the donor-equivalent Mesozoic/prehistoric egg tag hierarchy.
- Donor has obtain_cryptoclidus_embryo and revive_cryptoclidus advancement resources; revive advancement grants 5 XP and is parented to revive_brachiosaurus.
- Paleopedia entry is patchouli_books/paleopedia/en_us/entries/mobs/cryptoclidus.json. Its advancement field currently points to unusual_prehistory:obtain_cryptoclidus_egg, but the pinned donor tree contains obtain_cryptoclidus_embryo.json and no obtain_cryptoclidus_egg.json. Treat this as a donor reference inconsistency; do not reproduce a dangling advancement ID. Resolve to the real target advancement after confirming target naming.
- Audit spawn/biome data, translations, sound definitions, model/item model generation, recipes, advancements, tags and all client/server registration event wiring against the complete pinned donor before closing the port.

## Port checklist

- [x] Read the complete Cryptoclidus donor Java class, model, animation definitions, renderer and glow layer.
- [x] Compare target base classes/helpers and keep compatibility changes species-local.
- [x] Add entity, spawn egg, items, model-layer, sound and client renderer registrations, including entity attributes.
- [x] Port donor entity behavior, day/night/land/water logic, target filters, attack timing and breeding/variant inheritance at source level.
- [x] Add spawn egg, Cryptic Fossil, embryo, transmogrification recipe, recipe mapping, tags, advancements and corrected Paleopedia link.
- [x] Copy donor sounds, textures, model and animation data and connect glow layer; UV/atlas audit and runtime inspection remain pending.
- [ ] Run DataGen, strict resource validation, UV regression/model audit, Java compile and distributable JAR inspection.
- [ ] Verify dedicated-server startup and Forge client launch.
- [ ] In game, test land/water transitions by day and night, preferred depth, player and aquatic prey targeting, bite timing/damage, food temptation, breeding, embryo acquisition/revival, sounds and glow rendering.
- [ ] Record source deviations and runtime findings before marking Cryptoclidus complete.

Build success is not in-game acceptance. Do not alter the donor snapshot.

## Ported source and resource status

The donor-backed Java entity, model, animation definitions, renderer/glow layer, Paleopedia entry, registrations and DataGen entries are now on target main. The target includes the nine donor OGG files and seven PNG resources. Entity attributes are registered through Forge's MOD-bus EntityAttributeCreationEvent; the donor has no biome/spawn placement rule for Cryptoclidus, so none was added.

Target-only compatibility adjustments:
- Donor model's bite call `animateSmooth(..., partialTicks)` was changed to target `animateSmoothWithPartialTicks(...)`. In the target UP2Model, the ordinary four-argument animateSmooth overload uses the fourth float as animation speed, not render partial ticks.
- The donor UP2MobUtils water-travel helper was ported privately into Cryptoclidus because the target has no matching utility method. Depth/surface pathfinding methods are already present on the target PrehistoricAquaticMob base.
- Paleopedia's dangling advancement ID `obtain_cryptoclidus_egg` was corrected to `obtain_cryptoclidus_embryo`, matching the registered obtain advancement.

Remaining gates: exact-HEAD DataGen/build, generated resource validation, UV/atlas audit, distributable JAR inspection, dedicated-server and client launch, and in-game behavior/visual checks. Do not mark the species complete before all required gates are resolved.

- [x] Add the spawn egg, Cryptic Fossil and embryo to the prehistoric creative-tab list and add donor-equivalent advancement/subtitle translations.

The current source port includes the creative-tab and language-provider entries. The build triggered before this follow-up commit targets the previous HEAD and is superseded by a fresh build of the updated HEAD.

- [x] Copy the donor Cryptic Fossil item texture; the item model is generated by the target ItemModelProvider.
