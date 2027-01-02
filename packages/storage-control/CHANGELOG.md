# Changelog

## 2.82.0.4 (2027-01-02)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-storage-control` `2.82.0`
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md))

### Changed
- Regenerated API facades across 73 storage-control bindings to incorporate latest upstream discovery metadata and runtime helpers.

## 2.82.0.3 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-storage-control` `2.82.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Exported clj-kondo configuration for facade functions to support editor linting and autocompletion.

### Changed
- Standardized operation return contracts with explicit return schemas and structured `OperationFuture` metadata for async long-running operations.

## 2.82.0.2 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-storage-control` `2.82.0`
- 0e0dc57 async: wrap OperationFuture as EDN across all 50 LRO ops
- f04d712 storage-control: wrap returns as EDN, use foreign IAM, drop leaked ops

## 2.82.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-storage-control` `2.82.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 2.82.0.0 (2026-12-22)

- Upstream SDK: `com.google.cloud/google-cloud-storage-control` `2.81.0` -> `2.82.0`
- 6f728f0 generate facades, release gating, discovery WIP

## 2.81.0.1 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-storage-control` `2.81.0`
- Maintenance release.

## 2.81.0.0 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-storage-control` `2.81.0`
- 9bbce90 fix analyzer checked-required-keys and regenerate storage-control bindings
- 69fae19 modernize logging & storage-control
- 9729fdd new build+state layout, bq complete
- acc52c4 bq dwim api wip
- df754ae build pass, spinoff foreign
