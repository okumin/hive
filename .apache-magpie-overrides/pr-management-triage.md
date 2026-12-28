<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — overrides for `pr-management-triage`

Each override below cites the Hive document it comes from. If that
document changes, revisit the override.

## 1. A `[WIP]` title prefix marks a PR as unfinished

**Why.** `.github/pull_request_template.md:6` asks contributors:
"If the PR is unfinished, add '[WIP]' in your PR title, e.g.,
'[WIP]HIVE-XXXXX:  Your PR title ...'". Hive signals work in progress
through the title, not through GitHub's draft state or a label.

**What changes.** When classifying a PR, treat a title that starts with
`[WIP]` (case-insensitive, optional surrounding whitespace) exactly as
the skill treats a draft PR. Never propose `mark-ready` for such a PR,
and never ping reviewers on it. The stale-draft grace windows in
`pr-management-config.md` apply to it as they do to drafts.

## 2. Every PR needs a HIVE JIRA issue in its title

**Why.** `.github/pull_request_template.md:4` says "Ensure that you have
created an issue on the Hive project JIRA:
https://issues.apache.org/jira/projects/HIVE/summary", and the example
title on line 6 starts with `HIVE-XXXXX:`. Hive tracks work in JIRA, not
in GitHub Issues.

**What changes (added step).** During classification, check whether the
PR title contains a JIRA key matching `HIVE-[0-9]+`. If it does not,
count that as a quality violation and propose a `comment` disposition
that asks the author to create (or find) the HIVE JIRA issue and put its
key at the start of the PR title, in the form `HIVE-NNNNN: <summary>`.
This adds a check only; every confirmation gate of the skill still
applies, and nothing is posted without the maintainer's confirmation.
