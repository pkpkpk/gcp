;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListManagedFoldersRequest
  {:doc
     "Request message for ListManagedFolders.\n\nProtobuf type `google.storage.control.v2.ListManagedFoldersRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListManagedFoldersRequest"
   :gcp.dev/certification
     {:base-seed 1798842902597
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902597 :standard 1798842902598 :stress 1798842902599}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.602181148Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 ListManagedFoldersRequest
            ListManagedFoldersRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListManagedFoldersRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListManagedFoldersRequest
                  arg
                  :from-edn)
  (let [builder (ListManagedFoldersRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :prefix)) (.setPrefix builder (get arg :prefix)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^ListManagedFoldersRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (some->> (.getPrefix arg)
                         (not= ""))
                  (assoc :prefix (.getPrefix arg))
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/ListManagedFoldersRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for ListManagedFolders.\n\nProtobuf type `google.storage.control.v2.ListManagedFoldersRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListManagedFoldersRequest}
   [:pageSize
    {:optional true,
     :doc
       "Optional. Maximum number of managed folders to return in a single response.\nThe service will use this parameter or 1,000 items, whichever is smaller.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A previously-returned page token representing part of the larger\nset of results to view.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. Name of the bucket this managed folder belongs to.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:prefix
    {:optional true,
     :doc
       "Optional. Filter results to match managed folders with name starting with\nthis prefix.\n\n`string prefix = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 5 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListManagedFoldersRequest"
                          {:gcp.storage.control.v2/ListManagedFoldersRequest
                             schema})