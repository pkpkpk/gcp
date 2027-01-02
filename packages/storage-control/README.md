# gcp.storage-control

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.storage-control.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.storage-control) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.storage-control)](https://cljdoc.org/d/com.github.pkpkpk/gcp.storage-control)

Upstream: [`google-cloud-storage-control@2.82.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-storage/google-cloud-storage-control) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-storage-control sdk (upstream `google-cloud-storage-control@2.82.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.storage-control {:mvn/version "2.82.0.3"}}
```

## Client & Quickstart

- `(gcp.storage-control/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.storage-control.core/*client* ...] ...)`.

```clojure
(require '[gcp.storage-control :as sc])

(gcp.storage-control/create-anywhere-cache-async {:request {:parent "projects/my-project/buckets/my-bucket" :anywhereCache {:admissionPolicy "admit-on-first-miss"}}})

(gcp.storage-control/create-folder {:parent "projects/my-project/buckets/my-hns-bucket" :folder {} :folderId "books/biographies/"})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `operations` | 39 | create-anywhere-cache-async, create-folder, create-managed-folder, create-rapid-cache-async, delete-folder, delete-folder-recursive-async, delete-managed-folder, disable-anywhere-cache, disable-rapid-cache-async, get-anywhere-cache, get-folder, get-folder-intelligence-config, get-iam-policy, get-intelligence-finding, get-intelligence-finding-revision, get-managed-folder, get-organization-intelligence-config, get-project-intelligence-config, get-rapid-cache, get-storage-layout, list-anywhere-caches, list-folders, list-intelligence-finding-revisions, list-intelligence-findings, list-managed-folders, list-rapid-caches, pause-anywhere-cache, rename-folder-async, resume-anywhere-cache, set-iam-policy, summarize-intelligence-findings, test-iam-permissions, update-anywhere-cache-async, update-folder-intelligence-config, update-managed-folder, update-organization-intelligence-config, update-project-intelligence-config, update-rapid-cache-async, view-object-full-context |

## Offline Discovery

```clojure
(require '[gcp.storage-control :as sc])

(sc/discover)                         ;; summary, groups, op/schema counts
(sc/discover :readme)                 ;; this package README (offline from JAR)
(sc/discover :search "create") ;; offline search
(sc/discover :schema :gcp.storage-control/StorageControlSettings {:depth 2})
(sc/discover :contract 'create-anywhere-cache-async)
(sc/discover :validate 'create-anywhere-cache-async ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/storage-control/README.md`.
