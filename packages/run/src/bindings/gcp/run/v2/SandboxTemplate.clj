;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SandboxTemplate
  {:doc
     "Template for a single sandbox.\n\nProtobuf type `google.cloud.run.v2.SandboxTemplate`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.SandboxTemplate"
   :gcp.dev/certification
     {:base-seed 1798842881659
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881659 :standard 1798842881660 :stress 1798842881661}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.701992056Z"}}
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
      "Template for a single sandbox.\n\nProtobuf type `google.cloud.run.v2.SandboxTemplate`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SandboxTemplate}
   [:args
    {:optional true,
     :doc
       "Optional. Arguments to the entrypoint.\nThe docker image's CMD is used if this is not provided.\n\n`repeated string args = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:command
    {:optional true,
     :doc
       "Optional. Entrypoint array. Not executed within a shell.\nThe docker image's ENTRYPOINT is used if this is not provided.\n\n`repeated string command = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:env
    {:optional true,
     :doc
       "Optional. List of environment variables to set in the sandbox.\n\n`repeated .google.cloud.run.v2.EnvVar env = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/EnvVar]]
   [:image
    {:doc
       "Required. Name of the container image in Dockerhub or Artifact Registry. If\nthe host is not provided, Dockerhub is assumed.\n\n`string image = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. Name of the sandbox specified as a DNS_LABEL (RFC 1123).\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:volumeMounts
    {:optional true,
     :doc
       "Optional. Volume to mount into the container's filesystem.\n\n`repeated .google.cloud.run.v2.VolumeMount volume_mounts = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/VolumeMount]]
   [:workingDir
    {:optional true,
     :doc
       "Optional. Container's working directory.\nIf not specified, the container runtime's default will be used, which\nmight be configured in the container image.\n\n`string working_dir = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.SandboxTemplate"
                          {:gcp.run.v2/SandboxTemplate schema})