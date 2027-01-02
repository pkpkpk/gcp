;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RenameFolderRequest
  {:doc
     "Request message for RenameFolder. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n\nProtobuf type `google.storage.control.v2.RenameFolderRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.RenameFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798842901668
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901668 :standard 1798842901669 :stress 1798842901670}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.673587138Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 RenameFolderRequest
            RenameFolderRequest$Builder]))

(declare from-edn to-edn)

(defn ^RenameFolderRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/RenameFolderRequest arg :from-edn)
  (let [builder (RenameFolderRequest/newBuilder)]
    (when (some? (get arg :destinationFolderId))
      (.setDestinationFolderId builder (get arg :destinationFolderId)))
    (when (some? (get arg :ifMetagenerationMatch))
      (.setIfMetagenerationMatch builder
                                 (long (get arg :ifMetagenerationMatch))))
    (when (some? (get arg :ifMetagenerationNotMatch))
      (.setIfMetagenerationNotMatch builder
                                    (long (get arg :ifMetagenerationNotMatch))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^RenameFolderRequest arg]
  (when arg
    (let [res (cond-> {:destinationFolderId (.getDestinationFolderId arg),
                       :name (.getName arg)}
                (.hasIfMetagenerationMatch arg)
                  (assoc :ifMetagenerationMatch (.getIfMetagenerationMatch arg))
                (.hasIfMetagenerationNotMatch arg)
                  (assoc :ifMetagenerationNotMatch
                    (.getIfMetagenerationNotMatch arg))
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/RenameFolderRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for RenameFolder. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n\nProtobuf type `google.storage.control.v2.RenameFolderRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/RenameFolderRequest}
   [:destinationFolderId
    {:doc
       "Required. The destination folder ID, e.g. `foo/bar/`.\n\n`string destination_folder_id = 8 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:ifMetagenerationMatch
    {:optional true,
     :doc
       "Makes the operation only succeed conditional on whether the source\nfolder's current metageneration matches the given value.\n\n`optional int64 if_metageneration_match = 4;`"}
    :i64]
   [:ifMetagenerationNotMatch
    {:optional true,
     :doc
       "Makes the operation only succeed conditional on whether the source\nfolder's current metageneration does not match the given value.\n\n`optional int64 if_metageneration_not_match = 5;`"}
    :i64]
   [:name
    {:doc
       "Required. Name of the source folder being renamed.\nFormat: `projects/{project}/buckets/{bucket}/folders/{folder}`\n\n`string name = 7 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n\n`string request_id = 6 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.RenameFolderRequest"
                          {:gcp.storage.control.v2/RenameFolderRequest schema})