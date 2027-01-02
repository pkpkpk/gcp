;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.GitLabConfig
  {:doc
     "Configuration for connections to gitlab.com or an instance of GitLab\nEnterprise.\n\nProtobuf type `google.devtools.cloudbuild.v2.GitLabConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.GitLabConfig"
   :gcp.dev/certification
     {:base-seed 1798854183303
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183303 :standard 1798854183304 :stress 1798854183305}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.311964432Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v2.ServiceDirectoryConfig :as
             ServiceDirectoryConfig]
            [gcp.cloudbuild.v2.UserCredential :as UserCredential]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 GitLabConfig GitLabConfig$Builder]))

(declare from-edn to-edn)

(defn ^GitLabConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/GitLabConfig arg :from-edn)
  (let [builder (GitLabConfig/newBuilder)]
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
  [^GitLabConfig arg]
  (when arg
    (let [res (cond-> {:authorizerCredential (UserCredential/to-edn
                                               (.getAuthorizerCredential arg)),
                       :readAuthorizerCredential (UserCredential/to-edn
                                                   (.getReadAuthorizerCredential
                                                     arg)),
                       :webhookSecretSecretVersion
                         (.getWebhookSecretSecretVersion arg)}
                (some->> (.getHostUri arg)
                         (not= ""))
                  (assoc :hostUri (.getHostUri arg))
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
      (global/strict! :gcp.cloudbuild.v2/GitLabConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for connections to gitlab.com or an instance of GitLab\nEnterprise.\n\nProtobuf type `google.devtools.cloudbuild.v2.GitLabConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/GitLabConfig}
   [:authorizerCredential
    {:doc
       "Required. A GitLab personal access token with the `api` scope access.\n\n`.google.devtools.cloudbuild.v2.UserCredential authorizer_credential = 4 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/UserCredential]
   [:hostUri
    {:optional true,
     :doc
       "The URI of the GitLab Enterprise host this connection is for.\nIf not specified, the default value is https://gitlab.com.\n\n`string host_uri = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:readAuthorizerCredential
    {:doc
       "Required. A GitLab personal access token with the minimum `read_api` scope\naccess.\n\n`.google.devtools.cloudbuild.v2.UserCredential read_authorizer_credential = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/UserCredential]
   [:serverVersion
    {:optional true,
     :read-only true,
     :doc
       "Output only. Version of the GitLab Enterprise server running on the\n`host_uri`.\n\n`string server_version = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:serviceDirectoryConfig
    {:optional true,
     :doc
       "Configuration for using Service Directory to privately connect to a GitLab\nEnterprise server. This should only be set if the GitLab Enterprise server\nis hosted on-premises and not reachable by public internet. If this field\nis left empty, calls to the GitLab Enterprise server will be made over the\npublic internet.\n\n`.google.devtools.cloudbuild.v2.ServiceDirectoryConfig service_directory_config = 5;`"}
    :gcp.cloudbuild.v2/ServiceDirectoryConfig]
   [:sslCa
    {:optional true,
     :doc
       "SSL certificate to use for requests to GitLab Enterprise.\n\n`string ssl_ca = 6;`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookSecretSecretVersion
    {:doc
       "Required. Immutable. SecretManager resource containing the webhook secret\nof a GitLab Enterprise project, formatted as\n`projects/*/secrets/*/versions/*`.\n\n`string webhook_secret_secret_version = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = IMMUTABLE, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.GitLabConfig"
                          {:gcp.cloudbuild.v2/GitLabConfig schema})