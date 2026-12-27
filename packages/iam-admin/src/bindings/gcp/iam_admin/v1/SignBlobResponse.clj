;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.SignBlobResponse
  {:doc
     "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign blob response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignBlobResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.SignBlobResponse"
   :gcp.dev/certification
     {:base-seed 1798407135018
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798407135018 :standard 1798407135019 :stress 1798407135020}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:32:17.444053013Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 SignBlobResponse SignBlobResponse$Builder]))

(declare from-edn to-edn)

(defn ^SignBlobResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/SignBlobResponse arg :from-edn)
  (let [builder (SignBlobResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^SignBlobResponse arg]
  {:post [(global/strict! :gcp.iam-admin.v1/SignBlobResponse % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign blob response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignBlobResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/SignBlobResponse}])

(global/include-registry! "gcp.iam-admin.v1.SignBlobResponse"
                          {:gcp.iam-admin.v1/SignBlobResponse schema})