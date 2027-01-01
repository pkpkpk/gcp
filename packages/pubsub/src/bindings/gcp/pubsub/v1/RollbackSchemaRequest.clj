;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.RollbackSchemaRequest
  {:doc
     "<pre>\nRequest for the `RollbackSchema` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.RollbackSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.RollbackSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798637202946
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637202946 :standard 1798637202947 :stress 1798637202948}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:42.950291366Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 RollbackSchemaRequest
            RollbackSchemaRequest$Builder]))

(declare from-edn to-edn)

(defn ^RollbackSchemaRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/RollbackSchemaRequest arg :from-edn)
  (let [builder (RollbackSchemaRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :revisionId))
      (.setRevisionId builder (get arg :revisionId)))
    (.build builder)))

(defn to-edn
  [^RollbackSchemaRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg), :revisionId (.getRevisionId arg)})]
      (global/strict! :gcp.pubsub.v1/RollbackSchemaRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `RollbackSchema` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.RollbackSchemaRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/RollbackSchemaRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The schema being rolled back with revision id.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The schema being rolled back with revision id.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:revisionId
    {:getter-doc
       "<pre>\nRequired. The revision ID to roll back to.\nIt must be a revision of the same schema.\n\nExample: c7cfa2a8\n</pre>\n\n<code>string revision_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The revisionId.",
     :setter-doc
       "<pre>\nRequired. The revision ID to roll back to.\nIt must be a revision of the same schema.\n\nExample: c7cfa2a8\n</pre>\n\n<code>string revision_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The revisionId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.RollbackSchemaRequest"
                          {:gcp.pubsub.v1/RollbackSchemaRequest schema})