# gcp.developer-knowledge

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.developer-knowledge.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.developer-knowledge) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.developer-knowledge)](https://cljdoc.org/d/com.github.pkpkpk/gcp.developer-knowledge)

Upstream: [`google-cloud-developer-knowledge@0.14.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-developerknowledge) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-developer-knowledge sdk (upstream `google-cloud-developer-knowledge@0.14.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.developer-knowledge {:mvn/version "0.14.0.2"}}
```

## Client & Quickstart

- `(gcp.developer-knowledge/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.developer-knowledge.core/*client* ...] ...)`.

```clojure
(require '[gcp.developer-knowledge :as dk])

(gcp.developer-knowledge/answer-query "How do BigQuery partitioned tables work?")

(gcp.developer-knowledge/batch-get-documents ["documents/docs.cloud.google.com/bigquery/docs/tables"])
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `documents` | 2 | batch-get-documents, get-document |
| `query` | 1 | answer-query |
| `search` | 1 | search-document-chunks |

## Offline Discovery

```clojure
(require '[gcp.developer-knowledge :as dk])

(dk/discover)                         ;; summary, groups, op/schema counts
(dk/discover :readme)                 ;; this package README (offline from JAR)
(dk/discover :search "answer") ;; offline search
(dk/discover :schema :gcp.developer-knowledge/DeveloperKnowledgeSettings {:depth 2})
(dk/discover :contract 'answer-query)
(dk/discover :validate 'answer-query ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/developer-knowledge/README.md`.
