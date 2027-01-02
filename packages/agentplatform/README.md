# gcp.agentplatform

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.agentplatform.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.agentplatform) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.agentplatform)](https://cljdoc.org/d/com.github.pkpkpk/gcp.agentplatform)

Upstream: [`google-cloud-agentplatform@0.10.0`](https://github.com/googleapis/java-vertexai/tree/48c09a6aebaf2286b199a08819fbf4ae85e5f47f) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-agentplatform sdk (upstream `google-cloud-agentplatform@0.10.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.agentplatform {:mvn/version "0.10.0.0"}}
```

## Client & Quickstart

- **Shared singleton (default):** `(gcp.agentplatform/client)` (or with opts map) caches and reuses one client per config; do **not** close shared singletons.
- **Disposable client:** `(gcp.agentplatform/new-client)` creates an uncached instance — wrap in `(gcp.global/with-client [c (gcp.agentplatform/new-client)] ...)` or call `(gcp.global/close! c)`. Use `(gcp.agentplatform/close-clients!)` on shutdown.

```clojure
(require '[gcp.agentplatform :as agentplatform])

(agentplatform/discover)
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `async` | 3 | async/detect-content, async/get-snapshot-operation, async/get-template-operation |
| `aux` | 1 | aux/wait-operation! |
| `detections` | 1 | detections/detect-content |
| `sandboxes` | 6 | sandboxes/create, sandboxes/delete, sandboxes/execute-code, sandboxes/get, sandboxes/get-operation, sandboxes/list |
| `snapshots` | 5 | sandbox-snapshots/create, sandbox-snapshots/delete, sandbox-snapshots/get, sandbox-snapshots/get-operation, sandbox-snapshots/list |
| `templates` | 5 | sandbox-templates/create, sandbox-templates/delete, sandbox-templates/get, sandbox-templates/get-operation, sandbox-templates/list |

## Offline Discovery

```clojure
(require '[gcp.agentplatform :as agentplatform])

(agentplatform/discover)                         ;; summary, groups, op/schema counts
(agentplatform/discover :readme)                 ;; this package README (offline from JAR)
(agentplatform/discover :search "detect") ;; offline search
(agentplatform/discover :schema :gcp.agentplatform/ClientConfig {:depth 2})
(agentplatform/discover :contract 'detect-content)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/agentplatform/README.md`.
