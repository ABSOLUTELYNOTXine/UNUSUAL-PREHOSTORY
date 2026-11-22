# UP3 current port status

Last reconciled: 2026-11-22  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Working branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Authoritative donor: UP2 2.0.0, pinned source subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69 on original-mods (read-only)

This file replaces the earlier long status history. Its counts and states are current as of the reconciliation date. Resolve live main HEAD and current Actions runs before treating them as unchanged.

## Source-integration inventory

Ten of the 34 new UP2 2.0.0 donor species have source integrations in the target:

| Species | Source state | Important caveat |
|---|---|---|
| Ampyx | Integrated | Runtime acceptance remains separate |
| Antarctopelta | Integrated | Hit response needs in-game test; no donor melee retaliation goal |
| Aquilolamna | Integrated | Donor-derived swimming controller; runtime movement QA remains |
| Cryptoclidus | Integrated | Body/glow atlas corrected from the pinned independent UP2 2.0.0 source; strict model/renderer/atlas gate pending new CI run; client visual acceptance remains open |
| Hesperornis | Integrated | Runtime movement/attack QA remains |
| Hynerpeton | Integrated | Raft egg, bucket and reduced water speed are source-integrated; runtime QA remains |
| Lorrainosaurus | Integrated | Texture client-confirmed; land pursuit/swimming/combat checks remain |
| Nihohae | Integrated | Runtime behavior/acquisition checks remain |
| Saltopus | Integrated | Runtime movement/navigation QA remains |
| Setapedites | Integrated | Runtime movement/render QA remains |

This is a **source-integrated count**, not a verified, released or runtime-accepted count. Do not relabel it as 10/34 verified.

The 23 not-yet-ported donor species are listed in UP3_NEXT_PRIORITY.md. Austroraptor is first after Cryptoclidus; the other 22 follow. arthropleura_part and austroraptor_egg are supporting entities, not species. Dire Wolf and Grug are intentionally removed and must not be restored.

## Current exact build state

**Latest downloadable test build: SUCCESS (#17), but it predates the corrected Cryptoclidus atlas pair and strict model/texture gate.**

- Run: `45023962694` (#17)
- Tested source HEAD: `7f92de13cda0269a6a3563248f9400d5e2c31dfc`
- Runner: GitHub-hosted `windows-2022`
- Result: Java 17 Forge build, DataGen, generated-resource checks, broad UV diagnostics, AP compatibility compile, JAR inspection, checksums and private Release publication succeeded.
- The build did not establish in-game rendering correctness and packaged the previous Cryptoclidus body/glow atlas pair.
- The next source commit adds the independently pinned Cryptoclidus body/glow pair and a strict per-species model/renderer/atlas gate. The updated workflow automatically runs on those source/tool/workflow changes; its exact run and artifact must be checked before accepting the new source state.


## Cryptoclidus

Entity behavior, model/animation, renderer/glow layer, registrations, attributes, spawn egg, Cryptic Fossil, embryo, tags, recipe, advancements, Paleopedia, language entries and donor audio/visual assets are source-integrated. Corrected source has been pushed and is being tested in run `45022664146`; verify the run and exact Release assets before accepting the build.

The donor has a spawn egg and `cryptoclidus_embryo` revival item, not a placed egg block or throwable egg entity. Its four Mesozoic fossil archaeology rarity tables omit `cryptic_fossil`; do not invent an archaeology loot weight during this species pass.

Dedicated-server, client model-bake, visual and in-world behavior acceptance remain separate. Detailed inventory: UP3_CRYPTOCLIDUS_PORT_AUDIT.md.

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