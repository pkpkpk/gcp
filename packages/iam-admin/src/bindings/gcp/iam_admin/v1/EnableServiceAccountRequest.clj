;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.EnableServiceAccountRequest
  {:doc
     "<pre>\nThe service account enable request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.EnableServiceAccountRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.EnableServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798113643475
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113643475 :standard 1798113643476 :stress 1798113643477}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:00:44.298771521Z"}}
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
  {:post
     [(global/strict! :gcp.iam-admin.v1/EnableServiceAccountRequest % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account enable request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.EnableServiceAccountRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/EnableServiceAccountRequest}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.EnableServiceAccountRequest"
                          {:gcp.iam-admin.v1/EnableServiceAccountRequest
                             schema})