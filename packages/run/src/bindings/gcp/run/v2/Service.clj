;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Service
  {:doc
     "Service acts as a top-level container that manages a set of\nconfigurations and revision templates which implement a network service.\nService exists to provide a singular abstraction which can be access\ncontrolled, reasoned about, and which encapsulates software lifecycle\ndecisions such as rollout policy and team resource ownership.\n\nProtobuf type `google.cloud.run.v2.Service`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Service"
   :gcp.dev/certification
     {:base-seed 1798842882779
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842882779 :standard 1798842882780 :stress 1798842882781}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:43.123568996Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.BinaryAuthorization :as BinaryAuthorization]
            [gcp.run.v2.BuildConfig :as BuildConfig]
            [gcp.run.v2.Condition :as Condition]
            [gcp.run.v2.RevisionTemplate :as RevisionTemplate]
            [gcp.run.v2.ServiceScaling :as ServiceScaling]
            [gcp.run.v2.TrafficTarget :as TrafficTarget]
            [gcp.run.v2.TrafficTargetStatus :as TrafficTargetStatus])
  (:import [com.google.api LaunchStage]
           [com.google.cloud.run.v2 FunctionalType IngressTraffic Service
            Service$Builder Service$MultiRegionSettings
            Service$MultiRegionSettings$Builder]
           [com.google.protobuf ProtocolStringList Timestamp]))

(declare from-edn
         to-edn
         MultiRegionSettings-from-edn
         MultiRegionSettings-to-edn)

(defn ^Service$MultiRegionSettings MultiRegionSettings-from-edn
  [arg]
  (let [builder (Service$MultiRegionSettings/newBuilder)]
    (when (some? (get arg :multiRegionId))
      (.setMultiRegionId builder (get arg :multiRegionId)))
    (when (seq (get arg :regions))
      (.addAllRegions builder (seq (get arg :regions))))
    (.build builder)))

(defn MultiRegionSettings-to-edn
  [^Service$MultiRegionSettings arg]
  (when arg
    (cond-> {:regions (protobuf/ProtocolStringList-to-edn (.getRegionsList
                                                            arg))}
      (some->> (.getMultiRegionId arg)
               (not= ""))
        (assoc :multiRegionId (.getMultiRegionId arg)))))

(def MultiRegionSettings-schema
  [:map
   {:closed true,
    :doc
      "Settings for multi-region deployment.\n\nProtobuf type `google.cloud.run.v2.Service.MultiRegionSettings`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/Service.MultiRegionSettings}
   [:multiRegionId
    {:optional true,
     :doc
       "Optional. System-generated unique id for the multi-region Service.\n\n`string multi_region_id = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:regions
    {:doc
       "Required. List of regions to deploy to, including primary region.\n\n`repeated string regions = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(defn ^Service from-edn
  [arg]
  (global/strict! :gcp.run.v2/Service arg :from-edn)
  (let [builder (Service/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :binaryAuthorization))
      (.setBinaryAuthorization builder
                               (BinaryAuthorization/from-edn
                                 (get arg :binaryAuthorization))))
    (when (some? (get arg :buildConfig))
      (.setBuildConfig builder (BuildConfig/from-edn (get arg :buildConfig))))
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
    (when (seq (get arg :customAudiences))
      (.addAllCustomAudiences builder (seq (get arg :customAudiences))))
    (when (some? (get arg :defaultUriDisabled))
      (.setDefaultUriDisabled builder (get arg :defaultUriDisabled)))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (when (some? (get arg :functionalType))
      (.setFunctionalType builder
                          (FunctionalType/valueOf (get arg :functionalType))))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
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
    (when (some? (get arg :latestCreatedRevision))
      (.setLatestCreatedRevision builder (get arg :latestCreatedRevision)))
    (when (some? (get arg :latestReadyRevision))
      (.setLatestReadyRevision builder (get arg :latestReadyRevision)))
    (when (some? (get arg :launchStage))
      (.setLaunchStage builder (LaunchStage/valueOf (get arg :launchStage))))
    (when (some? (get arg :multiRegionSettings))
      (.setMultiRegionSettings builder
                               (MultiRegionSettings-from-edn
                                 (get arg :multiRegionSettings))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :observedGeneration))
      (.setObservedGeneration builder (long (get arg :observedGeneration))))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :scaling))
      (.setScaling builder (ServiceScaling/from-edn (get arg :scaling))))
    (when (some? (get arg :sshEnabled))
      (.setSshEnabled builder (get arg :sshEnabled)))
    (when (some? (get arg :template))
      (.setTemplate builder (RevisionTemplate/from-edn (get arg :template))))
    (when (some? (get arg :terminalCondition))
      (.setTerminalCondition builder
                             (Condition/from-edn (get arg :terminalCondition))))
    (when (some? (get arg :threatDetectionEnabled))
      (.setThreatDetectionEnabled builder (get arg :threatDetectionEnabled)))
    (when (seq (get arg :traffic))
      (.addAllTraffic builder (mapv TrafficTarget/from-edn (get arg :traffic))))
    (when (seq (get arg :trafficStatuses))
      (.addAllTrafficStatuses builder
                              (mapv TrafficTargetStatus/from-edn
                                (get arg :trafficStatuses))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (when (seq (get arg :urls)) (.addAllUrls builder (seq (get arg :urls))))
    (.build builder)))

(defn to-edn
  [^Service arg]
  (when arg
    (let [res
            (cond-> {:template (RevisionTemplate/to-edn (.getTemplate arg))}
              (seq (.getAnnotationsMap arg)) (assoc :annotations
                                               (global/keywordize-keys
                                                 (.getAnnotationsMap arg)))
              (.hasBinaryAuthorization arg) (assoc :binaryAuthorization
                                              (BinaryAuthorization/to-edn
                                                (.getBinaryAuthorization arg)))
              (.hasBuildConfig arg)
                (assoc :buildConfig (BuildConfig/to-edn (.getBuildConfig arg)))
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
                                     (protobuf/Timestamp-to-edn (.getCreateTime
                                                                  arg)))
              (some->> (.getCreator arg)
                       (not= ""))
                (assoc :creator (.getCreator arg))
              (seq (.getCustomAudiencesList arg))
                (assoc :customAudiences
                  (protobuf/ProtocolStringList-to-edn (.getCustomAudiencesList
                                                        arg)))
              (.getDefaultUriDisabled arg) (assoc :defaultUriDisabled
                                             (.getDefaultUriDisabled arg))
              (.hasDeleteTime arg) (assoc :deleteTime
                                     (protobuf/Timestamp-to-edn (.getDeleteTime
                                                                  arg)))
              (some->> (.getDescription arg)
                       (not= ""))
                (assoc :description (.getDescription arg))
              (some->> (.getEtag arg)
                       (not= ""))
                (assoc :etag (.getEtag arg))
              (.hasExpireTime arg) (assoc :expireTime
                                     (protobuf/Timestamp-to-edn (.getExpireTime
                                                                  arg)))
              (.getFunctionalType arg) (assoc :functionalType
                                         (.name (.getFunctionalType arg)))
              (.getGeneration arg) (assoc :generation (.getGeneration arg))
              (.getIapEnabled arg) (assoc :iapEnabled (.getIapEnabled arg))
              (.getIngress arg) (assoc :ingress (.name (.getIngress arg)))
              (.getInvokerIamDisabled arg) (assoc :invokerIamDisabled
                                             (.getInvokerIamDisabled arg))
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
              (.hasMultiRegionSettings arg) (assoc :multiRegionSettings
                                              (MultiRegionSettings-to-edn
                                                (.getMultiRegionSettings arg)))
              (some->> (.getName arg)
                       (not= ""))
                (assoc :name (.getName arg))
              (.getObservedGeneration arg) (assoc :observedGeneration
                                             (.getObservedGeneration arg))
              (.getReconciling arg) (assoc :reconciling (.getReconciling arg))
              (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                       (.getSatisfiesPzs arg))
              (.hasScaling arg) (assoc :scaling
                                  (ServiceScaling/to-edn (.getScaling arg)))
              (.hasSshEnabled arg) (assoc :sshEnabled (.getSshEnabled arg))
              (.hasTerminalCondition arg) (assoc :terminalCondition
                                            (Condition/to-edn
                                              (.getTerminalCondition arg)))
              (.getThreatDetectionEnabled arg)
                (assoc :threatDetectionEnabled (.getThreatDetectionEnabled arg))
              (seq (.getTrafficList arg)) (assoc :traffic
                                            (mapv TrafficTarget/to-edn
                                              (.getTrafficList arg)))
              (seq (.getTrafficStatusesList arg))
                (assoc :trafficStatuses
                  (mapv TrafficTargetStatus/to-edn
                    (.getTrafficStatusesList arg)))
              (some->> (.getUid arg)
                       (not= ""))
                (assoc :uid (.getUid arg))
              (.hasUpdateTime arg) (assoc :updateTime
                                     (protobuf/Timestamp-to-edn (.getUpdateTime
                                                                  arg)))
              (some->> (.getUri arg)
                       (not= ""))
                (assoc :uri (.getUri arg))
              (seq (.getUrlsList arg)) (assoc :urls
                                         (protobuf/ProtocolStringList-to-edn
                                           (.getUrlsList arg))))]
      (global/strict! :gcp.run.v2/Service res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Service acts as a top-level container that manages a set of\nconfigurations and revision templates which implement a network service.\nService exists to provide a singular abstraction which can be access\ncontrolled, reasoned about, and which encapsulates software lifecycle\ndecisions such as rollout policy and team resource ownership.\n\nProtobuf type `google.cloud.run.v2.Service`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Service}
   [:annotations
    {:optional true,
     :doc
       "Optional. Unstructured key value map that may be set by external tools to\nstore and arbitrary metadata. They are not queryable and should be\npreserved when modifying objects.\n\n<p>Cloud Run API v2 does not support annotations with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected in new resources. All system\nannotations in v1 now have a corresponding field in v2 Service.\n\n<p>This field follows Kubernetes\nannotations' namespacing, limits, and rules.\n\n`map<string, string> annotations = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:binaryAuthorization
    {:optional true,
     :doc
       "Optional. Settings for the Binary Authorization feature.\n\n`.google.cloud.run.v2.BinaryAuthorization binary_authorization = 17 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.run.v2/BinaryAuthorization]
   [:buildConfig
    {:optional true,
     :doc
       "Optional. Configuration for building a Cloud Run function.\n\n`.google.cloud.run.v2.BuildConfig build_config = 41 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.run.v2/BuildConfig]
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
       "Output only. The Conditions of all other associated sub-resources. They\ncontain additional diagnostics information in case the Service does not\nreach its Serving state. See comments in `reconciling` for additional\ninformation on reconciliation process in Cloud Run.\n\n`repeated .google.cloud.run.v2.Condition conditions = 32 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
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
   [:customAudiences
    {:optional true,
     :doc
       "One or more custom audiences that you want this service to support. Specify\neach custom audience as the full URL in a string. The custom audiences are\nencoded in the token and used to authenticate requests. For more\ninformation, see\nhttps://cloud.google.com/run/docs/configuring/custom-audiences.\n\n`repeated string custom_audiences = 37;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:defaultUriDisabled
    {:optional true,
     :doc
       "Optional. Disables public resolution of the default URI of this service.\n\n`bool default_uri_disabled = 22 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:deleteTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The deletion time. It is only populated as a response to a\nDelete request.\n\n`.google.protobuf.Timestamp delete_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:description
    {:optional true,
     :doc
       "User-provided description of the Service. This field currently has a\n512-character limit.\n\n`string description = 2;`"}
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
       "Output only. For a deleted resource, the time after which it will be\npermanently deleted.\n\n`.google.protobuf.Timestamp expire_time = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:functionalType
    {:optional true,
     :doc
       "Optional. The functional type of the Service.\n\n`.google.cloud.run.v2.FunctionalType functional_type = 42 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "FUNCTIONAL_TYPE_UNSPECIFIED" "FUNCTIONAL_TYPE_AGENT"
     "FUNCTIONAL_TYPE_MCP_SERVER"]]
   [:generation
    {:optional true,
     :read-only true,
     :doc
       "Output only. A number that monotonically increases every time the user\nmodifies the desired state.\nPlease note that unlike v1, this is an int64 value. As with most Google\nAPIs, its JSON representation will be a `string` instead of an `integer`.\n\n`int64 generation = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i64]
   [:iapEnabled
    {:optional true,
     :doc
       "Optional. IAP settings on the Service.\n\n`bool iap_enabled = 25 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:ingress
    {:optional true,
     :doc
       "Optional. Provides the ingress settings for this Service. On output,\nreturns the currently observed ingress settings, or\nINGRESS_TRAFFIC_UNSPECIFIED if no revision is active.\n\n`.google.cloud.run.v2.IngressTraffic ingress = 15 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "INGRESS_TRAFFIC_UNSPECIFIED" "INGRESS_TRAFFIC_ALL"
     "INGRESS_TRAFFIC_INTERNAL_ONLY" "INGRESS_TRAFFIC_INTERNAL_LOAD_BALANCER"
     "INGRESS_TRAFFIC_NONE"]]
   [:invokerIamDisabled
    {:optional true,
     :doc
       "Optional. Disables IAM permission check for run.routes.invoke for callers\nof this service. For more information, visit\nhttps://cloud.google.com/run/docs/securing/managing-access#invoker_check.\n\n`bool invoker_iam_disabled = 21 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:labels
    {:optional true,
     :doc
       "Optional. Unstructured key value map that can be used to organize and\ncategorize objects. User-provided labels are shared with Google's billing\nsystem, so they can be used to filter, or break down billing charges by\nteam, component, environment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n\n<p>Cloud Run API v2 does not support labels with  `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system labels in v1 now have a\ncorresponding field in v2 Service.\n\n`map<string, string> labels = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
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
       "Output only. Name of the latest revision that is serving traffic. See\ncomments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run.\n\n`string latest_ready_revision = 33 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:launchStage
    {:optional true,
     :doc
       "Optional. The launch stage as defined by [Google Cloud Platform\nLaunch Stages](https://cloud.google.com/terms/launch-stages).\nCloud Run supports `ALPHA`, `BETA`, and `GA`. If no value is specified, GA\nis assumed.\nSet the launch stage to a preview stage on input to allow use of preview\nfeatures in that stage. On read (or output), describes whether the resource\nuses preview features.\n\nFor example, if ALPHA is provided as input, but only BETA and GA-level\nfeatures are used, this field will be BETA on output.\n\n`.google.api.LaunchStage launch_stage = 16 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "LAUNCH_STAGE_UNSPECIFIED" "UNIMPLEMENTED" "PRELAUNCH"
     "EARLY_ACCESS" "ALPHA" "BETA" "GA" "DEPRECATED"]]
   [:multiRegionSettings
    {:optional true,
     :doc
       "Optional. Settings for multi-region deployment.\n\n`.google.cloud.run.v2.Service.MultiRegionSettings multi_region_settings = 26 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:ref :gcp.run.v2/Service.MultiRegionSettings]]
   [:name
    {:optional true,
     :doc
       "Identifier. The fully qualified name of this Service. In\nCreateServiceRequest, this field is ignored, and instead composed from\nCreateServiceRequest.parent and CreateServiceRequest.service_id.\n\nFormat:\nprojects/{project}/locations/{location}/services/{service_id}\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:observedGeneration
    {:optional true,
     :read-only true,
     :doc
       "Output only. The generation of this Service currently serving traffic. See\ncomments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run. Please note that unlike v1, this is an int64 value.\nAs with most Google APIs, its JSON representation will be a `string`\ninstead of an `integer`.\n\n`int64 observed_generation = 30 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i64]
   [:reconciling
    {:optional true,
     :read-only true,
     :doc
       "Output only. Returns true if the Service is currently being acted upon by\nthe system to bring it into the desired state.\n\nWhen a new Service is created, or an existing one is updated, Cloud Run\nwill asynchronously perform all necessary steps to bring the Service to the\ndesired serving state. This process is called reconciliation.\nWhile reconciliation is in process, `observed_generation`,\n`latest_ready_revision`, `traffic_statuses`, and `uri` will have transient\nvalues that might mismatch the intended state: Once reconciliation is over\n(and this field is false), there are two possible outcomes: reconciliation\nsucceeded and the serving state matches the Service, or there was an error,\nand reconciliation failed. This state can be found in\n`terminal_condition.state`.\n\nIf reconciliation succeeded, the following fields will match: `traffic` and\n`traffic_statuses`, `observed_generation` and `generation`,\n`latest_ready_revision` and `latest_created_revision`.\n\nIf reconciliation failed, `traffic_statuses`, `observed_generation`, and\n`latest_ready_revision` will have the state of the last serving revision,\nor empty for newly created Services. Additional information on the failure\ncan be found in `terminal_condition` and `conditions`.\n\n`bool reconciling = 98 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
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
       "Optional. Specifies service-level scaling settings\n\n`.google.cloud.run.v2.ServiceScaling scaling = 20 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.run.v2/ServiceScaling]
   [:sshEnabled
    {:optional true,
     :doc
       "Optional. Enables SSH access to the Service.\n\n`optional bool ssh_enabled = 29 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:template
    {:doc
       "Required. The template used to create revisions for this Service.\n\n`.google.cloud.run.v2.RevisionTemplate template = 18 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/RevisionTemplate]
   [:terminalCondition
    {:optional true,
     :read-only true,
     :doc
       "Output only. The Condition of this Service, containing its readiness\nstatus, and detailed error information in case it did not reach a serving\nstate. See comments in `reconciling` for additional information on\nreconciliation process in Cloud Run.\n\n`.google.cloud.run.v2.Condition terminal_condition = 31 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.run.v2/Condition]
   [:threatDetectionEnabled
    {:optional true,
     :read-only true,
     :doc
       "Output only. True if Cloud Run Threat Detection monitoring is enabled for\nthe parent project of this Service.\n\n`bool threat_detection_enabled = 40 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:traffic
    {:optional true,
     :doc
       "Optional. Specifies how to distribute traffic over a collection of\nRevisions belonging to the Service. If traffic is empty or not provided,\ndefaults to 100% traffic to the latest `Ready` Revision.\n\n`repeated .google.cloud.run.v2.TrafficTarget traffic = 19 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/TrafficTarget]]
   [:trafficStatuses
    {:optional true,
     :read-only true,
     :doc
       "Output only. Detailed status information for corresponding traffic targets.\nSee comments in `reconciling` for additional information on reconciliation\nprocess in Cloud Run.\n\n`repeated .google.cloud.run.v2.TrafficTargetStatus traffic_statuses = 35 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/TrafficTargetStatus]]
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
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uri
    {:optional true,
     :read-only true,
     :doc
       "Output only. The main URI in which this Service is serving traffic.\n\n`string uri = 36 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:urls
    {:optional true,
     :read-only true,
     :doc
       "Output only. All URLs serving traffic for this Service.\n\n`repeated string urls = 24 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.run.v2.Service"
                          {:gcp.run.v2/Service schema,
                           :gcp.run.v2/Service.MultiRegionSettings
                             MultiRegionSettings-schema})