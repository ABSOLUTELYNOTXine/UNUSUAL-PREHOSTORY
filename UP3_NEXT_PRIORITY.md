# UP3 current work order

Last reconciled: 2026-11-29  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Current work order

1. **Mosasaurus — source-integrated from Average Prehistory; CI and in-world verification pending.** The developer explicitly authorized this one-species AP exception and replaced Prognathodon with Mosasaurus. Source pin: 34c67daacb9e93ccbd1aaceec12a53b13e608fda. Verify the preserved bite/grab attack loop, held target rendering, aquatic/leaping movement, yawn/tongue/nip animations, AP-namespaced Spawn Egg and Embryo, and the Surge Fossil → Embryo Transmogrifier recipe. The source port reuses UP2 Metriorhynchus sounds and current UP3 pose/AI APIs. No AP-wide merge is authorized. See UP3_MOSASAURUS_PORT_AUDIT.md.

2. **Woolly Mammoth** from the pinned read-only UP2 2.0.0 old-main donor.

3. **Ichthyosaurus** from the pinned read-only UP2 2.0.0 old-main donor.

## Closed / accepted user checks

- **Brontoscorpio, Rhizodus and Thylacine:** user confirmed all three work in-game in the current starting-point build.
- **Ammonite:** user confirmed it works fully without bugs.
- **Tranquility:** previously fixed and confirmed working.
- **Hesperornis:** accepted with one known minor issue: a brief whole-body snap during sideways walking. The user explicitly does not want further repair attempts. Do not reopen.
- **Kimmeridgebrachypteraeschnidium:** far-future reserve only; do not schedule in the near-term queue.

## Explicit scope decisions

- **Prognathodon:** not approved for this trio; replaced by AP Mosasaurus.
- **Bananogmius:** excluded because no usable complete implementation with behavior and animations is available.
- **Eryon:** retired.
- **Dimorphodon:** deferred until the user's existing working 1.20.1 source is supplied.
- **Coelophysis and Austroraptor:** remain paused. Do not resume implicitly.

## Build and port rules

- Source integration, GitHub-hosted CI, dedicated-server/client loading and in-world acceptance are separate gates.
- GitHub Actions must run on GitHub-hosted windows-2022 with Java 17 only. No Linux, WSL or self-hosted runners.
- original-mods is read-only. The current AP exception is restricted to Mosasaurus; do not add AP's other species or systems.
- Keep existing AP registry/resource namespace average_prehistory for this entity and its items. Do not add AP as a runtime dependency or a second Forge @Mod entry point.
- Do not refactor unrelated entities or reopen user-accepted work without explicit instruction.

## Latest prior CI reference

Build #284 (run 46257189455, source 050b4eed72093a9176924bf288c7c66abfeda2ae) passed on GitHub-hosted windows-2022 / Java 17. The user later confirmed Brontoscorpio, Rhizodus and Thylacine work in-game. This build predates the Mosasaurus source port and does not verify it.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46257189455
- Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46257189455-attempt-1

