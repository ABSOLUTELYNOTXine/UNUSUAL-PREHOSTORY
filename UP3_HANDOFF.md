# UP3 engineering handoff

**Start here: [AI_START_HERE.md](AI_START_HERE.md).**

This file intentionally contains no independent project status or task order. Older handoff sections were removed because they duplicated the migration journal and contained contradictory branch names, species priorities, archaeology scope and runner instructions.

Authoritative current documents:
1. AI_START_HERE.md
2. UP3_NEXT_PRIORITY.md
3. UP3_PORT_STATUS.md
4. UP3_RUNTIME_AUDIT_TASKS.md
5. UP3_CRYPTOCLIDUS_PORT_AUDIT.md
6. UP3_KIMMERIDGE_PORT_AUDIT.md

Do not use historical statements in UP3_MIGRATION_LOG.md, UP3_MIGRATION_AUDIT.md or older dated runtime notes as evidence of the current HEAD, build state or next task. Resolve the live main HEAD and inspect current source before making changes.

Mandatory constraints: work only on main; keep original-mods read-only; target Forge 1.20.1 / Java 17; use GitHub-hosted windows-2022 runners only; preserve donor behavior and do not invent missing content.