# Changelog

## 2.106.0.2 (2027-01-02)

- Upstream SDK status: `com.google.cloud/google-cloud-scheduler` unchanged `2.106.0`.
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Added
- Generated `gcp.scheduler` namespace facade with 20 updated bindings.

## 2.106.0.1 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-scheduler` `2.106.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Exported clj-kondo configurations for editor linting and static analysis support.

### Changed
- Standardized operation return contracts with explicit schema and collection specs across API endpoints (`deleteJob`, `listJobs`, `listLocations`).

## 2.106.0.0 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-scheduler` `2.106.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite
