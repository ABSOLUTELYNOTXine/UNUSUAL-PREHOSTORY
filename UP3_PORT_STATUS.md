**LAST SUCCESSFUL BUILD — 2026-11-28:** Build #253 (run `46163153606`, exact source `4d3c69eff103e655edcea7f9194ecbd7d412a152`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline. The user tested and accepted the Coelophysis chase → stop → tail-whip sequence in-game.

- Private test Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46163153606-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46163153606-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46163153606-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- Main JAR SHA-256: `67ca5a16aeac9b678e66b491411ada4bcccb16c1168225f88a84758da3bf484b`
- All-in-one JAR SHA-256: `89fab5bc4dbfe96bdd2b507c8bb67aee84e77f38c5a1dd1e173a311cc62a2b1e`

The current source contains post-Build-#253 cleanup of the rejected Coelophysis Long Fossil / ordinary Egg experiment. That cleanup and its regression test have not been covered by a new exact-HEAD build. No build was requested or triggered for this change.

**PREVIOUS BUILD RECORD — 2026-11-27:** Build #209 (run `46081186883`, source commit `6ff381b971e6fc010b9fd1dbcd0d7cef1ddf64e5`) passed its complete GitHub-hosted `windows-2022` / Java 17 pipeline and five original Coelophysis combat regressions. It predates the stop-before-strike and Hesperornis turn-smoothing changes documented below.

Last reconciled: 2026-11-29  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Authoritative donor: UP2 2.0.0, pinned source subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69 on original-mods (read-only)

This file replaces the earlier long status history. Its counts and states are current as of the reconciliation date. Resolve live main HEAD and current Actions runs before treating them as unchanged.

## New pinned-donor ports — 2026-11-29

Brontoscorpio, Rhizodus and Thylacine have now been source-integrated from the pinned UP2 2.0.0 donor subtree (`534107f09cf3b3ade3b0a29057ef3a5b63389e69`). Their Forge 1.20.1 source, entity/item/block/effect/network registrations, model layers, renderers, animations, required tags, recipes, advancements, Paleopedia entries and available donor textures are connected. The exact-HEAD GitHub Actions build is pending; do not treat compilation, client model bake or in-world behavior as accepted until their respective gates pass. See `UP3_BRONTOSCORPIO_RHIZODUS_THYLACINE_PORT_AUDIT.md`.

| Species | Source state | Important caveat |
|---|---|---|
| Brontoscorpio | Pinned-donor entity, amphibious AI, sting, Paralysis effect, model/animation/renderer, Spawn Egg and embryo pipeline source-integrated | Forge 1.20.1 adaptation replaces NeoForge-only damage and navigation APIs; exact-HEAD build, client model bake and in-world sting/AI checks pending |
| Rhizodus | Pinned-donor aquatic AI, suction attacks, three-part multipart body, model/animations/renderer, Spawn Egg and underwater roe pipeline source-integrated | Forge multipart networking and hitbox behavior require exact-HEAD build and in-world validation; donor has no natural-spawn configuration |
| Thylacine | Pinned-donor taming, owner commands/defense, prey targeting, breeding/joey behavior, model/animations/renderer, Spawn Egg and embryo pipeline source-integrated | Exact-HEAD build and in-world taming, commands, breeding, save/reload and animation checks pending; donor has no separate Paleopedia render image |

## Source-integration inventory

Eleven previously integrated species from the 34-species pinned UP2 2.0.0 donor set remain after Antarctopelta's removal. Ammonite, Cameroceras, Giant Campanile, Brontoscorpio, Rhizodus and Thylacine are additional pinned-donor source integrations; focused mollusk source corrections passed Build #190, while the three new ports are awaiting their first exact-HEAD CI run. Anurognathus is an additional historical old-future port:

| Species | Source state | Important caveat |
|---|---|---|
| Ampyx | Integrated | Runtime acceptance remains separate |
| Anurognathus | Historical `old-future-stuff` source integrated; Build #145 passed on `f6df2be`; in-world behavior accepted by user (2026-11-24) | Five archived variants, flight/landing, flee panic, daytime rest, insectivore temptation, poison immunity, emissive eyes, egg/fossil recipe and nighttime-only YAWN are integrated. The UP3 defensive extension queues a living non-allied attacker, climbs about 15 blocks while offsetting about 3 blocks, dives at the attacker, performs the existing 1 HP HISS/BITE response within 2.5 blocks, then requests existing panic escape; it does not acquire a persistent combat target. Night-only idle-YAWN uses a 1-in-30,000 random chance per eligible grounded and stationary tick; there is no daytime YAWN because the mob rests during the day. The old donor hive, tame and hunting systems are absent/incomplete. The user confirmed the final in-game behavior works correctly; dedicated-server smoke is not separately recorded. |
| Arthropleura | Donor multipart movement and spacing restored; exact-HEAD Build #158 passed with the egg-hatch fallback; in-world runtime acceptance pending | Segment creation uses the original 0.9 × scale offset; runtime following uses the donor's smoothed-speed, acceleration and index-dependent 1.35 × scale algorithm. The shared egg path runs an idempotent initialization fallback before insertion when the normal Forge finalization hook leaves no pending segments. Original segment rotation and collision dimensions remain intact. Dedicated-server, client model-layer bake, full-chain hatching, five-variant rendering and riding/AI acceptance remain open |
| Aquilolamna | Integrated | Donor-derived swimming controller; runtime movement QA remains |
| Ammonite | Schooling/bucket corrections passed Build #190; variants still reported broken by user | Five models and a variant-aware renderer exist, but the target tree and pinned old-main donor have no Ammonite mob_variant JSON entries. Compare variant selection/NBT/rendering to the user's latest working Minecraft 1.20.1 JAR before changing it |
| Cameroceras | Donor startup cooldown corrections passed Build #190 | Initial crawl and rocket cooldowns use donor ranges; movement and rocket runtime acceptance remain open |
| Giant Campanile | Multipart interaction/helper corrections passed Build #190 | Four shell parts restore parent interaction forwarding, collision/push/culling/pick behaviour; shell hits remain sound-only as in donor; multiplayer and in-world checks remain open |
| Cryptoclidus | Integrated; source/build/resource gates passed | Corrected body/glow atlas, renderer-layer wiring and post-package PNG checks passed in builds #19/#21; client rendering and dedicated-server runtime acceptance remain open |
| Hesperornis | Historical entity/model/animation integration and acquisition extension; orange-default/red records; erroneous 10-degree land-turn cap reverted to standard controller; exact-HEAD Build #231 passed | Build #231 verifies source, resources and packaging. In-world ground pathing, swimming, egg throw/impact and variant selection still need testing. The egg is projectile-only, not placeable |
| Hynerpeton | Integrated; empty push/knockback overrides removed in `bfc603b` | Inherited vanilla pushing and hit knockback are restored outside sitting state; raft egg, bucket and reduced water speed are source-integrated; runtime QA remains |
| Lorrainosaurus | Integrated | Texture client-confirmed; land pursuit/swimming/combat checks remain |
| Nihohae | Integrated | Runtime behavior/acquisition checks remain |
| Pachyrhinosaurus | Pinned-donor mob source integrated; UP3-only Nose Bump Fossil → placed egg revival extension added (2026-11-25); three developer-supplied hatch textures passed exact-HEAD Build #164 | Egg rendering/hatching, Transmogrifier interaction, headbutt, herd/baby AI, swimming, breeding, sounds and save/reload need in-game acceptance |
| Saltopus | Integrated | Runtime movement/navigation QA remains |
| Coelophysis | Historical `old-future-stuff` source integrated; development temporarily paused after the user accepted the Build #253 chase/stop/tail-whip sequence | Entity/model/renderer/animations, attributes and Spawn Egg remain. All seven original animation definitions and tail-whip keyframes are preserved. The custom Long Fossil, ordinary throwable Coelophysis Egg, Transmogrifier recipe, projectile registration and renderer were removed at the developer's request. Keep the mob and Spawn Egg; do not resume work until explicitly requested. See `UP3_COELOPHYSIS_COMBAT_AUDIT.md` and `UP3_COELOPHYSIS_REVIVAL_AUDIT.md`. |
| Setapedites | Integrated | Runtime movement/render QA remains |
| Brontoscorpio | Pinned UP2 2.0.0 source-integrated; exact-HEAD CI pending | Amphibious behavior, sting/Paralysis, model, animation, renderer, Spawn Egg and embryo are connected. Verify effect timing, movement restriction and model bake in Forge 1.20.1. |
| Rhizodus | Pinned UP2 2.0.0 source-integrated; exact-HEAD CI pending | Aquatic AI, suction attack, three multipart hitboxes, model/animations/renderer, Spawn Egg and underwater roe are connected. Verify multipart packets, collisions, hit forwarding, roe hatching and size stages in-world. |
| Thylacine | Pinned UP2 2.0.0 source-integrated; exact-HEAD CI pending | Taming, owner commands/defense, prey targeting, breeding/joey, model/animations/renderer, Spawn Egg and embryo are connected. Verify ownership, commands, breeding, baby stages, save/reload and rendering in-world. |

This is a **source-integrated count**, not a count of species with every runtime gate complete. Anurognathus is a separate historical-archive port, outside the 34-species pinned-donor denominator. Its in-world behavior was accepted by the user on 2026-11-24; dedicated-server smoke has not been separately recorded.

Coelophysis remains source-integrated but is temporarily paused; do not remove it or resume development until explicitly requested. Austroraptor is also paused, outside the current 19-species source-integration roster, after being removed from the active integration queue because of persistent 360-degree wandering/turning behavior; Anurognathus was selected as its replacement port. Do not reactivate Austroraptor implicitly. Bananogmius is excluded because no usable complete implementation is available to port. Dimorphodon is deferred until the developer supplies the existing working 1.20.1 source, and Eryon remains retired. The current counts and reasons are recorded in `UP3_PROJECT_PROGRESS.md`. See `UP3_NEXT_PRIORITY.md`. `arthropleura_part` is a multipart helper entity, not a separate species. Dire Wolf and Grug remain removed.

## Current exact build state

**Build #190 passed on exact source HEAD `fb9cb77e1e6aae25622721ba4b04c637d8741b26`** (run `45866956045`) using GitHub-hosted `windows-2022` / Java 17. It passed pinned donor identity, asset restoration, strict model/renderer/atlas/UV parity, DataGen/generated-resource verification, strict JSON/model/sound validation, exact ModelPart UV audit, Forge compilation, JAR integrity/checksums, Actions artifact upload and private Release publication.

- Actions run: [Build #190](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45866956045).
- Private Release: [UP3 Forge 1.20.1 test build #190](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45866956045-attempt-1).
- Main JAR SHA-256: `455e56415cc3c773fd9d9679d6df683aeddcd5c451619db435e905c59d44e951`.
- All-in-one JAR SHA-256: `963fb726d4500021abf1282ae431ca6ee0ebf3c4a1c640a8352eeda9d9dcad10`.

The Hesperornis acquisition extension is newer than Build #190 and remains pending its exact-HEAD build. This build state does not imply client, dedicated-server or in-world acceptance.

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

