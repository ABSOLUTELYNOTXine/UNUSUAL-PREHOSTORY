# UP3 current work order

Last reconciled: 2026-11-29  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Current priority

1. **In-world retest of Brontoscorpio, Rhizodus and Thylacine after corrective Build #284.** The correction commit `050b4eed72093a9176924bf288c7c66abfeda2ae` passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline (run `46257189455`) and is published here: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46257189455-attempt-1. Test the corrected Rhizodus body atlas, Brontoscorpio claw and sting clips at normal speed through their full motion, and Thylacine's body texture/animations. Then complete the dedicated gameplay checks: Rhizodus multipart hitboxes, suction and roe hatching; Thylacine taming/owner commands/defense, prey targeting, breeding and joey; Brontoscorpio sting/Paralysis. Do not mark runtime acceptance from CI alone. See `UP3_BRONTOSCORPIO_RHIZODUS_THYLACINE_PORT_AUDIT.md`.

2. **Hesperornis Egg throw.** The existing `hesperornis_egg` item ID uses the `ThrowableEggItem` → `ThrowableEgg` → `ThrownItemRenderer` path. Verify throw, impact and baby creation in-game; it is projectile-only, not a placeable incubation block.
3. **Footprint Fossil.** It uses common rarity and the English display name "Footprint Fossil". Registry ID, age NBT and gray MYA tooltip remain unchanged.
4. **Ammonite and Hesperornis variants.** Five Ammonite records map to the existing models/textures (Hoplites default, Crioceratites, Nostoceras, Pinacoceras and Tropites), plus Hesperornis orange-default and red records. They use equal default weights with no extra biome/time/weather restrictions. This restores functional selection, not verified legacy weighting parity.
5. **Tranquility shader.** The post-chain JSON matches the pinned donor and `ClientProxy.clientInit()` registers `ClientForgeEvents`; the reported no-shader behavior still needs client runtime diagnosis.
6. **Hesperornis land behavior.** The donor `PrehistoricMoveControl` / `PrehistoricLookControl` pair remains unchanged. A species-local `HesperornisBodyRotationControl` now uses vanilla `BodyRotationControl` instead of the UP3 displacement-smoothed shared controller, while retaining the sleep/sit look guard. Build #284 passed exact-HEAD CI with this correction; verify in-game that the torso no longer snaps sideways during ordinary land wandering.

## Explicit species decisions

- **Coelophysis — temporarily paused.** Keep the integrated mob, model, renderer, seven original animation definitions, behavior and Spawn Egg. The user accepted the chase → stop → tail-whip sequence in Build #253. Do not continue Coelophysis work until explicitly resumed. The rejected `long_fossil` and ordinary throwable `coelophysis_egg` acquisition chain, recipe, item registrations, projectile registration and renderer have been removed. The Spawn Egg is not removed.
- **Austroraptor — temporarily paused.** It was removed from the active integration queue because its wandering behavior produced persistent 360-degree turns. Do not count it among the 19 currently integrated species or reactivate it implicitly. Anurognathus was selected as the replacement port at the time.
- **Bananogmius — excluded.** No usable complete implementation with the required code, animations and behavior is available to port. Partial residual files are not an approved complete port; only preserve the narrow compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The developer reports a working Minecraft 1.20.1 implementation. When resumed, transfer from that concrete source rather than activating the incomplete UP3 WIP.
- **Eryon — retired.** Explicit developer decision on 2026-11-26. Keep the unfinished WIP dormant.

Progress counters and the 19-species integrated roster are maintained in `UP3_PROJECT_PROGRESS.md`: two species are paused (Coelophysis and Austroraptor). Bananogmius, Eryon and Dimorphodon remain separately excluded, retired or deferred for their own reasons.

## Build/source reference

Build #284 (run `46257189455`, tested source `050b4eed72093a9176924bf288c7c66abfeda2ae`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline, including DataGen, strict resource checks, UV audit, Forge build, distributable JAR/checksum verification and Release publication. This validates the corrective source at CI level; the three species still need user in-world re-testing.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46257189455
- Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46257189455-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46257189455-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46257189455-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

Build #283 is the rejected pre-correction build and must not be used for any further acceptance checks.

## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
