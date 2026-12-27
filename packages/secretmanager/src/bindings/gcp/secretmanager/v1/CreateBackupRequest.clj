;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CreateBackupRequest
  {:doc
     "<pre>\nRequest message for\n[SecretOperationsService.CreateBackup][google.cloud.secretmanager.v1.SecretOperationsService.CreateBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CreateBackupRequest}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.CreateBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798408978991
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408978991 :standard 1798408978992 :stress 1798408978993}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:03:01.897883174Z"}}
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
  {:post [(global/strict! :gcp.secretmanager.v1/CreateBackupRequest % :to-edn)]}
  (when arg
    (cond-> {:backup (Backup/to-edn (.getBackup arg)),
             :backupId (.getBackupId arg),
             :parent (.getParent arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretOperationsService.CreateBackup][google.cloud.secretmanager.v1.SecretOperationsService.CreateBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CreateBackupRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CreateBackupRequest}
   [:backup
    {:getter-doc
       "<pre>\nRequired. The [Backup][google.cloud.secretmanager.v1.Backup] resource to\ncreate.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Backup backup = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The backup.",
     :setter-doc
       "<pre>\nRequired. The [Backup][google.cloud.secretmanager.v1.Backup] resource to\ncreate.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Backup backup = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.secretmanager.v1/Backup]
   [:backupId
    {:getter-doc
       "<pre>\nRequired. The ID to use for the backup, which will become the final\ncomponent of the backup's resource name.\n</pre>\n\n<code>string backup_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The backupId.",
     :setter-doc
       "<pre>\nRequired. The ID to use for the backup, which will become the final\ncomponent of the backup's resource name.\n</pre>\n\n<code>string backup_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The backupId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource name of the location where the\n[Backup][google.cloud.secretmanager.v1.Backup] will be created, in the\nformat `projects/{project}/locations/{location}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource name of the location where the\n[Backup][google.cloud.secretmanager.v1.Backup] will be created, in the\nformat `projects/{project}/locations/{location}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CreateBackupRequest"
                          {:gcp.secretmanager.v1/CreateBackupRequest schema})