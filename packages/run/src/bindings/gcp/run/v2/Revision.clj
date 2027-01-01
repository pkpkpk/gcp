;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Revision
  {:doc
     "<pre>\nA Revision is an immutable snapshot of code and configuration.  A Revision\nreferences a container image. Revisions are only created by updates to its\nparent Service.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Revision}"
   :file-git-sha "3608a7545e1fa9b1094ae19c3397e292e4d43982"
   :fqcn "com.google.cloud.run.v2.Revision"
   :gcp.dev/certification
     {:base-seed 1798637209787
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637209787 :standard 1798637209788 :stress 1798637209789}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:50.028450929Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.AmbientNetworking :as AmbientNetworking]
            [gcp.run.v2.Condition :as Condition]
            [gcp.run.v2.Container :as Container]
            [gcp.run.v2.ContainerStatus :as ContainerStatus]
            [gcp.run.v2.NodeSelector :as NodeSelector]
            [gcp.run.v2.RevisionScaling :as RevisionScaling]
            [gcp.run.v2.RevisionScalingStatus :as RevisionScalingStatus]
            [gcp.run.v2.SandboxConfiguration :as SandboxConfiguration]
            [gcp.run.v2.ServiceMesh :as ServiceMesh]
            [gcp.run.v2.Volume :as Volume]
            [gcp.run.v2.VpcAccess :as VpcAccess]
            [gcp.run.v2.WorkloadIdentityConfig :as WorkloadIdentityConfig])
  (:import [com.google.api LaunchStage]
           [com.google.cloud.run.v2 EncryptionKeyRevocationAction
            ExecutionEnvironment Revision Revision$Builder]
           [com.google.protobuf Duration Timestamp]))

(declare from-edn to-edn)

(defn ^Revision from-edn
  [arg]
  (global/strict! :gcp.run.v2/Revision arg :from-edn)
  (let [builder (Revision/newBuilder)]
    (when (some? (get arg :ambientNetworking))
      (.setAmbientNetworking builder
                             (AmbientNetworking/from-edn
                               (get arg :ambientNetworking))))
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :client)) (.setClient builder (get arg :client)))
    (when (some? (get arg :clientVersion))
      (.setClientVersion builder (get arg :clientVersion)))
    (when (seq (get arg :conditions))
      (.addAllConditions builder
                         (mapv Condition/from-edn (get arg :conditions))))
    (when (seq (get arg :containerStatuses))
      (.addAllContainerStatuses builder
                                (mapv ContainerStatus/from-edn
                                  (get arg :containerStatuses))))
    (when (seq (get arg :containers))
      (.addAllContainers builder
                         (mapv Container/from-edn (get arg :containers))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :creator)) (.setCreator builder (get arg :creator)))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :encryptionKey))
      (.setEncryptionKey builder (get arg :encryptionKey)))
    (when (some? (get arg :encryptionKeyRevocationAction))
      (.setEncryptionKeyRevocationAction
        builder
        (EncryptionKeyRevocationAction/valueOf
          (get arg :encryptionKeyRevocationAction))))
    (when (some? (get arg :encryptionKeyShutdownDuration))
      (.setEncryptionKeyShutdownDuration
        builder
        (protobuf/Duration-from-edn (get arg :encryptionKeyShutdownDuration))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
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
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :launchStage))
      (.setLaunchStage builder (LaunchStage/valueOf (get arg :launchStage))))
    (when (some? (get arg :logUri)) (.setLogUri builder (get arg :logUri)))
    (when (some? (get arg :maxInstanceRequestConcurrency))
      (.setMaxInstanceRequestConcurrency
        builder
        (int (get arg :maxInstanceRequestConcurrency))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :nodeSelector))
      (.setNodeSelector builder
                        (NodeSelector/from-edn (get arg :nodeSelector))))
    (when (some? (get arg :observedGeneration))
      (.setObservedGeneration builder (long (get arg :observedGeneration))))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :sandboxes))
      (.setSandboxes builder
                     (SandboxConfiguration/from-edn (get arg :sandboxes))))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :scaling))
      (.setScaling builder (RevisionScaling/from-edn (get arg :scaling))))
    (when (some? (get arg :scalingStatus))
      (.setScalingStatus builder
                         (RevisionScalingStatus/from-edn (get arg
                                                              :scalingStatus))))
    (when (some? (get arg :service)) (.setService builder (get arg :service)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (when (some? (get arg :serviceMesh))
      (.setServiceMesh builder (ServiceMesh/from-edn (get arg :serviceMesh))))
    (when (some? (get arg :sessionAffinity))
      (.setSessionAffinity builder (get arg :sessionAffinity)))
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
  [^Revision arg]
  (when arg
    (let [res
            (cond-> {}
              (.hasAmbientNetworking arg) (assoc :ambientNetworking
                                            (AmbientNetworking/to-edn
                                              (.getAmbientNetworking arg)))
              (seq (.getAnnotationsMap arg)) (assoc :annotations
                                               (global/keywordize-keys
                                                 (.getAnnotationsMap arg)))
              (some->> (.getClient arg)
                       (not= ""))
                (assoc :client (.getClient arg))
              (some->> (.getClientVersion arg)
                       (not= ""))
                (assoc :clientVersion (.getClientVersion arg))
              (seq (.getConditionsList arg)) (assoc :conditions
                                               (mapv Condition/to-edn
                                                 (.getConditionsList arg)))
              (seq (.getContainerStatusesList arg))
                (assoc :containerStatuses
                  (mapv ContainerStatus/to-edn (.getContainerStatusesList arg)))
              (seq (.getContainersList arg)) (assoc :containers
                                               (mapv Container/to-edn
                                                 (.getContainersList arg)))
              (.hasCreateTime arg) (assoc :createTime
                                     (protobuf/Timestamp-to-edn (.getCreateTime
                                                                  arg)))
              (some->> (.getCreator arg)
                       (not= ""))
                (assoc :creator (.getCreator arg))
              (.hasDeleteTime arg) (assoc :deleteTime
                                     (protobuf/Timestamp-to-edn (.getDeleteTime
                                                                  arg)))
              (some->> (.getEncryptionKey arg)
                       (not= ""))
                (assoc :encryptionKey (.getEncryptionKey arg))
              (.getEncryptionKeyRevocationAction arg)
                (assoc :encryptionKeyRevocationAction
                  (.name (.getEncryptionKeyRevocationAction arg)))
              (.hasEncryptionKeyShutdownDuration arg)
                (assoc :encryptionKeyShutdownDuration
                  (protobuf/Duration-to-edn (.getEncryptionKeyShutdownDuration
                                              arg)))
              (some->> (.getEtag arg)
                       (not= ""))
                (assoc :etag (.getEtag arg))
              (.getExecutionEnvironment arg) (assoc :executionEnvironment
                                               (.name (.getExecutionEnvironment
                                                        arg)))
              (.hasExpireTime arg) (assoc :expireTime
                                     (protobuf/Timestamp-to-edn (.getExpireTime
                                                                  arg)))
              (.getGeneration arg) (assoc :generation (.getGeneration arg))
              (.hasGpuZonalRedundancyDisabled arg)
                (assoc :gpuZonalRedundancyDisabled
                  (.getGpuZonalRedundancyDisabled arg))
              (seq (.getLabelsMap arg))
                (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
              (.getLaunchStage arg) (assoc :launchStage
                                      (.name (.getLaunchStage arg)))
              (some->> (.getLogUri arg)
                       (not= ""))
                (assoc :logUri (.getLogUri arg))
              (.getMaxInstanceRequestConcurrency arg)
                (assoc :maxInstanceRequestConcurrency
                  (.getMaxInstanceRequestConcurrency arg))
              (some->> (.getName arg)
                       (not= ""))
                (assoc :name (.getName arg))
              (.hasNodeSelector arg) (assoc :nodeSelector
                                       (NodeSelector/to-edn (.getNodeSelector
                                                              arg)))
              (.getObservedGeneration arg) (assoc :observedGeneration
                                             (.getObservedGeneration arg))
              (.getReconciling arg) (assoc :reconciling (.getReconciling arg))
              (.hasSandboxes arg) (assoc :sandboxes
                                    (SandboxConfiguration/to-edn (.getSandboxes
                                                                   arg)))
              (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                       (.getSatisfiesPzs arg))
              (.hasScaling arg) (assoc :scaling
                                  (RevisionScaling/to-edn (.getScaling arg)))
              (.hasScalingStatus arg) (assoc :scalingStatus
                                        (RevisionScalingStatus/to-edn
                                          (.getScalingStatus arg)))
              (some->> (.getService arg)
                       (not= ""))
                (assoc :service (.getService arg))
              (some->> (.getServiceAccount arg)
                       (not= ""))
                (assoc :serviceAccount (.getServiceAccount arg))
              (.hasServiceMesh arg)
                (assoc :serviceMesh (ServiceMesh/to-edn (.getServiceMesh arg)))
              (.getSessionAffinity arg) (assoc :sessionAffinity
                                          (.getSessionAffinity arg))
              (.hasTimeout arg) (assoc :timeout
                                  (protobuf/Duration-to-edn (.getTimeout arg)))
              (some->> (.getUid arg)
                       (not= ""))
                (assoc :uid (.getUid arg))
              (.hasUpdateTime arg) (assoc :updateTime
                                     (protobuf/Timestamp-to-edn (.getUpdateTime
                                                                  arg)))
              (seq (.getVolumesList arg))
                (assoc :volumes (mapv Volume/to-edn (.getVolumesList arg)))
              (.hasVpcAccess arg) (assoc :vpcAccess
                                    (VpcAccess/to-edn (.getVpcAccess arg)))
              (.hasWorkloadIdentityConfig arg) (assoc :workloadIdentityConfig
                                                 (WorkloadIdentityConfig/to-edn
                                                   (.getWorkloadIdentityConfig
                                                     arg))))]
      (global/strict! :gcp.run.v2/Revision res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA Revision is an immutable snapshot of code and configuration.  A Revision\nreferences a container image. Revisions are only created by updates to its\nparent Service.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Revision}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Revision}
   [:ambientNetworking
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The ambient networking configuration for this revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.AmbientNetworking ambient_networking = 59 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The ambientNetworking."}
    :gcp.run.v2/AmbientNetworking]
   [:annotations
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Unstructured key value map that may\nbe set by external tools to store and arbitrary metadata.\nThey are not queryable and should be preserved\nwhen modifying objects.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:client
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Arbitrary identifier for the API client.\n</pre>\n\n<code>string client = 53 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The client."}
    [:string {:min 1, :gen/max 1}]]
   [:clientVersion
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Arbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 54 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The clientVersion."}
    [:string {:min 1, :gen/max 1}]]
   [:conditions
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Condition of this Revision, containing its readiness\nstatus, and detailed error information in case it did not reach a serving\nstate.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Condition conditions = 31 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Condition]]
   [:containerStatuses
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Status information for each of the specified containers. The\nstatus includes the resolved digest for specified images.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.ContainerStatus container_statuses = 35 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/ContainerStatus]]
   [:containers
    {:optional true,
     :getter-doc
       "<pre>\nHolds the list which define the units of execution for this\nRevision.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 17;</code>",
     :setter-doc
       "<pre>\nHolds the list which define the units of execution for this\nRevision.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 17;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Container]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The creation time.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:creator
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Email address of the authenticated creator.\n</pre>\n\n<code>string creator = 49 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The creator."}
    [:string {:min 1, :gen/max 1}]]
   [:deleteTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For a deleted resource, the deletion time. It is only\npopulated as a response to a Delete request.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The deleteTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:encryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 21 [(.google.api.resource_reference) = { ... }</code>\n\n@return The encryptionKey.",
     :setter-doc
       "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 21 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The encryptionKey to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:encryptionKeyRevocationAction
    {:optional true,
     :getter-doc
       "<pre>\nThe action to take if the encryption key is revoked.\n</pre>\n\n<code>.google.cloud.run.v2.EncryptionKeyRevocationAction encryption_key_revocation_action = 23;\n</code>\n\n@return The encryptionKeyRevocationAction.",
     :setter-doc
       "<pre>\nThe action to take if the encryption key is revoked.\n</pre>\n\n<code>\n.google.cloud.run.v2.EncryptionKeyRevocationAction encryption_key_revocation_action = 23;\n</code>\n\n@param value The encryptionKeyRevocationAction to set.\n@return This builder for chaining."}
    [:enum {:closed true} "ENCRYPTION_KEY_REVOCATION_ACTION_UNSPECIFIED"
     "PREVENT_NEW" "SHUTDOWN"]]
   [:encryptionKeyShutdownDuration
    {:optional true,
     :getter-doc
       "<pre>\nIf encryption_key_revocation_action is SHUTDOWN, the duration before\nshutting down all instances. The minimum increment is 1 hour.\n</pre>\n\n<code>.google.protobuf.Duration encryption_key_shutdown_duration = 24;</code>\n\n@return The encryptionKeyShutdownDuration.",
     :setter-doc
       "<pre>\nIf encryption_key_revocation_action is SHUTDOWN, the duration before\nshutting down all instances. The minimum increment is 1 hour.\n</pre>\n\n<code>.google.protobuf.Duration encryption_key_shutdown_duration = 24;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:etag
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 99 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The etag."}
    [:string {:min 1, :gen/max 1}]]
   [:executionEnvironment
    {:optional true,
     :getter-doc
       "<pre>\nThe execution environment being used to host this Revision.\n</pre>\n\n<code>.google.cloud.run.v2.ExecutionEnvironment execution_environment = 20;</code>\n\n@return The executionEnvironment.",
     :setter-doc
       "<pre>\nThe execution environment being used to host this Revision.\n</pre>\n\n<code>.google.cloud.run.v2.ExecutionEnvironment execution_environment = 20;</code>\n\n@param value The executionEnvironment to set.\n@return This builder for chaining."}
    [:enum {:closed true} "EXECUTION_ENVIRONMENT_UNSPECIFIED"
     "EXECUTION_ENVIRONMENT_GEN1" "EXECUTION_ENVIRONMENT_GEN2"]]
   [:expireTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For a deleted resource, the time after which it will be\npermamently deleted. It is only populated as a response to a Delete\nrequest.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The expireTime."}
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
       "<pre>\nOptional. Output only. True if GPU zonal redundancy is disabled on this\nrevision.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 48 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The gpuZonalRedundancyDisabled."}
    :boolean]
   [:labels
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Unstructured key value map that can be used to organize and\ncategorize objects. User-provided labels are shared with Google's billing\nsystem, so they can be used to filter, or break down billing charges by\nteam, component, environment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:launchStage
    {:optional true,
     :getter-doc
       "<pre>\nThe least stable launch stage needed to create this resource, as defined by\n[Google Cloud Platform Launch\nStages](https://cloud.google.com/terms/launch-stages). Cloud Run supports\n`ALPHA`, `BETA`, and `GA`.\n\nNote that this value might not be what was used\nas input. For example, if ALPHA was provided as input in the parent\nresource, but only BETA and GA-level features are used, this field will be\nBETA.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 10;</code>\n\n@return The launchStage.",
     :setter-doc
       "<pre>\nThe least stable launch stage needed to create this resource, as defined by\n[Google Cloud Platform Launch\nStages](https://cloud.google.com/terms/launch-stages). Cloud Run supports\n`ALPHA`, `BETA`, and `GA`.\n\nNote that this value might not be what was used\nas input. For example, if ALPHA was provided as input in the parent\nresource, but only BETA and GA-level features are used, this field will be\nBETA.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 10;</code>\n\n@param value The launchStage to set.\n@return This builder for chaining."}
    [:enum {:closed true} "LAUNCH_STAGE_UNSPECIFIED" "UNIMPLEMENTED" "PRELAUNCH"
     "EARLY_ACCESS" "ALPHA" "BETA" "GA" "DEPRECATED"]]
   [:logUri
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Google Console URI to obtain logs for the Revision.\n</pre>\n\n<code>string log_uri = 33 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The logUri."}
    [:string {:min 1, :gen/max 1}]]
   [:maxInstanceRequestConcurrency
    {:optional true,
     :getter-doc
       "<pre>\nSets the maximum number of requests that each serving instance can receive.\n</pre>\n\n<code>int32 max_instance_request_concurrency = 34;</code>\n\n@return The maxInstanceRequestConcurrency.",
     :setter-doc
       "<pre>\nSets the maximum number of requests that each serving instance can receive.\n</pre>\n\n<code>int32 max_instance_request_concurrency = 34;</code>\n\n@param value The maxInstanceRequestConcurrency to set.\n@return This builder for chaining."}
    :i32]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The unique name of this Revision.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The name."}
    [:string {:min 1, :gen/max 1}]]
   [:nodeSelector
    {:optional true,
     :getter-doc
       "<pre>\nThe node selector for the revision.\n</pre>\n\n<code>.google.cloud.run.v2.NodeSelector node_selector = 40;</code>\n\n@return The nodeSelector.",
     :setter-doc
       "<pre>\nThe node selector for the revision.\n</pre>\n\n<code>.google.cloud.run.v2.NodeSelector node_selector = 40;</code>"}
    :gcp.run.v2/NodeSelector]
   [:observedGeneration
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The generation of this Revision currently serving traffic. See\ncomments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run.\n</pre>\n\n<code>int64 observed_generation = 32 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The observedGeneration."}
    :i64]
   [:reconciling
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Indicates whether the resource's reconciliation is still in\nprogress. See comments in `Service.reconciling` for additional information\non reconciliation process in Cloud Run.\n</pre>\n\n<code>bool reconciling = 30 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The reconciling."}
    :boolean]
   [:sandboxes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Configuration for sandboxes.\n</pre>\n\n<code>\n.google.cloud.run.v2.SandboxConfiguration sandboxes = 56 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The sandboxes."}
    :gcp.run.v2/SandboxConfiguration]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Reserved for future use.\n</pre>\n\n<code>bool satisfies_pzs = 37 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The satisfiesPzs."}
    :boolean]
   [:scaling
    {:optional true,
     :getter-doc
       "<pre>\nScaling settings for this revision.\n</pre>\n\n<code>.google.cloud.run.v2.RevisionScaling scaling = 12;</code>\n\n@return The scaling.",
     :setter-doc
       "<pre>\nScaling settings for this revision.\n</pre>\n\n<code>.google.cloud.run.v2.RevisionScaling scaling = 12;</code>"}
    :gcp.run.v2/RevisionScaling]
   [:scalingStatus
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The current effective scaling settings for the revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.RevisionScalingStatus scaling_status = 39 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The scalingStatus."}
    :gcp.run.v2/RevisionScalingStatus]
   [:service
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The name of the parent service.\n</pre>\n\n<code>\nstring service = 11 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The service."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "<pre>\nEmail address of the IAM service account associated with the revision of\nthe service. The service account represents the identity of the running\nrevision, and determines what permissions the revision has.\n</pre>\n\n<code>string service_account = 16;</code>\n\n@return The serviceAccount.",
     :setter-doc
       "<pre>\nEmail address of the IAM service account associated with the revision of\nthe service. The service account represents the identity of the running\nrevision, and determines what permissions the revision has.\n</pre>\n\n<code>string service_account = 16;</code>\n\n@param value The serviceAccount to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceMesh
    {:optional true,
     :getter-doc
       "<pre>\nEnables service mesh connectivity.\n</pre>\n\n<code>.google.cloud.run.v2.ServiceMesh service_mesh = 22;</code>\n\n@return The serviceMesh.",
     :setter-doc
       "<pre>\nEnables service mesh connectivity.\n</pre>\n\n<code>.google.cloud.run.v2.ServiceMesh service_mesh = 22;</code>"}
    :gcp.run.v2/ServiceMesh]
   [:sessionAffinity
    {:optional true,
     :getter-doc
       "<pre>\nEnable session affinity.\n</pre>\n\n<code>bool session_affinity = 38;</code>\n\n@return The sessionAffinity.",
     :setter-doc
       "<pre>\nEnable session affinity.\n</pre>\n\n<code>bool session_affinity = 38;</code>\n\n@param value The sessionAffinity to set.\n@return This builder for chaining."}
    :boolean]
   [:timeout
    {:optional true,
     :getter-doc
       "<pre>\nMax allowed time for an instance to respond to a request.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 15;</code>\n\n@return The timeout.",
     :setter-doc
       "<pre>\nMax allowed time for an instance to respond to a request.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 15;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:uid
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Server assigned unique identifier for the Revision. The value\nis a UUID4 string and guaranteed to remain unchanged until the resource is\ndeleted.\n</pre>\n\n<code>string uid = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The uid."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The last-modified time.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:volumes
    {:optional true,
     :getter-doc
       "<pre>\nA list of Volumes to make available to containers.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Volume volumes = 18;</code>",
     :setter-doc
       "<pre>\nA list of Volumes to make available to containers.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Volume volumes = 18;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Volume]]
   [:vpcAccess
    {:optional true,
     :getter-doc
       "<pre>\nVPC Access configuration for this Revision. For more information, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>.google.cloud.run.v2.VpcAccess vpc_access = 13;</code>\n\n@return The vpcAccess.",
     :setter-doc
       "<pre>\nVPC Access configuration for this Revision. For more information, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>.google.cloud.run.v2.VpcAccess vpc_access = 13;</code>"}
    :gcp.run.v2/VpcAccess]
   [:workloadIdentityConfig
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The Revision's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 52 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The workloadIdentityConfig.",
     :setter-doc
       "<pre>\nOptional. The Revision's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 52 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/WorkloadIdentityConfig]])

(global/include-registry! "gcp.run.v2.Revision" {:gcp.run.v2/Revision schema})