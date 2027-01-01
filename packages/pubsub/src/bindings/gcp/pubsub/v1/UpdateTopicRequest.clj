;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateTopicRequest
  {:doc
     "<pre>\nRequest for the UpdateTopic method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateTopicRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateTopicRequest"
   :gcp.dev/certification
     {:base-seed 1798637204538
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204538 :standard 1798637204539 :stress 1798637204540}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.631056072Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.pubsub.v1.Topic :as Topic])
  (:import [com.google.protobuf FieldMask]
           [com.google.pubsub.v1 UpdateTopicRequest
            UpdateTopicRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateTopicRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/UpdateTopicRequest arg :from-edn)
  (let [builder (UpdateTopicRequest/newBuilder)]
    (when (some? (get arg :topic))
      (.setTopic builder (Topic/from-edn (get arg :topic))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateTopicRequest arg]
  (when arg
    (let [res (cond-> {:topic (Topic/to-edn (.getTopic arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))})]
      (global/strict! :gcp.pubsub.v1/UpdateTopicRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the UpdateTopic method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateTopicRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/UpdateTopicRequest}
   [:topic
    {:getter-doc
       "<pre>\nRequired. The updated topic object.\n</pre>\n\n<code>.google.pubsub.v1.Topic topic = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The topic.",
     :setter-doc
       "<pre>\nRequired. The updated topic object.\n</pre>\n\n<code>.google.pubsub.v1.Topic topic = 1 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.pubsub.v1/Topic]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. Indicates which fields in the provided topic to update. Must be\nspecified and non-empty. Note that if `update_mask` contains\n\"message_storage_policy\" but the `message_storage_policy` is not set in\nthe `topic` provided above, then the updated value is determined by the\npolicy configured at the project or organization level.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. Indicates which fields in the provided topic to update. Must be\nspecified and non-empty. Note that if `update_mask` contains\n\"message_storage_policy\" but the `message_storage_policy` is not set in\nthe `topic` provided above, then the updated value is determined by the\npolicy configured at the project or organization level.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.pubsub.v1.UpdateTopicRequest"
                          {:gcp.pubsub.v1/UpdateTopicRequest schema})