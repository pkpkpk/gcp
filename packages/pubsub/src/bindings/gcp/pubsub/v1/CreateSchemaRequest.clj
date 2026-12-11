;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CreateSchemaRequest
  {:doc
     "<pre>\nRequest for the CreateSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CreateSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.CreateSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1797003927047
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003927047 :standard 1797003927048 :stress 1797003927049}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:28.100663993Z"}}
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.Schema :as Schema])
  (:import [com.google.pubsub.v1 CreateSchemaRequest
            CreateSchemaRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateSchemaRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/CreateSchemaRequest arg :from-edn)
  (let [builder (CreateSchemaRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :schema))
      (.setSchema builder (Schema/from-edn (get arg :schema))))
    (when (some? (get arg :schemaId))
      (.setSchemaId builder (get arg :schemaId)))
    (.build builder)))

(defn to-edn
  [^CreateSchemaRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/CreateSchemaRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg), :schema (Schema/to-edn (.getSchema arg))}
      (some->> (.getSchemaId arg)
               (not= ""))
        (assoc :schemaId (.getSchemaId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the CreateSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CreateSchemaRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/CreateSchemaRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the project in which to create the schema.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the project in which to create the schema.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:getter-doc
       "<pre>\nRequired. The schema object to create.\n\nThis schema's `name` parameter is ignored. The schema object returned\nby CreateSchema will have a `name` made using the given `parent` and\n`schema_id`.\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The schema.",
     :setter-doc
       "<pre>\nRequired. The schema object to create.\n\nThis schema's `name` parameter is ignored. The schema object returned\nby CreateSchema will have a `name` made using the given `parent` and\n`schema_id`.\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 2 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.pubsub.v1/Schema]
   [:schemaId
    {:optional true,
     :getter-doc
       "<pre>\nThe ID to use for the schema, which will become the final component of\nthe schema's resource name.\n\nSee https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names for\nresource name constraints.\n</pre>\n\n<code>string schema_id = 3;</code>\n\n@return The schemaId.",
     :setter-doc
       "<pre>\nThe ID to use for the schema, which will become the final component of\nthe schema's resource name.\n\nSee https://cloud.google.com/pubsub/docs/pubsub-basics#resource_names for\nresource name constraints.\n</pre>\n\n<code>string schema_id = 3;</code>\n\n@param value The schemaId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.CreateSchemaRequest"
                          {:gcp.pubsub.v1/CreateSchemaRequest schema})