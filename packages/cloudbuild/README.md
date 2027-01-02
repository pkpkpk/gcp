# gcp.cloudbuild

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.cloudbuild.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.cloudbuild) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.cloudbuild)](https://cljdoc.org/d/com.github.pkpkpk/gcp.cloudbuild)

Upstream: [`google-cloud-build@3.108.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-cloudbuild) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-build sdk (upstream `google-cloud-build@3.108.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.cloudbuild {:mvn/version "3.108.0.0"}}
```

## Client & Quickstart

- **Shared singleton (default):** `(gcp.cloudbuild/client)` (or with opts map) caches and reuses one client per config; do **not** close shared singletons.
- **Disposable client:** `(gcp.cloudbuild/new-client)` creates an uncached instance — wrap in `(gcp.global/with-client [c (gcp.cloudbuild/new-client)] ...)` or call `(gcp.global/close! c)`. Use `(gcp.cloudbuild/close-clients!)` on shutdown.

```clojure
(require '[gcp.cloudbuild :as cloudbuild])

(cloudbuild/discover)
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `builds` | 7 | approve-build-async, cancel-build, create-build-async, get-build, get-default-service-account, list-builds, retry-build-async |
| `legacy-scm` | 12 | batch-create-bitbucket-server-connected-repositories-async, create-bitbucket-server-config-async, create-git-hub-enterprise-config-async, delete-bitbucket-server-config-async, delete-git-hub-enterprise-config-async, get-bitbucket-server-config, get-git-hub-enterprise-config, list-bitbucket-server-configs, list-bitbucket-server-repositories, list-git-hub-enterprise-configs, update-bitbucket-server-config-async, update-git-hub-enterprise-config-async |
| `triggers` | 6 | create-build-trigger, delete-build-trigger, get-build-trigger, list-build-triggers, run-build-trigger-async, update-build-trigger |
| `webhooks` | 4 | receive-git-hub-dot-com-webhook, receive-regional-webhook, receive-trigger-webhook, receive-webhook |
| `worker-pools` | 5 | create-worker-pool-async, delete-worker-pool-async, get-worker-pool, list-worker-pools, update-worker-pool-async |
| `connections` | 5 | create-connection-async, delete-connection-async, get-connection, list-connections, update-connection-async |
| `iam-policy` | 3 | get-iam-policy, set-iam-policy, test-iam-permissions |
| `repositories` | 9 | batch-create-repositories-async, create-repository-async, delete-repository-async, fetch-git-refs, fetch-linkable-repositories, fetch-read-token, fetch-read-write-token, get-repository, list-repositories |

## Offline Discovery

```clojure
(require '[gcp.cloudbuild :as cloudbuild])

(cloudbuild/discover)                         ;; summary, groups, op/schema counts
(cloudbuild/discover :readme)                 ;; this package README (offline from JAR)
(cloudbuild/discover :search "approve") ;; offline search
(cloudbuild/discover :schema :gcp.cloudbuild/CloudBuildSettings {:depth 2})
(cloudbuild/discover :contract 'approve-build-async)
(cloudbuild/discover :validate 'approve-build-async ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/cloudbuild/README.md`.
