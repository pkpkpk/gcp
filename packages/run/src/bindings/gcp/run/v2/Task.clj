;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Task
  {:doc
     "Task represents a single run of a container to completion.\n\nProtobuf type `google.cloud.run.v2.Task`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Task"
   :gcp.dev/certification
     {:base-seed 1798842889267
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842889267 :standard 1798842889268 :stress 1798842889269}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:49.493721137Z"}}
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
      "Task represents a single run of a container to completion.\n\nProtobuf type `google.cloud.run.v2.Task`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Task}
   [:annotations
    {:optional true,
     :read-only true,
     :doc
       "Output only. Unstructured key value map that may\nbe set by external tools to store and arbitrary metadata.\nThey are not queryable and should be preserved\nwhen modifying objects.\n\n`map<string, string> annotations = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:completionTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Represents time when the Task was completed. It is not\nguaranteed to be set in happens-before order across separate operations.\n\n`.google.protobuf.Timestamp completion_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:conditions
    {:optional true,
     :read-only true,
     :doc
       "Output only. The Condition of this Task, containing its readiness status,\nand detailed error information in case it did not reach the desired state.\n\n`repeated .google.cloud.run.v2.Condition conditions = 22 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Condition]]
   [:containers
    {:optional true,
     :doc
       "Holds the single container that defines the unit of execution for this\ntask.\n\n`repeated .google.cloud.run.v2.Container containers = 14;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Container]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Represents time when the task was created by the system.\nIt is not guaranteed to be set in happens-before order across separate\noperations.\n\n`.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:deleteTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. For a deleted resource, the deletion time. It is only\npopulated as a response to a Delete request.\n\n`.google.protobuf.Timestamp delete_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:encryptionKey
    {:optional true,
     :read-only true,
     :doc
       "Output only. A reference to a customer managed encryption key (CMEK) to use\nto encrypt this container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n\n`string encryption_key = 28 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :read-only true,
     :doc
       "Output only. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n\n`string etag = 99 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:execution
    {:optional true,
     :read-only true,
     :doc
       "Output only. The name of the parent Execution.\n\n`string execution = 13 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:executionEnvironment
    {:optional true,
     :doc
       "The execution environment being used to host this Task.\n\n`.google.cloud.run.v2.ExecutionEnvironment execution_environment = 20;`"}
    [:enum {:closed true} "EXECUTION_ENVIRONMENT_UNSPECIFIED"
     "EXECUTION_ENVIRONMENT_GEN1" "EXECUTION_ENVIRONMENT_GEN2"]]
   [:expireTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. For a deleted resource, the time after which it will be\npermamently deleted. It is only populated as a response to a Delete\nrequest.\n\n`.google.protobuf.Timestamp expire_time = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:generation
    {:optional true,
     :read-only true,
     :doc
       "Output only. A number that monotonically increases every time the user\nmodifies the desired state.\n\n`int64 generation = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i64]
   [:gpuZonalRedundancyDisabled
    {:optional true,
     :read-only true,
     :doc
       "Optional. Output only. True if GPU zonal redundancy is disabled on this\ntask.\n\n`optional bool gpu_zonal_redundancy_disabled = 37 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:index
    {:optional true,
     :read-only true,
     :doc
       "Output only. Index of the Task, unique per execution, and beginning at 0.\n\n`int32 index = 24 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]
   [:job
    {:optional true,
     :read-only true,
     :doc
       "Output only. The name of the parent Job.\n\n`string job = 12 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:labels
    {:optional true,
     :read-only true,
     :doc
       "Output only. Unstructured key value map that can be used to organize and\ncategorize objects. User-provided labels are shared with Google's billing\nsystem, so they can be used to filter, or break down billing charges by\nteam, component, environment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels\n\n`map<string, string> labels = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:lastAttemptResult
    {:optional true,
     :read-only true,
     :doc
       "Output only. Result of the last attempt of this Task.\n\n`.google.cloud.run.v2.TaskAttemptResult last_attempt_result = 26 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.run.v2/TaskAttemptResult]
   [:logUri
    {:optional true,
     :read-only true,
     :doc
       "Output only. URI where logs for this execution can be found in Cloud\nConsole.\n\n`string log_uri = 32 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:maxRetries
    {:optional true,
     :doc
       "Number of retries allowed per Task, before marking this Task failed.\n\n`int32 max_retries = 16;`"}
    :i32]
   [:name
    {:optional true,
     :read-only true,
     :doc
       "Output only. The unique name of this Task.\n\n`string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:nodeSelector
    {:optional true,
     :read-only true,
     :doc
       "Output only. The node selector for the task.\n\n`.google.cloud.run.v2.NodeSelector node_selector = 36 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.run.v2/NodeSelector]
   [:observedGeneration
    {:optional true,
     :read-only true,
     :doc
       "Output only. The generation of this Task. See comments in `Job.reconciling`\nfor additional information on reconciliation process in Cloud Run.\n\n`int64 observed_generation = 23 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i64]
   [:reconciling
    {:optional true,
     :read-only true,
     :doc
       "Output only. Indicates whether the resource's reconciliation is still in\nprogress. See comments in `Job.reconciling` for additional information on\nreconciliation process in Cloud Run.\n\n`bool reconciling = 21 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:retried
    {:optional true,
     :read-only true,
     :doc
       "Output only. The number of times this Task was retried.\nTasks are retried when they fail up to the maxRetries limit.\n\n`int32 retried = 25 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]
   [:sandboxes
    {:optional true,
     :doc
       "Configuration for sandboxes.\n\n`.google.cloud.run.v2.SandboxConfiguration sandboxes = 40;`"}
    :gcp.run.v2/SandboxConfiguration]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :doc
       "Output only. Reserved for future use.\n\n`bool satisfies_pzs = 33 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:scheduledTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Represents time when the task was scheduled to run by the\nsystem. It is not guaranteed to be set in happens-before order across\nseparate operations.\n\n`.google.protobuf.Timestamp scheduled_time = 34 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:serviceAccount
    {:optional true,
     :doc
       "Email address of the IAM service account associated with the Task of a\nJob. The service account represents the identity of the\nrunning task, and determines what permissions the task has. If\nnot provided, the task will use the project's default service account.\n\n`string service_account = 18;`"}
    [:string {:min 1, :gen/max 1}]]
   [:startTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Represents time when the task started to run.\nIt is not guaranteed to be set in happens-before order across separate\noperations.\n\n`.google.protobuf.Timestamp start_time = 27 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:timeout
    {:optional true,
     :doc
       "Max allowed time duration the Task may be active before the system will\nactively try to mark it failed and kill associated containers. This applies\nper attempt of a task, meaning each retry can run for the full timeout.\n\n`.google.protobuf.Duration timeout = 17;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:uid
    {:optional true,
     :read-only true,
     :doc
       "Output only. Server assigned unique identifier for the Task. The value is a\nUUID4 string and guaranteed to remain unchanged until the resource is\ndeleted.\n\n`string uid = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The last-modified time.\n\n`.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:volumes
    {:optional true,
     :doc
       "A list of Volumes to make available to containers.\n\n`repeated .google.cloud.run.v2.Volume volumes = 15;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Volume]]
   [:vpcAccess
    {:optional true,
     :read-only true,
     :doc
       "Output only. VPC Access configuration to use for this Task. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n\n`.google.cloud.run.v2.VpcAccess vpc_access = 29 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.run.v2/VpcAccess]
   [:workloadIdentityConfig
    {:optional true,
     :doc
       "Optional. The Task's workload identity settings.\n\n`.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 38 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.run.v2/WorkloadIdentityConfig]])

(global/include-registry! "gcp.run.v2.Task" {:gcp.run.v2/Task schema})