# Unusual Prehistory: UP3 Forge 1.20.1

This is the active UP3 implementation project targeting **Minecraft 1.20.1, Forge 47.x and Java 17**.

- `main`: active Forge implementation branch.
- `original-mods`: read-only source snapshots, including the UP2 2.0.0 donor and Average Prehistory reference.
- `UP3_HANDOFF.md`: current engineering handoff and continuation rules.
- `UP3_MIGRATION_LOG.md`: source-level port history and donor mappings.
- `UP3_NEXT_PRIORITY.md`: ordered next feature work.

## CI runner policy

**This project does not use Ubuntu runners, Linux runners, or self-hosted runners. Do not configure or dispatch a workflow on any of them.**

All GitHub Actions jobs use the GitHub-hosted **`windows-2022`** runner. Shell scripts run through **Bash** (Git for Windows); Windows-specific process control uses PowerShell where required.

The normal fresh downloadable Java 17 / Forge 1.20.1 test build is triggered by updating `UP3_TEST_BUILD.flag` on `main`, or by manually dispatching `UP3 Forge downloadable test build`. Its workflow is `.github/workflows/up3-test-build.yml`.
