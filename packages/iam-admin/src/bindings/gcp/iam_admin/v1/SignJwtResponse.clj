;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.SignJwtResponse
  {:doc
     "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignJwtResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.SignJwtResponse"
   :gcp.dev/certification
     {:base-seed 1798637257252
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257252 :standard 1798637257253 :stress 1798637257254}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.254953778Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 SignJwtResponse SignJwtResponse$Builder]))

(declare from-edn to-edn)

(defn ^SignJwtResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/SignJwtResponse arg :from-edn)
  (let [builder (SignJwtResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^SignJwtResponse arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.iam-admin.v1/SignJwtResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDeprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.SignJwtResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/SignJwtResponse}])

(global/include-registry! "gcp.iam-admin.v1.SignJwtResponse"
                          {:gcp.iam-admin.v1/SignJwtResponse schema})