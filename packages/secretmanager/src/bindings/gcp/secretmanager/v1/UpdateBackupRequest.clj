;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.UpdateBackupRequest
  {:doc
     "<pre>\nRequest message for\n[SecretOperationsService.UpdateBackup][google.cloud.secretmanager.v1.SecretOperationsService.UpdateBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.UpdateBackupRequest}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.UpdateBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798408969722
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408969722 :standard 1798408969723 :stress 1798408969724}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:02:52.542697922Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.secretmanager.v1.Backup :as Backup])
  (:import [com.google.cloud.secretmanager.v1 UpdateBackupRequest
            UpdateBackupRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateBackupRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/UpdateBackupRequest arg :from-edn)
  (let [builder (UpdateBackupRequest/newBuilder)]
    (when (some? (get arg :backup))
      (.setBackup builder (Backup/from-edn (get arg :backup))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateBackupRequest arg]
  {:post [(global/strict! :gcp.secretmanager.v1/UpdateBackupRequest % :to-edn)]}
  (when arg
    (cond-> {:backup (Backup/to-edn (.getBackup arg))}
      (.hasUpdateMask arg)
        (assoc :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretOperationsService.UpdateBackup][google.cloud.secretmanager.v1.SecretOperationsService.UpdateBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.UpdateBackupRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/UpdateBackupRequest}
   [:backup
    {:getter-doc
       "<pre>\nRequired. The [Backup][google.cloud.secretmanager.v1.Backup] resource with\nupdated fields.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Backup backup = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The backup.",
     :setter-doc
       "<pre>\nRequired. The [Backup][google.cloud.secretmanager.v1.Backup] resource with\nupdated fields.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Backup backup = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.secretmanager.v1/Backup]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Field mask is used to specify the fields to be overwritten in the\n[Backup][google.cloud.secretmanager.v1.Backup] resource by the update.\nThe fields specified in the `update_mask` are relative to the resource, not\nthe full request. A field will be overwritten if it is in the mask. If the\nuser does not provide a mask then all fields present in the request will be\noverwritten.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nOptional. Field mask is used to specify the fields to be overwritten in the\n[Backup][google.cloud.secretmanager.v1.Backup] resource by the update.\nThe fields specified in the `update_mask` are relative to the resource, not\nthe full request. A field will be overwritten if it is in the mask. If the\nuser does not provide a mask then all fields present in the request will be\noverwritten.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.secretmanager.v1.UpdateBackupRequest"
                          {:gcp.secretmanager.v1/UpdateBackupRequest schema})