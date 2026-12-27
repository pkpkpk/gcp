;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.DeleteBackupRequest
  {:doc
     "<pre>\nRequest message for\n[SecretOperationsService.DeleteBackup][google.cloud.secretmanager.v1.SecretOperationsService.DeleteBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.DeleteBackupRequest}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.DeleteBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798408931859
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408931859 :standard 1798408931860 :stress 1798408931861}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:02:15.039096675Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 DeleteBackupRequest
            DeleteBackupRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteBackupRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/DeleteBackupRequest arg :from-edn)
  (let [builder (DeleteBackupRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteBackupRequest arg]
  {:post [(global/strict! :gcp.secretmanager.v1/DeleteBackupRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getEtag arg)
               (not= ""))
        (assoc :etag (.getEtag arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretOperationsService.DeleteBackup][google.cloud.secretmanager.v1.SecretOperationsService.DeleteBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.DeleteBackupRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/DeleteBackupRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, the request will only succeed if it matches the etag of\nthe currently stored [Backup][google.cloud.secretmanager.v1.Backup].\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. If set, the request will only succeed if it matches the etag of\nthe currently stored [Backup][google.cloud.secretmanager.v1.Backup].\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[Backup][google.cloud.secretmanager.v1.Backup] to delete, in the format\n`projects/{project}/locations/{location}/backups/{backup}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[Backup][google.cloud.secretmanager.v1.Backup] to delete, in the format\n`projects/{project}/locations/{location}/backups/{backup}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.DeleteBackupRequest"
                          {:gcp.secretmanager.v1/DeleteBackupRequest schema})