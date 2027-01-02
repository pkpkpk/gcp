# gcp.iam-credentials

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.iam-credentials.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.iam-credentials) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.iam-credentials)](https://cljdoc.org/d/com.github.pkpkpk/gcp.iam-credentials)

Upstream: [`google-cloud-iamcredentials@2.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-iamcredentials) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-iamcredentials sdk (upstream `google-cloud-iamcredentials@2.106.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.iam-credentials {:mvn/version "2.106.0.2"}}
```

## Client & Quickstart

- `(gcp.iam-credentials/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.iam-credentials.core/*client* ...] ...)`.

```clojure
(require '[gcp.iam-credentials :as iam-cred])

(gcp.iam-credentials/generate-access-token "projects/-/serviceAccounts/sa@project-id.iam.gserviceaccount.com" ["https://www.googleapis.com/auth/cloud-platform"])

(gcp.iam-credentials/generate-id-token "projects/-/serviceAccounts/sa@project.iam.gserviceaccount.com" "https://example.com")
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `signing` | 2 | sign-blob, sign-jwt |
| `tokens` | 2 | generate-access-token, generate-id-token |

## Offline Discovery

```clojure
(require '[gcp.iam-credentials :as iam-cred])

(iam-cred/discover)                         ;; summary, groups, op/schema counts
(iam-cred/discover :readme)                 ;; this package README (offline from JAR)
(iam-cred/discover :search "generate") ;; offline search
(iam-cred/discover :schema :gcp.iam-credentials/IamCredentialsSettings {:depth 2})
(iam-cred/discover :contract 'generate-access-token)
(iam-cred/discover :validate 'generate-access-token ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/iam-credentials/README.md`.
