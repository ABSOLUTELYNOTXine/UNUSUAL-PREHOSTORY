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
| Cryptoclidus | Integrated | Current build failed at compileJava; see below |
| Hesperornis | Integrated | Runtime movement/attack QA remains |
| Hynerpeton | Integrated | Raft egg, bucket and reduced water speed are source-integrated; runtime QA remains |
| Lorrainosaurus | Integrated | Texture client-confirmed; land pursuit/swimming/combat checks remain |
| Nihohae | Integrated | Runtime behavior/acquisition checks remain |
| Saltopus | Integrated | Runtime movement/navigation QA remains |
| Setapedites | Integrated | Runtime movement/render QA remains |

This is a **source-integrated count**, not a verified, released or runtime-accepted count. Do not relabel it as 10/34 verified.

The 23 not-yet-ported donor species are listed in UP3_NEXT_PRIORITY.md. Austroraptor is first after Cryptoclidus; the other 22 follow. arthropleura_part and austroraptor_egg are supporting entities, not species. Dire Wolf and Grug are intentionally removed and must not be restored.

## Current exact build state

<badge>Source baseline</badge>

The source tree inspected before documentation cleanup was main commit a67862b95a836c582b90e527d05491e246b7eaff. Documentation-only commits follow it; they do not change code, assets, resources, build scripts or workflows.

<badge color="danger">Latest downloadable test build failed</badge>

- Workflow: UP3 Forge downloadable test build
- Run: 45015849915
- Tested source HEAD: a67862b95a836c582b90e527d05491e246b7eaff
- Result: failure at compileJava
- No fresh distributable JAR or release was published.

Compiler diagnostics:
1. Cryptoclidus.java imports SmoothAnimationState from the wrong package; the existing target class is com.barlinc.unusual_prehistory.utils.SmoothAnimationState.
2. Cryptoclidus.java uses donor PathType; Forge 1.20.1 uses BlockPathTypes.
3. CryptoclidusGlowLayer.java imports UP2ColorUtils, which does not exist in the target.

These three causes produced five unresolved-symbol errors. The workflow's runData task also stopped because compileJava failed in its task graph. Do not describe this as a DataGen JSON/resource failure.

The previous successful Lorrainosaurus downloadable build (run 45013454622) tested earlier source commit 43efb0cb23d8504f489c7aa33ac4861e366e082d. It does not verify the later Cryptoclidus additions or current main HEAD.

## Cryptoclidus

Entity, species behavior, model/animation, renderer and glow layer, entity/item/sound registrations, attributes, spawn egg, Cryptic Fossil, embryo, tags, recipe, advancements, Paleopedia, language entries and donor audio/visual assets are present in source.

Its full source/resource build acceptance is still open. Fix the compiler errors above, inspect for additional Forge 1.20.1 mapping issues, then run the full downloadable test workflow on exact current HEAD. Do not mark the species complete until the client/server and in-world tests also pass. Detailed inventory: UP3_CRYPTOCLIDUS_PORT_AUDIT.md.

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