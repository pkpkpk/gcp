;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.WorkerPool
  {:doc
     "WorkerPool acts as a top-level container that manages a set of\nconfigurations and revision templates which implement a pull-based workload.\nWorkerPool exists to provide a singular abstraction which can be access\ncontrolled, reasoned about, and which encapsulates software lifecycle\ndecisions such as rollout policy and team resource ownership.\n\nProtobuf type `google.cloud.run.v2.WorkerPool`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.WorkerPool"
   :gcp.dev/certification
     {:base-seed 1798842885167
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842885167 :standard 1798842885168 :stress 1798842885169}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:45.466834845Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.BinaryAuthorization :as BinaryAuthorization]
            [gcp.run.v2.Condition :as Condition]
            [gcp.run.v2.InstanceSplit :as InstanceSplit]
            [gcp.run.v2.InstanceSplitStatus :as InstanceSplitStatus]
            [gcp.run.v2.WorkerPoolRevisionTemplate :as
             WorkerPoolRevisionTemplate]
            [gcp.run.v2.WorkerPoolScaling :as WorkerPoolScaling])
  (:import [com.google.api LaunchStage]
           [com.google.cloud.run.v2 WorkerPool WorkerPool$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^WorkerPool from-edn
  [arg]
  (global/strict! :gcp.run.v2/WorkerPool arg :from-edn)
  (let [builder (WorkerPool/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :binaryAuthorization))
      (.setBinaryAuthorization builder
                               (BinaryAuthorization/from-edn
                                 (get arg :binaryAuthorization))))
    (when (some? (get arg :client)) (.setClient builder (get arg :client)))
    (when (some? (get arg :clientVersion))
      (.setClientVersion builder (get arg :clientVersion)))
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
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (seq (get arg :instanceSplitStatuses))
      (.addAllInstanceSplitStatuses builder
                                    (mapv InstanceSplitStatus/from-edn
                                      (get arg :instanceSplitStatuses))))
    (when (seq (get arg :instanceSplits))
      (.addAllInstanceSplits builder
                             (mapv InstanceSplit/from-edn
                               (get arg :instanceSplits))))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :lastModifier))
      (.setLastModifier builder (get arg :lastModifier)))
    (when (some? (get arg :latestCreatedRevision))
      (.setLatestCreatedRevision builder (get arg :latestCreatedRevision)))
    (when (some? (get arg :latestReadyRevision))
      (.setLatestReadyRevision builder (get arg :latestReadyRevision)))
    (when (some? (get arg :launchStage))
      (.setLaunchStage builder (LaunchStage/valueOf (get arg :launchStage))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :observedGeneration))
      (.setObservedGeneration builder (long (get arg :observedGeneration))))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :scaling))
      (.setScaling builder (WorkerPoolScaling/from-edn (get arg :scaling))))
    (when (some? (get arg :template))
      (.setTemplate builder
                    (WorkerPoolRevisionTemplate/from-edn (get arg :template))))
    (when (some? (get arg :terminalCondition))
      (.setTerminalCondition builder
                             (Condition/from-edn (get arg :terminalCondition))))
    (when (some? (get arg :threatDetectionEnabled))
      (.setThreatDetectionEnabled builder (get arg :threatDetectionEnabled)))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^WorkerPool arg]
  (when arg
    (let [res (cond-> {:template (WorkerPoolRevisionTemplate/to-edn
                                   (.getTemplate arg))}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasBinaryAuthorization arg)
                  (assoc :binaryAuthorization
                    (BinaryAuthorization/to-edn (.getBinaryAuthorization arg)))
                (some->> (.getClient arg)
                         (not= ""))
                  (assoc :client (.getClient arg))
                (some->> (.getClientVersion arg)
                         (not= ""))
                  (assoc :clientVersion (.getClientVersion arg))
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
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.hasExpireTime arg) (assoc :expireTime
                                       (protobuf/Timestamp-to-edn
                                         (.getExpireTime arg)))
                (.getGeneration arg) (assoc :generation (.getGeneration arg))
                (seq (.getInstanceSplitStatusesList arg))
                  (assoc :instanceSplitStatuses
                    (mapv InstanceSplitStatus/to-edn
                      (.getInstanceSplitStatusesList arg)))
                (seq (.getInstanceSplitsList arg))
                  (assoc :instanceSplits
                    (mapv InstanceSplit/to-edn (.getInstanceSplitsList arg)))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (some->> (.getLastModifier arg)
                         (not= ""))
                  (assoc :lastModifier (.getLastModifier arg))
                (some->> (.getLatestCreatedRevision arg)
                         (not= ""))
                  (assoc :latestCreatedRevision (.getLatestCreatedRevision arg))
                (some->> (.getLatestReadyRevision arg)
                         (not= ""))
                  (assoc :latestReadyRevision (.getLatestReadyRevision arg))
                (.getLaunchStage arg) (assoc :launchStage
                                        (.name (.getLaunchStage arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getObservedGeneration arg) (assoc :observedGeneration
                                               (.getObservedGeneration arg))
                (.getReconciling arg) (assoc :reconciling (.getReconciling arg))
                (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                         (.getSatisfiesPzs arg))
                (.hasScaling arg)
                  (assoc :scaling (WorkerPoolScaling/to-edn (.getScaling arg)))
                (.hasTerminalCondition arg) (assoc :terminalCondition
                                              (Condition/to-edn
                                                (.getTerminalCondition arg)))
                (.getThreatDetectionEnabled arg) (assoc :threatDetectionEnabled
                                                   (.getThreatDetectionEnabled
                                                     arg))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.run.v2/WorkerPool res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "WorkerPool acts as a top-level container that manages a set of\nconfigurations and revision templates which implement a pull-based workload.\nWorkerPool exists to provide a singular abstraction which can be access\ncontrolled, reasoned about, and which encapsulates software lifecycle\ndecisions such as rollout policy and team resource ownership.\n\nProtobuf type `google.cloud.run.v2.WorkerPool`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/WorkerPool}
   [:annotations
    {:optional true,
     :doc
       "Optional. Unstructured key value map that may be set by external tools to\nstore and arbitrary metadata. They are not queryable and should be\npreserved when modifying objects.\n\nCloud Run API v2 does not support annotations with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected in new resources. All system\nannotations in v1 now have a corresponding field in v2 WorkerPool.\n\n<p>This field follows Kubernetes\nannotations' namespacing, limits, and rules.\n\n`map<string, string> annotations = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:binaryAuthorization
    {:optional true,
     :doc
       "Optional. Settings for the Binary Authorization feature.\n\n`.google.cloud.run.v2.BinaryAuthorization binary_authorization = 17 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.run.v2/BinaryAuthorization]
   [:client
    {:optional true,
     :doc "Arbitrary identifier for the API client.\n\n`string client = 13;`"}
    [:string {:min 1, :gen/max 1}]]
   [:clientVersion
    {:optional true,
     :doc
       "Arbitrary version identifier for the API client.\n\n`string client_version = 14;`"}
    [:string {:min 1, :gen/max 1}]]
   [:conditions
    {:optional true,
     :read-only true,
     :doc
       "Output only. The Conditions of all other associated sub-resources. They\ncontain additional diagnostics information in case the WorkerPool does not\nreach its Serving state. See comments in `reconciling` for additional\ninformation on reconciliation process in Cloud Run.\n\n`repeated .google.cloud.run.v2.Condition conditions = 32 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Condition]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The creation time.\n\n`.google.protobuf.Timestamp create_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:creator
    {:optional true,
     :read-only true,
     :doc
       "Output only. Email address of the authenticated creator.\n\n`string creator = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:deleteTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The deletion time. It is only populated as a response to a\nDelete request.\n\n`.google.protobuf.Timestamp delete_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:description
    {:optional true,
     :doc
       "User-provided description of the WorkerPool. This field currently has a\n512-character limit.\n\n`string description = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :doc
       "Optional. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n\n`string etag = 99 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. For a deleted resource, the time after which it will be\npermamently deleted.\n\n`.google.protobuf.Timestamp expire_time = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:generation
    {:optional true,
     :read-only true,
     :doc
       "Output only. A number that monotonically increases every time the user\nmodifies the desired state.\nPlease note that unlike v1, this is an int64 value. As with most Google\nAPIs, its JSON representation will be a `string` instead of an `integer`.\n\n`int64 generation = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i64]
   [:instanceSplitStatuses
    {:optional true,
     :read-only true,
     :doc
       "Output only. Detailed status information for corresponding instance splits.\nSee comments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run.\n\n`repeated .google.cloud.run.v2.InstanceSplitStatus instance_split_statuses = 27 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/InstanceSplitStatus]]
   [:instanceSplits
    {:optional true,
     :doc
       "Optional. Specifies how to distribute instances over a collection of\nRevisions belonging to the WorkerPool. If instance split is empty or not\nprovided, defaults to 100% instances assigned to the latest `Ready`\nRevision.\n\n`repeated .google.cloud.run.v2.InstanceSplit instance_splits = 26 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/InstanceSplit]]
   [:labels
    {:optional true,
     :doc
       "Optional. Unstructured key value map that can be used to organize and\ncategorize objects. User-provided labels are shared with Google's billing\nsystem, so they can be used to filter, or break down billing charges by\nteam, component, environment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n\nCloud Run API v2 does not support labels with  `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system labels in v1 now have a\ncorresponding field in v2 WorkerPool.\n\n`map<string, string> labels = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:lastModifier
    {:optional true,
     :read-only true,
     :doc
       "Output only. Email address of the last authenticated modifier.\n\n`string last_modifier = 12 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:latestCreatedRevision
    {:optional true,
     :read-only true,
     :doc
       "Output only. Name of the last created revision. See comments in\n`reconciling` for additional information on reconciliation process in Cloud\nRun.\n\n`string latest_created_revision = 34 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:latestReadyRevision
    {:optional true,
     :read-only true,
     :doc
       "Output only. Name of the latest revision that is serving workloads. See\ncomments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run.\n\n`string latest_ready_revision = 33 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:launchStage
    {:optional true,
     :doc
       "Optional. The launch stage as defined by [Google Cloud Platform\nLaunch Stages](https://cloud.google.com/terms/launch-stages).\nCloud Run supports `ALPHA`, `BETA`, and `GA`. If no value is specified, GA\nis assumed.\nSet the launch stage to a preview stage on input to allow use of preview\nfeatures in that stage. On read (or output), describes whether the\nresource uses preview features.\n\nFor example, if ALPHA is provided as input, but only BETA and GA-level\nfeatures are used, this field will be BETA on output.\n\n`.google.api.LaunchStage launch_stage = 16 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "LAUNCH_STAGE_UNSPECIFIED" "UNIMPLEMENTED" "PRELAUNCH"
     "EARLY_ACCESS" "ALPHA" "BETA" "GA" "DEPRECATED"]]
   [:name
    {:optional true,
     :doc
       "The fully qualified name of this WorkerPool. In CreateWorkerPoolRequest,\nthis field is ignored, and instead composed from\nCreateWorkerPoolRequest.parent and CreateWorkerPoolRequest.worker_id.\n\nFormat:\n`projects/{project}/locations/{location}/workerPools/{worker_id}`\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:observedGeneration
    {:optional true,
     :read-only true,
     :doc
       "Output only. The generation of this WorkerPool currently serving workloads.\nSee comments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run. Please note that unlike v1, this is an int64 value.\nAs with most Google APIs, its JSON representation will be a `string`\ninstead of an `integer`.\n\n`int64 observed_generation = 30 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i64]
   [:reconciling
    {:optional true,
     :read-only true,
     :doc
       "Output only. Returns true if the WorkerPool is currently being acted upon\nby the system to bring it into the desired state.\n\nWhen a new WorkerPool is created, or an existing one is updated, Cloud Run\nwill asynchronously perform all necessary steps to bring the WorkerPool to\nthe desired serving state. This process is called reconciliation. While\nreconciliation is in process, `observed_generation`,\n`latest_ready_revison`, `instance_split_statuses`, and `uri` will have\ntransient values that might mismatch the intended state: Once\nreconciliation is over (and this field is false), there are two possible\noutcomes: reconciliation succeeded and the serving state matches the\nWorkerPool, or there was an error, and reconciliation failed. This state\ncan be found in `terminal_condition.state`.\n\nIf reconciliation succeeded, the following fields will match:\n`instance_splits` and `instance_split_statuses`, `observed_generation` and\n`generation`, `latest_ready_revision` and `latest_created_revision`.\n\nIf reconciliation failed, `instance_split_statuses`, `observed_generation`,\nand `latest_ready_revision` will have the state of the last serving\nrevision, or empty for newly created WorkerPools. Additional information on\nthe failure can be found in `terminal_condition` and `conditions`.\n\n`bool reconciling = 98 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :doc
       "Output only. Reserved for future use.\n\n`bool satisfies_pzs = 38 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:scaling
    {:optional true,
     :doc
       "Optional. Specifies worker-pool-level scaling settings\n\n`.google.cloud.run.v2.WorkerPoolScaling scaling = 20 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.run.v2/WorkerPoolScaling]
   [:template
    {:doc
       "Required. The template used to create revisions for this WorkerPool.\n\n`.google.cloud.run.v2.WorkerPoolRevisionTemplate template = 18 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/WorkerPoolRevisionTemplate]
   [:terminalCondition
    {:optional true,
     :read-only true,
     :doc
       "Output only. The Condition of this WorkerPool, containing its readiness\nstatus, and detailed error information in case it did not reach a serving\nstate. See comments in `reconciling` for additional information on\nreconciliation process in Cloud Run.\n\n`.google.cloud.run.v2.Condition terminal_condition = 31 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.run.v2/Condition]
   [:threatDetectionEnabled
    {:optional true,
     :read-only true,
     :doc
       "Output only. Indicates whether Cloud Run Threat Detection monitoring is\nenabled for the parent project of this worker pool.\n\n`bool threat_detection_enabled = 28 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:uid
    {:optional true,
     :read-only true,
     :doc
       "Output only. Server assigned unique identifier for the trigger. The value\nis a UUID4 string and guaranteed to remain unchanged until the resource is\ndeleted.\n\n`string uid = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The last-modified time.\n\n`.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.run.v2.WorkerPool"
                          {:gcp.run.v2/WorkerPool schema})