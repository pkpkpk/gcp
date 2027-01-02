;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentSpecCodeExecutionEnvironment
  {:doc "The code execution environment with customized settings."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentSpecCodeExecutionEnvironment"
   :gcp.dev/certification
     {:base-seed 1798888672060
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672060 :standard 1798888672061 :stress 1798888672062}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.064567658Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.agentplatform.types.Language :as Language]
            [gcp.agentplatform.types.MachineConfig :as MachineConfig]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentSpecCodeExecutionEnvironment
            SandboxEnvironmentSpecCodeExecutionEnvironment$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentSpecCodeExecutionEnvironment from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentSpecCodeExecutionEnvironment
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentSpecCodeExecutionEnvironment/builder)]
    (when (some? (get arg :codeLanguage))
      (.codeLanguage builder (Language/from-edn (get arg :codeLanguage))))
    (when (some? (get arg :machineConfig))
      (.machineConfig builder
                      (MachineConfig/from-edn (get arg :machineConfig))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentSpecCodeExecutionEnvironment arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.codeLanguage arg))
                  (assoc :codeLanguage
                    (when (.isPresent (.codeLanguage arg))
                      (Language/to-edn (.get (.codeLanguage arg)))))
                (.isPresent (.machineConfig arg))
                  (assoc :machineConfig
                    (when (.isPresent (.machineConfig arg))
                      (MachineConfig/to-edn (.get (.machineConfig arg))))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentSpecCodeExecutionEnvironment
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The code execution environment with customized settings.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentSpecCodeExecutionEnvironment}
   [:codeLanguage
    {:optional true,
     :doc
       "Setter for codeLanguage.\n\ncodeLanguage: The coding language supported in this environment."}
    :gcp.agentplatform.types/Language]
   [:machineConfig
    {:optional true,
     :doc
       "Setter for machineConfig.\n\nmachineConfig: The machine config of the code execution environment."}
    :gcp.agentplatform.types/MachineConfig]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentSpecCodeExecutionEnvironment"
  {:gcp.agentplatform.types/SandboxEnvironmentSpecCodeExecutionEnvironment
     schema})