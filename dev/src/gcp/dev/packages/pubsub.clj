(ns gcp.dev.packages.pubsub
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.pubsub."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :pubsub)

(def main-namespaces
  ['gcp.pubsub.TopicAdmin
   'gcp.pubsub.SubscriptionAdmin
   'gcp.pubsub.SchemaService
   'gcp.pubsub.Publisher
   'gcp.pubsub.aux.subscriber
   'gcp.pubsub])

(def client-fqcns
  ["com.google.cloud.pubsub.v1.TopicAdminClient"
   "com.google.cloud.pubsub.v1.SubscriptionAdminClient"
   "com.google.cloud.pubsub.v1.SchemaServiceClient"
   "com.google.cloud.pubsub.v1.Publisher"
   "com.google.cloud.pubsub.v1.Subscriber"])

(def package
  {:name                    'gcp.pubsub
   :lib                     'com.github.pkpkpk/gcp.pubsub
   :description             "edn bindings for the google-cloud-pubsub sdk"
   :package-root            (io/file layout/packages-root "pubsub")
   :bindings-target-root    (io/file layout/packages-root "pubsub/src/bindings")
   :state-root              (io/file layout/state-root "pubsub")
   :type                    :static
   :monorepo?               true
   :discovery-url           "https://pubsub.googleapis.com/$discovery/rest?version=v1"
   :googleapis/mvn-org      "com.google.cloud"
   :googleapis/mvn-artifact "google-cloud-pubsub"
   :googleapis/git-repo     "google-cloud-java"
   :googleapis/git-repo-root "java-pubsub"
   :main-namespaces         main-namespaces
   :client-fqcns            client-fqcns
   :optional-deps           [{:lib     'org.clojure/core.async
                              :version "1.8.741"
                              :for     ['gcp.pubsub.aux.subscriber]
                              :reason  "Required only for streaming Pub/Sub subscriptions via gcp.pubsub.aux.subscriber."}]
   :facades                 [{:facade-ns       'gcp.pubsub
                              :service         "pubsub"
                              :version         "v1"
                              :dk-filter       "uri = \"https://docs.cloud.google.com/pubsub/*\""
                              :groups          [{:id    :topic-administration
                                                 :title "Topic Administration"
                                                 :doc   "Create, inspect, update, delete, publish to, and manage IAM on Pub/Sub topics."
                                                 :url   "https://docs.cloud.google.com/pubsub/docs/admin"}
                                                {:id    :subscription-administration
                                                 :title "Subscription Administration"
                                                 :doc   "Create, pull, acknowledge, seek, manage snapshots, and configure IAM on subscriptions."
                                                 :url   "https://docs.cloud.google.com/pubsub/docs/subscriber"}
                                                {:id    :schema-administration
                                                 :title "Schema Administration"
                                                 :doc   "Create, validate, version, and manage IAM on Avro/Protobuf Pub/Sub schemas."
                                                 :url   "https://docs.cloud.google.com/pubsub/docs/schemas"}
                                                {:id    :async-data-plane
                                                 :title "Async Publisher & Subscriber"
                                                 :doc   "High-throughput batching Publisher and streaming core.async / callback Subscriber helpers."
                                                 :url   "https://docs.cloud.google.com/pubsub/docs/publisher"}]
                              :ops-overrides
                              {'gcp.pubsub.Publisher/from-edn
                               {:group :async-data-plane :summary "Builds a Publisher from EDN options with tracked emulator channel cleanup." :semantics #{:pure-local}}
                               'gcp.pubsub.Publisher/publish
                               {:group :async-data-plane :summary "Publishes a PubsubMessage instance or EDN map and returns ApiFuture<String>." :semantics #{:async :create}}
                               'gcp.pubsub.Publisher/publish-message
                               {:group :async-data-plane :summary "Publishes a PubsubMessage or JSON-encoded EDN map with failure callback and returns ApiFuture<String>." :semantics #{:async :create}}
                               'gcp.pubsub.Publisher/publish-all-outstanding
                               {:group :async-data-plane :summary "Flushes all currently buffered messages on a Publisher." :semantics #{:sync :blocking}}
                               'gcp.pubsub.Publisher/resume-publish
                               {:group :async-data-plane :summary "Resumes publishing for an ordering key after an ordered-delivery failure." :semantics #{:pure-local}}
                               'gcp.pubsub.Publisher/get-batching-settings
                               {:group :async-data-plane :summary "Returns active Publisher BatchingSettings as EDN." :semantics #{:pure-local :read-only}}
                               'gcp.pubsub.Publisher/get-hedging-settings
                               {:group :async-data-plane :summary "Returns active Publisher HedgingSettings as EDN." :semantics #{:pure-local :read-only}}
                               'gcp.pubsub.Publisher/shutdown
                               {:group :async-data-plane :summary "Shuts down Publisher, awaits termination, and closes any tracked emulator ManagedChannel." :semantics #{:sync :blocking}}
                               'gcp.pubsub.aux.subscriber/subscribe-channel
                               {:group :async-data-plane :summary "Starts a streaming Subscriber backed by a core.async ReadPort with :auto/:manual ack, :decode-edn?, :exactly-once?, and flow control." :semantics #{:async :streaming}}
                               'gcp.pubsub.aux.subscriber/subscribe
                               {:group :async-data-plane :summary "Starts a callback-driven streaming Subscriber invoking (handler payload ack-fn nack-fn) with auto-nack on throw." :semantics #{:async :streaming}}
                               'gcp.pubsub.aux.subscriber/shutdown
                               {:group :async-data-plane :summary "Stops Subscriber, awaits termination, closes tracked emulator channel, and closes channel." :semantics #{:sync :blocking}}}
                              :core-namespaces [{:ns          'gcp.pubsub.TopicAdmin
                                                 :alias       'TopicAdmin
                                                 :client-def  'topic-admin-client
                                                 :client-fqcn "com.google.cloud.pubsub.v1.TopicAdminClient"
                                                 :group       :topic-administration}
                                                {:ns          'gcp.pubsub.SubscriptionAdmin
                                                 :alias       'SubscriptionAdmin
                                                 :client-def  'subscription-admin-client
                                                 :client-fqcn "com.google.cloud.pubsub.v1.SubscriptionAdminClient"
                                                 :group       :subscription-administration}
                                                {:ns          'gcp.pubsub.SchemaService
                                                 :alias       'SchemaService
                                                 :client-def  'schema-service-client
                                                 :client-fqcn "com.google.cloud.pubsub.v1.SchemaServiceClient"
                                                 :group       :schema-administration}]}]
   :api-roots               ["com.google.cloud.pubsub.v1.TopicAdminClient"
                             "com.google.cloud.pubsub.v1.TopicAdminSettings"
                             "com.google.cloud.pubsub.v1.SubscriptionAdminClient"
                             "com.google.cloud.pubsub.v1.SubscriptionAdminSettings"
                             "com.google.cloud.pubsub.v1.SchemaServiceClient"
                             "com.google.cloud.pubsub.v1.SchemaServiceSettings"
                             "com.google.cloud.pubsub.v1.Subscriber"
                             "com.google.cloud.pubsub.v1.Publisher"]
   :certify-roots           ["com.google.pubsub.v1.Topic"
                             "com.google.pubsub.v1.Subscription"
                             "com.google.pubsub.v1.TopicName"
                             "com.google.pubsub.v1.ProjectTopicName"
                             "com.google.pubsub.v1.SubscriptionName"
                             "com.google.pubsub.v1.ProjectName"
                             "com.google.pubsub.v1.GetTopicRequest"
                             "com.google.pubsub.v1.DeleteTopicRequest"
                             "com.google.pubsub.v1.ListTopicsRequest"
                             "com.google.pubsub.v1.ListTopicSubscriptionsRequest"
                             "com.google.pubsub.v1.GetSubscriptionRequest"
                             "com.google.pubsub.v1.DeleteSubscriptionRequest"
                             "com.google.pubsub.v1.ListSubscriptionsRequest"
                             "com.google.pubsub.v1.UpdateSubscriptionRequest"
                             "com.google.pubsub.v1.AIInference"
                             "com.google.pubsub.v1.BigQueryConfig"
                             "com.google.pubsub.v1.BigtableConfig"
                             "com.google.pubsub.v1.CloudStorageConfig"
                             "com.google.pubsub.v1.DeadLetterPolicy"
                             "com.google.pubsub.v1.ExpirationPolicy"
                             "com.google.pubsub.v1.IngestionDataSourceSettings"
                             "com.google.pubsub.v1.JavaScriptUDF"
                             "com.google.pubsub.v1.MessageStoragePolicy"
                             "com.google.pubsub.v1.MessageTransform"
                             "com.google.pubsub.v1.PlatformLogsSettings"
                             "com.google.pubsub.v1.PushConfig"
                             "com.google.pubsub.v1.RetryPolicy"
                             "com.google.pubsub.v1.SchemaSettings"
                             "com.google.cloud.pubsub.v1.HedgingSettings"
                             "com.google.pubsub.v1.PubsubMessage"
                             "com.google.pubsub.v1.UpdateTopicRequest"
                             "com.google.pubsub.v1.PublishRequest"
                             "com.google.pubsub.v1.PublishResponse"
                             "com.google.pubsub.v1.ListTopicSnapshotsRequest"
                             "com.google.pubsub.v1.DetachSubscriptionRequest"
                             "com.google.pubsub.v1.DetachSubscriptionResponse"
                             "com.google.pubsub.v1.PullRequest"
                             "com.google.pubsub.v1.PullResponse"
                             "com.google.pubsub.v1.AcknowledgeRequest"
                             "com.google.pubsub.v1.ModifyAckDeadlineRequest"
                             "com.google.pubsub.v1.ModifyPushConfigRequest"
                             "com.google.pubsub.v1.ProjectSubscriptionName"
                             "com.google.pubsub.v1.Snapshot"
                             "com.google.pubsub.v1.SnapshotName"
                             "com.google.pubsub.v1.ProjectSnapshotName"
                             "com.google.pubsub.v1.CreateSnapshotRequest"
                             "com.google.pubsub.v1.GetSnapshotRequest"
                             "com.google.pubsub.v1.UpdateSnapshotRequest"
                             "com.google.pubsub.v1.DeleteSnapshotRequest"
                             "com.google.pubsub.v1.ListSnapshotsRequest"
                             "com.google.pubsub.v1.SeekRequest"
                             "com.google.pubsub.v1.SeekResponse"
                             "com.google.pubsub.v1.Schema"
                             "com.google.pubsub.v1.SchemaName"
                             "com.google.pubsub.v1.CreateSchemaRequest"
                             "com.google.pubsub.v1.GetSchemaRequest"
                             "com.google.pubsub.v1.DeleteSchemaRequest"
                             "com.google.pubsub.v1.ListSchemasRequest"
                             "com.google.pubsub.v1.ListSchemaRevisionsRequest"
                             "com.google.pubsub.v1.CommitSchemaRequest"
                             "com.google.pubsub.v1.RollbackSchemaRequest"
                             "com.google.pubsub.v1.DeleteSchemaRevisionRequest"
                             "com.google.pubsub.v1.ValidateSchemaRequest"
                             "com.google.pubsub.v1.ValidateSchemaResponse"
                             "com.google.pubsub.v1.ValidateMessageRequest"
                             "com.google.pubsub.v1.ValidateMessageResponse"]
   :package-prefixes        #{"com.google.cloud.pubsub" "com.google.pubsub" "com.google.pubsub.v1"}
   :support-packages        [:pubsub-services]
   :exempt-types            #{"com.google.pubsub.v1.PubsubClientTelemetry"
                              "com.google.pubsub.v1.PubsubClientTelemetryOrBuilder"
                              "com.google.cloud.pubsub.v1.MessageReceiver"
                              "com.google.cloud.pubsub.v1.MessageReceiverWithAckResponse"
                              "com.google.cloud.pubsub.v1.AckReplyConsumer"
                              "com.google.cloud.pubsub.v1.AckReplyConsumerWithResponse"
                              "com.google.cloud.pubsub.v1.PublisherInterface"
                              "com.google.cloud.pubsub.v1.SubscriberInterface"
                              "com.google.cloud.pubsub.v1.Publisher"
                              "com.google.cloud.pubsub.v1.Subscriber"}
   :include                 ["/google-cloud-pubsub/src/main/java/com/google/cloud/pubsub/v1"
                             "/proto-google-cloud-pubsub-v1/src/main/java/com/google/pubsub/v1"]
   :exclude                 ["/google-cloud-pubsub/src/main/java/com/google/cloud/pubsub/v1/stub"]})

(def services-package
  {:name                      'gcp.pubsub-services
   :lib                       'com.github.pkpkpk/gcp.pubsub-services
   :description               "edn bindings for the google-api-services-pubsub model"
   :package-root              (io/file layout/packages-root "pubsub-services")
   :bindings-target-root      (io/file layout/packages-root "pubsub/src/bindings")
   :state-root                (io/file layout/state-root "pubsub-services")
   :type                      :static
   :googleapis/mvn-org        "com.google.apis"
   :googleapis/mvn-artifact   "google-api-services-pubsub"
   :googleapis/git-repo       "google-api-java-client-services"
   :pinned-tag                "main"
   :include                   ["/clients/google-api-services-pubsub/v1/2.0.0"]
   :package-prefixes          #{"com.google.api.services.pubsub"}})

(reg/register! :pubsub package)
(reg/register! :pubsub-services services-package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.pubsub."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.pubsub."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-pubsub releases and resolved monorepo tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.pubsub."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.pubsub."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.pubsub."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.pubsub files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.pubsub.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single Pub/Sub class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.pubsub update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.pubsub manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.pubsub per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main Pub/Sub namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.pubsub."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified Pub/Sub API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))

(defn user-types
  "Returns topologically ordered peer types reachable from client-fqcns (defaults to all Pub/Sub clients)."
  ([] (apply upd/user-types client-fqcns))
  ([& client-fqcns] (apply upd/user-types client-fqcns)))

(defn client-methods
  "Returns cleaned method signatures for client-fqcn (or a map across all Pub/Sub clients)."
  ([] (into {} (map (juxt identity client-methods)) client-fqcns))
  ([client-fqcn] (map upd/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))

(comment
  ;; 3-tier Pub/Sub update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "TopicAdminClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
