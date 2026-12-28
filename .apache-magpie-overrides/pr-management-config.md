<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — pr-management-triage configuration

Per-project configuration for the `pr-management-triage` skill (and the
other `magpie-pr-management` skills that read it). Scaffolded from the
`magpie-setup` plugin's `templates/pr-management-config.md`; see that
template for what every key does. Empty label rows are features Hive
has not turned on yet.

## Identifiers

| Key | Value | Used by |
|---|---|---|
| `committers_team` | `apache/hive-committers` | Team membership for maintainer tests and maintainer-to-maintainer pings (a secret team: visible to Apache org members only) |
| `area_label_prefix` |  | Hive does not group PRs by area label |

## Project-specific labels

| Concept | Label | Notes |
|---|---|---|
| `ready_for_maintainer_review` |  | Not used yet: Hive has no such label, so `mark-ready` is off. Add the label name here once it exists on `apache/hive` |
| `quality_violations_close` |  | Not used yet: closes are proposed without a label |
| `suspicious_changes` |  | Not used yet: suspicious diffs are flagged without a label |
| `work_in_progress` |  | Hive marks unfinished PRs with a `[WIP]` title prefix, not a label; see `pr-management-triage.md` |

## Grace windows

| Concept | Default | Project value |
|---|---|---|
| Stale-draft close threshold (triaged) | 7 days | 7 days |
| Stale-draft close threshold (untriaged) | 14 days | 14 days |
| Inactive-open → draft threshold | 28 days | 28 days |
| Stale-review-ping cooldown | 7 days | 7 days |
| Stale-workflow-approval threshold | 28 days | 28 days |
| Stale-Copilot-review threshold | 7 days | 7 days |

## Workflow choices

| Key | Value |
|---|---|
| `triage_feedback_channel` | `pr-body` |
| `confirmation_handback_mode` | `reviewer-ping` |
| `backport_branches` |  |
| `backport_policy` | `fixes-only` |
| `session_history_gist` | `enabled` |
| `item_failure_budget` | `max(3, 10%)` |
| `mention_allowlist` |  |

## CI check patterns

| Key | Value |
|---|---|
| `real_ci_patterns` |  |
| `static_check_patterns` |  |

## Typed-decision pre-filter (opt-in)

| Key | Value |
|---|---|
| `enable_typed_decision_prefilter` | `false` |
| `typed_decision_confidence_threshold` | `0.85` |
