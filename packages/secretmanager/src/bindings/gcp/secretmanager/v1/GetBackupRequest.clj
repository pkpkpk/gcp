;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.GetBackupRequest
  {:doc
     "Request message for\n[SecretOperationsService.GetBackup][google.cloud.secretmanager.v1.SecretOperationsService.GetBackup].\n\nProtobuf type `google.cloud.secretmanager.v1.GetBackupRequest`"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.GetBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798842896467
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842896467 :standard 1798842896468 :stress 1798842896469}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:56.470252828Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 GetBackupRequest
            GetBackupRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetBackupRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/GetBackupRequest arg :from-edn)
  (let [builder (GetBackupRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetBackupRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.secretmanager.v1/GetBackupRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretOperationsService.GetBackup][google.cloud.secretmanager.v1.SecretOperationsService.GetBackup].\n\nProtobuf type `google.cloud.secretmanager.v1.GetBackupRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/GetBackupRequest}
   [:name
    {:doc
       "Required. The resource name of the\n[Backup][google.cloud.secretmanager.v1.Backup], in the format\n`projects/{project}/locations/{location}/backups/{backup}`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.GetBackupRequest"
                          {:gcp.secretmanager.v1/GetBackupRequest schema})