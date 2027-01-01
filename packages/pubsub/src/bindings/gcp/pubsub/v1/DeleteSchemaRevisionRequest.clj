;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteSchemaRevisionRequest
  {:doc
     "<pre>\nRequest for the `DeleteSchemaRevision` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSchemaRevisionRequest}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.pubsub.v1.DeleteSchemaRevisionRequest"
   :gcp.dev/certification
     {:base-seed 1798637203022
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203022 :standard 1798637203023 :stress 1798637203024}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.025396836Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DeleteSchemaRevisionRequest
            DeleteSchemaRevisionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteSchemaRevisionRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DeleteSchemaRevisionRequest arg :from-edn)
  (let [builder (DeleteSchemaRevisionRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteSchemaRevisionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.pubsub.v1/DeleteSchemaRevisionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `DeleteSchemaRevision` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSchemaRevisionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DeleteSchemaRevisionRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the schema revision to be deleted, with a revision ID\nexplicitly included.\n\nExample: `projects/123/schemas/my-schema&#64;c7cfa2a8`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the schema revision to be deleted, with a revision ID\nexplicitly included.\n\nExample: `projects/123/schemas/my-schema&#64;c7cfa2a8`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DeleteSchemaRevisionRequest"
                          {:gcp.pubsub.v1/DeleteSchemaRevisionRequest schema})