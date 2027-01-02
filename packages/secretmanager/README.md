# gcp.secretmanager

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.secretmanager.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.secretmanager) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.secretmanager)](https://cljdoc.org/d/com.github.pkpkpk/gcp.secretmanager)

Upstream: [`google-cloud-secretmanager@2.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-secretmanager) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-secretmanager sdk (upstream `google-cloud-secretmanager@2.106.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.secretmanager {:mvn/version "2.106.0.1"}}
```

## Client & Quickstart

- `(gcp.secretmanager/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.secretmanager.core/*client* ...] ...)`.

```clojure
(require '[gcp.secretmanager :as sm])

(gcp.secretmanager/access-secret-version "projects/my-project/secrets/my-secret/versions/latest")

(gcp.secretmanager/add-secret-version {:parent "projects/my-project/secrets/my-secret" :payload {:data (com.google.protobuf.ByteString/copyFromUtf8 "secret-data")}})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `iam` | 3 | get-iam-policy, set-iam-policy, test-iam-permissions |
| `rotation` | 2 | enable-managed-rotation, rotate-secret |
| `secrets` | 5 | create-secret, delete-secret, get-secret, list-secrets, update-secret |
| `versions` | 7 | access-secret-version, add-secret-version, destroy-secret-version, disable-secret-version, enable-secret-version, get-secret-version, list-secret-versions |

## Offline Discovery

```clojure
(require '[gcp.secretmanager :as sm])

(sm/discover)                         ;; summary, groups, op/schema counts
(sm/discover :readme)                 ;; this package README (offline from JAR)
(sm/discover :search "access") ;; offline search
(sm/discover :schema :gcp.secretmanager/SecretManagerServiceSettings {:depth 2})
(sm/discover :contract 'access-secret-version)
(sm/discover :validate 'access-secret-version ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/secretmanager/README.md`.
