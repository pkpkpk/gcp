;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.RestoreBackupRequest
  {:doc
     "<pre>\nRequest message for\n[SecretOperationsService.RestoreBackup][google.cloud.secretmanager.v1.SecretOperationsService.RestoreBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.RestoreBackupRequest}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.RestoreBackupRequest"
   :gcp.dev/certification
     {:base-seed 1798637266463
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266463 :standard 1798637266464 :stress 1798637266465}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.467927725Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 RestoreBackupRequest
            RestoreBackupRequest$Builder]))

(declare from-edn to-edn)

(defn ^RestoreBackupRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/RestoreBackupRequest arg :from-edn)
  (let [builder (RestoreBackupRequest/newBuilder)]
    (when (some? (get arg :destinationSecretId))
      (.setDestinationSecretId builder (get arg :destinationSecretId)))
    (when (some? (get arg :destinationSecretParent))
      (.setDestinationSecretParent builder (get arg :destinationSecretParent)))
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^RestoreBackupRequest arg]
  (when arg
    (let [res (cond-> {:destinationSecretId (.getDestinationSecretId arg),
                       :destinationSecretParent (.getDestinationSecretParent
                                                  arg),
                       :name (.getName arg)}
                (some->> (.getKmsKeyName arg)
                         (not= ""))
                  (assoc :kmsKeyName (.getKmsKeyName arg)))]
      (global/strict! :gcp.secretmanager.v1/RestoreBackupRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretOperationsService.RestoreBackup][google.cloud.secretmanager.v1.SecretOperationsService.RestoreBackup].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.RestoreBackupRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/RestoreBackupRequest}
   [:destinationSecretId
    {:getter-doc
       "<pre>\nRequired. ID of the new [Secret][google.cloud.secretmanager.v1.Secret] to\nbe created from this backup. This must be unique within the project.\n\nA secret ID is a string with a maximum length of 255 characters and can\ncontain uppercase and lowercase letters, numerals, and the hyphen (`-`)\nand underscore (`_`) characters.\n</pre>\n\n<code>string destination_secret_id = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The destinationSecretId.",
     :setter-doc
       "<pre>\nRequired. ID of the new [Secret][google.cloud.secretmanager.v1.Secret] to\nbe created from this backup. This must be unique within the project.\n\nA secret ID is a string with a maximum length of 255 characters and can\ncontain uppercase and lowercase letters, numerals, and the hyphen (`-`)\nand underscore (`_`) characters.\n</pre>\n\n<code>string destination_secret_id = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The destinationSecretId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:destinationSecretParent
    {:getter-doc
       "<pre>\nRequired. Parent of the new [Secret][google.cloud.secretmanager.v1.Secret]\nto be created from this backup. Formats:\n- `projects/{project}/locations/{location}` (for regional secrets)\n- `projects/{project}` (for global secrets)\n</pre>\n\n<code>\nstring destination_secret_parent = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The destinationSecretParent.",
     :setter-doc
       "<pre>\nRequired. Parent of the new [Secret][google.cloud.secretmanager.v1.Secret]\nto be created from this backup. Formats:\n- `projects/{project}/locations/{location}` (for regional secrets)\n- `projects/{project}` (for global secrets)\n</pre>\n\n<code>\nstring destination_secret_parent = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The destinationSecretParent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:kmsKeyName
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The resource name of the Cloud KMS CryptoKey to be used to\nencrypt the [Secret][google.cloud.secretmanager.v1.Secret].\nFormat:\n`projects/{project}/locations/{location}/keyRings/{key_ring}/cryptoKeys/{crypto_key}`\n</pre>\n\n<code>\nstring kms_key_name = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The kmsKeyName.",
     :setter-doc
       "<pre>\nOptional. The resource name of the Cloud KMS CryptoKey to be used to\nencrypt the [Secret][google.cloud.secretmanager.v1.Secret].\nFormat:\n`projects/{project}/locations/{location}/keyRings/{key_ring}/cryptoKeys/{crypto_key}`\n</pre>\n\n<code>\nstring kms_key_name = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The kmsKeyName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[Backup][google.cloud.secretmanager.v1.Backup] to restore from. Format:\n`projects/{project}/locations/{location}/backups/{backup}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[Backup][google.cloud.secretmanager.v1.Backup] to restore from. Format:\n`projects/{project}/locations/{location}/backups/{backup}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.RestoreBackupRequest"
                          {:gcp.secretmanager.v1/RestoreBackupRequest schema})