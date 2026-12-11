;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CreateSnapshotRequest
  {:doc
     "<pre>\nRequest for the `CreateSnapshot` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CreateSnapshotRequest}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.pubsub.v1.CreateSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1797003974186
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003974186 :standard 1797003974187 :stress 1797003974188}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:15.154997532Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 CreateSnapshotRequest
            CreateSnapshotRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateSnapshotRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/CreateSnapshotRequest arg :from-edn)
  (let [builder (CreateSnapshotRequest/newBuilder)]
    (when (seq (get arg :labels))
      (.putAllLabels
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :labels))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (when (seq (get arg :tags))
      (.putAllTags builder
                   (into {} (map (fn [[k v]] [(name k) v])) (get arg :tags))))
    (.build builder)))

(defn to-edn
  [^CreateSnapshotRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/CreateSnapshotRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg), :subscription (.getSubscription arg)}
      (seq (.getLabelsMap arg))
        (assoc :labels
          (into {} (map (fn [[k v]] [(keyword k) v])) (.getLabelsMap arg)))
      (seq (.getTagsMap arg))
        (assoc :tags
          (into {} (map (fn [[k v]] [(keyword k) v])) (.getTagsMap arg))))))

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