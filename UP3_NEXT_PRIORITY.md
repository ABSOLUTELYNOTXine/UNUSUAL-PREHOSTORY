# UP3 current work order

Last reconciled: 2026-11-26  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Fossilized Footprint tooltip.** The explanatory sentence is removed; the age line remains plain, non-italic gray text. Source change is committed; exact-HEAD CI and in-game verification are pending.
2. **Tranquility shader.** The pinned original post-chain JSON and Forge 1.20.1 client load/unload path have been restored. Exact-HEAD CI and in-game effect verification are pending.
3. **Ammonite variants.** User reports they still do not work. The current source has five models and a variant-aware renderer, but there are no Ammonite mob-variant JSON entries in the target tree or pinned old-main donor. Do not guess at variant selection or create speculative data. Compare against the user's latest working Minecraft 1.20.1 JAR.
4. **Hesperornis variants.** User reports red/orange variants do not work. No Hesperornis mob-variant JSON records exist in pinned old-main or historical old-future source. Compare variant state, NBT and rendering against the user's latest working Minecraft 1.20.1 JAR.
5. **Hesperornis Egg placement.** Current UP3 registers the egg as a plain item, and the original archives only prove the egg PNG exists. User reports the item cannot be placed. Inspect the intended 1.20.1 behavior in the user's working JAR before implementing the correct placeable egg behavior. Do not substitute an invented hatch lifecycle.

## Explicit species decisions

- **Coelophysis — retired from the active sequence by the user.** Build #194 remains a historical successful build. Do not schedule follow-up Coelophysis work. Do not delete its existing source/registrations unless the user separately requests removal.
- **Bananogmius — excluded from the active sequence by the user.** Do not schedule or continue its port. The historical old-future archive contains similarly named source files; the active decision is still to leave it out. Do not claim those archived files do not exist.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

No speculative future-mob backlog is to be maintained.

## Build/source reference

Build #194 (run `45879235036`) passed the complete Windows 2022 / Java 17 Forge build pipeline for source commit `dece819bfe9ea628586cfae643bd4787ae6f3735`. Subsequent changes on `main` are not covered by that build. The current branch must receive a new exact-HEAD build before claiming current compile/package validation.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45879235036  
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45879235036-attempt-1

## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
