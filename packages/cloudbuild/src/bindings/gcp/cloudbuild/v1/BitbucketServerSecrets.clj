;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BitbucketServerSecrets
  {:doc
     "BitbucketServerSecrets represents the secrets in Secret Manager for a\nBitbucket Server.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerSecrets`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BitbucketServerSecrets"
   :gcp.dev/certification
     {:base-seed 1798854189640
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189640 :standard 1798854189641 :stress 1798854189642}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.644518655Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BitbucketServerSecrets
            BitbucketServerSecrets$Builder]))

(declare from-edn to-edn)

(defn ^BitbucketServerSecrets from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BitbucketServerSecrets arg :from-edn)
  (let [builder (BitbucketServerSecrets/newBuilder)]
    (when (some? (get arg :adminAccessTokenVersionName))
      (.setAdminAccessTokenVersionName builder
                                       (get arg :adminAccessTokenVersionName)))
    (when (some? (get arg :readAccessTokenVersionName))
      (.setReadAccessTokenVersionName builder
                                      (get arg :readAccessTokenVersionName)))
    (when (some? (get arg :webhookSecretVersionName))
      (.setWebhookSecretVersionName builder
                                    (get arg :webhookSecretVersionName)))
    (.build builder)))

(defn to-edn
  [^BitbucketServerSecrets arg]
  (when arg
    (let [res (cond-> {:adminAccessTokenVersionName
                         (.getAdminAccessTokenVersionName arg),
                       :readAccessTokenVersionName
                         (.getReadAccessTokenVersionName arg),
                       :webhookSecretVersionName (.getWebhookSecretVersionName
                                                   arg)})]
      (global/strict! :gcp.cloudbuild.v1/BitbucketServerSecrets res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "BitbucketServerSecrets represents the secrets in Secret Manager for a\nBitbucket Server.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerSecrets`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerSecrets}
   [:adminAccessTokenVersionName
    {:doc
       "Required. The resource name for the admin access token's secret version.\n\n`string admin_access_token_version_name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:readAccessTokenVersionName
    {:doc
       "Required. The resource name for the read access token's secret version.\n\n`string read_access_token_version_name = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookSecretVersionName
    {:doc
       "Required. Immutable. The resource name for the webhook secret's secret\nversion. Once this field has been set, it cannot be changed. If you need to\nchange it, please create another BitbucketServerConfig.\n\n`string webhook_secret_version_name = 3 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = IMMUTABLE, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.BitbucketServerSecrets"
                          {:gcp.cloudbuild.v1/BitbucketServerSecrets schema})