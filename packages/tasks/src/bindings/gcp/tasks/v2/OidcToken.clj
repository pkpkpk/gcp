;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.OidcToken
  {:doc
     "<pre>\nContains information needed for generating an\n[OpenID Connect\ntoken](https://developers.google.com/identity/protocols/OpenIDConnect).\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.OidcToken}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.OidcToken"
   :gcp.dev/certification
     {:base-seed 1798409762229
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409762229 :standard 1798409762230 :stress 1798409762231}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:16:06.420595901Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 OidcToken OidcToken$Builder]))

(declare from-edn to-edn)

(defn ^OidcToken from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/OidcToken arg :from-edn)
  (let [builder (OidcToken/newBuilder)]
    (when (some? (get arg :audience))
      (.setAudience builder (get arg :audience)))
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (.build builder)))

(defn to-edn
  [^OidcToken arg]
  {:post [(global/strict! :gcp.tasks.v2/OidcToken % :to-edn)]}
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
      "<pre>\nContains information needed for generating an\n[OpenID Connect\ntoken](https://developers.google.com/identity/protocols/OpenIDConnect).\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.OidcToken}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/OidcToken}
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
       "<pre>\n[Service account email](https://cloud.google.com/iam/docs/service-accounts)\nto be used for generating OIDC token.\nThe service account must be within the same project as the queue. The\ncaller must have iam.serviceAccounts.actAs permission for the service\naccount.\n</pre>\n\n<code>string service_account_email = 1;</code>\n\n@return The serviceAccountEmail.",
     :setter-doc
       "<pre>\n[Service account email](https://cloud.google.com/iam/docs/service-accounts)\nto be used for generating OIDC token.\nThe service account must be within the same project as the queue. The\ncaller must have iam.serviceAccounts.actAs permission for the service\naccount.\n</pre>\n\n<code>string service_account_email = 1;</code>\n\n@param value The serviceAccountEmail to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.OidcToken"
                          {:gcp.tasks.v2/OidcToken schema})