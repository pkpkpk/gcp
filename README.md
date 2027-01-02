Data-oriented Clojure 1.12+ bindings for Google Cloud Java SDKs (GCS, BigQuery, Pub/Sub, Compute Engine, Cloud Run, Logging, IAM, Secret Manager, Cloud Tasks, Scheduler, Artifact Registry, and Gemini / GenAI), generated directly from upstream Java sources with Malli schemas, DWIM arities, zero-config `clj-kondo` exports, and offline discovery.

<!-- PACKAGES-TABLE:START -->
 lib | facades | upstream | release | changelog
-----|---------|----------|---------|----------
`com.github.pkpkpk/gcp.global` | [`gcp.global`](https://github.com/pkpkpk/gcp/blob/main/packages/global/src/gcp/global.clj), [`gcp.dwim`](https://github.com/pkpkpk/gcp/blob/main/packages/global/src/gcp/dwim.clj), [`gcp.global.discovery`](https://github.com/pkpkpk/gcp/blob/main/packages/global/src/gcp/global/discovery.clj) | — | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.global.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.global) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/global/CHANGELOG.md)
[`com.github.pkpkpk/gcp.agentplatform`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/README.md) | [`gcp.agentplatform`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/src/main/gcp/agentplatform.clj), [`.async`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/src/main/gcp/agentplatform/async.clj), [`.aux`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/src/main/gcp/agentplatform/aux.clj), [`.detections`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/src/main/gcp/agentplatform/detections.clj), [`.sandbox-snapshots`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/src/main/gcp/agentplatform/sandbox_snapshots.clj), [`.sandbox-templates`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/src/main/gcp/agentplatform/sandbox_templates.clj), [`.sandboxes`](https://github.com/pkpkpk/gcp/blob/main/packages/agentplatform/src/main/gcp/agentplatform/sandboxes.clj) | [`google-cloud-agentplatform@0.10.0`](https://github.com/googleapis/java-vertexai/tree/48c09a6aebaf2286b199a08819fbf4ae85e5f47f) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.agentplatform.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.agentplatform) | —
[`com.github.pkpkpk/gcp.artifact-registry`](https://github.com/pkpkpk/gcp/blob/main/packages/artifact-registry/README.md) | [`gcp.artifact-registry`](https://github.com/pkpkpk/gcp/blob/main/packages/artifact-registry/src/main/gcp/artifact_registry.clj) | [`google-cloud-artifact-registry@1.105.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-artifact-registry) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.artifact-registry.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.artifact-registry) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/artifact-registry/CHANGELOG.md)
[`com.github.pkpkpk/gcp.bigquery`](https://github.com/pkpkpk/gcp/blob/main/packages/bigquery/README.md) | [`gcp.bigquery`](https://github.com/pkpkpk/gcp/blob/main/packages/bigquery/src/main/gcp/bigquery.clj), [`.aux`](https://github.com/pkpkpk/gcp/blob/main/packages/bigquery/src/main/gcp/bigquery/aux.clj) | [`google-cloud-bigquery@2.80.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-bigquery) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.bigquery.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.bigquery) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/bigquery/CHANGELOG.md)
[`com.github.pkpkpk/gcp.cloudbuild`](https://github.com/pkpkpk/gcp/blob/main/packages/cloudbuild/README.md) | [`gcp.cloudbuild`](https://github.com/pkpkpk/gcp/blob/main/packages/cloudbuild/src/main/gcp/cloudbuild.clj), [`.repositories`](https://github.com/pkpkpk/gcp/blob/main/packages/cloudbuild/src/main/gcp/cloudbuild/repositories.clj) | [`google-cloud-build@3.108.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-cloudbuild) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.cloudbuild.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.cloudbuild) | —
[`com.github.pkpkpk/gcp.compute`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/README.md) | [`.instances`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/instances.clj), [`.zone-operations`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/zone_operations.clj), [`.region-operations`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/region_operations.clj), [`.global-operations`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/global_operations.clj), [`.disks`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/disks.clj), [`.images`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/images.clj), [`.machine-types`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/machine_types.clj), [`.zones`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/zones.clj), [`.regions`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/regions.clj), [`.projects`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/projects.clj), [`.aux`](https://github.com/pkpkpk/gcp/blob/main/packages/compute/src/main/gcp/compute/aux.clj) | [`google-cloud-compute@1.116.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-compute) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.compute.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.compute) | —
[`com.github.pkpkpk/gcp.developer-knowledge`](https://github.com/pkpkpk/gcp/blob/main/packages/developer-knowledge/README.md) | [`gcp.developer-knowledge`](https://github.com/pkpkpk/gcp/blob/main/packages/developer-knowledge/src/main/gcp/developer_knowledge.clj) | [`google-cloud-developer-knowledge@0.14.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-developerknowledge) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.developer-knowledge.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.developer-knowledge) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/developer-knowledge/CHANGELOG.md)
[`com.github.pkpkpk/gcp.genai`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/README.md) | [`gcp.genai`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai.clj), [`.async`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/async.clj), [`.batches`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/batches.clj), [`.caches`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/caches.clj), [`.chats`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/chats.clj), [`.decisions`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/decisions.clj), [`.file-search-stores`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/file_search_stores.clj), [`.files`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/files.clj), [`.live`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/live.clj), [`.local-tokenizer`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/local_tokenizer.clj), [`.operations`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/operations.clj), [`.tokens`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/tokens.clj), [`.tunings`](https://github.com/pkpkpk/gcp/blob/main/packages/genai/src/main/gcp/genai/tunings.clj) | [`google-genai@2.12.0`](https://github.com/googleapis/java-genai/tree/ff512a7b3109dcbe8c2848cfe2b7b9815a8e56af) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.genai.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.genai) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/genai/CHANGELOG.md)
[`com.github.pkpkpk/gcp.iam-admin`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-admin/README.md) | [`gcp.iam-admin`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-admin/src/main/gcp/iam_admin.clj) | [`google-iam-admin@3.101.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-iam-admin) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.iam-admin.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.iam-admin) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/iam-admin/CHANGELOG.md)
[`com.github.pkpkpk/gcp.iam-credentials`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-credentials/README.md) | [`gcp.iam-credentials`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-credentials/src/main/gcp/iam_credentials.clj) | [`google-cloud-iamcredentials@2.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-iamcredentials) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.iam-credentials.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.iam-credentials) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/iam-credentials/CHANGELOG.md)
[`com.github.pkpkpk/gcp.iam-policy`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-policy/README.md) | [`.policies`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-policy/src/main/gcp/iam_policy/policies.clj), [`.access-policies`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-policy/src/main/gcp/iam_policy/access_policies.clj), [`.policy-bindings`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-policy/src/main/gcp/iam_policy/policy_bindings.clj), [`.principal-access-boundary-policies`](https://github.com/pkpkpk/gcp/blob/main/packages/iam-policy/src/main/gcp/iam_policy/principal_access_boundary_policies.clj) | [`google-iam-policy@1.103.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-iam-policy) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.iam-policy.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.iam-policy) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/iam-policy/CHANGELOG.md)
[`com.github.pkpkpk/gcp.logging`](https://github.com/pkpkpk/gcp/blob/main/packages/logging/README.md) | [`gcp.logging`](https://github.com/pkpkpk/gcp/blob/main/packages/logging/src/main/gcp/logging.clj) | [`google-cloud-logging@3.47.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-logging) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.logging.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.logging) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/logging/CHANGELOG.md)
[`com.github.pkpkpk/gcp.pubsub`](https://github.com/pkpkpk/gcp/blob/main/packages/pubsub/README.md) | [`gcp.pubsub`](https://github.com/pkpkpk/gcp/blob/main/packages/pubsub/src/main/gcp/pubsub.clj) | [`google-cloud-pubsub@1.164.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-pubsub) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.pubsub.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.pubsub) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/pubsub/CHANGELOG.md)
[`com.github.pkpkpk/gcp.run`](https://github.com/pkpkpk/gcp/blob/main/packages/run/README.md) | [`.services`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/services.clj), [`.jobs`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/jobs.clj), [`.executions`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/executions.clj), [`.tasks`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/tasks.clj), [`.revisions`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/revisions.clj), [`.worker-pools`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/worker_pools.clj), [`.instances`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/instances.clj), [`.builds`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/builds.clj), [`.source-upload`](https://github.com/pkpkpk/gcp/blob/main/packages/run/src/main/gcp/run/source_upload.clj) | [`google-cloud-run@0.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-run) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.run.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.run) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/run/CHANGELOG.md)
[`com.github.pkpkpk/gcp.scheduler`](https://github.com/pkpkpk/gcp/blob/main/packages/scheduler/README.md) | [`gcp.scheduler`](https://github.com/pkpkpk/gcp/blob/main/packages/scheduler/src/main/gcp/scheduler.clj) | [`google-cloud-scheduler@2.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-scheduler) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.scheduler.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.scheduler) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/scheduler/CHANGELOG.md)
[`com.github.pkpkpk/gcp.secretmanager`](https://github.com/pkpkpk/gcp/blob/main/packages/secretmanager/README.md) | [`gcp.secretmanager`](https://github.com/pkpkpk/gcp/blob/main/packages/secretmanager/src/main/gcp/secretmanager.clj) | [`google-cloud-secretmanager@2.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-secretmanager) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.secretmanager.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.secretmanager) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/secretmanager/CHANGELOG.md)
[`com.github.pkpkpk/gcp.storage`](https://github.com/pkpkpk/gcp/blob/main/packages/storage/README.md) | [`gcp.storage`](https://github.com/pkpkpk/gcp/blob/main/packages/storage/src/main/gcp/storage.clj), [`.transfer-manager`](https://github.com/pkpkpk/gcp/blob/main/packages/storage/src/main/gcp/storage/transfer_manager.clj), [`.multipart-upload`](https://github.com/pkpkpk/gcp/blob/main/packages/storage/src/main/gcp/storage/multipart_upload.clj), [`.aux`](https://github.com/pkpkpk/gcp/blob/main/packages/storage/src/main/gcp/storage/aux.clj) | [`google-cloud-storage@2.82.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-storage) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.storage.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.storage) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/storage/CHANGELOG.md)
[`com.github.pkpkpk/gcp.storage-control`](https://github.com/pkpkpk/gcp/blob/main/packages/storage-control/README.md) | [`gcp.storage-control`](https://github.com/pkpkpk/gcp/blob/main/packages/storage-control/src/main/gcp/storage_control.clj) | [`google-cloud-storage-control@2.82.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-storage/google-cloud-storage-control) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.storage-control.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.storage-control) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/storage-control/CHANGELOG.md)
[`com.github.pkpkpk/gcp.tasks`](https://github.com/pkpkpk/gcp/blob/main/packages/tasks/README.md) | [`gcp.tasks`](https://github.com/pkpkpk/gcp/blob/main/packages/tasks/src/main/gcp/tasks.clj) | [`google-cloud-tasks@2.106.0`](https://github.com/googleapis/google-cloud-java/tree/2b1994f3295aecf1d380edf9dd2e0d365291e05e/java-tasks) | [![Clojars Project](https://img.shields.io/clojars/v/com.github.pkpkpk/gcp.tasks.svg?include_prereleases)](https://clojars.org/com.github.pkpkpk/gcp.tasks) | [CHANGELOG](https://github.com/pkpkpk/gcp/blob/main/packages/tasks/CHANGELOG.md)
~com.github.pkpkpk/gcp.vertexai~ | — | [`google-cloud-vertexai@1.49.0`](https://github.com/googleapis/java-vertexai/tree/c664b8c02fa26d30eca2c76e1b802e85427c0301) | 💀 | —
<!-- PACKAGES-TABLE:END -->

### requirements & installation (`deps.edn`)

- **Clojure 1.12+** (generated bindings and custom wrappers use Clojure 1.12 Java interop syntax such as array class symbols `Class/1` and qualified method values like `Enum/valueOf`).
- **Versioning:** Each package version tracks its upstream Google Cloud Java SDK version as `<sdk-version>.<wrapper-revision>` (e.g., `2.80.0.2` wraps upstream `google-cloud-bigquery@2.80.0`, revision `2`).
- **Optional `aux` dependencies:** Primary facades load cleanly without extra libraries. Add `org.clojure/core.async` only for `gcp.pubsub.aux.subscriber`, and `org.clojure/data.fressian` only for `gcp.storage.aux.fressian`.

```clojure
{:deps
 {com.github.pkpkpk/gcp.bigquery        {:mvn/version "2.80.0.2"}
  com.github.pkpkpk/gcp.storage         {:mvn/version "2.82.0.2"}
  com.github.pkpkpk/gcp.pubsub          {:mvn/version "1.164.0.2"}
  com.github.pkpkpk/gcp.logging         {:mvn/version "3.47.0.2"}
  com.github.pkpkpk/gcp.iam-admin       {:mvn/version "3.101.0.2"}
  com.github.pkpkpk/gcp.iam-credentials {:mvn/version "2.106.0.2"}
  com.github.pkpkpk/gcp.genai           {:mvn/version "2.12.0.3"}
  ;; Optional aux dependencies (add only if using those namespaces):
  ;; org.clojure/core.async             {:mvn/version "1.8.741"} ;; gcp.pubsub.aux.subscriber
  ;; org.clojure/data.fressian          {:mvn/version "1.0.0"}   ;; gcp.storage.aux.fressian
  }}
```

### usage

All classes and operations are accessed via their EDN map representation:

**BigQuery**

```clojure
(require '[gcp.bigquery :as bq]
         '[gcp.global :as g])

(bq/list-datasets) ;=> use default client
(bq/list-datasets (bq/client {...})) ;=> impersonate, use different project.. etc

(bq/create-dataset {:datasetId {:project "foo" :dataset "bar"}
                    :location "us-east1"})

(bq/get-dataset "bar") ;; if your DAC project is "foo", this works just fine
```

**Cloud Storage (GCS)**

```clojure
(require '[gcp.storage :as gcs])

(gcs/list-buckets)
(gcs/create-blob {:bucket "my-bucket" :name "hello.txt"} (.getBytes "hello" "UTF-8"))
(gcs/get-blob {:bucket "my-bucket" :name "hello.txt"})
```

**Pub/Sub**

```clojure
(require '[gcp.pubsub :as ps])

(ps/create-topic "projects/my-project/topics/my-topic")
(ps/list-topics "projects/my-project")
(ps/acknowledge "projects/my-project/subscriptions/my-sub" ["ack-id-1"])
```

**Cloud Logging & IAM**

```clojure
(require '[gcp.logging :as log]
         '[gcp.iam-admin :as iam]
         '[gcp.iam-credentials :as iam-cred])

(log/create-metric {:metric {:name "severe-errors" :filter "severity>=ERROR"}})
(iam/get-iam-policy "projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com")
(iam-cred/sign-jwt "projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com"
                   "{\"sub\":\"user@example.com\"}")
```

**Gemini / GenAI**

```clojure
(require '[gcp.genai :as genai]
         '[gcp.genai.decisions :as decisions])

(genai/generate-content "gemini-3.5-flash-lite" "Summarize EDN in one line.")
(decisions/create
  {:model "gemini-decision-1"
   :input "Deletes the bucket permanently."
   :questions {:destructive {:type "noul"
                             :instructions "Is this operation destructive?"
                             :criteria {:trueDescription "Deletes/destroys state."
                                        :falseDescription "Read-only or safe."}}}}
  {:api-version "v1beta"})
```

Every generated type has a Malli schema key discoverable through `g/get-schema`:

```clojure
(g/get-schema :gcp.bigquery/DatasetInfo)
(g/get-schema :gcp.bigquery/DatasetId)

(g/valid? :gcp.bigquery/DatasetId {:dataset "foo"})
(g/explain :gcp.bigquery/DatasetId {:dataset 42})
```

### discovery

> **For Coding Agents:** Every facade exposes a zero-network, offline `discover` function backed by an embedded `discovery.edn` and bundled `README.md`. Use this progressive-disclosure loop before writing calls instead of guessing keys or arities:
> 1. `(ns/discover :readme)` — dense ~1.5–3 KB cheat sheet (coords, optional deps, lifecycle, invariants, ops)
> 2. `(ns/discover :search "...")` — offline search across ops, schemas, keys, guides, and examples
> 3. `(ns/discover :schema :pkg/Type {:depth 2})` or `{:template true}` — bounded Malli expansion or minimal EDN skeleton
> 4. `(ns/discover :contract 'op-sym)` — pure-data arity and return contract
> 5. `(ns/discover :validate 'op-sym ...)` — dry-run DWIM arity validation (zero cloud calls)

```clojure
(bq/discover)                                       ;; package summary, groups, op/schema counts, :dk-filter
(bq/discover :readme)                               ;; bundled offline package README markdown
(bq/discover :ops)                                  ;; merged discovery.edn + live dwim metadata for all ops
(bq/discover :op 'get-table)                        ;; full metadata for a single operation
(bq/discover :contract 'get-table)                  ;; pure-data arity + return contract & Malli [:function ...]
(bq/discover :search "partition" {:limit 10})       ;; offline search across ops, schemas, keys, guides, examples
(bq/discover :schemas "Table")                      ;; list/filter Malli schema keys for the package
(bq/discover :schema :gcp.bigquery/TableInfo {:depth 2})       ;; bounded recursive schema expansion
(bq/discover :schema :gcp.bigquery/TableGet {:template true})  ;; minimal EDN skeleton map
(bq/discover :validate 'get-table "my_dataset" "my_table")     ;; dry-run DWIM arity validation (no cloud call)
(bq/discover :links)                                ;; canonical docs URLs, REST discovery URL, and :dk-filter
```

Optional bundle slots (`:readme`, `:guides` / `:guide`, `:examples` / `:example`) return gracefully when not yet bundled for a package.

**Optional Developer Knowledge API:** `gcp.developer-knowledge` is **optional** on your classpath — all `discover` queries work offline without it. Adding `com.github.pkpkpk/gcp.developer-knowledge` is useful when you (or an agent) want to query live Google Cloud documentation using the `:dk-filter` and keywords surfaced by `discover` and docstrings:

```clojure
(require '[gcp.developer-knowledge :as dk])
(dk/search-document-chunks
  {:request {:query  "BigQuery table metadata fields view"
             :filter (:dk-filter (bq/discover))}})
```

### argument parse errors

DWIM argument parsing produces structured errors rather than opaque arity/type failures. The exception message renders the diagnostic details, while `ex-data` contains the invocation metadata (`:arity`, `:argv`, `:facade`, `:cmd`) and `:suggested-forms` for schema discovery.

```clojure
(try
  (bq/get-dataset 42)
  (catch Exception e
    (ex-data e)))

#_ {
     :arity 1
     :argv [42]
     :facade gcp.bigquery/get-dataset
     :cmd :gcp.bigquery/DatasetGet
     :suggested-forms
     [(clojure.repl/doc gcp.bigquery/get-dataset)
      (gcp.global/get-schema :gcp.bigquery/DatasetGet)
      (gcp.global/get-schema :gcp.bigquery/DatasetId)
      (gcp.global/get-schema :gcp.bigquery/dataset)]}
```

### DWIM & structural polymorphism

`pkpkpk/gcp` tries to facilitate interactive development by being as tolerant as possible when accepting arguments. The goal is a DWIM[^1] interface, where a repl user can allow themselves to be a little hand wavy and only argue shorthand. You get heavily sugared interpretations without losing the ability to be specific.

If you've used the google cloud java SDKs, you already know the general norm `(.action client object Options[])` where object is usually an id/info instance, and occasionally polymorphic. Even with sugared methods, this can still be very verbose even with sparse data. 
Here we try we try to ease some of this friction by:

+ using default client when omitted, or building one when given its config
+ using the empty opts array when omitted, or building an opts array when given map representation
+ tolerating many arities where appropriate
+ accept even more sugared forms mediated by malli transforms and structural polymorphism[^0]. If a complex schema requires only a minimal nested schema, we accept the minimal value and construct the complex parent for you.

Each operation has a canonical form, for example we can represent creating a BQ dataset in malli as:

```clojure
   > (g/get-schema :gcp.bigquery.core/DatasetCreate) 
   ;=>
   [:map {:closed true 
          :doc "call record for bq.create(datasetInfo)"}
    [:bigquery {:optional true} [:ref :gcp.bigquery.core/clientable]]
    [:datasetInfo :gcp.bigquery/DatasetInfo]
    [:opts {:optional true} :gcp.bigquery/BigQuery.DatasetOption]]
```

If you inspect the DatasetInfo class, `(g/get-schema :gcp.bigquery/DatasetInfo)` you will see that only `:gcp.bigquery/DatasetId` is required,
If you continue and inspect the DatasetId class, `(g/get-schema :gcp.bigquery/DatasetId)` you'll only a string dataset name is required; this is the minimal amount of information we need to provide to `bq/create-dataset`


```clojure
;=> [:string]
(bq/create-dataset "dataset-name") 

;=> [:gcp.bigquery/DatasetId]
(bq/create-dataset {:dataset "foo"}) 

;=> [:gcp.bigquery/DatasetInfo]
(bq/create-dataset {:datasetId {:dataset "foo"} :location "us-central1"})

;=> [:string, :gcp.bigquery/BigQuery.DatasetOption]
(bq/create-dataset "dataset-name" {:accessPolicyVersion 42}) 

;=> [:gcp.bigquery/DatasetId :gcp.bigquery/BigQuery.DatasetOption]
(bq/create-dataset {:dataset "foo" :location "us-central1"} {:accessPolicyVersion 42}) 

;=> [:gcp.bigquery/DatasetInfo :gcp.bigquery/BigQuery.DatasetOption]
(bq/create-dataset {:datasetId {:dataset "foo" :location "us-central1"}} {:accessPolicyVersion 42})
```

The above combinations can again be repeated by satisfying `:gcp.bigquery.core/clientable` in the first argument

```clojure
;=> [:gcp.bigquery/BigQueryOptions :string]
(bq/create-dataset {:projectId "foo"} "dataset-name")

;=> [:gcp.bigquery/BigQueryOptions :string]
(bq/create-dataset {:projectId "foo"} "dataset-name" {:accessPolicyVersion 42})

...
```

### async & long-running operations

Asynchronous operations fall into two categories:

1. **GAPIC Long-Running Operations (`*-async`):** Operations across `gcp.artifact-registry`, `gcp.iam-policy`, `gcp.run`, `gcp.storage-control`, and `gcp.tasks` return a wrapped GAX `OperationFuture` created with `gcp.global/wrap-operation-future`. It implements `IDeref`, `IBlockingDeref`, `IPending`, `java.util.concurrent.Future`, and `gcp.global/IOperationFuture` — dereferencing yields EDN (memoized across repeated derefs) rather than raw Java protobufs.
   - **Blocking / timed deref:** `@fut` blocks until completion and returns an EDN map (or `nil` for `com.google.protobuf.Empty` delete/batch-delete LROs). Use `(deref fut timeout-ms ::timeout)` to avoid blocking indefinitely; `nil` is cleanly distinguishable from your timeout sentinel.
   - **Polling & cancellation:** `(realized? fut)` checks completion without blocking (`.isDone`). `(.cancel fut true)` / `(.isCancelled fut)` delegate directly to the underlying future.
   - **Metadata & raw handle access:** `(g/operation-name fut)` returns the operation resource name, `(g/operation-metadata fut)` polls and converts metadata to EDN, `(g/peek-operation-metadata fut)` returns the latest cached metadata as EDN without polling, and `(g/operation-future fut)` returns the underlying GAX `OperationFuture` if GAX-specific methods are needed.

```clojure
(require '[gcp.storage-control :as sc]
         '[gcp.global :as g])

(def fut (sc/rename-folder-async
           {:name "projects/my-project/buckets/my-bucket/folders/old/"
            :destinationFolderId "new/"}))

(realized? fut)                    ;; => false while running
(g/operation-name fut)             ;; => "projects/.../operations/..."
(g/peek-operation-metadata fut)    ;; => EDN metadata map or nil
(deref fut 5000 ::timeout)         ;; => Folder EDN map or ::timeout
@fut                               ;; => Folder EDN map (memoized)
```

2. **`CompletableFuture` (`gcp.genai.async`):** Functions in `gcp.genai.async` return a standard `java.util.concurrent.CompletableFuture` whose result is converted to EDN via `.thenApply`. Dereference with `(.get fut)` or `(.get fut timeout TimeUnit/MILLISECONDS)`, or compose non-blockingly with `.thenApply`. Note: `gcp.genai.async/create-chat` returns a stateful `AsyncChat` session handle, and `get-tuning-job` / `tune` return a `CompletableFuture` of `com.google.genai.types.TuningJob` (no generated EDN binding exists yet).

3. **Error handling:** Both `@fut` / `(.get fut)` on wrapped `OperationFuture` handles and `(.get fut)` on `CompletableFuture` throw `java.util.concurrent.ExecutionException` when the remote operation fails. Unwrap the underlying `ApiException` or service error with `(ex-cause e)` / `(.getCause e)`:

```clojure
(import '[java.util.concurrent ExecutionException])

(try
  @fut
  (catch ExecutionException e
    (throw (ex-cause e))))
```

### client lifecycle

The general pattern of Google Cloud client objects is a service-specific `ServiceSettings`/`ServiceOptions` map represented as EDN:

- **Shared cached singletons (`client`):** Calling `(pkg/client)` or `(pkg/client opts)` caches and reuses one client instance per config map. Do **not** close shared singletons.
- **Disposable uncached clients (`new-client`):** On GAPIC packages exposing `new-client` (currently `gcp.compute.*` and newly onboarded GAPIC packages), `(pkg/new-client opts)` returns an uncached client you own. Manage it with `g/with-client` or `g/close!`, and shut down cached clients explicitly with `(pkg/close-clients!)`.
- **Dynamic override (`*client*`):** Each core namespace defines a dynamic `*client*` var that takes precedence over any client argument passed to facade calls.

```clojure
;; Shared singleton (cached by config identity)
(assert (identical? (bq/client) (bq/client)))

;; Scoped override via dynamic *client*
(binding [gcp.bigquery.core/*client* (bq/client {:projectId "bar"})]
  (bq/q {:projectId "foo"} "..."))

;; Disposable GAPIC client with guaranteed shutdown
(g/with-client [c (gcp.compute.instances/new-client)]
  (gcp.compute.instances/list c "my-project" "us-central1-a"))

;; Drain cached singletons on application shutdown
(gcp.compute.instances/close-clients!)
```

### consumer AOT (`compile-clj`), strict mode & tooling

Published Clojars JARs are intentionally **source-only** to avoid Clojure version lock-in. All packages are verified compatible with downstream `tools.build/compile-clj` uberjar AOT compilation, which eliminates runtime compilation overhead and cuts cold-start latency substantially:

```clojure
(require '[clojure.tools.build.api :as b])

(b/compile-clj {:basis      basis
                :src-dirs   src-dirs
                :class-dir  class-dir
                :ns-compile '[my.app.main]})
```

Clean-JVM cold-start benchmarks (`N=5`, `-Xms512m -Xmx512m -XX:+UseG1GC`, Step 3 `20270101_224112_afc969c_step3-doc-clean.edn`):

| Target | Mode | `T1` (`gcp.global`) | `T2` (target) | Total (incl. JVM boot) | Old Gen MB |
| --- | --- | ---: | ---: | ---: | ---: |
| `gcp.storage` | `:source-jar` | 1,785 ms | 1,398 ms | 4,148 ms | 17.98 |
| `gcp.storage` | `:aot` | **245 ms** | **368 ms** | **1,613 ms** | **13.79** |
| `gcp.bigquery` | `:source-jar` | 1,815 ms | 2,353 ms | 5,179 ms | 19.55 |
| `gcp.bigquery` | `:aot` | **230 ms** | **696 ms** | **1,886 ms** | **13.75** |
| `gcp.pubsub` | `:source-jar` | 1,688 ms | 1,574 ms | 4,218 ms | 18.34 |
| `gcp.pubsub` | `:aot` | **235 ms** | **496 ms** | **1,675 ms** | **13.23** |
| `gcp.genai` | `:source-jar` | 1,766 ms | 2,723 ms | 5,428 ms | 19.65 |
| `gcp.genai` | `:aot` | **232 ms** | **896 ms** | **2,074 ms** | **13.28** |
| `gcp.compute.instances` | `:source-jar` | 1,740 ms | 2,387 ms | 5,071 ms | 23.40 |
| `gcp.compute.instances` | `:aot` | **245 ms** | **828 ms** | **2,033 ms** | **15.73** |
| `gcp.compute` (4 clients) | `:source-jar` | 1,751 ms | 3,089 ms | 5,890 ms | 26.88 |
| `gcp.compute` (4 clients) | `:aot` | **237 ms** | **1,057 ms** | **2,253 ms** | **16.95** |
| Multi (`storage`+`bigquery`+`pubsub`+`run.jobs`) | `:source-jar` | 1,784 ms | 4,372 ms | 7,161 ms | 31.79 |
| Multi (`storage`+`bigquery`+`pubsub`+`run.jobs`) | `:aot` | **228 ms** | **1,529 ms** | **2,805 ms** | **20.39** |

- **Strict validation & runtime instrumentation:** Set `GCP_STRICT_MODE=warn` or `throw` (or bind `gcp.global/*strict-mode*`) — resolved dynamically at runtime so AOT builds never freeze dev defaults. Use `(gcp.global/instrument!)` / `(gcp.global/unstrument!)` to validate facade inputs/outputs against Malli contracts.
- **Zero-config `clj-kondo` exports:** Each package bundles `resources/clj-kondo.exports/com.github.pkpkpk/gcp.<pkg>/config.edn` for automatic arity/type linting.

<hr>

### links

- [malli](https://github.com/metosin/malli)
- [gcp docs](https://cloud.google.com/docs)
- [sdks docs](https://cloud.google.com/java/docs/reference)
- [sdks maven](https://central.sonatype.com/search?q=com.google.cloud)
- [sdks repos](https://github.com/googleapis/google-cloud-java)

### refs

[^0]: https://en.wikipedia.org/wiki/DWIM
[^1]: https://caml.inria.fr/pub/papers/garrigue-structural_poly-fool02.pdf
[^2]: https://docs.cloud.google.com/java/docs/reference/google-cloud-core/latest/com.google.cloud.ServiceOptions
