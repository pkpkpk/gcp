# Changelog

## 1.105.0.3 (2027-01-02)

- Upstream SDK status: unchanged `com.google.cloud/google-cloud-artifact-registry` `1.105.0`.
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Added
- Standardized client lifecycle support (`with-client` and `close!`) and schema key helpers via the `gcp.global` runtime update.

## 1.105.0.2 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-artifact-registry` `1.105.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Exported clj-kondo configurations for project linting and editor support.

### Changed
- Standardized internal `:returns` metadata specs across API operations for long-running operation futures, lazy sequences, and nil results.

## 1.105.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-artifact-registry` `1.105.0`
- 0e0dc57 async: wrap OperationFuture as EDN across all 50 LRO ops

## 1.105.0.0 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-artifact-registry` `1.105.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite
- 9729fdd new build+state layout, bq complete
- acc52c4 bq dwim api wip
- df754ae build pass, spinoff foreign
