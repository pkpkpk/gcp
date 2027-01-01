;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RenameFolderMetadata
  {:doc
     "<pre>\nMessage returned in the metadata field of the Operation resource for\nRenameFolder operations.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.RenameFolderMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.RenameFolderMetadata"
   :gcp.dev/certification
     {:base-seed 1798637271600
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637271600 :standard 1798637271601 :stress 1798637271602}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:51.606005508Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.CommonLongRunningOperationMetadata :as
             CommonLongRunningOperationMetadata])
  (:import [com.google.storage.control.v2 RenameFolderMetadata
            RenameFolderMetadata$Builder]))

(declare from-edn to-edn)

(defn ^RenameFolderMetadata from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/RenameFolderMetadata arg :from-edn)
  (let [builder (RenameFolderMetadata/newBuilder)]
    (when (some? (get arg :commonMetadata))
      (.setCommonMetadata builder
                          (CommonLongRunningOperationMetadata/from-edn
                            (get arg :commonMetadata))))
    (when (some? (get arg :destinationFolderId))
      (.setDestinationFolderId builder (get arg :destinationFolderId)))
    (when (some? (get arg :sourceFolderId))
      (.setSourceFolderId builder (get arg :sourceFolderId)))
    (.build builder)))

(defn to-edn
  [^RenameFolderMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasCommonMetadata arg)
                  (assoc :commonMetadata
                    (CommonLongRunningOperationMetadata/to-edn
                      (.getCommonMetadata arg)))
                (some->> (.getDestinationFolderId arg)
                         (not= ""))
                  (assoc :destinationFolderId (.getDestinationFolderId arg))
                (some->> (.getSourceFolderId arg)
                         (not= ""))
                  (assoc :sourceFolderId (.getSourceFolderId arg)))]
      (global/strict! :gcp.storage.control.v2/RenameFolderMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMessage returned in the metadata field of the Operation resource for\nRenameFolder operations.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.RenameFolderMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/RenameFolderMetadata}
   [:commonMetadata
    {:optional true,
     :getter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;</code>\n\n@return The commonMetadata.",
     :setter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;\n</code>"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:destinationFolderId
    {:optional true,
     :getter-doc
       "<pre>\nThe path of the destination folder.\n</pre>\n\n<code>string destination_folder_id = 3;</code>\n\n@return The destinationFolderId.",
     :setter-doc
       "<pre>\nThe path of the destination folder.\n</pre>\n\n<code>string destination_folder_id = 3;</code>\n\n@param value The destinationFolderId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:sourceFolderId
    {:optional true,
     :getter-doc
       "<pre>\nThe path of the source folder.\n</pre>\n\n<code>string source_folder_id = 2;</code>\n\n@return The sourceFolderId.",
     :setter-doc
       "<pre>\nThe path of the source folder.\n</pre>\n\n<code>string source_folder_id = 2;</code>\n\n@param value The sourceFolderId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.RenameFolderMetadata"
                          {:gcp.storage.control.v2/RenameFolderMetadata schema})