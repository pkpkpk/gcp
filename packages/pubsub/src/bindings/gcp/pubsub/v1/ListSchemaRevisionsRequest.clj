;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ListSchemaRevisionsRequest
  {:doc
     "<pre>\nRequest for the `ListSchemaRevisions` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ListSchemaRevisionsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ListSchemaRevisionsRequest"
   :gcp.dev/certification
     {:base-seed 1797003982782
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003982782 :standard 1797003982783 :stress 1797003982784}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:23.774739699Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ListSchemaRevisionsRequest
            ListSchemaRevisionsRequest$Builder SchemaView]))

(declare from-edn to-edn)

(defn ^ListSchemaRevisionsRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ListSchemaRevisionsRequest arg :from-edn)
  (let [builder (ListSchemaRevisionsRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :view))
      (.setView builder (SchemaView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^ListSchemaRevisionsRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/ListSchemaRevisionsRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg))
      (.getView arg) (assoc :view (.name (.getView arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `ListSchemaRevisions` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ListSchemaRevisionsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ListSchemaRevisionsRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the schema to list revisions for.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the schema to list revisions for.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of revisions to return per page.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nThe maximum number of revisions to return per page.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe page token, received from a previous ListSchemaRevisions call.\nProvide this to retrieve the subsequent page.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nThe page token, received from a previous ListSchemaRevisions call.\nProvide this to retrieve the subsequent page.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :getter-doc
       "<pre>\nThe set of Schema fields to return in the response. If not set, returns\nSchemas with `name` and `type`, but not `definition`. Set to `FULL` to\nretrieve all fields.\n</pre>\n\n<code>.google.pubsub.v1.SchemaView view = 2;</code>\n\n@return The view.",
     :setter-doc
       "<pre>\nThe set of Schema fields to return in the response. If not set, returns\nSchemas with `name` and `type`, but not `definition`. Set to `FULL` to\nretrieve all fields.\n</pre>\n\n<code>.google.pubsub.v1.SchemaView view = 2;</code>\n\n@param value The view to set.\n@return This builder for chaining."}
    [:enum {:closed true} "SCHEMA_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.pubsub.v1.ListSchemaRevisionsRequest"
                          {:gcp.pubsub.v1/ListSchemaRevisionsRequest schema})