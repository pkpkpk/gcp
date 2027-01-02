;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildTrigger
  {:doc
     "Configuration for an automated build in response to source repository\nchanges.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildTrigger`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BuildTrigger"
   :gcp.dev/certification
     {:base-seed 1798854190201
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854190201 :standard 1798854190202 :stress 1798854190203}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:10.960108075Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq simple-keyword? some->> some? when])
  (:require [gcp.cloudbuild.v1.ApprovalConfig :as ApprovalConfig]
            [gcp.cloudbuild.v1.BitbucketServerTriggerConfig :as
             BitbucketServerTriggerConfig]
            [gcp.cloudbuild.v1.Build :as Build]
            [gcp.cloudbuild.v1.DeveloperConnectEventConfig :as
             DeveloperConnectEventConfig]
            [gcp.cloudbuild.v1.GitFileSource :as GitFileSource]
            [gcp.cloudbuild.v1.GitHubEventsConfig :as GitHubEventsConfig]
            [gcp.cloudbuild.v1.GitRepoSource :as GitRepoSource]
            [gcp.cloudbuild.v1.PubsubConfig :as PubsubConfig]
            [gcp.cloudbuild.v1.RepoSource :as RepoSource]
            [gcp.cloudbuild.v1.RepositoryEventConfig :as RepositoryEventConfig]
            [gcp.cloudbuild.v1.WebhookConfig :as WebhookConfig]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuildTrigger BuildTrigger$BuildTemplateCase
            BuildTrigger$Builder BuildTrigger$IncludeBuildLogs EventType]
           [com.google.protobuf ProtocolStringList Timestamp]))

(declare from-edn
         to-edn
         IncludeBuildLogs-from-edn
         IncludeBuildLogs-to-edn
         BuildTemplateCase-from-edn
         BuildTemplateCase-to-edn)

(def IncludeBuildLogs-schema
  [:enum
   {:closed true,
    :doc
      "The options of enabling showing build logs on GitHub.\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildTrigger.IncludeBuildLogs`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildTrigger.IncludeBuildLogs}
   "INCLUDE_BUILD_LOGS_UNSPECIFIED" "INCLUDE_BUILD_LOGS_WITH_STATUS"])

(def BuildTemplateCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildTrigger.BuildTemplateCase} "AUTODETECT"
   "BUILD" "FILENAME" "GIT_FILE_SOURCE" "BUILDTEMPLATE_NOT_SET"])

(defn ^BuildTrigger from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildTrigger arg :from-edn)
  (let [builder (BuildTrigger/newBuilder)]
    (when (some? (get arg :approvalConfig))
      (.setApprovalConfig builder
                          (ApprovalConfig/from-edn (get arg :approvalConfig))))
    (when (some? (get arg :bitbucketServerTriggerConfig))
      (.setBitbucketServerTriggerConfig builder
                                        (BitbucketServerTriggerConfig/from-edn
                                          (get arg
                                               :bitbucketServerTriggerConfig))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :developerConnectEventConfig))
      (.setDeveloperConnectEventConfig builder
                                       (DeveloperConnectEventConfig/from-edn
                                         (get arg
                                              :developerConnectEventConfig))))
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (when (some? (get arg :eventType))
      (.setEventType builder (EventType/valueOf (get arg :eventType))))
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :github))
      (.setGithub builder (GitHubEventsConfig/from-edn (get arg :github))))
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (seq (get arg :ignoredFiles))
      (.addAllIgnoredFiles builder (seq (get arg :ignoredFiles))))
    (when (some? (get arg :includeBuildLogs))
      (.setIncludeBuildLogs builder
                            (BuildTrigger$IncludeBuildLogs/valueOf
                              (get arg :includeBuildLogs))))
    (when (seq (get arg :includedFiles))
      (.addAllIncludedFiles builder (seq (get arg :includedFiles))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pubsubConfig))
      (.setPubsubConfig builder
                        (PubsubConfig/from-edn (get arg :pubsubConfig))))
    (when (some? (get arg :repositoryEventConfig))
      (.setRepositoryEventConfig builder
                                 (RepositoryEventConfig/from-edn
                                   (get arg :repositoryEventConfig))))
    (when (some? (get arg :resourceName))
      (.setResourceName builder (get arg :resourceName)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (when (some? (get arg :sourceToBuild))
      (.setSourceToBuild builder
                         (GitRepoSource/from-edn (get arg :sourceToBuild))))
    (when (seq (get arg :substitutions))
      (.putAllSubstitutions builder
                            (global/stringify-keys (get arg :substitutions))))
    (when (seq (get arg :tags)) (.addAllTags builder (seq (get arg :tags))))
    (when (some? (get arg :triggerTemplate))
      (.setTriggerTemplate builder
                           (RepoSource/from-edn (get arg :triggerTemplate))))
    (when (some? (get arg :webhookConfig))
      (.setWebhookConfig builder
                         (WebhookConfig/from-edn (get arg :webhookConfig))))
    (cond (contains? arg :autodetect) (.setAutodetect builder
                                                      (get arg :autodetect))
          (contains? arg :build) (.setBuild builder
                                            (Build/from-edn (get arg :build)))
          (contains? arg :filename) (.setFilename builder (get arg :filename))
          (contains? arg :gitFileSource) (.setGitFileSource
                                           builder
                                           (GitFileSource/from-edn
                                             (get arg :gitFileSource))))
    (.build builder)))

(defn to-edn
  [^BuildTrigger arg]
  (when arg
    (let [res
            (let [res (cond-> {}
                        (.hasApprovalConfig arg) (assoc :approvalConfig
                                                   (ApprovalConfig/to-edn
                                                     (.getApprovalConfig arg)))
                        (.hasBitbucketServerTriggerConfig arg)
                          (assoc :bitbucketServerTriggerConfig
                            (BitbucketServerTriggerConfig/to-edn
                              (.getBitbucketServerTriggerConfig arg)))
                        (.hasCreateTime arg) (assoc :createTime
                                               (protobuf/Timestamp-to-edn
                                                 (.getCreateTime arg)))
                        (some->> (.getDescription arg)
                                 (not= ""))
                          (assoc :description (.getDescription arg))
                        (.hasDeveloperConnectEventConfig arg)
                          (assoc :developerConnectEventConfig
                            (DeveloperConnectEventConfig/to-edn
                              (.getDeveloperConnectEventConfig arg)))
                        (.getDisabled arg) (assoc :disabled (.getDisabled arg))
                        (.getEventType arg) (assoc :eventType
                                              (.name (.getEventType arg)))
                        (some->> (.getFilter arg)
                                 (not= ""))
                          (assoc :filter (.getFilter arg))
                        (.hasGithub arg) (assoc :github
                                           (GitHubEventsConfig/to-edn
                                             (.getGithub arg)))
                        (some->> (.getId arg)
                                 (not= ""))
                          (assoc :id (.getId arg))
                        (seq (.getIgnoredFilesList arg))
                          (assoc :ignoredFiles
                            (protobuf/ProtocolStringList-to-edn
                              (.getIgnoredFilesList arg)))
                        (.getIncludeBuildLogs arg)
                          (assoc :includeBuildLogs
                            (.name (.getIncludeBuildLogs arg)))
                        (seq (.getIncludedFilesList arg))
                          (assoc :includedFiles
                            (protobuf/ProtocolStringList-to-edn
                              (.getIncludedFilesList arg)))
                        (some->> (.getName arg)
                                 (not= ""))
                          (assoc :name (.getName arg))
                        (.hasPubsubConfig arg) (assoc :pubsubConfig
                                                 (PubsubConfig/to-edn
                                                   (.getPubsubConfig arg)))
                        (.hasRepositoryEventConfig arg)
                          (assoc :repositoryEventConfig
                            (RepositoryEventConfig/to-edn
                              (.getRepositoryEventConfig arg)))
                        (some->> (.getResourceName arg)
                                 (not= ""))
                          (assoc :resourceName (.getResourceName arg))
                        (some->> (.getServiceAccount arg)
                                 (not= ""))
                          (assoc :serviceAccount (.getServiceAccount arg))
                        (.hasSourceToBuild arg) (assoc :sourceToBuild
                                                  (GitRepoSource/to-edn
                                                    (.getSourceToBuild arg)))
                        (seq (.getSubstitutionsMap arg))
                          (assoc :substitutions
                            (global/keywordize-keys (.getSubstitutionsMap arg)))
                        (seq (.getTagsList arg))
                          (assoc :tags
                            (protobuf/ProtocolStringList-to-edn (.getTagsList
                                                                  arg)))
                        (.hasTriggerTemplate arg)
                          (assoc :triggerTemplate
                            (RepoSource/to-edn (.getTriggerTemplate arg)))
                        (.hasWebhookConfig arg) (assoc :webhookConfig
                                                  (WebhookConfig/to-edn
                                                    (.getWebhookConfig arg))))
                  res
                    (case (.name (.getBuildTemplateCase arg))
                      "AUTODETECT" (assoc res :autodetect (.getAutodetect arg))
                      "BUILD" (assoc res :build (Build/to-edn (.getBuild arg)))
                      "FILENAME" (assoc res :filename (.getFilename arg))
                      "GIT_FILE_SOURCE" (assoc res
                                          :gitFileSource (GitFileSource/to-edn
                                                           (.getGitFileSource
                                                             arg)))
                      res)]
              res)]
      (global/strict! :gcp.cloudbuild.v1/BuildTrigger res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Configuration for an automated build in response to source repository\nchanges.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildTrigger`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/BuildTrigger}
   [:map {:closed true}
    [:approvalConfig
     {:optional true,
      :doc
        "Configuration for manual approval to start a build invocation of this\nBuildTrigger.\n\n`.google.devtools.cloudbuild.v1.ApprovalConfig approval_config = 28;`"}
     :gcp.cloudbuild.v1/ApprovalConfig]
    [:autodetect
     {:optional true,
      :doc
        "Autodetect build configuration.  The following precedence is used (case\ninsensitive):\n\n1. cloudbuild.yaml\n2. cloudbuild.yml\n3. cloudbuild.json\n4. Dockerfile\n\nCurrently only available for GitHub App Triggers.\n\n`bool autodetect = 18;`"}
     :boolean]
    [:bitbucketServerTriggerConfig
     {:optional true,
      :doc
        "BitbucketServerTriggerConfig describes the configuration of a trigger that\ncreates a build whenever a Bitbucket Server event is received.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerTriggerConfig bitbucket_server_trigger_config = 32;`"}
     :gcp.cloudbuild.v1/BitbucketServerTriggerConfig]
    [:build
     {:optional true,
      :doc
        "Contents of the build template.\n\n`.google.devtools.cloudbuild.v1.Build build = 4;`"}
     :gcp.cloudbuild.v1/Build]
    [:createTime
     {:optional true,
      :read-only true,
      :doc
        "Output only. Time when the trigger was created.\n\n`.google.protobuf.Timestamp create_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:description
     {:optional true,
      :doc
        "Human-readable description of this trigger.\n\n`string description = 10;`"}
     [:string {:min 1, :gen/max 1}]]
    [:developerConnectEventConfig
     {:optional true,
      :doc
        "Optional. The configuration of a trigger that creates a build whenever an\nevent from the DeveloperConnect API is received.\n\n`.google.devtools.cloudbuild.v1.DeveloperConnectEventConfig developer_connect_event_config = 40 [(.google.api.field_behavior) = OPTIONAL];`"}
     :gcp.cloudbuild.v1/DeveloperConnectEventConfig]
    [:disabled
     {:optional true,
      :doc
        "If true, the trigger will never automatically execute a build.\n\n`bool disabled = 9;`"}
     :boolean]
    [:eventType
     {:optional true,
      :doc
        "EventType allows the user to explicitly set the type of event\nto which this BuildTrigger should respond. This field will be validated\nagainst the rest of the configuration if it is set.\n\n`.google.devtools.cloudbuild.v1.EventType event_type = 37;`"}
     [:enum {:closed true} "EVENT_TYPE_UNSPECIFIED" "REPO" "WEBHOOK" "PUBSUB"
      "MANUAL"]]
    [:filename
     {:optional true,
      :doc
        "Path, from the source root, to the build configuration file\n(i.e. cloudbuild.yaml).\n\n`string filename = 8;`"}
     [:string {:min 1, :gen/max 1}]]
    [:filter
     {:optional true,
      :doc "A Common Expression Language string.\n\n`string filter = 30;`"}
     [:string {:min 1, :gen/max 1}]]
    [:gitFileSource
     {:optional true,
      :doc
        "The file source describing the local or remote Build template.\n\n`.google.devtools.cloudbuild.v1.GitFileSource git_file_source = 24;`"}
     :gcp.cloudbuild.v1/GitFileSource]
    [:github
     {:optional true,
      :doc
        "GitHubEventsConfig describes the configuration of a trigger that creates\na build whenever a GitHub event is received.\n\nMutually exclusive with `trigger_template`.\n\n`.google.devtools.cloudbuild.v1.GitHubEventsConfig github = 13;`"}
     :gcp.cloudbuild.v1/GitHubEventsConfig]
    [:id
     {:optional true,
      :read-only true,
      :doc
        "Output only. Unique identifier of the trigger.\n\n`string id = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:string {:min 1, :gen/max 1}]]
    [:ignoredFiles
     {:optional true,
      :doc
        "ignored_files and included_files are file glob matches using\nhttps://golang.org/pkg/path/filepath/#Match extended with support for \"**\".\n\nIf ignored_files and changed files are both empty, then they are\nnot used to determine whether or not to trigger a build.\n\nIf ignored_files is not empty, then we ignore any files that match\nany of the ignored_file globs. If the change has no files that are\noutside of the ignored_files globs, then we do not trigger a build.\n\n`repeated string ignored_files = 15;`"}
     :gcp.foreign.com.google.protobuf/ProtocolStringList]
    [:includeBuildLogs
     {:optional true,
      :doc
        "If set to INCLUDE_BUILD_LOGS_WITH_STATUS, log url will be shown on GitHub\npage when build status is final. Setting this field to\nINCLUDE_BUILD_LOGS_WITH_STATUS for non GitHub triggers results in\nINVALID_ARGUMENT error.\n\n`.google.devtools.cloudbuild.v1.BuildTrigger.IncludeBuildLogs include_build_logs = 38;`"}
     [:enum {:closed true} "INCLUDE_BUILD_LOGS_UNSPECIFIED"
      "INCLUDE_BUILD_LOGS_WITH_STATUS"]]
    [:includedFiles
     {:optional true,
      :doc
        "If any of the files altered in the commit pass the ignored_files\nfilter and included_files is empty, then as far as this filter is\nconcerned, we should trigger the build.\n\nIf any of the files altered in the commit pass the ignored_files\nfilter and included_files is not empty, then we make sure that at\nleast one of those files matches a included_files glob. If not,\nthen we do not trigger a build.\n\n`repeated string included_files = 16;`"}
     :gcp.foreign.com.google.protobuf/ProtocolStringList]
    [:name
     {:optional true,
      :doc
        "User-assigned name of the trigger. Must be unique within the project.\nTrigger names must meet the following requirements:\n\n+ They must contain only alphanumeric characters and dashes.\n+ They can be 1-64 characters long.\n+ They must begin and end with an alphanumeric character.\n\n`string name = 21;`"}
     [:string {:min 1, :gen/max 1}]]
    [:pubsubConfig
     {:optional true,
      :doc
        "PubsubConfig describes the configuration of a trigger that\ncreates a build whenever a Pub/Sub message is published.\n\n`.google.devtools.cloudbuild.v1.PubsubConfig pubsub_config = 29;`"}
     :gcp.cloudbuild.v1/PubsubConfig]
    [:repositoryEventConfig
     {:optional true,
      :doc
        "The configuration of a trigger that creates a build whenever an event from\nRepo API is received.\n\n`.google.devtools.cloudbuild.v1.RepositoryEventConfig repository_event_config = 39;`"}
     :gcp.cloudbuild.v1/RepositoryEventConfig]
    [:resourceName
     {:optional true,
      :doc
        "The `Trigger` name with format:\n`projects/{project}/locations/{location}/triggers/{trigger}`, where\n{trigger} is a unique identifier generated by the service.\n\n`string resource_name = 34;`"}
     [:string {:min 1, :gen/max 1}]]
    [:serviceAccount
     {:optional true,
      :doc
        "The service account used for all user-controlled operations including\nUpdateBuildTrigger, RunBuildTrigger, CreateBuild, and CancelBuild.\nIf no service account is set and the legacy Cloud Build service account\n([PROJECT_NUM]&#64;cloudbuild.gserviceaccount.com) is the default for the\nproject then it will be used instead.\nFormat: `projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT_ID_OR_EMAIL}`\n\n`string service_account = 33 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:sourceToBuild
     {:optional true,
      :doc
        "The repo and ref of the repository from which to build. This field\nis used only for those triggers that do not respond to SCM events.\nTriggers that respond to such events build source at whatever commit\ncaused the event.\nThis field is currently only used by Webhook, Pub/Sub, Manual, and Cron\ntriggers.\n\n`.google.devtools.cloudbuild.v1.GitRepoSource source_to_build = 26;`"}
     :gcp.cloudbuild.v1/GitRepoSource]
    [:substitutions
     {:optional true,
      :doc
        "Substitutions for Build resource. The keys must match the following\nregular expression: `^_[A-Z0-9_]+$`.\n\n`map<string, string> substitutions = 11;`"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:tags
     {:optional true,
      :doc
        "Tags for annotation of a `BuildTrigger`\n\n`repeated string tags = 19;`"}
     :gcp.foreign.com.google.protobuf/ProtocolStringList]
    [:triggerTemplate
     {:optional true,
      :doc
        "Template describing the types of source changes to trigger a build.\n\nBranch and tag names in trigger templates are interpreted as regular\nexpressions. Any branch or tag change that matches that regular expression\nwill trigger a build.\n\nMutually exclusive with `github`.\n\n`.google.devtools.cloudbuild.v1.RepoSource trigger_template = 7;`"}
     :gcp.cloudbuild.v1/RepoSource]
    [:webhookConfig
     {:optional true,
      :doc
        "WebhookConfig describes the configuration of a trigger that\ncreates a build whenever a webhook is sent to a trigger's webhook URL.\n\n`.google.devtools.cloudbuild.v1.WebhookConfig webhook_config = 31;`"}
     :gcp.cloudbuild.v1/WebhookConfig]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:autodetect :filename :build :gitFileSource}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:autodetect :filename :build :gitFileSource}))
                 1)))]])

(global/include-registry!
  "gcp.cloudbuild.v1.BuildTrigger"
  {:gcp.cloudbuild.v1/BuildTrigger schema,
   :gcp.cloudbuild.v1/BuildTrigger.BuildTemplateCase BuildTemplateCase-schema,
   :gcp.cloudbuild.v1/BuildTrigger.IncludeBuildLogs IncludeBuildLogs-schema})