# Changelog

## 2.12.0.4 (2027-01-02)

- Upstream SDK status: unchanged `com.google.genai/google-genai` `2.12.0`.
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Changed
- Cleaned up unused namespace requires in `gcp.genai.core` and `gcp.genai.files.core`.

## 2.12.0.3 (2026-12-29)

- Upstream SDK: unchanged `com.google.genai/google-genai` `2.12.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added

- Added `^:gcp/contract` return metadata annotations across `gcp.genai.async` functions and `gcp.genai.decisions/create` to support runtime checking and tooling contracts.
- Added exported clj-kondo configuration hooks for consumption in user projects.

## 2.12.0.2 (2026-12-27)

- Upstream SDK: `com.google.genai/google-genai` `2.12.0`
- 0e0dc57 async: wrap OperationFuture as EDN across all 50 LRO ops

## 2.12.0.1 (2026-12-27)

- Upstream SDK: `com.google.genai/google-genai` `2.12.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 2.12.0.0 (2026-12-22)

- Upstream SDK: `com.google.genai/google-genai` `2.12.0`
- 6f728f0 generate facades, release gating, discovery WIP
- 272d6ef genai: decision support, full regen
- ed43d00 fix option handling, generate remaining genai subclients
- f84b97a modernize genai wip
- 9729fdd new build+state layout, bq complete
- 028e88a layout tweaks, protobuf-message + union-proto cats
- acc52c4 bq dwim api wip
- df754ae build pass, spinoff foreign
- c1e99bf foreign cert pass
