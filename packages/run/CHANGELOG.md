# Changelog

## 0.106.0.2 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-run` `0.106.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Added exported clj-kondo configurations for editor and linter support.

### Changed
- Standardized return contracts for async operation futures (`:future :operation-future`) and lazy collections (`:collection :lazy-seq`) across executions, instances, jobs, revisions, services, tasks, and worker pools.

## 0.106.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-run` `0.106.0`
- 0e0dc57 async: wrap OperationFuture as EDN across all 50 LRO ops

## 0.106.0.0 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-run` `0.106.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite
