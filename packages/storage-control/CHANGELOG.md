# Changelog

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
