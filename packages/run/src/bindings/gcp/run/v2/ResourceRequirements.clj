;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ResourceRequirements
  {:doc
     "ResourceRequirements describes the compute resource requirements.\n\nProtobuf type `google.cloud.run.v2.ResourceRequirements`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ResourceRequirements"
   :gcp.dev/certification
     {:base-seed 1798842881200
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842881200 :standard 1798842881201 :stress 1798842881202}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:41.209321111Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ResourceRequirements
            ResourceRequirements$Builder]))

(declare from-edn to-edn)

(defn ^ResourceRequirements from-edn
  [arg]
  (global/strict! :gcp.run.v2/ResourceRequirements arg :from-edn)
  (let [builder (ResourceRequirements/newBuilder)]
    (when (some? (get arg :cpuIdle)) (.setCpuIdle builder (get arg :cpuIdle)))
    (when (seq (get arg :limits))
      (.putAllLimits builder (global/stringify-keys (get arg :limits))))
    (when (some? (get arg :startupCpuBoost))
      (.setStartupCpuBoost builder (get arg :startupCpuBoost)))
    (.build builder)))

(defn to-edn
  [^ResourceRequirements arg]
  (when arg
    (let [res (cond-> {}
                (.getCpuIdle arg) (assoc :cpuIdle (.getCpuIdle arg))
                (seq (.getLimitsMap arg))
                  (assoc :limits (global/keywordize-keys (.getLimitsMap arg)))
                (.getStartupCpuBoost arg) (assoc :startupCpuBoost
                                            (.getStartupCpuBoost arg)))]
      (global/strict! :gcp.run.v2/ResourceRequirements res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ResourceRequirements describes the compute resource requirements.\n\nProtobuf type `google.cloud.run.v2.ResourceRequirements`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ResourceRequirements}
   [:cpuIdle
    {:optional true,
     :doc
       "Determines whether CPU is only allocated during requests (true by default).\nHowever, if ResourceRequirements is set, the caller must explicitly\nset this field to true to preserve the default behavior.\n\n`bool cpu_idle = 2;`"}
    :boolean]
   [:limits
    {:optional true,
     :doc
       "Only `memory`, `cpu` and `nvidia.com/gpu` keys in the map are supported.\n\n<p>Notes:\n* The only supported values for CPU are '1', '2', '4', and '8'. Setting 4\nCPU requires at least 2Gi of memory. For more information, go to\nhttps://cloud.google.com/run/docs/configuring/cpu.\n* For supported 'memory' values and syntax, go to\nhttps://cloud.google.com/run/docs/configuring/memory-limits\n* The only supported 'nvidia.com/gpu' value is '1'.\n\n`map<string, string> limits = 1;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:startupCpuBoost
    {:optional true,
     :doc
       "Determines whether CPU should be boosted on startup of a new container\ninstance above the requested CPU threshold, this can help reduce cold-start\nlatency.\n\n`bool startup_cpu_boost = 3;`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.ResourceRequirements"
                          {:gcp.run.v2/ResourceRequirements schema})