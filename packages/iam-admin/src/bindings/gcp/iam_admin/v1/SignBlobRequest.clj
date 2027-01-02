;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.SignBlobRequest
  {:doc
     "Deprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign blob request.\n\nProtobuf type `google.iam.admin.v1.SignBlobRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.SignBlobRequest"
   :gcp.dev/certification
     {:base-seed 1798842871180
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871180 :standard 1798842871181 :stress 1798842871182}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.183137807Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 SignBlobRequest SignBlobRequest$Builder]))

(declare from-edn to-edn)

(defn ^SignBlobRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/SignBlobRequest arg :from-edn)
  (let [builder (SignBlobRequest/newBuilder)] (.build builder)))

(defn to-edn
  [^SignBlobRequest arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.iam-admin.v1/SignBlobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Deprecated. [Migrate to Service Account Credentials\nAPI](https://cloud.google.com/iam/help/credentials/migrate-api).\n\nThe service account sign blob request.\n\nProtobuf type `google.iam.admin.v1.SignBlobRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/SignBlobRequest}])

(global/include-registry! "gcp.iam-admin.v1.SignBlobRequest"
                          {:gcp.iam-admin.v1/SignBlobRequest schema})