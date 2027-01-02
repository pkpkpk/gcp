;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Container
  {:doc
     "A single application container.\nThis specifies both the container to run, the command to run in the container\nand the arguments to supply to it.\nNote that additional arguments can be supplied by the system to the container\nat runtime.\n\nProtobuf type `google.cloud.run.v2.Container`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.Container"
   :gcp.dev/certification
     {:base-seed 1798842881403
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881403 :standard 1798842881404 :stress 1798842881405}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.533467895Z"}}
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
      "A single application container.\nThis specifies both the container to run, the command to run in the container\nand the arguments to supply to it.\nNote that additional arguments can be supplied by the system to the container\nat runtime.\n\nProtobuf type `google.cloud.run.v2.Container`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/Container}
   [:args
    {:optional true,
     :doc
       "Arguments to the entrypoint.\nThe docker image's CMD is used if this is not provided.\n\n`repeated string args = 4;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:baseImageUri
    {:optional true,
     :doc
       "Base image for this container. Only supported for services. If set, it\nindicates that the service is enrolled into automatic base image update.\n\n`string base_image_uri = 13;`"}
    [:string {:min 1, :gen/max 1}]]
   [:buildInfo
    {:optional true,
     :read-only true,
     :doc
       "Output only. The build info of the container image.\n\n`.google.cloud.run.v2.BuildInfo build_info = 15 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.run.v2/BuildInfo]
   [:command
    {:optional true,
     :doc
       "Entrypoint array. Not executed within a shell.\nThe docker image's ENTRYPOINT is used if this is not provided.\n\n`repeated string command = 3;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:dependsOn
    {:optional true,
     :doc
       "Names of the containers that must start before this container.\n\n`repeated string depends_on = 12;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:env
    {:optional true,
     :doc
       "List of environment variables to set in the container.\n\n`repeated .google.cloud.run.v2.EnvVar env = 5;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/EnvVar]]
   [:image
    {:doc
       "Required. Name of the container image in Dockerhub, Google Artifact\nRegistry, or Google Container Registry. If the host is not provided,\nDockerhub is assumed.\n\n`string image = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:livenessProbe
    {:optional true,
     :doc
       "Periodic probe of container liveness.\nContainer will be restarted if the probe fails.\n\n`.google.cloud.run.v2.Probe liveness_probe = 10;`"}
    :gcp.run.v2/Probe]
   [:name
    {:optional true,
     :doc
       "Name of the container specified as a DNS_LABEL (RFC 1123).\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:ports
    {:optional true,
     :doc
       "List of ports to expose from the container. Only a single port can be\nspecified. The specified ports must be listening on all interfaces\n(0.0.0.0) within the container to be accessible.\n\nIf omitted, a port number will be chosen and passed to the container\nthrough the PORT environment variable for the container to listen on.\n\n`repeated .google.cloud.run.v2.ContainerPort ports = 7;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/ContainerPort]]
   [:readinessProbe
    {:optional true,
     :doc
       "Readiness probe to be used for health checks.\n\n`.google.cloud.run.v2.Probe readiness_probe = 14;`"}
    :gcp.run.v2/Probe]
   [:resources
    {:optional true,
     :doc
       "Compute Resource requirements by this container.\n\n`.google.cloud.run.v2.ResourceRequirements resources = 6;`"}
    :gcp.run.v2/ResourceRequirements]
   [:sandboxLauncher
    {:optional true,
     :doc
       "Optional. Indicates that this container can act as a sandbox supervisor and\nlaunch sandboxes.\n\n`optional bool sandbox_launcher = 22 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:sourceCode
    {:optional true,
     :doc
       "Optional. Location of the source. This field is only supported in Cloud Run\nService.\n\n`.google.cloud.run.v2.SourceCode source_code = 17 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.run.v2/SourceCode]
   [:startupProbe
    {:optional true,
     :doc
       "Startup probe of application within the container.\nAll other probes are disabled if a startup probe is provided, until it\nsucceeds. Container will not be added to service endpoints if the probe\nfails.\n\n`.google.cloud.run.v2.Probe startup_probe = 11;`"}
    :gcp.run.v2/Probe]
   [:volumeMounts
    {:optional true,
     :doc
       "Volume to mount into the container's filesystem.\n\n`repeated .google.cloud.run.v2.VolumeMount volume_mounts = 8;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/VolumeMount]]
   [:workingDir
    {:optional true,
     :doc
       "Container's working directory.\nIf not specified, the container runtime's default will be used, which\nmight be configured in the container image.\n\n`string working_dir = 9;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.Container" {:gcp.run.v2/Container schema})