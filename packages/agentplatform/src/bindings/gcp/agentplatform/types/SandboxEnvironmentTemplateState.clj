;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplateState
  {:doc "Output only. The state of the sandbox environment template."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateState"
   :gcp.dev/certification
     {:base-seed 1798888670800
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670800 :standard 1798888670801 :stress 1798888670802}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.802803623Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types SandboxEnvironmentTemplateState
            SandboxEnvironmentTemplateState$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc
      "Enum representing the known values for SandboxEnvironmentTemplateState.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentTemplateState.Known}
   "UNSPECIFIED" "PROVISIONING" "ACTIVE" "DEPROVISIONING" "DELETED" "FAILED"
   "SANDBOX_ENVIRONMENT_TEMPLATE_STATE_UNSPECIFIED"])

(defn ^SandboxEnvironmentTemplateState from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxEnvironmentTemplateState
                  arg
                  :from-edn)
  (SandboxEnvironmentTemplateState. arg))

(defn to-edn
  [^SandboxEnvironmentTemplateState arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/SandboxEnvironmentTemplateState
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Output only. The state of the sandbox environment template.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentTemplateState}
   "UNSPECIFIED" "PROVISIONING" "ACTIVE" "DEPROVISIONING" "DELETED" "FAILED"
   "SANDBOX_ENVIRONMENT_TEMPLATE_STATE_UNSPECIFIED"])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateState"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateState schema,
   :gcp.agentplatform.types/SandboxEnvironmentTemplateState.Known Known-schema})