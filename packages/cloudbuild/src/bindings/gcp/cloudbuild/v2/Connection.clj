;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.Connection
  {:doc
     "A connection to a SCM like GitHub, GitHub Enterprise, Bitbucket Data Center,\nBitbucket Cloud or GitLab.\n\nProtobuf type `google.devtools.cloudbuild.v2.Connection`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.Connection"
   :gcp.dev/certification
     {:base-seed 1798854183423
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183423 :standard 1798854183424 :stress 1798854183425}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.478728587Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq simple-keyword? some->> some? when])
  (:require
    [gcp.cloudbuild.v2.BitbucketCloudConfig :as BitbucketCloudConfig]
    [gcp.cloudbuild.v2.BitbucketDataCenterConfig :as BitbucketDataCenterConfig]
    [gcp.cloudbuild.v2.GitHubConfig :as GitHubConfig]
    [gcp.cloudbuild.v2.GitHubEnterpriseConfig :as GitHubEnterpriseConfig]
    [gcp.cloudbuild.v2.GitLabConfig :as GitLabConfig]
    [gcp.cloudbuild.v2.InstallationState :as InstallationState]
    [gcp.foreign.com.google.protobuf :as protobuf]
    [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 Connection Connection$Builder
            Connection$ConnectionConfigCase]
           [com.google.protobuf Timestamp]))

(declare from-edn
         to-edn
         ConnectionConfigCase-from-edn
         ConnectionConfigCase-to-edn)

(def ConnectionConfigCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v2/Connection.ConnectionConfigCase} "GITHUB_CONFIG"
   "GITHUB_ENTERPRISE_CONFIG" "GITLAB_CONFIG" "BITBUCKET_DATA_CENTER_CONFIG"
   "BITBUCKET_CLOUD_CONFIG" "CONNECTIONCONFIG_NOT_SET"])

(defn ^Connection from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/Connection arg :from-edn)
  (let [builder (Connection/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :installationState))
      (.setInstallationState builder
                             (InstallationState/from-edn
                               (get arg :installationState))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (cond (contains? arg :bitbucketCloudConfig)
            (.setBitbucketCloudConfig builder
                                      (BitbucketCloudConfig/from-edn
                                        (get arg :bitbucketCloudConfig)))
          (contains? arg :bitbucketDataCenterConfig)
            (.setBitbucketDataCenterConfig builder
                                           (BitbucketDataCenterConfig/from-edn
                                             (get arg
                                                  :bitbucketDataCenterConfig)))
          (contains? arg :githubConfig)
            (.setGithubConfig builder
                              (GitHubConfig/from-edn (get arg :githubConfig)))
          (contains? arg :githubEnterpriseConfig)
            (.setGithubEnterpriseConfig builder
                                        (GitHubEnterpriseConfig/from-edn
                                          (get arg :githubEnterpriseConfig)))
          (contains? arg :gitlabConfig)
            (.setGitlabConfig builder
                              (GitLabConfig/from-edn (get arg :gitlabConfig))))
    (.build builder)))

(defn to-edn
  [^Connection arg]
  (when arg
    (let [res
            (let [res (cond-> {}
                        (seq (.getAnnotationsMap arg))
                          (assoc :annotations
                            (global/keywordize-keys (.getAnnotationsMap arg)))
                        (.hasCreateTime arg) (assoc :createTime
                                               (protobuf/Timestamp-to-edn
                                                 (.getCreateTime arg)))
                        (.getDisabled arg) (assoc :disabled (.getDisabled arg))
                        (some->> (.getEtag arg)
                                 (not= ""))
                          (assoc :etag (.getEtag arg))
                        (.hasInstallationState arg) (assoc :installationState
                                                      (InstallationState/to-edn
                                                        (.getInstallationState
                                                          arg)))
                        (some->> (.getName arg)
                                 (not= ""))
                          (assoc :name (.getName arg))
                        (.getReconciling arg) (assoc :reconciling
                                                (.getReconciling arg))
                        (.hasUpdateTime arg) (assoc :updateTime
                                               (protobuf/Timestamp-to-edn
                                                 (.getUpdateTime arg))))
                  res
                    (case (.name (.getConnectionConfigCase arg))
                      "BITBUCKET_CLOUD_CONFIG" (assoc res
                                                 :bitbucketCloudConfig
                                                   (BitbucketCloudConfig/to-edn
                                                     (.getBitbucketCloudConfig
                                                       arg)))
                      "BITBUCKET_DATA_CENTER_CONFIG"
                        (assoc res
                          :bitbucketDataCenterConfig
                            (BitbucketDataCenterConfig/to-edn
                              (.getBitbucketDataCenterConfig arg)))
                      "GITHUB_CONFIG" (assoc res
                                        :githubConfig (GitHubConfig/to-edn
                                                        (.getGithubConfig arg)))
                      "GITHUB_ENTERPRISE_CONFIG"
                        (assoc res
                          :githubEnterpriseConfig (GitHubEnterpriseConfig/to-edn
                                                    (.getGithubEnterpriseConfig
                                                      arg)))
                      "GITLAB_CONFIG" (assoc res
                                        :gitlabConfig (GitLabConfig/to-edn
                                                        (.getGitlabConfig arg)))
                      res)]
              res)]
      (global/strict! :gcp.cloudbuild.v2/Connection res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "A connection to a SCM like GitHub, GitHub Enterprise, Bitbucket Data Center,\nBitbucket Cloud or GitLab.\n\nProtobuf type `google.devtools.cloudbuild.v2.Connection`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v2/Connection}
   [:map {:closed true}
    [:annotations
     {:optional true,
      :doc
        "Allows clients to store small amounts of arbitrary data.\n\n`map<string, string> annotations = 15;`"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:bitbucketCloudConfig
     {:optional true,
      :doc
        "Configuration for connections to Bitbucket Cloud.\n\n`.google.devtools.cloudbuild.v2.BitbucketCloudConfig bitbucket_cloud_config = 9;`"}
     :gcp.cloudbuild.v2/BitbucketCloudConfig]
    [:bitbucketDataCenterConfig
     {:optional true,
      :doc
        "Configuration for connections to Bitbucket Data Center.\n\n`.google.devtools.cloudbuild.v2.BitbucketDataCenterConfig bitbucket_data_center_config = 8;`"}
     :gcp.cloudbuild.v2/BitbucketDataCenterConfig]
    [:createTime
     {:optional true,
      :read-only true,
      :doc
        "Output only. Server assigned timestamp for when the connection was created.\n\n`.google.protobuf.Timestamp create_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:disabled
     {:optional true,
      :doc
        "If disabled is set to true, functionality is disabled for this connection.\nRepository based API methods and webhooks processing for repositories in\nthis connection will be disabled.\n\n`bool disabled = 13;`"}
     :boolean]
    [:etag
     {:optional true,
      :doc
        "This checksum is computed by the server based on the value of other\nfields, and may be sent on update and delete requests to ensure the\nclient has an up-to-date value before proceeding.\n\n`string etag = 16;`"}
     [:string {:min 1, :gen/max 1}]]
    [:githubConfig
     {:optional true,
      :doc
        "Configuration for connections to github.com.\n\n`.google.devtools.cloudbuild.v2.GitHubConfig github_config = 5;`"}
     :gcp.cloudbuild.v2/GitHubConfig]
    [:githubEnterpriseConfig
     {:optional true,
      :doc
        "Configuration for connections to an instance of GitHub Enterprise.\n\n`.google.devtools.cloudbuild.v2.GitHubEnterpriseConfig github_enterprise_config = 6;`"}
     :gcp.cloudbuild.v2/GitHubEnterpriseConfig]
    [:gitlabConfig
     {:optional true,
      :doc
        "Configuration for connections to gitlab.com or an instance of GitLab\nEnterprise.\n\n`.google.devtools.cloudbuild.v2.GitLabConfig gitlab_config = 7;`"}
     :gcp.cloudbuild.v2/GitLabConfig]
    [:installationState
     {:optional true,
      :read-only true,
      :doc
        "Output only. Installation state of the Connection.\n\n`.google.devtools.cloudbuild.v2.InstallationState installation_state = 12 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.cloudbuild.v2/InstallationState]
    [:name
     {:optional true,
      :doc
        "Immutable. The resource name of the connection, in the format\n`projects/{project}/locations/{location}/connections/{connection_id}`.\n\n`string name = 1 [(.google.api.field_behavior) = IMMUTABLE];`"}
     [:string {:min 1, :gen/max 1}]]
    [:reconciling
     {:optional true,
      :read-only true,
      :doc
        "Output only. Set to true when the connection is being set up or updated in\nthe background.\n\n`bool reconciling = 14 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :boolean]
    [:updateTime
     {:optional true,
      :read-only true,
      :doc
        "Output only. Server assigned timestamp for when the connection was updated.\n\n`.google.protobuf.Timestamp update_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.foreign.com.google.protobuf/Timestamp]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:githubEnterpriseConfig :bitbucketDataCenterConfig :githubConfig :bitbucketCloudConfig :gitlabConfig}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:githubEnterpriseConfig :bitbucketDataCenterConfig
                            :githubConfig :bitbucketCloudConfig :gitlabConfig}))
                 1)))]])

(global/include-registry! "gcp.cloudbuild.v2.Connection"
                          {:gcp.cloudbuild.v2/Connection schema,
                           :gcp.cloudbuild.v2/Connection.ConnectionConfigCase
                             ConnectionConfigCase-schema})