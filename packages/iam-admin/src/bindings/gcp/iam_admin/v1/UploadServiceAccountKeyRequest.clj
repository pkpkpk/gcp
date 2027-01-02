;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.UploadServiceAccountKeyRequest
  {:doc
     "The service account key upload request.\n\nProtobuf type `google.iam.admin.v1.UploadServiceAccountKeyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.UploadServiceAccountKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798842872094
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842872094 :standard 1798842872095 :stress 1798842872096}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.111670403Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.admin.v1 UploadServiceAccountKeyRequest
            UploadServiceAccountKeyRequest$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^UploadServiceAccountKeyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/UploadServiceAccountKeyRequest
                  arg
                  :from-edn)
  (let [builder (UploadServiceAccountKeyRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :publicKeyData))
      (.setPublicKeyData builder
                         (protobuf/ByteString-from-edn (get arg
                                                            :publicKeyData))))
    (.build builder)))

(defn to-edn
  [^UploadServiceAccountKeyRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getPublicKeyData arg) (assoc :publicKeyData
                                          (protobuf/ByteString-to-edn
                                            (.getPublicKeyData arg))))]
      (global/strict! :gcp.iam-admin.v1/UploadServiceAccountKeyRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The service account key upload request.\n\nProtobuf type `google.iam.admin.v1.UploadServiceAccountKeyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/UploadServiceAccountKeyRequest}
   [:name
    {:optional true,
     :doc
       "The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:publicKeyData
    {:optional true,
     :doc
       "The public key to associate with the service account. Must be an RSA public\nkey that is wrapped in an X.509 v3 certificate. Include the first line,\n`-----BEGIN CERTIFICATE-----`, and the last line,\n`-----END CERTIFICATE-----`.\n\n`bytes public_key_data = 2;`"}
    :gcp.foreign.com.google.protobuf/ByteString]])

(global/include-registry! "gcp.iam-admin.v1.UploadServiceAccountKeyRequest"
                          {:gcp.iam-admin.v1/UploadServiceAccountKeyRequest
                             schema})