;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.RunJobRequest
  {:doc
     "<pre>\nRequest message to create a new Execution of a Job.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RunJobRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.RunJobRequest"
   :gcp.dev/certification
     {:base-seed 1798637216377
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637216377 :standard 1798637216378 :stress 1798637216379}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:56.392033967Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv not= seq some->>
                   some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.EnvVar :as EnvVar])
  (:import [com.google.cloud.run.v2 RunJobRequest RunJobRequest$Builder
            RunJobRequest$Overrides RunJobRequest$Overrides$Builder
            RunJobRequest$Overrides$ContainerOverride
            RunJobRequest$Overrides$ContainerOverride$Builder]
           [com.google.protobuf Duration ProtocolStringList]))

(declare from-edn
         to-edn
         Overrides$ContainerOverride-from-edn
         Overrides$ContainerOverride-to-edn
         Overrides-from-edn
         Overrides-to-edn)

(defn
  ^RunJobRequest$Overrides$ContainerOverride Overrides$ContainerOverride-from-edn
  [arg]
  (let [builder (RunJobRequest$Overrides$ContainerOverride/newBuilder)]
    (when (seq (get arg :args)) (.addAllArgs builder (seq (get arg :args))))
    (when (some? (get arg :clearArgs))
      (.setClearArgs builder (get arg :clearArgs)))
    (when (seq (get arg :env))
      (.addAllEnv builder (mapv EnvVar/from-edn (get arg :env))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn
  Overrides$ContainerOverride-to-edn
  [^RunJobRequest$Overrides$ContainerOverride arg]
  (when arg
    (cond-> {}
      (seq (.getArgsList arg))
        (assoc :args (protobuf/ProtocolStringList-to-edn (.getArgsList arg)))
      (.getClearArgs arg) (assoc :clearArgs (.getClearArgs arg))
      (seq (.getEnvList arg)) (assoc :env
                                (mapv EnvVar/to-edn (.getEnvList arg)))
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg)))))

(def Overrides$ContainerOverride-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nPer-container override specification.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RunJobRequest.Overrides.ContainerOverride}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/RunJobRequest.Overrides.ContainerOverride}
   [:args
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Arguments to the entrypoint. Will replace existing args for\noverride.\n</pre>\n\n<code>repeated string args = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return A list containing the args.",
     :setter-doc
       "<pre>\nOptional. Arguments to the entrypoint. Will replace existing args for\noverride.\n</pre>\n\n<code>repeated string args = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param values The args to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:clearArgs
    {:optional true,
     :getter-doc
       "<pre>\nOptional. True if the intention is to clear out existing args list.\n</pre>\n\n<code>bool clear_args = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The clearArgs.",
     :setter-doc
       "<pre>\nOptional. True if the intention is to clear out existing args list.\n</pre>\n\n<code>bool clear_args = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The clearArgs to set.\n@return This builder for chaining."}
    :boolean]
   [:env
    {:optional true,
     :getter-doc
       "<pre>\nList of environment variables to set in the container. Will be merged\nwith existing env for override.\n</pre>\n\n<code>repeated .google.cloud.run.v2.EnvVar env = 3;</code>",
     :setter-doc
       "<pre>\nList of environment variables to set in the container. Will be merged\nwith existing env for override.\n</pre>\n\n<code>repeated .google.cloud.run.v2.EnvVar env = 3;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/EnvVar]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the container specified as a DNS_LABEL.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the container specified as a DNS_LABEL.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(defn ^RunJobRequest$Overrides Overrides-from-edn
  [arg]
  (let [builder (RunJobRequest$Overrides/newBuilder)]
    (when (seq (get arg :containerOverrides))
      (.addAllContainerOverrides builder
                                 (mapv Overrides$ContainerOverride-from-edn
                                   (get arg :containerOverrides))))
    (when (some? (get arg :delayExecution))
      (.setDelayExecution builder (get arg :delayExecution)))
    (when (some? (get arg :taskCount))
      (.setTaskCount builder (int (get arg :taskCount))))
    (when (some? (get arg :timeout))
      (.setTimeout builder (protobuf/Duration-from-edn (get arg :timeout))))
    (.build builder)))

(defn Overrides-to-edn
  [^RunJobRequest$Overrides arg]
  (when arg
    (cond-> {}
      (seq (.getContainerOverridesList arg))
        (assoc :containerOverrides
          (mapv Overrides$ContainerOverride-to-edn
            (.getContainerOverridesList arg)))
      (.hasDelayExecution arg) (assoc :delayExecution (.getDelayExecution arg))
      (.getTaskCount arg) (assoc :taskCount (.getTaskCount arg))
      (.hasTimeout arg) (assoc :timeout
                          (protobuf/Duration-to-edn (.getTimeout arg))))))

(def Overrides-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRunJob Overrides that contains Execution fields to be overridden.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RunJobRequest.Overrides}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/RunJobRequest.Overrides}
   [:containerOverrides
    {:optional true,
     :getter-doc
       "<pre>\nPer container override specification.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.RunJobRequest.Overrides.ContainerOverride container_overrides = 1;\n</code>",
     :setter-doc
       "<pre>\nPer container override specification.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.RunJobRequest.Overrides.ContainerOverride container_overrides = 1;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.run.v2/RunJobRequest.Overrides.ContainerOverride]]]
   [:delayExecution
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If true, the system will start the execution within the next 12\nhours depending on available capacity.\n</pre>\n\n<code>optional bool delay_execution = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The delayExecution.",
     :setter-doc
       "<pre>\nOptional. If true, the system will start the execution within the next 12\nhours depending on available capacity.\n</pre>\n\n<code>optional bool delay_execution = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The delayExecution to set.\n@return This builder for chaining."}
    :boolean]
   [:taskCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The desired number of tasks the execution should run. Will\nreplace existing task_count value.\n</pre>\n\n<code>int32 task_count = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The taskCount.",
     :setter-doc
       "<pre>\nOptional. The desired number of tasks the execution should run. Will\nreplace existing task_count value.\n</pre>\n\n<code>int32 task_count = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The taskCount to set.\n@return This builder for chaining."}
    :i32]
   [:timeout
    {:optional true,
     :getter-doc
       "<pre>\nDuration in seconds the task may be active before the system will\nactively try to mark it failed and kill associated containers. Will\nreplace existing timeout_seconds value.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 4;</code>\n\n@return The timeout.",
     :setter-doc
       "<pre>\nDuration in seconds the task may be active before the system will\nactively try to mark it failed and kill associated containers. Will\nreplace existing timeout_seconds value.\n</pre>\n\n<code>.google.protobuf.Duration timeout = 4;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]])

(defn ^RunJobRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/RunJobRequest arg :from-edn)
  (let [builder (RunJobRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :overrides))
      (.setOverrides builder (Overrides-from-edn (get arg :overrides))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^RunJobRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.hasOverrides arg) (assoc :overrides
                                      (Overrides-to-edn (.getOverrides arg)))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/RunJobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to create a new Execution of a Job.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RunJobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/RunJobRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nA system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 3;</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nA system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 3;</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The full name of the Job.\nFormat: projects/{project}/locations/{location}/jobs/{job}, where {project}\ncan be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The full name of the Job.\nFormat: projects/{project}/locations/{location}/jobs/{job}, where {project}\ncan be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:overrides
    {:optional true,
     :getter-doc
       "<pre>\nOverrides specification for a given execution of a job. If provided,\noverrides will be applied to update the execution or task spec.\n</pre>\n\n<code>.google.cloud.run.v2.RunJobRequest.Overrides overrides = 4;</code>\n\n@return The overrides.",
     :setter-doc
       "<pre>\nOverrides specification for a given execution of a job. If provided,\noverrides will be applied to update the execution or task spec.\n</pre>\n\n<code>.google.cloud.run.v2.RunJobRequest.Overrides overrides = 4;</code>"}
    [:ref :gcp.run.v2/RunJobRequest.Overrides]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nIndicates that the request should be validated without actually\ndeleting any resources.\n</pre>\n\n<code>bool validate_only = 2;</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nIndicates that the request should be validated without actually\ndeleting any resources.\n</pre>\n\n<code>bool validate_only = 2;</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.RunJobRequest"
                          {:gcp.run.v2/RunJobRequest schema,
                           :gcp.run.v2/RunJobRequest.Overrides Overrides-schema,
                           :gcp.run.v2/RunJobRequest.Overrides.ContainerOverride
                             Overrides$ContainerOverride-schema})