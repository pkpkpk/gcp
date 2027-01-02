;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.EnableServiceAccountRequest
  {:doc
     "The service account enable request.\n\nProtobuf type `google.iam.admin.v1.EnableServiceAccountRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.EnableServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798842871517
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871517 :standard 1798842871518 :stress 1798842871519}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.521812789Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 EnableServiceAccountRequest
            EnableServiceAccountRequest$Builder]))

(declare from-edn to-edn)

(defn ^EnableServiceAccountRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/EnableServiceAccountRequest arg :from-edn)
  (let [builder (EnableServiceAccountRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^EnableServiceAccountRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.iam-admin.v1/EnableServiceAccountRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The service account enable request.\n\nProtobuf type `google.iam.admin.v1.EnableServiceAccountRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/EnableServiceAccountRequest}
   [:name
    {:optional true,
     :doc
       "The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.EnableServiceAccountRequest"
                          {:gcp.iam-admin.v1/EnableServiceAccountRequest
                             schema})