# Changelog

## 3.101.0.3 (2027-01-02)

- Upstream SDK status: unchanged `com.google.cloud/google-iam-admin` `3.101.0`.
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Added
- Standardized client lifecycle (`with-client`, `close!`) and schema key helpers via `gcp.global`.

## 3.101.0.2 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-iam-admin` `3.101.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Exported clj-kondo configuration for downstream linting and editor support.

### Changed
- Updated return contracts for side-effecting operations (`delete-service-account`, `delete-service-account-key`, `disable-service-account`, `disable-service-account-key`, `enable-service-account`, and `enable-service-account-key`) to specify explicit `:schema :nil` return schemas.

## 3.101.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-iam-admin` `3.101.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 3.101.0.0 (2026-12-25)

- Upstream SDK: `com.google.cloud/google-iam-admin` `3.101.0`
- 9d13b05 Fix IAM test/facade gates and record unit test stamps
- cd76637 iam sdks wip
- 1e6ea18 iam sdks WIP
