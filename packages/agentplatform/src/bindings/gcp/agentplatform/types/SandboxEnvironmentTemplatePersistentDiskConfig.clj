;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplatePersistentDiskConfig
  {:doc
     "Configuration for attaching a persistent disk (PD) to each SandboxEnvironment created from this\ntemplate. A persistent disk provides durable, per-sandbox block storage whose contents survive\nacross the sandbox lifecycle events that this service supports (e.g. pause/resume), unlike\nephemeral local storage which is lost when the underlying runtime is torn down."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplatePersistentDiskConfig"
   :gcp.dev/certification
     {:base-seed 1798888670774
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670774 :standard 1798888670775 :stress 1798888670776}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.778908769Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplatePersistentDiskConfig
            SandboxEnvironmentTemplatePersistentDiskConfig$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplatePersistentDiskConfig from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplatePersistentDiskConfig
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentTemplatePersistentDiskConfig/builder)]
    (when (some? (get arg :enabled)) (.enabled builder (get arg :enabled)))
    (when (some? (get arg :mountPath))
      (.mountPath builder (get arg :mountPath)))
    (when (some? (get arg :sizeGb)) (.sizeGb builder (long (get arg :sizeGb))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplatePersistentDiskConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.enabled arg)) (assoc :enabled
                                              (when (.isPresent (.enabled arg))
                                                (.get (.enabled arg))))
                (.isPresent (.mountPath arg)) (assoc :mountPath
                                                (when (.isPresent (.mountPath
                                                                    arg))
                                                  (.get (.mountPath arg))))
                (.isPresent (.sizeGb arg)) (assoc :sizeGb
                                             (when (.isPresent (.sizeGb arg))
                                               (.get (.sizeGb arg)))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplatePersistentDiskConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for attaching a persistent disk (PD) to each SandboxEnvironment created from this\ntemplate. A persistent disk provides durable, per-sandbox block storage whose contents survive\nacross the sandbox lifecycle events that this service supports (e.g. pause/resume), unlike\nephemeral local storage which is lost when the underlying runtime is torn down.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentTemplatePersistentDiskConfig}
   [:enabled
    {:optional true,
     :doc
       "Setter for enabled.\n\nenabled: Optional. Whether a persistent disk is attached to sandboxes created from this\ntemplate. Defaults to `false`. This flag lets a template carry (and preserve) disk\nconfiguration while keeping the disk detached, so it can be toggled on later without\nre-specifying the rest of the config. When `false`, the remaining fields in this message are\nignored."}
    :boolean]
   [:mountPath
    {:optional true,
     :doc
       "Setter for mountPath.\n\nmountPath: Optional. The absolute path inside the sandbox container at which the\npersistent disk is mounted. Defaults to `/workspace` when unset. Ignored when `enabled` is\n`false`. Only writes beneath this path land on the disk. Writes elsewhere go to the\ncontainer's writable layer, which counts against the container's ephemeral storage and is\nlost when the sandbox's runtime is torn down, so this should be the directory the workload\nactually writes to. Paths that would shadow the container's system directories (for example\n`/etc`, `/proc`, or `/usr` itself) are rejected."}
    [:string {:min 1, :gen/max 1}]]
   [:sizeGb
    {:optional true,
     :doc
       "Setter for sizeGb.\n\nsizeGb: Optional. The size of the persistent disk in GB. Must be non-negative. When\n`enabled` is `true`, a positive value is required; when unset or zero while enabled, the\nservice applies a default size. Ignored when `enabled` is `false`."}
    :i64]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplatePersistentDiskConfig"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplatePersistentDiskConfig
     schema})