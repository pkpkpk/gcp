;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.PscAutomationState
  {:doc "Output only. The state of the PSC service automation."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.PscAutomationState"
   :gcp.dev/certification
     {:base-seed 1798888670190
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670190 :standard 1798888670191 :stress 1798888670192}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.193985799Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types PscAutomationState
            PscAutomationState$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for PscAutomationState.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/PscAutomationState.Known}
   "PSC_AUTOMATION_STATE_UNSPECIFIED" "PSC_AUTOMATION_STATE_SUCCESSFUL"
   "PSC_AUTOMATION_STATE_FAILED"])

(defn ^PscAutomationState from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/PscAutomationState arg :from-edn)
  (PscAutomationState. arg))

(defn to-edn
  [^PscAutomationState arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/PscAutomationState res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Output only. The state of the PSC service automation.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/PscAutomationState}
   "PSC_AUTOMATION_STATE_UNSPECIFIED" "PSC_AUTOMATION_STATE_SUCCESSFUL"
   "PSC_AUTOMATION_STATE_FAILED"])

(global/include-registry! "gcp.agentplatform.types.PscAutomationState"
                          {:gcp.agentplatform.types/PscAutomationState schema,
                           :gcp.agentplatform.types/PscAutomationState.Known
                             Known-schema})