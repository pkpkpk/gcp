# gcp.run

edn bindings for the google-cloud-run sdk (upstream `google-cloud-run@0.106.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.run {:mvn/version "0.106.0.2"}}
```

## Client & Quickstart

- `(gcp.run.services/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.run.services.core/*client* ...] ...)`.

```clojure
(require '[gcp.run.services :as services])

(gcp.run.services/create-service-async {:request {:parent "projects/my-project/locations/us-central1" :service {:template {:containers [{:image "us-docker.pkg.dev/cloudrun/container/hello"}]}}}})

(gcp.run.services/delete-service-async "projects/my-project/locations/us-central1/services/my-service")
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.

## Operations

| Facade | Ops | Sample Operations |
| --- | ---: | --- |
| `gcp.run.services` | 8 | create-service-async, delete-service-async, get-iam-policy, get-service, list-services, ... |
| `gcp.run.jobs` | 9 | create-job-async, delete-job-async, get-iam-policy, get-job, list-jobs, ... |
| `gcp.run.executions` | 4 | cancel-execution-async, delete-execution-async, get-execution, list-executions |
| `gcp.run.tasks` | 2 | get-task, list-tasks |
| `gcp.run.revisions` | 3 | delete-revision-async, get-revision, list-revisions |
| `gcp.run.worker-pools` | 8 | create-worker-pool-async, delete-worker-pool-async, get-iam-policy, get-worker-pool, list-worker-pools, ... |
| `gcp.run.instances` | 10 | create-instance-async, delete-instance-async, get-iam-policy, get-instance, list-instances, ... |
| `gcp.run.builds` | 1 | submit-build |
| `gcp.run.source-upload` | 1 | upload-source |

## Offline Discovery

```clojure
(require '[gcp.run.services :as services])

(services/discover)                         ;; summary, groups, op/schema counts
(services/discover :readme)                 ;; this package README (offline from JAR)
(services/discover :search "create") ;; offline search
(services/discover :schema :gcp.run.services.core/CreateServiceAsync {:depth 2})
(services/discover :contract 'create-service-async)
(services/discover :validate 'create-service-async ...)
```
