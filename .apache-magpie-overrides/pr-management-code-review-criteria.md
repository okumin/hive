<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — pr-management-code-review criteria

The navigation map of the review criteria the `pr-management-code-review`
and `pr-management-stack-review` skills read when forming findings.
Scaffolded from the `magpie-setup` plugin's
`templates/pr-management-code-review-criteria.md`.

## Repo-wide source files

| File | What it covers | Notes |
|---|---|---|
| `AGENTS.md` | Repo-wide agent instructions | The only repo-wide agent instruction file in Hive today |

## Per-area source files

None yet. Hive has no subtree `AGENTS.md`; the skill still auto-discovers
any that are added under the paths a PR touches.

## Dependency licence policy

| Key | Value |
|---|---|
| `policy` | `asf` |
| `dev_dependencies` | `relaxed` |
| `reference` | `https://www.apache.org/legal/resolved.html` |

## Security-model calibration

| File | Used by |
|---|---|
| `THREAT_MODEL.md` | The `Security model — calibration` section of the skill's review flow; routes findings to VALID / OUT-OF-MODEL / BY-DESIGN per its §13 |

## Backports / version-specific PRs

| Concept | Pattern | Notes |
|---|---|---|
| Backport branch pattern | `^branch-\d+(\.\d+)*$` | Hive's release lines are `branch-<major>[.<minor>]` |

## Section anchors

| Section | Anchor URL |
|---|---|
| Contributing | `https://cwiki.apache.org/confluence/display/Hive/HowToContribute` |
| Security model | `https://github.com/apache/hive/blob/master/THREAT_MODEL.md` |
| License headers | `https://www.apache.org/legal/src-headers.html` |
| Third-party license compliance | `https://www.apache.org/legal/resolved.html` |
| Applying the Apache licence | `https://www.apache.org/legal/apply-license.html` |
