# UP3 port status

Last reconciled: 2026-12-03  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

**Global exclusion:** plushies are not allowed anywhere in UP3. The Cotylorhynchus Plushie/Kit experiment was rejected and completely removed. Never reintroduce plushie items, blocks, kits, hooks, renderers, registrations or assets.

## Current source-integration count

The UP2 2.0.0 migration set contains **34 actual new mob species** (36 new active entity IDs minus the multipart helper and supporting egg projectile). Live `main` contains **24/34 direct integrations (70.6%)** with active entity registrations and connected entity/model/renderer implementation.

**Directly integrated from the 34:**
Ammonite, Ampyx, Aquilolamna, Arthropleura, Brontoscorpio, Cameroceras, Concavenator, Cotylorhynchus, Cryptoclidus, Giant Campanile, Henodus, Hesperornis, Hynerpeton, Ichthyosaurus, Leedsichthys, Lorrainosaurus, Nihohae, Pachyrhinosaurus, Rhizodus, Saltopus, Setapedites, Therizinosaurus, Thylacine, Woolly Mammoth.

**Not yet ported (6):**
Gastric Brooding Frog, King Lingcod, Lingcod, Shringasaurus, Spike-Toothed Salmon, Tusoteuthis.

**No longer in the direct-port queue (4 original entries):**
- Antarctopelta — removed.
- Dire Wolf — removed.
- Austroraptor — paused.
- Prognathodon — explicitly excluded and replaced in the content roster by Mosasaurus.

Mosasaurus is the approved AP-sourced replacement for Prognathodon. It is not a direct UP2 2.0.0 port, so it does not increase the 24/34 figure. When counting the replacement slot, **25 of the 34 content positions are represented**. The three remaining unoccupied/paused positions are Antarctopelta, Dire Wolf and Austroraptor.

Three other integrations are outside the 34-species denominator: Coelophysis, Anurognathus and Mosasaurus. Therefore the overall UP3 port-integration roster is **27 species** (24 + 3), excluding all mobs already present in the UP2 1.4.3 base.

## Earlier exact-source validation — Build #360

Cotylorhynchus and Henodus were subsequently source-integrated on 2026-12-03 and their core ports passed Build #377 (run `47103181979`, tested source `7f094ede852bfdd101a17589ab2aa4f31d894aa7`). The later Plushie/Kit experiment was explicitly rejected and removed completely. Build #381 was cancelled; Build #382 failed strict resource validation on the missing particle texture from the now-deleted plushie model. No JAR was produced by either run. Current post-removal source has not yet received a fresh exact-HEAD build or runtime acceptance.

Build #360 (Actions run `46478942945`) completed successfully on GitHub-hosted `windows-2022` / Java 17 using tested source commit `588ea0a8f257ee28e19593eccc4b25b9d89fdf21`. It validated the Therizinosaurus, Leedsichthys and Concavenator corrections, animation parity, DataGen/generated resources, strict JSON/model/sound/texture checks, UV audit, Forge compilation, packaged JARs and checksums, artifact upload and Release publication.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46478942945
- Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46478942945-attempt-1
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- Standard JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46478942945-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar

The new trio is source/build/resource integrated; user in-game acceptance remains pending. The Build #311 runtime-accepted baseline for Ichthyosaurus, Mosasaurus and Woolly Mammoth remains valid for those earlier source integrations.

## Direct 34-species roster — source integrated (24)

| Species | Current state |
|---|---|
| Ammonite | Registered and source-integrated |
| Ampyx | Registered and source-integrated |
| Aquilolamna | Registered and source-integrated |
| Arthropleura | Registered and source-integrated |
| Brontoscorpio | Registered and source-integrated |
| Cameroceras | Registered and source-integrated |
| Concavenator | Registered and source-integrated |
| Cotylorhynchus | Registered and source-integrated; core passed Build #377; runtime acceptance pending |
| Cryptoclidus | Registered and source-integrated |
| Giant Campanile | Registered and source-integrated |
| Hesperornis | Registered and source-integrated |
| Henodus | Registered and source-integrated; core passed Build #377; runtime acceptance pending |
| Hynerpeton | Registered and source-integrated |
| Ichthyosaurus | Registered and source-integrated |
| Leedsichthys | Registered and source-integrated |
| Lorrainosaurus | Registered and source-integrated |
| Nihohae | Registered and source-integrated |
| Pachyrhinosaurus | Registered and source-integrated |
| Rhizodus | Registered and source-integrated |
| Saltopus | Registered and source-integrated |
| Setapedites | Registered and source-integrated |
| Therizinosaurus | Registered and source-integrated |
| Thylacine | Registered and source-integrated |
| Woolly Mammoth | Registered and source-integrated |

## Additional integrations outside the 34

| Species | Source / status |
|---|---|
| Anurognathus | Historical `old-future-stuff` port; user confirmed in-game behavior |
| Coelophysis | Historical port; development paused |
| Mosasaurus | AP exception; replaces Prognathodon; user confirmed in-game behavior |

These are not counted in the direct 24/34 species figure.

## Remaining donor-inventory candidates (6)

- Gastric Brooding Frog
- King Lingcod
- Lingcod
- Shringasaurus
- Spike-Toothed Salmon
- Tusoteuthis

These are not automatically approved work items. Inspect the complete species package in the pinned `old-future-stuff` archive before scheduling any new port.

## Full mob/content audit

See `UP3_MOB_CONTENT_AUDIT.md` for the complete 49-type inventory and source/registration/model/renderer/animation/texture/audio/egg-roe-sac/fossil/recipe/tag/Creative Tab/Paleopedia checks, Eryon's retired state and removed Antarctopelta content.

## Current interrupted additions — Ammonite, Cameroceras and Giant Campanile

The three entities, models, animations, renderers, Forge registrations, clutch blocks and donor assets passed the original Build #185 integration gate. The follow-up corrections to variant selection, Cameroceras' initial cooldowns, Ammonite school grouping/owner bucket data and Giant Campanile multipart part forwarding were all verified by Build #190.

Build #190 (run 45866956045, exact HEAD fb9cb77e1e6aae25622721ba4b04c637d8741b26) verified all focused mollusk and Ammonite owner-conversion corrections. Build #191 (run 45873548693, exact HEAD b455d5049f6030a7f9809c2eaa5d6117a0c44bf2) additionally verified the Hesperornis Footprint → Egg acquisition extension.

The earlier manifest/asset issues (Builds #170, #172 and #173) are historical and corrected: the JSON line-ending normalization, shell continuation and Hoplites PNG SHA lock were fixed. See `UP3_NEXT_PRIORITY.md` for the exact current order.
 
## Kimmeridgebrachypteraeschnidium — requested UP2 2.0.0 behavior update

The existing Forge target still uses its older implementation: the adult extends `PrehistoricFlyingMob`, has an empty `switchNavigator`, cannot walk normally while grounded, and has no wall-attachment state or wall-landing goal. The target also registers `kimmeridgebrachypteraeschnidium_nymph` as a separate entity type. In the pinned UP2 2.0.0 donor, wall attachment is implemented through `PrehistoricWallAttachingFlyingMob`; the nymph stage is represented by `isBaby()` on the same registered Kimmeridge entity, with a dedicated baby model/texture selected by the renderer.

This is a requested source-port task, **not implemented yet**. Preserve the old nymph registry/save compatibility deliberately rather than deleting the entity ID as cleanup. The full source comparison, wall mechanics, baby behavior, missing shared base and implementation checklist are recorded in `UP3_KIMMERIDGE_PORT_AUDIT.md`.

## Arthropleura

The root entity and all segment sources are integrated against the pinned UP2 2.0.0 donor. Manual parity comparison after the explicitly documented Forge 1.20.1/base-class normalizations matched: `Arthropleura.java`, `ArthropleuraPart.java`, Head/Body/Tail models, full animation file, root and segment renderers, rider layer and `SaddlelessItemBasedSteering`.

- Five variant textures, all three donor model layers, separate root/part renderers, rider overlay and segment texture selection are present.
- The Forge target registers the root and segment entity types, attributes, model layers/renderers, Spawn Egg, Forcipule Fossil and Brown Mushroom on a Stick. Detritivore diet, temptation, carry-exclusion and Paleozoic entity tags are connected.
- All 19 donor visual/audio/egg-art resources are locked by Git blob ID/size and restored through the Windows CI helper.
- Paleopedia entry now uses a revivable presentation with the existing Forcipule Fossil, new egg item and rider-control feature callouts.
- Donor boundary: the pinned UP2 2.0.0 source still only registers a Spawn Egg and Forcipule Fossil; the two `arthropleura_eggs.png` files are orphan artwork there. UP3 now has an explicit, separately documented extension: existing `forcipule_fossil` -> `arthropleura_eggs` in the Transmogrifier, a normal ground EggBlock on soil/grass/moss/Mossy Dirt (not stone), Paleozoic egg tag, revival advancement and revivable Paleopedia. No existing Fossil ID was renamed; no natural-spawn registration was added.
- **Exact-HEAD CI and packaged JAR verification passed in Build #79** (run `45079994139`, source HEAD `d543e1868092f81f7fac3d47840a8a0d431b3add`). Dedicated-server startup, client layer bake/rendering and in-world behavior remain pending. No runtime acceptance is inferred.

See `UP3_ARTHROPLEURA_PORT_AUDIT.md` for the complete source/content comparison and `UP3_RUNTIME_AUDIT_TASKS.md` for acceptance tests.

## Pachyrhinosaurus

The pinned UP2 2.0.0 Pachyrhinosaurus class, herd AI, headbutt goal, model, keyframe animations and renderer are connected to UP3's entity, attribute, sound, Spawn Egg and creative-tab registries. The pinned class existed but was not wired into the donor entity/item registries. Its body atlas and audio are byte-locked and restored during CI. On 2026-11-25 UP3 added a separately documented acquisition extension using the donor's orphan Nose Bump Fossil and egg item icons: Nose Bump Fossil → placeable Pachyrhinosaurus Egg → shared incubation lifecycle. This recipe/block lifecycle is UP3-only, not donor parity. Exact-HEAD build and in-game acceptance for the new extension are pending.

See `UP3_PACHYRHINOSAURUS_PORT_AUDIT.md` for source closure and explicit Forge 1.20.1 adaptations.

## Cryptoclidus

Entity behavior, model/animation, renderer/glow layer, registrations, attributes, spawn egg, Cryptic Fossil, embryo, tags, recipe, advancements, Paleopedia, language entries and donor audio/visual assets are source-integrated.

**Texture pair and static verification pass.** The body and glow PNGs come from the independently pinned UP2 2.0.0 reference because the older pinned-donor atlas pair was inconsistent with the unchanged model UV layout. Build #27 also passed the strict model/renderer/atlas/UV and packaged-texture gates on its tested HEAD. Build #19's strict gate confirmed:
- Target `createBodyLayer()` matches both the pinned donor and independent UP2 2.0.0 model.
- Atlas/model layer dimensions: `128 x 128`.
- Geometry: 38 cuboids and 140 non-degenerate UV faces, all in bounds.
- Renderer body path: `textures/entity/mob/cryptoclidus/cryptoclidus.png`.
- Body atlas SHA-256: `8914f46ec428782f1f39ce91f3dd13ef22f62e0e5a84e120c0da620c1c5a65b3`.
- Glow atlas SHA-256: `cc14fc80ac0fb17a9055975a4c003ecaffdea5a1297edccd050a288083522215`.
- The gate checks PNG bytes against the declared pinned source, PNG validity, dimensions, renderer/resource ownership, model-layer registration and UV bounds. It passed in run `45030104648`.

The exact-current-HEAD test JAR is available from the [private build #19 Release](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45030104648-attempt-1). The body/glow pair is packaged in that JAR. **Client rendering is not yet confirmed:** model-layer bake, body texture appearance, emissive glow alignment and the in-world test matrix remain outstanding. Dedicated-server smoke also remains outstanding.

The donor has a spawn egg and `cryptoclidus_embryo` revival item, not a placed egg block or throwable egg entity. Its four Mesozoic fossil archaeology rarity tables omit `cryptic_fossil`; do not invent an archaeology loot weight during this species pass.

## Lorrainosaurus

The source integration and the dedicated land-pursuit quality changes are present. The test build for the Lorrainosaurus-only source HEAD passed in run 45013454622. The corrected texture has been confirmed by the user in the Forge client; preserve the canonical renderer path, atlas and UV layout described in UP3_UV_MAPPING_RULES.md.

That earlier build is not a build of the current Cryptoclidus-containing HEAD. Land pursuit, turning, swimming, bite/grab, release, feeding and other runtime checks are still open.

## Other project decisions

- Dire Wolf and Grug are intentionally removed from the active target. Do not restore their classes, registrations, assets, tags or content. Keep the independent Pummel and Snatch disc.
- Antarctopelta and its UP3-only revival/fossil experiment are fully removed from active source/resources. Its audit documents remain historical records only; current tree has no Antarctopelta or Snow Shovel paths.
- Donor absences must remain absent: no invented fossils, laid eggs, drops, loot, recipes, sounds or natural-spawn rules.
- UP3 uses the existing Unusual Prehistory creative tab; acquisition items should be placed in their correct item groups without mixing fossils, spawn eggs and embryos.

## AP and archaeology

AP integration is deferred until UP2 2.0.0 parity/stability and explicit developer approval.

Archaeology is the final migration task and is limited to loot tables for existing archaeology content. Structures, brushable blocks, reveal blocks and brush interaction are out of scope unless the developer changes the scope.

## Build policy

GitHub Actions must run on GitHub-hosted windows-2022 only. Use Bash with shell: bash; PowerShell only for Windows-specific process control. Never use Ubuntu/Linux, WSL2, self-hosted runners or local runner infrastructure.

A build verifies only the code/resource steps that actually ran. Dedicated-server smoke, client model bake, visual inspection and in-world behavior are separate acceptance gates. When a fresh build publishes successfully, report the direct JAR Release asset link, not merely the Actions page.

