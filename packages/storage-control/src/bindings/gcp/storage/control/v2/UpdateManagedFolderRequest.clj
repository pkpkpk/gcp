;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateManagedFolderRequest
  {:doc
     "<pre>\nRequest message for UpdateManagedFolder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateManagedFolderRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.UpdateManagedFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798637268997
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637268997 :standard 1798637268998 :stress 1798637268999}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.010585334Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.ManagedFolder :as ManagedFolder])
  (:import [com.google.protobuf FieldMask]
           [com.google.storage.control.v2 UpdateManagedFolderRequest
            UpdateManagedFolderRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateManagedFolderRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/UpdateManagedFolderRequest
                  arg
                  :from-edn)
  (let [builder (UpdateManagedFolderRequest/newBuilder)]
    (when (some? (get arg :ifMetagenerationMatch))
      (.setIfMetagenerationMatch builder
                                 (long (get arg :ifMetagenerationMatch))))
    (when (some? (get arg :ifMetagenerationNotMatch))
      (.setIfMetagenerationNotMatch builder
                                    (long (get arg :ifMetagenerationNotMatch))))
    (when (some? (get arg :managedFolder))
      (.setManagedFolder builder
                         (ManagedFolder/from-edn (get arg :managedFolder))))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateManagedFolderRequest arg]
  (when arg
    (let [res (cond-> {:managedFolder (ManagedFolder/to-edn (.getManagedFolder
                                                              arg))}
                (.hasIfMetagenerationMatch arg)
                  (assoc :ifMetagenerationMatch (.getIfMetagenerationMatch arg))
                (.hasIfMetagenerationNotMatch arg)
                  (assoc :ifMetagenerationNotMatch
                    (.getIfMetagenerationNotMatch arg))
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.storage.control.v2/UpdateManagedFolderRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for UpdateManagedFolder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateManagedFolderRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateManagedFolderRequest}
   [:ifMetagenerationMatch
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The operation succeeds conditional on the managed folder's\ncurrent metageneration matching the value here specified.\n</pre>\n\n<code>optional int64 if_metageneration_match = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The ifMetagenerationMatch.",
     :setter-doc
       "<pre>\nOptional. The operation succeeds conditional on the managed folder's\ncurrent metageneration matching the value here specified.\n</pre>\n\n<code>optional int64 if_metageneration_match = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The ifMetagenerationMatch to set.\n@return This builder for chaining."}
    :i64]
   [:ifMetagenerationNotMatch
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The operation succeeds conditional on the managed folder's\ncurrent metageneration NOT matching the value here specified.\n</pre>\n\n<code>optional int64 if_metageneration_not_match = 4 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The ifMetagenerationNotMatch.",
     :setter-doc
       "<pre>\nOptional. The operation succeeds conditional on the managed folder's\ncurrent metageneration NOT matching the value here specified.\n</pre>\n\n<code>\noptional int64 if_metageneration_not_match = 4 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The ifMetagenerationNotMatch to set.\n@return This builder for chaining."}
    :i64]
   [:managedFolder
    {:getter-doc
       "<pre>\nRequired. Properties of the managed folder being updated. Currently, this\nRPC only supports updating the `rapid_cache_config` field in\n`managed_folder`.\n</pre>\n\n<code>\n.google.storage.control.v2.ManagedFolder managed_folder = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The managedFolder.",
     :setter-doc
       "<pre>\nRequired. Properties of the managed folder being updated. Currently, this\nRPC only supports updating the `rapid_cache_config` field in\n`managed_folder`.\n</pre>\n\n<code>\n.google.storage.control.v2.ManagedFolder managed_folder = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/ManagedFolder]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 5 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 5 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Update mask for managed_folder.\nCurrently, this RPC only supports updating the `rapid_cache_config`\nfield in `managed_folder`. This field also supports update mask for the\nsubfields in the map of `rapid_cache_config`. The user can specify the\nupdate mask for `rapid_cache_config.policies` and\n`rapid_cache_config.policies.&lt;key&gt;`, but patching is not supported for\na field within `RapidCachePolicy.policies.&lt;key&gt;`, like\nrapid_cache_config.policies.[key].ingest_on_write.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nOptional. Update mask for managed_folder.\nCurrently, this RPC only supports updating the `rapid_cache_config`\nfield in `managed_folder`. This field also supports update mask for the\nsubfields in the map of `rapid_cache_config`. The user can specify the\nupdate mask for `rapid_cache_config.policies` and\n`rapid_cache_config.policies.&lt;key&gt;`, but patching is not supported for\na field within `RapidCachePolicy.policies.&lt;key&gt;`, like\nrapid_cache_config.policies.[key].ingest_on_write.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.storage.control.v2.UpdateManagedFolderRequest"
                          {:gcp.storage.control.v2/UpdateManagedFolderRequest
                             schema})