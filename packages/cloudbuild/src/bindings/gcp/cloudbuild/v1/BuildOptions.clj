;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildOptions
  {:doc
     "Optional arguments to enable specific features of builds.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildOptions`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BuildOptions"
   :gcp.dev/certification
     {:base-seed 1798854184153
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184153 :standard 1798854184154 :stress 1798854184155}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.186772734Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get let long mapv not= seq
                   some->> some? when])
  (:require [gcp.cloudbuild.v1.Volume :as Volume]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuildOptions BuildOptions$Builder
            BuildOptions$DefaultLogsBucketBehavior
            BuildOptions$LogStreamingOption BuildOptions$LoggingMode
            BuildOptions$MachineType BuildOptions$PoolOption
            BuildOptions$PoolOption$Builder BuildOptions$SubstitutionOption
            BuildOptions$VerifyOption Hash$HashType]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         VerifyOption-from-edn
         VerifyOption-to-edn
         MachineType-from-edn
         MachineType-to-edn
         SubstitutionOption-from-edn
         SubstitutionOption-to-edn
         LogStreamingOption-from-edn
         LogStreamingOption-to-edn
         LoggingMode-from-edn
         LoggingMode-to-edn
         DefaultLogsBucketBehavior-from-edn
         DefaultLogsBucketBehavior-to-edn
         PoolOption-from-edn
         PoolOption-to-edn)

(def VerifyOption-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the manner in which the build should be verified, if at all.\n\nIf a verified build is requested, and any part of the process to generate\nand upload provenance fails, the build will also fail.\n\nIf the build does not request verification then that process may occur, but\nis not guaranteed to. If it does occur and fails, the build will not fail.\n\nFor more information, see [Viewing Build\nProvenance](https://cloud.google.com/build/docs/securing-builds/view-build-provenance).\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildOptions.VerifyOption`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions.VerifyOption} "NOT_VERIFIED"
   "VERIFIED" "BEST_EFFORT"])

(def MachineType-schema
  [:enum
   {:closed true,
    :doc
      "Supported Compute Engine machine types.\nFor more information, see [Machine\ntypes](https://cloud.google.com/compute/docs/machine-types).\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildOptions.MachineType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions.MachineType} "UNSPECIFIED"
   "E2_HIGHCPU_8" "E2_HIGHCPU_32" "E2_MEDIUM" "E2_STANDARD_2"])

(def SubstitutionOption-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the behavior when there is an error in the substitution checks.\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildOptions.SubstitutionOption`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions.SubstitutionOption} "MUST_MATCH"
   "ALLOW_LOOSE"])

(def LogStreamingOption-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the behavior when writing build logs to Cloud Storage.\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildOptions.LogStreamingOption`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions.LogStreamingOption}
   "STREAM_DEFAULT" "STREAM_ON" "STREAM_OFF"])

(def LoggingMode-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the logging mode.\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildOptions.LoggingMode`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions.LoggingMode} "LOGGING_UNSPECIFIED"
   "LEGACY" "GCS_ONLY" "CLOUD_LOGGING_ONLY" "NONE"])

(def DefaultLogsBucketBehavior-schema
  [:enum
   {:closed true,
    :doc
      "Default Cloud Storage log bucket behavior options.\n\nProtobuf enum `google.devtools.cloudbuild.v1.BuildOptions.DefaultLogsBucketBehavior`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions.DefaultLogsBucketBehavior}
   "DEFAULT_LOGS_BUCKET_BEHAVIOR_UNSPECIFIED" "REGIONAL_USER_OWNED_BUCKET"])

(defn ^BuildOptions$PoolOption PoolOption-from-edn
  [arg]
  (let [builder (BuildOptions$PoolOption/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :resolvedWorkerRelease))
      (.setResolvedWorkerRelease builder (get arg :resolvedWorkerRelease)))
    (when (some? (get arg :workerRelease))
      (.setWorkerRelease builder (get arg :workerRelease)))
    (.build builder)))

(defn PoolOption-to-edn
  [^BuildOptions$PoolOption arg]
  (when arg
    (cond-> {}
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg))
      (some->> (.getResolvedWorkerRelease arg)
               (not= ""))
        (assoc :resolvedWorkerRelease (.getResolvedWorkerRelease arg))
      (some->> (.getWorkerRelease arg)
               (not= ""))
        (assoc :workerRelease (.getWorkerRelease arg)))))

(def PoolOption-schema
  [:map
   {:closed true,
    :doc
      "Details about how a build should be executed on a `WorkerPool`.\n\nSee [running builds in a private\npool](https://cloud.google.com/build/docs/private-pools/run-builds-in-private-pool)\nfor more information.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildOptions.PoolOption`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions.PoolOption}
   [:name
    {:optional true,
     :doc
       "The `WorkerPool` resource to execute the build on.\nYou must have `cloudbuild.workerpools.use` on the project hosting the\nWorkerPool.\n\nFormat projects/{project}/locations/{location}/workerPools/{workerPoolId}\n\n`string name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:resolvedWorkerRelease
    {:optional true,
     :read-only true,
     :doc
       "Output only. OUTPUT_ONLY. Worker release resolved from the release\nchannel.\n\n`string resolved_worker_release = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:workerRelease
    {:optional true,
     :read-only true,
     :doc
       "Output only. OUTPUT_ONLY. The release or release channel used to run the\nBuild. This is set to the same value as\n`PrivatePoolV1Config.WorkerConfig.worker_release` for the UI to easily\naccess.\n\n`string worker_release = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^BuildOptions from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildOptions arg :from-edn)
  (let [builder (BuildOptions/newBuilder)]
    (when (some? (get arg :automapSubstitutions))
      (.setAutomapSubstitutions builder (get arg :automapSubstitutions)))
    (when (some? (get arg :defaultLogsBucketBehavior))
      (.setDefaultLogsBucketBehavior
        builder
        (BuildOptions$DefaultLogsBucketBehavior/valueOf
          (get arg :defaultLogsBucketBehavior))))
    (when (some? (get arg :diskSizeGb))
      (.setDiskSizeGb builder (long (get arg :diskSizeGb))))
    (when (some? (get arg :dynamicSubstitutions))
      (.setDynamicSubstitutions builder (get arg :dynamicSubstitutions)))
    (when (some? (get arg :enableStructuredLogging))
      (.setEnableStructuredLogging builder (get arg :enableStructuredLogging)))
    (when (seq (get arg :env)) (.addAllEnv builder (seq (get arg :env))))
    (when (some? (get arg :logStreamingOption))
      (.setLogStreamingOption builder
                              (BuildOptions$LogStreamingOption/valueOf
                                (get arg :logStreamingOption))))
    (when (some? (get arg :logging))
      (.setLogging builder
                   (BuildOptions$LoggingMode/valueOf (get arg :logging))))
    (when (some? (get arg :machineType))
      (.setMachineType builder
                       (BuildOptions$MachineType/valueOf (get arg
                                                              :machineType))))
    (when (some? (get arg :pool))
      (.setPool builder (PoolOption-from-edn (get arg :pool))))
    (when (some? (get arg :pubsubTopic))
      (.setPubsubTopic builder (get arg :pubsubTopic)))
    (when (some? (get arg :requestedVerifyOption))
      (.setRequestedVerifyOption builder
                                 (BuildOptions$VerifyOption/valueOf
                                   (get arg :requestedVerifyOption))))
    (when (some? (get arg :resolvedWorkerRelease))
      (.setResolvedWorkerRelease builder (get arg :resolvedWorkerRelease)))
    (when (seq (get arg :secretEnv))
      (.addAllSecretEnv builder (seq (get arg :secretEnv))))
    (when (seq (get arg :sourceProvenanceHash))
      (.addAllSourceProvenanceHash builder
                                   (mapv Hash$HashType/valueOf
                                     (get arg :sourceProvenanceHash))))
    (when (some? (get arg :substitutionOption))
      (.setSubstitutionOption builder
                              (BuildOptions$SubstitutionOption/valueOf
                                (get arg :substitutionOption))))
    (when (seq (get arg :volumes))
      (.addAllVolumes builder (mapv Volume/from-edn (get arg :volumes))))
    (when (some? (get arg :workerRelease))
      (.setWorkerRelease builder (get arg :workerRelease)))
    (.build builder)))

(defn to-edn
  [^BuildOptions arg]
  (when arg
    (let [res
            (cond-> {}
              (.getAutomapSubstitutions arg) (assoc :automapSubstitutions
                                               (.getAutomapSubstitutions arg))
              (.getDefaultLogsBucketBehavior arg)
                (assoc :defaultLogsBucketBehavior
                  (.name (.getDefaultLogsBucketBehavior arg)))
              (.getDiskSizeGb arg) (assoc :diskSizeGb (.getDiskSizeGb arg))
              (.getDynamicSubstitutions arg) (assoc :dynamicSubstitutions
                                               (.getDynamicSubstitutions arg))
              (.getEnableStructuredLogging arg) (assoc :enableStructuredLogging
                                                  (.getEnableStructuredLogging
                                                    arg))
              (seq (.getEnvList arg)) (assoc :env
                                        (protobuf/ProtocolStringList-to-edn
                                          (.getEnvList arg)))
              (.getLogStreamingOption arg)
                (assoc :logStreamingOption (.name (.getLogStreamingOption arg)))
              (.getLogging arg) (assoc :logging (.name (.getLogging arg)))
              (.getMachineType arg) (assoc :machineType
                                      (.name (.getMachineType arg)))
              (.hasPool arg) (assoc :pool (PoolOption-to-edn (.getPool arg)))
              (some->> (.getPubsubTopic arg)
                       (not= ""))
                (assoc :pubsubTopic (.getPubsubTopic arg))
              (.getRequestedVerifyOption arg)
                (assoc :requestedVerifyOption
                  (.name (.getRequestedVerifyOption arg)))
              (some->> (.getResolvedWorkerRelease arg)
                       (not= ""))
                (assoc :resolvedWorkerRelease (.getResolvedWorkerRelease arg))
              (seq (.getSecretEnvList arg))
                (assoc :secretEnv
                  (protobuf/ProtocolStringList-to-edn (.getSecretEnvList arg)))
              (seq (.getSourceProvenanceHashList arg))
                (assoc :sourceProvenanceHash
                  (mapv Hash$HashType/.name (.getSourceProvenanceHashList arg)))
              (.getSubstitutionOption arg)
                (assoc :substitutionOption (.name (.getSubstitutionOption arg)))
              (seq (.getVolumesList arg))
                (assoc :volumes (mapv Volume/to-edn (.getVolumesList arg)))
              (some->> (.getWorkerRelease arg)
                       (not= ""))
                (assoc :workerRelease (.getWorkerRelease arg)))]
      (global/strict! :gcp.cloudbuild.v1/BuildOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Optional arguments to enable specific features of builds.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildOptions`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuildOptions}
   [:automapSubstitutions
    {:optional true,
     :doc
       "Option to include built-in and custom substitutions as env variables\nfor all build steps.\n\n`bool automap_substitutions = 22;`"}
    :boolean]
   [:defaultLogsBucketBehavior
    {:optional true,
     :doc
       "Optional. Option to specify how default logs buckets are setup.\n\n`.google.devtools.cloudbuild.v1.BuildOptions.DefaultLogsBucketBehavior default_logs_bucket_behavior = 21 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "DEFAULT_LOGS_BUCKET_BEHAVIOR_UNSPECIFIED"
     "REGIONAL_USER_OWNED_BUCKET" "LEGACY_BUCKET"]]
   [:diskSizeGb
    {:optional true,
     :doc
       "Requested disk size for the VM that runs the build. Note that this is *NOT*\n\"disk free\"; some of the space will be used by the operating system and\nbuild utilities. Also note that this is the minimum disk size that will be\nallocated for the build -- the build may run with a larger disk than\nrequested. At present, the maximum disk size is 4000GB; builds that request\nmore than the maximum are rejected with an error.\n\n`int64 disk_size_gb = 6;`"}
    :i64]
   [:dynamicSubstitutions
    {:optional true,
     :doc
       "Option to specify whether or not to apply bash style string\noperations to the substitutions.\n\nNOTE: this is always enabled for triggered builds and cannot be\noverridden in the build configuration file.\n\n`bool dynamic_substitutions = 17;`"}
    :boolean]
   [:enableStructuredLogging
    {:optional true,
     :doc
       "Optional. Option to specify whether structured logging is enabled.\n\nIf true, JSON-formatted logs are parsed as structured logs.\n\n`bool enable_structured_logging = 23 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:env
    {:optional true,
     :doc
       "A list of global environment variable definitions that will exist for all\nbuild steps in this build. If a variable is defined in both globally and in\na build step, the variable will use the build step value.\n\nThe elements are of the form \"KEY=VALUE\" for the environment variable \"KEY\"\nbeing given the value \"VALUE\".\n\n`repeated string env = 12;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:logStreamingOption
    {:optional true,
     :doc
       "Option to define build log streaming behavior to Cloud\nStorage.\n\n`.google.devtools.cloudbuild.v1.BuildOptions.LogStreamingOption log_streaming_option = 5;`"}
    [:enum {:closed true} "STREAM_DEFAULT" "STREAM_ON" "STREAM_OFF"]]
   [:logging
    {:optional true,
     :doc
       "Option to specify the logging mode, which determines if and where build\nlogs are stored.\n\n`.google.devtools.cloudbuild.v1.BuildOptions.LoggingMode logging = 11;`"}
    [:enum {:closed true} "LOGGING_UNSPECIFIED" "LEGACY" "GCS_ONLY"
     "STACKDRIVER_ONLY" "CLOUD_LOGGING_ONLY" "NONE"]]
   [:machineType
    {:optional true,
     :doc
       "Compute Engine machine type on which to run the build.\n\n`.google.devtools.cloudbuild.v1.BuildOptions.MachineType machine_type = 3;`"}
    [:enum {:closed true} "UNSPECIFIED" "N1_HIGHCPU_8" "N1_HIGHCPU_32"
     "E2_HIGHCPU_8" "E2_HIGHCPU_32" "E2_MEDIUM" "E2_STANDARD_2"]]
   [:pool
    {:optional true,
     :doc
       "Optional. Specification for execution on a `WorkerPool`.\n\nSee [running builds in a private\npool](https://cloud.google.com/build/docs/private-pools/run-builds-in-private-pool)\nfor more information.\n\n`.google.devtools.cloudbuild.v1.BuildOptions.PoolOption pool = 19 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:ref :gcp.cloudbuild.v1/BuildOptions.PoolOption]]
   [:pubsubTopic
    {:optional true,
     :doc
       "Optional. Option to specify the Pub/Sub topic to receive build status\nupdates.\n\n`string pubsub_topic = 24 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestedVerifyOption
    {:optional true,
     :doc
       "Requested verifiability options.\n\n`.google.devtools.cloudbuild.v1.BuildOptions.VerifyOption requested_verify_option = 2;`"}
    [:enum {:closed true} "NOT_VERIFIED" "VERIFIED" "BEST_EFFORT"]]
   [:resolvedWorkerRelease
    {:optional true,
     :read-only true,
     :doc
       "Output only. Worker release resolved from the release channel.\n\n`string resolved_worker_release = 26 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:secretEnv
    {:optional true,
     :doc
       "A list of global environment variables, which are encrypted using a Cloud\nKey Management Service crypto key. These values must be specified in the\nbuild's `Secret`. These variables will be available to all build steps\nin this build.\n\n`repeated string secret_env = 13;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceProvenanceHash
    {:optional true,
     :doc
       "Requested hash for SourceProvenance.\n\n`repeated .google.devtools.cloudbuild.v1.Hash.HashType source_provenance_hash = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     [:enum {:closed true} "NONE" "SHA256" "MD5" "GO_MODULE_H1" "SHA512"
      "DIRSUM_SHA256"]]]
   [:substitutionOption
    {:optional true,
     :doc
       "Option to specify behavior when there is an error in the substitution\nchecks.\n\nNOTE: this is always set to ALLOW_LOOSE for triggered builds and cannot\nbe overridden in the build configuration file.\n\n`.google.devtools.cloudbuild.v1.BuildOptions.SubstitutionOption substitution_option = 4;`"}
    [:enum {:closed true} "MUST_MATCH" "ALLOW_LOOSE"]]
   [:volumes
    {:optional true,
     :doc
       "Global list of volumes to mount for ALL build steps\n\nEach volume is created as an empty volume prior to starting the build\nprocess. Upon completion of the build, volumes and their contents are\ndiscarded. Global volume names and paths cannot conflict with the volumes\ndefined a build step.\n\nUsing a global volume in a build with only one step is not valid as\nit is indicative of a build request with an incorrect configuration.\n\n`repeated .google.devtools.cloudbuild.v1.Volume volumes = 14;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/Volume]]
   [:workerRelease
    {:optional true,
     :doc
       "Optional. Option to specify which release or release channel\n(rapid|regular|stable) to use to run this build.\n\n`string worker_release = 25 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.cloudbuild.v1.BuildOptions"
  {:gcp.cloudbuild.v1/BuildOptions schema,
   :gcp.cloudbuild.v1/BuildOptions.DefaultLogsBucketBehavior
     DefaultLogsBucketBehavior-schema,
   :gcp.cloudbuild.v1/BuildOptions.LogStreamingOption LogStreamingOption-schema,
   :gcp.cloudbuild.v1/BuildOptions.LoggingMode LoggingMode-schema,
   :gcp.cloudbuild.v1/BuildOptions.MachineType MachineType-schema,
   :gcp.cloudbuild.v1/BuildOptions.PoolOption PoolOption-schema,
   :gcp.cloudbuild.v1/BuildOptions.SubstitutionOption SubstitutionOption-schema,
   :gcp.cloudbuild.v1/BuildOptions.VerifyOption VerifyOption-schema})