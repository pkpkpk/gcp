;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.ListConnectionsRequest
  {:doc
     "Message for requesting list of Connections.\n\nProtobuf type `google.devtools.cloudbuild.v2.ListConnectionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.ListConnectionsRequest"
   :gcp.dev/certification
     {:base-seed 1798854187416
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187416 :standard 1798854187417 :stress 1798854187418}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.421155899Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 ListConnectionsRequest
            ListConnectionsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListConnectionsRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/ListConnectionsRequest arg :from-edn)
  (let [builder (ListConnectionsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListConnectionsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.cloudbuild.v2/ListConnectionsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for requesting list of Connections.\n\nProtobuf type `google.devtools.cloudbuild.v2.ListConnectionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/ListConnectionsRequest}
   [:pageSize
    {:optional true,
     :doc "Number of results to return in the list.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken {:optional true, :doc "Page start.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent, which owns this collection of Connections.\nFormat: `projects/*/locations/*`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.ListConnectionsRequest"
                          {:gcp.cloudbuild.v2/ListConnectionsRequest schema})