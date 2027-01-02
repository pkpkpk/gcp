;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.SignJwtRequest
  {:doc
     "Deprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT request.\n\nProtobuf type `google.iam.admin.v1.SignJwtRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.SignJwtRequest"
   :gcp.dev/certification
     {:base-seed 1798842871543
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871543 :standard 1798842871544 :stress 1798842871545}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.546421589Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 SignJwtRequest SignJwtRequest$Builder]))

(declare from-edn to-edn)

(defn ^SignJwtRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/SignJwtRequest arg :from-edn)
  (let [builder (SignJwtRequest/newBuilder)] (.build builder)))

(defn to-edn
  [^SignJwtRequest arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.iam-admin.v1/SignJwtRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Deprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign JWT request.\n\nProtobuf type `google.iam.admin.v1.SignJwtRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/SignJwtRequest}])

(global/include-registry! "gcp.iam-admin.v1.SignJwtRequest"
                          {:gcp.iam-admin.v1/SignJwtRequest schema})