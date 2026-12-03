# Unusual Prehistory 3 — Forge 1.20.1

Private UP3 implementation project targeting Minecraft 1.20.1, Forge 47.x and Java 17.

## Developer knowledge base

- [UP3 Developer Handbook](docs/UP3_DEVELOPER_HANDBOOK.md) — repository structure, Forge/Minecraft basics, source locks, port workflow, model/animation pipeline, UV rules and build/acceptance gates.
- [Animation Lab specification](docs/UP3_ANIMATION_LAB_SPEC.md) — standalone preview tool for every Triceratops and Tyrannosaurus clip.
- [Triceratops/Tyrannosaurus animation inventory](UP3_TRICERATOPS_TYRANNOSAURUS_ANIMATION_AUDIT.md) — all 40 definitions and current model wiring.

## For AI contributors

**Start with [AI_START_HERE.md](AI_START_HERE.md).** It is the single current source of truth for repository identity, branch rules, pinned donor, migration order, build state and runner policy. Older migration and runtime journals are historical records, not live instructions.

## Repository layout

- main — active Forge 1.20.1 implementation.
- original-mods — read-only UP2 2.0.0 and Average Prehistory source snapshots.
- UP3_NEXT_PRIORITY.md — current migration order.
- UP3_PORT_STATUS.md — current implementation/build status.
- UP3_RUNTIME_AUDIT_TASKS.md — outstanding runtime checks.
- UP3_REFERENCE_LOCK.json — pinned target/donor source identities.
- docs/UP3_DEVELOPER_HANDBOOK.md — durable development knowledge and basics.
- docs/UP3_ANIMATION_LAB_SPEC.md — separate animation debugger requirements.

## CI runner policy

GitHub Actions must use GitHub-hosted windows-2022 runners only. Bash steps use shell: bash. Do not use Ubuntu, Linux, WSL2, self-hosted runners or local runner infrastructure.

The normal downloadable Java 17 / Forge 1.20.1 test build is .github/workflows/up3-test-build.yml. Do not trigger or alter build flags unless a build is deliberately requested.