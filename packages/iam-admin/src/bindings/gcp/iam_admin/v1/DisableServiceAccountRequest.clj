;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.DisableServiceAccountRequest
  {:doc
     "The service account disable request.\n\nProtobuf type `google.iam.admin.v1.DisableServiceAccountRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.DisableServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798842872668
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842872668 :standard 1798842872669 :stress 1798842872670}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.670962284Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 DisableServiceAccountRequest
            DisableServiceAccountRequest$Builder]))

(declare from-edn to-edn)

(defn ^DisableServiceAccountRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/DisableServiceAccountRequest arg :from-edn)
  (let [builder (DisableServiceAccountRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DisableServiceAccountRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.iam-admin.v1/DisableServiceAccountRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The service account disable request.\n\nProtobuf type `google.iam.admin.v1.DisableServiceAccountRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/DisableServiceAccountRequest}
   [:name
    {:optional true,
     :doc
       "The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.DisableServiceAccountRequest"
                          {:gcp.iam-admin.v1/DisableServiceAccountRequest
                             schema})