;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CreateSnapshotRequest
  {:doc
     "<pre>\nRequest for the `CreateSnapshot` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CreateSnapshotRequest}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.pubsub.v1.CreateSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1798637204407
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204407 :standard 1798637204408 :stress 1798637204409}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.421084456Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 CreateSnapshotRequest
            CreateSnapshotRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateSnapshotRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/CreateSnapshotRequest arg :from-edn)
  (let [builder (CreateSnapshotRequest/newBuilder)]
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (when (seq (get arg :tags))
      (.putAllTags builder (global/stringify-keys (get arg :tags))))
    (.build builder)))

(defn to-edn
  [^CreateSnapshotRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg),
                       :subscription (.getSubscription arg)}
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (seq (.getTagsMap arg))
                  (assoc :tags (global/keywordize-keys (.getTagsMap arg))))]
      (global/strict! :gcp.pubsub.v1/CreateSnapshotRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `CreateSnapshot` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CreateSnapshotRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/CreateSnapshotRequest}
   [:labels
    {:optional true,
     :getter-doc
       "<pre>\nOptional. See [Creating and managing\nlabels](https://cloud.google.com/pubsub/docs/labels).\n</pre>\n\n<code>map&lt;string, string&gt; labels = 3 [(.google.api.field_behavior) = OPTIONAL];</code>",
     :setter-doc
       "<pre>\nOptional. See [Creating and managing\nlabels](https://cloud.google.com/pubsub/docs/labels).\n</pre>\n\n<code>map&lt;string, string&gt; labels = 3 [(.google.api.field_behavior) = OPTIONAL];</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:name
    {:getter-doc
       "<pre>\nRequired. User-provided name for this snapshot. If the name is not provided\nin the request, the server will assign a random name for this snapshot on\nthe same project as the subscription. Note that for REST API requests, you\nmust specify a name.  See the [resource name\nrules](https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names).\nFormat is `projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. User-provided name for this snapshot. If the name is not provided\nin the request, the server will assign a random name for this snapshot on\nthe same project as the subscription. Note that for REST API requests, you\nmust specify a name.  See the [resource name\nrules](https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names).\nFormat is `projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:subscription
    {:getter-doc
       "<pre>\nRequired. The subscription whose backlog the snapshot retains.\nSpecifically, the created snapshot is guaranteed to retain:\n(a) The existing backlog on the subscription. More precisely, this is\ndefined as the messages in the subscription's backlog that are\nunacknowledged upon the successful completion of the\n`CreateSnapshot` request; as well as:\n(b) Any messages published to the subscription's topic following the\nsuccessful completion of the CreateSnapshot request.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The subscription.",
     :setter-doc
       "<pre>\nRequired. The subscription whose backlog the snapshot retains.\nSpecifically, the created snapshot is guaranteed to retain:\n(a) The existing backlog on the subscription. More precisely, this is\ndefined as the messages in the subscription's backlog that are\nunacknowledged upon the successful completion of the\n`CreateSnapshot` request; as well as:\n(b) Any messages published to the subscription's topic following the\nsuccessful completion of the CreateSnapshot request.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The subscription to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Input only. Immutable. Tag keys/values directly bound to this\nresource. For example:\n\"123/environment\": \"production\",\n\"123/costCenter\": \"marketing\"\nSee\nhttps://{$universe.dns_names.final_documentation_domain}/pubsub/docs/tags\nfor more information on using tags with Pub/Sub resources.\n</pre>\n\n<code>\nmap&lt;string, string&gt; tags = 4 [(.google.api.field_behavior) = INPUT_ONLY, (.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Input only. Immutable. Tag keys/values directly bound to this\nresource. For example:\n\"123/environment\": \"production\",\n\"123/costCenter\": \"marketing\"\nSee\nhttps://{$universe.dns_names.final_documentation_domain}/pubsub/docs/tags\nfor more information on using tags with Pub/Sub resources.\n</pre>\n\n<code>\nmap&lt;string, string&gt; tags = 4 [(.google.api.field_behavior) = INPUT_ONLY, (.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.pubsub.v1.CreateSnapshotRequest"
                          {:gcp.pubsub.v1/CreateSnapshotRequest schema})