;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DeleteFolderRecursiveMetadata
  {:doc
     "<pre>\nMessage returned in the metadata field of the Operation resource for\nDeleteFolderRecursive operations.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.DeleteFolderRecursiveMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.DeleteFolderRecursiveMetadata"
   :gcp.dev/certification
     {:base-seed 1798410651265
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410651265 :standard 1798410651266 :stress 1798410651267}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:30:55.152366868Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.CommonLongRunningOperationMetadata :as
             CommonLongRunningOperationMetadata])
  (:import [com.google.storage.control.v2 DeleteFolderRecursiveMetadata
            DeleteFolderRecursiveMetadata$Builder]))

(declare from-edn to-edn)

(defn ^DeleteFolderRecursiveMetadata from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/DeleteFolderRecursiveMetadata
                  arg
                  :from-edn)
  (let [builder (DeleteFolderRecursiveMetadata/newBuilder)]
    (when (some? (get arg :commonMetadata))
      (.setCommonMetadata builder
                          (CommonLongRunningOperationMetadata/from-edn
                            (get arg :commonMetadata))))
    (when (some? (get arg :folderId))
      (.setFolderId builder (get arg :folderId)))
    (.build builder)))

(defn to-edn
  [^DeleteFolderRecursiveMetadata arg]
  {:post [(global/strict! :gcp.storage.control.v2/DeleteFolderRecursiveMetadata
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasCommonMetadata arg) (assoc :commonMetadata
                                 (CommonLongRunningOperationMetadata/to-edn
                                   (.getCommonMetadata arg)))
      (some->> (.getFolderId arg)
               (not= ""))
        (assoc :folderId (.getFolderId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMessage returned in the metadata field of the Operation resource for\nDeleteFolderRecursive operations.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.DeleteFolderRecursiveMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DeleteFolderRecursiveMetadata}
   [:commonMetadata
    {:optional true,
     :getter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;</code>\n\n@return The commonMetadata.",
     :setter-doc
       "<pre>\nGeneric metadata for the long running operation.\n</pre>\n\n<code>.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;\n</code>"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:folderId
    {:optional true,
     :getter-doc
       "<pre>\nThe path of the folder recursively deleted.\n</pre>\n\n<code>string folder_id = 2;</code>\n\n@return The folderId.",
     :setter-doc
       "<pre>\nThe path of the folder recursively deleted.\n</pre>\n\n<code>string folder_id = 2;</code>\n\n@param value The folderId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DeleteFolderRecursiveMetadata"
                          {:gcp.storage.control.v2/DeleteFolderRecursiveMetadata
                             schema})