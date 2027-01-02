;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildResourceUsage
  {:doc
     "Aggregated/summary metrics over the entire build lifecycle.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildResourceUsage`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BuildResourceUsage"
   :gcp.dev/certification
     {:base-seed 1798854184511
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184511 :standard 1798854184512 :stress 1798854184513}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.559370271Z"}}
  (:refer-clojure :only [assoc cond-> declare defn float get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuildResourceUsage
            BuildResourceUsage$Builder]
           [com.google.protobuf Duration]))

(declare from-edn to-edn)

(defn ^BuildResourceUsage from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildResourceUsage arg :from-edn)
  (let [builder (BuildResourceUsage/newBuilder)]
    (when (some? (get arg :averageCpuUtilization))
      (.setAverageCpuUtilization builder
                                 (float (get arg :averageCpuUtilization))))
    (when (some? (get arg :averageMemoryUtilization))
      (.setAverageMemoryUtilization builder
                                    (float (get arg
                                                :averageMemoryUtilization))))
    (when (some? (get arg :peakCpuUtilization))
      (.setPeakCpuUtilization builder (float (get arg :peakCpuUtilization))))
    (when (some? (get arg :peakMemoryUtilization))
      (.setPeakMemoryUtilization builder
                                 (float (get arg :peakMemoryUtilization))))
    (when (some? (get arg :totalCpuDuration))
      (.setTotalCpuDuration builder
                            (protobuf/Duration-from-edn
                              (get arg :totalCpuDuration))))
    (.build builder)))

(defn to-edn
  [^BuildResourceUsage arg]
  (when arg
    (let [res (cond-> {}
                (.getAverageCpuUtilization arg)
                  (assoc :averageCpuUtilization (.getAverageCpuUtilization arg))
                (.getAverageMemoryUtilization arg)
                  (assoc :averageMemoryUtilization
                    (.getAverageMemoryUtilization arg))
                (.getPeakCpuUtilization arg) (assoc :peakCpuUtilization
                                               (.getPeakCpuUtilization arg))
                (.getPeakMemoryUtilization arg)
                  (assoc :peakMemoryUtilization (.getPeakMemoryUtilization arg))
                (.hasTotalCpuDuration arg) (assoc :totalCpuDuration
                                             (protobuf/Duration-to-edn
                                               (.getTotalCpuDuration arg))))]
      (global/strict! :gcp.cloudbuild.v1/BuildResourceUsage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Aggregated/summary metrics over the entire build lifecycle.\n\nProtobuf type `google.devtools.cloudbuild.v1.BuildResourceUsage`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BuildResourceUsage}
   [:averageCpuUtilization
    {:optional true,
     :read-only true,
     :doc
       "Output only. The average CPU utilization ratio across all vCPUs over the\nduration of the build, expressed as a fraction in the range [0.0, 1.0].\n\n`float average_cpu_utilization = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :f32]
   [:averageMemoryUtilization
    {:optional true,
     :read-only true,
     :doc
       "Output only. The average memory utilization ratio over the duration of the\nbuild, expressed as a fraction in the range [0.0, 1.0].\n\n`float average_memory_utilization = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :f32]
   [:peakCpuUtilization
    {:optional true,
     :read-only true,
     :doc
       "Output only. The highest CPU utilization ratio across all vCPUs observed\nover the duration of the build, expressed as a fraction in the range\n[0.0, 1.0].\n\n`float peak_cpu_utilization = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :f32]
   [:peakMemoryUtilization
    {:optional true,
     :read-only true,
     :doc
       "Output only. The highest memory utilization ratio observed over the\nduration of the build, expressed as a fraction in the range [0.0, 1.0].\n\n`float peak_memory_utilization = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :f32]
   [:totalCpuDuration
    {:optional true,
     :read-only true,
     :doc
       "Output only. Total CPU execution time consumed across all cores during\nbuild execution.\n\n`.google.protobuf.Duration total_cpu_duration = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Duration]])

(global/include-registry! "gcp.cloudbuild.v1.BuildResourceUsage"
                          {:gcp.cloudbuild.v1/BuildResourceUsage schema})