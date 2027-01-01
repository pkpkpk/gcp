;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Container
  {:doc
     "<pre>\nA single application container.\nThis specifies both the container to run, the command to run in the container\nand the arguments to supply to it.\nNote that additional arguments can be supplied by the system to the container\nat runtime.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Container}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Container"
   :gcp.dev/certification
     {:base-seed 1798637206910
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206910 :standard 1798637206911 :stress 1798637206912}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.046161260Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.BuildInfo :as BuildInfo]
            [gcp.run.v2.ContainerPort :as ContainerPort]
            [gcp.run.v2.EnvVar :as EnvVar]
            [gcp.run.v2.Probe :as Probe]
            [gcp.run.v2.ResourceRequirements :as ResourceRequirements]
            [gcp.run.v2.SourceCode :as SourceCode]
            [gcp.run.v2.VolumeMount :as VolumeMount])
  (:import [com.google.cloud.run.v2 Container Container$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^Container from-edn
  [arg]
  (global/strict! :gcp.run.v2/Container arg :from-edn)
  (let [builder (Container/newBuilder)]
    (when (seq (get arg :args)) (.addAllArgs builder (seq (get arg :args))))
    (when (some? (get arg :baseImageUri))
      (.setBaseImageUri builder (get arg :baseImageUri)))
    (when (some? (get arg :buildInfo))
      (.setBuildInfo builder (BuildInfo/from-edn (get arg :buildInfo))))
    (when (seq (get arg :command))
      (.addAllCommand builder (seq (get arg :command))))
    (when (seq (get arg :dependsOn))
      (.addAllDependsOn builder (seq (get arg :dependsOn))))
    (when (seq (get arg :env))
      (.addAllEnv builder (mapv EnvVar/from-edn (get arg :env))))
    (when (some? (get arg :image)) (.setImage builder (get arg :image)))
    (when (some? (get arg :livenessProbe))
      (.setLivenessProbe builder (Probe/from-edn (get arg :livenessProbe))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :ports))
      (.addAllPorts builder (mapv ContainerPort/from-edn (get arg :ports))))
    (when (some? (get arg :readinessProbe))
      (.setReadinessProbe builder (Probe/from-edn (get arg :readinessProbe))))
    (when (some? (get arg :resources))
      (.setResources builder
                     (ResourceRequirements/from-edn (get arg :resources))))
    (when (some? (get arg :sandboxLauncher))
      (.setSandboxLauncher builder (get arg :sandboxLauncher)))
    (when (some? (get arg :sourceCode))
      (.setSourceCode builder (SourceCode/from-edn (get arg :sourceCode))))
    (when (some? (get arg :startupProbe))
      (.setStartupProbe builder (Probe/from-edn (get arg :startupProbe))))
    (when (seq (get arg :volumeMounts))
      (.addAllVolumeMounts builder
                           (mapv VolumeMount/from-edn (get arg :volumeMounts))))
    (when (some? (get arg :workingDir))
      (.setWorkingDir builder (get arg :workingDir)))
    (.build builder)))

(defn to-edn
  [^Container arg]
  (when arg
    (let [res
            (cond-> {:image (.getImage arg)}
              (seq (.getArgsList arg)) (assoc :args
                                         (protobuf/ProtocolStringList-to-edn
                                           (.getArgsList arg)))
              (some->> (.getBaseImageUri arg)
                       (not= ""))
                (assoc :baseImageUri (.getBaseImageUri arg))
              (.hasBuildInfo arg) (assoc :buildInfo
                                    (BuildInfo/to-edn (.getBuildInfo arg)))
              (seq (.getCommandList arg)) (assoc :command
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getCommandList arg)))
              (seq (.getDependsOnList arg))
                (assoc :dependsOn
                  (protobuf/ProtocolStringList-to-edn (.getDependsOnList arg)))
              (seq (.getEnvList arg)) (assoc :env
                                        (mapv EnvVar/to-edn (.getEnvList arg)))
              (.hasLivenessProbe arg) (assoc :livenessProbe
                                        (Probe/to-edn (.getLivenessProbe arg)))
              (some->> (.getName arg)
                       (not= ""))
                (assoc :name (.getName arg))
              (seq (.getPortsList arg))
                (assoc :ports (mapv ContainerPort/to-edn (.getPortsList arg)))
              (.hasReadinessProbe arg)
                (assoc :readinessProbe (Probe/to-edn (.getReadinessProbe arg)))
              (.hasResources arg) (assoc :resources
                                    (ResourceRequirements/to-edn (.getResources
                                                                   arg)))
              (.hasSandboxLauncher arg) (assoc :sandboxLauncher
                                          (.getSandboxLauncher arg))
              (.hasSourceCode arg) (assoc :sourceCode
                                     (SourceCode/to-edn (.getSourceCode arg)))
              (.hasStartupProbe arg) (assoc :startupProbe
                                       (Probe/to-edn (.getStartupProbe arg)))
              (seq (.getVolumeMountsList arg)) (assoc :volumeMounts
                                                 (mapv VolumeMount/to-edn
                                                   (.getVolumeMountsList arg)))
              (some->> (.getWorkingDir arg)
                       (not= ""))
                (assoc :workingDir (.getWorkingDir arg)))]
      (global/strict! :gcp.run.v2/Container res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA single application container.\nThis specifies both the container to run, the command to run in the container\nand the arguments to supply to it.\nNote that additional arguments can be supplied by the system to the container\nat runtime.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Container}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Container}
   [:args
    {:optional true,
     :getter-doc
       "<pre>\nArguments to the entrypoint.\nThe docker image's CMD is used if this is not provided.\n</pre>\n\n<code>repeated string args = 4;</code>\n\n@return A list containing the args.",
     :setter-doc
       "<pre>\nArguments to the entrypoint.\nThe docker image's CMD is used if this is not provided.\n</pre>\n\n<code>repeated string args = 4;</code>\n\n@param values The args to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:baseImageUri
    {:optional true,
     :getter-doc
       "<pre>\nBase image for this container. Only supported for services. If set, it\nindicates that the service is enrolled into automatic base image update.\n</pre>\n\n<code>string base_image_uri = 13;</code>\n\n@return The baseImageUri.",
     :setter-doc
       "<pre>\nBase image for this container. Only supported for services. If set, it\nindicates that the service is enrolled into automatic base image update.\n</pre>\n\n<code>string base_image_uri = 13;</code>\n\n@param value The baseImageUri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:buildInfo
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The build info of the container image.\n</pre>\n\n<code>\n.google.cloud.run.v2.BuildInfo build_info = 15 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The buildInfo."}
    :gcp.run.v2/BuildInfo]
   [:command
    {:optional true,
     :getter-doc
       "<pre>\nEntrypoint array. Not executed within a shell.\nThe docker image's ENTRYPOINT is used if this is not provided.\n</pre>\n\n<code>repeated string command = 3;</code>\n\n@return A list containing the command.",
     :setter-doc
       "<pre>\nEntrypoint array. Not executed within a shell.\nThe docker image's ENTRYPOINT is used if this is not provided.\n</pre>\n\n<code>repeated string command = 3;</code>\n\n@param values The command to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:dependsOn
    {:optional true,
     :getter-doc
       "<pre>\nNames of the containers that must start before this container.\n</pre>\n\n<code>repeated string depends_on = 12;</code>\n\n@return A list containing the dependsOn.",
     :setter-doc
       "<pre>\nNames of the containers that must start before this container.\n</pre>\n\n<code>repeated string depends_on = 12;</code>\n\n@param values The dependsOn to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:env
    {:optional true,
     :getter-doc
       "<pre>\nList of environment variables to set in the container.\n</pre>\n\n<code>repeated .google.cloud.run.v2.EnvVar env = 5;</code>",
     :setter-doc
       "<pre>\nList of environment variables to set in the container.\n</pre>\n\n<code>repeated .google.cloud.run.v2.EnvVar env = 5;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/EnvVar]]
   [:image
    {:getter-doc
       "<pre>\nRequired. Name of the container image in Dockerhub, Google Artifact\nRegistry, or Google Container Registry. If the host is not provided,\nDockerhub is assumed.\n</pre>\n\n<code>string image = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The image.",
     :setter-doc
       "<pre>\nRequired. Name of the container image in Dockerhub, Google Artifact\nRegistry, or Google Container Registry. If the host is not provided,\nDockerhub is assumed.\n</pre>\n\n<code>string image = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The image to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:livenessProbe
    {:optional true,
     :getter-doc
       "<pre>\nPeriodic probe of container liveness.\nContainer will be restarted if the probe fails.\n</pre>\n\n<code>.google.cloud.run.v2.Probe liveness_probe = 10;</code>\n\n@return The livenessProbe.",
     :setter-doc
       "<pre>\nPeriodic probe of container liveness.\nContainer will be restarted if the probe fails.\n</pre>\n\n<code>.google.cloud.run.v2.Probe liveness_probe = 10;</code>"}
    :gcp.run.v2/Probe]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nName of the container specified as a DNS_LABEL (RFC 1123).\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nName of the container specified as a DNS_LABEL (RFC 1123).\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:ports
    {:optional true,
     :getter-doc
       "<pre>\nList of ports to expose from the container. Only a single port can be\nspecified. The specified ports must be listening on all interfaces\n(0.0.0.0) within the container to be accessible.\n\nIf omitted, a port number will be chosen and passed to the container\nthrough the PORT environment variable for the container to listen on.\n</pre>\n\n<code>repeated .google.cloud.run.v2.ContainerPort ports = 7;</code>",
     :setter-doc
       "<pre>\nList of ports to expose from the container. Only a single port can be\nspecified. The specified ports must be listening on all interfaces\n(0.0.0.0) within the container to be accessible.\n\nIf omitted, a port number will be chosen and passed to the container\nthrough the PORT environment variable for the container to listen on.\n</pre>\n\n<code>repeated .google.cloud.run.v2.ContainerPort ports = 7;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/ContainerPort]]
   [:readinessProbe
    {:optional true,
     :getter-doc
       "<pre>\nReadiness probe to be used for health checks.\n</pre>\n\n<code>.google.cloud.run.v2.Probe readiness_probe = 14;</code>\n\n@return The readinessProbe.",
     :setter-doc
       "<pre>\nReadiness probe to be used for health checks.\n</pre>\n\n<code>.google.cloud.run.v2.Probe readiness_probe = 14;</code>"}
    :gcp.run.v2/Probe]
   [:resources
    {:optional true,
     :getter-doc
       "<pre>\nCompute Resource requirements by this container.\n</pre>\n\n<code>.google.cloud.run.v2.ResourceRequirements resources = 6;</code>\n\n@return The resources.",
     :setter-doc
       "<pre>\nCompute Resource requirements by this container.\n</pre>\n\n<code>.google.cloud.run.v2.ResourceRequirements resources = 6;</code>"}
    :gcp.run.v2/ResourceRequirements]
   [:sandboxLauncher
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Indicates that this container can act as a sandbox supervisor and\nlaunch sandboxes.\n</pre>\n\n<code>optional bool sandbox_launcher = 22 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The sandboxLauncher.",
     :setter-doc
       "<pre>\nOptional. Indicates that this container can act as a sandbox supervisor and\nlaunch sandboxes.\n</pre>\n\n<code>optional bool sandbox_launcher = 22 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The sandboxLauncher to set.\n@return This builder for chaining."}
    :boolean]
   [:sourceCode
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Location of the source. This field is only supported in Cloud Run\nService.\n</pre>\n\n<code>\n.google.cloud.run.v2.SourceCode source_code = 17 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The sourceCode.",
     :setter-doc
       "<pre>\nOptional. Location of the source. This field is only supported in Cloud Run\nService.\n</pre>\n\n<code>\n.google.cloud.run.v2.SourceCode source_code = 17 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/SourceCode]
   [:startupProbe
    {:optional true,
     :getter-doc
       "<pre>\nStartup probe of application within the container.\nAll other probes are disabled if a startup probe is provided, until it\nsucceeds. Container will not be added to service endpoints if the probe\nfails.\n</pre>\n\n<code>.google.cloud.run.v2.Probe startup_probe = 11;</code>\n\n@return The startupProbe.",
     :setter-doc
       "<pre>\nStartup probe of application within the container.\nAll other probes are disabled if a startup probe is provided, until it\nsucceeds. Container will not be added to service endpoints if the probe\nfails.\n</pre>\n\n<code>.google.cloud.run.v2.Probe startup_probe = 11;</code>"}
    :gcp.run.v2/Probe]
   [:volumeMounts
    {:optional true,
     :getter-doc
       "<pre>\nVolume to mount into the container's filesystem.\n</pre>\n\n<code>repeated .google.cloud.run.v2.VolumeMount volume_mounts = 8;</code>",
     :setter-doc
       "<pre>\nVolume to mount into the container's filesystem.\n</pre>\n\n<code>repeated .google.cloud.run.v2.VolumeMount volume_mounts = 8;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/VolumeMount]]
   [:workingDir
    {:optional true,
     :getter-doc
       "<pre>\nContainer's working directory.\nIf not specified, the container runtime's default will be used, which\nmight be configured in the container image.\n</pre>\n\n<code>string working_dir = 9;</code>\n\n@return The workingDir.",
     :setter-doc
       "<pre>\nContainer's working directory.\nIf not specified, the container runtime's default will be used, which\nmight be configured in the container image.\n</pre>\n\n<code>string working_dir = 9;</code>\n\n@param value The workingDir to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.Container" {:gcp.run.v2/Container schema})