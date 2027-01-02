# Changelog

## 2.82.0.3 (2027-01-02)

- Upstream SDK: unchanged `com.google.cloud/google-cloud-storage` `2.82.0`.
- Runtime: bumped `gcp.global` to `2027.01.02.113212` ([global changelog](../global/CHANGELOG.md)).

### Changed
- **Optional dependency (`org.clojure/data.fressian`):** Removed `org.clojure/data.fressian` from base transitive dependencies; primary `gcp.storage` facades no longer pull it in. Callers using `gcp.storage.aux.fressian` must declare `org.clojure/data.fressian` (e.g. `1.0.0`) in their own `deps.edn`.
- Regenerated facades and bindings (`gcp.storage`, `gcp.storage.multipart-upload`, `gcp.storage.transfer-manager`) with cleaned docstrings, minimal `:refer-clojure :only`, and bundled offline `README.md` (`(discover :readme)`).

## 2.82.0.2 (2026-12-29)

- Upstream SDK status: unchanged `com.google.cloud/google-cloud-storage` `2.82.0`.
- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).

### Added
- Declared `org.clojure/data.fressian` `1.0.0` in `deps.edn` (previously missing for `gcp.storage.aux.fressian`).
- Added `open-blob-input-stream` and streaming `with-jsonl-stream` helpers to `gcp.storage.aux`, plus `clj-kondo` export metadata and `:gcp/contract` specs for `aux` namespaces.

### Changed
- Added optional `client` parameter arities to `gcp.storage.aux/{read-gzip-bytes,read-jsonl,read-gzipped-jsonl}`.

### Fixed
- Hardened `gcp.storage.aux.fressian` with full channel writes, CRC32C hex formatting (`format-crc32c-hex`), and tight buffer slicing (`byte-buffer->bytes`).
- Hardened `gcp.storage.aux.hive-writer` with lazy session opening, rotation counter resets, safe finalization, and error reporting.
- Cleared reflection warnings across `aux` namespaces.

## 2.82.0.1 (2026-12-27)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.82.0`
- 2da1221 support run/tasks/artifactregistry/scheduler/secretmanager, full regen suite

## 2.82.0.0 (2026-12-22)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.80.0` -> `2.82.0`
- 6f728f0 generate facades, release gating, discovery WIP

## 2.80.0.2 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.80.0`
- a6742f1 fix RetrySettings-to-edn duration conversion and storage test requires/coverage

## 2.80.0.1 (2026-12-14)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.80.0`
- d05fff1 move MultipartUploadSettings and TransferStatus to custom and fix HttpStorageOptions mapping
- 77d248f storage transfer-manager and multipart-upload clients

## 2.80.0.0 (2026-12-10)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.64.1` -> `2.80.0`
- d62db0f basic storage tests
- 096f97f gcs modernization WIP
- 8b7a6b8 modernize storage WIP
- 19030ee modernize storage WIP
- 49ca878 storage: update fressian blob handling, add hivewriter
- e36eb4e storage/BlobWriteSession

## 2.64.1.5 (2026-05-02)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.64.1`
- Maintenance release.

## 2.64.1.4 (2026-04-23)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.64.1`
- ff8caf3 emit side effects w/ instance-schema, expand BQO & SO; update gax retrying

## 2.64.1.3 (2026-04-13)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.64.1`
- Maintenance release.

## 2.64.1.2 (2026-04-13)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.64.1`
- Maintenance release.

## 2.64.1.0 (2026-04-05)

- Upstream SDK: `com.google.cloud/google-cloud-storage` `2.64.1`
- 9729fdd new build+state layout, bq complete
- 028e88a layout tweaks, protobuf-message + union-proto cats
- acc52c4 bq dwim api wip
- df754ae build pass, spinoff foreign
- 466d8dc foreign pass
- 041dafd storage client fix
- 0b78709 reorg to package layout, colocate schemas
