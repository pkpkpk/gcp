;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildStep
  {:doc
     "A step in the build pipeline.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildStep`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BuildStep"
   :gcp.dev/certification
     {:base-seed 1798854184275
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184275 :standard 1798854184276 :stress 1798854184277}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.318705859Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv not= seq some->>
                   some? when])
  (:require [gcp.cloudbuild.v1.StepResult :as StepResult]
            [gcp.cloudbuild.v1.TimeSpan :as TimeSpan]
            [gcp.cloudbuild.v1.Volume :as Volume]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Build$Status BuildStep BuildStep$Builder]
           [com.google.protobuf Duration ProtocolStringList]))

(declare from-edn to-edn)

(defn ^BuildStep from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildStep arg :from-edn)
  (let [builder (BuildStep/newBuilder)]
    (when (seq (get arg :allowExitCodes))
      (.addAllAllowExitCodes builder (seq (get arg :allowExitCodes))))
    (when (some? (get arg :allowFailure))
      (.setAllowFailure builder (get arg :allowFailure)))
    (when (seq (get arg :args)) (.addAllArgs builder (seq (get arg :args))))
    (when (some? (get arg :automapSubstitutions))
      (.setAutomapSubstitutions builder (get arg :automapSubstitutions)))
    (when (some? (get arg :dir)) (.setDir builder (get arg :dir)))
    (when (some? (get arg :entrypoint))
      (.setEntrypoint builder (get arg :entrypoint)))
    (when (seq (get arg :env)) (.addAllEnv builder (seq (get arg :env))))
    (when (some? (get arg :exitCode))
      (.setExitCode builder (int (get arg :exitCode))))
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :owExitCodes))
      (.addAllowExitCodes builder (int (get arg :owExitCodes))))
    (when (some? (get arg :pullTiming))
      (.setPullTiming builder (TimeSpan/from-edn (get arg :pullTiming))))
    (when (seq (get arg :results))
      (.addAllResults builder (mapv StepResult/from-edn (get arg :results))))
    (when (some? (get arg :script)) (.setScript builder (get arg :script)))
    (when (seq (get arg :secretEnv))
      (.addAllSecretEnv builder (seq (get arg :secretEnv))))
    (when (some? (get arg :status))
      (.setStatus builder (Build$Status/valueOf (get arg :status))))
    (when (some? (get arg :timeout))
      (.setTimeout builder (protobuf/Duration-from-edn (get arg :timeout))))
    (when (some? (get arg :timing))
      (.setTiming builder (TimeSpan/from-edn (get arg :timing))))
    (when (seq (get arg :volumes))
      (.addAllVolumes builder (mapv Volume/from-edn (get arg :volumes))))
    (when (seq (get arg :waitFor))
      (.addAllWaitFor builder (seq (get arg :waitFor))))
    (.build builder)))

(defn to-edn
  [^BuildStep arg]
  (when arg
    (let [res
            (cond-> {:name (.getName arg)}
              (seq (.getAllowExitCodesList arg))
                (assoc :allowExitCodes (seq (.getAllowExitCodesList arg)))
              (.getAllowFailure arg) (assoc :allowFailure
                                       (.getAllowFailure arg))
              (seq (.getArgsList arg)) (assoc :args
                                         (protobuf/ProtocolStringList-to-edn
                                           (.getArgsList arg)))
              (.hasAutomapSubstitutions arg) (assoc :automapSubstitutions
                                               (.getAutomapSubstitutions arg))
              (some->> (.getDir arg)
                       (not= ""))
                (assoc :dir (.getDir arg))
              (some->> (.getEntrypoint arg)
                       (not= ""))
                (assoc :entrypoint (.getEntrypoint arg))
              (seq (.getEnvList arg)) (assoc :env
                                        (protobuf/ProtocolStringList-to-edn
                                          (.getEnvList arg)))
              (.getExitCode arg) (assoc :exitCode (.getExitCode arg))
              (some->> (.getId arg)
                       (not= ""))
                (assoc :id (.getId arg))
              (.hasPullTiming arg) (assoc :pullTiming
                                     (TimeSpan/to-edn (.getPullTiming arg)))
              (seq (.getResultsList arg))
                (assoc :results (mapv StepResult/to-edn (.getResultsList arg)))
              (some->> (.getScript arg)
                       (not= ""))
                (assoc :script (.getScript arg))
              (seq (.getSecretEnvList arg))
                (assoc :secretEnv
                  (protobuf/ProtocolStringList-to-edn (.getSecretEnvList arg)))
              (.getStatus arg) (assoc :status (.name (.getStatus arg)))
              (.hasTimeout arg) (assoc :timeout
                                  (protobuf/Duration-to-edn (.getTimeout arg)))
              (.hasTiming arg) (assoc :timing
                                 (TimeSpan/to-edn (.getTiming arg)))
              (seq (.getVolumesList arg))
                (assoc :volumes (mapv Volume/to-edn (.getVolumesList arg)))
              (seq (.getWaitForList arg)) (assoc :waitFor
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getWaitForList arg))))]
      (global/strict! :gcp.cloudbuild.v1/BuildStep res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A step in the build pipeline.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildStep`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuildStep}
   [:allowExitCodes
    {:optional true,
     :doc
       "Allow this build step to fail without failing the entire build if and\nonly if the exit code is one of the specified codes. If allow_failure\nis also specified, this field will take precedence.\n\n`repeated int32 allow_exit_codes = 18;`"}
    [:sequential {:min 1, :gen/max 2} :i32]]
   [:allowFailure
    {:optional true,
     :doc
       "Allow this build step to fail without failing the entire build.\n\nIf false, the entire build will fail if this step fails. Otherwise, the\nbuild will succeed, but this step will still have a failure status.\nError information will be reported in the failure_detail field.\n\n`bool allow_failure = 14;`"}
    :boolean]
   [:args
    {:optional true,
     :doc
       "A list of arguments that will be presented to the step when it is started.\n\nIf the image used to run the step's container has an entrypoint, the `args`\nare used as arguments to that entrypoint. If the image does not define\nan entrypoint, the first element in args is used as the entrypoint,\nand the remainder will be used as arguments.\n\n`repeated string args = 3;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:automapSubstitutions
    {:optional true,
     :doc
       "Option to include built-in and custom substitutions as env variables\nfor this build step. This option will override the global option\nin BuildOption.\n\n`optional bool automap_substitutions = 20;`"}
    :boolean]
   [:dir
    {:optional true,
     :doc
       "Working directory to use when running this step's container.\n\nIf this value is a relative path, it is relative to the build's working\ndirectory. If this value is absolute, it may be outside the build's working\ndirectory, in which case the contents of the path may not be persisted\nacross build step executions, unless a `volume` for that path is specified.\n\nIf the build specifies a `RepoSource` with `dir` and a step with a `dir`,\nwhich specifies an absolute path, the `RepoSource` `dir` is ignored for\nthe step's execution.\n\n`string dir = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:entrypoint
    {:optional true,
     :doc
       "Entrypoint to be used instead of the build step image's default entrypoint.\nIf unset, the image's default entrypoint is used.\n\n`string entrypoint = 7;`"}
    [:string {:min 1, :gen/max 1}]]
   [:env
    {:optional true,
     :doc
       "A list of environment variable definitions to be used when running a step.\n\nThe elements are of the form \"KEY=VALUE\" for the environment variable \"KEY\"\nbeing given the value \"VALUE\".\n\n`repeated string env = 2;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:exitCode
    {:optional true,
     :read-only true,
     :doc
       "Output only. Return code from running the step.\n\n`int32 exit_code = 16 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]
   [:id
    {:optional true,
     :doc
       "Unique identifier for this build step, used in `wait_for` to\nreference this build step as a dependency.\n\n`string id = 5;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The name of the container image that will run this particular\nbuild step.\n\nIf the image is available in the host's Docker daemon's cache, it\nwill be run directly. If not, the host will attempt to pull the image\nfirst, using the builder service account's credentials if necessary.\n\nThe Docker daemon's cache will already have the latest versions of all of\nthe officially supported build steps\n([https://github.com/GoogleCloudPlatform/cloud-builders](https://github.com/GoogleCloudPlatform/cloud-builders)).\nThe Docker daemon will also have cached many of the layers for some popular\nimages, like \"ubuntu\", \"debian\", but they will be refreshed at the time you\nattempt to use them.\n\nIf you built an image in a previous build step, it will be stored in the\nhost's Docker daemon's cache and is available to use as the name for a\nlater build step.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:pullTiming
    {:optional true,
     :read-only true,
     :doc
       "Output only. Stores timing information for pulling this build step's\nbuilder image only.\n\n`.google.devtools.cloudbuild.v1.TimeSpan pull_timing = 13 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/TimeSpan]
   [:results
    {:optional true,
     :doc
       "Declaration of results for this build step.\n\n`repeated .google.devtools.cloudbuild.v1.StepResult results = 21;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/StepResult]]
   [:script
    {:optional true,
     :doc
       "A shell script to be executed in the step.\n\nWhen script is provided, the user cannot specify the entrypoint or args.\n\n`string script = 19;`"}
    [:string {:min 1, :gen/max 1}]]
   [:secretEnv
    {:optional true,
     :doc
       "A list of environment variables which are encrypted using a Cloud Key\nManagement Service crypto key. These values must be specified in the\nbuild's `Secret`.\n\n`repeated string secret_env = 8;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:status
    {:optional true,
     :read-only true,
     :doc
       "Output only. Status of the build step. At this time, build step status is\nonly updated on build completion; step status is not updated in real-time\nas the build progresses.\n\n`.google.devtools.cloudbuild.v1.Build.Status status = 12 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "STATUS_UNKNOWN" "PENDING" "QUEUED" "WORKING"
     "SUCCESS" "FAILURE" "INTERNAL_ERROR" "TIMEOUT" "CANCELLED" "EXPIRED"]]
   [:timeout
    {:optional true,
     :doc
       "Time limit for executing this build step. If not defined, the step has no\ntime limit and will be allowed to continue to run until either it completes\nor the build itself times out.\n\n`.google.protobuf.Duration timeout = 11;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:timing
    {:optional true,
     :read-only true,
     :doc
       "Output only. Stores timing information for executing this build step.\n\n`.google.devtools.cloudbuild.v1.TimeSpan timing = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/TimeSpan]
   [:volumes
    {:optional true,
     :doc
       "List of volumes to mount into the build step.\n\nEach volume is created as an empty volume prior to execution of the\nbuild step. Upon completion of the build, volumes and their contents are\ndiscarded.\n\nUsing a named volume in only one step is not valid as it is indicative\nof a build request with an incorrect configuration.\n\n`repeated .google.devtools.cloudbuild.v1.Volume volumes = 9;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.cloudbuild.v1/Volume]]
   [:waitFor
    {:optional true,
     :doc
       "The ID(s) of the step(s) that this build step depends on.\nThis build step will not start until all the build steps in `wait_for`\nhave completed successfully. If `wait_for` is empty, this build step will\nstart when all previous build steps in the `Build.Steps` list have\ncompleted successfully.\n\n`repeated string wait_for = 6;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.cloudbuild.v1.BuildStep"
                          {:gcp.cloudbuild.v1/BuildStep schema})