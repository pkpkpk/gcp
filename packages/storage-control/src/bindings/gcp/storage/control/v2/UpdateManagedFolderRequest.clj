;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateManagedFolderRequest
  {:doc
     "Request message for UpdateManagedFolder.\n\nProtobuf type `google.storage.control.v2.UpdateManagedFolderRequest`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.UpdateManagedFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798842899763
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842899763 :standard 1798842899764 :stress 1798842899765}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.776955406Z"}}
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
      "Request message for UpdateManagedFolder.\n\nProtobuf type `google.storage.control.v2.UpdateManagedFolderRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateManagedFolderRequest}
   [:ifMetagenerationMatch
    {:optional true,
     :doc
       "Optional. The operation succeeds conditional on the managed folder's\ncurrent metageneration matching the value here specified.\n\n`optional int64 if_metageneration_match = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:ifMetagenerationNotMatch
    {:optional true,
     :doc
       "Optional. The operation succeeds conditional on the managed folder's\ncurrent metageneration NOT matching the value here specified.\n\n`optional int64 if_metageneration_not_match = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:managedFolder
    {:doc
       "Required. Properties of the managed folder being updated. Currently, this\nRPC only supports updating the `rapid_cache_config` field in\n`managed_folder`.\n\n`.google.storage.control.v2.ManagedFolder managed_folder = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.storage.control.v2/ManagedFolder]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 5 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:optional true,
     :doc
       "Optional. Update mask for managed_folder.\nCurrently, this RPC only supports updating the `rapid_cache_config`\nfield in `managed_folder`. This field also supports update mask for the\nsubfields in the map of `rapid_cache_config`. The user can specify the\nupdate mask for `rapid_cache_config.policies` and\n`rapid_cache_config.policies.<key>`, but patching is not supported for\na field within `RapidCachePolicy.policies.<key>`, like\nrapid_cache_config.policies.[key].ingest_on_write.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.storage.control.v2.UpdateManagedFolderRequest"
                          {:gcp.storage.control.v2/UpdateManagedFolderRequest
                             schema})