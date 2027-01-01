;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CreateSchemaRequest
  {:doc
     "<pre>\nRequest for the CreateSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CreateSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.CreateSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798637202669
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637202669 :standard 1798637202670 :stress 1798637202671}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:42.788583714Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :schema (Schema/to-edn (.getSchema arg))}
                (some->> (.getSchemaId arg)
                         (not= ""))
                  (assoc :schemaId (.getSchemaId arg)))]
      (global/strict! :gcp.pubsub.v1/CreateSchemaRequest res :to-edn)
      res)))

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