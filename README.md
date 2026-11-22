# Unusual Prehistory: UP3 Forge 1.20.1

This is the active UP3 implementation project targeting **Minecraft 1.20.1, Forge 47.x and Java 17**.

- `main`: active Forge implementation branch.
- `original-mods`: read-only source snapshots, including the UP2 2.0.0 donor and Average Prehistory reference.
- `UP3_HANDOFF.md`: current engineering handoff and continuation rules.
- `UP3_MIGRATION_LOG.md`: source-level port history and donor mappings.
- `UP3_NEXT_PRIORITY.md`: ordered next feature work.

## CI and build runner policy

Use **GitHub-hosted Actions runners only**. Do not route builds through a self-hosted runner.

The normal fresh downloadable Java 17 / Forge 1.20.1 test build is triggered by updating `UP3_TEST_BUILD.flag` on `main`, or by manually dispatching `UP3 Forge downloadable test build`. Its workflow is `.github/workflows/up3-test-build.yml` and is pinned to `ubuntu-24.04`.

`UP3_BUILD.flag` is not the normal downloadable test-build trigger. The older verified-build workflow is manual-dispatch only; the other manual build workflow also uses GitHub-hosted `ubuntu-24.04`.
