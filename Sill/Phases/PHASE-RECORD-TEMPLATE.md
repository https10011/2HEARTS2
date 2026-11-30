# Sill phase record template

Create `Sill/Phases/NN/REPORT.md` only when starting its implementation work. Keep report status tied to actual evidence. This template does not represent an executed phase.

## Scope and baseline

- Phase number/title, goal, coverage IDs, dependencies and authoritative image/spec hashes.
- Branch, starting local/remote SHA, tools and environment, previous checkpoint and status of local edits.
- Screens, states, journeys, constraints, areas outside scope, and baseline references or captures.

## Work and decisions

- Changed/added files and important implementation/creative decisions with reasons.
- Original fidelity or expanded design classification, new assets and their licenses/notice entries, reconstruction method and deviations.
- Visual/technical deficiencies found, options tried, fixes and remaining limitations or reopened work.

## Evidence and gate

| Criterion or coverage ID | Exact command or method | Result and artifact | Outcome |
| --- | --- | --- | --- |
| Record each applicable criterion | Include viewport/mode/fixture/build for captures, device/settings for measurements, and command for tests | Link actual evidence and specify what it proves | Pass, failed, blocked, unverified, or inapplicable with reason |

Include original or finalized reference and native screenshots, comparison masks/regions, geometry and type/color checks, functional/security/privacy tests, accessibility, and responsive/performance evidence where applicable. List all missing evidence and why it remains open. State if gate passed and exactly which criteria support that outcome.

## Checkpoint and next work

Record relevant milestone SHA (or a Git lookup of the commit introducing this report), remote ref and verified commit, CI/run/artifacts when applicable, working tree condition, outstanding partial changes, and the exact next phase/task and dependencies. Update roadmap, current status, handoff and coverage before committing.
