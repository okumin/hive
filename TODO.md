# Adopting Magpie: work needed or possible outside Magpie

Legend: **[Required]** needed to use the feature / **[Recommended]** high payoff / **[Optional]** works without it

Last updated: 2026-12-28

---

## 1. Agreement on dev@hive.apache.org (raise everything in one email)

- [ ] **[Required]** Whether Hive adopts Magpie
  - Whether to commit the 13 staged files (`.apache-magpie.lock`, the 10 files under `.apache-magpie-overrides/`, `.claude/settings.json`, `.gitignore`)
  - Points to discuss:
    - Include pr-management in the standard plugin set (the floor), which adds an always-loaded cost for every contributor
    - Use `Generated-by` as the AI commit trailer (recent history uses `Co-Authored-By: Claude`)
    - Two triage overrides: treat `[WIP]` titles as drafts, and flag titles without `HIVE-NNNNN`
    - Write triage feedback into the PR body (the `pr-body` mode)
    - The practice of AI first-pass triage itself
- [ ] **[Required]** Create the labels (see 2 below)
- [ ] **[Recommended]** Decide which checks count as "real CI" (see 3 below)
- [ ] **[Optional]** Whether to commit and share the vetted-ops policy (see 6 below). It is a security setting, so discussing it separately from adoption is recommended

## 2. GitHub labels (apache/hive)

Example command: `gh label create "<name>" --repo apache/hive --description "..."`

- [ ] **[Required]** `ready for maintainer review` (renaming it to `ready for committer review` is an option)
  - Used for:
    - The condition for merge-candidates candidates. **merge-candidates does not work without this label**
    - triage's `mark-ready`
    - Filtering in code-review
    - Counting in stats
  - Example description: `Passed initial triage (JIRA key, CI, PR template); ready for a committer to review. Not an approval.`
  - With the default name, `.apache-magpie-overrides/pr-management-config.md` needs no change (the default name is used when blank). For another name, put it on the `ready_for_maintainer_review` line
- [ ] **[Optional]** `closed because of multiple quality violations`: added when triage closes a PR for quality problems
- [ ] **[Optional]** `suspicious changes detected`: added when a first-time contributor's PR has suspicious CI changes
- [ ] Once created, add the label names to `[values] upstream_labels` in your personal vetted-ops policy and approve it (so triage can apply the labels; see 6 for the steps)
- Not needed: a WIP label (handled by the `[WIP]` prefix), `area:` labels (Hive does not use them)

## 3. CI handling

- [ ] **[Recommended]** Decide the values of `real_ci_patterns` and `static_check_patterns` (in `pr-management-config.md`)
  - Without them, every non-bot check counts as real CI (stats warns about this)
  - Checks found on open PRs:
    - `continuous-integration/jenkins/pr-head`: main test suite
    - `macos-latest (JDK 21)`, `ubuntu-24.04-arm (JDK 21)`: GitHub Actions
    - `CodeQL`, `Analyze Actions`, `SonarCloud`, `SonarCloud Code Analysis`: static analysis
    - `asf-allowlist-check`
  - Proposal: real CI is Jenkins pr-head and the GitHub Actions builds; static checks are CodeQL and Sonar
- Note: labels such as `tests passed` and `tests failed` are added by Jenkins. Magpie does not read them

## 4. JIRA

- [ ] **[Required]** Create a JIRA ticket for the adoption PR (PR title `HIVE-NNNNN: ...`)

## 5. Web pages (Hive site and docs)

Link targets used in triage comments. It works with them blank, but the comments lose the links.

- [ ] **[Recommended]** A page on rebasing and resolving conflicts → `merge_conflicts_rebase_url` in `pr-management-triage-comment-templates.md` (currently blank)
- [ ] **[Recommended]** A page on writing and running tests → `testing_url` in the same file (currently blank)
- [ ] **[Optional]** A dedicated page on PR quality criteria → `quality_criteria_url` (currently HowToContribute stands in)
- [ ] **[Optional]** A page explaining two-stage triage → `two_stage_triage_rationale_url` (currently the line is removed)

## 6. vetted-ops policy (each maintainer's local copy)

The current policy is a personal one at `.apache-magpie-local/tools/vetted-ops/config.toml` and is not committed.

- [x] Grants for 7 skills added and approved
  - triage, stats, reviewer-routing, stack-review, thread-mentor, code-review (without FIXUP), merge-candidates
- [ ] **[Optional]** Add grants when needed. Steps: copy the draft → run `vetted-op-approve` in your own terminal
  - pr-stale-sweep: convert stalled PRs to draft or close them (116 open PRs, so high payoff)
  - shepherd: carry your own PRs to merge (also needs 7 below)
  - code-review FIXUP: commit and push to the contributor's PR branch
- [ ] **[Optional]** If other committers use it too
  - Each creates and approves their own policy, or the policy is committed at `.apache-magpie-overrides/tools/vetted-ops/config.toml` (approval still happens in each person's terminal; see 1)

## 7. Personal environment (each person's machine)

- [x] gh scopes: `read:org` (read the private committer team) and `gist` (publish stats). Both verified working
- [x] The container gateway socket path has moved to `.apache-magpie-local/run/`
- [ ] **[Optional]** If using shepherd: create the personal push-target and signing config `~/.config/apache-magpie/operator-git.toml`
- [ ] **[Optional]** Check the minimum claude-code version: clone `apache/magpie` locally and pass its location to `isolated-setup-verify`
- [ ] **[Optional]** If using cloud reads (AWS, GCP, Azure): add `~/.claude/magpie/vetted-ops/launcher/vetted-op vetted-op-cloud *` to `sandbox.excludedCommands` (not needed for Hive work)
- [ ] **[Optional]** Delete the no-longer-needed `.git/apache-magpie/reconciled.json` (migrated to `.apache-magpie-local/`)
- [ ] **[Optional]** Delete the stats gist (https://gist.github.com/okumin/757879be804512511a3603882e5aee03) once it is no longer needed

## 8. Project config files (committed; need agreement from people outside Magpie)

- [ ] **[Recommended]** Add other committers and their areas (Iceberg, metastore, etc.) to `reviewer-roster.md`. Names get committed and used for recommendations, so **get each person's consent first**
- [ ] **[Optional]** Files under `.apache-magpie-overrides/` go into the PR, so check how ASF license headers (SPDX) are handled (whether they trip Hive's RAT check)

## 9. Adding more features

- [ ] **[Optional]** adversarial-review: add a second opinion from another model to code-review
  - `/plugin install magpie-adversarial-review@apache-magpie`
  - Install and log in to the CLI of the model to use (codex, etc.)
- [ ] **[Optional]** security family: intake of vulnerability reports, CVE issuance, fix tracking
  - Prepare a private security tracker (repository)
  - Use `privacy-llm` to decide which LLMs may receive private reports
  - Coordinate with the relevant contacts: security@hive.apache.org, private@
- [ ] **[Optional]** repo-health family: audits of CI security, dependencies, licenses, and flaky tests (read-only)
- [ ] **[Optional]** release-management family: Hive manages releases in JIRA, which does not fit its GitHub-Issue-based label workflow. If used, start by working out the process

## 10. Things you do not need to prepare (for reference)

- CODEOWNERS: works without it (only code-review's "owned files" signal is inactive). Creating it sends review requests automatically, so discuss separately if you want one
- auto-merge: disabled in `.asf.yaml`, so code-review does not propose "approve and auto-merge". Merging stays a manual squash as before (consistent with the `.asf.yaml` settings)
- Changes to `.asf.yaml`: labels can be created with `gh label create`. `labels:` in `.asf.yaml` sets repository topics, which are separate from PR labels
