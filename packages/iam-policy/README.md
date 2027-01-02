# gcp.iam-policy

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.iam-policy.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.iam-policy) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.iam-policy)](https://cljdoc.org/d/com.github.pkpkpk/gcp.iam-policy)

Upstream: [`google-iam-policy@1.103.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-iam-policy), [`proto-google-iam-v3@1.80.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-iam) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-iam-policy sdk (upstream `google-iam-policy@1.103.0` + `proto-google-iam-v3@1.80.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.iam-policy {:mvn/version "1.103.0.3"}}
```

## Client & Quickstart

- `(gcp.iam-policy.policies/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.iam-policy.policies.core/*client* ...] ...)`.

```clojure
(require '[gcp.iam-policy.policies :as policies])

(gcp.iam-policy.policies/create-policy-async {:request {:parent "policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies" :policy {:displayName "my-policy"}}})

(gcp.iam-policy.policies/delete-policy-async "policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy")
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.

## Operations

| Facade | Ops | Sample Operations |
| --- | ---: | --- |
| `gcp.iam-policy.policies` | 5 | create-policy-async, delete-policy-async, get-policy, list-policies, update-policy-async |
| `gcp.iam-policy.access-policies` | 6 | create-access-policy-async, delete-access-policy-async, get-access-policy, list-access-policies, search-access-policy-bindings, ... |
| `gcp.iam-policy.policy-bindings` | 6 | create-policy-binding-async, delete-policy-binding-async, get-policy-binding, list-policy-bindings, search-target-policy-bindings, ... |
| `gcp.iam-policy.principal-access-boundary-policies` | 6 | create-principal-access-boundary-policy-async, delete-principal-access-boundary-policy-async, get-principal-access-boundary-policy, list-principal-access-boundary-policies, search-principal-access-boundary-policy-bindings, ... |

## Offline Discovery

```clojure
(require '[gcp.iam-policy.policies :as policies])

(policies/discover)                         ;; summary, groups, op/schema counts
(policies/discover :readme)                 ;; this package README (offline from JAR)
(policies/discover :search "create") ;; offline search
(policies/discover :schema :gcp.iam-policy.policies.core/CreatePolicyAsync {:depth 2})
(policies/discover :contract 'create-policy-async)
(policies/discover :validate 'create-policy-async ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/iam-policy/README.md`.
