# gcp.scheduler

edn bindings for the google-cloud-scheduler sdk (upstream `google-cloud-scheduler@2.106.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.scheduler {:mvn/version "2.106.0.1"}}
```

## Client & Quickstart

- `(gcp.scheduler/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.scheduler.core/*client* ...] ...)`.

```clojure
(require '[gcp.scheduler :as sched])

(gcp.scheduler/create-job {:parent "projects/my-project/locations/us-central1" :job {:name "projects/my-project/locations/us-central1/jobs/my-job"}})

(gcp.scheduler/delete-job "projects/my-project/locations/us-central1/jobs/my-job")
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `jobs` | 8 | create-job, delete-job, get-job, list-jobs, pause-job, resume-job, run-job, update-job |
| `locations` | 2 | get-location, list-locations |

## Offline Discovery

```clojure
(require '[gcp.scheduler :as sched])

(sched/discover)                         ;; summary, groups, op/schema counts
(sched/discover :readme)                 ;; this package README (offline from JAR)
(sched/discover :search "create") ;; offline search
(sched/discover :schema :gcp.scheduler/CloudSchedulerSettings {:depth 2})
(sched/discover :contract 'create-job)
(sched/discover :validate 'create-job ...)
```
