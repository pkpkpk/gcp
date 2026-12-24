;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.SignJwtResponse
  {:doc
     "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignJwtResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.SignJwtResponse"
   :gcp.dev/certification
     {:base-seed 1798113651624
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113651624 :standard 1798113651625 :stress 1798113651626}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:00:52.465873974Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 SignJwtResponse SignJwtResponse$Builder]))

(declare from-edn to-edn)

(defn ^SignJwtResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/SignJwtResponse arg :from-edn)
  (let [builder (SignJwtResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^SignJwtResponse arg]
  {:post [(global/strict! :gcp.iam-admin.v1/SignJwtResponse % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignJwtResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/SignJwtResponse}])

(global/include-registry! "gcp.iam-admin.v1.SignJwtResponse"
                          {:gcp.iam-admin.v1/SignJwtResponse schema})