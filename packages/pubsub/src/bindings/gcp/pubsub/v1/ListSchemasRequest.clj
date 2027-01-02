;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ListSchemasRequest
  {:doc
     "Request for the `ListSchemas` method.\n\nProtobuf type `google.pubsub.v1.ListSchemasRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ListSchemasRequest"
   :gcp.dev/certification
     {:base-seed 1798842879674
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879674 :standard 1798842879675 :stress 1798842879676}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.679398900Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ListSchemasRequest ListSchemasRequest$Builder
            SchemaView]))

(declare from-edn to-edn)

(defn ^ListSchemasRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ListSchemasRequest arg :from-edn)
  (let [builder (ListSchemasRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :view))
      (.setView builder (SchemaView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^ListSchemasRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.pubsub.v1/ListSchemasRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the `ListSchemas` method.\n\nProtobuf type `google.pubsub.v1.ListSchemasRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ListSchemasRequest}
   [:pageSize
    {:optional true,
     :doc "Maximum number of schemas to return.\n\n`int32 page_size = 3;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The value returned by the last `ListSchemasResponse`; indicates that\nthis is a continuation of a prior `ListSchemas` call, and that the\nsystem should return the next page of data.\n\n`string page_token = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The name of the project in which to list schemas.\nFormat is `projects/{project-id}`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :doc
       "The set of Schema fields to return in the response. If not set, returns\nSchemas with `name` and `type`, but not `definition`. Set to `FULL` to\nretrieve all fields.\n\n`.google.pubsub.v1.SchemaView view = 2;`"}
    [:enum {:closed true} "SCHEMA_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.pubsub.v1.ListSchemasRequest"
                          {:gcp.pubsub.v1/ListSchemasRequest schema})