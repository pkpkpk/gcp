;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.BitbucketDataCenterConfig
  {:doc
     "Configuration for connections to Bitbucket Data Center.\n\nProtobuf type `google.devtools.cloudbuild.v2.BitbucketDataCenterConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.BitbucketDataCenterConfig"
   :gcp.dev/certification
     {:base-seed 1798854182986
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854182986 :standard 1798854182987 :stress 1798854182988}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:02.994973684Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v2.ServiceDirectoryConfig :as
             ServiceDirectoryConfig]
            [gcp.cloudbuild.v2.UserCredential :as UserCredential]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 BitbucketDataCenterConfig
            BitbucketDataCenterConfig$Builder]))

(declare from-edn to-edn)

(defn ^BitbucketDataCenterConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/BitbucketDataCenterConfig arg :from-edn)
  (let [builder (BitbucketDataCenterConfig/newBuilder)]
    (when (some? (get arg :authorizerCredential))
      (.setAuthorizerCredential builder
                                (UserCredential/from-edn
                                  (get arg :authorizerCredential))))
    (when (some? (get arg :hostUri)) (.setHostUri builder (get arg :hostUri)))
    (when (some? (get arg :readAuthorizerCredential))
      (.setReadAuthorizerCredential builder
                                    (UserCredential/from-edn
                                      (get arg :readAuthorizerCredential))))
    (when (some? (get arg :serverVersion))
      (.setServerVersion builder (get arg :serverVersion)))
    (when (some? (get arg :serviceDirectoryConfig))
      (.setServiceDirectoryConfig builder
                                  (ServiceDirectoryConfig/from-edn
                                    (get arg :serviceDirectoryConfig))))
    (when (some? (get arg :sslCa)) (.setSslCa builder (get arg :sslCa)))
    (when (some? (get arg :webhookSecretSecretVersion))
      (.setWebhookSecretSecretVersion builder
                                      (get arg :webhookSecretSecretVersion)))
    (.build builder)))

(defn to-edn
  [^BitbucketDataCenterConfig arg]
  (when arg
    (let [res (cond-> {:authorizerCredential (UserCredential/to-edn
                                               (.getAuthorizerCredential arg)),
                       :hostUri (.getHostUri arg),
                       :readAuthorizerCredential (UserCredential/to-edn
                                                   (.getReadAuthorizerCredential
                                                     arg)),
                       :webhookSecretSecretVersion
                         (.getWebhookSecretSecretVersion arg)}
                (some->> (.getServerVersion arg)
                         (not= ""))
                  (assoc :serverVersion (.getServerVersion arg))
                (.hasServiceDirectoryConfig arg)
                  (assoc :serviceDirectoryConfig
                    (ServiceDirectoryConfig/to-edn (.getServiceDirectoryConfig
                                                     arg)))
                (some->> (.getSslCa arg)
                         (not= ""))
                  (assoc :sslCa (.getSslCa arg)))]
      (global/strict! :gcp.cloudbuild.v2/BitbucketDataCenterConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for connections to Bitbucket Data Center.\n\nProtobuf type `google.devtools.cloudbuild.v2.BitbucketDataCenterConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/BitbucketDataCenterConfig}
   [:authorizerCredential
    {:doc
       "Required. A http access token with the `REPO_ADMIN` scope access.\n\n`.google.devtools.cloudbuild.v2.UserCredential authorizer_credential = 4 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/UserCredential]
   [:hostUri
    {:doc
       "Required. The URI of the Bitbucket Data Center instance or cluster this\nconnection is for.\n\n`string host_uri = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:readAuthorizerCredential
    {:doc
       "Required. A http access token with the `REPO_READ` access.\n\n`.google.devtools.cloudbuild.v2.UserCredential read_authorizer_credential = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/UserCredential]
   [:serverVersion
    {:optional true,
     :read-only true,
     :doc
       "Output only. Version of the Bitbucket Data Center running on the\n`host_uri`.\n\n`string server_version = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:serviceDirectoryConfig
    {:optional true,
     :doc
       "Optional. Configuration for using Service Directory to privately connect to\na Bitbucket Data Center. This should only be set if the Bitbucket Data\nCenter is hosted on-premises and not reachable by public internet. If this\nfield is left empty, calls to the Bitbucket Data Center will be made over\nthe public internet.\n\n`.google.devtools.cloudbuild.v2.ServiceDirectoryConfig service_directory_config = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.cloudbuild.v2/ServiceDirectoryConfig]
   [:sslCa
    {:optional true,
     :doc
       "Optional. SSL certificate to use for requests to the Bitbucket Data Center.\n\n`string ssl_ca = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookSecretSecretVersion
    {:doc
       "Required. Immutable. SecretManager resource containing the webhook secret\nused to verify webhook events, formatted as\n`projects/*/secrets/*/versions/*`.\n\n`string webhook_secret_secret_version = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = IMMUTABLE, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.BitbucketDataCenterConfig"
                          {:gcp.cloudbuild.v2/BitbucketDataCenterConfig schema})