# gcp.storage

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.storage.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.storage) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.storage)](https://cljdoc.org/d/com.github.pkpkpk/gcp.storage)

Upstream: [`google-cloud-storage@2.82.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-storage), [`google-api-services-storage@v1-rev20261117-2.9.4`](https://github.com/googleapis/google-api-java-client-services/tree/3305327c47fddce3451175b8ae1c19f64182ddf5/clients/google-api-services-storage/v2/2.0.0) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-storage sdk (upstream `google-cloud-storage@2.82.0` + `google-api-services-storage@v1-rev20261117-2.9.4`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.storage {:mvn/version "2.82.0.2"}}
```

## Optional Dependencies

Primary facades load cleanly without these libraries. Add only the coordinates for the optional `aux` namespaces you require:

| Library | Version | Namespace(s) | Reason |
| --- | --- | --- | --- |
| `org.clojure/data.fressian` | `1.0.0` | `gcp.storage.aux.fressian` | Required only for Fressian-encoded GCS blobs and streams via gcp.storage.aux.fressian. |

## Client & Quickstart

- `(gcp.storage/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.storage.core/*client* ...] ...)`.

```clojure
(require '[gcp.storage :as gcs])

(gcp.storage/batch [{:op :delete :blobId {:bucket "my-bucket" :name "file.txt"}}])

(gcp.storage/blob-appendable-upload {:blobId {:bucket "my-bucket" :name "my-blob"}})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Aux helpers:** `gcp.storage.aux` (JSONL/gzip streams, zero extra deps), `gcp.storage.aux.hive-writer` (zero extra deps), and `gcp.storage.aux.fressian` (requires optional `org.clojure/data.fressian`).

## Operations

| Facade | Ops | Sample Operations |
| --- | ---: | --- |
| `gcp.storage` | 64 | batch, blob-appendable-upload, blob-read-session, blob-write-session, compose-blobs, ... |
| `gcp.storage.transfer-manager` | 2 | download-blobs, upload-files |
| `gcp.storage.multipart-upload` | 6 | abort-multipart-upload, complete-multipart-upload, create-multipart-upload, list-multipart-uploads, list-parts, ... |

## Offline Discovery

```clojure
(require '[gcp.storage :as gcs])

(gcs/discover)                         ;; summary, groups, op/schema counts
(gcs/discover :readme)                 ;; this package README (offline from JAR)
(gcs/discover :search "batch") ;; offline search
(gcs/discover :schema :gcp.storage/Acl {:depth 2})
(gcs/discover :contract 'batch)
(gcs/discover :validate 'batch ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/storage/README.md`.
