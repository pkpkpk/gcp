;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Instance
  {:doc
     "<pre>\nA Cloud Run Instance represents a single group of containers running in a\nregion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Instance}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Instance"
   :gcp.dev/certification
     {:base-seed 1798637212098
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637212098 :standard 1798637212099 :stress 1798637212100}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:52.376086477Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.BinaryAuthorization :as BinaryAuthorization]
            [gcp.run.v2.Condition :as Condition]
            [gcp.run.v2.Container :as Container]
            [gcp.run.v2.ContainerStatus :as ContainerStatus]
            [gcp.run.v2.NodeSelector :as NodeSelector]
            [gcp.run.v2.SandboxConfiguration :as SandboxConfiguration]
            [gcp.run.v2.Volume :as Volume]
            [gcp.run.v2.VpcAccess :as VpcAccess])
  (:import [com.google.api LaunchStage]
           [com.google.cloud.run.v2 EncryptionKeyRevocationAction IngressTraffic
            Instance Instance$Builder Instance$RestartPolicy]
           [com.google.protobuf Duration ProtocolStringList Timestamp]))

(declare from-edn to-edn RestartPolicy-from-edn RestartPolicy-to-edn)

(def RestartPolicy-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nRestart policy options for the instance. If not provided, the default is\n`ON_FAILURE`.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.Instance.RestartPolicy}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Instance.RestartPolicy} "RESTART_POLICY_UNSPECIFIED"
   "ALWAYS" "ON_FAILURE" "NEVER"])

(defn ^Instance from-edn
  [arg]
  (global/strict! :gcp.run.v2/Instance arg :from-edn)
  (let [builder (Instance/newBuilder)]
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
    (when (some? (get arg :defaultUriDisabled))
      (.setDefaultUriDisabled builder (get arg :defaultUriDisabled)))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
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
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :gpuZonalRedundancyDisabled))
      (.setGpuZonalRedundancyDisabled builder
                                      (get arg :gpuZonalRedundancyDisabled)))
    (when (some? (get arg :iapEnabled))
      (.setIapEnabled builder (get arg :iapEnabled)))
    (when (some? (get arg :ingress))
      (.setIngress builder (IngressTraffic/valueOf (get arg :ingress))))
    (when (some? (get arg :invokerIamDisabled))
      (.setInvokerIamDisabled builder (get arg :invokerIamDisabled)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :lastModifier))
      (.setLastModifier builder (get arg :lastModifier)))
    (when (some? (get arg :launchStage))
      (.setLaunchStage builder (LaunchStage/valueOf (get arg :launchStage))))
    (when (some? (get arg :logUri)) (.setLogUri builder (get arg :logUri)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :nodeSelector))
      (.setNodeSelector builder
                        (NodeSelector/from-edn (get arg :nodeSelector))))
    (when (some? (get arg :observedGeneration))
      (.setObservedGeneration builder (long (get arg :observedGeneration))))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :restartPolicy))
      (.setRestartPolicy builder
                         (Instance$RestartPolicy/valueOf (get arg
                                                              :restartPolicy))))
    (when (some? (get arg :sandboxes))
      (.setSandboxes builder
                     (SandboxConfiguration/from-edn (get arg :sandboxes))))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (when (some? (get arg :sshEnabled))
      (.setSshEnabled builder (get arg :sshEnabled)))
    (when (some? (get arg :terminalCondition))
      (.setTerminalCondition builder
                             (Condition/from-edn (get arg :terminalCondition))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (seq (get arg :urls)) (.addAllUrls builder (seq (get arg :urls))))
    (when (seq (get arg :volumes))
      (.addAllVolumes builder (mapv Volume/from-edn (get arg :volumes))))
    (when (some? (get arg :vpcAccess))
      (.setVpcAccess builder (VpcAccess/from-edn (get arg :vpcAccess))))
    (.build builder)))

(defn to-edn
  [^Instance arg]
  (when arg
    (let [res (cond-> {:containers (mapv Container/to-edn
                                     (.getContainersList arg))}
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
                (seq (.getContainerStatusesList arg))
                  (assoc :containerStatuses
                    (mapv ContainerStatus/to-edn
                      (.getContainerStatusesList arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getCreator arg)
                         (not= ""))
                  (assoc :creator (.getCreator arg))
                (.getDefaultUriDisabled arg) (assoc :defaultUriDisabled
                                               (.getDefaultUriDisabled arg))
                (.hasDeleteTime arg) (assoc :deleteTime
                                       (protobuf/Timestamp-to-edn
                                         (.getDeleteTime arg)))
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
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
                (.hasExpireTime arg) (assoc :expireTime
                                       (protobuf/Timestamp-to-edn
                                         (.getExpireTime arg)))
                (.getGeneration arg) (assoc :generation (.getGeneration arg))
                (.hasGpuZonalRedundancyDisabled arg)
                  (assoc :gpuZonalRedundancyDisabled
                    (.getGpuZonalRedundancyDisabled arg))
                (.getIapEnabled arg) (assoc :iapEnabled (.getIapEnabled arg))
                (.getIngress arg) (assoc :ingress (.name (.getIngress arg)))
                (.getInvokerIamDisabled arg) (assoc :invokerIamDisabled
                                               (.getInvokerIamDisabled arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (some->> (.getLastModifier arg)
                         (not= ""))
                  (assoc :lastModifier (.getLastModifier arg))
                (.getLaunchStage arg) (assoc :launchStage
                                        (.name (.getLaunchStage arg)))
                (some->> (.getLogUri arg)
                         (not= ""))
                  (assoc :logUri (.getLogUri arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasNodeSelector arg) (assoc :nodeSelector
                                         (NodeSelector/to-edn (.getNodeSelector
                                                                arg)))
                (.getObservedGeneration arg) (assoc :observedGeneration
                                               (.getObservedGeneration arg))
                (.getReconciling arg) (assoc :reconciling (.getReconciling arg))
                (.getRestartPolicy arg) (assoc :restartPolicy
                                          (.name (.getRestartPolicy arg)))
                (.hasSandboxes arg) (assoc :sandboxes
                                      (SandboxConfiguration/to-edn
                                        (.getSandboxes arg)))
                (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                         (.getSatisfiesPzs arg))
                (some->> (.getServiceAccount arg)
                         (not= ""))
                  (assoc :serviceAccount (.getServiceAccount arg))
                (.hasSshEnabled arg) (assoc :sshEnabled (.getSshEnabled arg))
                (.hasTerminalCondition arg) (assoc :terminalCondition
                                              (Condition/to-edn
                                                (.getTerminalCondition arg)))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (seq (.getUrlsList arg)) (assoc :urls
                                           (protobuf/ProtocolStringList-to-edn
                                             (.getUrlsList arg)))
                (seq (.getVolumesList arg))
                  (assoc :volumes (mapv Volume/to-edn (.getVolumesList arg)))
                (.hasVpcAccess arg) (assoc :vpcAccess
                                      (VpcAccess/to-edn (.getVpcAccess arg))))]
      (global/strict! :gcp.run.v2/Instance res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA Cloud Run Instance represents a single group of containers running in a\nregion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Instance}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Instance}
   [:annotations
    {:optional true,
     :getter-doc "<code>map&lt;string, string&gt; annotations = 7;</code>",
     :setter-doc "<code>map&lt;string, string&gt; annotations = 7;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:binaryAuthorization
    {:optional true,
     :getter-doc
       "<pre>\nSettings for the Binary Authorization feature.\n</pre>\n\n<code>.google.cloud.run.v2.BinaryAuthorization binary_authorization = 17;</code>\n\n@return The binaryAuthorization.",
     :setter-doc
       "<pre>\nSettings for the Binary Authorization feature.\n</pre>\n\n<code>.google.cloud.run.v2.BinaryAuthorization binary_authorization = 17;</code>"}
    :gcp.run.v2/BinaryAuthorization]
   [:client
    {:optional true,
     :getter-doc
       "<pre>\nArbitrary identifier for the API client.\n</pre>\n\n<code>string client = 14;</code>\n\n@return The client.",
     :setter-doc
       "<pre>\nArbitrary identifier for the API client.\n</pre>\n\n<code>string client = 14;</code>\n\n@param value The client to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:clientVersion
    {:optional true,
     :getter-doc
       "<pre>\nArbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 15;</code>\n\n@return The clientVersion.",
     :setter-doc
       "<pre>\nArbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 15;</code>\n\n@param value The clientVersion to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:conditions
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Conditions of all other associated sub-resources. They\ncontain additional diagnostics information in case the Instance does not\nreach its Serving state. See comments in `reconciling` for additional\ninformation on reconciliation process in Cloud Run.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Condition conditions = 43 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Condition]]
   [:containerStatuses
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Status information for each of the specified containers. The\nstatus includes the resolved digest for specified images.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.ContainerStatus container_statuses = 44 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/ContainerStatus]]
   [:containers
    {:getter-doc
       "<pre>\nRequired. Holds the single container that defines the unit of execution for\nthis Instance.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Container containers = 20 [(.google.api.field_behavior) = REQUIRED];\n</code>",
     :setter-doc
       "<pre>\nRequired. Holds the single container that defines the unit of execution for\nthis Instance.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Container containers = 20 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Container]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The creation time.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:creator
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Email address of the authenticated creator.\n</pre>\n\n<code>string creator = 12 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The creator."}
    [:string {:min 1, :gen/max 1}]]
   [:defaultUriDisabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Disables public resolution of the default URI of this Instance.\n</pre>\n\n<code>bool default_uri_disabled = 33 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The defaultUriDisabled.",
     :setter-doc
       "<pre>\nOptional. Disables public resolution of the default URI of this Instance.\n</pre>\n\n<code>bool default_uri_disabled = 33 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The defaultUriDisabled to set.\n@return This builder for chaining."}
    :boolean]
   [:deleteTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The deletion time.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The deleteTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nUser-provided description of the Instance. This field currently has a\n512-character limit.\n</pre>\n\n<code>string description = 3;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nUser-provided description of the Instance. This field currently has a\n512-character limit.\n</pre>\n\n<code>string description = 3;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:encryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 22 [(.google.api.resource_reference) = { ... }</code>\n\n@return The encryptionKey.",
     :setter-doc
       "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 22 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The encryptionKey to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:encryptionKeyRevocationAction
    {:optional true,
     :getter-doc
       "<pre>\nThe action to take if the encryption key is revoked.\n</pre>\n\n<code>.google.cloud.run.v2.EncryptionKeyRevocationAction encryption_key_revocation_action = 24;\n</code>\n\n@return The encryptionKeyRevocationAction.",
     :setter-doc
       "<pre>\nThe action to take if the encryption key is revoked.\n</pre>\n\n<code>\n.google.cloud.run.v2.EncryptionKeyRevocationAction encryption_key_revocation_action = 24;\n</code>\n\n@param value The encryptionKeyRevocationAction to set.\n@return This builder for chaining."}
    [:enum {:closed true} "ENCRYPTION_KEY_REVOCATION_ACTION_UNSPECIFIED"
     "PREVENT_NEW" "SHUTDOWN"]]
   [:encryptionKeyShutdownDuration
    {:optional true,
     :getter-doc
       "<pre>\nIf `encryption_key_revocation_action` is `SHUTDOWN`, the duration before\nshutting down all instances. The minimum increment is 1 hour.\n</pre>\n\n<code>.google.protobuf.Duration encryption_key_shutdown_duration = 25;</code>\n\n@return The encryptionKeyShutdownDuration.",
     :setter-doc
       "<pre>\nIf `encryption_key_revocation_action` is `SHUTDOWN`, the duration before\nshutting down all instances. The minimum increment is 1 hour.\n</pre>\n\n<code>.google.protobuf.Duration encryption_key_shutdown_duration = 25;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 99 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 99 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For a deleted resource, the time after which it will be\npermamently deleted.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The expireTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:generation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A number that monotonically increases every time the user\nmodifies the desired state.\nPlease note that unlike v1, this is an `int64` value. As with most Google\nAPIs, its JSON representation will be a `string` instead of an `integer`.\n</pre>\n\n<code>int64 generation = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The generation."}
    :i64]
   [:gpuZonalRedundancyDisabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. True if GPU zonal redundancy is disabled on this instance.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 27 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The gpuZonalRedundancyDisabled.",
     :setter-doc
       "<pre>\nOptional. True if GPU zonal redundancy is disabled on this instance.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 27 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The gpuZonalRedundancyDisabled to set.\n@return This builder for chaining."}
    :boolean]
   [:iapEnabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. IAP settings on the Instance.\n</pre>\n\n<code>bool iap_enabled = 30 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The iapEnabled.",
     :setter-doc
       "<pre>\nOptional. IAP settings on the Instance.\n</pre>\n\n<code>bool iap_enabled = 30 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The iapEnabled to set.\n@return This builder for chaining."}
    :boolean]
   [:ingress
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Provides the ingress settings for this Instance. On output,\nreturns the currently observed ingress settings, or\n`INGRESS_TRAFFIC_UNSPECIFIED` if no revision is active.\n</pre>\n\n<code>\n.google.cloud.run.v2.IngressTraffic ingress = 28 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The ingress.",
     :setter-doc
       "<pre>\nOptional. Provides the ingress settings for this Instance. On output,\nreturns the currently observed ingress settings, or\n`INGRESS_TRAFFIC_UNSPECIFIED` if no revision is active.\n</pre>\n\n<code>\n.google.cloud.run.v2.IngressTraffic ingress = 28 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The ingress to set.\n@return This builder for chaining."}
    [:enum {:closed true} "INGRESS_TRAFFIC_UNSPECIFIED" "INGRESS_TRAFFIC_ALL"
     "INGRESS_TRAFFIC_INTERNAL_ONLY" "INGRESS_TRAFFIC_INTERNAL_LOAD_BALANCER"
     "INGRESS_TRAFFIC_NONE"]]
   [:invokerIamDisabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Disables IAM permission check for `run.routes.invoke` for callers\nof this Instance. For more information, visit\nhttps://cloud.google.com/run/docs/securing/managing-access#invoker_check.\n</pre>\n\n<code>bool invoker_iam_disabled = 29 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The invokerIamDisabled.",
     :setter-doc
       "<pre>\nOptional. Disables IAM permission check for `run.routes.invoke` for callers\nof this Instance. For more information, visit\nhttps://cloud.google.com/run/docs/securing/managing-access#invoker_check.\n</pre>\n\n<code>bool invoker_iam_disabled = 29 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The invokerIamDisabled to set.\n@return This builder for chaining."}
    :boolean]
   [:labels
    {:optional true,
     :getter-doc "<code>map&lt;string, string&gt; labels = 6;</code>",
     :setter-doc "<code>map&lt;string, string&gt; labels = 6;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:lastModifier
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Email address of the last authenticated modifier.\n</pre>\n\n<code>string last_modifier = 13 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The lastModifier."}
    [:string {:min 1, :gen/max 1}]]
   [:launchStage
    {:optional true,
     :getter-doc
       "<pre>\nThe launch stage as defined by [Google Cloud Platform\nLaunch Stages](https://cloud.google.com/terms/launch-stages).\nCloud Run supports `ALPHA`, `BETA`, and `GA`. If no value is specified,\n`GA` is assumed. Set the launch stage to a preview stage on input to allow\nuse of preview features in that stage. On read (or output), describes\nwhether the resource uses preview features.\n\nFor example, if `ALPHA` is provided as input, but only `BETA` and\n`GA`-level features are used, this field will be `BETA` on output.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 16;</code>\n\n@return The launchStage.",
     :setter-doc
       "<pre>\nThe launch stage as defined by [Google Cloud Platform\nLaunch Stages](https://cloud.google.com/terms/launch-stages).\nCloud Run supports `ALPHA`, `BETA`, and `GA`. If no value is specified,\n`GA` is assumed. Set the launch stage to a preview stage on input to allow\nuse of preview features in that stage. On read (or output), describes\nwhether the resource uses preview features.\n\nFor example, if `ALPHA` is provided as input, but only `BETA` and\n`GA`-level features are used, this field will be `BETA` on output.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 16;</code>\n\n@param value The launchStage to set.\n@return This builder for chaining."}
    [:enum {:closed true} "LAUNCH_STAGE_UNSPECIFIED" "UNIMPLEMENTED" "PRELAUNCH"
     "EARLY_ACCESS" "ALPHA" "BETA" "GA" "DEPRECATED"]]
   [:logUri
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Google Console URI to obtain logs for the Instance.\n</pre>\n\n<code>string log_uri = 41 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The logUri."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe fully qualified name of this Instance. In `CreateInstanceRequest`, this\nfield is ignored, and instead composed from `CreateInstanceRequest.parent`\nand `CreateInstanceRequest.instance_id`.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe fully qualified name of this Instance. In `CreateInstanceRequest`, this\nfield is ignored, and instead composed from `CreateInstanceRequest.parent`\nand `CreateInstanceRequest.instance_id`.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:nodeSelector
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The node selector for the instance.\n</pre>\n\n<code>\n.google.cloud.run.v2.NodeSelector node_selector = 26 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The nodeSelector.",
     :setter-doc
       "<pre>\nOptional. The node selector for the instance.\n</pre>\n\n<code>\n.google.cloud.run.v2.NodeSelector node_selector = 26 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/NodeSelector]
   [:observedGeneration
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The generation of this Instance currently serving traffic. See\ncomments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run. Please note that unlike v1, this is an `int64` value.\nAs with most Google APIs, its JSON representation will be a `string`\ninstead of an `integer`.\n</pre>\n\n<code>int64 observed_generation = 40 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The observedGeneration."}
    :i64]
   [:reconciling
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Returns `true` if the Instance is currently being acted upon\nby the system to bring it into the desired state.\n\nWhen a new Instance is created, or an existing one is updated, Cloud Run\nwill asynchronously perform all necessary steps to bring the Instance to\nthe desired serving state. This process is called reconciliation. While\nreconciliation is in process, `observed_generation` will have a transient\nvalue that might mismatch the intended state.\nOnce reconciliation is over (and this field is `false`), there are two\npossible outcomes: reconciliation succeeded and the serving state matches\nthe Instance, or there was an error, and reconciliation failed. This state\ncan be found in `terminal_condition.state`.\n</pre>\n\n<code>bool reconciling = 98 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The reconciling."}
    :boolean]
   [:restartPolicy
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Restart policy for the Instance.\n</pre>\n\n<code>\n.google.cloud.run.v2.Instance.RestartPolicy restart_policy = 35 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The restartPolicy.",
     :setter-doc
       "<pre>\nOptional. Restart policy for the Instance.\n</pre>\n\n<code>\n.google.cloud.run.v2.Instance.RestartPolicy restart_policy = 35 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The restartPolicy to set.\n@return This builder for chaining."}
    [:enum {:closed true} "RESTART_POLICY_UNSPECIFIED" "ALWAYS" "ON_FAILURE"
     "NEVER"]]
   [:sandboxes
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Configuration for sandboxes.\n</pre>\n\n<code>\n.google.cloud.run.v2.SandboxConfiguration sandboxes = 34 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The sandboxes.",
     :setter-doc
       "<pre>\nOptional. Configuration for sandboxes.\n</pre>\n\n<code>\n.google.cloud.run.v2.SandboxConfiguration sandboxes = 34 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/SandboxConfiguration]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Reserved for future use.\n</pre>\n\n<code>bool satisfies_pzs = 46 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The satisfiesPzs."}
    :boolean]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "<code>string service_account = 19;</code>\n\n@return The serviceAccount.",
     :setter-doc
       "<code>string service_account = 19;</code>\n\n@param value The serviceAccount to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:sshEnabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Enables SSH access to the Instance.\n</pre>\n\n<code>optional bool ssh_enabled = 32 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The sshEnabled.",
     :setter-doc
       "<pre>\nOptional. Enables SSH access to the Instance.\n</pre>\n\n<code>optional bool ssh_enabled = 32 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The sshEnabled to set.\n@return This builder for chaining."}
    :boolean]
   [:terminalCondition
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The Condition of this Instance, containing its readiness\nstatus, and detailed error information in case it did not reach a serving\nstate. See comments in `reconciling` for additional information on\nreconciliation process in Cloud Run.\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition terminal_condition = 42 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The terminalCondition."}
    :gcp.run.v2/Condition]
   [:uid
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Server assigned unique identifier for the trigger. The value\nis a UUID4 string and guaranteed to remain unchanged until the resource is\ndeleted.\n</pre>\n\n<code>string uid = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The uid."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The last-modified time.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:urls
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. All URLs serving traffic for this Instance.\n</pre>\n\n<code>repeated string urls = 45 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return A list containing the urls."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:volumes
    {:optional true,
     :getter-doc
       "<pre>\nA list of Volumes to make available to containers.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Volume volumes = 21;</code>",
     :setter-doc
       "<pre>\nA list of Volumes to make available to containers.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Volume volumes = 21;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Volume]]
   [:vpcAccess
    {:optional true,
     :getter-doc
       "<pre>\nOptional. VPC Access configuration to use for this Revision. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>.google.cloud.run.v2.VpcAccess vpc_access = 18 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The vpcAccess.",
     :setter-doc
       "<pre>\nOptional. VPC Access configuration to use for this Revision. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>\n.google.cloud.run.v2.VpcAccess vpc_access = 18 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/VpcAccess]])

(global/include-registry! "gcp.run.v2.Instance"
                          {:gcp.run.v2/Instance schema,
                           :gcp.run.v2/Instance.RestartPolicy
                             RestartPolicy-schema})