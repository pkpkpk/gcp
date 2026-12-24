;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.EnableServiceAccountKeyRequest
  {:doc
     "<pre>\nThe service account key enable request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.EnableServiceAccountKeyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.EnableServiceAccountKeyRequest"
   :gcp.dev/certification
     {:base-seed 1798113667354
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113667354 :standard 1798113667355 :stress 1798113667356}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:01:08.182605692Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 EnableServiceAccountKeyRequest
            EnableServiceAccountKeyRequest$Builder]))

(declare from-edn to-edn)

(defn ^EnableServiceAccountKeyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/EnableServiceAccountKeyRequest
                  arg
                  :from-edn)
  (let [builder (EnableServiceAccountKeyRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^EnableServiceAccountKeyRequest arg]
  {:post [(global/strict! :gcp.iam-admin.v1/EnableServiceAccountKeyRequest
                          %
                          :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account key enable request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.EnableServiceAccountKeyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/EnableServiceAccountKeyRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the service account key in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}/keys/{key}`.\n\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the service account key in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}/keys/{key}`.\n\nUsing `-` as a wildcard for the `PROJECT_ID` will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.EnableServiceAccountKeyRequest"
                          {:gcp.iam-admin.v1/EnableServiceAccountKeyRequest
                             schema})