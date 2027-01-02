;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RenameFolderMetadata
  {:doc
     "Message returned in the metadata field of the Operation resource for\nRenameFolder operations.\n\nProtobuf type `google.storage.control.v2.RenameFolderMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.RenameFolderMetadata"
   :gcp.dev/certification
     {:base-seed 1798842903145
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842903145 :standard 1798842903146 :stress 1798842903147}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:03.151785805Z"}}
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
      "Message returned in the metadata field of the Operation resource for\nRenameFolder operations.\n\nProtobuf type `google.storage.control.v2.RenameFolderMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/RenameFolderMetadata}
   [:commonMetadata
    {:optional true,
     :doc
       "Generic metadata for the long running operation.\n\n`.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;`"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:destinationFolderId
    {:optional true,
     :doc
       "The path of the destination folder.\n\n`string destination_folder_id = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:sourceFolderId
    {:optional true,
     :doc "The path of the source folder.\n\n`string source_folder_id = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.RenameFolderMetadata"
                          {:gcp.storage.control.v2/RenameFolderMetadata schema})