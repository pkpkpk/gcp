# gcp.iam-admin

edn bindings for the google-iam-admin sdk (upstream `google-iam-admin@3.101.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.iam-admin {:mvn/version "3.101.0.2"}}
```

## Client & Quickstart

- `(gcp.iam-admin/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.iam-admin.core/*client* ...] ...)`.

```clojure
(require '[gcp.iam-admin :as iam])

(gcp.iam-admin/create-role {:parent "projects/my-project" :roleId "myRoleId" :role {:title "My Role"}})

(gcp.iam-admin/create-service-account "projects/my-project" "my-account-id")
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `iam-policy` | 4 | get-iam-policy, lint-policy, set-iam-policy, test-iam-permissions |
| `keys` | 7 | create-service-account-key, delete-service-account-key, disable-service-account-key, enable-service-account-key, get-service-account-key, list-service-account-keys, upload-service-account-key |
| `query` | 3 | query-auditable-services, query-grantable-roles, query-testable-permissions |
| `roles` | 6 | create-role, delete-role, get-role, list-roles, undelete-role, update-role |
| `service-accounts` | 9 | create-service-account, delete-service-account, disable-service-account, enable-service-account, get-service-account, list-service-accounts, patch-service-account, undelete-service-account, update-service-account |

## Offline Discovery

```clojure
(require '[gcp.iam-admin :as iam])

(iam/discover)                         ;; summary, groups, op/schema counts
(iam/discover :readme)                 ;; this package README (offline from JAR)
(iam/discover :search "create") ;; offline search
(iam/discover :schema :gcp.iam-admin/IAMSettings {:depth 2})
(iam/discover :contract 'create-role)
(iam/discover :validate 'create-role ...)
```
