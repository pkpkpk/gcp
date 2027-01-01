;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.CustomerEncryptionKey
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.CustomerEncryptionKey}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.CustomerEncryptionKey"
   :gcp.dev/certification
     {:base-seed 1798810096293
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096293 :standard 1798810096294 :stress 1798810096295}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.298745840Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 CustomerEncryptionKey
            CustomerEncryptionKey$Builder]))

(declare from-edn to-edn)

(defn ^CustomerEncryptionKey from-edn
  [arg]
  (global/strict! :gcp.compute.v1/CustomerEncryptionKey arg :from-edn)
  (let [builder (CustomerEncryptionKey/newBuilder)]
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (when (some? (get arg :kmsKeyServiceAccount))
      (.setKmsKeyServiceAccount builder (get arg :kmsKeyServiceAccount)))
    (when (some? (get arg :rawKey)) (.setRawKey builder (get arg :rawKey)))
    (when (some? (get arg :rsaEncryptedKey))
      (.setRsaEncryptedKey builder (get arg :rsaEncryptedKey)))
    (when (some? (get arg :sha256)) (.setSha256 builder (get arg :sha256)))
    (.build builder)))

(defn to-edn
  [^CustomerEncryptionKey arg]
  (when arg
    (let [res (cond-> {}
                (.hasKmsKeyName arg) (assoc :kmsKeyName (.getKmsKeyName arg))
                (.hasKmsKeyServiceAccount arg) (assoc :kmsKeyServiceAccount
                                                 (.getKmsKeyServiceAccount arg))
                (.hasRawKey arg) (assoc :rawKey (.getRawKey arg))
                (.hasRsaEncryptedKey arg) (assoc :rsaEncryptedKey
                                            (.getRsaEncryptedKey arg))
                (.hasSha256 arg) (assoc :sha256 (.getSha256 arg)))]
      (global/strict! :gcp.compute.v1/CustomerEncryptionKey res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.CustomerEncryptionKey}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/CustomerEncryptionKey}
   [:kmsKeyName
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the encryption key that is stored in Google Cloud KMS.\nFor example:\n\n\"kmsKeyName\": \"projects/kms_project_id/locations/region/keyRings/\nkey_region/cryptoKeys/key\n\nThe fully-qualifed key name may be returned for resource GET requests. For\nexample:\n\n\"kmsKeyName\": \"projects/kms_project_id/locations/region/keyRings/\nkey_region/cryptoKeys/key\n/cryptoKeyVersions/1\n</pre>\n\n<code>optional string kms_key_name = 484373913;</code>\n\n@return The kmsKeyName.",
     :setter-doc
       "<pre>\nThe name of the encryption key that is stored in Google Cloud KMS.\nFor example:\n\n\"kmsKeyName\": \"projects/kms_project_id/locations/region/keyRings/\nkey_region/cryptoKeys/key\n\nThe fully-qualifed key name may be returned for resource GET requests. For\nexample:\n\n\"kmsKeyName\": \"projects/kms_project_id/locations/region/keyRings/\nkey_region/cryptoKeys/key\n/cryptoKeyVersions/1\n</pre>\n\n<code>optional string kms_key_name = 484373913;</code>\n\n@param value The kmsKeyName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:kmsKeyServiceAccount
    {:optional true,
     :getter-doc
       "<pre>\nThe service account being used for the encryption request for the given KMS\nkey. If absent, the Compute Engine default service account is used.\nFor example:\n\n\"kmsKeyServiceAccount\": \"name&#64;project_id.iam.gserviceaccount.com/\n</pre>\n\n<code>optional string kms_key_service_account = 209986261;</code>\n\n@return The kmsKeyServiceAccount.",
     :setter-doc
       "<pre>\nThe service account being used for the encryption request for the given KMS\nkey. If absent, the Compute Engine default service account is used.\nFor example:\n\n\"kmsKeyServiceAccount\": \"name&#64;project_id.iam.gserviceaccount.com/\n</pre>\n\n<code>optional string kms_key_service_account = 209986261;</code>\n\n@param value The kmsKeyServiceAccount to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:rawKey
    {:optional true,
     :getter-doc
       "<pre>\n[DEPRECATED] CSEK is no longer supported. Use CMEK instead.\nSpecifies a 256-bit customer-supplied\nencryption key, encoded in RFC\n4648 base64 to either encrypt or decrypt this resource. You can\nprovide either the rawKey or thersaEncryptedKey.\nFor example:\n\n\"rawKey\":\n\"SGVsbG8gZnJvbSBHb29nbGUgQ2xvdWQgUGxhdGZvcm0=\"\n</pre>\n\n<code>optional string raw_key = 449196488;</code>\n\n@return The rawKey.",
     :setter-doc
       "<pre>\n[DEPRECATED] CSEK is no longer supported. Use CMEK instead.\nSpecifies a 256-bit customer-supplied\nencryption key, encoded in RFC\n4648 base64 to either encrypt or decrypt this resource. You can\nprovide either the rawKey or thersaEncryptedKey.\nFor example:\n\n\"rawKey\":\n\"SGVsbG8gZnJvbSBHb29nbGUgQ2xvdWQgUGxhdGZvcm0=\"\n</pre>\n\n<code>optional string raw_key = 449196488;</code>\n\n@param value The rawKey to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:rsaEncryptedKey
    {:optional true,
     :getter-doc
       "<pre>\n[DEPRECATED] CSEK is no longer supported. Use CMEK instead.\nSpecifies an RFC 4648 base64 encoded, RSA-wrapped 2048-bit\ncustomer-supplied encryption key to either encrypt or decrypt this\nresource. You can provide either the rawKey or thersaEncryptedKey.\nFor example:\n\n\"rsaEncryptedKey\":\n\"ieCx/NcW06PcT7Ep1X6LUTc/hLvUDYyzSZPPVCVPTVEohpeHASqC8uw5TzyO9U+Fka9JFH\nz0mBibXUInrC/jEk014kCK/NPjYgEMOyssZ4ZINPKxlUh2zn1bV+MCaTICrdmuSBTWlUUiFoD\nD6PYznLwh8ZNdaheCeZ8ewEXgFQ8V+sDroLaN3Xs3MDTXQEMMoNUXMCZEIpg9Vtp9x2oe==\"\n\nThe key must meet the following requirements before you can provide it to\nCompute Engine:\n\n1. The key is wrapped using a RSA public key certificate provided by\nGoogle.\n2. After being wrapped, the key must be encoded in RFC 4648 base64\nencoding.\n\nGets the RSA public key certificate provided by Google at:\n\n\nhttps://cloud-certs.storage.googleapis.com/google-cloud-csek-ingress.pem\n</pre>\n\n<code>optional string rsa_encrypted_key = 335487397;</code>\n\n@return The rsaEncryptedKey.",
     :setter-doc
       "<pre>\n[DEPRECATED] CSEK is no longer supported. Use CMEK instead.\nSpecifies an RFC 4648 base64 encoded, RSA-wrapped 2048-bit\ncustomer-supplied encryption key to either encrypt or decrypt this\nresource. You can provide either the rawKey or thersaEncryptedKey.\nFor example:\n\n\"rsaEncryptedKey\":\n\"ieCx/NcW06PcT7Ep1X6LUTc/hLvUDYyzSZPPVCVPTVEohpeHASqC8uw5TzyO9U+Fka9JFH\nz0mBibXUInrC/jEk014kCK/NPjYgEMOyssZ4ZINPKxlUh2zn1bV+MCaTICrdmuSBTWlUUiFoD\nD6PYznLwh8ZNdaheCeZ8ewEXgFQ8V+sDroLaN3Xs3MDTXQEMMoNUXMCZEIpg9Vtp9x2oe==\"\n\nThe key must meet the following requirements before you can provide it to\nCompute Engine:\n\n1. The key is wrapped using a RSA public key certificate provided by\nGoogle.\n2. After being wrapped, the key must be encoded in RFC 4648 base64\nencoding.\n\nGets the RSA public key certificate provided by Google at:\n\n\nhttps://cloud-certs.storage.googleapis.com/google-cloud-csek-ingress.pem\n</pre>\n\n<code>optional string rsa_encrypted_key = 335487397;</code>\n\n@param value The rsaEncryptedKey to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sha256
    {:optional true,
     :getter-doc
       "<pre>\n[DEPRECATED] CSEK is no longer supported. Use CMEK instead.\n[Output only] TheRFC\n4648 base64 encoded SHA-256 hash of the customer-supplied\nencryption key that protects this resource.\n</pre>\n\n<code>optional string sha256 = 170112551;</code>\n\n@return The sha256.",
     :setter-doc
       "<pre>\n[DEPRECATED] CSEK is no longer supported. Use CMEK instead.\n[Output only] TheRFC\n4648 base64 encoded SHA-256 hash of the customer-supplied\nencryption key that protects this resource.\n</pre>\n\n<code>optional string sha256 = 170112551;</code>\n\n@param value The sha256 to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.CustomerEncryptionKey"
                          {:gcp.compute.v1/CustomerEncryptionKey schema})