;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.OidcToken
  {:doc
     "<pre>\nContains information needed for generating an\n[OpenID Connect\ntoken](https://developers.google.com/identity/protocols/OpenIDConnect).\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.OidcToken}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.OidcToken"
   :gcp.dev/certification
     {:base-seed 1798408805742
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798408805742 :standard 1798408805743 :stress 1798408805744}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:00:08.709655945Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 OidcToken OidcToken$Builder]))

(declare from-edn to-edn)

(defn ^OidcToken from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/OidcToken arg :from-edn)
  (let [builder (OidcToken/newBuilder)]
    (when (some? (get arg :audience))
      (.setAudience builder (get arg :audience)))
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (.build builder)))

(defn to-edn
  [^OidcToken arg]
  {:post [(global/strict! :gcp.scheduler.v1/OidcToken % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getAudience arg)
               (not= ""))
        (assoc :audience (.getAudience arg))
      (some->> (.getServiceAccountEmail arg)
               (not= ""))
        (assoc :serviceAccountEmail (.getServiceAccountEmail arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nContains information needed for generating an\n[OpenID Connect\ntoken](https://developers.google.com/identity/protocols/OpenIDConnect).\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.OidcToken}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/OidcToken}
   [:audience
    {:optional true,
     :getter-doc
       "<pre>\nAudience to be used when generating OIDC token. If not specified, the URI\nspecified in target will be used.\n</pre>\n\n<code>string audience = 2;</code>\n\n@return The audience.",
     :setter-doc
       "<pre>\nAudience to be used when generating OIDC token. If not specified, the URI\nspecified in target will be used.\n</pre>\n\n<code>string audience = 2;</code>\n\n@param value The audience to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccountEmail
    {:optional true,
     :getter-doc
       "<pre>\n[Service account email](https://cloud.google.com/iam/docs/service-accounts)\nto be used for generating OIDC token.\nThe service account must be within the same project as the job. The caller\nmust have iam.serviceAccounts.actAs permission for the service account.\n</pre>\n\n<code>string service_account_email = 1;</code>\n\n@return The serviceAccountEmail.",
     :setter-doc
       "<pre>\n[Service account email](https://cloud.google.com/iam/docs/service-accounts)\nto be used for generating OIDC token.\nThe service account must be within the same project as the job. The caller\nmust have iam.serviceAccounts.actAs permission for the service account.\n</pre>\n\n<code>string service_account_email = 1;</code>\n\n@param value The serviceAccountEmail to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.OidcToken"
                          {:gcp.scheduler.v1/OidcToken schema})