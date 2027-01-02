;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CreateBackupRequest
  {:doc
     "Request message for\n[SecretOperationsService.CreateBackup][google.cloud.secretmanager.v1.SecretOperationsService.CreateBackup].\n\nProtobuf type `google.cloud.secretmanager.v1.CreateBackupRequest`"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.CreateBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798842896088
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842896088 :standard 1798842896089 :stress 1798842896090}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:56.101401783Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.Backup :as Backup])
  (:import [com.google.cloud.secretmanager.v1 CreateBackupRequest
            CreateBackupRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateBackupRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/CreateBackupRequest arg :from-edn)
  (let [builder (CreateBackupRequest/newBuilder)]
    (when (some? (get arg :backup))
      (.setBackup builder (Backup/from-edn (get arg :backup))))
    (when (some? (get arg :backupId))
      (.setBackupId builder (get arg :backupId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^CreateBackupRequest arg]
  (when arg
    (let [res (cond-> {:backup (Backup/to-edn (.getBackup arg)),
                       :backupId (.getBackupId arg),
                       :parent (.getParent arg)})]
      (global/strict! :gcp.secretmanager.v1/CreateBackupRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretOperationsService.CreateBackup][google.cloud.secretmanager.v1.SecretOperationsService.CreateBackup].\n\nProtobuf type `google.cloud.secretmanager.v1.CreateBackupRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CreateBackupRequest}
   [:backup
    {:doc
       "Required. The [Backup][google.cloud.secretmanager.v1.Backup] resource to\ncreate.\n\n`.google.cloud.secretmanager.v1.Backup backup = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.secretmanager.v1/Backup]
   [:backupId
    {:doc
       "Required. The ID to use for the backup, which will become the final\ncomponent of the backup's resource name.\n\n`string backup_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The resource name of the location where the\n[Backup][google.cloud.secretmanager.v1.Backup] will be created, in the\nformat `projects/{project}/locations/{location}`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CreateBackupRequest"
                          {:gcp.secretmanager.v1/CreateBackupRequest schema})