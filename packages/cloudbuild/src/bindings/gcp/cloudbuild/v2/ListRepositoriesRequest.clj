;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.ListRepositoriesRequest
  {:doc
     "Message for requesting list of Repositories.\n\nProtobuf type `google.devtools.cloudbuild.v2.ListRepositoriesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.ListRepositoriesRequest"
   :gcp.dev/certification
     {:base-seed 1798854188812
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188812 :standard 1798854188813 :stress 1798854188814}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.818293012Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 ListRepositoriesRequest
            ListRepositoriesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListRepositoriesRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/ListRepositoriesRequest arg :from-edn)
  (let [builder (ListRepositoriesRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListRepositoriesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.cloudbuild.v2/ListRepositoriesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for requesting list of Repositories.\n\nProtobuf type `google.devtools.cloudbuild.v2.ListRepositoriesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/ListRepositoriesRequest}
   [:filter
    {:optional true,
     :doc
       "A filter expression that filters resources listed in the response.\nExpressions must follow API improvement proposal\n[AIP-160](https://google.aip.dev/160). e.g.\n`remote_uri:\"https://github.com*\"`.\n\n`string filter = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc "Number of results to return in the list.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken {:optional true, :doc "Page start.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent, which owns this collection of Repositories.\nFormat: `projects/*/locations/*/connections/*`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.ListRepositoriesRequest"
                          {:gcp.cloudbuild.v2/ListRepositoriesRequest schema})