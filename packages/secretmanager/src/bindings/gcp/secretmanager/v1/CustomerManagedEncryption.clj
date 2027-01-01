;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CustomerManagedEncryption
  {:doc
     "<pre>\nConfiguration for encrypting secret payloads using customer-managed\nencryption keys (CMEK).\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CustomerManagedEncryption}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.CustomerManagedEncryption"
   :gcp.dev/certification
     {:base-seed 1798637265714
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637265714 :standard 1798637265715 :stress 1798637265716}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:45.717678075Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 CustomerManagedEncryption
            CustomerManagedEncryption$Builder]))

(declare from-edn to-edn)

(defn ^CustomerManagedEncryption from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/CustomerManagedEncryption arg :from-edn)
  (let [builder (CustomerManagedEncryption/newBuilder)]
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (.build builder)))

(defn to-edn
  [^CustomerManagedEncryption arg]
  (when arg
    (let [res (cond-> {:kmsKeyName (.getKmsKeyName arg)})]
      (global/strict! :gcp.secretmanager.v1/CustomerManagedEncryption
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nConfiguration for encrypting secret payloads using customer-managed\nencryption keys (CMEK).\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CustomerManagedEncryption}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CustomerManagedEncryption}
   [:kmsKeyName
    {:getter-doc
       "<pre>\nRequired. The resource name of the Cloud KMS CryptoKey used to encrypt\nsecret payloads.\n\nFor secrets using the\n[UserManaged][google.cloud.secretmanager.v1.Replication.UserManaged]\nreplication policy type, Cloud KMS CryptoKeys must reside in the same\nlocation as the [replica location][Secret.UserManaged.Replica.location].\n\nFor secrets using the\n[Automatic][google.cloud.secretmanager.v1.Replication.Automatic]\nreplication policy type, Cloud KMS CryptoKeys must reside in `global`.\n\nThe expected format is `projects/&#42;&#47;locations/&#42;&#47;keyRings/&#42;&#47;cryptoKeys/&#42;`.\n</pre>\n\n<code>string kms_key_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The kmsKeyName.",
     :setter-doc
       "<pre>\nRequired. The resource name of the Cloud KMS CryptoKey used to encrypt\nsecret payloads.\n\nFor secrets using the\n[UserManaged][google.cloud.secretmanager.v1.Replication.UserManaged]\nreplication policy type, Cloud KMS CryptoKeys must reside in the same\nlocation as the [replica location][Secret.UserManaged.Replica.location].\n\nFor secrets using the\n[Automatic][google.cloud.secretmanager.v1.Replication.Automatic]\nreplication policy type, Cloud KMS CryptoKeys must reside in `global`.\n\nThe expected format is `projects/&#42;&#47;locations/&#42;&#47;keyRings/&#42;&#47;cryptoKeys/&#42;`.\n</pre>\n\n<code>string kms_key_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The kmsKeyName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CustomerManagedEncryption"
                          {:gcp.secretmanager.v1/CustomerManagedEncryption
                             schema})