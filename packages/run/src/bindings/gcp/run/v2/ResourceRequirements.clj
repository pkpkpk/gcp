;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ResourceRequirements
  {:doc
     "<pre>\nResourceRequirements describes the compute resource requirements.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ResourceRequirements}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ResourceRequirements"
   :gcp.dev/certification
     {:base-seed 1798408290595
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408290595 :standard 1798408290596 :stress 1798408290597}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:33.385914575Z"}}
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
      (.putAllLimits
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :limits))))
    (when (some? (get arg :startupCpuBoost))
      (.setStartupCpuBoost builder (get arg :startupCpuBoost)))
    (.build builder)))

(defn to-edn
  [^ResourceRequirements arg]
  {:post [(global/strict! :gcp.run.v2/ResourceRequirements % :to-edn)]}
  (when arg
    (cond-> {}
      (.getCpuIdle arg) (assoc :cpuIdle (.getCpuIdle arg))
      (seq (.getLimitsMap arg))
        (assoc :limits
          (into {} (map (fn [[k v]] [(keyword k) v])) (.getLimitsMap arg)))
      (.getStartupCpuBoost arg) (assoc :startupCpuBoost
                                  (.getStartupCpuBoost arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResourceRequirements describes the compute resource requirements.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ResourceRequirements}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ResourceRequirements}
   [:cpuIdle
    {:optional true,
     :getter-doc
       "<pre>\nDetermines whether CPU is only allocated during requests (true by default).\nHowever, if ResourceRequirements is set, the caller must explicitly\nset this field to true to preserve the default behavior.\n</pre>\n\n<code>bool cpu_idle = 2;</code>\n\n@return The cpuIdle.",
     :setter-doc
       "<pre>\nDetermines whether CPU is only allocated during requests (true by default).\nHowever, if ResourceRequirements is set, the caller must explicitly\nset this field to true to preserve the default behavior.\n</pre>\n\n<code>bool cpu_idle = 2;</code>\n\n@param value The cpuIdle to set.\n@return This builder for chaining."}
    :boolean]
   [:limits
    {:optional true,
     :getter-doc
       "<pre>\nOnly `memory`, `cpu` and `nvidia.com/gpu` keys in the map are supported.\n\n&lt;p&gt;Notes:\n* The only supported values for CPU are '1', '2', '4', and '8'. Setting 4\nCPU requires at least 2Gi of memory. For more information, go to\nhttps://cloud.google.com/run/docs/configuring/cpu.\n* For supported 'memory' values and syntax, go to\nhttps://cloud.google.com/run/docs/configuring/memory-limits\n* The only supported 'nvidia.com/gpu' value is '1'.\n</pre>\n\n<code>map&lt;string, string&gt; limits = 1;</code>",
     :setter-doc
       "<pre>\nOnly `memory`, `cpu` and `nvidia.com/gpu` keys in the map are supported.\n\n&lt;p&gt;Notes:\n* The only supported values for CPU are '1', '2', '4', and '8'. Setting 4\nCPU requires at least 2Gi of memory. For more information, go to\nhttps://cloud.google.com/run/docs/configuring/cpu.\n* For supported 'memory' values and syntax, go to\nhttps://cloud.google.com/run/docs/configuring/memory-limits\n* The only supported 'nvidia.com/gpu' value is '1'.\n</pre>\n\n<code>map&lt;string, string&gt; limits = 1;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:startupCpuBoost
    {:optional true,
     :getter-doc
       "<pre>\nDetermines whether CPU should be boosted on startup of a new container\ninstance above the requested CPU threshold, this can help reduce cold-start\nlatency.\n</pre>\n\n<code>bool startup_cpu_boost = 3;</code>\n\n@return The startupCpuBoost.",
     :setter-doc
       "<pre>\nDetermines whether CPU should be boosted on startup of a new container\ninstance above the requested CPU threshold, this can help reduce cold-start\nlatency.\n</pre>\n\n<code>bool startup_cpu_boost = 3;</code>\n\n@param value The startupCpuBoost to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.ResourceRequirements"
                          {:gcp.run.v2/ResourceRequirements schema})