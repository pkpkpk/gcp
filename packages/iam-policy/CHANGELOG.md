# Changelog

## 1.103.0.4 (2027-01-02)

- Upstream SDK status: `com.google.cloud/google-iam-policy` `1.103.0` (unchanged)
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md))

### Changed
- Regenerated generated facades and API bindings for `access-policies`, `policies`, `policy-bindings`, and `principal-access-boundary-policies`.

## 1.103.0.3 (2026-12-29)

- Upstream SDK: unchanged `com.google.cloud/google-iam-policy` `1.103.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Exported clj-kondo linting configuration for consumer projects.

### Changed
- Standardized long-running operation (LRO) return metadata specifications to structured contracts across access policies, policies, policy bindings, and principal access boundary policies.

## 1.103.0.2 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-iam-policy` `1.103.0`
- 0e0dc57 async: wrap OperationFuture as EDN across all 50 LRO ops

## 1.103.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-iam-policy` `1.103.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 1.103.0.0 (2026-12-25)

- Upstream SDK: `com.google.cloud/google-iam-policy` `1.103.0`
- 9d13b05 Fix IAM test/facade gates and record unit test stamps
- cd76637 iam sdks wip
- 1e6ea18 iam sdks WIP
