# gcp.pubsub

[![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.pubsub.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.pubsub) [![cljdoc badge](https://cljdoc.org/badge/com.github.pkpkpk/gcp.pubsub)](https://cljdoc.org/d/com.github.pkpkpk/gcp.pubsub)

Upstream: [`google-cloud-pubsub@1.164.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-pubsub), [`google-api-services-pubsub@v1-rev20260310-2.0.0`](https://github.com/googleapis/google-api-java-client-services/tree/71853cb52ee53d1c4f9de7baa4b49fe406c6735c/clients/google-api-services-pubsub/v1/2.0.0) · [CHANGELOG.md](./CHANGELOG.md) · [All GCP Packages](../../README.md)

edn bindings for the google-cloud-pubsub sdk (upstream `google-cloud-pubsub@1.164.0` + `google-api-services-pubsub@v1-rev20260310-2.0.0`).

## Install (`deps.edn`)

Requires **Clojure 1.12+**.

```clojure
{com.github.pkpkpk/gcp.pubsub {:mvn/version "1.164.0.2"}}
```

## Optional Dependencies

Primary facades load cleanly without these libraries. Add only the coordinates for the optional `aux` namespaces you require:

| Library | Version | Namespace(s) | Reason |
| --- | --- | --- | --- |
| `org.clojure/core.async` | `1.8.741` | `gcp.pubsub.aux.subscriber` | Required only for streaming Pub/Sub subscriptions via gcp.pubsub.aux.subscriber. |

## Client & Quickstart

- Cached client singletons exposed on `gcp.pubsub`: `topic-admin-client`, `subscription-admin-client`, `schema-service-client`.
- Bind the underlying core namespace's `*client*` dynamic var for scoped overrides.

```clojure
(require '[gcp.pubsub :as ps])

(gcp.pubsub/acknowledge "projects/my-project/subscriptions/my-sub" ["ack-id-1"])

(gcp.pubsub/commit-schema "projects/my-project/schemas/my-schema" {:name "projects/my-project/schemas/my-schema" :type "AVRO" :definition "{\"type\":\"record\",\"name\":\"User\",\"fields\":[{\"name\":\"name\",\"type\":\"string\"}]}"})
```

## Invariants & Conventions

- Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`.
- Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation.
- Paginated `list*` operations return lazy Clojure sequences.
- **Data-plane helpers:** `gcp.pubsub.Publisher` (zero extra deps) and `gcp.pubsub.aux.subscriber` (requires optional `org.clojure/core.async`).

## Operations

| Group | Ops | Operations |
| --- | ---: | --- |
| `async-data-plane` | 11 | Publisher/from-edn, Publisher/get-batching-settings, Publisher/get-hedging-settings, Publisher/publish, Publisher/publish-all-outstanding, Publisher/publish-message, Publisher/resume-publish, Publisher/shutdown, subscriber/shutdown, subscriber/subscribe, subscriber/subscribe-channel |
| `schema-administration` | 13 | commit-schema, create-schema, delete-schema, delete-schema-revision, get-schema, get-schema-iam-policy, list-schema-revisions, list-schemas, rollback-schema, set-schema-iam-policy, test-schema-iam-permissions, validate-message, validate-schema |
| `subscription-administration` | 18 | acknowledge, create-snapshot, create-subscription, delete-snapshot, delete-subscription, get-snapshot, get-subscription, get-subscription-iam-policy, list-snapshots, list-subscriptions, modify-ack-deadline, modify-push-config, pull, seek, set-subscription-iam-policy, test-subscription-iam-permissions, update-snapshot, update-subscription |
| `topic-administration` | 12 | create-topic, delete-topic, detach-subscription, get-topic, get-topic-iam-policy, list-topic-snapshots, list-topic-subscriptions, list-topics, publish, set-topic-iam-policy, test-topic-iam-permissions, update-topic |

## Offline Discovery

```clojure
(require '[gcp.pubsub :as ps])

(ps/discover)                         ;; summary, groups, op/schema counts
(ps/discover :readme)                 ;; this package README (offline from JAR)
(ps/discover :search "acknowledge") ;; offline search
(ps/discover :schema :gcp.pubsub/Publisher {:depth 2})
(ps/discover :contract 'acknowledge)
(ps/discover :validate 'acknowledge ...)
```

---

### See Also

- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).
- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/pubsub/README.md`.
