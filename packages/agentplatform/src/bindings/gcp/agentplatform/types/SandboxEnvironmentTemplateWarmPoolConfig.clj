;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplateWarmPoolConfig
  {:doc "Configuration for a warm pool of sandbox instances."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateWarmPoolConfig"
   :gcp.dev/certification
     {:base-seed 1798888670864
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670864 :standard 1798888670865 :stress 1798888670866}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.868926192Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.agentplatform.types.UpdateStrategy :as UpdateStrategy]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplateWarmPoolConfig
            SandboxEnvironmentTemplateWarmPoolConfig$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplateWarmPoolConfig from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplateWarmPoolConfig
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentTemplateWarmPoolConfig/builder)]
    (when (some? (get arg :targetInstanceCount))
      (.targetInstanceCount builder (int (get arg :targetInstanceCount))))
    (when (some? (get arg :updateStrategy))
      (.updateStrategy builder
                       (UpdateStrategy/from-edn (get arg :updateStrategy))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplateWarmPoolConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.targetInstanceCount arg))
                  (assoc :targetInstanceCount
                    (when (.isPresent (.targetInstanceCount arg))
                      (.get (.targetInstanceCount arg))))
                (.isPresent (.updateStrategy arg))
                  (assoc :updateStrategy
                    (when (.isPresent (.updateStrategy arg))
                      (UpdateStrategy/to-edn (.get (.updateStrategy arg))))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateWarmPoolConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for a warm pool of sandbox instances.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentTemplateWarmPoolConfig}
   [:targetInstanceCount
    {:optional true,
     :doc
       "Setter for targetInstanceCount.\n\ntargetInstanceCount: Optional. The target number of pre-warmed instances to maintain."}
    :i32]
   [:updateStrategy
    {:optional true,
     :doc
       "Setter for updateStrategy.\n\nupdateStrategy: Optional. The strategy for updating warm pool instances when the template\nis updated."}
    :gcp.agentplatform.types/UpdateStrategy]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateWarmPoolConfig"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateWarmPoolConfig schema})