;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ListSchemaRevisionsRequest
  {:doc
     "Request for the `ListSchemaRevisions` method.\n\nProtobuf type `google.pubsub.v1.ListSchemaRevisionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ListSchemaRevisionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842880471
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842880471 :standard 1798842880472 :stress 1798842880473}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:40.477470764Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.pubsub.v1/ListSchemaRevisionsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the `ListSchemaRevisions` method.\n\nProtobuf type `google.pubsub.v1.ListSchemaRevisionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ListSchemaRevisionsRequest}
   [:name
    {:doc
       "Required. The name of the schema to list revisions for.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of revisions to return per page.\n\n`int32 page_size = 3;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The page token, received from a previous ListSchemaRevisions call.\nProvide this to retrieve the subsequent page.\n\n`string page_token = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :doc
       "The set of Schema fields to return in the response. If not set, returns\nSchemas with `name` and `type`, but not `definition`. Set to `FULL` to\nretrieve all fields.\n\n`.google.pubsub.v1.SchemaView view = 2;`"}
    [:enum {:closed true} "SCHEMA_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.pubsub.v1.ListSchemaRevisionsRequest"
                          {:gcp.pubsub.v1/ListSchemaRevisionsRequest schema})