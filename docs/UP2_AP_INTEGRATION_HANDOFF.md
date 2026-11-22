# Average Prehistory integration — deferred handoff

Last reviewed: 2026-11-22

**AP integration is not active. Do not start this work until the UP2 2.0.0 Forge 1.20.1 port is complete/stable and the developer explicitly authorizes AP integration.**

## Current source boundaries

- Active implementation: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY, branch main.
- UP2 2.0.0 donor and AP source reference: branch original-mods, read-only.
- AP source root: original-mods/Average-Prehistory-main/.
- Target platform: Minecraft 1.20.1, Forge 47.x, Java 17.
- The current project's CI runners must be GitHub-hosted windows-2022 only. Bash steps use shell: bash. No Ubuntu, Linux, WSL2, self-hosted or local runner infrastructure.

## AP provenance and compatibility notes

AP 1.0.0 is a Forge 1.20.1 addon using mod ID average_prehistory and package root com.platypushasnohat.average_prehistory. Its original dependency targets UP2 1.3.0, not the current UP2 1.4.3 Forge template or the completed future UP3 API. Do not assume it compiles unchanged against UP3.

AP contains three creature implementations: Mosasaurus, Triceratops and Tyrannosaurus, together with models, renderers, animations, goals, registrations, effects and other integration dependencies.

The final project is intended to be one combined mod, not a separately shipped AP dependency. Preserve the AP resource namespace average_prehistory unless the developer explicitly changes that design.

The legacy UP2 Mosasaurus implementation has been removed from the active target. The later AP Mosasaurus, if integrated, belongs under average_prehistory:mosasaurus. Do not restore unusual_prehistory:mosasaurus.

Potential integration conflicts documented in UP3_AP_INTEGRATION_PREP.md include pose registration/mixins, network packets, shared mob bases, movement/riding controls, renderers, registries, effects and event wiring. Treat those as an audit checklist only; recheck every item against the live target when AP work is explicitly authorized.

## Current action

No AP code, resources, registries or donor files should be changed now. Continue the current UP2 migration order in UP3_NEXT_PRIORITY.md and follow AI_START_HERE.md.