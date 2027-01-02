# Changelog

## 2.106.0.3 (2027-01-02)

- Upstream SDK status: unchanged `com.google.cloud/google-cloud-tasks` `2.106.0`
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md))

### Added
- Generated updated namespace facades and updated discovery metadata.

## 2.106.0.2 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-tasks` `2.106.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Exported `clj-kondo` config for static analysis and editor linting.

### Changed
- Standardized operation return contracts across tasks, queues, and locations endpoints.
- Updated async LRO docstrings for wrapped `OperationFuture` EDN dereferencing semantics.

## 2.106.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-tasks` `2.106.0`
- 0e0dc57 async: wrap OperationFuture as EDN across all 50 LRO ops

## 2.106.0.0 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-tasks` `2.106.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite
