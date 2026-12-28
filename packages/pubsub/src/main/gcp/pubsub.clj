;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub
  {:gcp.dev/facade-hash "243a1d30-7594-515c-9e3e-2fb7b086111b"}
  (:require
   [gcp.pubsub.SchemaService :as SchemaService]
   [gcp.pubsub.SubscriptionAdmin :as SubscriptionAdmin]
   [gcp.pubsub.TopicAdmin :as TopicAdmin]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def topic-admin-client TopicAdmin/client)

(def subscription-admin-client SubscriptionAdmin/client)

(def schema-service-client SchemaService/client)

(defn discover
  "Unified discovery & validation entry point for gcp.pubsub."
  ([] (discovery/discover 'gcp.pubsub))
  ([action & args] (apply discovery/discover 'gcp.pubsub action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.pubsub."
  []
  (manifest/build-info 'gcp.pubsub))

#!----------------------------------------------------------------------------------------------------------------------
#! TOPIC-ADMINISTRATION https://docs.cloud.google.com/pubsub/docs/admin

(defn create-topic
  "Creates the given topic with the given name.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.pubsub/create-topic \"projects/my-project/topics/my-topic\")
  (gcp.pubsub/create-topic {:request {:name \"projects/my-project/topics/my-topic\"}})
  (gcp.pubsub/create-topic \"my-project\" \"my-topic\")

Arities:
  1 arg:
    (gcp.pubsub/create-topic <cmd>)
    (gcp.pubsub/create-topic <request>)
    (gcp.pubsub/create-topic <topicName>)
    (gcp.pubsub/create-topic <topicRef>)
  2 args:
    (gcp.pubsub/create-topic <client> <request>)
    (gcp.pubsub/create-topic <client> <topicName>)
    (gcp.pubsub/create-topic <client> <topicRef>)
    (gcp.pubsub/create-topic <project> <topic>)
  3 args:
    (gcp.pubsub/create-topic <client> <project> <topic>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicCreate — {:op {:= :gcp.pubsub.TopicAdmin/TopicCreate} (opt), :request :gcp.pubsub.v1/Topic (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.pubsub.v1/Topic — A topic resource.
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  :gcp.pubsub.v1/Topic.

Examples:
  ;; Create a topic by its resource name string
  (gcp.pubsub/create-topic \"projects/my-project/topics/my-topic\")
  ;; Create a topic using a request map with labels
  (gcp.pubsub/create-topic {:request {:name \"projects/my-project/topics/my-topic\" :labels {\"env\" \"dev\"}}})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'create-topic [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicCreate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Topic {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicCreate)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-topic\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicCreate}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicCreate-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicCreate [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicCreate-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicCreate [client request]))))
  ([client project topic]
   (g/check-return! (:returns TopicAdmin/TopicCreate-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicCreate [client project topic])))))

(defn delete-topic
  "Deletes the specified Pub/Sub topic. Returns `NOT_FOUND` if the topic does not exist.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.pubsub/delete-topic \"projects/my-project/topics/my-topic\")
  (gcp.pubsub/delete-topic nil \"projects/my-project/topics/my-topic\")

Pitfalls:
  - Existing subscriptions are not deleted, but their `topic` field is set to `_deleted-topic_`.
  - Once deleted, a new topic can be created with the same name, but it will have no old configuration or subscriptions.

Arities:
  1 arg:
    (gcp.pubsub/delete-topic <cmd>)
    (gcp.pubsub/delete-topic <request>)
    (gcp.pubsub/delete-topic <topicName>)
    (gcp.pubsub/delete-topic <topicRef>)
  2 args:
    (gcp.pubsub/delete-topic <client> <request>)
    (gcp.pubsub/delete-topic <client> <topicName>)
    (gcp.pubsub/delete-topic <client> <topicRef>)
    (gcp.pubsub/delete-topic <project> <topic>)
  3 args:
    (gcp.pubsub/delete-topic <client> <project> <topic>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicDelete — {:op {:= :gcp.pubsub.TopicAdmin/TopicDelete} (opt), :request :gcp.pubsub.TopicAdmin/DeleteTopicRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.pubsub.TopicAdmin/DeleteTopicRequest — Request for the `DeleteTopic` method.
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  nil.

Examples:
  ;; Delete a topic using its full resource reference string
  (gcp.pubsub/delete-topic \"projects/my-project/topics/my-topic\")
  ;; Delete a topic using project and topic strings with an explicit client
  (gcp.pubsub/delete-topic nil \"my-project\" \"my-topic\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'delete-topic [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/DeleteTopicRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicDelete {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicDelete)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-topic\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicDelete}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicDelete-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicDelete [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicDelete-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicDelete [client request]))))
  ([client project topic]
   (g/check-return! (:returns TopicAdmin/TopicDelete-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicDelete [client project topic])))))

(defn detach-subscription
  "Detaches a subscription from its topic. All retained messages in the subscription are dropped.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/detach-subscription \"projects/my-project/subscriptions/my-sub\")
  (gcp.pubsub/detach-subscription \"my-project\" \"my-sub\")

Pitfalls:
  - Subsequent pull requests on the detached subscription will fail with FAILED_PRECONDITION.
  - If the subscription is a push subscription, endpoint deliveries will stop immediately.

Arities:
  1 arg:
    (gcp.pubsub/detach-subscription <cmd>)
    (gcp.pubsub/detach-subscription <request>)
    (gcp.pubsub/detach-subscription <subscriptionName>)
    (gcp.pubsub/detach-subscription <subscriptionRef>)
  2 args:
    (gcp.pubsub/detach-subscription <client> <request>)
    (gcp.pubsub/detach-subscription <client> <subscriptionName>)
    (gcp.pubsub/detach-subscription <client> <subscriptionRef>)
    (gcp.pubsub/detach-subscription <project> <subscription>)
  3 args:
    (gcp.pubsub/detach-subscription <client> <project> <subscription>)

Parameters:
  <client>           :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.TopicAdmin/SubscriptionDetach — {:op {:= :gcp.pubsub.TopicAdmin/SubscriptionDetach} (opt), :request :gcp.pubsub.TopicAdmin/DetachSubscriptionRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>          :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.pubsub.TopicAdmin/DetachSubscriptionRequest — Request for the DetachSubscription method.
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.TopicAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  :gcp.pubsub.v1/DetachSubscriptionResponse.

Examples:
  ;; Detach a subscription using its full path reference
  (gcp.pubsub/detach-subscription \"projects/my-project/subscriptions/my-sub\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'detach-subscription [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/DetachSubscriptionRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/SubscriptionDetach {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/DetachSubscriptionResponse {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/SubscriptionDetach)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/SubscriptionDetach <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"detach-subscription\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/SubscriptionDetach}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/SubscriptionDetach-command)
                    (TopicAdmin/execute! (TopicAdmin/->SubscriptionDetach [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/SubscriptionDetach-command)
                    (TopicAdmin/execute! (TopicAdmin/->SubscriptionDetach [client request]))))
  ([client project subscription]
   (g/check-return! (:returns TopicAdmin/SubscriptionDetach-command)
                    (TopicAdmin/execute! (TopicAdmin/->SubscriptionDetach [client project subscription])))))

(defn get-topic
  "Gets the configuration of a Pub/Sub topic.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/get-topic \"projects/my-project/topics/my-topic\")
  (gcp.pubsub/get-topic \"my-project\" \"my-topic\")

Arities:
  1 arg:
    (gcp.pubsub/get-topic <cmd>)
    (gcp.pubsub/get-topic <request>)
    (gcp.pubsub/get-topic <topicName>)
    (gcp.pubsub/get-topic <topicRef>)
  2 args:
    (gcp.pubsub/get-topic <client> <request>)
    (gcp.pubsub/get-topic <client> <topicName>)
    (gcp.pubsub/get-topic <client> <topicRef>)
    (gcp.pubsub/get-topic <project> <topic>)
  3 args:
    (gcp.pubsub/get-topic <client> <project> <topic>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicGet — {:op {:= :gcp.pubsub.TopicAdmin/TopicGet} (opt), :request :gcp.pubsub.TopicAdmin/GetTopicRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.pubsub.TopicAdmin/GetTopicRequest — Request for the GetTopic method.
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  :gcp.pubsub.v1/Topic or nil.

Examples:
  ;; Get topic configuration by full topic reference
  (gcp.pubsub/get-topic \"projects/my-project/topics/my-topic\")
  ;; Get topic configuration using separate project and topic strings
  (gcp.pubsub/get-topic \"my-project\" \"my-topic\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'get-topic [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/GetTopicRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicGet {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Topic {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicGet)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-topic\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicGet}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicGet-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicGet [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicGet-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicGet [client request]))))
  ([client project topic]
   (g/check-return! (:returns TopicAdmin/TopicGet-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicGet [client project topic])))))

(defn get-topic-iam-policy
  "Gets the access control policy for a Pub/Sub topic, returning an empty policy if none is set.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/get-topic-iam-policy \"projects/my-project/topics/my-topic\")
  (gcp.pubsub/get-topic-iam-policy \"my-project\" \"my-topic\")

Arities:
  1 arg:
    (gcp.pubsub/get-topic-iam-policy <cmd>)
    (gcp.pubsub/get-topic-iam-policy <request>)
    (gcp.pubsub/get-topic-iam-policy <topicName>)
    (gcp.pubsub/get-topic-iam-policy <topicRef>)
  2 args:
    (gcp.pubsub/get-topic-iam-policy <client> <request>)
    (gcp.pubsub/get-topic-iam-policy <client> <topicName>)
    (gcp.pubsub/get-topic-iam-policy <client> <topicRef>)
    (gcp.pubsub/get-topic-iam-policy <project> <topic>)
  3 args:
    (gcp.pubsub/get-topic-iam-policy <client> <project> <topic>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicGetIamPolicy — {:op {:= :gcp.pubsub.TopicAdmin/TopicGetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy for a topic using its resource reference
  (gcp.pubsub/get-topic-iam-policy \"projects/my-project/topics/my-topic\")
  ;; Get IAM policy for a topic using project and topic parameters
  (gcp.pubsub/get-topic-iam-policy \"my-project\" \"my-topic\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'get-topic-iam-policy [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicGetIamPolicy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicGetIamPolicy)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicGetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-topic-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicGetIamPolicy}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicGetIamPolicy-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicGetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicGetIamPolicy-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicGetIamPolicy [client request]))))
  ([client project topic]
   (g/check-return! (:returns TopicAdmin/TopicGetIamPolicy-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicGetIamPolicy [client project topic])))))

(defn list-topic-snapshots
  "Lists the names of the snapshots attached to a Pub/Sub topic.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.pubsub/list-topic-snapshots \"projects/my-project/topics/my-topic\")
  (gcp.pubsub/list-topic-snapshots \"my-project\" \"my-topic\")

Pitfalls:
  - Returns a lazy sequence or iterable of snapshot name strings; ensure proper consumption if dealing with large pagination streams.
  - Fails if the topic does not exist or if permissions are insufficient.

Arities:
  1 arg:
    (gcp.pubsub/list-topic-snapshots <cmd>)
    (gcp.pubsub/list-topic-snapshots <request>)
    (gcp.pubsub/list-topic-snapshots <topicName>)
    (gcp.pubsub/list-topic-snapshots <topicRef>)
  2 args:
    (gcp.pubsub/list-topic-snapshots <client> <request>)
    (gcp.pubsub/list-topic-snapshots <client> <topicName>)
    (gcp.pubsub/list-topic-snapshots <client> <topicRef>)
    (gcp.pubsub/list-topic-snapshots <project> <topic>)
  3 args:
    (gcp.pubsub/list-topic-snapshots <client> <project> <topic>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicListSnapshots — {:op {:= :gcp.pubsub.TopicAdmin/TopicListSnapshots} (opt), :request :gcp.pubsub.TopicAdmin/ListTopicSnapshotsRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.pubsub.TopicAdmin/ListTopicSnapshotsRequest — Request for the `ListTopicSnapshots` method.
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  lazy-seq of :string or nil.

Examples:
  ;; List all snapshot names for a given topic
  (gcp.pubsub/list-topic-snapshots \"projects/my-project/topics/my-topic\")

  ;; List snapshots using project and topic strings with a custom client
  (gcp.pubsub/list-topic-snapshots nil \"my-project\" \"my-topic\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'list-topic-snapshots [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/ListTopicSnapshotsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicListSnapshots {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicListSnapshots)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicListSnapshots <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-topic-snapshots\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/replay-overview
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicListSnapshots}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicListSnapshots-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicListSnapshots [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicListSnapshots-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicListSnapshots [client request]))))
  ([client project topic]
   (g/check-return! (:returns TopicAdmin/TopicListSnapshots-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicListSnapshots [client project topic])))))

(defn list-topic-subscriptions
  "Lists the names of the attached subscriptions on this topic.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.pubsub/list-topic-subscriptions \"projects/my-project/topics/my-topic\")
  (gcp.pubsub/list-topic-subscriptions {:topic \"projects/my-project/topics/my-topic\" :pageSize 10})

Arities:
  1 arg:
    (gcp.pubsub/list-topic-subscriptions <cmd>)
    (gcp.pubsub/list-topic-subscriptions <request>)
    (gcp.pubsub/list-topic-subscriptions <topicName>)
    (gcp.pubsub/list-topic-subscriptions <topicRef>)
  2 args:
    (gcp.pubsub/list-topic-subscriptions <client> <request>)
    (gcp.pubsub/list-topic-subscriptions <client> <topicName>)
    (gcp.pubsub/list-topic-subscriptions <client> <topicRef>)
    (gcp.pubsub/list-topic-subscriptions <project> <topic>)
  3 args:
    (gcp.pubsub/list-topic-subscriptions <client> <project> <topic>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicListSubscriptions — {:op {:= :gcp.pubsub.TopicAdmin/TopicListSubscriptions} (opt), :request :gcp.pubsub.TopicAdmin/ListTopicSubscriptionsRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.pubsub.TopicAdmin/ListTopicSubscriptionsRequest — Request for the `ListTopicSubscriptions` method.
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  lazy-seq of :string or nil.

Examples:
  ;; List subscriptions for a topic using a topic reference string
  (gcp.pubsub/list-topic-subscriptions \"projects/my-project/topics/my-topic\")
  ;; List subscriptions with pagination options
  (gcp.pubsub/list-topic-subscriptions {:topic \"projects/my-project/topics/my-topic\" :pageSize 50})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'list-topic-subscriptions [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/ListTopicSubscriptionsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicListSubscriptions {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicListSubscriptions)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicListSubscriptions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-topic-subscriptions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicListSubscriptions}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicListSubscriptions-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicListSubscriptions [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicListSubscriptions-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicListSubscriptions [client request]))))
  ([client project topic]
   (g/check-return! (:returns TopicAdmin/TopicListSubscriptions-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicListSubscriptions [client project topic])))))

(defn list-topics
  "Lists matching topics for a given project.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.pubsub/list-topics {:request {:project \"projects/my-project\"}})
  (gcp.pubsub/list-topics \"projects/my-project\")

Pitfalls:
  - Returns a lazy sequence or iterable; network calls happen during iteration.

Arities:
  1 arg:
    (gcp.pubsub/list-topics <cmd>)
    (gcp.pubsub/list-topics <request>)
    (gcp.pubsub/list-topics <projectName>)
    (gcp.pubsub/list-topics <project>)
    (gcp.pubsub/list-topics <project:project-id>)
  2 args:
    (gcp.pubsub/list-topics <client> <request>)
    (gcp.pubsub/list-topics <client> <projectName>)
    (gcp.pubsub/list-topics <client> <project>)
    (gcp.pubsub/list-topics <client> <project:project-id>)

Parameters:
  <client>      :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.TopicAdmin/TopicList — {:op {:= :gcp.pubsub.TopicAdmin/TopicList} (opt), :request :gcp.pubsub.v1/ListTopicsRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <project>     :gcp.pubsub.TopicAdmin/project-path — A GCP project resource path in the form 'projects/{project}'.
                (in branches marked <project:project-id>: :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').)
  <projectName> :gcp.pubsub.v1/ProjectName
  <request>     :gcp.pubsub.v1/ListTopicsRequest — Request for the `ListTopics` method.

Returns:
  lazy-seq of :gcp.pubsub.v1/Topic.

Examples:
  ;; List topics in a project
  (gcp.pubsub/list-topics \"projects/my-project\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'list-topics [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicList {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-path {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ListTopicsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ProjectName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Topic {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicList)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-topics\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicList}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicList-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicList [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicList-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicList [client request])))))

(defn publish
  "Adds one or more messages to a Pub/Sub topic.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.pubsub/publish \"projects/my-project/topics/my-topic\" [{:data \"hello world\"}])
  (gcp.pubsub/publish \"my-project\" \"my-topic\" [{:data \"hello world\", :attributes {\"env\" \"prod\"}}])

Pitfalls:
  - Throws NOT_FOUND if the specified topic does not exist.
  - Requires pubsub.topics.publish IAM permission on the target topic.
  - All messages with ordering keys in a single Publish call must specify the same orderingKey value.

Arities:
  1 arg:
    (gcp.pubsub/publish <cmd>)
    (gcp.pubsub/publish <request>)
  2 args:
    (gcp.pubsub/publish <client> <request>)
    (gcp.pubsub/publish <topicName> <messages>)
    (gcp.pubsub/publish <topicRef> <messages>)
  3 args:
    (gcp.pubsub/publish <client> <topicName> <messages>)
    (gcp.pubsub/publish <client> <topicRef> <messages>)
    (gcp.pubsub/publish <project> <topic> <messages>)
  4 args:
    (gcp.pubsub/publish <client> <project> <topic> <messages>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicPublish — {:op {:= :gcp.pubsub.TopicAdmin/TopicPublish} (opt), :request :gcp.pubsub.TopicAdmin/PublishRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <messages>  [:gcp.pubsub.v1/PubsubMessage ...]
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.pubsub.TopicAdmin/PublishRequest — Request for the Publish method.
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  :gcp.pubsub.v1/PublishResponse.

Examples:
  ;; Publish messages to a topic by project ID and topic name
  (gcp.pubsub/publish \"my-project\" \"my-topic\" [{:data \"hello world\", :attributes {\"event\" \"created\"}}])

See Also:
  Validate:     (gcp.pubsub/discover :validate 'publish [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/PublishRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicPublish {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/PublishResponse {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicPublish)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicPublish <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"publish\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicPublish}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicPublish-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicPublish [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicPublish-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicPublish [client request]))))
  ([client topicName messages]
   (g/check-return! (:returns TopicAdmin/TopicPublish-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicPublish [client topicName messages]))))
  ([client project topic messages]
   (g/check-return! (:returns TopicAdmin/TopicPublish-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicPublish [client project topic messages])))))

(defn set-topic-iam-policy
  "Sets the IAM access control policy on a Pub/Sub topic, replacing any existing policy.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.pubsub/set-topic-iam-policy \"my-project\" \"my-topic\" {:etag \"\" :version 1 :bindings [{:role \"roles/pubsub.publisher\" :members [\"allUsers\"]}]})
  (gcp.pubsub/set-topic-iam-policy \"projects/my-project/topics/my-topic\" {:etag \"\" :version 1})

Pitfalls:
  - Replaces the existing IAM policy entirely; bindings omitted from the new policy will be removed.
  - Requires `pubsub.topics.setIamPolicy` permission on the target topic resource.

Arities:
  1 arg:
    (gcp.pubsub/set-topic-iam-policy <cmd>)
    (gcp.pubsub/set-topic-iam-policy <request>)
  2 args:
    (gcp.pubsub/set-topic-iam-policy <client> <request>)
    (gcp.pubsub/set-topic-iam-policy <topicName> <policy>)
    (gcp.pubsub/set-topic-iam-policy <topicRef> <policy>)
  3 args:
    (gcp.pubsub/set-topic-iam-policy <client> <topicName> <policy>)
    (gcp.pubsub/set-topic-iam-policy <client> <topicRef> <policy>)
    (gcp.pubsub/set-topic-iam-policy <project> <topic> <policy>)
  4 args:
    (gcp.pubsub/set-topic-iam-policy <client> <project> <topic> <policy>)

Parameters:
  <client>    :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>       :gcp.pubsub.TopicAdmin/TopicSetIamPolicy — {:op {:= :gcp.pubsub.TopicAdmin/TopicSetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <policy>    :gcp.foreign.com.google.iam.v1/Policy
  <project>   :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>   :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest
  <topic>     :non-empty-string — Non-empty string.
  <topicName> :gcp.pubsub.v1/TopicName
  <topicRef>  :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set IAM policy on a Pub/Sub topic using project ID and topic name
  (gcp.pubsub/set-topic-iam-policy \"my-project\" \"my-topic\" {:etag \"\" :version 1 :bindings [{:role \"roles/pubsub.publisher\" :members [\"serviceAccount:my-sa@my-project.iam.gserviceaccount.com\"]}]})
  ;; => {:version 1, :etag \"...\", :bindings [{:role \"roles/pubsub.publisher\", :members [\"serviceAccount:my-sa@my-project.iam.gserviceaccount.com\"]}]}

See Also:
  Validate:     (gcp.pubsub/discover :validate 'set-topic-iam-policy [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicSetIamPolicy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicSetIamPolicy)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicSetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-topic-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicSetIamPolicy}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicSetIamPolicy-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicSetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicSetIamPolicy-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicSetIamPolicy [client request]))))
  ([client topicName policy]
   (g/check-return! (:returns TopicAdmin/TopicSetIamPolicy-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicSetIamPolicy [client topicName policy]))))
  ([client project topic policy]
   (g/check-return! (:returns TopicAdmin/TopicSetIamPolicy-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicSetIamPolicy [client project topic policy])))))

(defn test-topic-iam-permissions
  "Returns permissions that a caller has on the specified topic. Returns an empty set if the topic does not exist rather than raising a NOT_FOUND error.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/test-topic-iam-permissions \"projects/my-project/topics/my-topic\" [\"pubsub.topics.get\"])

Pitfalls:
  - Fails open without warning; designed for building permission-aware UIs and CLI tools, not for backend authorization checks.

Arities:
  1 arg:
    (gcp.pubsub/test-topic-iam-permissions <cmd>)
    (gcp.pubsub/test-topic-iam-permissions <request>)
  2 args:
    (gcp.pubsub/test-topic-iam-permissions <client> <request>)
    (gcp.pubsub/test-topic-iam-permissions <topicName> <permissions>)
    (gcp.pubsub/test-topic-iam-permissions <topicRef> <permissions>)
  3 args:
    (gcp.pubsub/test-topic-iam-permissions <client> <topicName> <permissions>)
    (gcp.pubsub/test-topic-iam-permissions <client> <topicRef> <permissions>)
    (gcp.pubsub/test-topic-iam-permissions <project> <topic> <permissions>)
  4 args:
    (gcp.pubsub/test-topic-iam-permissions <client> <project> <topic> <permissions>)

Parameters:
  <client>      :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.TopicAdmin/TopicTestIamPermissions — {:op {:= :gcp.pubsub.TopicAdmin/TopicTestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt)}
  <permissions> [:string ...]
  <project>     :gcp.pubsub.TopicAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>     :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest
  <topic>       :non-empty-string — Non-empty string.
  <topicName>   :gcp.pubsub.v1/TopicName
  <topicRef>    :gcp.pubsub.TopicAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test IAM permissions on a topic using shorthand reference
  (gcp.pubsub/test-topic-iam-permissions \"my-project.my-topic\" [\"pubsub.topics.get\"])

See Also:
  Validate:     (gcp.pubsub/discover :validate 'test-topic-iam-permissions [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicTestIamPermissions {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/TopicName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicTestIamPermissions)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicTestIamPermissions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"test-topic-iam-permissions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicTestIamPermissions}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicTestIamPermissions-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicTestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicTestIamPermissions-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicTestIamPermissions [client request]))))
  ([client topicName permissions]
   (g/check-return! (:returns TopicAdmin/TopicTestIamPermissions-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicTestIamPermissions [client topicName permissions]))))
  ([client project topic permissions]
   (g/check-return! (:returns TopicAdmin/TopicTestIamPermissions-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicTestIamPermissions [client project topic permissions])))))

(defn update-topic
  "Updates an existing Pub/Sub topic using the specified topic resource and update mask. Note that certain topic properties are not modifiable.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/update-topic {:topic {:name \"projects/my-project/id\"} :updateMask [\"messageStoragePolicy\"]})
  (gcp.pubsub/update-topic nil {:topic {:name \"projects/my-project/id\"} :updateMask [\"messageStoragePolicy\"]})

Pitfalls:
  - The updateMask is required and must be non-empty; if 'message_storage_policy' is in the mask but omitted from the topic, the project/organization default policy is applied.

Arities:
  1 arg:
    (gcp.pubsub/update-topic <cmd>)
    (gcp.pubsub/update-topic <request>)
  2 args:
    (gcp.pubsub/update-topic <client> <request>)
    (gcp.pubsub/update-topic <topic> <updateMask>)
  3 args:
    (gcp.pubsub/update-topic <client> <topic> <updateMask>)

Parameters:
  <client>     :gcp.pubsub.TopicAdmin/client — A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.TopicAdmin/TopicUpdate — {:op {:= :gcp.pubsub.TopicAdmin/TopicUpdate} (opt), :request :gcp.pubsub.v1/UpdateTopicRequest (opt), :topic :gcp.pubsub.v1/Topic (opt), :topicAdmin :gcp.pubsub.TopicAdmin/client (opt), :updateMask \"not an instance of com.google.protobuf.FieldMask\" | [:sequential :string] (opt)}
  <request>    :gcp.pubsub.v1/UpdateTopicRequest — Request for the UpdateTopic method.
  <topic>      :gcp.pubsub.v1/Topic — A topic resource.
  <updateMask> [:fn {:error/message \"not an instance of com.google.protobuf.FieldMask\", :gcp/outer-type :scalar} (fn [v] (instance? com.google.protobuf.FieldMask v))] | [:non-empty-string ...]

Returns:
  :gcp.pubsub.v1/Topic.

Examples:
  ;; Update a topic's storage policy with an explicit update mask
  (gcp.pubsub/update-topic {:name \"projects/my-project/topics/my-topic\"} [\"messageStoragePolicy\"])

See Also:
  Validate:     (gcp.pubsub/discover :validate 'update-topic [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/TopicUpdate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.TopicAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Topic {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/UpdateTopicRequest {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.TopicAdmin/TopicUpdate)
                (gcp.global/explain :gcp.pubsub.TopicAdmin/TopicUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-topic\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.TopicAdmin/TopicUpdate}
  ([cmd]
   (g/check-return! (:returns TopicAdmin/TopicUpdate-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicUpdate [cmd]))))
  ([client request]
   (g/check-return! (:returns TopicAdmin/TopicUpdate-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicUpdate [client request]))))
  ([client topic updateMask]
   (g/check-return! (:returns TopicAdmin/TopicUpdate-command)
                    (TopicAdmin/execute! (TopicAdmin/->TopicUpdate [client topic updateMask])))))

#!----------------------------------------------------------------------------------------------------------------------
#! SUBSCRIPTION-ADMINISTRATION https://docs.cloud.google.com/pubsub/docs/subscriber

(defn acknowledge
  "Acknowledges messages associated with ack IDs for a Pub/Sub subscription.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/acknowledge \"projects/my-project/subscriptions/my-sub\" [\"ack-id-1\"])

Arities:
  1 arg:
    (gcp.pubsub/acknowledge <cmd>)
    (gcp.pubsub/acknowledge <request>)
  2 args:
    (gcp.pubsub/acknowledge <client> <request>)
    (gcp.pubsub/acknowledge <subscriptionName> <ackIds>)
    (gcp.pubsub/acknowledge <subscriptionRef> <ackIds>)
  3 args:
    (gcp.pubsub/acknowledge <client> <subscriptionName> <ackIds>)
    (gcp.pubsub/acknowledge <client> <subscriptionRef> <ackIds>)
    (gcp.pubsub/acknowledge <project> <subscription> <ackIds>)
  4 args:
    (gcp.pubsub/acknowledge <client> <project> <subscription> <ackIds>)

Parameters:
  <ackIds>           [:non-empty-string ...]
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge} (opt), :request :gcp.pubsub.SubscriptionAdmin/AcknowledgeRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.pubsub.SubscriptionAdmin/AcknowledgeRequest — Request for the Acknowledge method.
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  nil.

Examples:
  ;; Acknowledge messages using a subscription reference and ack IDs
  (gcp.pubsub/acknowledge \"projects/my-project/subscriptions/my-sub\" [\"ack-id-1\" \"ack-id-2\"])

See Also:
  Validate:     (gcp.pubsub/discover :validate 'acknowledge [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/AcknowledgeRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"acknowledge\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionAcknowledge-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionAcknowledge [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionAcknowledge-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionAcknowledge [client request]))))
  ([client subscriptionName ackIds]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionAcknowledge-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionAcknowledge [client subscriptionName ackIds]))))
  ([client project subscription ackIds]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionAcknowledge-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionAcknowledge [client project subscription ackIds])))))

(defn create-snapshot
  "Creates a snapshot from an existing Pub/Sub subscription to retain its backlog state for bulk message acknowledgment and replay operations.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.pubsub/create-snapshot \"projects/my-project/snapshots/my-snapshot\" \"projects/my-project/subscriptions/my-sub\")
  (gcp.pubsub/create-snapshot {:name \"projects/my-project/snapshots/my-snapshot\" :subscription \"projects/my-project/subscriptions/my-sub\"})

Pitfalls:
  - Throws ALREADY_EXISTS if the snapshot name already exists, or NOT_FOUND if the subscription does not exist.
  - Throws FAILED_PRECONDITION if the subscription backlog is too old and the resulting snapshot would expire in less than 1 hour.
  - Requires pubsub.snapshots.create IAM permission on the project.

Arities:
  1 arg:
    (gcp.pubsub/create-snapshot <cmd>)
    (gcp.pubsub/create-snapshot <request>)
  2 args:
    (gcp.pubsub/create-snapshot <client> <request>)
    (gcp.pubsub/create-snapshot <snapshotName> <subscriptionName>)
    (gcp.pubsub/create-snapshot <snapshotRef> <subscriptionRef>)
  3 args:
    (gcp.pubsub/create-snapshot <client> <snapshotName> <subscriptionName>)
    (gcp.pubsub/create-snapshot <client> <snapshotRef> <subscriptionRef>)
    (gcp.pubsub/create-snapshot <project> <snapshot> <subscription>)
  4 args:
    (gcp.pubsub/create-snapshot <client> <project> <snapshot> <subscription>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SnapshotCreate — {:op {:= :gcp.pubsub.SubscriptionAdmin/SnapshotCreate} (opt), :request :gcp.pubsub.SubscriptionAdmin/CreateSnapshotRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.pubsub.SubscriptionAdmin/CreateSnapshotRequest — Request for the `CreateSnapshot` method.
  <snapshot>         :non-empty-string — Non-empty string.
  <snapshotName>     :gcp.pubsub.v1/SnapshotName
  <snapshotRef>      :gcp.pubsub.SubscriptionAdmin/snapshot-ref — A Pub/Sub snapshot reference as 'projects/{project}/snapshots/{snapshot}' or '{project}.{snapshot}'.
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  :gcp.pubsub.v1/Snapshot.

Examples:
  ;; Create a snapshot given snapshot and subscription reference strings
  (gcp.pubsub/create-snapshot \"projects/my-project/snapshots/my-snapshot\" \"projects/my-project/subscriptions/my-sub\")
  ;; Create a snapshot by project, snapshot ID, and subscription ID
  (gcp.pubsub/create-snapshot \"my-project\" \"my-snapshot\" \"my-sub\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'create-snapshot [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/CreateSnapshotRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SnapshotCreate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/snapshot-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Snapshot {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SnapshotName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SnapshotCreate)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SnapshotCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-snapshot\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names
                https://cloud.google.com/pubsub/docs/replay-overview
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SnapshotCreate}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotCreate [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotCreate [client request]))))
  ([client snapshotName subscriptionName]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotCreate [client snapshotName subscriptionName]))))
  ([client project snapshot subscription]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotCreate [client project snapshot subscription])))))

(defn create-subscription
  "Creates a Pub/Sub subscription to a given topic. See the resource name rules.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.pubsub/create-subscription \"projects/my-project/subscriptions/my-sub\" \"projects/my-project/topics/my-topic\")
  (gcp.pubsub/create-subscription \"my-project\" \"my-sub\" \"projects/my-project/topics/my-topic\")

Arities:
  1 arg:
    (gcp.pubsub/create-subscription <cmd>)
    (gcp.pubsub/create-subscription <request>)
    (gcp.pubsub/create-subscription <subscriptionName>)
    (gcp.pubsub/create-subscription <subscriptionRef>)
  2 args:
    (gcp.pubsub/create-subscription <client> <request>)
    (gcp.pubsub/create-subscription <client> <subscriptionName>)
    (gcp.pubsub/create-subscription <client> <subscriptionRef>)
    (gcp.pubsub/create-subscription <subscription:subscription-ref> <topic:topic-ref>)
    (gcp.pubsub/create-subscription <project> <subscription>)
  3 args:
    (gcp.pubsub/create-subscription <client> <project> <subscription>)
    (gcp.pubsub/create-subscription <client> <subscription:subscription-ref> <topic:topic-ref>)
    (gcp.pubsub/create-subscription <project> <subscription> <topic>)
  4 args:
    (gcp.pubsub/create-subscription <client> <project> <subscription> <topic>)
    (gcp.pubsub/create-subscription <project> <subscription> <topic> <pushConfig>)
  5 args:
    (gcp.pubsub/create-subscription <client> <project> <subscription> <topic> <pushConfig>)
    (gcp.pubsub/create-subscription <project> <subscription> <topic> <pushConfig> <ackDeadlineSeconds>)
  6 args:
    (gcp.pubsub/create-subscription <client> <project> <subscription> <topic> <pushConfig> <ackDeadlineSeconds>)

Parameters:
  <ackDeadlineSeconds> :i32
  <client>             :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>                :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate} (opt), :request :gcp.pubsub.SubscriptionAdmin/CreateSubscriptionRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>            :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <pushConfig>         :gcp.pubsub.v1/PushConfig — Configuration for a push delivery endpoint.
  <request>            :gcp.pubsub.SubscriptionAdmin/CreateSubscriptionRequest — A subscription resource.
  <subscription>       :non-empty-string — Non-empty string.
                       (in branches marked <subscription:subscription-ref>: :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.)
  <subscriptionName>   :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>    :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.
  <topic>              :non-empty-string — Non-empty string.
                       (in branches marked <topic:topic-ref>: :gcp.pubsub.SubscriptionAdmin/topic-ref — A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'.)

Returns:
  :gcp.pubsub.v1/Subscription.

Examples:
  ;; Create a subscription with default settings
  (gcp.pubsub/create-subscription \"projects/my-project/subscriptions/my-sub\" \"projects/my-project/topics/my-topic\")
  ;; Create a subscription using separate project and subscription IDs
  (gcp.pubsub/create-subscription \"my-project\" \"my-sub\" \"projects/my-project/topics/my-topic\" {:pushEndpoint \"https://example.com/push\"} 30)

See Also:
  Validate:     (gcp.pubsub/discover :validate 'create-subscription [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/CreateSubscriptionRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/topic-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/PushConfig {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Subscription {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-subscription\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionCreate [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionCreate [client request]))))
  ([client project subscription]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionCreate [client project subscription]))))
  ([client project subscription topic]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionCreate [client project subscription topic]))))
  ([client project subscription topic pushConfig]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionCreate [client project subscription topic pushConfig]))))
  ([client project subscription topic pushConfig ackDeadlineSeconds]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionCreate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionCreate [client project subscription topic pushConfig ackDeadlineSeconds])))))

(defn delete-snapshot
  "Removes an existing Pub/Sub snapshot. All messages retained in the snapshot are immediately dropped.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.pubsub/delete-snapshot \"projects/my-project/snapshots/my-snapshot\")
  (gcp.pubsub/delete-snapshot \"my-project\" \"my-snapshot\")

Pitfalls:
  - Deleting a snapshot is destructive and cannot be undone; retained messages are immediately dropped.

Arities:
  1 arg:
    (gcp.pubsub/delete-snapshot <cmd>)
    (gcp.pubsub/delete-snapshot <request>)
    (gcp.pubsub/delete-snapshot <snapshotName>)
    (gcp.pubsub/delete-snapshot <snapshotRef>)
  2 args:
    (gcp.pubsub/delete-snapshot <client> <request>)
    (gcp.pubsub/delete-snapshot <client> <snapshotName>)
    (gcp.pubsub/delete-snapshot <client> <snapshotRef>)
    (gcp.pubsub/delete-snapshot <project> <snapshot>)
  3 args:
    (gcp.pubsub/delete-snapshot <client> <project> <snapshot>)

Parameters:
  <client>       :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>          :gcp.pubsub.SubscriptionAdmin/SnapshotDelete — {:op {:= :gcp.pubsub.SubscriptionAdmin/SnapshotDelete} (opt), :request :gcp.pubsub.SubscriptionAdmin/DeleteSnapshotRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>      :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>      :gcp.pubsub.SubscriptionAdmin/DeleteSnapshotRequest — Request for the `DeleteSnapshot` method.
  <snapshot>     :non-empty-string — Non-empty string.
  <snapshotName> :gcp.pubsub.v1/SnapshotName
  <snapshotRef>  :gcp.pubsub.SubscriptionAdmin/snapshot-ref — A Pub/Sub snapshot reference as 'projects/{project}/snapshots/{snapshot}' or '{project}.{snapshot}'.

Returns:
  nil.

Examples:
  ;; Delete a snapshot using a fully-qualified snapshot reference
  (gcp.pubsub/delete-snapshot \"projects/my-project/snapshots/my-snapshot\")
  ;; Delete a snapshot using project and snapshot name components
  (gcp.pubsub/delete-snapshot \"my-project\" \"my-snapshot\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'delete-snapshot [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/DeleteSnapshotRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SnapshotDelete {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/snapshot-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SnapshotName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SnapshotDelete)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SnapshotDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-snapshot\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/replay-overview
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SnapshotDelete}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotDelete-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotDelete [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotDelete-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotDelete [client request]))))
  ([client project snapshot]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotDelete-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotDelete [client project snapshot])))))

(defn delete-subscription
  "Deletes an existing Pub/Sub subscription, immediately dropping all retained messages.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.pubsub/delete-subscription \"projects/my-project/subscriptions/my-sub\")
  (gcp.pubsub/delete-subscription \"my-project\" \"my-sub\")

Pitfalls:
  - All messages retained in the subscription are immediately dropped and calls to Pull after deletion will return NOT_FOUND.

Arities:
  1 arg:
    (gcp.pubsub/delete-subscription <cmd>)
    (gcp.pubsub/delete-subscription <request>)
    (gcp.pubsub/delete-subscription <subscriptionName>)
    (gcp.pubsub/delete-subscription <subscriptionRef>)
  2 args:
    (gcp.pubsub/delete-subscription <client> <request>)
    (gcp.pubsub/delete-subscription <client> <subscriptionName>)
    (gcp.pubsub/delete-subscription <client> <subscriptionRef>)
    (gcp.pubsub/delete-subscription <project> <subscription>)
  3 args:
    (gcp.pubsub/delete-subscription <client> <project> <subscription>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete} (opt), :request :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest — Request for the DeleteSubscription method.
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  nil.

Examples:
  ;; Delete a subscription by its fully qualified reference string
  (gcp.pubsub/delete-subscription \"projects/my-project/subscriptions/my-sub\")
  ;; Delete a subscription using separate project and subscription strings
  (gcp.pubsub/delete-subscription \"my-project\" \"my-sub\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'delete-subscription [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-subscription\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionDelete-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionDelete [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionDelete-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionDelete [client request]))))
  ([client project subscription]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionDelete-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionDelete [client project subscription])))))

(defn get-snapshot
  "Gets the configuration details of a Pub/Sub snapshot used in bulk message acknowledgment and seek operations.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/get-snapshot \"projects/my-project/snapshots/my-snapshot\")
  (gcp.pubsub/get-snapshot \"my-project\" \"my-snapshot\")

Arities:
  1 arg:
    (gcp.pubsub/get-snapshot <cmd>)
    (gcp.pubsub/get-snapshot <request>)
    (gcp.pubsub/get-snapshot <snapshotName>)
    (gcp.pubsub/get-snapshot <snapshotRef>)
  2 args:
    (gcp.pubsub/get-snapshot <client> <request>)
    (gcp.pubsub/get-snapshot <client> <snapshotName>)
    (gcp.pubsub/get-snapshot <client> <snapshotRef>)
    (gcp.pubsub/get-snapshot <project> <snapshot>)
  3 args:
    (gcp.pubsub/get-snapshot <client> <project> <snapshot>)

Parameters:
  <client>       :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>          :gcp.pubsub.SubscriptionAdmin/SnapshotGet — {:op {:= :gcp.pubsub.SubscriptionAdmin/SnapshotGet} (opt), :request :gcp.pubsub.SubscriptionAdmin/GetSnapshotRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>      :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>      :gcp.pubsub.SubscriptionAdmin/GetSnapshotRequest — Request for the GetSnapshot method.
  <snapshot>     :non-empty-string — Non-empty string.
  <snapshotName> :gcp.pubsub.v1/SnapshotName
  <snapshotRef>  :gcp.pubsub.SubscriptionAdmin/snapshot-ref — A Pub/Sub snapshot reference as 'projects/{project}/snapshots/{snapshot}' or '{project}.{snapshot}'.

Returns:
  :gcp.pubsub.v1/Snapshot or nil.

Examples:
  ;; Get snapshot details by snapshot reference
  (gcp.pubsub/get-snapshot \"projects/my-project/snapshots/my-snapshot\")
  (gcp.pubsub/get-snapshot \\\" my-project \\\" \\\" my-snapshot \\\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'get-snapshot [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/GetSnapshotRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SnapshotGet {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/snapshot-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Snapshot {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SnapshotName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SnapshotGet)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SnapshotGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-snapshot\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/replay-overview
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SnapshotGet}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotGet-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotGet [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotGet-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotGet [client request]))))
  ([client project snapshot]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotGet-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotGet [client project snapshot])))))

(defn get-subscription
  "Gets the configuration details of a Pub/Sub subscription.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/get-subscription \"projects/my-project/subscriptions/my-sub\")
  (gcp.pubsub/get-subscription \"my-project\" \"my-sub\")

Arities:
  1 arg:
    (gcp.pubsub/get-subscription <cmd>)
    (gcp.pubsub/get-subscription <request>)
    (gcp.pubsub/get-subscription <subscriptionName>)
    (gcp.pubsub/get-subscription <subscriptionRef>)
  2 args:
    (gcp.pubsub/get-subscription <client> <request>)
    (gcp.pubsub/get-subscription <client> <subscriptionName>)
    (gcp.pubsub/get-subscription <client> <subscriptionRef>)
    (gcp.pubsub/get-subscription <project> <subscription>)
  3 args:
    (gcp.pubsub/get-subscription <client> <project> <subscription>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionGet — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionGet} (opt), :request :gcp.pubsub.SubscriptionAdmin/GetSubscriptionRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.pubsub.SubscriptionAdmin/GetSubscriptionRequest — Request for the GetSubscription method.
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  :gcp.pubsub.v1/Subscription or nil.

Examples:
  ;; Get a subscription by its full path reference
  (gcp.pubsub/get-subscription \"projects/my-project/subscriptions/my-sub\")
  ;; Get a subscription using project and subscription ID strings
  (gcp.pubsub/get-subscription \"my-project\" \"my-sub\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'get-subscription [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/GetSubscriptionRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionGet {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Subscription {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionGet)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-subscription\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionGet}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionGet-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGet [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionGet-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGet [client request]))))
  ([client project subscription]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionGet-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGet [client project subscription])))))

(defn get-subscription-iam-policy
  "Gets the access control policy for a Pub/Sub subscription. Returns an empty policy if the resource exists and does not have a policy set.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/get-subscription-iam-policy \"my-project\" \"my-subscription\")
  (gcp.pubsub/get-subscription-iam-policy {:request {:resource \"projects/my-project/subscriptions/my-subscription\"}})
  (gcp.pubsub/get-subscription-iam-policy nil \"projects/my-project/subscriptions/my-subscription\")

Arities:
  1 arg:
    (gcp.pubsub/get-subscription-iam-policy <cmd>)
    (gcp.pubsub/get-subscription-iam-policy <request>)
    (gcp.pubsub/get-subscription-iam-policy <subscriptionName>)
    (gcp.pubsub/get-subscription-iam-policy <subscriptionRef>)
  2 args:
    (gcp.pubsub/get-subscription-iam-policy <client> <request>)
    (gcp.pubsub/get-subscription-iam-policy <client> <subscriptionName>)
    (gcp.pubsub/get-subscription-iam-policy <client> <subscriptionRef>)
    (gcp.pubsub/get-subscription-iam-policy <project> <subscription>)
  3 args:
    (gcp.pubsub/get-subscription-iam-policy <client> <project> <subscription>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy for a subscription using project and subscription names
  (gcp.pubsub/get-subscription-iam-policy \"my-project\" \"my-subscription\")
  ;; Get IAM policy using a resource reference string
  (gcp.pubsub/get-subscription-iam-policy {:request {:resource \"projects/my-project/subscriptions/my-subscription\"}})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'get-subscription-iam-policy [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-subscription-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionGetIamPolicy-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionGetIamPolicy-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGetIamPolicy [client request]))))
  ([client project subscription]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionGetIamPolicy-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGetIamPolicy [client project subscription])))))

(defn list-snapshots
  "Lists existing snapshots in a GCP project, which are used in Seek operations to manage message acknowledgments in bulk.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.pubsub/list-snapshots \"projects/my-project\")
  (gcp.pubsub/list-snapshots nil {:project \"projects/my-project\"})

Pitfalls:
  - When passing a request map, :project must be formatted as 'projects/{project-id}'.
  - 2-arity takes <client> <request>, where <request> is {:project \"projects/...\"}, not {:request {:project ...}}.

Arities:
  1 arg:
    (gcp.pubsub/list-snapshots <cmd>)
    (gcp.pubsub/list-snapshots <request>)
    (gcp.pubsub/list-snapshots <projectName>)
    (gcp.pubsub/list-snapshots <project>)
    (gcp.pubsub/list-snapshots <project:project-id>)
  2 args:
    (gcp.pubsub/list-snapshots <client> <request>)
    (gcp.pubsub/list-snapshots <client> <projectName>)
    (gcp.pubsub/list-snapshots <client> <project>)
    (gcp.pubsub/list-snapshots <client> <project:project-id>)

Parameters:
  <client>      :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.SubscriptionAdmin/SnapshotList — {:op {:= :gcp.pubsub.SubscriptionAdmin/SnapshotList} (opt), :request :gcp.pubsub.v1/ListSnapshotsRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>     :gcp.pubsub.SubscriptionAdmin/project-path — A GCP project resource path in the form 'projects/{project}'.
                (in branches marked <project:project-id>: :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').)
  <projectName> :gcp.pubsub.v1/ProjectName
  <request>     :gcp.pubsub.v1/ListSnapshotsRequest — Request for the `ListSnapshots` method.

Returns:
  lazy-seq of :gcp.pubsub.v1/Snapshot.

Examples:
  ;; List snapshots by project resource path
  (gcp.pubsub/list-snapshots \"projects/my-project\")
  ;; List snapshots with page size using default client (nil)
  (gcp.pubsub/list-snapshots nil {:project \"projects/my-project\" :pageSize 10})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'list-snapshots [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SnapshotList {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-path {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ListSnapshotsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ProjectName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Snapshot {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SnapshotList)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SnapshotList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-snapshots\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/replay-overview
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SnapshotList}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotList-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotList [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotList-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotList [client request])))))

(defn list-subscriptions
  "Lists matching subscriptions within a project.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.pubsub/list-subscriptions {:project \"projects/my-project\"})
  (gcp.pubsub/list-subscriptions nil {:project \"projects/my-project\"})

Pitfalls:
  - Returns a lazy sequence of subscriptions; ensure collection is fully realized within the client scope if required.

Arities:
  1 arg:
    (gcp.pubsub/list-subscriptions <cmd>)
    (gcp.pubsub/list-subscriptions <request>)
    (gcp.pubsub/list-subscriptions <projectName>)
    (gcp.pubsub/list-subscriptions <project>)
    (gcp.pubsub/list-subscriptions <project:project-id>)
  2 args:
    (gcp.pubsub/list-subscriptions <client> <request>)
    (gcp.pubsub/list-subscriptions <client> <projectName>)
    (gcp.pubsub/list-subscriptions <client> <project>)
    (gcp.pubsub/list-subscriptions <client> <project:project-id>)

Parameters:
  <client>      :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.SubscriptionAdmin/SubscriptionList — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionList} (opt), :request :gcp.pubsub.v1/ListSubscriptionsRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>     :gcp.pubsub.SubscriptionAdmin/project-path — A GCP project resource path in the form 'projects/{project}'.
                (in branches marked <project:project-id>: :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').)
  <projectName> :gcp.pubsub.v1/ProjectName
  <request>     :gcp.pubsub.v1/ListSubscriptionsRequest — Request for the `ListSubscriptions` method.

Returns:
  lazy-seq of :gcp.pubsub.v1/Subscription.

Examples:
  ;; List subscriptions in a project with pagination parameters
  (gcp.pubsub/list-subscriptions {:project \"projects/my-project\" :pageSize 10})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'list-subscriptions [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionList {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-path {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ListSubscriptionsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ProjectName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Subscription {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionList)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-subscriptions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionList}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionList-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionList [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionList-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionList [client request])))))

(defn modify-ack-deadline
  "Modifies the acknowledgement deadline for a specific set of messages on a Pub/Sub subscription.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/modify-ack-deadline \"my-project\" \"my-sub\" [\"ack-id-1\"] 30)
  (gcp.pubsub/modify-ack-deadline \"projects/my-project/subscriptions/my-sub\" [\"ack-id-1\"] 30)

Arities:
  1 arg:
    (gcp.pubsub/modify-ack-deadline <cmd>)
    (gcp.pubsub/modify-ack-deadline <request>)
  2 args:
    (gcp.pubsub/modify-ack-deadline <client> <request>)
  3 args:
    (gcp.pubsub/modify-ack-deadline <subscriptionName> <ackIds> <ackDeadlineSeconds>)
    (gcp.pubsub/modify-ack-deadline <subscriptionRef> <ackIds> <ackDeadlineSeconds>)
  4 args:
    (gcp.pubsub/modify-ack-deadline <client> <subscriptionName> <ackIds> <ackDeadlineSeconds>)
    (gcp.pubsub/modify-ack-deadline <client> <subscriptionRef> <ackIds> <ackDeadlineSeconds>)
    (gcp.pubsub/modify-ack-deadline <project> <subscription> <ackIds> <ackDeadlineSeconds>)
  5 args:
    (gcp.pubsub/modify-ack-deadline <client> <project> <subscription> <ackIds> <ackDeadlineSeconds>)

Parameters:
  <ackDeadlineSeconds> :i32
  <ackIds>             [:non-empty-string ...]
  <client>             :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>                :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline} (opt), :request :gcp.pubsub.SubscriptionAdmin/ModifyAckDeadlineRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>            :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>            :gcp.pubsub.SubscriptionAdmin/ModifyAckDeadlineRequest — Request for the ModifyAckDeadline method.
  <subscription>       :non-empty-string — Non-empty string.
  <subscriptionName>   :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>    :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  nil.

Examples:
  ;; Modify ack deadline for messages with explicit project and subscription
  (gcp.pubsub/modify-ack-deadline \"my-project\" \"my-sub\" [\"ack-id-1\" \"ack-id-2\"] 60)
  ;; Modify ack deadline using a request map
  (gcp.pubsub/modify-ack-deadline {:request {:subscription \"projects/my-project/subscriptions/my-sub\" :ackIds [\"ack-id-1\"] :ackDeadlineSeconds 30}})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'modify-ack-deadline [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/ModifyAckDeadlineRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"modify-ack-deadline\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyAckDeadline-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyAckDeadline [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyAckDeadline-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyAckDeadline [client request]))))
  ([subscriptionName ackIds ackDeadlineSeconds]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyAckDeadline-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyAckDeadline [subscriptionName ackIds ackDeadlineSeconds]))))
  ([client subscriptionName ackIds ackDeadlineSeconds]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyAckDeadline-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyAckDeadline [client subscriptionName ackIds ackDeadlineSeconds]))))
  ([client project subscription ackIds ackDeadlineSeconds]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyAckDeadline-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyAckDeadline [client project subscription ackIds ackDeadlineSeconds])))))

(defn modify-push-config
  "Modifies the PushConfig for a specified subscription, allowing toggling between push and pull delivery or updating endpoint attributes.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/modify-push-config \"projects/my-project/subscriptions/my-sub\" {:pushEndpoint \"https://example.com/push\"})
  (gcp.pubsub/modify-push-config \"my-project\" \"my-sub\" {:pushEndpoint \"https://example.com/push\"})

Arities:
  1 arg:
    (gcp.pubsub/modify-push-config <cmd>)
    (gcp.pubsub/modify-push-config <request>)
  2 args:
    (gcp.pubsub/modify-push-config <client> <request>)
    (gcp.pubsub/modify-push-config <subscriptionName> <pushConfig>)
    (gcp.pubsub/modify-push-config <subscriptionRef> <pushConfig>)
  3 args:
    (gcp.pubsub/modify-push-config <client> <subscriptionName> <pushConfig>)
    (gcp.pubsub/modify-push-config <client> <subscriptionRef> <pushConfig>)
    (gcp.pubsub/modify-push-config <project> <subscription> <pushConfig>)
  4 args:
    (gcp.pubsub/modify-push-config <client> <project> <subscription> <pushConfig>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig} (opt), :request :gcp.pubsub.SubscriptionAdmin/ModifyPushConfigRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <pushConfig>       :gcp.pubsub.v1/PushConfig — Configuration for a push delivery endpoint.
  <request>          :gcp.pubsub.SubscriptionAdmin/ModifyPushConfigRequest — Request for the ModifyPushConfig method.
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  nil.

Examples:
  ;; Pause a push subscription by setting an empty pushConfig
  (gcp.pubsub/modify-push-config \"projects/my-project/subscriptions/my-sub\" {})
  ;; Modify push config with OIDC token authentication
  (gcp.pubsub/modify-push-config \"projects/my-project/subscriptions/my-sub\" {:pushEndpoint \"https://example.com/push\" :oidcToken {:serviceAccountEmail \"sa@my-project.iam.gserviceaccount.com\"}})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'modify-push-config [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/ModifyPushConfigRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/PushConfig {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"modify-push-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyPushConfig-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyPushConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyPushConfig-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyPushConfig [client request]))))
  ([client subscriptionName pushConfig]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyPushConfig-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyPushConfig [client subscriptionName pushConfig]))))
  ([client project subscription pushConfig]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionModifyPushConfig-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyPushConfig [client project subscription pushConfig])))))

(defn pull
  "Pulls messages from the server for a Pub/Sub subscription.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/pull \"projects/my-project/subscriptions/my-sub\" 10)
  (gcp.pubsub/pull \"my-project\" \"my-sub\" true 10)

Pitfalls:
  - Setting `returnImmediately` to true is discouraged by GCP as it adversely impacts pull performance.

Arities:
  1 arg:
    (gcp.pubsub/pull <cmd>)
    (gcp.pubsub/pull <request>)
  2 args:
    (gcp.pubsub/pull <client> <request>)
    (gcp.pubsub/pull <subscriptionName> <maxMessages>)
    (gcp.pubsub/pull <subscriptionRef> <maxMessages>)
  3 args:
    (gcp.pubsub/pull <client> <subscriptionName> <maxMessages>)
    (gcp.pubsub/pull <client> <subscriptionRef> <maxMessages>)
    (gcp.pubsub/pull <project> <subscription> <maxMessages>)
    (gcp.pubsub/pull <subscriptionName> <returnImmediately> <maxMessages>)
    (gcp.pubsub/pull <subscriptionRef> <returnImmediately> <maxMessages>)
  4 args:
    (gcp.pubsub/pull <client> <project> <subscription> <maxMessages>)
    (gcp.pubsub/pull <client> <subscriptionName> <returnImmediately> <maxMessages>)
    (gcp.pubsub/pull <client> <subscriptionRef> <returnImmediately> <maxMessages>)
    (gcp.pubsub/pull <project> <subscription> <returnImmediately> <maxMessages>)
  5 args:
    (gcp.pubsub/pull <client> <project> <subscription> <returnImmediately> <maxMessages>)

Parameters:
  <client>            :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>               :gcp.pubsub.SubscriptionAdmin/SubscriptionPull — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionPull} (opt), :request :gcp.pubsub.SubscriptionAdmin/PullRequest (req), :returnImmediately :boolean (opt), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <maxMessages>       :i32
  <project>           :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>           :gcp.pubsub.SubscriptionAdmin/PullRequest — Request for the `Pull` method.
  <returnImmediately> :boolean
  <subscription>      :non-empty-string — Non-empty string.
  <subscriptionName>  :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>   :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  :gcp.pubsub.v1/PullResponse.

Examples:
  ;; Pull up to 10 messages from a subscription
  (gcp.pubsub/pull \"projects/my-project/subscriptions/my-sub\" 10)

See Also:
  Validate:     (gcp.pubsub/discover :validate 'pull [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/PullRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionPull {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/PullResponse {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionPull)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionPull <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"pull\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionPull}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionPull-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionPull [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionPull-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionPull [client request]))))
  ([client subscriptionName maxMessages]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionPull-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionPull [client subscriptionName maxMessages]))))
  ([client project subscription maxMessages]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionPull-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionPull [client project subscription maxMessages]))))
  ([client project subscription returnImmediately maxMessages]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionPull-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionPull [client project subscription returnImmediately maxMessages])))))

(defn seek
  "Seeks an existing subscription to a point in time or to a given snapshot.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/seek \"projects/my-project/subscriptions/my-sub\" \"projects/my-project/snapshots/my-snap\")
  (gcp.pubsub/seek nil {:subscription \"projects/my-project/subscriptions/my-sub\" :snapshot \"projects/my-project/snapshots/my-snap\"})

Pitfalls:
  - Only one of :time or :snapshot may be specified in the request, not both.
  - Both the subscription and the snapshot must belong to the same topic.

Arities:
  1 arg:
    (gcp.pubsub/seek <cmd>)
    (gcp.pubsub/seek <request>)
  2 args:
    (gcp.pubsub/seek <client> <request>)
    (gcp.pubsub/seek <subscriptionName> <snapshotName>)
    (gcp.pubsub/seek <subscriptionRef> <snapshotRef>)
    (gcp.pubsub/seek <subscriptionRef> <time>)
  3 args:
    (gcp.pubsub/seek <client> <subscriptionName> <snapshotName>)
    (gcp.pubsub/seek <client> <subscriptionRef> <snapshotRef>)
    (gcp.pubsub/seek <client> <subscriptionRef> <time>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek} (opt), :request :gcp.pubsub.v1/SeekRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <request>          :gcp.pubsub.v1/SeekRequest — Request for the `Seek` method.
  <snapshotName>     :gcp.pubsub.v1/SnapshotName
  <snapshotRef>      :gcp.pubsub.SubscriptionAdmin/snapshot-ref — A Pub/Sub snapshot reference as 'projects/{project}/snapshots/{snapshot}' or '{project}.{snapshot}'.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.
  <time>             :gcp.foreign.com.google.protobuf/Timestamp

Returns:
  :gcp.pubsub.v1/SeekResponse.

Examples:
  ;; Seek a subscription to a specific snapshot
  (gcp.pubsub/seek \"projects/my-project/subscriptions/my-sub\" \"projects/my-project/snapshots/my-snap\")
  ;; Seek a subscription to a specific timestamp
  (gcp.pubsub/seek nil {:subscription \"projects/my-project/subscriptions/my-sub\" :time {:seconds 1600000000 :nanos 0}})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'seek [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.protobuf/Timestamp {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/snapshot-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SeekRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SeekResponse {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SnapshotName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"seek\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/replay-overview
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionSeek-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSeek [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionSeek-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSeek [client request]))))
  ([client subscriptionName snapshotName]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionSeek-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSeek [client subscriptionName snapshotName])))))

(defn set-subscription-iam-policy
  "Sets the IAM access control policy on a Pub/Sub subscription, replacing any existing policy.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.pubsub/set-subscription-iam-policy \"my-project\" \"my-sub\" {:etag \"BwWWAh82660=\", :version 1, :bindings [{:role \"roles/pubsub.subscriber\", :members [\"serviceAccount:my-app@my-project.iam.gserviceaccount.com\"]}]})
  (gcp.pubsub/set-subscription-iam-policy \"projects/my-project/subscriptions/my-sub\" {:etag \"BwWWAh82660=\", :version 1})

Pitfalls:
  - Replaces the entire existing IAM policy on the subscription; does not perform a patch or merge.
  - Requires `pubsub.subscriptions.setIamPolicy` permission on the target subscription.

Arities:
  1 arg:
    (gcp.pubsub/set-subscription-iam-policy <cmd>)
    (gcp.pubsub/set-subscription-iam-policy <request>)
  2 args:
    (gcp.pubsub/set-subscription-iam-policy <client> <request>)
    (gcp.pubsub/set-subscription-iam-policy <subscriptionName> <policy>)
    (gcp.pubsub/set-subscription-iam-policy <subscriptionRef> <policy>)
  3 args:
    (gcp.pubsub/set-subscription-iam-policy <client> <subscriptionName> <policy>)
    (gcp.pubsub/set-subscription-iam-policy <client> <subscriptionRef> <policy>)
    (gcp.pubsub/set-subscription-iam-policy <project> <subscription> <policy>)
  4 args:
    (gcp.pubsub/set-subscription-iam-policy <client> <project> <subscription> <policy>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <policy>           :gcp.foreign.com.google.iam.v1/Policy
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set IAM policy on a subscription by project ID and subscription ID
  (gcp.pubsub/set-subscription-iam-policy \"my-project\" \"my-sub\"
    {:version 1
     :etag \"BwWWAh82660=\"
     :bindings [{:role \"roles/pubsub.subscriber\"
                 :members [\"serviceAccount:my-app@my-project.iam.gserviceaccount.com\"]}]})
  ;; => {:version 1, :etag \"BwWWAh82660=\", :bindings [{:role \"roles/pubsub.subscriber\", :members [\"serviceAccount:my-app@my-project.iam.gserviceaccount.com\"]}]}

See Also:
  Validate:     (gcp.pubsub/discover :validate 'set-subscription-iam-policy [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-subscription-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionSetIamPolicy-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionSetIamPolicy-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSetIamPolicy [client request]))))
  ([client subscriptionName policy]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionSetIamPolicy-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSetIamPolicy [client subscriptionName policy]))))
  ([client project subscription policy]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionSetIamPolicy-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSetIamPolicy [client project subscription policy])))))

(defn test-subscription-iam-permissions
  "Returns the IAM permissions that a caller has on the specified subscription. Returns an empty set if the subscription does not exist.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/test-subscription-iam-permissions \"projects/my-project/subscriptions/my-sub\" [\"pubsub.subscriptions.get\"])

Pitfalls:
  - Returns an empty set of permissions instead of a NOT_FOUND error if the subscription does not exist.

Arities:
  1 arg:
    (gcp.pubsub/test-subscription-iam-permissions <cmd>)
    (gcp.pubsub/test-subscription-iam-permissions <request>)
  2 args:
    (gcp.pubsub/test-subscription-iam-permissions <client> <request>)
    (gcp.pubsub/test-subscription-iam-permissions <subscriptionName> <permissions>)
    (gcp.pubsub/test-subscription-iam-permissions <subscriptionRef> <permissions>)
  3 args:
    (gcp.pubsub/test-subscription-iam-permissions <client> <subscriptionName> <permissions>)
    (gcp.pubsub/test-subscription-iam-permissions <client> <subscriptionRef> <permissions>)
    (gcp.pubsub/test-subscription-iam-permissions <project> <subscription> <permissions>)
  4 args:
    (gcp.pubsub/test-subscription-iam-permissions <client> <project> <subscription> <permissions>)

Parameters:
  <client>           :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>              :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt)}
  <permissions>      [:string ...]
  <project>          :gcp.pubsub.SubscriptionAdmin/project-id — A GCP project ID (non-empty string without '/').
  <request>          :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest
  <subscription>     :non-empty-string — Non-empty string.
  <subscriptionName> :gcp.pubsub.v1/SubscriptionName
  <subscriptionRef>  :gcp.pubsub.SubscriptionAdmin/subscription-ref — A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'.

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test IAM permissions for a subscription
  (gcp.pubsub/test-subscription-iam-permissions \"projects/my-project/subscriptions/my-sub\" [\"pubsub.subscriptions.get\"])

See Also:
  Validate:     (gcp.pubsub/discover :validate 'test-subscription-iam-permissions [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/subscription-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SubscriptionName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"test-subscription-iam-permissions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionTestIamPermissions-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionTestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionTestIamPermissions-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionTestIamPermissions [client request]))))
  ([client subscriptionName permissions]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionTestIamPermissions-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionTestIamPermissions [client subscriptionName permissions]))))
  ([client project subscription permissions]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionTestIamPermissions-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionTestIamPermissions [client project subscription permissions])))))

(defn update-snapshot
  "Updates an existing Pub/Sub snapshot using the specified update mask.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/update-snapshot {:snapshot {:name \"projects/my-project/snapshots/my-snapshot\"} :updateMask [\"expire_time\"]})
  (gcp.pubsub/update-snapshot nil {:snapshot {:name \"projects/my-project/snapshots/my-snapshot\"} :updateMask [\"expire_time\"]})

Arities:
  1 arg:
    (gcp.pubsub/update-snapshot <cmd>)
    (gcp.pubsub/update-snapshot <request>)
  2 args:
    (gcp.pubsub/update-snapshot <client> <request>)
    (gcp.pubsub/update-snapshot <snapshot> <updateMask>)
  3 args:
    (gcp.pubsub/update-snapshot <client> <snapshot> <updateMask>)

Parameters:
  <client>     :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate — {:op {:= :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate} (opt), :request :gcp.pubsub.v1/UpdateSnapshotRequest (opt), :snapshot :gcp.pubsub.v1/Snapshot (opt), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt), :updateMask \"not an instance of com.google.protobuf.FieldMask\" | [:sequential :string] (opt)}
  <request>    :gcp.pubsub.v1/UpdateSnapshotRequest — Request for the UpdateSnapshot method.
  <snapshot>   :gcp.pubsub.v1/Snapshot — A snapshot resource.
  <updateMask> [:fn {:error/message \"not an instance of com.google.protobuf.FieldMask\", :gcp/outer-type :scalar} (fn [v] (instance? com.google.protobuf.FieldMask v))] | [:non-empty-string ...]

Returns:
  :gcp.pubsub.v1/Snapshot.

Examples:
  (gcp.pubsub/update-snapshot
    {:snapshot {:name \"projects/my-project/snapshots/my-snapshot\"
                :labels {\"env\" \"prod\"}}
     :updateMask [\"labels\"]})
  ;; => {:name \"projects/my-project/snapshots/my-snapshot\", :labels {\"env\" \"prod\"}}

See Also:
  Validate:     (gcp.pubsub/discover :validate 'update-snapshot [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Snapshot {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/UpdateSnapshotRequest {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-snapshot\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/replay-overview
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotUpdate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotUpdate [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotUpdate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotUpdate [client request]))))
  ([client snapshot updateMask]
   (g/check-return! (:returns SubscriptionAdmin/SnapshotUpdate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotUpdate [client snapshot updateMask])))))

(defn update-subscription
  "Updates specified mutable fields of an existing Pub/Sub subscription using an update mask.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/update-subscription {:subscription {:name \"projects/my-project/subscriptions/my-sub\" :topic \"projects/my-project/topics/my-topic\" :ackDeadlineSeconds 20} :updateMask [\"ack_deadline_seconds\"]})
  (gcp.pubsub/update-subscription {:name \"projects/my-project/subscriptions/my-sub\" :topic \"projects/my-project/topics/my-topic\" :ackDeadlineSeconds 20} [\"ack_deadline_seconds\"])

Pitfalls:
  - Certain subscription properties, such as its topic, cannot be modified after creation.
  - The updateMask entries must use protobuf field names in snake_case (e.g., \"ack_deadline_seconds\").
  - The subscription map requires both :name and :topic even when updating other fields.

Arities:
  1 arg:
    (gcp.pubsub/update-subscription <cmd>)
    (gcp.pubsub/update-subscription <request>)
  2 args:
    (gcp.pubsub/update-subscription <client> <request>)
    (gcp.pubsub/update-subscription <subscription> <updateMask>)
  3 args:
    (gcp.pubsub/update-subscription <client> <subscription> <updateMask>)

Parameters:
  <client>       :gcp.pubsub.SubscriptionAdmin/client — A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client.
  <cmd>          :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate — {:op {:= :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate} (opt), :request :gcp.pubsub.v1/UpdateSubscriptionRequest (opt), :subscription :gcp.pubsub.v1/Subscription (opt), :subscriptionAdmin :gcp.pubsub.SubscriptionAdmin/client (opt), :updateMask \"not an instance of com.google.protobuf.FieldMask\" | [:sequential :string] (opt)}
  <request>      :gcp.pubsub.v1/UpdateSubscriptionRequest — Request for the UpdateSubscription method.
  <subscription> :gcp.pubsub.v1/Subscription — A subscription resource.
  <updateMask>   [:fn {:error/message \"not an instance of com.google.protobuf.FieldMask\", :gcp/outer-type :scalar} (fn [v] (instance? com.google.protobuf.FieldMask v))] | [:non-empty-string ...]

Returns:
  :gcp.pubsub.v1/Subscription.

Examples:
  ;; Update the acknowledgment deadline of a subscription
  (gcp.pubsub/update-subscription
    {:subscription {:name \"projects/my-project/subscriptions/my-sub\"
                    :topic \"projects/my-project/topics/my-topic\"
                    :ackDeadlineSeconds 30}
     :updateMask [\"ack_deadline_seconds\"]})
  ;; => {:name \"projects/my-project/subscriptions/my-sub\", :topic \"projects/my-project/topics/my-topic\", :ackDeadlineSeconds 30}

See Also:
  Validate:     (gcp.pubsub/discover :validate 'update-subscription [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SubscriptionAdmin/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Subscription {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/UpdateSubscriptionRequest {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate)
                (gcp.global/explain :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-subscription\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate}
  ([cmd]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionUpdate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionUpdate [cmd]))))
  ([client request]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionUpdate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionUpdate [client request]))))
  ([client subscription updateMask]
   (g/check-return! (:returns SubscriptionAdmin/SubscriptionUpdate-command)
                    (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionUpdate [client subscription updateMask])))))

#!----------------------------------------------------------------------------------------------------------------------
#! SCHEMA-ADMINISTRATION https://docs.cloud.google.com/pubsub/docs/schemas

(defn commit-schema
  "Commits a new schema revision to an existing schema.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/commit-schema \"projects/my-project/schemas/my-schema\" {:name \"projects/my-project/schemas/my-schema\" :type \"AVRO\" :definition \"{\\\"type\\\":\\\"record\\\",\\\"name\\\":\\\"User\\\",\\\"fields\\\":[{\\\"name\\\":\\\"name\\\",\\\"type\\\":\\\"string\\\"}]}\"})
  (gcp.pubsub/commit-schema \"my-project\" \"my-schema\" {:name \"projects/my-project/schemas/my-schema\" :type \"AVRO\" :definition \"{\\\"type\\\":\\\"record\\\",\\\"name\\\":\\\"User\\\",\\\"fields\\\":[{\\\"name\\\":\\\"name\\\",\\\"type\\\":\\\"string\\\"}]}\"})

Pitfalls:
  - The schema resource map passed as argument requires the :name field formatted as 'projects/{project}/schemas/{schema}'.

Arities:
  1 arg:
    (gcp.pubsub/commit-schema <cmd>)
    (gcp.pubsub/commit-schema <request>)
  2 args:
    (gcp.pubsub/commit-schema <client> <request>)
    (gcp.pubsub/commit-schema <schemaName> <schema>)
    (gcp.pubsub/commit-schema <schemaRef> <schema>)
  3 args:
    (gcp.pubsub/commit-schema <client> <schemaName> <schema>)
    (gcp.pubsub/commit-schema <client> <schemaRef> <schema>)
    (gcp.pubsub/commit-schema <project> <schemaId> <schema>)
  4 args:
    (gcp.pubsub/commit-schema <client> <project> <schemaId> <schema>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaCommit — {:op {:= :gcp.pubsub.SchemaService/SchemaCommit} (opt), :request :gcp.pubsub.v1/CommitSchemaRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.pubsub.v1/CommitSchemaRequest — Request for CommitSchema method.
  <schema>     :gcp.pubsub.v1/Schema — A schema resource.
  <schemaId>   :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  :gcp.pubsub.v1/Schema.

Examples:
  ;; Commit a new revision for a schema using a schema path reference
  (gcp.pubsub/commit-schema
    \"projects/my-project/schemas/my-schema\"
    {:name \"projects/my-project/schemas/my-schema\"
     :type \"AVRO\"
     :definition \"{\\\"type\\\":\\\"record\\\",\\\"name\\\":\\\"User\\\",\\\"fields\\\":[{\\\"name\\\":\\\"name\\\",\\\"type\\\":\\\"string\\\"}]}\"})
  ;; Commit a new schema revision specifying project ID and schema ID
  (gcp.pubsub/commit-schema
    \"my-project\"
    \"my-schema\"
    {:name \"projects/my-project/schemas/my-schema\"
     :type \"AVRO\"
     :definition \"{\\\"type\\\":\\\"record\\\",\\\"name\\\":\\\"User\\\",\\\"fields\\\":[{\\\"name\\\":\\\"name\\\",\\\"type\\\":\\\"string\\\"}]}\"})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'commit-schema [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaCommit {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/CommitSchemaRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaCommit)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaCommit <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"commit-schema\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaCommit}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaCommit-command)
                    (SchemaService/execute! (SchemaService/->SchemaCommit [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaCommit-command)
                    (SchemaService/execute! (SchemaService/->SchemaCommit [client request]))))
  ([client schemaName schema]
   (g/check-return! (:returns SchemaService/SchemaCommit-command)
                    (SchemaService/execute! (SchemaService/->SchemaCommit [client schemaName schema]))))
  ([client project schemaId schema]
   (g/check-return! (:returns SchemaService/SchemaCommit-command)
                    (SchemaService/execute! (SchemaService/->SchemaCommit [client project schemaId schema])))))

(defn create-schema
  "Creates a Pub/Sub schema within the specified project.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (str \"(gcp.pubsub/create-schema nil {:parent \\\"projects/my-project\\\" \" \":schema {:type \\\"AVRO\\\" :definition \\\"...\\\"} \" \":schemaId \\\"my-schema-id\\\"})\")

Pitfalls:
  - :schemaId becomes the final component of the resource name and must adhere to Pub/Sub naming constraints.
  - The schema's own 'name' field in the schema map is ignored; the name is derived from parent and schemaId.

Arities:
  1 arg:
    (gcp.pubsub/create-schema <cmd>)
    (gcp.pubsub/create-schema <request>)
  2 args:
    (gcp.pubsub/create-schema <client> <request>)
  3 args:
    (gcp.pubsub/create-schema <projectName> <schema> <schemaId>)
    (gcp.pubsub/create-schema <project> <schema> <schemaId>)
    (gcp.pubsub/create-schema <project:project-id> <schema> <schemaId>)
  4 args:
    (gcp.pubsub/create-schema <client> <projectName> <schema> <schemaId>)
    (gcp.pubsub/create-schema <client> <project> <schema> <schemaId>)
    (gcp.pubsub/create-schema <client> <project:project-id> <schema> <schemaId>)

Parameters:
  <client>      :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.SchemaService/SchemaCreate — {:op {:= :gcp.pubsub.SchemaService/SchemaCreate} (opt), :request :gcp.pubsub.v1/CreateSchemaRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>     :gcp.pubsub.SchemaService/project-path — A GCP project resource path in the form 'projects/{project}'.
                (in branches marked <project:project-id>: :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').)
  <projectName> :gcp.pubsub.v1/ProjectName
  <request>     :gcp.pubsub.v1/CreateSchemaRequest — Request for the CreateSchema method.
  <schema>      :gcp.pubsub.v1/Schema — A schema resource.
  <schemaId>    :non-empty-string — Non-empty string.

Returns:
  :gcp.pubsub.v1/Schema.

See Also:
  Validate:     (gcp.pubsub/discover :validate 'create-schema [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaCreate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-path {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/CreateSchemaRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ProjectName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaCreate)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-schema\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaCreate}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaCreate-command)
                    (SchemaService/execute! (SchemaService/->SchemaCreate [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaCreate-command)
                    (SchemaService/execute! (SchemaService/->SchemaCreate [client request]))))
  ([projectName schema schemaId]
   (g/check-return! (:returns SchemaService/SchemaCreate-command)
                    (SchemaService/execute! (SchemaService/->SchemaCreate [projectName schema schemaId]))))
  ([client projectName schema schemaId]
   (g/check-return! (:returns SchemaService/SchemaCreate-command)
                    (SchemaService/execute! (SchemaService/->SchemaCreate [client projectName schema schemaId])))))

(defn delete-schema
  "Deletes a Pub/Sub schema by name or resource reference.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.pubsub/delete-schema \"projects/my-project/schemas/my-schema\")
  (gcp.pubsub/delete-schema \"my-project\" \"my-schema\")

Arities:
  1 arg:
    (gcp.pubsub/delete-schema <cmd>)
    (gcp.pubsub/delete-schema <request>)
    (gcp.pubsub/delete-schema <schemaName>)
    (gcp.pubsub/delete-schema <schemaRef>)
  2 args:
    (gcp.pubsub/delete-schema <client> <request>)
    (gcp.pubsub/delete-schema <client> <schemaName>)
    (gcp.pubsub/delete-schema <client> <schemaRef>)
    (gcp.pubsub/delete-schema <project> <schema>)
  3 args:
    (gcp.pubsub/delete-schema <client> <project> <schema>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaDelete — {:op {:= :gcp.pubsub.SchemaService/SchemaDelete} (opt), :request :gcp.pubsub.SchemaService/DeleteSchemaRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.pubsub.SchemaService/DeleteSchemaRequest — Request for the `DeleteSchema` method.
  <schema>     :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  nil.

Examples:
  ;; Delete a schema by its full resource path string
  (gcp.pubsub/delete-schema \"projects/my-project/schemas/my-schema\")
  ;; Delete a schema using separate project and schema identifiers
  (gcp.pubsub/delete-schema \"my-project\" \"my-schema\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'delete-schema [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/DeleteSchemaRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaDelete {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaDelete)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-schema\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaDelete}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaDelete-command)
                    (SchemaService/execute! (SchemaService/->SchemaDelete [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaDelete-command)
                    (SchemaService/execute! (SchemaService/->SchemaDelete [client request]))))
  ([client project schema]
   (g/check-return! (:returns SchemaService/SchemaDelete-command)
                    (SchemaService/execute! (SchemaService/->SchemaDelete [client project schema])))))

(defn delete-schema-revision
  "Deletes a specific schema revision.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.pubsub/delete-schema-revision \"projects/my-project/schemas/my-schema\" \"c7cfa2a8\")
  (gcp.pubsub/delete-schema-revision \"my-project\" \"my-schema\" \"c7cfa2a8\")

Arities:
  1 arg:
    (gcp.pubsub/delete-schema-revision <cmd>)
    (gcp.pubsub/delete-schema-revision <request>)
  2 args:
    (gcp.pubsub/delete-schema-revision <client> <request>)
    (gcp.pubsub/delete-schema-revision <schemaName> <revisionId>)
    (gcp.pubsub/delete-schema-revision <schemaRef> <revisionId>)
  3 args:
    (gcp.pubsub/delete-schema-revision <client> <schemaName> <revisionId>)
    (gcp.pubsub/delete-schema-revision <client> <schemaRef> <revisionId>)
    (gcp.pubsub/delete-schema-revision <project> <schema> <revisionId>)
  4 args:
    (gcp.pubsub/delete-schema-revision <client> <project> <schema> <revisionId>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaDeleteRevision — {:op {:= :gcp.pubsub.SchemaService/SchemaDeleteRevision} (opt), :request :gcp.pubsub.SchemaService/DeleteSchemaRevisionRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.pubsub.SchemaService/DeleteSchemaRevisionRequest — Request for the `DeleteSchemaRevision` method.
  <revisionId> :non-empty-string — Non-empty string.
  <schema>     :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  :gcp.pubsub.v1/Schema.

Examples:
  ;; Delete a specific schema revision using schema reference and revision ID
  (gcp.pubsub/delete-schema-revision \"projects/my-project/schemas/my-schema\" \"c7cfa2a8\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'delete-schema-revision [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/DeleteSchemaRevisionRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaDeleteRevision {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaDeleteRevision)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaDeleteRevision <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-schema-revision\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaDeleteRevision}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaDeleteRevision-command)
                    (SchemaService/execute! (SchemaService/->SchemaDeleteRevision [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaDeleteRevision-command)
                    (SchemaService/execute! (SchemaService/->SchemaDeleteRevision [client request]))))
  ([client schemaName revisionId]
   (g/check-return! (:returns SchemaService/SchemaDeleteRevision-command)
                    (SchemaService/execute! (SchemaService/->SchemaDeleteRevision [client schemaName revisionId]))))
  ([client project schema revisionId]
   (g/check-return! (:returns SchemaService/SchemaDeleteRevision-command)
                    (SchemaService/execute! (SchemaService/->SchemaDeleteRevision [client project schema revisionId])))))

(defn get-schema
  "Gets a Pub/Sub schema by name or resource reference.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/get-schema \"projects/my-project/schemas/my-schema\")
  (gcp.pubsub/get-schema \"my-project\" \"my-schema\")

Arities:
  1 arg:
    (gcp.pubsub/get-schema <cmd>)
    (gcp.pubsub/get-schema <request>)
    (gcp.pubsub/get-schema <schemaName>)
    (gcp.pubsub/get-schema <schemaRef>)
  2 args:
    (gcp.pubsub/get-schema <client> <request>)
    (gcp.pubsub/get-schema <client> <schemaName>)
    (gcp.pubsub/get-schema <client> <schemaRef>)
    (gcp.pubsub/get-schema <project> <schema>)
  3 args:
    (gcp.pubsub/get-schema <client> <project> <schema>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaGet — {:op {:= :gcp.pubsub.SchemaService/SchemaGet} (opt), :request :gcp.pubsub.SchemaService/GetSchemaRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.pubsub.SchemaService/GetSchemaRequest — Request for the GetSchema method.
  <schema>     :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  :gcp.pubsub.v1/Schema or nil.

Examples:
  ;; Get schema with default settings
  (gcp.pubsub/get-schema \"projects/my-project/schemas/my-schema\")
  ;; Get schema with specific view and client
  (gcp.pubsub/get-schema nil {:name \"projects/my-project/schemas/my-schema\" :view \"BASIC\"})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'get-schema [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/GetSchemaRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaGet {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaGet)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-schema\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaGet}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaGet-command)
                    (SchemaService/execute! (SchemaService/->SchemaGet [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaGet-command)
                    (SchemaService/execute! (SchemaService/->SchemaGet [client request]))))
  ([client project schema]
   (g/check-return! (:returns SchemaService/SchemaGet-command)
                    (SchemaService/execute! (SchemaService/->SchemaGet [client project schema])))))

(defn get-schema-iam-policy
  "Gets the access control policy for a Pub/Sub schema. Returns an empty policy if the resource exists and has no policy set.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/get-schema-iam-policy \"projects/my-project/schemas/my-schema\")
  (gcp.pubsub/get-schema-iam-policy \"my-project\" \"my-schema\")

Arities:
  1 arg:
    (gcp.pubsub/get-schema-iam-policy <cmd>)
    (gcp.pubsub/get-schema-iam-policy <request>)
    (gcp.pubsub/get-schema-iam-policy <schemaName>)
    (gcp.pubsub/get-schema-iam-policy <schemaRef>)
  2 args:
    (gcp.pubsub/get-schema-iam-policy <client> <request>)
    (gcp.pubsub/get-schema-iam-policy <client> <schemaName>)
    (gcp.pubsub/get-schema-iam-policy <client> <schemaRef>)
    (gcp.pubsub/get-schema-iam-policy <project> <schema>)
  3 args:
    (gcp.pubsub/get-schema-iam-policy <client> <project> <schema>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaGetIamPolicy — {:op {:= :gcp.pubsub.SchemaService/SchemaGetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <schema>     :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy using a schema reference string
  (gcp.pubsub/get-schema-iam-policy \"projects/my-project/schemas/my-schema\")
  ;; Get IAM policy using project and schema strings with a client
  (gcp.pubsub/get-schema-iam-policy nil \"my-project\" \"my-schema\")

See Also:
  Validate:     (gcp.pubsub/discover :validate 'get-schema-iam-policy [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaGetIamPolicy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaGetIamPolicy)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaGetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-schema-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaGetIamPolicy}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaGetIamPolicy-command)
                    (SchemaService/execute! (SchemaService/->SchemaGetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaGetIamPolicy-command)
                    (SchemaService/execute! (SchemaService/->SchemaGetIamPolicy [client request]))))
  ([client project schema]
   (g/check-return! (:returns SchemaService/SchemaGetIamPolicy-command)
                    (SchemaService/execute! (SchemaService/->SchemaGetIamPolicy [client project schema])))))

(defn list-schema-revisions
  "Lists all schema revisions for the named schema.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.pubsub/list-schema-revisions \"projects/my-project/schemas/my-schema\")
  (gcp.pubsub/list-schema-revisions \"my-project\" \"my-schema\")

Arities:
  1 arg:
    (gcp.pubsub/list-schema-revisions <cmd>)
    (gcp.pubsub/list-schema-revisions <request>)
    (gcp.pubsub/list-schema-revisions <schemaName>)
    (gcp.pubsub/list-schema-revisions <schemaRef>)
  2 args:
    (gcp.pubsub/list-schema-revisions <client> <request>)
    (gcp.pubsub/list-schema-revisions <client> <schemaName>)
    (gcp.pubsub/list-schema-revisions <client> <schemaRef>)
    (gcp.pubsub/list-schema-revisions <project> <schema>)
  3 args:
    (gcp.pubsub/list-schema-revisions <client> <project> <schema>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaListRevisions — {:op {:= :gcp.pubsub.SchemaService/SchemaListRevisions} (opt), :request :gcp.pubsub.SchemaService/ListSchemaRevisionsRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.pubsub.SchemaService/ListSchemaRevisionsRequest — Request for the `ListSchemaRevisions` method.
  <schema>     :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  lazy-seq of :gcp.pubsub.v1/Schema.

Examples:
  ;; List all schema revisions for a schema reference
  (gcp.pubsub/list-schema-revisions \"projects/my-project/schemas/my-schema\")
  ;; List schema revisions with a request map
  (gcp.pubsub/list-schema-revisions {:name \"projects/my-project/schemas/my-schema\" :view \"FULL\"})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'list-schema-revisions [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/ListSchemaRevisionsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaListRevisions {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaListRevisions)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaListRevisions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-schema-revisions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaListRevisions}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaListRevisions-command)
                    (SchemaService/execute! (SchemaService/->SchemaListRevisions [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaListRevisions-command)
                    (SchemaService/execute! (SchemaService/->SchemaListRevisions [client request]))))
  ([client project schema]
   (g/check-return! (:returns SchemaService/SchemaListRevisions-command)
                    (SchemaService/execute! (SchemaService/->SchemaListRevisions [client project schema])))))

(defn list-schemas
  "Lists schemas in a specified GCP project.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.pubsub/list-schemas \"projects/my-project-id\")
  (gcp.pubsub/list-schemas {:parent \"projects/my-project-id\", :view \"FULL\"})

Pitfalls:
  - The default BASIC view returns only schema name and type; set :view to \"FULL\" to include schema definitions.
  - Returns a paged iterable response rather than a standard Clojure vector or seq.

Arities:
  1 arg:
    (gcp.pubsub/list-schemas <cmd>)
    (gcp.pubsub/list-schemas <request>)
    (gcp.pubsub/list-schemas <projectName>)
    (gcp.pubsub/list-schemas <project>)
    (gcp.pubsub/list-schemas <project:project-id>)
  2 args:
    (gcp.pubsub/list-schemas <client> <request>)
    (gcp.pubsub/list-schemas <client> <projectName>)
    (gcp.pubsub/list-schemas <client> <project>)
    (gcp.pubsub/list-schemas <client> <project:project-id>)

Parameters:
  <client>      :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.SchemaService/SchemaList — {:op {:= :gcp.pubsub.SchemaService/SchemaList} (opt), :request :gcp.pubsub.v1/ListSchemasRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>     :gcp.pubsub.SchemaService/project-path — A GCP project resource path in the form 'projects/{project}'.
                (in branches marked <project:project-id>: :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').)
  <projectName> :gcp.pubsub.v1/ProjectName
  <request>     :gcp.pubsub.v1/ListSchemasRequest — Request for the `ListSchemas` method.

Returns:
  lazy-seq of :gcp.pubsub.v1/Schema.

Examples:
  ;; List schemas in a project using a project path string
  (gcp.pubsub/list-schemas \"projects/my-project-id\")
  ;; List schemas with complete definitions using a request map
  (gcp.pubsub/list-schemas {:parent \"projects/my-project-id\", :view \"FULL\", :pageSize 50})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'list-schemas [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaList {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-path {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ListSchemasRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ProjectName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaList)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-schemas\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaList}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaList-command)
                    (SchemaService/execute! (SchemaService/->SchemaList [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaList-command)
                    (SchemaService/execute! (SchemaService/->SchemaList [client request])))))

(defn rollback-schema
  "Creates a new schema revision that is a copy of the provided revision ID.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.pubsub/rollback-schema \"projects/my-project/schemas/my-schema\" \"c7cfa2a8\")
  (gcp.pubsub/rollback-schema {:name \"projects/my-project/schemas/my-schema\" :revisionId \"c7cfa2a8\"})

Arities:
  1 arg:
    (gcp.pubsub/rollback-schema <cmd>)
    (gcp.pubsub/rollback-schema <request>)
  2 args:
    (gcp.pubsub/rollback-schema <client> <request>)
    (gcp.pubsub/rollback-schema <schemaName> <revisionId>)
    (gcp.pubsub/rollback-schema <schemaRef> <revisionId>)
  3 args:
    (gcp.pubsub/rollback-schema <client> <schemaName> <revisionId>)
    (gcp.pubsub/rollback-schema <client> <schemaRef> <revisionId>)
    (gcp.pubsub/rollback-schema <project> <schema> <revisionId>)
  4 args:
    (gcp.pubsub/rollback-schema <client> <project> <schema> <revisionId>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaRollback — {:op {:= :gcp.pubsub.SchemaService/SchemaRollback} (opt), :request :gcp.pubsub.SchemaService/RollbackSchemaRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.pubsub.SchemaService/RollbackSchemaRequest — Request for the `RollbackSchema` method.
  <revisionId> :non-empty-string — Non-empty string.
  <schema>     :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  :gcp.pubsub.v1/Schema.

Examples:
  ;; Roll back a schema to a specific revision using schema reference and revision ID
  (gcp.pubsub/rollback-schema \"projects/my-project/schemas/my-schema\" \"c7cfa2a8\")
  ;; Roll back using an explicit request map
  (gcp.pubsub/rollback-schema {:name \"projects/my-project/schemas/my-schema\" :revisionId \"c7cfa2a8\"})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'rollback-schema [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/RollbackSchemaRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaRollback {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaRollback)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaRollback <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"rollback-schema\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaRollback}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaRollback-command)
                    (SchemaService/execute! (SchemaService/->SchemaRollback [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaRollback-command)
                    (SchemaService/execute! (SchemaService/->SchemaRollback [client request]))))
  ([client schemaName revisionId]
   (g/check-return! (:returns SchemaService/SchemaRollback-command)
                    (SchemaService/execute! (SchemaService/->SchemaRollback [client schemaName revisionId]))))
  ([client project schema revisionId]
   (g/check-return! (:returns SchemaService/SchemaRollback-command)
                    (SchemaService/execute! (SchemaService/->SchemaRollback [client project schema revisionId])))))

(defn set-schema-iam-policy
  "Sets the IAM access control policy on a Pub/Sub schema resource, replacing any existing policy.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.pubsub/set-schema-iam-policy \"projects/my-project/schemas/my-schema\" {:version 1, :etag \"etag\"})
  (gcp.pubsub/set-schema-iam-policy \"my-project\" \"my-schema\" {:version 1, :etag \"etag\"})

Pitfalls:
  - Destructive operation: replaces the entire existing IAM policy for the target schema.
  - Include the current :etag in the policy to prevent concurrent update conflicts.

Arities:
  1 arg:
    (gcp.pubsub/set-schema-iam-policy <cmd>)
    (gcp.pubsub/set-schema-iam-policy <request>)
  2 args:
    (gcp.pubsub/set-schema-iam-policy <client> <request>)
    (gcp.pubsub/set-schema-iam-policy <schemaName> <policy>)
    (gcp.pubsub/set-schema-iam-policy <schemaRef> <policy>)
  3 args:
    (gcp.pubsub/set-schema-iam-policy <client> <schemaName> <policy>)
    (gcp.pubsub/set-schema-iam-policy <client> <schemaRef> <policy>)
    (gcp.pubsub/set-schema-iam-policy <project> <schema> <policy>)
  4 args:
    (gcp.pubsub/set-schema-iam-policy <client> <project> <schema> <policy>)

Parameters:
  <client>     :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>        :gcp.pubsub.SchemaService/SchemaSetIamPolicy — {:op {:= :gcp.pubsub.SchemaService/SchemaSetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <policy>     :gcp.foreign.com.google.iam.v1/Policy
  <project>    :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>    :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest
  <schema>     :non-empty-string — Non-empty string.
  <schemaName> :gcp.pubsub.v1/SchemaName
  <schemaRef>  :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set IAM policy on a schema using a schema reference string
  (gcp.pubsub/set-schema-iam-policy \"projects/my-project/schemas/my-schema\" {:version 1, :etag \"etag\", :bindings [{:role \"roles/viewer\", :members [\"user:alice@example.com\"]}]})
  ;; Set IAM policy on a schema using project ID and schema name
  (gcp.pubsub/set-schema-iam-policy \"my-project\" \"my-schema\" {:version 1, :etag \"etag\"})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'set-schema-iam-policy [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaSetIamPolicy {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaSetIamPolicy)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaSetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-schema-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaSetIamPolicy}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaSetIamPolicy-command)
                    (SchemaService/execute! (SchemaService/->SchemaSetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaSetIamPolicy-command)
                    (SchemaService/execute! (SchemaService/->SchemaSetIamPolicy [client request]))))
  ([client schemaName policy]
   (g/check-return! (:returns SchemaService/SchemaSetIamPolicy-command)
                    (SchemaService/execute! (SchemaService/->SchemaSetIamPolicy [client schemaName policy]))))
  ([client project schema policy]
   (g/check-return! (:returns SchemaService/SchemaSetIamPolicy-command)
                    (SchemaService/execute! (SchemaService/->SchemaSetIamPolicy [client project schema policy])))))

(defn test-schema-iam-permissions
  "Tests whether the caller has the specified IAM permissions on a Pub/Sub schema.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/test-schema-iam-permissions \"projects/my-project/schemas/my-schema\" [\"pubsub.schemas.get\"])

Pitfalls:
  - Returns an empty set of permissions rather than a NOT_FOUND error if the resource does not exist.

Arities:
  1 arg:
    (gcp.pubsub/test-schema-iam-permissions <cmd>)
    (gcp.pubsub/test-schema-iam-permissions <request>)
  2 args:
    (gcp.pubsub/test-schema-iam-permissions <client> <request>)
    (gcp.pubsub/test-schema-iam-permissions <schemaName> <permissions>)
    (gcp.pubsub/test-schema-iam-permissions <schemaRef> <permissions>)
  3 args:
    (gcp.pubsub/test-schema-iam-permissions <client> <schemaName> <permissions>)
    (gcp.pubsub/test-schema-iam-permissions <client> <schemaRef> <permissions>)
    (gcp.pubsub/test-schema-iam-permissions <project> <schema> <permissions>)
  4 args:
    (gcp.pubsub/test-schema-iam-permissions <client> <project> <schema> <permissions>)

Parameters:
  <client>      :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.SchemaService/SchemaTestIamPermissions — {:op {:= :gcp.pubsub.SchemaService/SchemaTestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <permissions> [:string ...]
  <project>     :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').
  <request>     :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest
  <schema>      :non-empty-string — Non-empty string.
  <schemaName>  :gcp.pubsub.v1/SchemaName
  <schemaRef>   :gcp.pubsub.SchemaService/schema-ref — A Pub/Sub schema reference as 'projects/{project}/schemas/{schema}' or '{project}.{schema}'.

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test IAM permissions for a schema reference
  (gcp.pubsub/test-schema-iam-permissions \"projects/my-project/schemas/my-schema\" [\"pubsub.schemas.get\"])

See Also:
  Validate:     (gcp.pubsub/discover :validate 'test-schema-iam-permissions [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaTestIamPermissions {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/schema-ref {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/SchemaName {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaTestIamPermissions)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaTestIamPermissions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"test-schema-iam-permissions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaTestIamPermissions}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaTestIamPermissions-command)
                    (SchemaService/execute! (SchemaService/->SchemaTestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaTestIamPermissions-command)
                    (SchemaService/execute! (SchemaService/->SchemaTestIamPermissions [client request]))))
  ([client schemaName permissions]
   (g/check-return! (:returns SchemaService/SchemaTestIamPermissions-command)
                    (SchemaService/execute! (SchemaService/->SchemaTestIamPermissions [client schemaName permissions]))))
  ([client project schema permissions]
   (g/check-return! (:returns SchemaService/SchemaTestIamPermissions-command)
                    (SchemaService/execute! (SchemaService/->SchemaTestIamPermissions [client project schema permissions])))))

(defn validate-message
  "Validates a message against a Pub/Sub schema.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/validate-message {:parent \"projects/my-project\" :message \"test-message\" :name \"projects/my-project/schemas/my-schema\"})
  (gcp.pubsub/validate-message nil {:parent \"projects/my-project\" :message \"test-message\" :name \"projects/my-project/schemas/my-schema\"})

Arities:
  1 arg:
    (gcp.pubsub/validate-message <cmd>)
    (gcp.pubsub/validate-message <request>)
  2 args:
    (gcp.pubsub/validate-message <client> <request>)

Parameters:
  <client>  :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.pubsub.SchemaService/MessageValidate — {:op {:= :gcp.pubsub.SchemaService/MessageValidate} (opt), :request :gcp.pubsub.v1/ValidateMessageRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <request> :gcp.pubsub.v1/ValidateMessageRequest — Request for the `ValidateMessage` method.

Returns:
  :gcp.pubsub.v1/ValidateMessageResponse.

Examples:
  ;; Validate a message against an existing schema by name
  (gcp.pubsub/validate-message {:parent \"projects/my-project\" :message \"test-message\" :name \"projects/my-project/schemas/my-schema\"})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'validate-message [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/MessageValidate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ValidateMessageRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ValidateMessageResponse {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/MessageValidate)
                (gcp.global/explain :gcp.pubsub.SchemaService/MessageValidate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"validate-message\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/MessageValidate}
  ([cmd]
   (g/check-return! (:returns SchemaService/MessageValidate-command)
                    (SchemaService/execute! (SchemaService/->MessageValidate [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/MessageValidate-command)
                    (SchemaService/execute! (SchemaService/->MessageValidate [client request])))))

(defn validate-schema
  "Validates a Pub/Sub schema within the specified project.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.pubsub/validate-schema \"projects/my-project-id\" {:name \"projects/my-project-id/schemas/my-schema\" :type \"AVRO\" :definition \"{\\\"type\\\":\\\"record\\\",\\\"name\\\":\\\"Valid\\\",\\\"fields\\\":[]}\"})
  (gcp.pubsub/validate-schema nil {:parent \"projects/my-project-id\" :schema {:name \"projects/my-project-id/schemas/my-schema\" :type \"AVRO\" :definition \"{\\\"type\\\":\\\"record\\\",\\\"name\\\":\\\"Valid\\\",\\\"fields\\\":[]}\"}})

Arities:
  1 arg:
    (gcp.pubsub/validate-schema <cmd>)
    (gcp.pubsub/validate-schema <request>)
  2 args:
    (gcp.pubsub/validate-schema <client> <request>)
    (gcp.pubsub/validate-schema <projectName> <schema>)
    (gcp.pubsub/validate-schema <project> <schema>)
    (gcp.pubsub/validate-schema <project:project-id> <schema>)
  3 args:
    (gcp.pubsub/validate-schema <client> <projectName> <schema>)
    (gcp.pubsub/validate-schema <client> <project> <schema>)
    (gcp.pubsub/validate-schema <client> <project:project-id> <schema>)

Parameters:
  <client>      :gcp.pubsub.SchemaService/client — A SchemaServiceClient instance, SchemaServiceSettings map/instance, or nil for the default client.
  <cmd>         :gcp.pubsub.SchemaService/SchemaValidate — {:op {:= :gcp.pubsub.SchemaService/SchemaValidate} (opt), :request :gcp.pubsub.v1/ValidateSchemaRequest (req), :schemaService :gcp.pubsub.SchemaService/client (opt)}
  <project>     :gcp.pubsub.SchemaService/project-path — A GCP project resource path in the form 'projects/{project}'.
                (in branches marked <project:project-id>: :gcp.pubsub.SchemaService/project-id — A GCP project ID (non-empty string without '/').)
  <projectName> :gcp.pubsub.v1/ProjectName
  <request>     :gcp.pubsub.v1/ValidateSchemaRequest — Request for the `ValidateSchema` method.
  <schema>      :gcp.pubsub.v1/Schema — A schema resource.

Returns:
  :gcp.pubsub.v1/ValidateSchemaResponse.

Examples:
  ;; Validate an Avro schema in a project
  (gcp.pubsub/validate-schema \"projects/my-project-id\" {:name \"projects/my-project-id/schemas/my-schema\" :type \"AVRO\" :definition \"{\\\"type\\\":\\\"record\\\",\\\"name\\\":\\\"Valid\\\",\\\"fields\\\":[]}\"})

See Also:
  Validate:     (gcp.pubsub/discover :validate 'validate-schema [...])
  Schemas:      (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/SchemaValidate {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/client {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-id {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.SchemaService/project-path {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ProjectName {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/Schema {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ValidateSchemaRequest {:depth 2})
                (gcp.pubsub/discover :schema :gcp.pubsub.v1/ValidateSchemaResponse {:depth 2})
                (gcp.global/get-schema :gcp.pubsub.SchemaService/SchemaValidate)
                (gcp.global/explain :gcp.pubsub.SchemaService/SchemaValidate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"validate-schema\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/pubsub/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.pubsub.SchemaService/SchemaValidate}
  ([cmd]
   (g/check-return! (:returns SchemaService/SchemaValidate-command)
                    (SchemaService/execute! (SchemaService/->SchemaValidate [cmd]))))
  ([client request]
   (g/check-return! (:returns SchemaService/SchemaValidate-command)
                    (SchemaService/execute! (SchemaService/->SchemaValidate [client request]))))
  ([client projectName schema]
   (g/check-return! (:returns SchemaService/SchemaValidate-command)
                    (SchemaService/execute! (SchemaService/->SchemaValidate [client projectName schema])))))
