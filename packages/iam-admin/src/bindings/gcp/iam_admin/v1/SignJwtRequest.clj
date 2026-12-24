;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.SignJwtRequest
  {:doc
     "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignJwtRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.SignJwtRequest"
   :gcp.dev/certification
     {:base-seed 1798113644462
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113644462 :standard 1798113644463 :stress 1798113644464}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:00:45.288788276Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 SignJwtRequest SignJwtRequest$Builder]))

(declare from-edn to-edn)

(defn ^SignJwtRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/SignJwtRequest arg :from-edn)
  (let [builder (SignJwtRequest/newBuilder)] (.build builder)))

(defn to-edn
  [^SignJwtRequest arg]
  {:post [(global/strict! :gcp.iam-admin.v1/SignJwtRequest % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignJwtRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/SignJwtRequest}])

(global/include-registry! "gcp.iam-admin.v1.SignJwtRequest"
                          {:gcp.iam-admin.v1/SignJwtRequest schema})