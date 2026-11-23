# UP3 current port status

**CURRENT CORRECTION — 2026-11-24:** Austroraptor's Build #133 passed compilation/package checks, but the user reports ordinary wandering remains faulty in game. The earlier removal of `AustroraptorMoveControl` was not a demonstrated fix for wandering without a target: its previous no-target branch already called `super.rotateBody()`. Keep runtime acceptance open and root cause unresolved. Anurognathus findings in the intake document apply only to the published pinned donor; a separate unpublished file exists according to the user and remains uninspected.


Last reconciled: 2026-11-23  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Authoritative donor: UP2 2.0.0, pinned source subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69 on original-mods (read-only)

This file replaces the earlier long status history. Its counts and states are current as of the reconciliation date. Resolve live main HEAD and current Actions runs before treating them as unchanged.

## Source-integration inventory

Twelve of the 34 new UP2 2.0.0 donor species have source integrations in the target:

| Species | Source state | Important caveat |
|---|---|---|
| Ampyx | Integrated | Runtime acceptance remains separate |
| Antarctopelta | Integrated | Hit response needs in-game test; no donor melee retaliation goal |
| Austroraptor | Build #133 source/build/package gates passed; ordinary wandering still reported faulty in game; root cause unresolved | The previous local controller's no-target branch already called `super.rotateBody()`, so its removal was not a demonstrated free-wander fix. Static source checks show donor-equivalent wander sampling, waypoint yaw and amphibious navigation after API mapping. Diagnose actual path nodes, replanning and body/head/entity yaw before another code change. Dedicated-server/client/render/full behavior QA remains open |
| Arthropleura | Donor multipart movement and spacing restored; latest exact-HEAD Build #133 CI/JAR gates passed; in-world runtime acceptance pending | Segment creation uses the original 0.9 × scale offset; runtime following uses the donor's smoothed-speed, acceleration and index-dependent 1.35 × scale algorithm. Original segment rotation and Build #79 collision dimensions remain intact. Dedicated-server, client model-layer bake, segment lifecycle and in-world multipart/riding/AI/render acceptance remain open |
| Aquilolamna | Integrated | Donor-derived swimming controller; runtime movement QA remains |
| Cryptoclidus | Integrated; source/build/resource gates passed | Corrected body/glow atlas, renderer-layer wiring and post-package PNG checks passed in builds #19/#21; client rendering and dedicated-server runtime acceptance remain open |
| Hesperornis | Integrated | Runtime movement/attack QA remains |
| Hynerpeton | Integrated | Raft egg, bucket and reduced water speed are source-integrated; runtime QA remains |
| Lorrainosaurus | Integrated | Texture client-confirmed; land pursuit/swimming/combat checks remain |
| Nihohae | Integrated | Runtime behavior/acquisition checks remain |
| Saltopus | Integrated | Runtime movement/navigation QA remains |
| Setapedites | Integrated | Runtime movement/render QA remains |

This is a **source-integrated count**, not a count of species with every runtime gate complete. Build #133 passed compile/package gates, but the user reports Austroraptor's ordinary wandering still fails in game. The local-controller removal was not a demonstrated cause or fix for un-targeted wandering; root cause and runtime acceptance remain open.

The 21 not-yet-ported donor species are listed in UP3_NEXT_PRIORITY.md. Austroraptor has moved into source integration and is no longer counted among the remaining species. arthropleura_part and austroraptor_egg are supporting entities, not species. Dire Wolf and Grug are intentionally removed and must not be restored.

## Current exact build state

**Latest successful downloadable build: #133.**

- Run: `45281824479` (#133)
- Tested source HEAD: `fd22b720189b0dd22d19f1458f96136379aaa4f3`
- Runner: GitHub-hosted `windows-2022`; Java 17.
- Result: pinned donor identity; Austroraptor donor-asset restore; strict model/renderer/atlas/UV source-pair gate; Forge DataGen/generated-resource checks; strict JSON/model/sound validation; exact ModelPart UV audit; Forge build; distributable JAR inspection/checksums; Actions artifact upload; private Release publication.
- Private Release: [UP3 Forge 1.20.1 test build #133](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45281824479-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45281824479-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- All-in-one JAR: [Unusual-Prehistory-2-1.20.1-1.4.3-all.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45281824479-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar).

Build/package verification does not imply runtime acceptance. Arthropleura dedicated-server startup, root/part synchronization and save/reload, client model-layer bake/rendering, variants, animations, riding and in-world AI remain untested. Austroraptor's 2026-11-24 source correction removes the leftover species-local target-yaw MoveControl, so movement now inherits the donor waypoint controller; exact-HEAD Build #133 passed, while in-game movement verification is pending. Its separate dedicated-server, client rendering, animation and full interaction checks also remain incomplete. Cryptoclidus client/server runtime acceptance also remains open.

## Arthropleura

The root entity and all segment sources are integrated against the pinned UP2 2.0.0 donor. Manual parity comparison after the explicitly documented Forge 1.20.1/base-class normalizations matched: `Arthropleura.java`, `ArthropleuraPart.java`, Head/Body/Tail models, full animation file, root and segment renderers, rider layer and `SaddlelessItemBasedSteering`.

- Five variant textures, all three donor model layers, separate root/part renderers, rider overlay and segment texture selection are present.
- The Forge target registers the root and segment entity types, attributes, model layers/renderers, Spawn Egg, Forcipule Fossil and Brown Mushroom on a Stick. Detritivore diet, temptation, carry-exclusion and Paleozoic entity tags are connected.
- All 19 donor visual/audio/egg-art resources are locked by Git blob ID/size and restored through the Windows CI helper.
- Paleopedia entry now uses a revivable presentation with the existing Forcipule Fossil, new egg item and rider-control feature callouts.
- Donor boundary: the pinned UP2 2.0.0 source still only registers a Spawn Egg and Forcipule Fossil; the two `arthropleura_eggs.png` files are orphan artwork there. UP3 now has an explicit, separately documented extension: existing `forcipule_fossil` -> `arthropleura_eggs` in the Transmogrifier, a normal ground EggBlock on soil/grass/moss/Mossy Dirt (not stone), Paleozoic egg tag, revival advancement and revivable Paleopedia. No existing Fossil ID was renamed; no natural-spawn registration was added.
- **Exact-HEAD CI and packaged JAR verification passed in Build #79** (run `45079994139`, source HEAD `d543e1868092f81f7fac3d47840a8a0d431b3add`). Dedicated-server startup, client layer bake/rendering and in-world behavior remain pending. No runtime acceptance is inferred.

See `UP3_ARTHROPLEURA_PORT_AUDIT.md` for the complete source/content comparison and `UP3_RUNTIME_AUDIT_TASKS.md` for acceptance tests.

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
- The five Antarctopelta egg PNGs in the donor are orphaned assets; the donor has no egg item/block registration or egg lifecycle. Do not port an invented Antarctopelta egg.
- Donor absences must remain absent: no invented fossils, laid eggs, drops, loot, recipes, sounds or natural-spawn rules.
- UP3 uses the existing Unusual Prehistory creative tab; acquisition items should be placed in their correct item groups without mixing fossils, spawn eggs and embryos.

## AP and archaeology

AP integration is deferred until UP2 2.0.0 parity/stability and explicit developer approval.

Archaeology is the final migration task and is limited to loot tables for existing archaeology content. Structures, brushable blocks, reveal blocks and brush interaction are out of scope unless the developer changes the scope.

## Build policy

GitHub Actions must run on GitHub-hosted windows-2022 only. Use Bash with shell: bash; PowerShell only for Windows-specific process control. Never use Ubuntu/Linux, WSL2, self-hosted runners or local runner infrastructure.

A build verifies only the code/resource steps that actually ran. Dedicated-server smoke, client model bake, visual inspection and in-world behavior are separate acceptance gates. When a fresh build publishes successfully, report the direct JAR Release asset link, not merely the Actions page.

### Austroraptor build #22 and #23 notes

Build #22 (run `45039551968`, source `7eff16a52eae7867aeb2e4e1f844f5eeb5d8390a`) stopped in asset-restoration preflight because the script compared a Git blob SHA-1 against a calculated SHA-256. The algorithm was corrected in commit `f8c649368429cae642f73f69dd949d9814ad96a8`: the restore script now computes the Git blob object ID and also reports normal SHA-256 values.

Build #23 (run `45039831283`, source `f8c649368429cae642f73f69dd949d9814ad96a8`) passed both restore-script unit tests but stopped on the pinned `idle4.ogg` lock entry. The entry contained a 39-character value (`5ad22aac89d40375e5130590e291d0ecca07486`); the pinned donor tree confirms the correct 40-character Git blob ID is `5ad22aac89d40375e5130590ce291d0ecca07486` and the file size is 10,535 bytes. The donor file itself is correct; this was a one-character transcription error in the lock. The fix validates lock ID shape and adds a regression test covering every asset entry.

Standalone UV audit #11 (run `45039831290`) passed on that same pre-fix source commit. Build #23 failed before the strict model/renderer/atlas gate, DataGen, JSON/resource checks or Forge compilation. Therefore Austroraptor is still not build-verified. A fresh exact-HEAD Windows-hosted build is required after the lock correction.

### Austroraptor compile findings

Build #24 (run `45042302941`, source commit `b5e8fed7ab7c1a6d0e77b3ba023443ada8329fa6`) passed asset restoration and strict model/renderer/atlas/UV pairing, then failed at `compileJava` with four API mismatch groups. This source update applies Forge 1.20.1 equivalents for step-height addition, the shears tag, loot-table ResourceLocation lookup and ItemEntity random access. No build success is inferred from UV success.
