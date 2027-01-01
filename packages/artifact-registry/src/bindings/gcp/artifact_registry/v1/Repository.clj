;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Repository
  {:doc
     "<pre>\nA Repository for storing artifacts with a specific format.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Repository}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Repository"
   :gcp.dev/certification
     {:base-seed 1798637249632
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249632 :standard 1798637249633 :stress 1798637249634}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.753736936Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let long
                   not= seq simple-keyword? some->> some? when])
  (:require [gcp.artifact-registry.v1.CleanupPolicy :as CleanupPolicy]
            [gcp.artifact-registry.v1.RemoteRepositoryConfig :as
             RemoteRepositoryConfig]
            [gcp.artifact-registry.v1.VirtualRepositoryConfig :as
             VirtualRepositoryConfig]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 Repository
            Repository$Builder Repository$DockerRepositoryConfig
            Repository$DockerRepositoryConfig$Builder Repository$Format
            Repository$FormatConfigCase Repository$MavenRepositoryConfig
            Repository$MavenRepositoryConfig$Builder
            Repository$MavenRepositoryConfig$VersionPolicy Repository$Mode
            Repository$ModeConfigCase Repository$VulnerabilityScanningConfig
            Repository$VulnerabilityScanningConfig$Builder
            Repository$VulnerabilityScanningConfig$EnablementConfig
            Repository$VulnerabilityScanningConfig$EnablementState]
           [com.google.protobuf Timestamp]))

(declare from-edn
         to-edn
         Format-from-edn
         Format-to-edn
         Mode-from-edn
         Mode-to-edn
         MavenRepositoryConfig$VersionPolicy-from-edn
         MavenRepositoryConfig$VersionPolicy-to-edn
         MavenRepositoryConfig-from-edn
         MavenRepositoryConfig-to-edn
         DockerRepositoryConfig-from-edn
         DockerRepositoryConfig-to-edn
         VulnerabilityScanningConfig$EnablementConfig-from-edn
         VulnerabilityScanningConfig$EnablementConfig-to-edn
         VulnerabilityScanningConfig$EnablementState-from-edn
         VulnerabilityScanningConfig$EnablementState-to-edn
         VulnerabilityScanningConfig-from-edn
         VulnerabilityScanningConfig-to-edn
         FormatConfigCase-from-edn
         FormatConfigCase-to-edn
         ModeConfigCase-from-edn
         ModeConfigCase-to-edn)

(def Format-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nA package format.\n</pre>\n\nProtobuf enum {@code google.devtools.artifactregistry.v1.Repository.Format}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/Repository.Format} "FORMAT_UNSPECIFIED"
   "DOCKER" "MAVEN" "NPM" "APT" "YUM" "PYTHON" "KFP" "GO" "GENERIC" "RUBY"])

(def Mode-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe mode configures the repository to serve artifacts from different\nsources.\n</pre>\n\nProtobuf enum {@code google.devtools.artifactregistry.v1.Repository.Mode}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/Repository.Mode} "MODE_UNSPECIFIED"
   "STANDARD_REPOSITORY" "VIRTUAL_REPOSITORY" "REMOTE_REPOSITORY"])

(def MavenRepositoryConfig$VersionPolicy-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nVersionPolicy is the version policy for the repository.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.Repository.MavenRepositoryConfig.VersionPolicy}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/Repository.MavenRepositoryConfig.VersionPolicy}
   "VERSION_POLICY_UNSPECIFIED" "RELEASE" "SNAPSHOT"])

(defn ^Repository$MavenRepositoryConfig MavenRepositoryConfig-from-edn
  [arg]
  (let [builder (Repository$MavenRepositoryConfig/newBuilder)]
    (when (some? (get arg :allowSnapshotOverwrites))
      (.setAllowSnapshotOverwrites builder (get arg :allowSnapshotOverwrites)))
    (when (some? (get arg :versionPolicy))
      (.setVersionPolicy builder
                         (Repository$MavenRepositoryConfig$VersionPolicy/valueOf
                           (get arg :versionPolicy))))
    (.build builder)))

(defn MavenRepositoryConfig-to-edn
  [^Repository$MavenRepositoryConfig arg]
  (when arg
    (cond-> {}
      (.getAllowSnapshotOverwrites arg) (assoc :allowSnapshotOverwrites
                                          (.getAllowSnapshotOverwrites arg))
      (.getVersionPolicy arg) (assoc :versionPolicy
                                (.name (.getVersionPolicy arg))))))

(def MavenRepositoryConfig-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMavenRepositoryConfig is maven related repository details.\nProvides additional configuration details for repositories of the maven\nformat type.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Repository.MavenRepositoryConfig}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Repository.MavenRepositoryConfig}
   [:allowSnapshotOverwrites
    {:optional true,
     :getter-doc
       "<pre>\nThe repository with this flag will allow publishing\nthe same snapshot versions.\n</pre>\n\n<code>bool allow_snapshot_overwrites = 1;</code>\n\n@return The allowSnapshotOverwrites.",
     :setter-doc
       "<pre>\nThe repository with this flag will allow publishing\nthe same snapshot versions.\n</pre>\n\n<code>bool allow_snapshot_overwrites = 1;</code>\n\n@param value The allowSnapshotOverwrites to set.\n@return This builder for chaining."}
    :boolean]
   [:versionPolicy
    {:optional true,
     :getter-doc
       "<pre>\nVersion policy defines the versions that the registry will accept.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.MavenRepositoryConfig.VersionPolicy version_policy = 2;\n</code>\n\n@return The versionPolicy.",
     :setter-doc
       "<pre>\nVersion policy defines the versions that the registry will accept.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.MavenRepositoryConfig.VersionPolicy version_policy = 2;\n</code>\n\n@param value The versionPolicy to set.\n@return This builder for chaining."}
    [:enum {:closed true} "VERSION_POLICY_UNSPECIFIED" "RELEASE" "SNAPSHOT"]]])

(defn ^Repository$DockerRepositoryConfig DockerRepositoryConfig-from-edn
  [arg]
  (let [builder (Repository$DockerRepositoryConfig/newBuilder)]
    (when (some? (get arg :immutableTags))
      (.setImmutableTags builder (get arg :immutableTags)))
    (.build builder)))

(defn DockerRepositoryConfig-to-edn
  [^Repository$DockerRepositoryConfig arg]
  (when arg
    (cond-> {}
      (.getImmutableTags arg) (assoc :immutableTags (.getImmutableTags arg)))))

(def DockerRepositoryConfig-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDockerRepositoryConfig is docker related repository details.\nProvides additional configuration details for repositories of the docker\nformat type.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Repository.DockerRepositoryConfig}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Repository.DockerRepositoryConfig}
   [:immutableTags
    {:optional true,
     :getter-doc
       "<pre>\nThe repository which enabled this flag prevents all tags from being\nmodified, moved or deleted. This does not prevent tags from being\ncreated.\n</pre>\n\n<code>bool immutable_tags = 1;</code>\n\n@return The immutableTags.",
     :setter-doc
       "<pre>\nThe repository which enabled this flag prevents all tags from being\nmodified, moved or deleted. This does not prevent tags from being\ncreated.\n</pre>\n\n<code>bool immutable_tags = 1;</code>\n\n@param value The immutableTags to set.\n@return This builder for chaining."}
    :boolean]])

(def VulnerabilityScanningConfig$EnablementConfig-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nConfig for vulnerability scanning of resources in this repository.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig.EnablementConfig}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/Repository.VulnerabilityScanningConfig.EnablementConfig}
   "ENABLEMENT_CONFIG_UNSPECIFIED" "INHERITED" "DISABLED"])

(def VulnerabilityScanningConfig$EnablementState-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nDescribes the state of vulnerability scanning in this repository,\nincluding both repository enablement and API enablement.\n</pre>\n\nProtobuf enum {@code\ngoogle.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig.EnablementState}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.artifact-registry.v1/Repository.VulnerabilityScanningConfig.EnablementState}
   "ENABLEMENT_STATE_UNSPECIFIED" "SCANNING_UNSUPPORTED" "SCANNING_DISABLED"
   "SCANNING_ACTIVE"])

(defn
  ^Repository$VulnerabilityScanningConfig VulnerabilityScanningConfig-from-edn
  [arg]
  (let [builder (Repository$VulnerabilityScanningConfig/newBuilder)]
    (when (some? (get arg :enablementConfig))
      (.setEnablementConfig
        builder
        (Repository$VulnerabilityScanningConfig$EnablementConfig/valueOf
          (get arg :enablementConfig))))
    (when (some? (get arg :enablementState))
      (.setEnablementState
        builder
        (Repository$VulnerabilityScanningConfig$EnablementState/valueOf
          (get arg :enablementState))))
    (when (some? (get arg :enablementStateReason))
      (.setEnablementStateReason builder (get arg :enablementStateReason)))
    (when (some? (get arg :lastEnableTime))
      (.setLastEnableTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :lastEnableTime))))
    (.build builder)))

(defn
  VulnerabilityScanningConfig-to-edn
  [^Repository$VulnerabilityScanningConfig arg]
  (when arg
    (cond-> {}
      (.getEnablementConfig arg) (assoc :enablementConfig
                                   (.name (.getEnablementConfig arg)))
      (.getEnablementState arg) (assoc :enablementState
                                  (.name (.getEnablementState arg)))
      (some->> (.getEnablementStateReason arg)
               (not= ""))
        (assoc :enablementStateReason (.getEnablementStateReason arg))
      (.hasLastEnableTime arg) (assoc :lastEnableTime
                                 (protobuf/Timestamp-to-edn (.getLastEnableTime
                                                              arg))))))

(def VulnerabilityScanningConfig-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nConfig on whether to perform vulnerability scanning for resources in this\nrepository, as well as output fields describing current state.\n</pre>\n\nProtobuf type {@code\ngoogle.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Repository.VulnerabilityScanningConfig}
   [:enablementConfig
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Config for whether this repository has vulnerability scanning\ndisabled.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig.EnablementConfig enablement_config = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The enablementConfig.",
     :setter-doc
       "<pre>\nOptional. Config for whether this repository has vulnerability scanning\ndisabled.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig.EnablementConfig enablement_config = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The enablementConfig to set.\n@return This builder for chaining."}
    [:enum {:closed true} "ENABLEMENT_CONFIG_UNSPECIFIED" "INHERITED"
     "DISABLED"]]
   [:enablementState
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. State of feature enablement, combining repository enablement\nconfig and API enablement state.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig.EnablementState enablement_state = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The enablementState."}
    [:enum {:closed true} "ENABLEMENT_STATE_UNSPECIFIED" "SCANNING_UNSUPPORTED"
     "SCANNING_DISABLED" "SCANNING_ACTIVE"]]
   [:enablementStateReason
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Reason for the repository state.\n</pre>\n\n<code>string enablement_state_reason = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The enablementStateReason."}
    [:string {:min 1, :gen/max 1}]]
   [:lastEnableTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The last time this repository config was enabled.\n</pre>\n\n<code>\n.google.protobuf.Timestamp last_enable_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The lastEnableTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(def FormatConfigCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/Repository.FormatConfigCase}
   "MAVEN_CONFIG" "DOCKER_CONFIG" "FORMATCONFIG_NOT_SET"])

(def ModeConfigCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/Repository.ModeConfigCase}
   "VIRTUAL_REPOSITORY_CONFIG" "REMOTE_REPOSITORY_CONFIG" "MODECONFIG_NOT_SET"])

(defn ^Repository from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/Repository arg :from-edn)
  (let [builder (Repository/newBuilder)]
    (when (seq (get arg :cleanupPolicies))
      (.putAllCleanupPolicies builder
                              (global/stringify-keys (get arg :cleanupPolicies)
                                                     CleanupPolicy/from-edn)))
    (when (some? (get arg :cleanupPolicyDryRun))
      (.setCleanupPolicyDryRun builder (get arg :cleanupPolicyDryRun)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :disallowUnspecifiedMode))
      (.setDisallowUnspecifiedMode builder (get arg :disallowUnspecifiedMode)))
    (when (some? (get arg :format))
      (.setFormat builder (Repository$Format/valueOf (get arg :format))))
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :mode))
      (.setMode builder (Repository$Mode/valueOf (get arg :mode))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :registryUri))
      (.setRegistryUri builder (get arg :registryUri)))
    (when (some? (get arg :satisfiesPzi))
      (.setSatisfiesPzi builder (get arg :satisfiesPzi)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :sizeBytes))
      (.setSizeBytes builder (long (get arg :sizeBytes))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :vulnerabilityScanningConfig))
      (.setVulnerabilityScanningConfig builder
                                       (VulnerabilityScanningConfig-from-edn
                                         (get arg
                                              :vulnerabilityScanningConfig))))
    (cond (contains? arg :dockerConfig) (.setDockerConfig
                                          builder
                                          (DockerRepositoryConfig-from-edn
                                            (get arg :dockerConfig)))
          (contains? arg :mavenConfig) (.setMavenConfig
                                         builder
                                         (MavenRepositoryConfig-from-edn
                                           (get arg :mavenConfig))))
    (cond (contains? arg :remoteRepositoryConfig)
            (.setRemoteRepositoryConfig builder
                                        (RemoteRepositoryConfig/from-edn
                                          (get arg :remoteRepositoryConfig)))
          (contains? arg :virtualRepositoryConfig)
            (.setVirtualRepositoryConfig builder
                                         (VirtualRepositoryConfig/from-edn
                                           (get arg :virtualRepositoryConfig))))
    (.build builder)))

(defn to-edn
  [^Repository arg]
  (when arg
    (let [res
            (let [res
                    (cond-> {}
                      (seq (.getCleanupPoliciesMap arg))
                        (assoc :cleanupPolicies
                          (global/keywordize-keys (.getCleanupPoliciesMap arg)
                                                  CleanupPolicy/to-edn))
                      (.getCleanupPolicyDryRun arg) (assoc :cleanupPolicyDryRun
                                                      (.getCleanupPolicyDryRun
                                                        arg))
                      (.hasCreateTime arg) (assoc :createTime
                                             (protobuf/Timestamp-to-edn
                                               (.getCreateTime arg)))
                      (some->> (.getDescription arg)
                               (not= ""))
                        (assoc :description (.getDescription arg))
                      (.getDisallowUnspecifiedMode arg)
                        (assoc :disallowUnspecifiedMode
                          (.getDisallowUnspecifiedMode arg))
                      (.getFormat arg) (assoc :format (.name (.getFormat arg)))
                      (some->> (.getKmsKeyName arg)
                               (not= ""))
                        (assoc :kmsKeyName (.getKmsKeyName arg))
                      (seq (.getLabelsMap arg)) (assoc :labels
                                                  (global/keywordize-keys
                                                    (.getLabelsMap arg)))
                      (.getMode arg) (assoc :mode (.name (.getMode arg)))
                      (some->> (.getName arg)
                               (not= ""))
                        (assoc :name (.getName arg))
                      (some->> (.getRegistryUri arg)
                               (not= ""))
                        (assoc :registryUri (.getRegistryUri arg))
                      (.getSatisfiesPzi arg) (assoc :satisfiesPzi
                                               (.getSatisfiesPzi arg))
                      (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                               (.getSatisfiesPzs arg))
                      (.getSizeBytes arg) (assoc :sizeBytes (.getSizeBytes arg))
                      (.hasUpdateTime arg) (assoc :updateTime
                                             (protobuf/Timestamp-to-edn
                                               (.getUpdateTime arg)))
                      (.hasVulnerabilityScanningConfig arg)
                        (assoc :vulnerabilityScanningConfig
                          (VulnerabilityScanningConfig-to-edn
                            (.getVulnerabilityScanningConfig arg))))
                  res (case (.name (.getFormatConfigCase arg))
                        "DOCKER_CONFIG" (assoc res
                                          :dockerConfig
                                            (DockerRepositoryConfig-to-edn
                                              (.getDockerConfig arg)))
                        "MAVEN_CONFIG" (assoc res
                                         :mavenConfig
                                           (MavenRepositoryConfig-to-edn
                                             (.getMavenConfig arg)))
                        res)
                  res (case (.name (.getModeConfigCase arg))
                        "REMOTE_REPOSITORY_CONFIG"
                          (assoc res
                            :remoteRepositoryConfig
                              (RemoteRepositoryConfig/to-edn
                                (.getRemoteRepositoryConfig arg)))
                        "VIRTUAL_REPOSITORY_CONFIG"
                          (assoc res
                            :virtualRepositoryConfig
                              (VirtualRepositoryConfig/to-edn
                                (.getVirtualRepositoryConfig arg)))
                        res)]
              res)]
      (global/strict! :gcp.artifact-registry.v1/Repository res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nA Repository for storing artifacts with a specific format.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Repository}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/Repository}
   [:map {:closed true}
    [:cleanupPolicies
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Cleanup policies for this repository. Cleanup policies indicate\nwhen certain package versions can be automatically deleted. Map keys are\npolicy IDs supplied by users during policy creation. They must unique\nwithin a repository and be under 128 characters in length.\n</pre>\n\n<code>\nmap&lt;string, .google.devtools.artifactregistry.v1.CleanupPolicy&gt; cleanup_policies = 12 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
      :setter-doc
        "<pre>\nOptional. Cleanup policies for this repository. Cleanup policies indicate\nwhen certain package versions can be automatically deleted. Map keys are\npolicy IDs supplied by users during policy creation. They must unique\nwithin a repository and be under 128 characters in length.\n</pre>\n\n<code>\nmap&lt;string, .google.devtools.artifactregistry.v1.CleanupPolicy&gt; cleanup_policies = 12 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      :gcp.artifact-registry.v1/CleanupPolicy]]
    [:cleanupPolicyDryRun
     {:optional true,
      :getter-doc
        "<pre>\nOptional. If true, the cleanup pipeline is prevented from deleting versions\nin this repository.\n</pre>\n\n<code>bool cleanup_policy_dry_run = 18 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The cleanupPolicyDryRun.",
      :setter-doc
        "<pre>\nOptional. If true, the cleanup pipeline is prevented from deleting versions\nin this repository.\n</pre>\n\n<code>bool cleanup_policy_dry_run = 18 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The cleanupPolicyDryRun to set.\n@return This builder for chaining."}
     :boolean]
    [:createTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time when the repository was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:description
     {:optional true,
      :getter-doc
        "<pre>\nThe user-provided description of the repository.\n</pre>\n\n<code>string description = 3;</code>\n\n@return The description.",
      :setter-doc
        "<pre>\nThe user-provided description of the repository.\n</pre>\n\n<code>string description = 3;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:disallowUnspecifiedMode
     {:optional true,
      :getter-doc
        "<pre>\nOptional. If this is true, an unspecified repo type will be treated as\nerror rather than defaulting to standard.\n</pre>\n\n<code>bool disallow_unspecified_mode = 21 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The disallowUnspecifiedMode.",
      :setter-doc
        "<pre>\nOptional. If this is true, an unspecified repo type will be treated as\nerror rather than defaulting to standard.\n</pre>\n\n<code>bool disallow_unspecified_mode = 21 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The disallowUnspecifiedMode to set.\n@return This builder for chaining."}
     :boolean]
    [:dockerConfig
     {:optional true,
      :getter-doc
        "<pre>\nDocker repository config contains repository level configuration\nfor the repositories of docker type.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.DockerRepositoryConfig docker_config = 17;\n</code>\n\n@return The dockerConfig.",
      :setter-doc
        "<pre>\nDocker repository config contains repository level configuration\nfor the repositories of docker type.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.DockerRepositoryConfig docker_config = 17;\n</code>"}
     [:ref :gcp.artifact-registry.v1/Repository.DockerRepositoryConfig]]
    [:format
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The format of packages that are stored in the repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.Format format = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The format.",
      :setter-doc
        "<pre>\nOptional. The format of packages that are stored in the repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.Format format = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The format to set.\n@return This builder for chaining."}
     [:enum {:closed true} "FORMAT_UNSPECIFIED" "DOCKER" "MAVEN" "NPM" "APT"
      "YUM" "PYTHON" "KFP" "GO" "GENERIC" "RUBY"]]
    [:kmsKeyName
     {:optional true,
      :getter-doc
        "<pre>\nThe Cloud KMS resource name of the customer managed encryption key that's\nused to encrypt the contents of the Repository. Has the form:\n`projects/my-project/locations/my-region/keyRings/my-kr/cryptoKeys/my-key`.\nThis value may not be changed after the Repository has been created.\n</pre>\n\n<code>string kms_key_name = 8;</code>\n\n@return The kmsKeyName.",
      :setter-doc
        "<pre>\nThe Cloud KMS resource name of the customer managed encryption key that's\nused to encrypt the contents of the Repository. Has the form:\n`projects/my-project/locations/my-region/keyRings/my-kr/cryptoKeys/my-key`.\nThis value may not be changed after the Repository has been created.\n</pre>\n\n<code>string kms_key_name = 8;</code>\n\n@param value The kmsKeyName to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:labels
     {:optional true,
      :getter-doc
        "<pre>\nLabels with user-defined metadata.\nThis field may contain up to 64 entries. Label keys and values may be no\nlonger than 63 characters. Label keys must begin with a lowercase letter\nand may only contain lowercase letters, numeric characters, underscores,\nand dashes.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4;</code>",
      :setter-doc
        "<pre>\nLabels with user-defined metadata.\nThis field may contain up to 64 entries. Label keys and values may be no\nlonger than 63 characters. Label keys must begin with a lowercase letter\nand may only contain lowercase letters, numeric characters, underscores,\nand dashes.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4;</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:mavenConfig
     {:optional true,
      :getter-doc
        "<pre>\nMaven repository config contains repository level configuration\nfor the repositories of maven type.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Repository.MavenRepositoryConfig maven_config = 9;\n</code>\n\n@return The mavenConfig.",
      :setter-doc
        "<pre>\nMaven repository config contains repository level configuration\nfor the repositories of maven type.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Repository.MavenRepositoryConfig maven_config = 9;\n</code>"}
     [:ref :gcp.artifact-registry.v1/Repository.MavenRepositoryConfig]]
    [:mode
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The mode of the repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.Mode mode = 10 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The mode.",
      :setter-doc
        "<pre>\nOptional. The mode of the repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.Mode mode = 10 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The mode to set.\n@return This builder for chaining."}
     [:enum {:closed true} "MODE_UNSPECIFIED" "STANDARD_REPOSITORY"
      "VIRTUAL_REPOSITORY" "REMOTE_REPOSITORY"]]
    [:name
     {:optional true,
      :getter-doc
        "<pre>\nThe name of the repository, for example:\n`projects/p1/locations/us-central1/repositories/repo1`. For each location\nin a project, repository names must be unique.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nThe name of the repository, for example:\n`projects/p1/locations/us-central1/repositories/repo1`. For each location\nin a project, repository names must be unique.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:registryUri
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The repository endpoint, for example:\n`us-docker.pkg.dev/my-proj/my-repo`.\n</pre>\n\n<code>string registry_uri = 26 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The registryUri."}
     [:string {:min 1, :gen/max 1}]]
    [:remoteRepositoryConfig
     {:optional true,
      :getter-doc
        "<pre>\nConfiguration specific for a Remote Repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig remote_repository_config = 15;\n</code>\n\n@return The remoteRepositoryConfig.",
      :setter-doc
        "<pre>\nConfiguration specific for a Remote Repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.RemoteRepositoryConfig remote_repository_config = 15;\n</code>"}
     :gcp.artifact-registry.v1/RemoteRepositoryConfig]
    [:satisfiesPzi
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Whether or not this repository satisfies PZI.\n</pre>\n\n<code>bool satisfies_pzi = 22 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The satisfiesPzi."}
     :boolean]
    [:satisfiesPzs
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Whether or not this repository satisfies PZS.\n</pre>\n\n<code>bool satisfies_pzs = 16 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The satisfiesPzs."}
     :boolean]
    [:sizeBytes
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The size, in bytes, of all artifact storage in this\nrepository. Repositories that are generally available or in public preview\nuse this to calculate storage costs.\n</pre>\n\n<code>int64 size_bytes = 13 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The sizeBytes."}
     :i64]
    [:updateTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time when the repository was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:virtualRepositoryConfig
     {:optional true,
      :getter-doc
        "<pre>\nConfiguration specific for a Virtual Repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.VirtualRepositoryConfig virtual_repository_config = 14;\n</code>\n\n@return The virtualRepositoryConfig.",
      :setter-doc
        "<pre>\nConfiguration specific for a Virtual Repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.VirtualRepositoryConfig virtual_repository_config = 14;\n</code>"}
     :gcp.artifact-registry.v1/VirtualRepositoryConfig]
    [:vulnerabilityScanningConfig
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Config and state for vulnerability scanning of resources within\nthis Repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig vulnerability_scanning_config = 19 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The vulnerabilityScanningConfig.",
      :setter-doc
        "<pre>\nOptional. Config and state for vulnerability scanning of resources within\nthis Repository.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.Repository.VulnerabilityScanningConfig vulnerability_scanning_config = 19 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:ref :gcp.artifact-registry.v1/Repository.VulnerabilityScanningConfig]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:mavenConfig :dockerConfig}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:mavenConfig :dockerConfig}))
                 1)))]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:virtualRepositoryConfig :remoteRepositoryConfig}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:virtualRepositoryConfig :remoteRepositoryConfig}))
                 1)))]])

(global/include-registry!
  "gcp.artifact-registry.v1.Repository"
  {:gcp.artifact-registry.v1/Repository schema,
   :gcp.artifact-registry.v1/Repository.DockerRepositoryConfig
     DockerRepositoryConfig-schema,
   :gcp.artifact-registry.v1/Repository.Format Format-schema,
   :gcp.artifact-registry.v1/Repository.FormatConfigCase
     FormatConfigCase-schema,
   :gcp.artifact-registry.v1/Repository.MavenRepositoryConfig
     MavenRepositoryConfig-schema,
   :gcp.artifact-registry.v1/Repository.MavenRepositoryConfig.VersionPolicy
     MavenRepositoryConfig$VersionPolicy-schema,
   :gcp.artifact-registry.v1/Repository.Mode Mode-schema,
   :gcp.artifact-registry.v1/Repository.ModeConfigCase ModeConfigCase-schema,
   :gcp.artifact-registry.v1/Repository.VulnerabilityScanningConfig
     VulnerabilityScanningConfig-schema,
   :gcp.artifact-registry.v1/Repository.VulnerabilityScanningConfig.EnablementConfig
     VulnerabilityScanningConfig$EnablementConfig-schema,
   :gcp.artifact-registry.v1/Repository.VulnerabilityScanningConfig.EnablementState
     VulnerabilityScanningConfig$EnablementState-schema})