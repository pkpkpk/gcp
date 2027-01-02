;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.GetServiceAccountKeyRequest
  {:doc
     "The service account key get by id request.\n\nProtobuf type `google.iam.admin.v1.GetServiceAccountKeyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.GetServiceAccountKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798842871213
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871213 :standard 1798842871214 :stress 1798842871215}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.217903580Z"}}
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
      "The service account key get by id request.\n\nProtobuf type `google.iam.admin.v1.GetServiceAccountKeyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/GetServiceAccountKeyRequest}
   [:name
    {:doc
       "Required. The resource name of the service account key in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}/keys/{key}`.\n\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:publicKeyType
    {:optional true,
     :doc
       "Optional. The output format of the public key. The default is `TYPE_NONE`, which\nmeans that the public key is not returned.\n\n`.google.iam.admin.v1.ServiceAccountPublicKeyType public_key_type = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "TYPE_NONE" "TYPE_X509_PEM_FILE"
     "TYPE_RAW_PUBLIC_KEY"]]])

(global/include-registry! "gcp.iam-admin.v1.GetServiceAccountKeyRequest"
                          {:gcp.iam-admin.v1/GetServiceAccountKeyRequest
                             schema})