;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TaskTemplate
  {:doc
     "<pre>\nTaskTemplate describes the data a task should have when created\nfrom a template.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TaskTemplate}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.TaskTemplate"
   :gcp.dev/certification
     {:base-seed 1798637209117
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637209117 :standard 1798637209118 :stress 1798637209119}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:49.303680849Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get int let
                   mapv not= seq some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.Container :as Container]
            [gcp.run.v2.NodeSelector :as NodeSelector]
            [gcp.run.v2.SandboxConfiguration :as SandboxConfiguration]
            [gcp.run.v2.Volume :as Volume]
            [gcp.run.v2.VpcAccess :as VpcAccess]
            [gcp.run.v2.WorkloadIdentityConfig :as WorkloadIdentityConfig])
  (:import [com.google.cloud.run.v2 ExecutionEnvironment TaskTemplate
            TaskTemplate$Builder TaskTemplate$RetriesCase]
           [com.google.protobuf Duration]))

(declare from-edn to-edn RetriesCase-from-edn RetriesCase-to-edn)

(def RetriesCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/TaskTemplate.RetriesCase} "MAX_RETRIES"
   "RETRIES_NOT_SET"])

(defn ^TaskTemplate from-edn
  [arg]
  (global/strict! :gcp.run.v2/TaskTemplate arg :from-edn)
  (let [builder (TaskTemplate/newBuilder)]
    (when (seq (get arg :containers))
      (.addAllContainers builder
                         (mapv Container/from-edn (get arg :containers))))
    (when (some? (get arg :encryptionKey))
      (.setEncryptionKey builder (get arg :encryptionKey)))
    (when (some? (get arg :executionEnvironment))
      (.setExecutionEnvironment builder
                                (ExecutionEnvironment/valueOf
                                  (get arg :executionEnvironment))))
    (when (some? (get arg :gpuZonalRedundancyDisabled))
      (.setGpuZonalRedundancyDisabled builder
                                      (get arg :gpuZonalRedundancyDisabled)))
    (when (some? (get arg :nodeSelector))
      (.setNodeSelector builder
                        (NodeSelector/from-edn (get arg :nodeSelector))))
    (when (some? (get arg :sandboxes))
      (.setSandboxes builder
                     (SandboxConfiguration/from-edn (get arg :sandboxes))))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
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
    (cond (contains? arg :maxRetries)
            (.setMaxRetries builder (int (get arg :maxRetries))))
    (.build builder)))

(defn to-edn
  [^TaskTemplate arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (seq (.getContainersList arg))
                            (assoc :containers
                              (mapv Container/to-edn (.getContainersList arg)))
                          (some->> (.getEncryptionKey arg)
                                   (not= ""))
                            (assoc :encryptionKey (.getEncryptionKey arg))
                          (.getExecutionEnvironment arg)
                            (assoc :executionEnvironment
                              (.name (.getExecutionEnvironment arg)))
                          (.hasGpuZonalRedundancyDisabled arg)
                            (assoc :gpuZonalRedundancyDisabled
                              (.getGpuZonalRedundancyDisabled arg))
                          (.hasNodeSelector arg) (assoc :nodeSelector
                                                   (NodeSelector/to-edn
                                                     (.getNodeSelector arg)))
                          (.hasSandboxes arg) (assoc :sandboxes
                                                (SandboxConfiguration/to-edn
                                                  (.getSandboxes arg)))
                          (some->> (.getServiceAccount arg)
                                   (not= ""))
                            (assoc :serviceAccount (.getServiceAccount arg))
                          (.hasTimeout arg) (assoc :timeout
                                              (protobuf/Duration-to-edn
                                                (.getTimeout arg)))
                          (seq (.getVolumesList arg))
                            (assoc :volumes
                              (mapv Volume/to-edn (.getVolumesList arg)))
                          (.hasVpcAccess arg) (assoc :vpcAccess
                                                (VpcAccess/to-edn (.getVpcAccess
                                                                    arg)))
                          (.hasWorkloadIdentityConfig arg)
                            (assoc :workloadIdentityConfig
                              (WorkloadIdentityConfig/to-edn
                                (.getWorkloadIdentityConfig arg))))
                    res (case (.name (.getRetriesCase arg))
                          "MAX_RETRIES" (assoc res
                                          :maxRetries (.getMaxRetries arg))
                          res)]
                res)]
      (global/strict! :gcp.run.v2/TaskTemplate res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nTaskTemplate describes the data a task should have when created\nfrom a template.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TaskTemplate}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/TaskTemplate}
   [:map {:closed true}
    [:containers
     {:optional true,
      :getter-doc
        "<pre>\nHolds the single container that defines the unit of execution for this\ntask.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 1;</code>",
      :setter-doc
        "<pre>\nHolds the single container that defines the unit of execution for this\ntask.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Container containers = 1;</code>"}
     [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Container]]
    [:encryptionKey
     {:optional true,
      :getter-doc
        "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 7 [(.google.api.resource_reference) = { ... }</code>\n\n@return The encryptionKey.",
      :setter-doc
        "<pre>\nA reference to a customer managed encryption key (CMEK) to use to encrypt\nthis container image. For more information, go to\nhttps://cloud.google.com/run/docs/securing/using-cmek\n</pre>\n\n<code>string encryption_key = 7 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The encryptionKey to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:executionEnvironment
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The execution environment being used to host this Task.\n</pre>\n\n<code>\n.google.cloud.run.v2.ExecutionEnvironment execution_environment = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The executionEnvironment.",
      :setter-doc
        "<pre>\nOptional. The execution environment being used to host this Task.\n</pre>\n\n<code>\n.google.cloud.run.v2.ExecutionEnvironment execution_environment = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The executionEnvironment to set.\n@return This builder for chaining."}
     [:enum {:closed true} "EXECUTION_ENVIRONMENT_UNSPECIFIED"
      "EXECUTION_ENVIRONMENT_GEN1" "EXECUTION_ENVIRONMENT_GEN2"]]
    [:gpuZonalRedundancyDisabled
     {:optional true,
      :getter-doc
        "<pre>\nOptional. True if GPU zonal redundancy is disabled on this task template.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 12 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The gpuZonalRedundancyDisabled.",
      :setter-doc
        "<pre>\nOptional. True if GPU zonal redundancy is disabled on this task template.\n</pre>\n\n<code>\noptional bool gpu_zonal_redundancy_disabled = 12 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The gpuZonalRedundancyDisabled to set.\n@return This builder for chaining."}
     :boolean]
    [:maxRetries
     {:optional true,
      :getter-doc
        "<pre>\nNumber of retries allowed per Task, before marking this Task failed.\nDefaults to 3.\n</pre>\n\n<code>int32 max_retries = 3;</code>\n\n@return The maxRetries.",
      :setter-doc
        "<pre>\nNumber of retries allowed per Task, before marking this Task failed.\nDefaults to 3.\n</pre>\n\n<code>int32 max_retries = 3;</code>\n\n@param value The maxRetries to set.\n@return This builder for chaining."}
     :i32]
    [:nodeSelector
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The node selector for the task template.\n</pre>\n\n<code>\n.google.cloud.run.v2.NodeSelector node_selector = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The nodeSelector.",
      :setter-doc
        "<pre>\nOptional. The node selector for the task template.\n</pre>\n\n<code>\n.google.cloud.run.v2.NodeSelector node_selector = 11 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.run.v2/NodeSelector]
    [:sandboxes
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Configuration for sandboxes.\n</pre>\n\n<code>\n.google.cloud.run.v2.SandboxConfiguration sandboxes = 15 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The sandboxes.",
      :setter-doc
        "<pre>\nOptional. Configuration for sandboxes.\n</pre>\n\n<code>\n.google.cloud.run.v2.SandboxConfiguration sandboxes = 15 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.run.v2/SandboxConfiguration]
    [:serviceAccount
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Email address of the IAM service account associated with the Task\nof a Job. The service account represents the identity of the running task,\nand determines what permissions the task has. If not provided, the task\nwill use the project's default service account.\n</pre>\n\n<code>string service_account = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The serviceAccount.",
      :setter-doc
        "<pre>\nOptional. Email address of the IAM service account associated with the Task\nof a Job. The service account represents the identity of the running task,\nand determines what permissions the task has. If not provided, the task\nwill use the project's default service account.\n</pre>\n\n<code>string service_account = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The serviceAccount to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:timeout
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Max allowed time duration the Task may be active before the\nsystem will actively try to mark it failed and kill associated containers.\nThis applies per attempt of a task, meaning each retry can run for the full\ntimeout. Defaults to 600 seconds.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The timeout.",
      :setter-doc
        "<pre>\nOptional. Max allowed time duration the Task may be active before the\nsystem will actively try to mark it failed and kill associated containers.\nThis applies per attempt of a task, meaning each retry can run for the full\ntimeout. Defaults to 600 seconds.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 4 [(.google.api.field_behavior) = OPTIONAL];</code>"}
     :gcp.foreign.com.google.protobuf/Duration]
    [:volumes
     {:optional true,
      :getter-doc
        "<pre>\nOptional. A list of Volumes to make available to containers.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Volume volumes = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
      :setter-doc
        "<pre>\nOptional. A list of Volumes to make available to containers.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.Volume volumes = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Volume]]
    [:vpcAccess
     {:optional true,
      :getter-doc
        "<pre>\nOptional. VPC Access configuration to use for this Task. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>.google.cloud.run.v2.VpcAccess vpc_access = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The vpcAccess.",
      :setter-doc
        "<pre>\nOptional. VPC Access configuration to use for this Task. For more\ninformation, visit\nhttps://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\n<code>\n.google.cloud.run.v2.VpcAccess vpc_access = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.run.v2/VpcAccess]
    [:workloadIdentityConfig
     {:optional true,
      :getter-doc
        "<pre>\nOptional. The Task's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 13 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The workloadIdentityConfig.",
      :setter-doc
        "<pre>\nOptional. The Task's workload identity settings.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkloadIdentityConfig workload_identity_config = 13 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.run.v2/WorkloadIdentityConfig]]
   [:fn {:error/message "Only one of these keys may be present: #{:maxRetries}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:maxRetries})) 1)))]])

(global/include-registry! "gcp.run.v2.TaskTemplate"
                          {:gcp.run.v2/TaskTemplate schema,
                           :gcp.run.v2/TaskTemplate.RetriesCase
                             RetriesCase-schema})