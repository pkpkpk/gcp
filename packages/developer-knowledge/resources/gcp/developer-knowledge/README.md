# gcp.developer-knowledge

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
