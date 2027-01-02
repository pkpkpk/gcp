# gcp.artifact-registry

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.artifact-registry.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.artifact-registry) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.artifact-registry)](https://cljdoc.org/d/com.github.pkpkpk/gcp.artifact-registry)

Upstream: [`google-cloud-artifact-registry@1.105.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-artifact-registry) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-artifact-registry sdk (upstream `google-cloud-artifact-registry@1.105.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.artifact-registry {:mvn/version "1.105.0.2"}}
```

## Client & Quickstart

- `(gcp.artifact-registry/client)` (or with opts map) caches and reuses one shared client instance per config.
- Override per scope with `(binding [gcp.artifact-registry.core/*client* ...] ...)`.

```clojure
(require '[gcp.artifact-registry :as ar])

(gcp.artifact-registry/batch-delete-versions-async {:names ["projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/1.0.0"]})

(gcp.artifact-registry/create-attachment-async {:parent "projects/my-project/locations/us-central1/repositories/my-repo" :attachmentId "my-attachment" :attachment {:target "projects/my-project/locations/us-central1/repositories/my-repo/packages/my-pkg/versions/v1" :files ["projects/my-project/locations/us-central1/repositories/my-repo/files/sha256:12345"]}})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `apt` | 1 | import-apt-artifacts-async |
| `artifacts` | 1 | export-artifact-async |
| `attachments` | 4 | create-attachment-async, delete-attachment-async, get-attachment, list-attachments |
| `docker-images` | 2 | get-docker-image, list-docker-images |
| `files` | 4 | delete-file-async, get-file, list-files, update-file |
| `iam` | 3 | get-iam-policy, set-iam-policy, test-iam-permissions |
| `locations` | 2 | get-location, list-locations |
| `maven-artifacts` | 2 | get-maven-artifact, list-maven-artifacts |
| `npm-packages` | 2 | get-npm-package, list-npm-packages |
| `packages` | 4 | delete-package-async, get-package, list-packages, update-package |
| `python-packages` | 2 | get-python-package, list-python-packages |
| `repositories` | 5 | create-repository-async, delete-repository-async, get-repository, list-repositories, update-repository |
| `rules` | 5 | create-rule, delete-rule, get-rule, list-rules, update-rule |
| `settings` | 2 | get-project-settings, update-project-settings |
| `tags` | 5 | create-tag, delete-tag, get-tag, list-tags, update-tag |
| `versions` | 5 | batch-delete-versions-async, delete-version-async, get-version, list-versions, update-version |
| `vpcsc` | 2 | get-vpcsc-config, update-vpcsc-config |
| `yum` | 1 | import-yum-artifacts-async |

## Offline Discovery

```clojure
(require '[gcp.artifact-registry :as ar])

(ar/discover)                         ;; summary, groups, op/schema counts
(ar/discover :readme)                 ;; this package README (offline from JAR)
(ar/discover :search "batch") ;; offline search
(ar/discover :schema :gcp.artifact-registry/ArtifactRegistrySettings {:depth 2})
(ar/discover :contract 'batch-delete-versions-async)
(ar/discover :validate 'batch-delete-versions-async ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/artifact-registry/README.md`.
