;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentSpec
  {:doc "The specification of a SandboxEnvironment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.SandboxEnvironmentSpec"
   :gcp.dev/certification
     {:base-seed 1798888672245
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672245 :standard 1798888672246 :stress 1798888672247}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.251799428Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require
    [gcp.agentplatform.types.SandboxEnvironmentSpecCodeExecutionEnvironment :as
     SandboxEnvironmentSpecCodeExecutionEnvironment]
    [gcp.agentplatform.types.SandboxEnvironmentSpecComputerUseEnvironment :as
     SandboxEnvironmentSpecComputerUseEnvironment]
    [gcp.agentplatform.types.SandboxEnvironmentSpecShellEnvironment :as
     SandboxEnvironmentSpecShellEnvironment]
    [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types SandboxEnvironmentSpec
            SandboxEnvironmentSpec$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentSpec from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxEnvironmentSpec arg :from-edn)
  (let [builder (SandboxEnvironmentSpec/builder)]
    (when (some? (get arg :codeExecutionEnvironment))
      (.codeExecutionEnvironment
        builder
        (SandboxEnvironmentSpecCodeExecutionEnvironment/from-edn
          (get arg :codeExecutionEnvironment))))
    (when (some? (get arg :computerUseEnvironment))
      (.computerUseEnvironment
        builder
        (SandboxEnvironmentSpecComputerUseEnvironment/from-edn
          (get arg :computerUseEnvironment))))
    (when (some? (get arg :shellEnvironment))
      (.shellEnvironment builder
                         (SandboxEnvironmentSpecShellEnvironment/from-edn
                           (get arg :shellEnvironment))))
    (when (some? (get arg :useGkeTd)) (.useGkeTd builder (get arg :useGkeTd)))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentSpec arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.codeExecutionEnvironment arg))
                  (assoc :codeExecutionEnvironment
                    (when (.isPresent (.codeExecutionEnvironment arg))
                      (SandboxEnvironmentSpecCodeExecutionEnvironment/to-edn
                        (.get (.codeExecutionEnvironment arg)))))
                (.isPresent (.computerUseEnvironment arg))
                  (assoc :computerUseEnvironment
                    (when (.isPresent (.computerUseEnvironment arg))
                      (SandboxEnvironmentSpecComputerUseEnvironment/to-edn
                        (.get (.computerUseEnvironment arg)))))
                (.isPresent (.shellEnvironment arg))
                  (assoc :shellEnvironment
                    (when (.isPresent (.shellEnvironment arg))
                      (SandboxEnvironmentSpecShellEnvironment/to-edn
                        (.get (.shellEnvironment arg)))))
                (.isPresent (.useGkeTd arg)) (assoc :useGkeTd
                                               (when (.isPresent (.useGkeTd
                                                                   arg))
                                                 (.get (.useGkeTd arg)))))]
      (global/strict! :gcp.agentplatform.types/SandboxEnvironmentSpec
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The specification of a SandboxEnvironment.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentSpec}
   [:codeExecutionEnvironment
    {:optional true,
     :doc
       "Setter for codeExecutionEnvironment.\n\ncodeExecutionEnvironment: Optional. The code execution environment."}
    :gcp.agentplatform.types/SandboxEnvironmentSpecCodeExecutionEnvironment]
   [:computerUseEnvironment
    {:optional true,
     :doc
       "Setter for computerUseEnvironment.\n\ncomputerUseEnvironment: Optional. The computer use environment."}
    :gcp.agentplatform.types/SandboxEnvironmentSpecComputerUseEnvironment]
   [:shellEnvironment
    {:optional true,
     :doc
       "Setter for shellEnvironment.\n\nshellEnvironment: Optional. The shell environment for executing shell commands and\nscripts."}
    :gcp.agentplatform.types/SandboxEnvironmentSpecShellEnvironment]
   [:useGkeTd
    {:optional true,
     :doc
       "Setter for useGkeTd.\n\nuseGkeTd: Optional. Immutable. Whether to provision the SandboxEnvironment via the GKE TD\npool. Immutable."}
    :boolean]])

(global/include-registry! "gcp.agentplatform.types.SandboxEnvironmentSpec"
                          {:gcp.agentplatform.types/SandboxEnvironmentSpec
                             schema})