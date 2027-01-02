;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GitHubEnterpriseConfig
  {:doc
     "GitHubEnterpriseConfig represents a configuration for a GitHub Enterprise\nserver.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitHubEnterpriseConfig`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.GitHubEnterpriseConfig"
   :gcp.dev/certification
     {:base-seed 1798854183684
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183684 :standard 1798854183685 :stress 1798854183686}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.693035036Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.cloudbuild.v1.GitHubEnterpriseSecrets :as
             GitHubEnterpriseSecrets]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GitHubEnterpriseConfig
            GitHubEnterpriseConfig$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^GitHubEnterpriseConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GitHubEnterpriseConfig arg :from-edn)
  (let [builder (GitHubEnterpriseConfig/newBuilder)]
    (when (some? (get arg :appId)) (.setAppId builder (long (get arg :appId))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :hostUrl)) (.setHostUrl builder (get arg :hostUrl)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :peeredNetwork))
      (.setPeeredNetwork builder (get arg :peeredNetwork)))
    (when (some? (get arg :secrets))
      (.setSecrets builder
                   (GitHubEnterpriseSecrets/from-edn (get arg :secrets))))
    (when (some? (get arg :sslCa)) (.setSslCa builder (get arg :sslCa)))
    (when (some? (get arg :webhookKey))
      (.setWebhookKey builder (get arg :webhookKey)))
    (.build builder)))

(defn to-edn
  [^GitHubEnterpriseConfig arg]
  (when arg
    (let [res (cond-> {:appId (.getAppId arg)}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getHostUrl arg)
                         (not= ""))
                  (assoc :hostUrl (.getHostUrl arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getPeeredNetwork arg)
                         (not= ""))
                  (assoc :peeredNetwork (.getPeeredNetwork arg))
                (.hasSecrets arg) (assoc :secrets
                                    (GitHubEnterpriseSecrets/to-edn (.getSecrets
                                                                      arg)))
                (some->> (.getSslCa arg)
                         (not= ""))
                  (assoc :sslCa (.getSslCa arg))
                (some->> (.getWebhookKey arg)
                         (not= ""))
                  (assoc :webhookKey (.getWebhookKey arg)))]
      (global/strict! :gcp.cloudbuild.v1/GitHubEnterpriseConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "GitHubEnterpriseConfig represents a configuration for a GitHub Enterprise\nserver.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitHubEnterpriseConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GitHubEnterpriseConfig}
   [:appId
    {:doc
       "Required. The GitHub app id of the Cloud Build app on the GitHub Enterprise\nserver.\n\n`int64 app_id = 4 [(.google.api.field_behavior) = REQUIRED];`"}
    :i64]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time when the installation was associated with the project.\n\n`.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:displayName
    {:optional true,
     :doc
       "Optional. Name to display for this config.\n\n`string display_name = 11 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:hostUrl
    {:optional true,
     :doc
       "The URL of the github enterprise host the configuration is for.\n\n`string host_url = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Identifier. The full resource name for the GitHubEnterpriseConfig\nFor example:\n\"projects/{$project_id}/locations/{$location_id}/githubEnterpriseConfigs/{$config_id}\"\n\n`string name = 7 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:peeredNetwork
    {:optional true,
     :doc
       "Optional. The network to be used when reaching out to the GitHub\nEnterprise server. The VPC network must be enabled for private\nservice connection. This should be set if the GitHub Enterprise server is\nhosted on-premises and not reachable by public internet.\nIf this field is left empty, no network peering will occur and calls to\nthe GitHub Enterprise server will be made over the public internet.\nMust be in the format\n`projects/{project}/global/networks/{network}`, where {project}\nis a project number or id and {network} is the name of a\nVPC network in the project.\n\n`string peered_network = 9 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:secrets
    {:optional true,
     :doc
       "Optional. Names of secrets in Secret Manager.\n\n`.google.devtools.cloudbuild.v1.GitHubEnterpriseSecrets secrets = 10 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.cloudbuild.v1/GitHubEnterpriseSecrets]
   [:sslCa
    {:optional true,
     :doc
       "Optional. SSL certificate to use for requests to GitHub Enterprise.\n\n`string ssl_ca = 12 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookKey
    {:optional true,
     :doc
       "The key that should be attached to webhook calls to the ReceiveWebhook\nendpoint.\n\n`string webhook_key = 8;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GitHubEnterpriseConfig"
                          {:gcp.cloudbuild.v1/GitHubEnterpriseConfig schema})