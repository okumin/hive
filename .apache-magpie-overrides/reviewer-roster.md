<!-- SPDX-License-Identifier: Apache-2.0
     https://www.apache.org/licenses/LICENSE-2.0 -->

# Apache Hive — reviewer roster

Used by the `reviewer-routing` skill to score and propose reviewers for
inbound issues and PRs. Add one entry per reviewer: GitHub handle, the
areas or path prefixes they cover, and optionally `max_reviews`
(default 5). Keep it current as people rotate; a stale entry makes the
skill propose inactive reviewers.

## Roster

<!--
Shape per entry:
  - handle: github-login        # GitHub @handle (required)
    areas:                      # areas / path prefixes / labels
      - iceberg/
    max_reviews: 5              # optional; default 5
-->

- handle: okumin
  areas: []
  max_reviews: 5

## Notes

- `areas` entries may be path prefixes (e.g. `iceberg/`,
  `standalone-metastore/`) or free-form area names. Entries containing
  `/` also match path prefixes.
- With no `areas`, a reviewer is scored on git-history familiarity and
  open-review load only.
