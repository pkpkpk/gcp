;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.GetBackupRequest
  {:doc
     "<pre>\nRequest message for\n[SecretOperationsService.GetBackup][google.cloud.secretmanager.v1.SecretOperationsService.GetBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.GetBackupRequest}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.GetBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798408997895
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408997895 :standard 1798408997896 :stress 1798408997897}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:03:20.697439279Z"}}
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
  {:post [(global/strict! :gcp.secretmanager.v1/GetBackupRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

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