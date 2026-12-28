<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — `pr-management-merge-candidates` configuration

Per-project configuration for the `pr-management-merge-candidates`
skill, tuned for Hive's Maven multi-module layout. Scaffolded from the
`magpie-setup` plugin's `templates/pr-management-quick-merge-config.md`;
see that template for what every key does. The skill only surfaces
candidates and prints the merge command; it never merges.

## Thresholds

| Key | Value |
|---|---|
| `max_churn` | `20` |
| `max_files` | `3` |
| `default_tiers` | `A,B` |

## Real-CI patterns

Read from `pr-management-config.md`; not duplicated here.

## Path globs

### `tier_a_allow_globs` — documentation / text only

```text
**/*.md
**/README*
**/*.txt
```

### `tier_b_allow_globs` — low-risk code (test only)

```text
**/src/test/**
```

### `deny_globs` — absolute disqualifiers

```text
**/pom.xml
.mvn/**
.github/**
Jenkinsfile
dev-support/**
**/Dockerfile*
**/*.thrift
**/if/**
standalone-metastore/metastore-server/src/main/sql/**
**/src/main/resources/**
**/security/**
**/auth*/**
LICENSE*
NOTICE*
```

## Merge-command template

| Key | Value |
|---|---|
| `merge_command_template` | `gh pr merge <N> --squash --repo apache/hive` |

## Approve action

| Key | Value |
|---|---|
| `enable_approve` | `true` |
| `approve_requires_diff_view` | `true` |
| `approve_body` |  |
