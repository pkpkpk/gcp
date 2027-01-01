;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListFoldersRequest
  {:doc
     "<pre>\nRequest message for ListFolders. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListFoldersRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListFoldersRequest"
   :gcp.dev/certification
     {:base-seed 1798637270332
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270332 :standard 1798637270333 :stress 1798637270334}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.337874481Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 ListFoldersRequest
            ListFoldersRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListFoldersRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListFoldersRequest arg :from-edn)
  (let [builder (ListFoldersRequest/newBuilder)]
    (when (some? (get arg :delimiter))
      (.setDelimiter builder (get arg :delimiter)))
    (when (some? (get arg :lexicographicEnd))
      (.setLexicographicEnd builder (get arg :lexicographicEnd)))
    (when (some? (get arg :lexicographicStart))
      (.setLexicographicStart builder (get arg :lexicographicStart)))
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
  [^ListFoldersRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getDelimiter arg)
                         (not= ""))
                  (assoc :delimiter (.getDelimiter arg))
                (some->> (.getLexicographicEnd arg)
                         (not= ""))
                  (assoc :lexicographicEnd (.getLexicographicEnd arg))
                (some->> (.getLexicographicStart arg)
                         (not= ""))
                  (assoc :lexicographicStart (.getLexicographicStart arg))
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
      (global/strict! :gcp.storage.control.v2/ListFoldersRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for ListFolders. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListFoldersRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListFoldersRequest}
   [:delimiter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, returns results in a directory-like mode. The results\nwill only include folders that either exactly match the above prefix, or\nare one level below the prefix. The only supported value is '/'.\n</pre>\n\n<code>string delimiter = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The delimiter.",
     :setter-doc
       "<pre>\nOptional. If set, returns results in a directory-like mode. The results\nwill only include folders that either exactly match the above prefix, or\nare one level below the prefix. The only supported value is '/'.\n</pre>\n\n<code>string delimiter = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The delimiter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:lexicographicEnd
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Filter results to folders whose names are lexicographically\nbefore lexicographic_end. If lexicographic_start is also set, the folders\nlisted have names between lexicographic_start (inclusive) and\nlexicographic_end (exclusive).\n</pre>\n\n<code>string lexicographic_end = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The lexicographicEnd.",
     :setter-doc
       "<pre>\nOptional. Filter results to folders whose names are lexicographically\nbefore lexicographic_end. If lexicographic_start is also set, the folders\nlisted have names between lexicographic_start (inclusive) and\nlexicographic_end (exclusive).\n</pre>\n\n<code>string lexicographic_end = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The lexicographicEnd to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:lexicographicStart
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Filter results to folders whose names are lexicographically equal\nto or after lexicographic_start. If lexicographic_end is also set, the\nfolders listed have names between lexicographic_start (inclusive) and\nlexicographic_end (exclusive).\n</pre>\n\n<code>string lexicographic_start = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The lexicographicStart.",
     :setter-doc
       "<pre>\nOptional. Filter results to folders whose names are lexicographically equal\nto or after lexicographic_start. If lexicographic_end is also set, the\nfolders listed have names between lexicographic_start (inclusive) and\nlexicographic_end (exclusive).\n</pre>\n\n<code>string lexicographic_start = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The lexicographicStart to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Maximum number of folders to return in a single response. The\nservice will use this parameter or 1,000 items, whichever is smaller.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. Maximum number of folders to return in a single response. The\nservice will use this parameter or 1,000 items, whichever is smaller.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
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
       "<pre>\nRequired. Name of the bucket in which to look for folders. The bucket must\nbe a hierarchical namespace enabled bucket.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. Name of the bucket in which to look for folders. The bucket must\nbe a hierarchical namespace enabled bucket.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:prefix
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Filter results to folders whose names begin with this prefix.\nIf set, the value must either be an empty string or end with a '/'.\n</pre>\n\n<code>string prefix = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The prefix.",
     :setter-doc
       "<pre>\nOptional. Filter results to folders whose names begin with this prefix.\nIf set, the value must either be an empty string or end with a '/'.\n</pre>\n\n<code>string prefix = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The prefix to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 9 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 9 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListFoldersRequest"
                          {:gcp.storage.control.v2/ListFoldersRequest schema})