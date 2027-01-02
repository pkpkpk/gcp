;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxState
  {:doc "Output only. The runtime state of the SandboxEnvironment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.SandboxState"
   :gcp.dev/certification
     {:base-seed 1798888672522
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672522 :standard 1798888672523 :stress 1798888672524}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.524697474Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types SandboxState
            SandboxState$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for SandboxState.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/SandboxState.Known} "STATE_UNSPECIFIED"
   "STATE_PROVISIONING" "STATE_RUNNING" "STATE_DEPROVISIONING"
   "STATE_TERMINATED" "STATE_DELETED" "STATE_PAUSED" "STATE_PAUSING"
   "STATE_RESUMING" "STATE_STOPPING" "SANDBOX_STATE_UNSPECIFIED"])

(defn ^SandboxState from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxState arg :from-edn)
  (SandboxState. arg))

(defn to-edn
  [^SandboxState arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/SandboxState res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Output only. The runtime state of the SandboxEnvironment.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/SandboxState} "STATE_UNSPECIFIED"
   "STATE_PROVISIONING" "STATE_RUNNING" "STATE_DEPROVISIONING"
   "STATE_TERMINATED" "STATE_DELETED" "STATE_PAUSED" "STATE_PAUSING"
   "STATE_RESUMING" "STATE_STOPPING" "SANDBOX_STATE_UNSPECIFIED"])

(global/include-registry! "gcp.agentplatform.types.SandboxState"
                          {:gcp.agentplatform.types/SandboxState schema,
                           :gcp.agentplatform.types/SandboxState.Known
                             Known-schema})