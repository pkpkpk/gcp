# gcp.tasks

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.tasks.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.tasks) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.tasks)](https://cljdoc.org/d/com.github.pkpkpk/gcp.tasks)

Upstream: [`google-cloud-tasks@2.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-tasks) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-tasks sdk (upstream `google-cloud-tasks@2.106.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.tasks {:mvn/version "2.106.0.2"}}
```

## Client & Quickstart

- `(gcp.tasks/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.tasks.core/*client* ...] ...)`.

```clojure
(require '[gcp.tasks :as tasks])

(gcp.tasks/batch-delete-tasks-async {:request {:parent "projects/my-project/locations/my-location/queues/my-queue" :names ["projects/my-project/locations/my-location/queues/my-queue/tasks/my-task"]}})

(gcp.tasks/create-queue {:parent "projects/my-project/locations/us-central1" :queue {:name "projects/my-project/locations/us-central1/queues/my-queue"}})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `cmek` | 2 | get-cmek-config, update-cmek-config |
| `iam` | 3 | get-iam-policy, set-iam-policy, test-iam-permissions |
| `locations` | 2 | get-location, list-locations |
| `queues` | 8 | create-queue, delete-queue, get-queue, list-queues, pause-queue, purge-queue, resume-queue, update-queue |
| `tasks` | 7 | batch-create-tasks-async, batch-delete-tasks-async, create-task, delete-task, get-task, list-tasks, run-task |

## Offline Discovery

```clojure
(require '[gcp.tasks :as tasks])

(tasks/discover)                         ;; summary, groups, op/schema counts
(tasks/discover :readme)                 ;; this package README (offline from JAR)
(tasks/discover :search "batch") ;; offline search
(tasks/discover :schema :gcp.tasks/CloudTasksSettings {:depth 2})
(tasks/discover :contract 'batch-create-tasks-async)
(tasks/discover :validate 'batch-create-tasks-async ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/tasks/README.md`.
