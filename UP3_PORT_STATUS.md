**CURRENT CORRECTION — 2026-11-26:** Full static audit is recorded in UP3_MOB_CONTENT_AUDIT.md. There are 49 active registered mob entity types; all 49 have entity source, attributes and renderer registrations. There are 71 registered model layers, 64 animation Java files, 320 mob texture PNGs, 333 custom sound files and 209 registered sound events with 209 source-provider definitions. Content inventory: 27 egg/roe/sac blocks, 12 non-block egg/embryo items, 49 Spawn Eggs, 58 fossil items, 59 Transmogrification recipe calls and 35 target Paleopedia pages. All active Spawn Eggs, egg/embryo items, fossils and clutch blocks are exposed in the Creative Tab. All 27 clutch blocks have blockstates, resolved model assets, loot handling and era tags. Ammonite/Cameroceras/Giant Campanile now have clutch models, loot and Creative Tab entries. Antarctopelta and its exclusive Snow Shovel Fossil plus dangling egg/render/loot/sound/language references are removed; the current tree has no Antarctopelta or Snow Shovel file paths. Eryon remains dormant and incomplete: it has a target WIP visual/source bundle but no active registration/goals and no authoritative entity/model/renderer/animation source in pinned old-main or historical old-future-stuff; its target placeholder still cross-references Hibbertopterus and Lystrosaurus. Build #184 passed the strict model/renderer/atlas/UV source-pair gate but failed compileJava during runData with 22 diagnostics; branch fix/build184-forge-api contains targeted repairs, not yet compile-verified.

Last reconciled: 2026-11-26  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Authoritative donor: UP2 2.0.0, pinned source subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69 on original-mods (read-only)

This file replaces the earlier long status history. Its counts and states are current as of the reconciliation date. Resolve live main HEAD and current Actions runs before treating them as unchanged.

## Source-integration inventory

Eleven previously integrated species from the 34-species pinned UP2 2.0.0 donor set remain after Antarctopelta's removal. Ammonite, Cameroceras and Giant Campanile are three additional source integrations from the pinned donor, pending exact-HEAD build verification. Anurognathus is an additional historical old-future port:

| Species | Source state | Important caveat |
|---|---|---|
| Ampyx | Integrated | Runtime acceptance remains separate |
| Anurognathus | Historical `old-future-stuff` source integrated; Build #145 passed on `f6df2be`; in-world behavior accepted by user (2026-11-24) | Five archived variants, flight/landing, flee panic, daytime rest, insectivore temptation, poison immunity, emissive eyes, egg/fossil recipe and nighttime-only YAWN are integrated. The UP3 defensive extension queues a living non-allied attacker, climbs about 15 blocks while offsetting about 3 blocks, dives at the attacker, performs the existing 1 HP HISS/BITE response within 2.5 blocks, then requests existing panic escape; it does not acquire a persistent combat target. Night-only idle-YAWN uses a 1-in-30,000 random chance per eligible grounded and stationary tick; there is no daytime YAWN because the mob rests during the day. The old donor hive, tame and hunting systems are absent/incomplete. The user confirmed the final in-game behavior works correctly; dedicated-server smoke is not separately recorded. |
| Arthropleura | Donor multipart movement and spacing restored; exact-HEAD Build #158 passed with the egg-hatch fallback; in-world runtime acceptance pending | Segment creation uses the original 0.9 × scale offset; runtime following uses the donor's smoothed-speed, acceleration and index-dependent 1.35 × scale algorithm. The shared egg path runs an idempotent initialization fallback before insertion when the normal Forge finalization hook leaves no pending segments. Original segment rotation and collision dimensions remain intact. Dedicated-server, client model-layer bake, full-chain hatching, five-variant rendering and riding/AI acceptance remain open |
| Aquilolamna | Integrated | Donor-derived swimming controller; runtime movement QA remains |
| Ammonite | Source-integrated; compile repair committed, exact-HEAD build pending | Entity, hide behavior, schooling, model, animation, renderer, variants and donor assets are present; client rendering and in-world behavior remain unverified |
| Cameroceras | Source-integrated; exact-HEAD build pending | Entity, swimming/crawling/rocket behavior, model, animations, renderer and donor assets are present; runtime acceptance remains open |
| Giant Campanile | Source-integrated; multipart compile repair committed, exact-HEAD build pending | Four shell parts, model, animations, renderer, content registrations and hit-sound packet are present; multipart client/server synchronization and damage behavior remain unverified |
| Cryptoclidus | Integrated; source/build/resource gates passed | Corrected body/glow atlas, renderer-layer wiring and post-package PNG checks passed in builds #19/#21; client rendering and dedicated-server runtime acceptance remain open |
| Hesperornis | Integrated | Runtime movement/attack QA remains |
| Hynerpeton | Integrated; empty push/knockback overrides removed in `bfc603b` | Inherited vanilla pushing and hit knockback are restored outside sitting state; raft egg, bucket and reduced water speed are source-integrated; runtime QA remains |
| Lorrainosaurus | Integrated | Texture client-confirmed; land pursuit/swimming/combat checks remain |
| Nihohae | Integrated | Runtime behavior/acquisition checks remain |
| Pachyrhinosaurus | Pinned-donor mob source integrated; UP3-only Nose Bump Fossil → placed egg revival extension added (2026-11-25); three developer-supplied hatch textures passed exact-HEAD Build #164 | Egg rendering/hatching, Transmogrifier interaction, headbutt, herd/baby AI, swimming, breeding, sounds and save/reload need in-game acceptance |
| Saltopus | Integrated | Runtime movement/navigation QA remains |
| Setapedites | Integrated | Runtime movement/render QA remains |

This is a **source-integrated count**, not a count of species with every runtime gate complete. Anurognathus is a separate historical-archive port, outside the 34-species pinned-donor denominator. Its in-world behavior was accepted by the user on 2026-11-24; dedicated-server smoke has not been separately recorded.

A long fixed future-species backlog is intentionally no longer maintained. The active sequence is Eryon, then Coelophysis, then Bananogmius; the last two are sourced from the separately documented historical `old-future-stuff` archive after confirming complete entity/model/renderer/animation bundles. See `UP3_NEXT_PRIORITY.md`. `arthropleura_part` is a multipart helper entity, not a separate species. Austroraptor, Dire Wolf and Grug remain removed.

## Current exact build state

**Build #158 passed on exact source HEAD `bcb6f2349944ab0f27f52bc4e2285910b4411418`** (run `45491828173`) using GitHub-hosted `windows-2022` / Java 17. It passed pinned donor identity, asset restoration, strict source/model/renderer/atlas/UV parity, DataGen/generated-resource verification, strict JSON/model/sound validation, exact ModelPart UV audit, Forge compilation, JAR integrity/checksums, Actions artifact upload and private Release publication. This build includes the Arthropleura egg-hatch fallback and the source-integrated Pachyrhinosaurus. Their in-world runtime acceptance remains separate and has not been inferred from CI.

- Actions run: [Build #158](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45491828173).
- Private Release: [UP3 Forge 1.20.1 test build #158](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45491828173-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45491828173-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar) — SHA-256 `b3744a708f4becaa0ff70f3a40e2418116a161ed777fe2557c517469a002ee64`.
- All-in-one JAR: [Unusual-Prehistory-2-1.20.1-1.4.3-all.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45491828173-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar) — SHA-256 `a979e58e2a6df917315b801e5a2324d0ec7120240e40100c731f8ceb72c99723`.
- Checksums: [DISTRIBUTABLE_SHA256SUMS.txt](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45491828173-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt).
- Supporting model/renderer report: [MODEL_TEXTURE_PAIR_AUDIT.json](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45491828173-attempt-1/MODEL_TEXTURE_PAIR_AUDIT.json).

Build #145 remains the exact-HEAD evidence for Anurognathus and its separate in-world confirmation; it is not the latest repository build.

Dedicated-server startup remains a separate acceptance gate where no explicit server-side smoke result has been recorded; client/in-world acceptance is tracked per species and is not inferred from a build.

## Full mob/content audit

See `UP3_MOB_CONTENT_AUDIT.md` for the complete 49-type inventory and source/registration/model/renderer/animation/texture/audio/egg-roe-sac/fossil/recipe/tag/Creative Tab/Paleopedia checks, plus the Eryon blocker and removed Antarctopelta content.

## Current interrupted additions — Ammonite, Cameroceras and Giant Campanile

The three entities, models, animations, renderers, Forge registrations and donor assets are source-integrated. Their clutch blockstates/models, loot-table behavior and Creative Tab entries were added in later focused commits. The Giant Campanile-specific donor `RandomUnderwaterSitGoal` was restored after Build #177 exposed the missing class. The Ammonite package/API and Giant Campanile Forge 1.20.1 API/multipart-packet repairs are also published.

Build #184 (run 45710110180, exact HEAD 2d7808d5a9a1264187e386c3f3aa9bbc208a540e) passed pinned donor identity, asset restoration and strict model/renderer/atlas/UV source-pair validation, then failed compileJava during runData with 22 diagnostics. DataGen did not complete; strict resource validation, final UV audit, JAR integrity and Release publication did not run. The branch fix/build184-forge-api contains focused target API and stale-reference repairs for all diagnostic groups, but these are not compile-verified. A fresh exact-HEAD workflow is required before the three mollusks count as build-accepted.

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

