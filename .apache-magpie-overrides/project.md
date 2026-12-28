<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — project manifest

This is the **project configuration** Apache Magpie skills read for
Apache Hive. It declares only what is specific to this project; every
other key is inherited from the ASF organization profile
(`organizations/ASF/organization.md` in the framework) or the framework
defaults. The full template, with every optional section, is
`templates/project.md` in the `magpie-setup` plugin.

## Identity

| Key | Value |
|---|---|
| `organization` | `ASF` |
| `project_name` | `Apache Hive` |
| `vendor` | `Apache Software Foundation` |
| `short_name` | `Hive` |
| `product_family_url` | `https://hive.apache.org/` |

## Repositories

| Key | Value | Purpose |
|---|---|---|
| `upstream_repo` | `apache/hive` | Public codebase where fixes land |
| `upstream_repo_url` | `https://github.com/apache/hive` | |
| `upstream_default_branch` | `master` | What `<default-branch>` resolves to |
| `upstream_agents_md_url` | `https://github.com/apache/hive/blob/master/AGENTS.md` | Conventions this repo mirrors |
| `upstream_contributing_docs_url` | `https://cwiki.apache.org/confluence/display/Hive/HowToContribute` | From `.github/pull_request_template.md` |
| `upstream_genai_disclosure_anchor` | `https://www.apache.org/legal/generative-tooling.html` | ASF-wide policy; Hive publishes no guideline of its own yet |
| `upstream_security_policy_url` | `https://github.com/apache/hive/security/policy` | |

## Mailing lists

Auto-sourced from `.asf.yaml` and `README.md`; `security_list` confirmed
against `SECURITY.md` and https://security.apache.org/projects/.

| Key | Value | Notes |
|---|---|---|
| `security_list` | `security@hive.apache.org` | Inbound reports; **not** publicly archived |
| `private_list` | `private@hive.apache.org` | PMC escalation; **not** publicly archived |
| `users_list` | `user@hive.apache.org` | Publicly archived (Hive's list is `user@`, per `README.md`) |
| `dev_list` | `dev@hive.apache.org` | Publicly archived |
| `announce_list` | `announce@apache.org` | Cross-project announcement list; publicly archived |
| `commits_list` | `commits@hive.apache.org` | Publicly archived (`.asf.yaml` → `notifications.commits`) |

### Source control

```yaml
vcs_backend: git
```

## Security inbox

```yaml
security_inbox:
  address: security@hive.apache.org
```
