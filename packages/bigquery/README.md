# gcp.bigquery

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.bigquery.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.bigquery) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.bigquery)](https://cljdoc.org/d/com.github.pkpkpk/gcp.bigquery)

Upstream: [`google-cloud-bigquery@2.80.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-bigquery), [`google-api-services-bigquery@v2-rev20260731-2.0.0`](https://github.com/googleapis/google-api-java-client-services/tree/71853cb52ee53d1c4f9de7baa4b49fe406c6735c/clients/google-api-services-bigquery/v2/2.0.0) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-bigquery sdk (upstream `google-cloud-bigquery@2.80.0` + `google-api-services-bigquery@v2-rev20260731-2.0.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.bigquery {:mvn/version "2.80.0.2"}}
```

## Client & Quickstart

- `(gcp.bigquery/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.bigquery.core/*client* ...] ...)`.

```clojure
(require '[gcp.bigquery :as bq])

(gcp.bigquery/cancel-job "my_job_id")

(gcp.bigquery/create-connection)
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Aux helpers:** `gcp.bigquery.aux` provides export, extract, clone, schema, CSV writer, and local file load helpers.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `aux` | 9 | aux/clone-table, aux/export-from-temp, aux/export-query, aux/extract-jsonl, aux/extract-parquet, aux/extract-table, aux/get-schema, aux/load-local-file, aux/open-csv-writer |
| `connections` | 2 | create-connection, writer |
| `datasets` | 5 | create-dataset, delete-dataset, get-dataset, list-datasets, update-dataset |
| `iam` | 3 | get-iam-policy, set-iam-policy, test-iam-permissions |
| `jobs` | 9 | cancel-job, create-job, delete-job, done?, get-job, list-jobs, query, query-with-timeout, wait-for |
| `models` | 4 | delete-model, get-model, list-models, update-model |
| `routines` | 5 | create-routine, delete-routine, get-routine, list-routines, update-routine |
| `tables` | 8 | create-table, delete-table, get-table, insert-all, list-partitions, list-table-data, list-tables, update-table |

## Offline Discovery

```clojure
(require '[gcp.bigquery :as bq])

(bq/discover)                         ;; summary, groups, op/schema counts
(bq/discover :readme)                 ;; this package README (offline from JAR)
(bq/discover :search "cancel") ;; offline search
(bq/discover :schema :gcp.bigquery/Acl {:depth 2})
(bq/discover :contract 'cancel-job)
(bq/discover :validate 'cancel-job ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/bigquery/README.md`.
