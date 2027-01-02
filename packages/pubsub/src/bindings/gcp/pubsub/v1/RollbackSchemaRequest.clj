;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.RollbackSchemaRequest
  {:doc
     "Request for the `RollbackSchema` method.\n\nProtobuf type `google.pubsub.v1.RollbackSchemaRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.RollbackSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798842878230
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842878230 :standard 1798842878231 :stress 1798842878232}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:38.234001996Z"}}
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
      "Request for the `RollbackSchema` method.\n\nProtobuf type `google.pubsub.v1.RollbackSchemaRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/RollbackSchemaRequest}
   [:name
    {:doc
       "Required. The schema being rolled back with revision id.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:revisionId
    {:doc
       "Required. The revision ID to roll back to.\nIt must be a revision of the same schema.\n\nExample: c7cfa2a8\n\n`string revision_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.RollbackSchemaRequest"
                          {:gcp.pubsub.v1/RollbackSchemaRequest schema})