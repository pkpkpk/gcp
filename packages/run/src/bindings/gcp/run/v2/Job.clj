;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Job
  {:doc
     "<pre>\nJob represents the configuration of a single job, which references a\ncontainer image that is run to completion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Job}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Job"
   :gcp.dev/certification
     {:base-seed 1798637215074
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637215074 :standard 1798637215075 :stress 1798637215076}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:55.369434500Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get int let
                   long mapv not= seq simple-keyword? some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.BinaryAuthorization :as BinaryAuthorization]
            [gcp.run.v2.Condition :as Condition]
            [gcp.run.v2.ExecutionReference :as ExecutionReference]
            [gcp.run.v2.ExecutionTemplate :as ExecutionTemplate])
  (:import [com.google.api LaunchStage]
           [com.google.cloud.run.v2 FunctionalType Job Job$Builder
            Job$CreateExecutionCase]
           [com.google.protobuf Timestamp]))

(declare from-edn
         to-edn
         CreateExecutionCase-from-edn
         CreateExecutionCase-to-edn)

(def CreateExecutionCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Job.CreateExecutionCase} "START_EXECUTION_TOKEN"
   "RUN_EXECUTION_TOKEN" "CREATEEXECUTION_NOT_SET"])

(defn ^Job from-edn
  [arg]
  (global/strict! :gcp.run.v2/Job arg :from-edn)
  (let [builder (Job/newBuilder)]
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
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :executionCount))
      (.setExecutionCount builder (int (get arg :executionCount))))
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (when (some? (get arg :functionalType))
      (.setFunctionalType builder
                          (FunctionalType/valueOf (get arg :functionalType))))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :lastModifier))
      (.setLastModifier builder (get arg :lastModifier)))
    (when (some? (get arg :latestCreatedExecution))
      (.setLatestCreatedExecution builder
                                  (ExecutionReference/from-edn
                                    (get arg :latestCreatedExecution))))
    (when (some? (get arg :launchStage))
      (.setLaunchStage builder (LaunchStage/valueOf (get arg :launchStage))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :observedGeneration))
      (.setObservedGeneration builder (long (get arg :observedGeneration))))
    (when (some? (get arg :reconciling))
      (.setReconciling builder (get arg :reconciling)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :template))
      (.setTemplate builder (ExecutionTemplate/from-edn (get arg :template))))
    (when (some? (get arg :terminalCondition))
      (.setTerminalCondition builder
                             (Condition/from-edn (get arg :terminalCondition))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (cond (contains? arg :runExecutionToken)
            (.setRunExecutionToken builder (get arg :runExecutionToken))
          (contains? arg :startExecutionToken)
            (.setStartExecutionToken builder (get arg :startExecutionToken)))
    (.build builder)))

(defn to-edn
  [^Job arg]
  (when arg
    (let [res
            (let [res
                    (cond-> {:template (ExecutionTemplate/to-edn (.getTemplate
                                                                   arg))}
                      (seq (.getAnnotationsMap arg))
                        (assoc :annotations
                          (global/keywordize-keys (.getAnnotationsMap arg)))
                      (.hasBinaryAuthorization arg)
                        (assoc :binaryAuthorization
                          (BinaryAuthorization/to-edn (.getBinaryAuthorization
                                                        arg)))
                      (some->> (.getClient arg)
                               (not= ""))
                        (assoc :client (.getClient arg))
                      (some->> (.getClientVersion arg)
                               (not= ""))
                        (assoc :clientVersion (.getClientVersion arg))
                      (seq (.getConditionsList arg))
                        (assoc :conditions
                          (mapv Condition/to-edn (.getConditionsList arg)))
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
                      (.getExecutionCount arg) (assoc :executionCount
                                                 (.getExecutionCount arg))
                      (.hasExpireTime arg) (assoc :expireTime
                                             (protobuf/Timestamp-to-edn
                                               (.getExpireTime arg)))
                      (.getFunctionalType arg)
                        (assoc :functionalType (.name (.getFunctionalType arg)))
                      (.getGeneration arg) (assoc :generation
                                             (.getGeneration arg))
                      (seq (.getLabelsMap arg)) (assoc :labels
                                                  (global/keywordize-keys
                                                    (.getLabelsMap arg)))
                      (some->> (.getLastModifier arg)
                               (not= ""))
                        (assoc :lastModifier (.getLastModifier arg))
                      (.hasLatestCreatedExecution arg)
                        (assoc :latestCreatedExecution
                          (ExecutionReference/to-edn (.getLatestCreatedExecution
                                                       arg)))
                      (.getLaunchStage arg) (assoc :launchStage
                                              (.name (.getLaunchStage arg)))
                      (some->> (.getName arg)
                               (not= ""))
                        (assoc :name (.getName arg))
                      (.getObservedGeneration arg)
                        (assoc :observedGeneration (.getObservedGeneration arg))
                      (.getReconciling arg) (assoc :reconciling
                                              (.getReconciling arg))
                      (.getSatisfiesPzs arg) (assoc :satisfiesPzs
                                               (.getSatisfiesPzs arg))
                      (.hasTerminalCondition arg)
                        (assoc :terminalCondition
                          (Condition/to-edn (.getTerminalCondition arg)))
                      (some->> (.getUid arg)
                               (not= ""))
                        (assoc :uid (.getUid arg))
                      (.hasUpdateTime arg) (assoc :updateTime
                                             (protobuf/Timestamp-to-edn
                                               (.getUpdateTime arg))))
                  res (case (.name (.getCreateExecutionCase arg))
                        "RUN_EXECUTION_TOKEN" (assoc res
                                                :runExecutionToken
                                                  (.getRunExecutionToken arg))
                        "START_EXECUTION_TOKEN"
                          (assoc res
                            :startExecutionToken (.getStartExecutionToken arg))
                        res)]
              res)]
      (global/strict! :gcp.run.v2/Job res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nJob represents the configuration of a single job, which references a\ncontainer image that is run to completion.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Job}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/Job}
   [:map {:closed true}
    [:annotations
     {:optional true,
      :getter-doc
        "<pre>\nUnstructured key value map that may\nbe set by external tools to store and arbitrary metadata.\nThey are not queryable and should be preserved\nwhen modifying objects.\n\n&lt;p&gt;Cloud Run API v2 does not support annotations with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected on new resources. All system\nannotations in v1 now have a corresponding field in v2 Job.\n\n&lt;p&gt;This field follows Kubernetes annotations' namespacing, limits, and\nrules.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5;</code>",
      :setter-doc
        "<pre>\nUnstructured key value map that may\nbe set by external tools to store and arbitrary metadata.\nThey are not queryable and should be preserved\nwhen modifying objects.\n\n&lt;p&gt;Cloud Run API v2 does not support annotations with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected on new resources. All system\nannotations in v1 now have a corresponding field in v2 Job.\n\n&lt;p&gt;This field follows Kubernetes annotations' namespacing, limits, and\nrules.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 5;</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:binaryAuthorization
     {:optional true,
      :getter-doc
        "<pre>\nSettings for the Binary Authorization feature.\n</pre>\n\n<code>.google.cloud.run.v2.BinaryAuthorization binary_authorization = 15;</code>\n\n@return The binaryAuthorization.",
      :setter-doc
        "<pre>\nSettings for the Binary Authorization feature.\n</pre>\n\n<code>.google.cloud.run.v2.BinaryAuthorization binary_authorization = 15;</code>"}
     :gcp.run.v2/BinaryAuthorization]
    [:client
     {:optional true,
      :getter-doc
        "<pre>\nArbitrary identifier for the API client.\n</pre>\n\n<code>string client = 12;</code>\n\n@return The client.",
      :setter-doc
        "<pre>\nArbitrary identifier for the API client.\n</pre>\n\n<code>string client = 12;</code>\n\n@param value The client to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:clientVersion
     {:optional true,
      :getter-doc
        "<pre>\nArbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 13;</code>\n\n@return The clientVersion.",
      :setter-doc
        "<pre>\nArbitrary version identifier for the API client.\n</pre>\n\n<code>string client_version = 13;</code>\n\n@param value The clientVersion to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:conditions
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The Conditions of all other associated sub-resources. They\ncontain additional diagnostics information in case the Job does not reach\nits desired state. See comments in `reconciling` for additional information\non reconciliation process in Cloud Run.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Condition conditions = 19 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
     [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Condition]]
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
        "<pre>\nOutput only. Email address of the authenticated creator.\n</pre>\n\n<code>string creator = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The creator."}
     [:string {:min 1, :gen/max 1}]]
    [:deleteTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The deletion time. It is only populated as a response to a\nDelete request.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The deleteTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:etag
     {:optional true,
      :getter-doc
        "<pre>\nOptional. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 99 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
      :setter-doc
        "<pre>\nOptional. A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 99 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:executionCount
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Number of executions created for this job.\n</pre>\n\n<code>int32 execution_count = 20 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The executionCount."}
     :i32]
    [:expireTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. For a deleted resource, the time after which it will be\npermamently deleted.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The expireTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:functionalType
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The functional type of the Job.\n</pre>\n\n<code>\n.google.cloud.run.v2.FunctionalType functional_type = 31 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The functionalType.",
      :setter-doc
        "<pre>\nOptional. The functional type of the Job.\n</pre>\n\n<code>\n.google.cloud.run.v2.FunctionalType functional_type = 31 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The functionalType to set.\n@return This builder for chaining."}
     [:enum {:closed true} "FUNCTIONAL_TYPE_UNSPECIFIED" "FUNCTIONAL_TYPE_AGENT"
      "FUNCTIONAL_TYPE_MCP_SERVER"]]
    [:generation
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. A number that monotonically increases every time the user\nmodifies the desired state.\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The generation."}
     :i64]
    [:labels
     {:optional true,
      :getter-doc
        "<pre>\nUnstructured key value map that can be used to organize and categorize\nobjects.\nUser-provided labels are shared with Google's billing system, so they can\nbe used to filter, or break down billing charges by team, component,\nenvironment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n\n&lt;p&gt;Cloud Run API v2 does not support labels with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system labels in v1 now have a\ncorresponding field in v2 Job.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4;</code>",
      :setter-doc
        "<pre>\nUnstructured key value map that can be used to organize and categorize\nobjects.\nUser-provided labels are shared with Google's billing system, so they can\nbe used to filter, or break down billing charges by team, component,\nenvironment, state, etc. For more information, visit\nhttps://cloud.google.com/resource-manager/docs/creating-managing-labels or\nhttps://cloud.google.com/run/docs/configuring/labels.\n\n&lt;p&gt;Cloud Run API v2 does not support labels with `run.googleapis.com`,\n`cloud.googleapis.com`, `serving.knative.dev`, or `autoscaling.knative.dev`\nnamespaces, and they will be rejected. All system labels in v1 now have a\ncorresponding field in v2 Job.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4;</code>"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:lastModifier
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Email address of the last authenticated modifier.\n</pre>\n\n<code>string last_modifier = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The lastModifier."}
     [:string {:min 1, :gen/max 1}]]
    [:latestCreatedExecution
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Name of the last created execution.\n</pre>\n\n<code>\n.google.cloud.run.v2.ExecutionReference latest_created_execution = 22 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The latestCreatedExecution."}
     :gcp.run.v2/ExecutionReference]
    [:launchStage
     {:optional true,
      :getter-doc
        "<pre>\nThe launch stage as defined by [Google Cloud Platform\nLaunch Stages](https://cloud.google.com/terms/launch-stages).\nCloud Run supports `ALPHA`, `BETA`, and `GA`. If no value is specified, GA\nis assumed.\nSet the launch stage to a preview stage on input to allow use of preview\nfeatures in that stage. On read (or output), describes whether the resource\nuses preview features.\n\nFor example, if ALPHA is provided as input, but only BETA and GA-level\nfeatures are used, this field will be BETA on output.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 14;</code>\n\n@return The launchStage.",
      :setter-doc
        "<pre>\nThe launch stage as defined by [Google Cloud Platform\nLaunch Stages](https://cloud.google.com/terms/launch-stages).\nCloud Run supports `ALPHA`, `BETA`, and `GA`. If no value is specified, GA\nis assumed.\nSet the launch stage to a preview stage on input to allow use of preview\nfeatures in that stage. On read (or output), describes whether the resource\nuses preview features.\n\nFor example, if ALPHA is provided as input, but only BETA and GA-level\nfeatures are used, this field will be BETA on output.\n</pre>\n\n<code>.google.api.LaunchStage launch_stage = 14;</code>\n\n@param value The launchStage to set.\n@return This builder for chaining."}
     [:enum {:closed true} "LAUNCH_STAGE_UNSPECIFIED" "UNIMPLEMENTED"
      "PRELAUNCH" "EARLY_ACCESS" "ALPHA" "BETA" "GA" "DEPRECATED"]]
    [:name
     {:optional true,
      :getter-doc
        "<pre>\nThe fully qualified name of this Job.\n\nFormat:\nprojects/{project}/locations/{location}/jobs/{job}\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nThe fully qualified name of this Job.\n\nFormat:\nprojects/{project}/locations/{location}/jobs/{job}\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:observedGeneration
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The generation of this Job. See comments in `reconciling` for\nadditional information on reconciliation process in Cloud Run.\n</pre>\n\n<code>int64 observed_generation = 17 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The observedGeneration."}
     :i64]
    [:reconciling
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Returns true if the Job is currently being acted upon by the\nsystem to bring it into the desired state.\n\nWhen a new Job is created, or an existing one is updated, Cloud Run\nwill asynchronously perform all necessary steps to bring the Job to the\ndesired state. This process is called reconciliation.\nWhile reconciliation is in process, `observed_generation` and\n`latest_succeeded_execution`, will have transient values that might\nmismatch the intended state: Once reconciliation is over (and this field is\nfalse), there are two possible outcomes: reconciliation succeeded and the\nstate matches the Job, or there was an error,  and reconciliation failed.\nThis state can be found in `terminal_condition.state`.\n\nIf reconciliation succeeded, the following fields will match:\n`observed_generation` and `generation`, `latest_succeeded_execution` and\n`latest_created_execution`.\n\nIf reconciliation failed, `observed_generation` and\n`latest_succeeded_execution` will have the state of the last succeeded\nexecution or empty for newly created Job. Additional information on the\nfailure can be found in `terminal_condition` and `conditions`.\n</pre>\n\n<code>bool reconciling = 23 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The reconciling."}
     :boolean]
    [:runExecutionToken
     {:optional true,
      :getter-doc
        "<pre>\nA unique string used as a suffix for creating a new execution. The Job\nwill become ready when the execution is successfully completed.\nThe sum of job name and token length must be fewer than 63 characters.\n</pre>\n\n<code>string run_execution_token = 27;</code>\n\n@return The runExecutionToken.",
      :setter-doc
        "<pre>\nA unique string used as a suffix for creating a new execution. The Job\nwill become ready when the execution is successfully completed.\nThe sum of job name and token length must be fewer than 63 characters.\n</pre>\n\n<code>string run_execution_token = 27;</code>\n\n@param value The runExecutionToken to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:satisfiesPzs
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Reserved for future use.\n</pre>\n\n<code>bool satisfies_pzs = 25 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The satisfiesPzs."}
     :boolean]
    [:startExecutionToken
     {:optional true,
      :getter-doc
        "<pre>\nA unique string used as a suffix creating a new execution. The Job will\nbecome ready when the execution is successfully started.\nThe sum of job name and token length must be fewer than 63 characters.\n</pre>\n\n<code>string start_execution_token = 26;</code>\n\n@return The startExecutionToken.",
      :setter-doc
        "<pre>\nA unique string used as a suffix creating a new execution. The Job will\nbecome ready when the execution is successfully started.\nThe sum of job name and token length must be fewer than 63 characters.\n</pre>\n\n<code>string start_execution_token = 26;</code>\n\n@param value The startExecutionToken to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:template
     {:getter-doc
        "<pre>\nRequired. The template used to create executions for this Job.\n</pre>\n\n<code>\n.google.cloud.run.v2.ExecutionTemplate template = 16 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The template.",
      :setter-doc
        "<pre>\nRequired. The template used to create executions for this Job.\n</pre>\n\n<code>\n.google.cloud.run.v2.ExecutionTemplate template = 16 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
     :gcp.run.v2/ExecutionTemplate]
    [:terminalCondition
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The Condition of this Job, containing its readiness status,\nand detailed error information in case it did not reach the desired state.\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition terminal_condition = 18 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The terminalCondition."}
     :gcp.run.v2/Condition]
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
        "<pre>\nOutput only. The last-modified time.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:runExecutionToken :startExecutionToken}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:runExecutionToken :startExecutionToken}))
                 1)))]])

(global/include-registry! "gcp.run.v2.Job"
                          {:gcp.run.v2/Job schema,
                           :gcp.run.v2/Job.CreateExecutionCase
                             CreateExecutionCase-schema})