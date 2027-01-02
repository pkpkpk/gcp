;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CustomerManagedEncryptionStatus
  {:doc
     "Describes the status of customer-managed encryption.\n\nProtobuf type `google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus"
   :gcp.dev/certification
     {:base-seed 1798842895487
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895487 :standard 1798842895488 :stress 1798842895489}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.490500525Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:kmsKeyVersionName (.getKmsKeyVersionName arg)})]
      (global/strict! :gcp.secretmanager.v1/CustomerManagedEncryptionStatus
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Describes the status of customer-managed encryption.\n\nProtobuf type `google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CustomerManagedEncryptionStatus}
   [:kmsKeyVersionName
    {:doc
       "Required. The resource name of the Cloud KMS CryptoKeyVersion used to\nencrypt the secret payload, in the following format:\n`projects/*/locations/*/keyRings/*/cryptoKeys/*/versions/*`.\n\n`string kms_key_version_name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CustomerManagedEncryptionStatus"
                          {:gcp.secretmanager.v1/CustomerManagedEncryptionStatus
                             schema})