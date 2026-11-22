# UP3 current port status

Last reconciled: 2026-11-22  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Authoritative donor: UP2 2.0.0, pinned source subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69 on original-mods (read-only)

This file replaces the earlier long status history. Its counts and states are current as of the reconciliation date. Resolve live main HEAD and current Actions runs before treating them as unchanged.

## Source-integration inventory

Eleven of the 34 new UP2 2.0.0 donor species have source integrations in the target:

| Species | Source state | Important caveat |
|---|---|---|
| Ampyx | Integrated | Runtime acceptance remains separate |
| Antarctopelta | Integrated | Hit response needs in-game test; no donor melee retaliation goal |
| Austroraptor | Build #27 passed; follow-up yaw fix pending build | Build #27 verified the earlier source; `main` now has a species-local heading stabilizer for the reported full-turn swings. The newer source has not yet passed an exact-HEAD build or in-world acceptance |
| Aquilolamna | Integrated | Donor-derived swimming controller; runtime movement QA remains |
| Cryptoclidus | Integrated | Body/glow atlas corrected from the pinned independent UP2 2.0.0 source; strict model/renderer/atlas gate pending new CI run; client visual acceptance remains open |
| Hesperornis | Integrated | Runtime movement/attack QA remains |
| Hynerpeton | Integrated | Raft egg, bucket and reduced water speed are source-integrated; runtime QA remains |
| Lorrainosaurus | Integrated | Texture client-confirmed; land pursuit/swimming/combat checks remain |
| Nihohae | Integrated | Runtime behavior/acquisition checks remain |
| Saltopus | Integrated | Runtime movement/navigation QA remains |
| Setapedites | Integrated | Runtime movement/render QA remains |

This is a **source-integrated count**, not a runtime-accepted count. Austroraptor is the first current species in this batch with an exact-HEAD downloadable test build; do not infer runtime acceptance for it or the other species.

The 22 not-yet-ported donor species are listed in UP3_NEXT_PRIORITY.md. Austroraptor has moved into source integration and is no longer counted among the remaining species. arthropleura_part and austroraptor_egg are supporting entities, not species. Dire Wolf and Grug are intentionally removed and must not be restored.

## Current exact build state

**Latest downloadable test build: SUCCESS (#27); exact-HEAD Austroraptor port and all strict verification/package gates passed.**

- Run: `45043892836` (#27)
- Tested source HEAD: `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`
- Runner: GitHub-hosted `windows-2022`; Java 17.
- Result: all 27 workflow steps succeeded. Pinned donor subtree identity, exact restoration of all 17 Austroraptor binary assets, strict model/renderer/atlas/UV source-pair tests, DataGen and generated-resource verification, strict target JSON/model/sound validation, exact ModelPart UV audit, Forge build, AP compatibility compile, distributable JAR inspection, SHA-256 generation, artifact upload and private Release publication all succeeded.
- Exact private Release: [UP3 Forge 1.20.1 test build #27](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45043892836-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45043892836-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar), 21,082,682 bytes; SHA-256 `1c8f7c39571aaf5e99b03bf199a6258da8941dba774842551b1930b1ed1e2091`.
- `Unusual-Prehistory-2-1.20.1-1.4.3-all.jar`, `DISTRIBUTABLE_SHA256SUMS.txt`, `MODEL_TEXTURE_PAIR_AUDIT.json`, `UV_AUDIT.csv`, `UV_AUDIT.json` and `UP3_UV_MAPPING_RULES.md` are also attached to the Release.
- The artifact bundle uploaded to Actions is `UP3-Forge-1.20.1-27` (59,379,538 bytes; expires 2026-12-06).
- This is build/package verification, not runtime acceptance. Dedicated-server startup, Forge client/model bake, visible texture alignment and the in-world behavior matrix remain open.

Build #21 (run `45033353207`) additionally passed the strict renderer-layer wiring and packaged-texture byte checks on source commit `6827c16822962bce65088b3d61bd817dc87d39ba`. It predates Austroraptor. This proves the checked source/resource pairing and packaging on those commits. It does not prove dedicated-server startup, client model bake or correct visual appearance in Minecraft. Those remain separate runtime acceptance gates.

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
