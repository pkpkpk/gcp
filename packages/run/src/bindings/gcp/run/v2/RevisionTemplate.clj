;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.RevisionTemplate
  {:doc
     "<pre>\nRevisionTemplate describes the data a revision should have when created from\na template.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RevisionTemplate}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.RevisionTemplate"
   :gcp.dev/certification
     {:base-seed 1798637207669
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207669 :standard 1798637207670 :stress 1798637207671}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.887462769Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.AmbientNetworking :as AmbientNetworking]
            [gcp.run.v2.Container :as Container]
            [gcp.run.v2.NodeSelector :as NodeSelector]
            [gcp.run.v2.RevisionScaling :as RevisionScaling]
            [gcp.run.v2.SandboxConfiguration :as SandboxConfiguration]
            [gcp.run.v2.ServiceMesh :as ServiceMesh]
            [gcp.run.v2.Volume :as Volume]
            [gcp.run.v2.VpcAccess :as VpcAccess]
            [gcp.run.v2.WorkloadIdentityConfig :as WorkloadIdentityConfig])
  (:import [com.google.cloud.run.v2 EncryptionKeyRevocationAction
            ExecutionEnvironment RevisionTemplate RevisionTemplate$Builder]
           [com.google.protobuf Duration]))

(declare from-edn to-edn)

(defn ^RevisionTemplate from-edn
  [arg]
  (global/strict! :gcp.run.v2/RevisionTemplate arg :from-edn)
  (let [builder (RevisionTemplate/newBuilder)]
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
    (when (seq (get arg :containers))
      (.addAllContainers builder
                         (mapv Container/from-edn (get arg :containers))))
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
    (when (some? (get arg :executionEnvironment))
      (.setExecutionEnvironment builder
                                (ExecutionEnvironment/valueOf
                                  (get arg :executionEnvironment))))
    (when (some? (get arg :gpuZonalRedundancyDisabled))
      (.setGpuZonalRedundancyDisabled builder
                                      (get arg :gpuZonalRedundancyDisabled)))
    (when (some? (get arg :healthCheckDisabled))
      (.setHealthCheckDisabled builder (get arg :healthCheckDisabled)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :maxInstanceRequestConcurrency))
      (.setMaxInstanceRequestConcurrency
        builder
        (int (get arg :maxInstanceRequestConcurrency))))
    (when (some? (get arg :nodeSelector))
      (.setNodeSelector builder
                        (NodeSelector/from-edn (get arg :nodeSelector))))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (when (some? (get arg :sandboxes))
      (.setSandboxes builder
                     (SandboxConfiguration/from-edn (get arg :sandboxes))))
    (when (some? (get arg :scaling))
      (.setScaling builder (RevisionScaling/from-edn (get arg :scaling))))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (when (some? (get arg :serviceMesh))
      (.setServiceMesh builder (ServiceMesh/from-edn (get arg :serviceMesh))))
    (when (some? (get arg :sessionAffinity))
      (.setSessionAffinity builder (get arg :sessionAffinity)))
    (when (some? (get arg :timeout))
      (.setTimeout builder (protobuf/Duration-from-edn (get arg :timeout))))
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
  [^RevisionTemplate arg]
  (when arg
    (let [res (cond-> {}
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
                (seq (.getContainersList arg)) (assoc :containers
                                                 (mapv Container/to-edn
                                                   (.getContainersList arg)))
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
                (.getExecutionEnvironment arg)
                  (assoc :executionEnvironment
                    (.name (.getExecutionEnvironment arg)))
                (.hasGpuZonalRedundancyDisabled arg)
                  (assoc :gpuZonalRedundancyDisabled
                    (.getGpuZonalRedundancyDisabled arg))
                (.getHealthCheckDisabled arg) (assoc :healthCheckDisabled
                                                (.getHealthCheckDisabled arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (.getMaxInstanceRequestConcurrency arg)
                  (assoc :maxInstanceRequestConcurrency
                    (.getMaxInstanceRequestConcurrency arg))
                (.hasNodeSelector arg) (assoc :nodeSelector
                                         (NodeSelector/to-edn (.getNodeSelector
                                                                arg)))
                (some->> (.getRevision arg)
                         (not= ""))
                  (assoc :revision (.getRevision arg))
                (.hasSandboxes arg) (assoc :sandboxes
                                      (SandboxConfiguration/to-edn
                                        (.getSandboxes arg)))
                (.hasScaling arg) (assoc :scaling
                                    (RevisionScaling/to-edn (.getScaling arg)))
                (some->> (.getServiceAccount arg)
                         (not= ""))
                  (assoc :serviceAccount (.getServiceAccount arg))
                (.hasServiceMesh arg) (assoc :serviceMesh
                                        (ServiceMesh/to-edn (.getServiceMesh
                                                              arg)))
                (.getSessionAffinity arg) (assoc :sessionAffinity
                                            (.getSessionAffinity arg))
                (.hasTimeout arg)
                  (assoc :timeout (protobuf/Duration-to-edn (.getTimeout arg)))
                (seq (.getVolumesList arg))
                  (assoc :volumes (mapv Volume/to-edn (.getVolumesList arg)))
                (.hasVpcAccess arg) (assoc :vpcAccess
                                      (VpcAccess/to-edn (.getVpcAccess arg)))
                (.hasWorkloadIdentityConfig arg)
                  (assoc :workloadIdentityConfig
                    (WorkloadIdentityConfig/to-edn (.getWorkloadIdentityConfig
                                                     arg))))]
      (global/strict! :gcp.run.v2/RevisionTemplate res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRevisionTemplate describes the data a revision should have when created from\na template.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RevisionTemplate}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/RevisionTemplate}
   [:ambientNetworking
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The ambient networking configuration for this revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.AmbientNetworking ambient_networking = 33 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The ambientNetworking.",
     :setter-doc
       "<pre>\nOptional. The ambient networking configuration for this revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.AmbientNetworking ambient_networking = 33 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/AmbientNetworking]
   [:annotations
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Unstructured key value map that may be set by external tools to\nstore and arbitrary metadata. They are not queryable and should be\npreserved when modifying objects.\n\n&lt;p&gt;Cloud Run API v2 does not support annotations with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system annotations in v1 now\nhave a corresponding field in v2 RevisionTemplate.\n\n&lt;p&gt;This field follows Kubernetes annotations' namespacing, limits, and\nrules.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Unstructured key value map that may be set by external tools to\nstore and arbitrary metadata. They are not queryable and should be\npreserved when modifying objects.\n\n&lt;p&gt;Cloud Run API v2 does not support annotations with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system annotations in v1 now\nhave a corresponding field in v2 RevisionTemplate.\n\n&lt;p&gt;This field follows Kubernetes annotations' namespacing, limits, and\nrules.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:client
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Arbitrary identifier for the API client.\n</pre>\n\n<code>string client = 28 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The client.",
     :setter-doc
       "<pre>\nOptional. Arbitrary identifier for the API client.\n</pre>\n\n<code>string client = 28 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The client to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:clientVersion
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Arbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 29 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The clientVersion.",
     :setter-doc
       "<pre>\nOptional. Arbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 29 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The clientVersion to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:containers
    {:optional true,
     :getter-doc
       "<pre>\nHolds the list which define the units of execution for this\nRevision.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 10;</code>",
     :setter-doc
       "<pre>\nHolds the list which define the units of execution for this\nRevision.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 10;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Container]]
   [:encryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 14 [(.google.api.resource_reference) = { ... }</code>\n\n@return The encryptionKey.",
     :setter-doc
       "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 14 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The encryptionKey to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:encryptionKeyRevocationAction
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The action to take if the encryption key is revoked.\n</pre>\n\n<code>\n.google.cloud.run.v2.EncryptionKeyRevocationAction encryption_key_revocation_action = 17 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The encryptionKeyRevocationAction.",
     :setter-doc
       "<pre>\nOptional. The action to take if the encryption key is revoked.\n</pre>\n\n<code>\n.google.cloud.run.v2.EncryptionKeyRevocationAction encryption_key_revocation_action = 17 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The encryptionKeyRevocationAction to set.\n@return This builder for chaining."}
    [:enum {:closed true} "ENCRYPTION_KEY_REVOCATION_ACTION_UNSPECIFIED"
     "PREVENT_NEW" "SHUTDOWN"]]
   [:encryptionKeyShutdownDuration
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If encryption_key_revocation_action is SHUTDOWN, the duration\nbefore shutting down all instances. The minimum increment is 1 hour.\n</pre>\n\n<code>\n.google.protobuf.Duration encryption_key_shutdown_duration = 18 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The encryptionKeyShutdownDuration.",
     :setter-doc
       "<pre>\nOptional. If encryption_key_revocation_action is SHUTDOWN, the duration\nbefore shutting down all instances. The minimum increment is 1 hour.\n</pre>\n\n<code>\n.google.protobuf.Duration encryption_key_shutdown_duration = 18 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:executionEnvironment
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The sandbox environment to host this Revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.ExecutionEnvironment execution_environment = 13 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The executionEnvironment.",
     :setter-doc
       "<pre>\nOptional. The sandbox environment to host this Revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.ExecutionEnvironment execution_environment = 13 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The executionEnvironment to set.\n@return This builder for chaining."}
    [:enum {:closed true} "EXECUTION_ENVIRONMENT_UNSPECIFIED"
     "EXECUTION_ENVIRONMENT_GEN1" "EXECUTION_ENVIRONMENT_GEN2"]]
   [:gpuZonalRedundancyDisabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. True if GPU zonal redundancy is disabled on this revision.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 24 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The gpuZonalRedundancyDisabled.",
     :setter-doc
       "<pre>\nOptional. True if GPU zonal redundancy is disabled on this revision.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 24 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The gpuZonalRedundancyDisabled to set.\n@return This builder for chaining."}
    :boolean]
   [:healthCheckDisabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Disables health checking containers during deployment.\n</pre>\n\n<code>bool health_check_disabled = 20 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The healthCheckDisabled.",
     :setter-doc
       "<pre>\nOptional. Disables health checking containers during deployment.\n</pre>\n\n<code>bool health_check_disabled = 20 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The healthCheckDisabled to set.\n@return This builder for chaining."}
    :boolean]
   [:labels
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Unstructured key value map that can be used to organize and\ncategorize objects. User-provided labels are shared with Google's billing\nsystem, so they can be used to filter, or break down billing charges by\nteam, component, environment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n\n&lt;p&gt;Cloud Run API v2 does not support labels with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system labels in v1 now have a\ncorresponding field in v2 RevisionTemplate.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 2 [(.google.api.field_behavior) = OPTIONAL];</code>",
     :setter-doc
       "<pre>\nOptional. Unstructured key value map that can be used to organize and\ncategorize objects. User-provided labels are shared with Google's billing\nsystem, so they can be used to filter, or break down billing charges by\nteam, component, environment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n\n&lt;p&gt;Cloud Run API v2 does not support labels with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system labels in v1 now have a\ncorresponding field in v2 RevisionTemplate.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 2 [(.google.api.field_behavior) = OPTIONAL];</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:maxInstanceRequestConcurrency
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Sets the maximum number of requests that each serving instance\ncan receive. If not specified or 0, concurrency defaults to 80 when\nrequested `CPU &gt;= 1` and defaults to 1 when requested `CPU &lt; 1`.\n</pre>\n\n<code>int32 max_instance_request_concurrency = 15 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The maxInstanceRequestConcurrency.",
     :setter-doc
       "<pre>\nOptional. Sets the maximum number of requests that each serving instance\ncan receive. If not specified or 0, concurrency defaults to 80 when\nrequested `CPU &gt;= 1` and defaults to 1 when requested `CPU &lt; 1`.\n</pre>\n\n<code>int32 max_instance_request_concurrency = 15 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The maxInstanceRequestConcurrency to set.\n@return This builder for chaining."}
    :i32]
   [:nodeSelector
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The node selector for the revision template.\n</pre>\n\n<code>\n.google.cloud.run.v2.NodeSelector node_selector = 21 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The nodeSelector.",
     :setter-doc
       "<pre>\nOptional. The node selector for the revision template.\n</pre>\n\n<code>\n.google.cloud.run.v2.NodeSelector node_selector = 21 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/NodeSelector]
   [:revision
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The unique name for the revision. If this field is omitted, it\nwill be automatically generated based on the Service name.\n</pre>\n\n<code>\nstring revision = 1 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The revision.",
     :setter-doc
       "<pre>\nOptional. The unique name for the revision. If this field is omitted, it\nwill be automatically generated based on the Service name.\n</pre>\n\n<code>\nstring revision = 1 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The revision to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxes
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Configuration for sandboxes.\n</pre>\n\n<code>\n.google.cloud.run.v2.SandboxConfiguration sandboxes = 31 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The sandboxes.",
     :setter-doc
       "<pre>\nOptional. Configuration for sandboxes.\n</pre>\n\n<code>\n.google.cloud.run.v2.SandboxConfiguration sandboxes = 31 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/SandboxConfiguration]
   [:scaling
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Scaling settings for this Revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.RevisionScaling scaling = 4 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The scaling.",
     :setter-doc
       "<pre>\nOptional. Scaling settings for this Revision.\n</pre>\n\n<code>\n.google.cloud.run.v2.RevisionScaling scaling = 4 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/RevisionScaling]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Email address of the IAM service account associated with the\nrevision of the service. The service account represents the identity of the\nrunning revision, and determines what permissions the revision has. If not\nprovided, the revision will use the project's default service account.\n</pre>\n\n<code>string service_account = 9 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The serviceAccount.",
     :setter-doc
       "<pre>\nOptional. Email address of the IAM service account associated with the\nrevision of the service. The service account represents the identity of the\nrunning revision, and determines what permissions the revision has. If not\nprovided, the revision will use the project's default service account.\n</pre>\n\n<code>string service_account = 9 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The serviceAccount to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceMesh
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Enables service mesh connectivity.\n</pre>\n\n<code>\n.google.cloud.run.v2.ServiceMesh service_mesh = 16 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The serviceMesh.",
     :setter-doc
       "<pre>\nOptional. Enables service mesh connectivity.\n</pre>\n\n<code>\n.google.cloud.run.v2.ServiceMesh service_mesh = 16 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/ServiceMesh]
   [:sessionAffinity
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Enable session affinity.\n</pre>\n\n<code>bool session_affinity = 19 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The sessionAffinity.",
     :setter-doc
       "<pre>\nOptional. Enable session affinity.\n</pre>\n\n<code>bool session_affinity = 19 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The sessionAffinity to set.\n@return This builder for chaining."}
    :boolean]
   [:timeout
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Max allowed time for an instance to respond to a request.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The timeout.",
     :setter-doc
       "<pre>\nOptional. Max allowed time for an instance to respond to a request.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 8 [(.google.api.field_behavior) = OPTIONAL];</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:volumes
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A list of Volumes to make available to containers.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Volume volumes = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. A list of Volumes to make available to containers.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Volume volumes = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Volume]]
   [:vpcAccess
    {:optional true,
     :getter-doc
       "<pre>\nOptional. VPC Access configuration to use for this Revision. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>.google.cloud.run.v2.VpcAccess vpc_access = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The vpcAccess.",
     :setter-doc
       "<pre>\nOptional. VPC Access configuration to use for this Revision. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>\n.google.cloud.run.v2.VpcAccess vpc_access = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/VpcAccess]
   [:workloadIdentityConfig
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The Revision's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 27 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The workloadIdentityConfig.",
     :setter-doc
       "<pre>\nOptional. The Revision's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 27 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/WorkloadIdentityConfig]])

(global/include-registry! "gcp.run.v2.RevisionTemplate"
                          {:gcp.run.v2/RevisionTemplate schema})