;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.BitbucketCloudConfig
  {:doc
     "Configuration for connections to Bitbucket Cloud.\n\nProtobuf type `google.devtools.cloudbuild.v2.BitbucketCloudConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.BitbucketCloudConfig"
   :gcp.dev/certification
     {:base-seed 1798854183139
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183139 :standard 1798854183140 :stress 1798854183141}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.145261024Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v2.UserCredential :as UserCredential]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 BitbucketCloudConfig
            BitbucketCloudConfig$Builder]))

(declare from-edn to-edn)

(defn ^BitbucketCloudConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/BitbucketCloudConfig arg :from-edn)
  (let [builder (BitbucketCloudConfig/newBuilder)]
    (when (some? (get arg :authorizerCredential))
      (.setAuthorizerCredential builder
                                (UserCredential/from-edn
                                  (get arg :authorizerCredential))))
    (when (some? (get arg :readAuthorizerCredential))
      (.setReadAuthorizerCredential builder
                                    (UserCredential/from-edn
                                      (get arg :readAuthorizerCredential))))
    (when (some? (get arg :webhookSecretSecretVersion))
      (.setWebhookSecretSecretVersion builder
                                      (get arg :webhookSecretSecretVersion)))
    (when (some? (get arg :workspace))
      (.setWorkspace builder (get arg :workspace)))
    (.build builder)))

(defn to-edn
  [^BitbucketCloudConfig arg]
  (when arg
    (let [res (cond-> {:authorizerCredential (UserCredential/to-edn
                                               (.getAuthorizerCredential arg)),
                       :readAuthorizerCredential (UserCredential/to-edn
                                                   (.getReadAuthorizerCredential
                                                     arg)),
                       :webhookSecretSecretVersion
                         (.getWebhookSecretSecretVersion arg),
                       :workspace (.getWorkspace arg)})]
      (global/strict! :gcp.cloudbuild.v2/BitbucketCloudConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for connections to Bitbucket Cloud.\n\nProtobuf type `google.devtools.cloudbuild.v2.BitbucketCloudConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/BitbucketCloudConfig}
   [:authorizerCredential
    {:doc
       "Required. An access token with the `webhook`, `repository`,\n`repository:admin` and `pullrequest` scope access. It can be either a\nworkspace, project or repository access token. It's recommended to use a\nsystem account to generate these credentials.\n\n`.google.devtools.cloudbuild.v2.UserCredential authorizer_credential = 4 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/UserCredential]
   [:readAuthorizerCredential
    {:doc
       "Required. An access token with the `repository` access. It can be either a\nworkspace, project or repository access token. It's recommended to use a\nsystem account to generate the credentials.\n\n`.google.devtools.cloudbuild.v2.UserCredential read_authorizer_credential = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/UserCredential]
   [:webhookSecretSecretVersion
    {:doc
       "Required. SecretManager resource containing the webhook secret used to\nverify webhook events, formatted as `projects/*/secrets/*/versions/*`.\n\n`string webhook_secret_secret_version = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:workspace
    {:doc
       "Required. The Bitbucket Cloud Workspace ID to be connected to Google Cloud\nPlatform.\n\n`string workspace = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.BitbucketCloudConfig"
                          {:gcp.cloudbuild.v2/BitbucketCloudConfig schema})