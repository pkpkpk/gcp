;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Execution
  {:doc
     "<pre>\nExecution represents the configuration of a single execution. A execution an\nimmutable resource that references a container image which is run to\ncompletion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Execution}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Execution"
   :gcp.dev/certification
     {:base-seed 1798637211163
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637211163 :standard 1798637211164 :stress 1798637211165}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:51.366867197Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.Condition :as Condition]
            [gcp.run.v2.TaskTemplate :as TaskTemplate])
  (:import [com.google.api LaunchStage]
           [com.google.cloud.run.v2 Execution Execution$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^Execution from-edn
  [arg]
  (global/strict! :gcp.run.v2/Execution arg :from-edn)
  (let [builder (Execution/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :cancelledCount))
      (.setCancelledCount builder (int (get arg :cancelledCount))))
    (when (some? (get arg :client)) (.setClient builder (get arg :client)))
    (when (some? (get arg :clientVersion))
      (.setClientVersion builder (get arg :clientVersion)))
    (when (some? (get arg :completionTime))
      (.setCompletionTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :completionTime))))
    (when (seq (get arg :conditions))
      (.addAllConditions builder
                         (mapv Condition/from-edn (get arg :conditions))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :creator)) (.setCreator builder (get arg :creator)))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (when (some? (get arg :failedCount))
      (.setFailedCount builder (int (get arg :failedCount))))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :job)) (.setJob builder (get arg :job)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :launchStage))
      (.setLaunchStage builder (LaunchStage/valueOf (get arg :launchStage))))
    (when (some? (get arg :logUri)) (.setLogUri builder (get arg :logUri)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :observedGeneration))
      (.setObservedGeneration builder (long (get arg :observedGeneration))))
    (when (some? (get arg :parallelism))
      (.setParallelism builder (int (get arg :parallelism))))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :retriedCount))
      (.setRetriedCount builder (int (get arg :retriedCount))))
    (when (some? (get arg :runningCount))
      (.setRunningCount builder (int (get arg :runningCount))))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :startTime))
      (.setStartTime builder
                     (protobuf/Timestamp-from-edn (get arg :startTime))))
    (when (some? (get arg :succeededCount))
      (.setSucceededCount builder (int (get arg :succeededCount))))
    (when (some? (get arg :taskCount))
      (.setTaskCount builder (int (get arg :taskCount))))
    (when (some? (get arg :template))
      (.setTemplate builder (TaskTemplate/from-edn (get arg :template))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^Execution arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.getCancelledCount arg) (assoc :cancelledCount
                                           (.getCancelledCount arg))
                (some->> (.getClient arg)
                         (not= ""))
                  (assoc :client (.getClient arg))
                (some->> (.getClientVersion arg)
                         (not= ""))
                  (assoc :clientVersion (.getClientVersion arg))
                (.hasCompletionTime arg) (assoc :completionTime
                                           (protobuf/Timestamp-to-edn
                                             (.getCompletionTime arg)))
                (seq (.getConditionsList arg)) (assoc :conditions
                                                 (mapv Condition/to-edn
                                                   (.getConditionsList arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getCreator arg)
                         (not= ""))
                  (assoc :creator (.getCreator arg))
                (.hasDeleteTime arg) (assoc :deleteTime
                                       (protobuf/Timestamp-to-edn
                                         (.getDeleteTime arg)))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.hasExpireTime arg) (assoc :expireTime
                                       (protobuf/Timestamp-to-edn
                                         (.getExpireTime arg)))
                (.getFailedCount arg) (assoc :failedCount (.getFailedCount arg))
                (.getGeneration arg) (assoc :generation (.getGeneration arg))
                (some->> (.getJob arg)
                         (not= ""))
                  (assoc :job (.getJob arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (.getLaunchStage arg) (assoc :launchStage
                                        (.name (.getLaunchStage arg)))
                (some->> (.getLogUri arg)
                         (not= ""))
                  (assoc :logUri (.getLogUri arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getObservedGeneration arg) (assoc :observedGeneration
                                               (.getObservedGeneration arg))
                (.getParallelism arg) (assoc :parallelism (.getParallelism arg))
                (.getReconciling arg) (assoc :reconciling (.getReconciling arg))
                (.getRetriedCount arg) (assoc :retriedCount
                                         (.getRetriedCount arg))
                (.getRunningCount arg) (assoc :runningCount
                                         (.getRunningCount arg))
                (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                         (.getSatisfiesPzs arg))
                (.hasStartTime arg) (assoc :startTime
                                      (protobuf/Timestamp-to-edn (.getStartTime
                                                                   arg)))
                (.getSucceededCount arg) (assoc :succeededCount
                                           (.getSucceededCount arg))
                (.getTaskCount arg) (assoc :taskCount (.getTaskCount arg))
                (.hasTemplate arg) (assoc :template
                                     (TaskTemplate/to-edn (.getTemplate arg)))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.run.v2/Execution res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nExecution represents the configuration of a single execution. A execution an\nimmutable resource that references a container image which is run to\ncompletion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Execution}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Execution}
   [:annotations
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Unstructured key value map that may\nbe set by external tools to store and arbitrary metadata.\nThey are not queryable and should be preserved\nwhen modifying objects.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:cancelledCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The number of tasks which reached phase Cancelled.\n</pre>\n\n<code>int32 cancelled_count = 24 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The cancelledCount."}
    :i32]
   [:client
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Arbitrary identifier for the API client.\n</pre>\n\n<code>string client = 33 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The client."}
    [:string {:min 1, :gen/max 1}]]
   [:clientVersion
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Arbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 34 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The clientVersion."}
    [:string {:min 1, :gen/max 1}]]
   [:completionTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents time when the execution was completed. It is not\nguaranteed to be set in happens-before order across separate operations.\n</pre>\n\n<code>\n.google.protobuf.Timestamp completion_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The completionTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:conditions
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Condition of this Execution, containing its readiness\nstatus, and detailed error information in case it did not reach the desired\nstate.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Condition conditions = 17 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Condition]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents time when the execution was acknowledged by the\nexecution controller. It is not guaranteed to be set in happens-before\norder across separate operations.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:creator
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Email address of the authenticated creator.\n</pre>\n\n<code>string creator = 32 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The creator."}
    [:string {:min 1, :gen/max 1}]]
   [:deleteTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For a deleted resource, the deletion time. It is only\npopulated as a response to a Delete request.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The deleteTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:etag
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 99 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The etag."}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For a deleted resource, the time after which it will be\npermamently deleted. It is only populated as a response to a Delete\nrequest.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The expireTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:failedCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The number of tasks which reached phase Failed.\n</pre>\n\n<code>int32 failed_count = 21 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The failedCount."}
    :i32]
   [:generation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A number that monotonically increases every time the user\nmodifies the desired state.\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The generation."}
    :i64]
   [:job
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The name of the parent Job.\n</pre>\n\n<code>\nstring job = 12 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The job."}
    [:string {:min 1, :gen/max 1}]]
   [:labels
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Unstructured key value map that can be used to organize and\ncategorize objects. User-provided labels are shared with Google's billing\nsystem, so they can be used to filter, or break down billing charges by\nteam, component, environment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:launchStage
    {:optional true,
     :getter-doc
       "<pre>\nThe least stable launch stage needed to create this resource, as defined by\n[Google Cloud Platform Launch\nStages](https://cloud.google.com/terms/launch-stages). Cloud Run supports\n`ALPHA`, `BETA`, and `GA`.\n\nNote that this value might not be what was used\nas input. For example, if ALPHA was provided as input in the parent\nresource, but only BETA and GA-level features are used, this field will be\nBETA.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 11;</code>\n\n@return The launchStage.",
     :setter-doc
       "<pre>\nThe least stable launch stage needed to create this resource, as defined by\n[Google Cloud Platform Launch\nStages](https://cloud.google.com/terms/launch-stages). Cloud Run supports\n`ALPHA`, `BETA`, and `GA`.\n\nNote that this value might not be what was used\nas input. For example, if ALPHA was provided as input in the parent\nresource, but only BETA and GA-level features are used, this field will be\nBETA.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 11;</code>\n\n@param value The launchStage to set.\n@return This builder for chaining."}
    [:enum {:closed true} "LAUNCH_STAGE_UNSPECIFIED" "UNIMPLEMENTED" "PRELAUNCH"
     "EARLY_ACCESS" "ALPHA" "BETA" "GA" "DEPRECATED"]]
   [:logUri
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. URI where logs for this execution can be found in Cloud\nConsole.\n</pre>\n\n<code>string log_uri = 26 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The logUri."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The unique name of this Execution.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The name."}
    [:string {:min 1, :gen/max 1}]]
   [:observedGeneration
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The generation of this Execution. See comments in\n`reconciling` for additional information on reconciliation process in Cloud\nRun.\n</pre>\n\n<code>int64 observed_generation = 18 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The observedGeneration."}
    :i64]
   [:parallelism
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Specifies the maximum desired number of tasks the execution\nshould run at any given time. Must be &lt;= task_count. The actual number of\ntasks running in steady state will be less than this number when\n((.spec.task_count - .status.successful) &lt; .spec.parallelism), i.e. when\nthe work left to do is less than max parallelism.\n</pre>\n\n<code>int32 parallelism = 13 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The parallelism."}
    :i32]
   [:reconciling
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Indicates whether the resource's reconciliation is still in\nprogress. See comments in `Job.reconciling` for additional information on\nreconciliation process in Cloud Run.\n</pre>\n\n<code>bool reconciling = 16 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The reconciling."}
    :boolean]
   [:retriedCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The number of tasks which have retried at least once.\n</pre>\n\n<code>int32 retried_count = 25 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The retriedCount."}
    :i32]
   [:runningCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The number of actively running tasks.\n</pre>\n\n<code>int32 running_count = 19 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The runningCount."}
    :i32]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Reserved for future use.\n</pre>\n\n<code>bool satisfies_pzs = 27 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The satisfiesPzs."}
    :boolean]
   [:startTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents time when the execution started to run.\nIt is not guaranteed to be set in happens-before order across separate\noperations.\n</pre>\n\n<code>.google.protobuf.Timestamp start_time = 22 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The startTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:succeededCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The number of tasks which reached phase Succeeded.\n</pre>\n\n<code>int32 succeeded_count = 20 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The succeededCount."}
    :i32]
   [:taskCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Specifies the desired number of tasks the execution should\nrun. Setting to 1 means that parallelism is limited to 1 and the success of\nthat task signals the success of the execution.\n</pre>\n\n<code>int32 task_count = 14 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The taskCount."}
    :i32]
   [:template
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The template used to create tasks for this execution.\n</pre>\n\n<code>\n.google.cloud.run.v2.TaskTemplate template = 15 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The template."}
    :gcp.run.v2/TaskTemplate]
   [:uid
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Server assigned unique identifier for the Execution. The value\nis a UUID4 string and guaranteed to remain unchanged until the resource is\ndeleted.\n</pre>\n\n<code>string uid = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The uid."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The last-modified time.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.run.v2.Execution" {:gcp.run.v2/Execution schema})