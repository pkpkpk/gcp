;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ListWorkerPoolsRequest
  {:doc
     "Request to list `WorkerPool`s.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListWorkerPoolsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ListWorkerPoolsRequest"
   :gcp.dev/certification
     {:base-seed 1798854182731
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854182731 :standard 1798854182732 :stress 1798854182733}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:02.737890979Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ListWorkerPoolsRequest
            ListWorkerPoolsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListWorkerPoolsRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ListWorkerPoolsRequest arg :from-edn)
  (let [builder (ListWorkerPoolsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListWorkerPoolsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.cloudbuild.v1/ListWorkerPoolsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to list `WorkerPool`s.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListWorkerPoolsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ListWorkerPoolsRequest}
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of `WorkerPool`s to return. The service may return\nfewer than this value. If omitted, the server will use a sensible default.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "A page token, received from a previous `ListWorkerPools` call. Provide this\nto retrieve the subsequent page.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent of the collection of `WorkerPools`.\nFormat: `projects/{project}/locations/{location}`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.ListWorkerPoolsRequest"
                          {:gcp.cloudbuild.v1/ListWorkerPoolsRequest schema})