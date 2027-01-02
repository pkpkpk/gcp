# Changelog

## 2027.01.02.113212 (2027-01-02)

<!-- SUMMARY: Adds client lifecycle (with-client/close!) and schema key helpers to gcp.global, unifies offline discovery onto :readme, and marks gcp.foreign.* ^:no-doc for cljdoc. -->

### Added
- Added `with-client` macro and nil-safe, idempotent `close!` (supporting `AutoCloseable` and GAX `BackgroundResource`) to `gcp.global` for client lifecycle management.
- Added `assoc-map-schema`, `stringify-keys`, and `keywordize-keys` helpers to `gcp.global`.
- Added `:readme` action (`gcp.global.discovery/readme`) for reading bundled per-package offline READMEs, keeping `:primer` as a backward-compatible alias.

### Changed
- Marked foreign binding namespaces (`gcp.foreign.*`) as `^:no-doc` to exclude low-level interop namespaces from public documentation and unblock `cljdoc.org` analysis.
- Explicitly marked earmuffed vars in `gcp.global.discovery` (`*packages*`, `*discovery-cache*`) as `^:dynamic` to eliminate reload warnings.

## 2026.12.29.120856 (2026-12-29)

<!-- SUMMARY: AOT-safe defdwim with lazy arities, centralized execute!/check-return!, canonical return contracts, and leaner runtime without eager sci. -->

### Added
- Centralized `gcp.global/execute!` and `gcp.global/-execute!` multimethod dispatch, plus fast-path macro `gcp.global/check-return!` and `gcp.global/{instrument!,unstrument!}` for opt-in strict return-contract checking.
- `gcp.dwim/verify-commands!` and `gcp.dwim/command->fn-schema` for pure-EDN command validation and lazy Malli `[:function ...]` schema derivation.
- `gcp.global.manifest/library-version` (resolved from `pom.properties` / `MANIFEST.MF`) wired into mismatch issue URLs and DWIM error telemetry.
- `gcp.global.discovery/contract` helper for querying operation contract metadata.

### Changed
- `defdwim` now emits pure EDN command maps with lazy per-environment arity caching, fixing downstream `compile-clj` AOT failures and avoiding eager schema compilation on load.
- Removed eager `sci/copy-ns` bootstrapping from `gcp.global`, reducing load-time footprint.
- Switched `*validator-cache*` to `SoftReference` entries invalidated by a monotonic registry version counter.
- Cleared reflection warnings in `gcp.global.manifest` and `gcp.global`.
