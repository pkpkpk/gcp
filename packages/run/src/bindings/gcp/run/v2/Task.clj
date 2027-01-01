;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Task
  {:doc
     "<pre>\nTask represents a single run of a container to completion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Task}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Task"
   :gcp.dev/certification
     {:base-seed 1798637214141
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637214141 :standard 1798637214142 :stress 1798637214143}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:54.348971227Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.Condition :as Condition]
            [gcp.run.v2.Container :as Container]
            [gcp.run.v2.NodeSelector :as NodeSelector]
            [gcp.run.v2.SandboxConfiguration :as SandboxConfiguration]
            [gcp.run.v2.TaskAttemptResult :as TaskAttemptResult]
            [gcp.run.v2.Volume :as Volume]
            [gcp.run.v2.VpcAccess :as VpcAccess]
            [gcp.run.v2.WorkloadIdentityConfig :as WorkloadIdentityConfig])
  (:import [com.google.cloud.run.v2 ExecutionEnvironment Task Task$Builder]
           [com.google.protobuf Duration Timestamp]))

(declare from-edn to-edn)

(defn ^Task from-edn
  [arg]
  (global/strict! :gcp.run.v2/Task arg :from-edn)
  (let [builder (Task/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :completionTime))
      (.setCompletionTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :completionTime))))
    (when (seq (get arg :conditions))
      (.addAllConditions builder
                         (mapv Condition/from-edn (get arg :conditions))))
    (when (seq (get arg :containers))
      (.addAllContainers builder
                         (mapv Container/from-edn (get arg :containers))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :encryptionKey))
      (.setEncryptionKey builder (get arg :encryptionKey)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :execution))
      (.setExecution builder (get arg :execution)))
    (when (some? (get arg :executionEnvironment))
      (.setExecutionEnvironment builder
                                (ExecutionEnvironment/valueOf
                                  (get arg :executionEnvironment))))
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :gpuZonalRedundancyDisabled))
      (.setGpuZonalRedundancyDisabled builder
                                      (get arg :gpuZonalRedundancyDisabled)))
    (when (some? (get arg :index)) (.setIndex builder (int (get arg :index))))
    (when (some? (get arg :job)) (.setJob builder (get arg :job)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :lastAttemptResult))
      (.setLastAttemptResult builder
                             (TaskAttemptResult/from-edn
                               (get arg :lastAttemptResult))))
    (when (some? (get arg :logUri)) (.setLogUri builder (get arg :logUri)))
    (when (some? (get arg :maxRetries))
      (.setMaxRetries builder (int (get arg :maxRetries))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :nodeSelector))
      (.setNodeSelector builder
                        (NodeSelector/from-edn (get arg :nodeSelector))))
    (when (some? (get arg :observedGeneration))
      (.setObservedGeneration builder (long (get arg :observedGeneration))))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :retried))
      (.setRetried builder (int (get arg :retried))))
    (when (some? (get arg :sandboxes))
      (.setSandboxes builder
                     (SandboxConfiguration/from-edn (get arg :sandboxes))))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :scheduledTime))
      (.setScheduledTime builder
                         (protobuf/Timestamp-from-edn (get arg
                                                           :scheduledTime))))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (when (some? (get arg :startTime))
      (.setStartTime builder
                     (protobuf/Timestamp-from-edn (get arg :startTime))))
    (when (some? (get arg :timeout))
      (.setTimeout builder (protobuf/Duration-from-edn (get arg :timeout))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (seq (get arg :volumes))
      (.addAllVolumes builder (mapv Volume/from-edn (get arg :volumes))))
    (when (some? (get arg :vpcAccess))
      (.setVpcAccess builder (VpcAccess/from-edn (get arg :vpcAccess))))
    (when (some? (get arg :workloadIdentityConfig))
      (.setWorkloadIdentityConfig builder
                                  (WorkloadIdentityConfig/from-edn
                                    (get arg :workloadIdentityConfig))))
    (.build builder)))

(defn to-edn
  [^Task arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCompletionTime arg) (assoc :completionTime
                                           (protobuf/Timestamp-to-edn
                                             (.getCompletionTime arg)))
                (seq (.getConditionsList arg)) (assoc :conditions
                                                 (mapv Condition/to-edn
                                                   (.getConditionsList arg)))
                (seq (.getContainersList arg)) (assoc :containers
                                                 (mapv Container/to-edn
                                                   (.getContainersList arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasDeleteTime arg) (assoc :deleteTime
                                       (protobuf/Timestamp-to-edn
                                         (.getDeleteTime arg)))
                (some->> (.getEncryptionKey arg)
                         (not= ""))
                  (assoc :encryptionKey (.getEncryptionKey arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (some->> (.getExecution arg)
                         (not= ""))
                  (assoc :execution (.getExecution arg))
                (.getExecutionEnvironment arg)
                  (assoc :executionEnvironment
                    (.name (.getExecutionEnvironment arg)))
                (.hasExpireTime arg) (assoc :expireTime
                                       (protobuf/Timestamp-to-edn
                                         (.getExpireTime arg)))
                (.getGeneration arg) (assoc :generation (.getGeneration arg))
                (.hasGpuZonalRedundancyDisabled arg)
                  (assoc :gpuZonalRedundancyDisabled
                    (.getGpuZonalRedundancyDisabled arg))
                (.getIndex arg) (assoc :index (.getIndex arg))
                (some->> (.getJob arg)
                         (not= ""))
                  (assoc :job (.getJob arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (.hasLastAttemptResult arg) (assoc :lastAttemptResult
                                              (TaskAttemptResult/to-edn
                                                (.getLastAttemptResult arg)))
                (some->> (.getLogUri arg)
                         (not= ""))
                  (assoc :logUri (.getLogUri arg))
                (.getMaxRetries arg) (assoc :maxRetries (.getMaxRetries arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasNodeSelector arg) (assoc :nodeSelector
                                         (NodeSelector/to-edn (.getNodeSelector
                                                                arg)))
                (.getObservedGeneration arg) (assoc :observedGeneration
                                               (.getObservedGeneration arg))
                (.getReconciling arg) (assoc :reconciling (.getReconciling arg))
                (.getRetried arg) (assoc :retried (.getRetried arg))
                (.hasSandboxes arg) (assoc :sandboxes
                                      (SandboxConfiguration/to-edn
                                        (.getSandboxes arg)))
                (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                         (.getSatisfiesPzs arg))
                (.hasScheduledTime arg) (assoc :scheduledTime
                                          (protobuf/Timestamp-to-edn
                                            (.getScheduledTime arg)))
                (some->> (.getServiceAccount arg)
                         (not= ""))
                  (assoc :serviceAccount (.getServiceAccount arg))
                (.hasStartTime arg) (assoc :startTime
                                      (protobuf/Timestamp-to-edn (.getStartTime
                                                                   arg)))
                (.hasTimeout arg)
                  (assoc :timeout (protobuf/Duration-to-edn (.getTimeout arg)))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (seq (.getVolumesList arg))
                  (assoc :volumes (mapv Volume/to-edn (.getVolumesList arg)))
                (.hasVpcAccess arg) (assoc :vpcAccess
                                      (VpcAccess/to-edn (.getVpcAccess arg)))
                (.hasWorkloadIdentityConfig arg)
                  (assoc :workloadIdentityConfig
                    (WorkloadIdentityConfig/to-edn (.getWorkloadIdentityConfig
                                                     arg))))]
      (global/strict! :gcp.run.v2/Task res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nTask represents a single run of a container to completion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Task}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Task}
   [:annotations
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Unstructured key value map that may\nbe set by external tools to store and arbitrary metadata.\nThey are not queryable and should be preserved\nwhen modifying objects.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:completionTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents time when the Task was completed. It is not\nguaranteed to be set in happens-before order across separate operations.\n</pre>\n\n<code>\n.google.protobuf.Timestamp completion_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The completionTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:conditions
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Condition of this Task, containing its readiness status,\nand detailed error information in case it did not reach the desired state.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Condition conditions = 22 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Condition]]
   [:containers
    {:optional true,
     :getter-doc
       "<pre>\nHolds the single container that defines the unit of execution for this\ntask.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 14;</code>",
     :setter-doc
       "<pre>\nHolds the single container that defines the unit of execution for this\ntask.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 14;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Container]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents time when the task was created by the system.\nIt is not guaranteed to be set in happens-before order across separate\noperations.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:deleteTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For a deleted resource, the deletion time. It is only\npopulated as a response to a Delete request.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The deleteTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:encryptionKey
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A reference to a customer managed encryption key (CMEK) to use\nto encrypt this container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>\nstring encryption_key = 28 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The encryptionKey."}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 99 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The etag."}
    [:string {:min 1, :gen/max 1}]]
   [:execution
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The name of the parent Execution.\n</pre>\n\n<code>\nstring execution = 13 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The execution."}
    [:string {:min 1, :gen/max 1}]]
   [:executionEnvironment
    {:optional true,
     :getter-doc
       "<pre>\nThe execution environment being used to host this Task.\n</pre>\n\n<code>.google.cloud.run.v2.ExecutionEnvironment execution_environment = 20;</code>\n\n@return The executionEnvironment.",
     :setter-doc
       "<pre>\nThe execution environment being used to host this Task.\n</pre>\n\n<code>.google.cloud.run.v2.ExecutionEnvironment execution_environment = 20;</code>\n\n@param value The executionEnvironment to set.\n@return This builder for chaining."}
    [:enum {:closed true} "EXECUTION_ENVIRONMENT_UNSPECIFIED"
     "EXECUTION_ENVIRONMENT_GEN1" "EXECUTION_ENVIRONMENT_GEN2"]]
   [:expireTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For a deleted resource, the time after which it will be\npermamently deleted. It is only populated as a response to a Delete\nrequest.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The expireTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:generation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A number that monotonically increases every time the user\nmodifies the desired state.\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The generation."}
    :i64]
   [:gpuZonalRedundancyDisabled
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOptional. Output only. True if GPU zonal redundancy is disabled on this\ntask.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 37 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The gpuZonalRedundancyDisabled."}
    :boolean]
   [:index
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Index of the Task, unique per execution, and beginning at 0.\n</pre>\n\n<code>int32 index = 24 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The index."}
    :i32]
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
   [:lastAttemptResult
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Result of the last attempt of this Task.\n</pre>\n\n<code>\n.google.cloud.run.v2.TaskAttemptResult last_attempt_result = 26 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The lastAttemptResult."}
    :gcp.run.v2/TaskAttemptResult]
   [:logUri
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. URI where logs for this execution can be found in Cloud\nConsole.\n</pre>\n\n<code>string log_uri = 32 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The logUri."}
    [:string {:min 1, :gen/max 1}]]
   [:maxRetries
    {:optional true,
     :getter-doc
       "<pre>\nNumber of retries allowed per Task, before marking this Task failed.\n</pre>\n\n<code>int32 max_retries = 16;</code>\n\n@return The maxRetries.",
     :setter-doc
       "<pre>\nNumber of retries allowed per Task, before marking this Task failed.\n</pre>\n\n<code>int32 max_retries = 16;</code>\n\n@param value The maxRetries to set.\n@return This builder for chaining."}
    :i32]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The unique name of this Task.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The name."}
    [:string {:min 1, :gen/max 1}]]
   [:nodeSelector
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The node selector for the task.\n</pre>\n\n<code>\n.google.cloud.run.v2.NodeSelector node_selector = 36 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The nodeSelector."}
    :gcp.run.v2/NodeSelector]
   [:observedGeneration
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The generation of this Task. See comments in `Job.reconciling`\nfor additional information on reconciliation process in Cloud Run.\n</pre>\n\n<code>int64 observed_generation = 23 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The observedGeneration."}
    :i64]
   [:reconciling
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Indicates whether the resource's reconciliation is still in\nprogress. See comments in `Job.reconciling` for additional information on\nreconciliation process in Cloud Run.\n</pre>\n\n<code>bool reconciling = 21 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The reconciling."}
    :boolean]
   [:retried
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The number of times this Task was retried.\nTasks are retried when they fail up to the maxRetries limit.\n</pre>\n\n<code>int32 retried = 25 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The retried."}
    :i32]
   [:sandboxes
    {:optional true,
     :getter-doc
       "<pre>\nConfiguration for sandboxes.\n</pre>\n\n<code>.google.cloud.run.v2.SandboxConfiguration sandboxes = 40;</code>\n\n@return The sandboxes.",
     :setter-doc
       "<pre>\nConfiguration for sandboxes.\n</pre>\n\n<code>.google.cloud.run.v2.SandboxConfiguration sandboxes = 40;</code>"}
    :gcp.run.v2/SandboxConfiguration]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Reserved for future use.\n</pre>\n\n<code>bool satisfies_pzs = 33 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The satisfiesPzs."}
    :boolean]
   [:scheduledTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents time when the task was scheduled to run by the\nsystem. It is not guaranteed to be set in happens-before order across\nseparate operations.\n</pre>\n\n<code>\n.google.protobuf.Timestamp scheduled_time = 34 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The scheduledTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "<pre>\nEmail address of the IAM service account associated with the Task of a\nJob. The service account represents the identity of the\nrunning task, and determines what permissions the task has. If\nnot provided, the task will use the project's default service account.\n</pre>\n\n<code>string service_account = 18;</code>\n\n@return The serviceAccount.",
     :setter-doc
       "<pre>\nEmail address of the IAM service account associated with the Task of a\nJob. The service account represents the identity of the\nrunning task, and determines what permissions the task has. If\nnot provided, the task will use the project's default service account.\n</pre>\n\n<code>string service_account = 18;</code>\n\n@param value The serviceAccount to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:startTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents time when the task started to run.\nIt is not guaranteed to be set in happens-before order across separate\noperations.\n</pre>\n\n<code>.google.protobuf.Timestamp start_time = 27 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The startTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:timeout
    {:optional true,
     :getter-doc
       "<pre>\nMax allowed time duration the Task may be active before the system will\nactively try to mark it failed and kill associated containers. This applies\nper attempt of a task, meaning each retry can run for the full timeout.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 17;</code>\n\n@return The timeout.",
     :setter-doc
       "<pre>\nMax allowed time duration the Task may be active before the system will\nactively try to mark it failed and kill associated containers. This applies\nper attempt of a task, meaning each retry can run for the full timeout.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 17;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:uid
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Server assigned unique identifier for the Task. The value is a\nUUID4 string and guaranteed to remain unchanged until the resource is\ndeleted.\n</pre>\n\n<code>string uid = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The uid."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The last-modified time.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:volumes
    {:optional true,
     :getter-doc
       "<pre>\nA list of Volumes to make available to containers.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Volume volumes = 15;</code>",
     :setter-doc
       "<pre>\nA list of Volumes to make available to containers.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Volume volumes = 15;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Volume]]
   [:vpcAccess
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. VPC Access configuration to use for this Task. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>\n.google.cloud.run.v2.VpcAccess vpc_access = 29 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The vpcAccess."}
    :gcp.run.v2/VpcAccess]
   [:workloadIdentityConfig
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The Task's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 38 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The workloadIdentityConfig.",
     :setter-doc
       "<pre>\nOptional. The Task's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 38 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/WorkloadIdentityConfig]])

(global/include-registry! "gcp.run.v2.Task" {:gcp.run.v2/Task schema})