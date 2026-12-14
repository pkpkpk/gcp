;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListManagedFoldersRequest
  {:doc
     "<pre>\nRequest message for ListManagedFolders.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListManagedFoldersRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListManagedFoldersRequest"
   :gcp.dev/certification
     {:base-seed 1797180012595
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797180012595 :standard 1797180012596 :stress 1797180012597}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:40:13.794831044Z"}}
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
  {:post [(global/strict! :gcp.storage.control.v2/ListManagedFoldersRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg)}
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg))
      (some->> (.getPrefix arg)
               (not= ""))
        (assoc :prefix (.getPrefix arg))
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for ListManagedFolders.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListManagedFoldersRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListManagedFoldersRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Maximum number of managed folders to return in a single response.\nThe service will use this parameter or 1,000 items, whichever is smaller.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. Maximum number of managed folders to return in a single response.\nThe service will use this parameter or 1,000 items, whichever is smaller.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A previously-returned page token representing part of the larger\nset of results to view.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A previously-returned page token representing part of the larger\nset of results to view.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. Name of the bucket this managed folder belongs to.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. Name of the bucket this managed folder belongs to.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:prefix
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Filter results to match managed folders with name starting with\nthis prefix.\n</pre>\n\n<code>string prefix = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The prefix.",
     :setter-doc
       "<pre>\nOptional. Filter results to match managed folders with name starting with\nthis prefix.\n</pre>\n\n<code>string prefix = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The prefix to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 5 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 5 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListManagedFoldersRequest"
                          {:gcp.storage.control.v2/ListManagedFoldersRequest
                             schema})