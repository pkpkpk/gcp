# Changelog

## 2.80.0.3 (2027-01-02)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-bigquery` `2.80.0`.
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Added
- Generated updated package facades and verified README documentation.

## 2.80.0.2 (2026-12-29)

- Upstream SDK status: unchanged `com.google.cloud/google-cloud-bigquery` `2.80.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Added explicit `client` arities across `gcp.bigquery.aux` functions (`get-schema`, `export-query`, `extract-table`, `export-from-temp`, `load-local-file`, `open-csv-writer`, `extract-jsonl`, `extract-parquet`, `clone-table`) for passing custom client instances.
- Added `AVRO` and `PARQUET` format support to `gcp.bigquery.aux/export-query`.

### Changed
- Added formal `:gcp/contract` specifications across all `gcp.bigquery.aux` functions.
- Optimized `:gcp.bigquery/TableResult` schema verification to evaluate lazy row sequences in O(1) time without realizing results.

### Fixed
- Fixed malformed `EXPORT DATA` SQL options clause in `gcp.bigquery.aux/export-query`.

## 2.80.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.80.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 2.80.0.0 (2026-12-22)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.78.0` -> `2.80.0`
- 6f728f0 generate facades, release gating, discovery WIP

## 2.78.0.1 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.78.0`
- d5136ba init gcp.developer-knowledge

## 2.78.0.0 (2026-12-09)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.71.0` -> `2.78.0`
- 837269e regen bq
- f1bf13b dry & fuzz bq arities

## 2.71.0.5 (2026-10-16)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.71.0`
- 2f9c44c empty types, field test for mode=REPEATED and QPV arrays
- ae7e3af bq: typed-null keys, finish singleton wrapped ttypes in field test
- 1373e3b bq: settle wrapped types, add range check to  NUMERIC schema

## 2.71.0.4 (2026-10-12)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.71.0`
- 9a13d64 bq: test alignment of Field/FieldValue/QueryParamValue for all unwrapped types
- 48092cd bq: bake in :useInt64Timestamps
- 6369eeb flatten ::bq/Field schema, field-test WIP

## 2.71.0.3 (2026-10-06)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.71.0`
- c188a10 dwim: track branch in arity mismatch walk
- dc2179f reorg bq tests
- 11618ab bq crud test wip
- 0bb0964 more bq dwim polish

## 2.71.0.2 (2026-09-24)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0` -> `2.71.0`
- 005fdd2 improve dwim errors, emit dwim command maps
- b149be1 resync bq, improved dwim arity messages
- 1ec9ba1 bq dwim facelift
- f9855f2 bq expo timestamp fix
- 6e6374f fix bq.LoadJobConfiguration bug

## 2.62.0.8 (2026-05-03)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- b6e898e baux/export-from-temp

## 2.62.0.7 (2026-05-02)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- 76d4567 bq.aux/export-query, add threeten to global

## 2.62.0.6 (2026-04-23)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- ff8caf3 emit side effects w/ instance-schema, expand BQO & SO; update gax retrying

## 2.62.0.5 (2026-04-21)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- a739a0c more BQ structural poly

## 2.62.0.4 (2026-04-18)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- acec0e8 regen bq
- b136526 eager seq to-edn, bq job api fixes

## 2.62.0.3 (2026-04-13)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- Maintenance release.

## 2.62.0.2 (2026-04-13)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- Maintenance release.

## 2.62.0.1 (2026-04-10)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- 38fb020 bq/q fixes

## 2.62.0.0 (2026-04-05)

- Upstream SDK: `com.google.cloud/google-cloud-bigquery` `2.62.0`
- 9729fdd new build+state layout, bq complete
- 028e88a layout tweaks, protobuf-message + union-proto cats
- acc52c4 bq dwim api wip
- df754ae build pass, spinoff foreign
- 466d8dc foreign pass
- 7ede633 fuzz pass
- 0b78709 reorg to package layout, colocate schemas
