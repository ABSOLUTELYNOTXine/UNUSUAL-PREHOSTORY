# UP3 port audit: Brontoscorpio, Rhizodus and Thylacine

Date: 2026-11-29  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Target repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`, branch `main`  
Donor: read-only `original-mods/Unusual-Prehistory-2-old-main/`  
Pinned donor source subtree: `534107f09cf3b3ade3b0a29057ef3a5b63389e69`

## Status

The three species and their connected content are source-integrated. Corrective source commit `050b4eed72093a9176924bf288c7c66abfeda2ae` passed Build #284 on the GitHub-hosted `windows-2022` runner with Java 17. CI success is not in-world acceptance; the user must re-test the corrected build.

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

Initial behavior/content integration used pinned `old-main`; for this user's explicit visual correction request, the three body PNGs and renderer resource paths now follow the separately pinned historical `old-future-stuff` revision `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`. The archive contains no separate Thylacine Paleopedia mob-render preview image, so none was fabricated. The donor's sound mappings use existing vanilla sound assets; no custom Thylacine sound event or natural-spawn configuration was invented.

## Donor boundaries

The pinned donor does not define natural-spawn biome modifiers/frequencies for these three species. UP3 therefore does not invent natural spawning. They can be tested via their Spawn Eggs while the user decides later whether a separate spawning extension is wanted.

## Required verification

1. Exact-HEAD CI: DataGen, strict JSON/model/sound validation, source checks, Forge compilation, distributable JAR integrity and artifact/Release publication.
2. Client checks: model-layer bake, renderer texture paths, Paleopedia visuals and roe rendering.
3. In-world checks: Brontoscorpio movement/sting/Paralysis timing and immunity; Rhizodus movement/suction, all three multipart hitboxes, packet forwarding, size stages and roe hatching; Thylacine tame/owner commands/defense, prey targeting, breeding/joey, save/reload and animations.

Do not mark runtime acceptance based solely on a successful compile.


## 2026-11-29 runtime regression review and corrective source patch

Build #283 passed the Windows 2022 / Java 17 source, resource and Forge build gates, but the user tested the three species in-game and reported a wrong-looking Rhizodus texture atlas and incomplete/slow Brontoscorpio claw and sting attacks. The build result was therefore not accepted as runtime verification.

### Confirmed animation cause

The three model classes called `animateSmooth(state, definition, ageInTicks, partialTicks)`. In this UP3 target, that four-argument overload means **playback speed**, not partial-tick interpolation. The donor API had used that argument as `partialTicks`. UP3 already provides the correct `animateSmoothWithPartialTicks(..., partialTicks)` adapter, but these three model call sites had not been migrated. The value in the partial-tick range was consequently used as playback speed, making every affected smooth clip run too slowly or appear incomplete.

The fix changes the smooth calls in BrontoscorpioModel (8), RhizodusModel (5) and ThylacineModel (9) to `animateSmoothWithPartialTicks`. It does not change the donor animation keyframes, clip durations, attack timers or attack logic. The Brontoscorpio claw/sting AI timers and animation-state transitions were separately compared with the pinned donor and retained unchanged.

### Confirmed texture provenance and UV checks

All three body textures are now placed at the exact flat resource paths used by the historical `old-future-stuff` renderers:

| Species | Historical PNG Git blob | Dimensions | Result |
|---|---|---:|---|
| Brontoscorpio | `18e3cd720890f41801595a4f8cc9ed46ba348ee6` | 64×64 | Same bytes as the previous UP3 file; path normalized to donor |
| Rhizodus | `4e002b3904bcc8291e7d26d09117c64eda326dfa` | 256×256 | Replaced the mismatched `old-main` atlas with the historical file |
| Thylacine | `10aea5cf3a2201f97c3611f69842d0f48e09b6fc` | 64×64 | Same bytes as the previous UP3 file; path normalized to donor |

The three model layer dimensions and geometry/UV declarations were compared against the historical archive: Brontoscorpio 64×64, Rhizodus 256×256, Thylacine 64×64; the target model geometry and UV rectangles match the historical source after namespace/API-only normalization. Renderer registrations and model-layer registrations were checked and point to the matching species models.

Thylacine's body image itself was **already byte-for-byte identical** to the historical archive. Its visual/animation impression may have been affected by the same partial-tick/speed call-site bug; no replacement art has been invented or repainted. Brontoscorpio's body image was also byte-identical. Rhizodus was the only body atlas with different image bytes: the old UP3 nested asset came from the wrong source variant. The corrective patch uses the historical archive's PNG and original flat renderer path.

The old-future archive also contains Brontoscorpio/Rhizodus bucket PNGs, but no matching bucket item registration exists in either old-main, old-future-stuff or UP3; these are not missing active items and were not introduced.

The UP3 Rhizodus Paleopedia entry's `suction_fossil` reference is intentional and retained; the historical-future page's `minecraft:barrier` was a placeholder, not the desired game item.

### Corrective regression gates and status

A regression test verifies the three models use the partial-tick adapter, checks the exact historical Git blob identity and dimensions of all three body PNGs, and checks renderer paths plus absence of the incorrect nested texture files. Build #284 (run `46257189455`) passed all exact-HEAD GitHub Actions `windows-2022` / Java 17 gates and published its JARs. Tested source commit: `050b4eed72093a9176924bf288c7c66abfeda2ae`. Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46257189455-attempt-1. Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46257189455-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar. All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46257189455-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar. Runtime acceptance is still pending the user's in-world re-test.

A complete body/item/block/Paleopedia PNG scan compared UP3 with the exact historical archive: 14 species-related PNGs match byte-for-byte, no target-only or changed PNGs remain, and the only two historical-only PNGs are inactive Brontoscorpio/Rhizodus bucket images without item registrations in either UP2 source tree or UP3. An additional species-resource scan found 18 exact matches and one intentional Paleopedia text/placeholder difference: UP3 references the real `suction_fossil`; the historical page uses `minecraft:barrier`. The original model geometry, UV rectangles and sizes (64×64 / 256×256 / 64×64) are checked against the archive and the exact-UV CI audit passed.


## Build #284 exact-HEAD CI result

Build #284 completed successfully on the GitHub-hosted `windows-2022` runner with Java 17. DataGen completed all providers and wrote HashCache; strict JSON/model/sound validation and exact ModelPart UV audit passed; Forge build finished with `BUILD SUCCESSFUL`; both distributable JARs and checksums were validated; Actions artifact `UP3-Forge-1.20.1-284` and prerelease were published. This closes the CI gate only. The user must test the new build in-game for Rhizodus atlas appearance, Brontoscorpio claw/sting timing and the Thylacine appearance/animation before these species are marked runtime-accepted.
