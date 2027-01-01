;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.OAuthToken
  {:doc
     "<pre>\nContains information needed for generating an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2).\nThis type of authorization should generally only be used when calling Google\nAPIs hosted on *.googleapis.com.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.OAuthToken}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.OAuthToken"
   :gcp.dev/certification
     {:base-seed 1798637263792
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637263792 :standard 1798637263793 :stress 1798637263794}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:43.795562794Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 OAuthToken OAuthToken$Builder]))

(declare from-edn to-edn)

(defn ^OAuthToken from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/OAuthToken arg :from-edn)
  (let [builder (OAuthToken/newBuilder)]
    (when (some? (get arg :scope)) (.setScope builder (get arg :scope)))
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (.build builder)))

(defn to-edn
  [^OAuthToken arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getScope arg)
                         (not= ""))
                  (assoc :scope (.getScope arg))
                (some->> (.getServiceAccountEmail arg)
                         (not= ""))
                  (assoc :serviceAccountEmail (.getServiceAccountEmail arg)))]
      (global/strict! :gcp.scheduler.v1/OAuthToken res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nContains information needed for generating an\n[OAuth token](https://developers.google.com/identity/protocols/OAuth2).\nThis type of authorization should generally only be used when calling Google\nAPIs hosted on *.googleapis.com.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.OAuthToken}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/OAuthToken}
   [:scope
    {:optional true,
     :getter-doc
       "<pre>\nOAuth scope to be used for generating OAuth access token.\nIf not specified, \"https://www.googleapis.com/auth/cloud-platform\"\nwill be used.\n</pre>\n\n<code>string scope = 2;</code>\n\n@return The scope.",
     :setter-doc
       "<pre>\nOAuth scope to be used for generating OAuth access token.\nIf not specified, \"https://www.googleapis.com/auth/cloud-platform\"\nwill be used.\n</pre>\n\n<code>string scope = 2;</code>\n\n@param value The scope to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccountEmail
    {:optional true,
     :getter-doc
       "<pre>\n[Service account email](https://cloud.google.com/iam/docs/service-accounts)\nto be used for generating OAuth token.\nThe service account must be within the same project as the job. The caller\nmust have iam.serviceAccounts.actAs permission for the service account.\n</pre>\n\n<code>string service_account_email = 1;</code>\n\n@return The serviceAccountEmail.",
     :setter-doc
       "<pre>\n[Service account email](https://cloud.google.com/iam/docs/service-accounts)\nto be used for generating OAuth token.\nThe service account must be within the same project as the job. The caller\nmust have iam.serviceAccounts.actAs permission for the service account.\n</pre>\n\n<code>string service_account_email = 1;</code>\n\n@param value The serviceAccountEmail to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.OAuthToken"
                          {:gcp.scheduler.v1/OAuthToken schema})