;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ServiceAccountKey
  {:doc
     "<pre>\nRepresents a service account key.\n\nA service account has two sets of key-pairs: user-managed, and\nsystem-managed.\n\nUser-managed key-pairs can be created and deleted by users.  Users are\nresponsible for rotating these keys periodically to ensure security of\ntheir service accounts.  Users retain the private key of these key-pairs,\nand Google retains ONLY the public key.\n\nSystem-managed keys are automatically rotated by Google, and are used for\nsigning for a maximum of two weeks. The rotation process is probabilistic,\nand usage of the new key will gradually ramp up and down over the key's\nlifetime.\n\nIf you cache the public key set for a service account, we recommend that you\nupdate the cache every 15 minutes. User-managed keys can be added and removed\nat any time, so it is important to update the cache frequently. For\nGoogle-managed keys, Google will publish a key at least 6 hours before it is\nfirst used for signing and will keep publishing it for at least 6 hours after\nit was last used for signing.\n\nPublic keys for all service accounts are also published at the OAuth2\nService Account API.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ServiceAccountKey}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ServiceAccountKey"
   :gcp.dev/certification
     {:base-seed 1798637257520
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257520 :standard 1798637257521 :stress 1798637257522}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.555395171Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.admin.v1 ListServiceAccountKeysRequest$KeyType
            ServiceAccountKey ServiceAccountKey$Builder
            ServiceAccountKeyAlgorithm ServiceAccountKeyOrigin
            ServiceAccountPrivateKeyType]
           [com.google.protobuf ByteString Timestamp]))

(declare from-edn to-edn)

(defn ^ServiceAccountKey from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ServiceAccountKey arg :from-edn)
  (let [builder (ServiceAccountKey/newBuilder)]
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (when (some? (get arg :keyAlgorithm))
      (.setKeyAlgorithm builder
                        (ServiceAccountKeyAlgorithm/valueOf
                          (get arg :keyAlgorithm))))
    (when (some? (get arg :keyOrigin))
      (.setKeyOrigin builder
                     (ServiceAccountKeyOrigin/valueOf (get arg :keyOrigin))))
    (when (some? (get arg :keyType))
      (.setKeyType builder
                   (ListServiceAccountKeysRequest$KeyType/valueOf
                     (get arg :keyType))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :privateKeyData))
      (.setPrivateKeyData builder
                          (protobuf/ByteString-from-edn (get arg
                                                             :privateKeyData))))
    (when (some? (get arg :privateKeyType))
      (.setPrivateKeyType builder
                          (ServiceAccountPrivateKeyType/valueOf
                            (get arg :privateKeyType))))
    (when (some? (get arg :publicKeyData))
      (.setPublicKeyData builder
                         (protobuf/ByteString-from-edn (get arg
                                                            :publicKeyData))))
    (when (some? (get arg :validAfterTime))
      (.setValidAfterTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :validAfterTime))))
    (when (some? (get arg :validBeforeTime))
      (.setValidBeforeTime builder
                           (protobuf/Timestamp-from-edn
                             (get arg :validBeforeTime))))
    (.build builder)))

(defn to-edn
  [^ServiceAccountKey arg]
  (when arg
    (let [res (cond-> {}
                (.getDisabled arg) (assoc :disabled (.getDisabled arg))
                (.getKeyAlgorithm arg) (assoc :keyAlgorithm
                                         (.name (.getKeyAlgorithm arg)))
                (.getKeyOrigin arg) (assoc :keyOrigin
                                      (.name (.getKeyOrigin arg)))
                (.getKeyType arg) (assoc :keyType (.name (.getKeyType arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getPrivateKeyData arg) (assoc :privateKeyData
                                           (protobuf/ByteString-to-edn
                                             (.getPrivateKeyData arg)))
                (.getPrivateKeyType arg) (assoc :privateKeyType
                                           (.name (.getPrivateKeyType arg)))
                (.getPublicKeyData arg) (assoc :publicKeyData
                                          (protobuf/ByteString-to-edn
                                            (.getPublicKeyData arg)))
                (.hasValidAfterTime arg) (assoc :validAfterTime
                                           (protobuf/Timestamp-to-edn
                                             (.getValidAfterTime arg)))
                (.hasValidBeforeTime arg) (assoc :validBeforeTime
                                            (protobuf/Timestamp-to-edn
                                              (.getValidBeforeTime arg))))]
      (global/strict! :gcp.iam-admin.v1/ServiceAccountKey res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a service account key.\n\nA service account has two sets of key-pairs: user-managed, and\nsystem-managed.\n\nUser-managed key-pairs can be created and deleted by users.  Users are\nresponsible for rotating these keys periodically to ensure security of\ntheir service accounts.  Users retain the private key of these key-pairs,\nand Google retains ONLY the public key.\n\nSystem-managed keys are automatically rotated by Google, and are used for\nsigning for a maximum of two weeks. The rotation process is probabilistic,\nand usage of the new key will gradually ramp up and down over the key's\nlifetime.\n\nIf you cache the public key set for a service account, we recommend that you\nupdate the cache every 15 minutes. User-managed keys can be added and removed\nat any time, so it is important to update the cache frequently. For\nGoogle-managed keys, Google will publish a key at least 6 hours before it is\nfirst used for signing and will keep publishing it for at least 6 hours after\nit was last used for signing.\n\nPublic keys for all service accounts are also published at the OAuth2\nService Account API.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ServiceAccountKey}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ServiceAccountKey}
   [:disabled
    {:optional true,
     :getter-doc
       "<pre>\nThe key status.\n</pre>\n\n<code>bool disabled = 11;</code>\n\n@return The disabled.",
     :setter-doc
       "<pre>\nThe key status.\n</pre>\n\n<code>bool disabled = 11;</code>\n\n@param value The disabled to set.\n@return This builder for chaining."}
    :boolean]
   [:keyAlgorithm
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the algorithm (and possibly key size) for the key.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountKeyAlgorithm key_algorithm = 8;</code>\n\n@return The keyAlgorithm.",
     :setter-doc
       "<pre>\nSpecifies the algorithm (and possibly key size) for the key.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountKeyAlgorithm key_algorithm = 8;</code>\n\n@param value The keyAlgorithm to set.\n@return This builder for chaining."}
    [:enum {:closed true} "KEY_ALG_UNSPECIFIED" "KEY_ALG_RSA_1024"
     "KEY_ALG_RSA_2048"]]
   [:keyOrigin
    {:optional true,
     :getter-doc
       "<pre>\nThe key origin.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountKeyOrigin key_origin = 9;</code>\n\n@return The keyOrigin.",
     :setter-doc
       "<pre>\nThe key origin.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountKeyOrigin key_origin = 9;</code>\n\n@param value The keyOrigin to set.\n@return This builder for chaining."}
    [:enum {:closed true} "ORIGIN_UNSPECIFIED" "USER_PROVIDED"
     "GOOGLE_PROVIDED"]]
   [:keyType
    {:optional true,
     :getter-doc
       "<pre>\nThe key type.\n</pre>\n\n<code>.google.iam.admin.v1.ListServiceAccountKeysRequest.KeyType key_type = 10;</code>\n\n@return The keyType.",
     :setter-doc
       "<pre>\nThe key type.\n</pre>\n\n<code>.google.iam.admin.v1.ListServiceAccountKeysRequest.KeyType key_type = 10;</code>\n\n@param value The keyType to set.\n@return This builder for chaining."}
    [:enum {:closed true} "KEY_TYPE_UNSPECIFIED" "USER_MANAGED"
     "SYSTEM_MANAGED"]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe resource name of the service account key in the following format\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}/keys/{key}`.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe resource name of the service account key in the following format\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}/keys/{key}`.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:privateKeyData
    {:optional true,
     :getter-doc
       "<pre>\nThe private key data. Only provided in `CreateServiceAccountKey`\nresponses. Make sure to keep the private key data secure because it\nallows for the assertion of the service account identity.\nWhen base64 decoded, the private key data can be used to authenticate with\nGoogle API client libraries and with\n&lt;a href=\"/sdk/gcloud/reference/auth/activate-service-account\"&gt;gcloud\nauth activate-service-account&lt;/a&gt;.\n</pre>\n\n<code>bytes private_key_data = 3;</code>\n\n@return The privateKeyData.",
     :setter-doc
       "<pre>\nThe private key data. Only provided in `CreateServiceAccountKey`\nresponses. Make sure to keep the private key data secure because it\nallows for the assertion of the service account identity.\nWhen base64 decoded, the private key data can be used to authenticate with\nGoogle API client libraries and with\n&lt;a href=\"/sdk/gcloud/reference/auth/activate-service-account\"&gt;gcloud\nauth activate-service-account&lt;/a&gt;.\n</pre>\n\n<code>bytes private_key_data = 3;</code>\n\n@param value The privateKeyData to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:privateKeyType
    {:optional true,
     :getter-doc
       "<pre>\nThe output format for the private key.\nOnly provided in `CreateServiceAccountKey` responses, not\nin `GetServiceAccountKey` or `ListServiceAccountKey` responses.\n\nGoogle never exposes system-managed private keys, and never retains\nuser-managed private keys.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountPrivateKeyType private_key_type = 2;</code>\n\n@return The privateKeyType.",
     :setter-doc
       "<pre>\nThe output format for the private key.\nOnly provided in `CreateServiceAccountKey` responses, not\nin `GetServiceAccountKey` or `ListServiceAccountKey` responses.\n\nGoogle never exposes system-managed private keys, and never retains\nuser-managed private keys.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountPrivateKeyType private_key_type = 2;</code>\n\n@param value The privateKeyType to set.\n@return This builder for chaining."}
    [:enum {:closed true} "TYPE_UNSPECIFIED" "TYPE_PKCS12_FILE"
     "TYPE_GOOGLE_CREDENTIALS_FILE"]]
   [:publicKeyData
    {:optional true,
     :getter-doc
       "<pre>\nThe public key data. Only provided in `GetServiceAccountKey` responses.\n</pre>\n\n<code>bytes public_key_data = 7;</code>\n\n@return The publicKeyData.",
     :setter-doc
       "<pre>\nThe public key data. Only provided in `GetServiceAccountKey` responses.\n</pre>\n\n<code>bytes public_key_data = 7;</code>\n\n@param value The publicKeyData to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:validAfterTime
    {:optional true,
     :getter-doc
       "<pre>\nThe key can be used after this timestamp.\n</pre>\n\n<code>.google.protobuf.Timestamp valid_after_time = 4;</code>\n\n@return The validAfterTime.",
     :setter-doc
       "<pre>\nThe key can be used after this timestamp.\n</pre>\n\n<code>.google.protobuf.Timestamp valid_after_time = 4;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:validBeforeTime
    {:optional true,
     :getter-doc
       "<pre>\nThe key can be used before this timestamp.\nFor system-managed key pairs, this timestamp is the end time for the\nprivate key signing operation. The public key could still be used\nfor verification for a few hours after this time.\n</pre>\n\n<code>.google.protobuf.Timestamp valid_before_time = 5;</code>\n\n@return The validBeforeTime.",
     :setter-doc
       "<pre>\nThe key can be used before this timestamp.\nFor system-managed key pairs, this timestamp is the end time for the\nprivate key signing operation. The public key could still be used\nfor verification for a few hours after this time.\n</pre>\n\n<code>.google.protobuf.Timestamp valid_before_time = 5;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.iam-admin.v1.ServiceAccountKey"
                          {:gcp.iam-admin.v1/ServiceAccountKey schema})