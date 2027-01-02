;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.GitHubEnterpriseConfig
  {:doc
     "Configuration for connections to an instance of GitHub Enterprise.\n\nProtobuf type `google.devtools.cloudbuild.v2.GitHubEnterpriseConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.GitHubEnterpriseConfig"
   :gcp.dev/certification
     {:base-seed 1798854183254
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183254 :standard 1798854183255 :stress 1798854183256}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.261890622Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.cloudbuild.v2.ServiceDirectoryConfig :as
             ServiceDirectoryConfig]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 GitHubEnterpriseConfig
            GitHubEnterpriseConfig$Builder]))

(declare from-edn to-edn)

(defn ^GitHubEnterpriseConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/GitHubEnterpriseConfig arg :from-edn)
  (let [builder (GitHubEnterpriseConfig/newBuilder)]
    (when (some? (get arg :apiKey)) (.setApiKey builder (get arg :apiKey)))
    (when (some? (get arg :appId)) (.setAppId builder (long (get arg :appId))))
    (when (some? (get arg :appInstallationId))
      (.setAppInstallationId builder (long (get arg :appInstallationId))))
    (when (some? (get arg :appSlug)) (.setAppSlug builder (get arg :appSlug)))
    (when (some? (get arg :hostUri)) (.setHostUri builder (get arg :hostUri)))
    (when (some? (get arg :privateKeySecretVersion))
      (.setPrivateKeySecretVersion builder (get arg :privateKeySecretVersion)))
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
  [^GitHubEnterpriseConfig arg]
  (when arg
    (let [res (cond-> {:apiKey (.getApiKey arg), :hostUri (.getHostUri arg)}
                (.getAppId arg) (assoc :appId (.getAppId arg))
                (.getAppInstallationId arg) (assoc :appInstallationId
                                              (.getAppInstallationId arg))
                (some->> (.getAppSlug arg)
                         (not= ""))
                  (assoc :appSlug (.getAppSlug arg))
                (some->> (.getPrivateKeySecretVersion arg)
                         (not= ""))
                  (assoc :privateKeySecretVersion
                    (.getPrivateKeySecretVersion arg))
                (some->> (.getServerVersion arg)
                         (not= ""))
                  (assoc :serverVersion (.getServerVersion arg))
                (.hasServiceDirectoryConfig arg)
                  (assoc :serviceDirectoryConfig
                    (ServiceDirectoryConfig/to-edn (.getServiceDirectoryConfig
                                                     arg)))
                (some->> (.getSslCa arg)
                         (not= ""))
                  (assoc :sslCa (.getSslCa arg))
                (some->> (.getWebhookSecretSecretVersion arg)
                         (not= ""))
                  (assoc :webhookSecretSecretVersion
                    (.getWebhookSecretSecretVersion arg)))]
      (global/strict! :gcp.cloudbuild.v2/GitHubEnterpriseConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for connections to an instance of GitHub Enterprise.\n\nProtobuf type `google.devtools.cloudbuild.v2.GitHubEnterpriseConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/GitHubEnterpriseConfig}
   [:apiKey
    {:doc
       "Required. API Key used for authentication of webhook events.\n\n`string api_key = 12 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:appId
    {:optional true,
     :doc
       "Id of the GitHub App created from the manifest.\n\n`int64 app_id = 2;`"}
    :i64]
   [:appInstallationId
    {:optional true,
     :doc
       "ID of the installation of the GitHub App.\n\n`int64 app_installation_id = 9;`"}
    :i64]
   [:appSlug
    {:optional true,
     :doc "The URL-friendly name of the GitHub App.\n\n`string app_slug = 13;`"}
    [:string {:min 1, :gen/max 1}]]
   [:hostUri
    {:doc
       "Required. The URI of the GitHub Enterprise host this connection is for.\n\n`string host_uri = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:privateKeySecretVersion
    {:optional true,
     :doc
       "SecretManager resource containing the private key of the GitHub App,\nformatted as `projects/*/secrets/*/versions/*`.\n\n`string private_key_secret_version = 4 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:serverVersion
    {:optional true,
     :read-only true,
     :doc
       "Output only. GitHub Enterprise version installed at the host_uri.\n\n`string server_version = 14 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:serviceDirectoryConfig
    {:optional true,
     :doc
       "Configuration for using Service Directory to privately connect to a GitHub\nEnterprise server. This should only be set if the GitHub Enterprise server\nis hosted on-premises and not reachable by public internet. If this field\nis left empty, calls to the GitHub Enterprise server will be made over the\npublic internet.\n\n`.google.devtools.cloudbuild.v2.ServiceDirectoryConfig service_directory_config = 10;`"}
    :gcp.cloudbuild.v2/ServiceDirectoryConfig]
   [:sslCa
    {:optional true,
     :doc
       "SSL certificate to use for requests to GitHub Enterprise.\n\n`string ssl_ca = 11;`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookSecretSecretVersion
    {:optional true,
     :doc
       "SecretManager resource containing the webhook secret of the GitHub App,\nformatted as `projects/*/secrets/*/versions/*`.\n\n`string webhook_secret_secret_version = 5 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.GitHubEnterpriseConfig"
                          {:gcp.cloudbuild.v2/GitHubEnterpriseConfig schema})