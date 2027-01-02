;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateFolderRequest
  {:doc
     "Request message for CreateFolder. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n\nProtobuf type `google.storage.control.v2.CreateFolderRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.CreateFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798842902384
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902384 :standard 1798842902385 :stress 1798842902386}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.394316116Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.Folder :as Folder])
  (:import [com.google.storage.control.v2 CreateFolderRequest
            CreateFolderRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateFolderRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/CreateFolderRequest arg :from-edn)
  (let [builder (CreateFolderRequest/newBuilder)]
    (when (some? (get arg :folder))
      (.setFolder builder (Folder/from-edn (get arg :folder))))
    (when (some? (get arg :folderId))
      (.setFolderId builder (get arg :folderId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :recursive))
      (.setRecursive builder (get arg :recursive)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^CreateFolderRequest arg]
  (when arg
    (let [res (cond-> {:folder (Folder/to-edn (.getFolder arg)),
                       :folderId (.getFolderId arg),
                       :parent (.getParent arg)}
                (.getRecursive arg) (assoc :recursive (.getRecursive arg))
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/CreateFolderRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for CreateFolder. This operation is only applicable to a\nhierarchical namespace enabled bucket.\n\nProtobuf type `google.storage.control.v2.CreateFolderRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CreateFolderRequest}
   [:folder
    {:doc
       "Required. Properties of the new folder being created.\nThe bucket and name of the folder are specified in the parent and folder_id\nfields, respectively. Populating those fields in `folder` will result in an\nerror.\n\n`.google.storage.control.v2.Folder folder = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.storage.control.v2/Folder]
   [:folderId
    {:doc
       "Required. The full name of a folder, including all its parent folders.\nFolders use single '/' characters as a delimiter.\nThe folder_id must end with a slash.\nFor example, the folder_id of \"books/biographies/\" would create a new\n\"biographies/\" folder under the \"books/\" folder.\n\n`string folder_id = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. Name of the bucket in which the folder will reside. The bucket\nmust be a hierarchical namespace enabled bucket.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:recursive
    {:optional true,
     :doc
       "Optional. If true, parent folder doesn't have to be present and all missing\nancestor folders will be created atomically.\n\n`bool recursive = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 5 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.CreateFolderRequest"
                          {:gcp.storage.control.v2/CreateFolderRequest schema})