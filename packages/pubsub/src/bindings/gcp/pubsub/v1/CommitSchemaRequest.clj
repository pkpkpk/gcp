;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CommitSchemaRequest
  {:doc
     "<pre>\nRequest for CommitSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CommitSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.CommitSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1797003976955
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003976955 :standard 1797003976956 :stress 1797003976957}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:18.046915665Z"}}
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.Schema :as Schema])
  (:import [com.google.pubsub.v1 CommitSchemaRequest
            CommitSchemaRequest$Builder]))

(declare from-edn to-edn)

(defn ^CommitSchemaRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/CommitSchemaRequest arg :from-edn)
  (let [builder (CommitSchemaRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :schema))
      (.setSchema builder (Schema/from-edn (get arg :schema))))
    (.build builder)))

(defn to-edn
  [^CommitSchemaRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/CommitSchemaRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg), :schema (Schema/to-edn (.getSchema arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for CommitSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CommitSchemaRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/CommitSchemaRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the schema we are revising.\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the schema we are revising.\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:getter-doc
       "<pre>\nRequired. The schema revision to commit.\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The schema.",
     :setter-doc
       "<pre>\nRequired. The schema revision to commit.\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 2 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.pubsub.v1/Schema]])

(global/include-registry! "gcp.pubsub.v1.CommitSchemaRequest"
                          {:gcp.pubsub.v1/CommitSchemaRequest schema})