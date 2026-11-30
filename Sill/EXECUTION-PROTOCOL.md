# Autonomous execution and checkpoint protocol

## Activation and continuation

The current package establishes preparation. Implementation starts only with the owner's explicit future instruction:

> Begin the complete autonomous TwoHearts Sill implementation from Sill/MASTER-DIRECTIVE.md.

After activation the assignment is the complete [roadmap](MASTER-IMPLEMENTATION-ROADMAP.md). Ordinary choices of type, materials, assets, layout, technical approach, expansion and corrective work fall within the directive. Internal gates are evidence checks run by the agent. Continue after every passing gate and verified checkpoint, including the prototype and expansion phases. No per-phase approval is required.

At every fresh or continued session, read the [README](README.md), [directive](MASTER-DIRECTIVE.md), full roadmap, [status](CURRENT-STATUS.md), [handoff](CONTINUATION-HANDOFF.md), relevant phase report and [approved references](References/REFERENCE-INDEX.md). Confirm the actual repo configuration, branch, SHA, remote, last applicable checkpoint and local diff. Verify approved hashes. Reconcile documents with Git and evidence to determine the true phase. Locate partial work, outstanding tests, and capture environment. Preserve valid edits, ignore stale completion claims until verified, and continue from the first unresolved dependency.

## Phase loop and internal gate

1. Define the phase and current evidence against the roadmap, coverage ledger and its authoritative references. Identify actual source owners, states and contracts. Keep the status and handoff useful during longer work.
2. Work within phase scope. For new app surfaces finalize a Sill reference before feature production implementation. For known reference surfaces follow the measured Sill composition. Retain valid architecture, permissions, privacy and data boundaries. Record scoped deviations and corrections, with comparisons where visual.
3. Inspect native/reference or design-only evidence as appropriate, run functional/correctness and relevant accessibility/performance/privacy checks, compare against specific acceptance criteria, fix deficiencies and rerun. Track missing and inapplicable evidence separately. Reopen an already completed phase if a later discovery invalidates its gate.
4. Record what changed and actual evidence with the [phase record](Phases/PHASE-RECORD-TEMPLATE.md) and stable files or artifact links. Update the roadmap, coverage status, status and handoff before creating a durable checkpoint. Adjust dependency/scope only with a reason and synchronized coverage, preserving agreed scope and acceptance quality.
5. Review scope and staged diff, checkpoint, verify remote and status, then immediately start the next eligible phase. Avoid bulk changes crossing unrelated owners or silently treating design completion as implementation.

## Git checkpoint

Use the branch authorized for this work, currently repository `master`. Confirm current permissions and fetch the applicable remote branch. Review `git status --short --branch`, `git diff`, `git diff --cached` and `git diff --check`. Stage only reviewed changes and evidence. Commit with a descriptive message such as `Sill Phase 04: prove native fidelity for Home, Us, and memory detail`. Use an ordinary push to the configured remote. Verify the exact expected remote tip or its ancestry if another contributor advanced the branch, with explicit evidence of the remote ref. Record the verified SHA, run or artifact identifiers and working tree status. In a committed report, obtain its own commit via Git history rather than inventing a self-referential hash. If publishing a report-only update after APK verification, name both commits and confirm no app-source changes.

If local and remote diverge, fetch and inspect both histories. Use an authorized merge/rebase only when it preserves legitimate work and never force-push or rewrite remote history. Respect branch protection and an authorized review path if applicable. On an authentication failure or service outage, try an existing permitted credential path and safe retry. Preserve local work, state exact command/result without secrets, and keep synchronization pending. Continue independent work where safe. A useful checkpoint can be local while an outage lasts; it cannot be reported as a verified remote milestone.

## Interruption and blockers

Before an interruption or a long run, update status and handoff with exact branch/last verified checkpoint, what is complete and why, partial changed files, commands and running state, open decisions, evidence path and next executable action. If possible checkpoint scoped verified work from the current phase. Mark partial work as partial; preserve safe WIP if gates fail or pending work was interrupted. After a reset, check files, Git history and remote/CI actual state before repeating a build, committing or restarting a phase. Restore tools only as needed. Work requires an active session and tools.

Resolve missing assets, visual drift, font matching, layout, regressions and normal integration difficulties independently. A blocker should identify the precise unavailable resource or authorization, what alternatives were attempted, remaining work and the action that could clear it. Examples include irrecoverable credential, a constraint requiring a genuinely unavailable device/capability with no sufficient alternative, unavoidable financial commitment, or irreversible action involving unrelated user data. Use synthetic placeholders and safe alternatives where they satisfy the directive. Keep running independent work where practical and avoid loosening requirements merely to mark completion.
