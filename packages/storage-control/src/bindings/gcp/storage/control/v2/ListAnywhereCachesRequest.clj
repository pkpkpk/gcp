;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListAnywhereCachesRequest
  {:doc
     "Request message for ListAnywhereCaches.\n\nProtobuf type `google.storage.control.v2.ListAnywhereCachesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListAnywhereCachesRequest"
   :gcp.dev/certification
     {:base-seed 1798842902754
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902754 :standard 1798842902755 :stress 1798842902756}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.759442245Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 ListAnywhereCachesRequest
            ListAnywhereCachesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListAnywhereCachesRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListAnywhereCachesRequest
                  arg
                  :from-edn)
  (let [builder (ListAnywhereCachesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^ListAnywhereCachesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/ListAnywhereCachesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for ListAnywhereCaches.\n\nProtobuf type `google.storage.control.v2.ListAnywhereCachesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListAnywhereCachesRequest}
   [:pageSize
    {:optional true,
     :doc
       "Maximum number of caches to return in a single response.\nThe service will use this parameter or 1,000 items, whichever is smaller.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "A previously-returned page token representing part of the larger set of\nresults to view.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The bucket to which this cache belongs.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListAnywhereCachesRequest"
                          {:gcp.storage.control.v2/ListAnywhereCachesRequest
                             schema})