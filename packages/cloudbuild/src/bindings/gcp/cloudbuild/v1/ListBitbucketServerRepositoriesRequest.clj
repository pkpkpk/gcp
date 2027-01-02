;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ListBitbucketServerRepositoriesRequest
  {:doc
     "RPC request object accepted by ListBitbucketServerRepositories RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListBitbucketServerRepositoriesRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.ListBitbucketServerRepositoriesRequest"
   :gcp.dev/certification
     {:base-seed 1798854187278
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187278 :standard 1798854187279 :stress 1798854187280}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.283220621Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ListBitbucketServerRepositoriesRequest
            ListBitbucketServerRepositoriesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListBitbucketServerRepositoriesRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest
                  arg
                  :from-edn)
  (let [builder (ListBitbucketServerRepositoriesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListBitbucketServerRepositoriesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by ListBitbucketServerRepositories RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.ListBitbucketServerRepositoriesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest}
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of configs to return. The service may return fewer than\nthis value.\nThe maximum value is 1000; values above 1000 will be coerced to 1000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "A page token, received from a previous\n`ListBitbucketServerRepositoriesRequest` call. Provide this to retrieve\nthe subsequent page.\n\nWhen paginating, all other parameters provided to\n`ListBitbucketServerConfigsRequest` must match the call that provided the\npage token.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. Name of the parent resource.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.cloudbuild.v1.ListBitbucketServerRepositoriesRequest"
  {:gcp.cloudbuild.v1/ListBitbucketServerRepositoriesRequest schema})