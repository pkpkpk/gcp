;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.GetServiceAccountRequest
  {:doc
     "The service account get request.\n\nProtobuf type `google.iam.admin.v1.GetServiceAccountRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.GetServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798842872345
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842872345 :standard 1798842872346 :stress 1798842872347}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.348356577Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 GetServiceAccountRequest
            GetServiceAccountRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetServiceAccountRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/GetServiceAccountRequest arg :from-edn)
  (let [builder (GetServiceAccountRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetServiceAccountRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.iam-admin.v1/GetServiceAccountRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The service account get request.\n\nProtobuf type `google.iam.admin.v1.GetServiceAccountRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/GetServiceAccountRequest}
   [:name
    {:doc
       "Required. The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.GetServiceAccountRequest"
                          {:gcp.iam-admin.v1/GetServiceAccountRequest schema})