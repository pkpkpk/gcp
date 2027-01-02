;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DeleteFolderRecursiveMetadata
  {:doc
     "Message returned in the metadata field of the Operation resource for\nDeleteFolderRecursive operations.\n\nProtobuf type `google.storage.control.v2.DeleteFolderRecursiveMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.DeleteFolderRecursiveMetadata"
   :gcp.dev/certification
     {:base-seed 1798842899557
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842899557 :standard 1798842899558 :stress 1798842899559}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.565547194Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {}
                (.hasCommonMetadata arg)
                  (assoc :commonMetadata
                    (CommonLongRunningOperationMetadata/to-edn
                      (.getCommonMetadata arg)))
                (some->> (.getFolderId arg)
                         (not= ""))
                  (assoc :folderId (.getFolderId arg)))]
      (global/strict! :gcp.storage.control.v2/DeleteFolderRecursiveMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message returned in the metadata field of the Operation resource for\nDeleteFolderRecursive operations.\n\nProtobuf type `google.storage.control.v2.DeleteFolderRecursiveMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DeleteFolderRecursiveMetadata}
   [:commonMetadata
    {:optional true,
     :doc
       "Generic metadata for the long running operation.\n\n`.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;`"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:folderId
    {:optional true,
     :doc
       "The path of the folder recursively deleted.\n\n`string folder_id = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DeleteFolderRecursiveMetadata"
                          {:gcp.storage.control.v2/DeleteFolderRecursiveMetadata
                             schema})