;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.CreateServiceAccountKeyRequest
  {:doc
     "<pre>\nThe service account key create request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.CreateServiceAccountKeyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.CreateServiceAccountKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798637256462
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256462 :standard 1798637256463 :stress 1798637256464}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.467978339Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 CreateServiceAccountKeyRequest
            CreateServiceAccountKeyRequest$Builder ServiceAccountKeyAlgorithm
            ServiceAccountPrivateKeyType]))

(declare from-edn to-edn)

(defn ^CreateServiceAccountKeyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/CreateServiceAccountKeyRequest
                  arg
                  :from-edn)
  (let [builder (CreateServiceAccountKeyRequest/newBuilder)]
    (when (some? (get arg :keyAlgorithm))
      (.setKeyAlgorithm builder
                        (ServiceAccountKeyAlgorithm/valueOf
                          (get arg :keyAlgorithm))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :privateKeyType))
      (.setPrivateKeyType builder
                          (ServiceAccountPrivateKeyType/valueOf
                            (get arg :privateKeyType))))
    (.build builder)))

(defn to-edn
  [^CreateServiceAccountKeyRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getKeyAlgorithm arg) (assoc :keyAlgorithm
                                         (.name (.getKeyAlgorithm arg)))
                (.getPrivateKeyType arg) (assoc :privateKeyType
                                           (.name (.getPrivateKeyType arg))))]
      (global/strict! :gcp.iam-admin.v1/CreateServiceAccountKeyRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account key create request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.CreateServiceAccountKeyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/CreateServiceAccountKeyRequest}
   [:keyAlgorithm
    {:optional true,
     :getter-doc
       "<pre>\nWhich type of key and algorithm to use for the key.\nThe default is currently a 2K RSA key.  However this may change in the\nfuture.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountKeyAlgorithm key_algorithm = 3;</code>\n\n@return The keyAlgorithm.",
     :setter-doc
       "<pre>\nWhich type of key and algorithm to use for the key.\nThe default is currently a 2K RSA key.  However this may change in the\nfuture.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountKeyAlgorithm key_algorithm = 3;</code>\n\n@param value The keyAlgorithm to set.\n@return This builder for chaining."}
    [:enum {:closed true} "KEY_ALG_UNSPECIFIED" "KEY_ALG_RSA_1024"
     "KEY_ALG_RSA_2048"]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:privateKeyType
    {:optional true,
     :getter-doc
       "<pre>\nThe output format of the private key. The default value is\n`TYPE_GOOGLE_CREDENTIALS_FILE`, which is the Google Credentials File\nformat.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountPrivateKeyType private_key_type = 2;</code>\n\n@return The privateKeyType.",
     :setter-doc
       "<pre>\nThe output format of the private key. The default value is\n`TYPE_GOOGLE_CREDENTIALS_FILE`, which is the Google Credentials File\nformat.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccountPrivateKeyType private_key_type = 2;</code>\n\n@param value The privateKeyType to set.\n@return This builder for chaining."}
    [:enum {:closed true} "TYPE_UNSPECIFIED" "TYPE_PKCS12_FILE"
     "TYPE_GOOGLE_CREDENTIALS_FILE"]]])

(global/include-registry! "gcp.iam-admin.v1.CreateServiceAccountKeyRequest"
                          {:gcp.iam-admin.v1/CreateServiceAccountKeyRequest
                             schema})