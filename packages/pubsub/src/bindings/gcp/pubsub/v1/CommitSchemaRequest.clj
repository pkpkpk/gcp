;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CommitSchemaRequest
  {:doc
     "<pre>\nRequest for CommitSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CommitSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.CommitSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798407969109
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407969109 :standard 1798407969110 :stress 1798407969111}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:46:18.238694720Z"}}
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