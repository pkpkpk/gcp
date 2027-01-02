;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.OAuthCredential
  {:doc
     "Represents an OAuth token of the account that authorized the Connection,\nand associated metadata.\n\nProtobuf type `google.devtools.cloudbuild.v2.OAuthCredential`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.OAuthCredential"
   :gcp.dev/certification
     {:base-seed 1798854183175
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183175 :standard 1798854183176 :stress 1798854183177}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.179195975Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 OAuthCredential OAuthCredential$Builder]))

(declare from-edn to-edn)

(defn ^OAuthCredential from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/OAuthCredential arg :from-edn)
  (let [builder (OAuthCredential/newBuilder)]
    (when (some? (get arg :oauthTokenSecretVersion))
      (.setOauthTokenSecretVersion builder (get arg :oauthTokenSecretVersion)))
    (when (some? (get arg :username))
      (.setUsername builder (get arg :username)))
    (.build builder)))

(defn to-edn
  [^OAuthCredential arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getOauthTokenSecretVersion arg)
                         (not= ""))
                  (assoc :oauthTokenSecretVersion
                    (.getOauthTokenSecretVersion arg))
                (some->> (.getUsername arg)
                         (not= ""))
                  (assoc :username (.getUsername arg)))]
      (global/strict! :gcp.cloudbuild.v2/OAuthCredential res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents an OAuth token of the account that authorized the Connection,\nand associated metadata.\n\nProtobuf type `google.devtools.cloudbuild.v2.OAuthCredential`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/OAuthCredential}
   [:oauthTokenSecretVersion
    {:optional true,
     :doc
       "A SecretManager resource containing the OAuth token that authorizes\nthe Cloud Build connection. Format: `projects/*/secrets/*/versions/*`.\n\n`string oauth_token_secret_version = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:username
    {:optional true,
     :read-only true,
     :doc
       "Output only. The username associated to this token.\n\n`string username = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.OAuthCredential"
                          {:gcp.cloudbuild.v2/OAuthCredential schema})