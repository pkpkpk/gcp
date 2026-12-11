;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteSchemaRevisionRequest
  {:doc
     "<pre>\nRequest for the `DeleteSchemaRevision` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSchemaRevisionRequest}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.pubsub.v1.DeleteSchemaRevisionRequest"
   :gcp.dev/certification
     {:base-seed 1797003938407
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003938407 :standard 1797003938408 :stress 1797003938409}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:39.405975285Z"}}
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
  {:post
     [(global/strict! :gcp.pubsub.v1/DeleteSchemaRevisionRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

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