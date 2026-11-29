# UP3 port audit: Brontoscorpio, Rhizodus and Thylacine

Date: 2026-11-29  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Target repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`, branch `main`  
Donor: read-only `original-mods/Unusual-Prehistory-2-old-main/`  
Pinned donor source subtree: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`

## Status

The three species and their connected content are source-integrated. The exact-HEAD GitHub Actions build on the GitHub-hosted `windows-2022` runner is pending. Source integration is not build verification or in-world acceptance.

## Donor behavior retained

### Brontoscorpio

- Original entity implementation, AI and amphibious movement.
- Original claw/sting combat behavior and application of the Paralysis effect.
- Model, animation definitions, renderer and body texture.
- Spawn Egg, Thunderous Fossil, embryo, Transmogrifier acquisition mapping, tags, advancement, sound events and Paleopedia page/icon.

### Rhizodus

- Original aquatic/amphibious AI, target filtering, suction attack and size-stage behavior.
- Multipart body with three separate hit parts, parent hit/interact forwarding and packet-backed server interaction.
- Model, swim/attack animation definitions, renderer and body texture.
- Spawn Egg, Suction Fossil, underwater roe block, block/item textures, item model, blockstate/model, Transmogrifier acquisition mapping, tags, advancement, sound events and Paleopedia page/icon/render images.

### Thylacine

- Original tame-companion behavior, owner commands/defense, prey targeting, feeding/taming and breeding/joey state handling.
- Model, animation definitions, renderer and body texture.
- Spawn Egg, Striped Pelt, embryo, Transmogrifier acquisition mapping, tags, advancement and Paleopedia page/icon.

## Forge 1.20.1 adaptations

The donor is Minecraft 1.21.1 / NeoForge 21.1.235 / Java 21. The target remains Forge 1.20.1 / Java 17. The port therefore adapts platform APIs while retaining gameplay behavior:

- Normalize donor Java packages to the active UP3 package namespace.
- Replace NeoForge `PartEntity` with Forge `net.minecraftforge.entity.PartEntity` and register multipart interaction/attack forwarding through the existing Forge SimpleChannel.
- Use Forge 1.20.1 `SynchedEntityData` initialization and `BlockPathTypes` APIs rather than newer donor signatures.
- Map the donor step-height attribute to Forge's `ForgeMod.STEP_HEIGHT_ADDITION`.
- Use the target `getDimensions(Pose)` override for Rhizodus multipart-aware dimensions.
- Adapt Thylacine to UP3's existing `PrehistoricMob` feeding cooldown and owner-command APIs.
- Implement Paralysis through the target 1.20.1 `MobEffect` lifecycle. The target has no `DamageSources.poison()` accessor; the effect uses the available magic damage source while preserving the donor's periodic damage, movement-speed reduction and immunity-tag behavior. This damage-source difference is an explicit compatibility adaptation, not claimed byte-for-byte parity.

## Connected registrations and resources

Entity types, attributes, Spawn Eggs, items, roe block, mob effect, sound events, model layers, renderers, animation classes, multipart network packet, item/entity tags, creative-tab entries, Transmogrifier recipes, loot, advancements, translations and Paleopedia entries are connected.

Available donor PNGs were copied from the pinned `old-main` snapshot. The donor contains no separate Thylacine Paleopedia mob-render preview image, so none was fabricated. The donor's sound mappings use existing vanilla sound assets; no custom Thylacine sound event or natural-spawn configuration was invented.

## Donor boundaries

The pinned donor does not define natural-spawn biome modifiers/frequencies for these three species. UP3 therefore does not invent natural spawning. They can be tested via their Spawn Eggs while the user decides later whether a separate spawning extension is wanted.

## Required verification

1. Exact-HEAD CI: DataGen, strict JSON/model/sound validation, source checks, Forge compilation, distributable JAR integrity and artifact/Release publication.
2. Client checks: model-layer bake, renderer texture paths, Paleopedia visuals and roe rendering.
3. In-world checks: Brontoscorpio movement/sting/Paralysis timing and immunity; Rhizodus movement/suction, all three multipart hitboxes, packet forwarding, size stages and roe hatching; Thylacine tame/owner commands/defense, prey targeting, breeding/joey, save/reload and animations.

Do not mark runtime acceptance based solely on a successful compile.
