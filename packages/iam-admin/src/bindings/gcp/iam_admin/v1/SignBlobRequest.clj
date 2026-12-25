;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.SignBlobRequest
  {:doc
     "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign blob request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignBlobRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.SignBlobRequest"
   :gcp.dev/certification
     {:base-seed 1798145837327
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798145837327 :standard 1798145837328 :stress 1798145837329}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:57:18.536586107Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 SignBlobRequest SignBlobRequest$Builder]))

(declare from-edn to-edn)

(defn ^SignBlobRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/SignBlobRequest arg :from-edn)
  (let [builder (SignBlobRequest/newBuilder)] (.build builder)))

(defn to-edn
  [^SignBlobRequest arg]
  {:post [(global/strict! :gcp.iam-admin.v1/SignBlobRequest % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign blob request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignBlobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/SignBlobRequest}])

(global/include-registry! "gcp.iam-admin.v1.SignBlobRequest"
                          {:gcp.iam-admin.v1/SignBlobRequest schema})