# UP3 current work order

Last reconciled: 2026-11-29
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY
Branch: main
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Current work order

1. **Combined source update: Mosasaurus + Woolly Mammoth + Ichthyosaurus.** Source is integrated in the current update but CI is still pending. Mosasaurus is the one-species AP exception (pinned AP commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda). Woolly Mammoth and Ichthyosaurus come from pinned UP2 2.0.0 old-main subtree SHA 534107f09cf3b3ade3b0a29057ef3a5b63389e69. Build #286 failed on three compile errors from missing UP3Poses.GRAB_END.get(); the Pose adapter is fixed in the combined update. Do not use Build #286 as a distributable.

2. **Exact-HEAD CI on windows-2022 / Java 17.** Verify DataGen, generated resources, strict JSON/sound/item model references, UV and model-texture pairing, Forge compile, JAR integrity, checksums and release. This combined update is not CI-verified yet.

3. **In-world acceptance after CI:** Mosasaurus bite/grab/held rendering and leap; Mammoth model scale, baby scale, sounds and breeding; Ichthyosaurus schooling, swimming, player riding/dash, passenger water breathing and roll/dash animations. Also test spawn eggs and the two Transmogrifier recipes.

## Closed / accepted user checks

- **Brontoscorpio, Rhizodus and Thylacine:** user confirmed all three work in-game in the current starting-point build.
- **Ammonite:** user confirmed it works fully without bugs.
- **Tranquility:** previously fixed and confirmed working.
- **Hesperornis:** accepted with one known minor issue: a brief whole-body snap during sideways walking. The user explicitly does not want further repair attempts. Do not reopen.
- **Kimmeridgebrachypteraeschnidium:** far-future reserve only; do not schedule in the near-term queue.

## Explicit scope decisions

- **Prognathodon:** not approved; the marine slot was replaced by AP Mosasaurus.
- **AP:** only Mosasaurus is authorized. Do not port Triceratops, Tyrannosaurus or other AP systems/species.
- **Bananogmius:** excluded because no usable complete implementation with behavior and animations is available.
- **Eryon:** retired.
- **Dimorphodon:** deferred until the user's existing working 1.20.1 source is supplied.
- **Coelophysis and Austroraptor:** remain paused. Do not resume implicitly.

## Build and port rules

- Source integration, GitHub-hosted CI, dedicated-server/client loading and in-world acceptance are separate gates.
- GitHub Actions must run on GitHub-hosted windows-2022 with Java 17 only. No Linux, WSL or self-hosted runners.
- original-mods is read-only. The UP2 donor subtree and AP Mosasaurus donor remain read-only.
- Keep AP Mosasaurus IDs in `average_prehistory`; keep Mammoth/Ichthyosaurus IDs in `unusual_prehistory`.
- Do not refactor unrelated entities or reopen user-accepted work without explicit instruction.

## CI history

- Build #284 (run 46257189455, source 050b4eed72093a9176924bf288c7c66abfeda2ae) passed on windows-2022 / Java 17. The user later confirmed Brontoscorpio, Rhizodus and Thylacine work in-game.
- Build #286 (run 46261314027, source df23cf65e88baa57b052161d78d0fd64f5694cd5) failed during compileJava because `UP3Poses.GRAB_END` lacked a `get()` adapter. The next combined source commit includes this correction. Build #286 is not a test JAR.

- Build #284 Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46257189455
- Build #286 Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46261314027

