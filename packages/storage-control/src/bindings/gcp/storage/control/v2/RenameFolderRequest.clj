;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RenameFolderRequest
  {:doc
     "<pre>\nRequest message for RenameFolder. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.RenameFolderRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.RenameFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798637270426
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270426 :standard 1798637270427 :stress 1798637270428}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.431112530Z"}}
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
      "<pre>\nRequest message for RenameFolder. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.RenameFolderRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/RenameFolderRequest}
   [:destinationFolderId
    {:getter-doc
       "<pre>\nRequired. The destination folder ID, e.g. `foo/bar/`.\n</pre>\n\n<code>string destination_folder_id = 8 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The destinationFolderId.",
     :setter-doc
       "<pre>\nRequired. The destination folder ID, e.g. `foo/bar/`.\n</pre>\n\n<code>string destination_folder_id = 8 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The destinationFolderId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:ifMetagenerationMatch
    {:optional true,
     :getter-doc
       "<pre>\nMakes the operation only succeed conditional on whether the source\nfolder's current metageneration matches the given value.\n</pre>\n\n<code>optional int64 if_metageneration_match = 4;</code>\n\n@return The ifMetagenerationMatch.",
     :setter-doc
       "<pre>\nMakes the operation only succeed conditional on whether the source\nfolder's current metageneration matches the given value.\n</pre>\n\n<code>optional int64 if_metageneration_match = 4;</code>\n\n@param value The ifMetagenerationMatch to set.\n@return This builder for chaining."}
    :i64]
   [:ifMetagenerationNotMatch
    {:optional true,
     :getter-doc
       "<pre>\nMakes the operation only succeed conditional on whether the source\nfolder's current metageneration does not match the given value.\n</pre>\n\n<code>optional int64 if_metageneration_not_match = 5;</code>\n\n@return The ifMetagenerationNotMatch.",
     :setter-doc
       "<pre>\nMakes the operation only succeed conditional on whether the source\nfolder's current metageneration does not match the given value.\n</pre>\n\n<code>optional int64 if_metageneration_not_match = 5;</code>\n\n@param value The ifMetagenerationNotMatch to set.\n@return This builder for chaining."}
    :i64]
   [:name
    {:getter-doc
       "<pre>\nRequired. Name of the source folder being renamed.\nFormat: `projects/{project}/buckets/{bucket}/folders/{folder}`\n</pre>\n\n<code>\nstring name = 7 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. Name of the source folder being renamed.\nFormat: `projects/{project}/buckets/{bucket}/folders/{folder}`\n</pre>\n\n<code>\nstring name = 7 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 6 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 6 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.RenameFolderRequest"
                          {:gcp.storage.control.v2/RenameFolderRequest schema})