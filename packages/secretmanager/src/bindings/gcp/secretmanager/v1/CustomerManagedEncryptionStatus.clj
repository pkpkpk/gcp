;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CustomerManagedEncryptionStatus
  {:doc
     "<pre>\nDescribes the status of customer-managed encryption.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus"
   :gcp.dev/certification
     {:base-seed 1798408944316
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408944316 :standard 1798408944317 :stress 1798408944318}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:02:27.515867221Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 CustomerManagedEncryptionStatus
            CustomerManagedEncryptionStatus$Builder]))

(declare from-edn to-edn)

(defn ^CustomerManagedEncryptionStatus from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/CustomerManagedEncryptionStatus
                  arg
                  :from-edn)
  (let [builder (CustomerManagedEncryptionStatus/newBuilder)]
    (when (some? (get arg :kmsKeyVersionName))
      (.setKmsKeyVersionName builder (get arg :kmsKeyVersionName)))
    (.build builder)))

(defn to-edn
  [^CustomerManagedEncryptionStatus arg]
  {:post [(global/strict! :gcp.secretmanager.v1/CustomerManagedEncryptionStatus
                          %
                          :to-edn)]}
  (when arg (cond-> {:kmsKeyVersionName (.getKmsKeyVersionName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDescribes the status of customer-managed encryption.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CustomerManagedEncryptionStatus}
   [:kmsKeyVersionName
    {:getter-doc
       "<pre>\nRequired. The resource name of the Cloud KMS CryptoKeyVersion used to\nencrypt the secret payload, in the following format:\n`projects/&#42;&#47;locations/&#42;&#47;keyRings/&#42;&#47;cryptoKeys/&#42;&#47;versions/&#42;`.\n</pre>\n\n<code>string kms_key_version_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The kmsKeyVersionName.",
     :setter-doc
       "<pre>\nRequired. The resource name of the Cloud KMS CryptoKeyVersion used to\nencrypt the secret payload, in the following format:\n`projects/&#42;&#47;locations/&#42;&#47;keyRings/&#42;&#47;cryptoKeys/&#42;&#47;versions/&#42;`.\n</pre>\n\n<code>string kms_key_version_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The kmsKeyVersionName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CustomerManagedEncryptionStatus"
                          {:gcp.secretmanager.v1/CustomerManagedEncryptionStatus
                             schema})