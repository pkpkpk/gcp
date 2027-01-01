;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.GetBackupRequest
  {:doc
     "<pre>\nRequest message for\n[SecretOperationsService.GetBackup][google.cloud.secretmanager.v1.SecretOperationsService.GetBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.GetBackupRequest}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.GetBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798637267557
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637267557 :standard 1798637267558 :stress 1798637267559}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:47.561069133Z"}}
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
      "<pre>\nRequest message for\n[SecretOperationsService.GetBackup][google.cloud.secretmanager.v1.SecretOperationsService.GetBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.GetBackupRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/GetBackupRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[Backup][google.cloud.secretmanager.v1.Backup], in the format\n`projects/{project}/locations/{location}/backups/{backup}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[Backup][google.cloud.secretmanager.v1.Backup], in the format\n`projects/{project}/locations/{location}/backups/{backup}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.GetBackupRequest"
                          {:gcp.secretmanager.v1/GetBackupRequest schema})