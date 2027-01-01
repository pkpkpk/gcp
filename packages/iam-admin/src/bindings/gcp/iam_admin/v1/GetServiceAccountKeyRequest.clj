;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.GetServiceAccountKeyRequest
  {:doc
     "<pre>\nThe service account key get by id request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.GetServiceAccountKeyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.GetServiceAccountKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798637256766
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256766 :standard 1798637256767 :stress 1798637256768}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.770672685Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 GetServiceAccountKeyRequest
            GetServiceAccountKeyRequest$Builder ServiceAccountPublicKeyType]))

(declare from-edn to-edn)

(defn ^GetServiceAccountKeyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/GetServiceAccountKeyRequest arg :from-edn)
  (let [builder (GetServiceAccountKeyRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :publicKeyType))
      (.setPublicKeyType builder
                         (ServiceAccountPublicKeyType/valueOf
                           (get arg :publicKeyType))))
    (.build builder)))

(defn to-edn
  [^GetServiceAccountKeyRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getPublicKeyType arg) (assoc :publicKeyType
                                          (.name (.getPublicKeyType arg))))]
      (global/strict! :gcp.iam-admin.v1/GetServiceAccountKeyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account key get by id request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.GetServiceAccountKeyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/GetServiceAccountKeyRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the service account key in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}/keys/{key}`.\n\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the service account key in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}/keys/{key}`.\n\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:publicKeyType
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The output format of the public key. The default is `TYPE_NONE`, which\nmeans that the public key is not returned.\n</pre>\n\n<code>\n.google.iam.admin.v1.ServiceAccountPublicKeyType public_key_type = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The publicKeyType.",
     :setter-doc
       "<pre>\nOptional. The output format of the public key. The default is `TYPE_NONE`, which\nmeans that the public key is not returned.\n</pre>\n\n<code>\n.google.iam.admin.v1.ServiceAccountPublicKeyType public_key_type = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The publicKeyType to set.\n@return This builder for chaining."}
    [:enum {:closed true} "TYPE_NONE" "TYPE_X509_PEM_FILE"
     "TYPE_RAW_PUBLIC_KEY"]]])

(global/include-registry! "gcp.iam-admin.v1.GetServiceAccountKeyRequest"
                          {:gcp.iam-admin.v1/GetServiceAccountKeyRequest
                             schema})