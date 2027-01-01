;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SandboxTemplate
  {:doc
     "<pre>\nTemplate for a single sandbox.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SandboxTemplate}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.SandboxTemplate"
   :gcp.dev/certification
     {:base-seed 1798637207151
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207151 :standard 1798637207152 :stress 1798637207153}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.188167177Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.EnvVar :as EnvVar]
            [gcp.run.v2.VolumeMount :as VolumeMount])
  (:import [com.google.cloud.run.v2 SandboxTemplate SandboxTemplate$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^SandboxTemplate from-edn
  [arg]
  (global/strict! :gcp.run.v2/SandboxTemplate arg :from-edn)
  (let [builder (SandboxTemplate/newBuilder)]
    (when (seq (get arg :args)) (.addAllArgs builder (seq (get arg :args))))
    (when (seq (get arg :command))
      (.addAllCommand builder (seq (get arg :command))))
    (when (seq (get arg :env))
      (.addAllEnv builder (mapv EnvVar/from-edn (get arg :env))))
    (when (some? (get arg :image)) (.setImage builder (get arg :image)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :volumeMounts))
      (.addAllVolumeMounts builder
                           (mapv VolumeMount/from-edn (get arg :volumeMounts))))
    (when (some? (get arg :workingDir))
      (.setWorkingDir builder (get arg :workingDir)))
    (.build builder)))

(defn to-edn
  [^SandboxTemplate arg]
  (when arg
    (let [res (cond-> {:image (.getImage arg), :name (.getName arg)}
                (seq (.getArgsList arg)) (assoc :args
                                           (protobuf/ProtocolStringList-to-edn
                                             (.getArgsList arg)))
                (seq (.getCommandList arg))
                  (assoc :command
                    (protobuf/ProtocolStringList-to-edn (.getCommandList arg)))
                (seq (.getEnvList arg))
                  (assoc :env (mapv EnvVar/to-edn (.getEnvList arg)))
                (seq (.getVolumeMountsList arg))
                  (assoc :volumeMounts
                    (mapv VolumeMount/to-edn (.getVolumeMountsList arg)))
                (some->> (.getWorkingDir arg)
                         (not= ""))
                  (assoc :workingDir (.getWorkingDir arg)))]
      (global/strict! :gcp.run.v2/SandboxTemplate res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nTemplate for a single sandbox.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SandboxTemplate}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SandboxTemplate}
   [:args
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Arguments to the entrypoint.\nThe docker image's CMD is used if this is not provided.\n</pre>\n\n<code>repeated string args = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return A list containing the args.",
     :setter-doc
       "<pre>\nOptional. Arguments to the entrypoint.\nThe docker image's CMD is used if this is not provided.\n</pre>\n\n<code>repeated string args = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param values The args to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:command
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Entrypoint array. Not executed within a shell.\nThe docker image's ENTRYPOINT is used if this is not provided.\n</pre>\n\n<code>repeated string command = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return A list containing the command.",
     :setter-doc
       "<pre>\nOptional. Entrypoint array. Not executed within a shell.\nThe docker image's ENTRYPOINT is used if this is not provided.\n</pre>\n\n<code>repeated string command = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param values The command to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:env
    {:optional true,
     :getter-doc
       "<pre>\nOptional. List of environment variables to set in the sandbox.\n</pre>\n\n<code>repeated .google.cloud.run.v2.EnvVar env = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. List of environment variables to set in the sandbox.\n</pre>\n\n<code>repeated .google.cloud.run.v2.EnvVar env = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/EnvVar]]
   [:image
    {:getter-doc
       "<pre>\nRequired. Name of the container image in Dockerhub or Artifact Registry. If\nthe host is not provided, Dockerhub is assumed.\n</pre>\n\n<code>string image = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The image.",
     :setter-doc
       "<pre>\nRequired. Name of the container image in Dockerhub or Artifact Registry. If\nthe host is not provided, Dockerhub is assumed.\n</pre>\n\n<code>string image = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The image to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. Name of the sandbox specified as a DNS_LABEL (RFC 1123).\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. Name of the sandbox specified as a DNS_LABEL (RFC 1123).\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:volumeMounts
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Volume to mount into the container's filesystem.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.VolumeMount volume_mounts = 7 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Volume to mount into the container's filesystem.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.VolumeMount volume_mounts = 7 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/VolumeMount]]
   [:workingDir
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Container's working directory.\nIf not specified, the container runtime's default will be used, which\nmight be configured in the container image.\n</pre>\n\n<code>string working_dir = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The workingDir.",
     :setter-doc
       "<pre>\nOptional. Container's working directory.\nIf not specified, the container runtime's default will be used, which\nmight be configured in the container image.\n</pre>\n\n<code>string working_dir = 8 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The workingDir to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.SandboxTemplate"
                          {:gcp.run.v2/SandboxTemplate schema})