;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListAnywhereCachesRequest
  {:doc
     "<pre>\nRequest message for ListAnywhereCaches.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListAnywhereCachesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListAnywhereCachesRequest"
   :gcp.dev/certification
     {:base-seed 1797180001063
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797180001063 :standard 1797180001064 :stress 1797180001065}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:40:02.239452213Z"}}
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
  {:post [(global/strict! :gcp.storage.control.v2/ListAnywhereCachesRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg)}
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg))
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for ListAnywhereCaches.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListAnywhereCachesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListAnywhereCachesRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nMaximum number of caches to return in a single response.\nThe service will use this parameter or 1,000 items, whichever is smaller.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nMaximum number of caches to return in a single response.\nThe service will use this parameter or 1,000 items, whichever is smaller.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nA previously-returned page token representing part of the larger set of\nresults to view.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nA previously-returned page token representing part of the larger set of\nresults to view.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The bucket to which this cache belongs.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The bucket to which this cache belongs.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListAnywhereCachesRequest"
                          {:gcp.storage.control.v2/ListAnywhereCachesRequest
                             schema})