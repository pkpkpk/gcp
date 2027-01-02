;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GitHubEnterpriseSecrets
  {:doc
     "GitHubEnterpriseSecrets represents the names of all necessary secrets in\nSecret Manager for a GitHub Enterprise server.\nFormat is: projects/<project number>/secrets/<secret name>.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitHubEnterpriseSecrets`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.GitHubEnterpriseSecrets"
   :gcp.dev/certification
     {:base-seed 1798854183641
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183641 :standard 1798854183642 :stress 1798854183643}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.645355606Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GitHubEnterpriseSecrets
            GitHubEnterpriseSecrets$Builder]))

(declare from-edn to-edn)

(defn ^GitHubEnterpriseSecrets from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GitHubEnterpriseSecrets arg :from-edn)
  (let [builder (GitHubEnterpriseSecrets/newBuilder)]
    (when (some? (get arg :oauthClientIdVersionName))
      (.setOauthClientIdVersionName builder
                                    (get arg :oauthClientIdVersionName)))
    (when (some? (get arg :oauthSecretVersionName))
      (.setOauthSecretVersionName builder (get arg :oauthSecretVersionName)))
    (when (some? (get arg :privateKeyVersionName))
      (.setPrivateKeyVersionName builder (get arg :privateKeyVersionName)))
    (when (some? (get arg :webhookSecretVersionName))
      (.setWebhookSecretVersionName builder
                                    (get arg :webhookSecretVersionName)))
    (.build builder)))

(defn to-edn
  [^GitHubEnterpriseSecrets arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getOauthClientIdVersionName arg)
                         (not= ""))
                  (assoc :oauthClientIdVersionName
                    (.getOauthClientIdVersionName arg))
                (some->> (.getOauthSecretVersionName arg)
                         (not= ""))
                  (assoc :oauthSecretVersionName
                    (.getOauthSecretVersionName arg))
                (some->> (.getPrivateKeyVersionName arg)
                         (not= ""))
                  (assoc :privateKeyVersionName (.getPrivateKeyVersionName arg))
                (some->> (.getWebhookSecretVersionName arg)
                         (not= ""))
                  (assoc :webhookSecretVersionName
                    (.getWebhookSecretVersionName arg)))]
      (global/strict! :gcp.cloudbuild.v1/GitHubEnterpriseSecrets res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "GitHubEnterpriseSecrets represents the names of all necessary secrets in\nSecret Manager for a GitHub Enterprise server.\nFormat is: projects/<project number>/secrets/<secret name>.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitHubEnterpriseSecrets`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GitHubEnterpriseSecrets}
   [:oauthClientIdVersionName
    {:optional true,
     :doc
       "The resource name for the OAuth client ID secret version in Secret Manager.\n\n`string oauth_client_id_version_name = 8 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:oauthSecretVersionName
    {:optional true,
     :doc
       "The resource name for the OAuth secret secret version in Secret Manager.\n\n`string oauth_secret_version_name = 7 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:privateKeyVersionName
    {:optional true,
     :doc
       "The resource name for the private key secret version.\n\n`string private_key_version_name = 5 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookSecretVersionName
    {:optional true,
     :doc
       "The resource name for the webhook secret secret version in Secret Manager.\n\n`string webhook_secret_version_name = 6 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GitHubEnterpriseSecrets"
                          {:gcp.cloudbuild.v1/GitHubEnterpriseSecrets schema})