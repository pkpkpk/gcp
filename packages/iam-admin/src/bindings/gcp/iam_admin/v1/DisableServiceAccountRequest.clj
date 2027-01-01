;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.DisableServiceAccountRequest
  {:doc
     "<pre>\nThe service account disable request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.DisableServiceAccountRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.DisableServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798637257864
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257864 :standard 1798637257865 :stress 1798637257866}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.867988027Z"}}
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
      "<pre>\nThe service account disable request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.DisableServiceAccountRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/DisableServiceAccountRequest}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.DisableServiceAccountRequest"
                          {:gcp.iam-admin.v1/DisableServiceAccountRequest
                             schema})