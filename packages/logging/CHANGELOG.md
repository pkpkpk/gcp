# Changelog

## 3.47.0.3 (2027-01-02)

- Upstream SDK status: `com.google.cloud/google-cloud-logging` `3.47.0` (unchanged).
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Changed
- Regenerated generated facade (`src/main/gcp/logging.clj`) and package documentation/discovery metadata reflecting updated global tooling and unified README standards.

## 3.47.0.2 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-logging` `3.47.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Explicit return contracts (`:returns`) across all 27 logging operations for automated return validation.
- Exported clj-kondo configuration to support static analysis in consumer projects.

## 3.47.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-logging` `3.47.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 3.47.0.0 (2026-12-22)

- Upstream SDK: `com.google.cloud/google-cloud-logging` `3.46.0` -> `3.47.0`
- 6f728f0 generate facades, release gating, discovery WIP

## 3.46.0.1 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-logging` `3.46.0`
- Maintenance release.

## 3.46.0.0 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-logging` `3.46.0`
- 69fae19 modernize logging & storage-control
- 9729fdd new build+state layout, bq complete
- acc52c4 bq dwim api wip
- df754ae build pass, spinoff foreign
- 466d8dc foreign pass
- 0b78709 reorg to package layout, colocate schemas
