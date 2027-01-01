;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.Folder
  {:doc
     "<pre>\nA folder resource. This resource can only exist in a hierarchical namespace\nenabled bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.Folder}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.Folder"
   :gcp.dev/certification
     {:base-seed 1798637270671
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270671 :standard 1798637270672 :stress 1798637270673}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.677272796Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.PendingRenameInfo :as PendingRenameInfo])
  (:import [com.google.protobuf Timestamp]
           [com.google.storage.control.v2 Folder Folder$Builder]))

(declare from-edn to-edn)

(defn ^Folder from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/Folder arg :from-edn)
  (let [builder (Folder/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :metageneration))
      (.setMetageneration builder (long (get arg :metageneration))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pendingRenameInfo))
      (.setPendingRenameInfo builder
                             (PendingRenameInfo/from-edn
                               (get arg :pendingRenameInfo))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^Folder arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.getMetageneration arg) (assoc :metageneration
                                           (.getMetageneration arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasPendingRenameInfo arg) (assoc :pendingRenameInfo
                                              (PendingRenameInfo/to-edn
                                                (.getPendingRenameInfo arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.storage.control.v2/Folder res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA folder resource. This resource can only exist in a hierarchical namespace\nenabled bucket.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.Folder}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/Folder}
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The creation time of the folder.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:metageneration
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The version of the metadata for this folder. Used for\npreconditions and for detecting changes in metadata.\n</pre>\n\n<code>int64 metageneration = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The metageneration."}
    :i64]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nIdentifier. The name of this folder.\nFormat: `projects/{project}/buckets/{bucket}/folders/{folder}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nIdentifier. The name of this folder.\nFormat: `projects/{project}/buckets/{bucket}/folders/{folder}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pendingRenameInfo
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Only present if the folder is part of an ongoing RenameFolder\noperation. Contains information which can be used to query the operation\nstatus. The presence of this field also indicates all write operations are\nblocked for this folder, including folder, managed folder, and object\noperations.\n</pre>\n\n<code>\n.google.storage.control.v2.PendingRenameInfo pending_rename_info = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The pendingRenameInfo."}
    :gcp.storage.control.v2/PendingRenameInfo]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The modification time of the folder.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.storage.control.v2.Folder"
                          {:gcp.storage.control.v2/Folder schema})