<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — pr-management-triage comment templates

Project-specific values the framework's default triage bodies are
rendered with. Scaffolded from the `magpie-setup` plugin's
`templates/pr-management-triage-comment-templates.md`; do not copy the
framework's default bodies here. Empty rows need a page
the Hive project has not published yet, or a decision by its
maintainers.

## Project-specific URLs

| Placeholder | Project value |
|---|---|
| `<quality_criteria_url>` | `https://cwiki.apache.org/confluence/display/Hive/HowToContribute` (Hive has no dedicated PR quality-criteria page; replace this when one is published) |
| `<project_display_name>` | `Apache Hive` |
| `<merge_conflicts_rebase_url>` |  |
| `<testing_url>` |  |
| `<project_communication_channel>` | `dev@hive.apache.org` |
| `<project_communication_url>` | `https://lists.apache.org/list.html?dev@hive.apache.org` |

## Quality-criteria marker string

| Concept | Value |
|---|---|
| Triage-marker visible link text | `Pull Request quality criteria` |
| Body-fold block marker tokens (framework-fixed) | `pr-triage-fold` / `/pr-triage-fold` |

## AI-attribution footer

```markdown
---

_Note: This comment was drafted by an AI-assisted triage tool and may contain mistakes. Once you have addressed the points above, an Apache Hive maintainer — a real person — will take the next look at your PR._
```

Hive publishes no page on its two-stage triage process, so the footer
carries no link to one, and `<two_stage_triage_rationale_url>` is not
set. When the PR body variant (`<ai_attribution_footer_body>`) would link
to it, drop that sentence the same way.

## Template body overrides

None.
