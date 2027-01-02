;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.UpdateBackupRequest
  {:doc
     "Request message for\n[SecretOperationsService.UpdateBackup][google.cloud.secretmanager.v1.SecretOperationsService.UpdateBackup].\n\nProtobuf type `google.cloud.secretmanager.v1.UpdateBackupRequest`"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.UpdateBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798842895954
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895954 :standard 1798842895955 :stress 1798842895956}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.971672811Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:backup (Backup/to-edn (.getBackup arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.secretmanager.v1/UpdateBackupRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretOperationsService.UpdateBackup][google.cloud.secretmanager.v1.SecretOperationsService.UpdateBackup].\n\nProtobuf type `google.cloud.secretmanager.v1.UpdateBackupRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/UpdateBackupRequest}
   [:backup
    {:doc
       "Required. The [Backup][google.cloud.secretmanager.v1.Backup] resource with\nupdated fields.\n\n`.google.cloud.secretmanager.v1.Backup backup = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.secretmanager.v1/Backup]
   [:updateMask
    {:optional true,
     :doc
       "Optional. Field mask is used to specify the fields to be overwritten in the\n[Backup][google.cloud.secretmanager.v1.Backup] resource by the update.\nThe fields specified in the `update_mask` are relative to the resource, not\nthe full request. A field will be overwritten if it is in the mask. If the\nuser does not provide a mask then all fields present in the request will be\noverwritten.\n\n`.google.protobuf.FieldMask update_mask = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.secretmanager.v1.UpdateBackupRequest"
                          {:gcp.secretmanager.v1/UpdateBackupRequest schema})