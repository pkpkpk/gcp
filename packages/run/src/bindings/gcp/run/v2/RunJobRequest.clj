;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.RunJobRequest
  {:doc
     "Request message to create a new Execution of a Job.\n\nProtobuf type `google.cloud.run.v2.RunJobRequest`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.RunJobRequest"
   :gcp.dev/certification
     {:base-seed 1798842891686
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842891686 :standard 1798842891687 :stress 1798842891688}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:51.703345486Z"}}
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
      "Per-container override specification.\n\nProtobuf type `google.cloud.run.v2.RunJobRequest.Overrides.ContainerOverride`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/RunJobRequest.Overrides.ContainerOverride}
   [:args
    {:optional true,
     :doc
       "Optional. Arguments to the entrypoint. Will replace existing args for\noverride.\n\n`repeated string args = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:clearArgs
    {:optional true,
     :doc
       "Optional. True if the intention is to clear out existing args list.\n\n`bool clear_args = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:env
    {:optional true,
     :doc
       "List of environment variables to set in the container. Will be merged\nwith existing env for override.\n\n`repeated .google.cloud.run.v2.EnvVar env = 3;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/EnvVar]]
   [:name
    {:optional true,
     :doc
       "The name of the container specified as a DNS_LABEL.\n\n`string name = 1;`"}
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
      "RunJob Overrides that contains Execution fields to be overridden.\n\nProtobuf type `google.cloud.run.v2.RunJobRequest.Overrides`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/RunJobRequest.Overrides}
   [:containerOverrides
    {:optional true,
     :doc
       "Per container override specification.\n\n`repeated .google.cloud.run.v2.RunJobRequest.Overrides.ContainerOverride container_overrides = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.run.v2/RunJobRequest.Overrides.ContainerOverride]]]
   [:delayExecution
    {:optional true,
     :doc
       "Optional. If true, the system will start the execution within the next 12\nhours depending on available capacity.\n\n`optional bool delay_execution = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:taskCount
    {:optional true,
     :doc
       "Optional. The desired number of tasks the execution should run. Will\nreplace existing task_count value.\n\n`int32 task_count = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:timeout
    {:optional true,
     :doc
       "Duration in seconds the task may be active before the system will\nactively try to mark it failed and kill associated containers. Will\nreplace existing timeout_seconds value.\n\n`.google.protobuf.Duration timeout = 4;`"}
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
      "Request message to create a new Execution of a Job.\n\nProtobuf type `google.cloud.run.v2.RunJobRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/RunJobRequest}
   [:etag
    {:optional true,
     :doc
       "A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n\n`string etag = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The full name of the Job.\nFormat: projects/{project}/locations/{location}/jobs/{job}, where {project}\ncan be project id or number.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:overrides
    {:optional true,
     :doc
       "Overrides specification for a given execution of a job. If provided,\noverrides will be applied to update the execution or task spec.\n\n`.google.cloud.run.v2.RunJobRequest.Overrides overrides = 4;`"}
    [:ref :gcp.run.v2/RunJobRequest.Overrides]]
   [:validateOnly
    {:optional true,
     :doc
       "Indicates that the request should be validated without actually\ndeleting any resources.\n\n`bool validate_only = 2;`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.RunJobRequest"
                          {:gcp.run.v2/RunJobRequest schema,
                           :gcp.run.v2/RunJobRequest.Overrides Overrides-schema,
                           :gcp.run.v2/RunJobRequest.Overrides.ContainerOverride
                             Overrides$ContainerOverride-schema})