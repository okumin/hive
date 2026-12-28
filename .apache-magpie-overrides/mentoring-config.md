<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — mentoring configuration

Read by `pr-management-thread-mentor`. Scaffolded from the
`magpie-setup` plugin's `templates/mentoring-config.md`.

## Identifiers

| Key | Value | Notes |
|---|---|---|
| `mentoring_invocation_command` | `/magpie-pr-management:thread-mentor` | |
| `maintainer_team_handle` | `@apache/hive-committers` | A secret team: the `@`-mention notifies only when posted by an Apache org member |
| `max_agent_turns` | `2` | |

## Convention pointers

| Trigger | Link | One-line label |
|---|---|---|
| Missing version on bug report | `https://issues.apache.org/jira/projects/HIVE/summary` | File the bug in the HIVE JIRA with the affected version |
| Missing repro | `https://cwiki.apache.org/confluence/display/Hive/HowToContribute` | How to contribute to Hive |
| First-time contributor PR setup | `https://cwiki.apache.org/confluence/display/Hive/HowToContribute` | How to open a Hive PR (JIRA issue first, `HIVE-NNNNN:` title) |

## Out-of-scope topics

The skill always hands off to a human on:

- Security-sensitive design (CVE-adjacent, embargoed work); route per `SECURITY.md`
- Deprecation timing (which release will drop X)
- License questions (compatibility, header policy)
- Architectural taste on a Hive subsystem (query planner, metastore schema, storage handlers)

## AI-attribution footer

```markdown
---

_Note: This comment was drafted by an AI-assisted mentoring tool and may contain mistakes. Once you have addressed the points above, an Apache Hive maintainer — a real person — will take the next look._
```
