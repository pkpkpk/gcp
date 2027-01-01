;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateManagedFolderRequest
  {:doc
     "<pre>\nRequest message for CreateManagedFolder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CreateManagedFolderRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.CreateManagedFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798637271467
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637271467 :standard 1798637271468 :stress 1798637271469}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:51.479086395Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.ManagedFolder :as ManagedFolder])
  (:import [com.google.storage.control.v2 CreateManagedFolderRequest
            CreateManagedFolderRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateManagedFolderRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/CreateManagedFolderRequest
                  arg
                  :from-edn)
  (let [builder (CreateManagedFolderRequest/newBuilder)]
    (when (some? (get arg :managedFolder))
      (.setManagedFolder builder
                         (ManagedFolder/from-edn (get arg :managedFolder))))
    (when (some? (get arg :managedFolderId))
      (.setManagedFolderId builder (get arg :managedFolderId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^CreateManagedFolderRequest arg]
  (when arg
    (let [res (cond-> {:managedFolder (ManagedFolder/to-edn (.getManagedFolder
                                                              arg)),
                       :managedFolderId (.getManagedFolderId arg),
                       :parent (.getParent arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/CreateManagedFolderRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for CreateManagedFolder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CreateManagedFolderRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CreateManagedFolderRequest}
   [:managedFolder
    {:getter-doc
       "<pre>\nRequired. Properties of the managed folder being created.\nThe bucket and managed folder names are specified in the `parent` and\n`managed_folder_id` fields. Populating these fields in `managed_folder`\nwill result in an error.\n</pre>\n\n<code>\n.google.storage.control.v2.ManagedFolder managed_folder = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The managedFolder.",
     :setter-doc
       "<pre>\nRequired. Properties of the managed folder being created.\nThe bucket and managed folder names are specified in the `parent` and\n`managed_folder_id` fields. Populating these fields in `managed_folder`\nwill result in an error.\n</pre>\n\n<code>\n.google.storage.control.v2.ManagedFolder managed_folder = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/ManagedFolder]
   [:managedFolderId
    {:getter-doc
       "<pre>\nRequired. The name of the managed folder. It uses a single `/` as delimiter\nand leading and trailing `/` are allowed.\n</pre>\n\n<code>string managed_folder_id = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The managedFolderId.",
     :setter-doc
       "<pre>\nRequired. The name of the managed folder. It uses a single `/` as delimiter\nand leading and trailing `/` are allowed.\n</pre>\n\n<code>string managed_folder_id = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The managedFolderId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. Name of the bucket this managed folder belongs to.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. Name of the bucket this managed folder belongs to.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.CreateManagedFolderRequest"
                          {:gcp.storage.control.v2/CreateManagedFolderRequest
                             schema})