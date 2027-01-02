# gcp.logging

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.logging.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.logging) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.logging)](https://cljdoc.org/d/com.github.pkpkpk/gcp.logging)

Upstream: [`google-cloud-logging@3.47.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-logging) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-logging sdk (upstream `google-cloud-logging@3.47.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.logging {:mvn/version "3.47.0.2"}}
```

## Client & Quickstart

- `(gcp.logging/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.logging.core/*client* ...] ...)`.

```clojure
(require '[gcp.logging :as log])

(gcp.logging/create-exclusion {:exclusion {:name "my-exclusion" :filter "resource.type=gcs_bucket severity<ERROR"}})

(gcp.logging/create-metric {:metric {:name "severe-errors" :filter "severity>=ERROR"}})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `operations` | 27 | create-exclusion, create-metric, create-sink, delete-exclusion, delete-log, delete-metric, delete-sink, flush, get-exclusion, get-flush-severity, get-metric, get-sink, get-write-synchronicity, list-MRDs, list-exclusions, list-log-entries, list-logs, list-metrics, list-sinks, populate-metadata, set-flush-severity, set-write-synchronicity, tail-log-entries, update-exclusion, update-metric, update-sink, write |

## Offline Discovery

```clojure
(require '[gcp.logging :as log])

(log/discover)                         ;; summary, groups, op/schema counts
(log/discover :readme)                 ;; this package README (offline from JAR)
(log/discover :search "create") ;; offline search
(log/discover :schema :gcp.logging/Exclusion {:depth 2})
(log/discover :contract 'create-exclusion)
(log/discover :validate 'create-exclusion ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/logging/README.md`.
