;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListFoldersRequest
  {:doc
     "Request message for ListFolders. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n\nProtobuf type `google.storage.control.v2.ListFoldersRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListFoldersRequest"
   :gcp.dev/certification
     {:base-seed 1798842901547
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901547 :standard 1798842901548 :stress 1798842901549}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.554153400Z"}}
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
      "Request message for ListFolders. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n\nProtobuf type `google.storage.control.v2.ListFoldersRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListFoldersRequest}
   [:delimiter
    {:optional true,
     :doc
       "Optional. If set, returns results in a directory-like mode. The results\nwill only include folders that either exactly match the above prefix, or\nare one level below the prefix. The only supported value is '/'.\n\n`string delimiter = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:lexicographicEnd
    {:optional true,
     :doc
       "Optional. Filter results to folders whose names are lexicographically\nbefore lexicographic_end. If lexicographic_start is also set, the folders\nlisted have names between lexicographic_start (inclusive) and\nlexicographic_end (exclusive).\n\n`string lexicographic_end = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:lexicographicStart
    {:optional true,
     :doc
       "Optional. Filter results to folders whose names are lexicographically equal\nto or after lexicographic_start. If lexicographic_end is also set, the\nfolders listed have names between lexicographic_start (inclusive) and\nlexicographic_end (exclusive).\n\n`string lexicographic_start = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. Maximum number of folders to return in a single response. The\nservice will use this parameter or 1,000 items, whichever is smaller.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A previously-returned page token representing part of the larger\nset of results to view.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. Name of the bucket in which to look for folders. The bucket must\nbe a hierarchical namespace enabled bucket.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:prefix
    {:optional true,
     :doc
       "Optional. Filter results to folders whose names begin with this prefix.\nIf set, the value must either be an empty string or end with a '/'.\n\n`string prefix = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 9 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListFoldersRequest"
                          {:gcp.storage.control.v2/ListFoldersRequest schema})