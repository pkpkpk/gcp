# gcp.compute

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.compute.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.compute) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.compute)](https://cljdoc.org/d/com.github.pkpkpk/gcp.compute)

Upstream: [`google-cloud-compute@1.116.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-compute) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-compute sdk (upstream `google-cloud-compute@1.116.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.compute {:mvn/version "1.116.0.0"}}
```

## Client & Quickstart

- **Shared singleton (default):** `(gcp.compute.instances/client)` (or with opts map) caches and reuses one client per config; do **not** close shared singletons.
- **Disposable client:** `(gcp.compute.instances/new-client)` creates an uncached instance — wrap in `(gcp.global/with-client [c (gcp.compute.instances/new-client)] ...)` or call `(gcp.global/close! c)`. Use `(gcp.compute.instances/close-clients!)` on shutdown.

```clojure
(require '[gcp.compute.instances :as instances]
         '[gcp.compute.aux :as aux])

(instances/list "my-project" "us-central1-a")

(aux/boot-disk-from-family {:image-project "debian-cloud" :family "debian-12"})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.
- **Compute helpers (`gcp.compute.aux`):** use `wait-operation!` / `ensure-operation-ok!` (GCE HTTP/operation errors arrive inside the completed Operation body), `boot-disk-from-family`, `spot-scheduling`, `default-network-interface`, `metadata-items`, and kill-switch-guarded `with-ephemeral-instance`.

## Operations

| Facade | Ops | Sample Operations |
| --- | ---: | --- |
| `gcp.compute.instances` | 58 | add-access-config-async, add-network-interface-async, add-resource-policies-async, aggregated-list, attach-disk-async, ... |
| `gcp.compute.zone-operations` | 3 | delete, get, list |
| `gcp.compute.region-operations` | 3 | delete, get, list |
| `gcp.compute.global-operations` | 4 | aggregated-list, delete, get, list |
| `gcp.compute.disks` | 19 | add-resource-policies-async, aggregated-list, bulk-insert-async, bulk-set-labels-async, create-snapshot-async, ... |
| `gcp.compute.images` | 11 | delete-async, deprecate-async, get, get-from-family, get-iam-policy, ... |
| `gcp.compute.machine-types` | 3 | aggregated-list, get, list |
| `gcp.compute.zones` | 2 | get, list |
| `gcp.compute.regions` | 2 | get, list |
| `gcp.compute.projects` | 14 | disable-xpn-host-async, disable-xpn-resource-async, enable-xpn-host-async, enable-xpn-resource-async, get, ... |

## Offline Discovery

```clojure
(require '[gcp.compute.instances :as instances])

(instances/discover)                         ;; summary, groups, op/schema counts
(instances/discover :readme)                 ;; this package README (offline from JAR)
(instances/discover :search "add") ;; offline search
(instances/discover :schema :gcp.compute.instances.core/AddAccessConfigAsync {:depth 2})
(instances/discover :contract 'add-access-config-async)
(instances/discover :validate 'add-access-config-async ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/compute/README.md`.
