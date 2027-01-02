;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.OidcToken
  {:doc
     "Contains information needed for generating an\n[OpenID Connect\ntoken](https://developers.google.com/identity/protocols/OpenIDConnect).\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n\nProtobuf type `google.cloud.tasks.v2.OidcToken`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.OidcToken"
   :gcp.dev/certification
     {:base-seed 1798842903585
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842903585 :standard 1798842903586 :stress 1798842903587}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:03.589168336Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getAudience arg)
                         (not= ""))
                  (assoc :audience (.getAudience arg))
                (some->> (.getServiceAccountEmail arg)
                         (not= ""))
                  (assoc :serviceAccountEmail (.getServiceAccountEmail arg)))]
      (global/strict! :gcp.tasks.v2/OidcToken res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Contains information needed for generating an\n[OpenID Connect\ntoken](https://developers.google.com/identity/protocols/OpenIDConnect).\nThis type of authorization can be used for many scenarios, including\ncalling Cloud Run, or endpoints where you intend to validate the token\nyourself.\n\nProtobuf type `google.cloud.tasks.v2.OidcToken`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/OidcToken}
   [:audience
    {:optional true,
     :doc
       "Audience to be used when generating OIDC token. If not specified, the URI\nspecified in target will be used.\n\n`string audience = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccountEmail
    {:optional true,
     :doc
       "[Service account email](https://cloud.google.com/iam/docs/service-accounts)\nto be used for generating OIDC token.\nThe service account must be within the same project as the queue. The\ncaller must have iam.serviceAccounts.actAs permission for the service\naccount.\n\n`string service_account_email = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.OidcToken"
                          {:gcp.tasks.v2/OidcToken schema})