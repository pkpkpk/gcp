;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.BatchJob
  {:doc "Config for batches.create return value."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.BatchJob"
   :gcp.dev/certification
     {:base-seed 1798637234892
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637234892 :standard 1798637234893 :stress 1798637234894}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:16.185594761Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let some? when])
  (:require [gcp.genai.types.BatchJobDestination :as BatchJobDestination]
            [gcp.genai.types.BatchJobOutputInfo :as BatchJobOutputInfo]
            [gcp.genai.types.BatchJobSource :as BatchJobSource]
            [gcp.genai.types.CompletionStats :as CompletionStats]
            [gcp.genai.types.JobError :as JobError]
            [gcp.genai.types.JobState :as JobState]
            [gcp.global :as global])
  (:import [com.google.genai.types BatchJob BatchJob$Builder]))

(declare from-edn to-edn)

(defn ^BatchJob from-edn
  [arg]
  (global/strict! :gcp.genai.types/BatchJob arg :from-edn)
  (let [builder (BatchJob/builder)]
    (when (some? (get arg :completionStats))
      (.completionStats builder
                        (CompletionStats/from-edn (get arg :completionStats))))
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (some? (get arg :dest))
      (.dest builder (BatchJobDestination/from-edn (get arg :dest))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :endTime))
      (.endTime builder
                (if (instance? java.time.Instant (get arg :endTime))
                  (get arg :endTime)
                  (.toInstant (get arg :endTime)))))
    (when (some? (get arg :error))
      (.error builder (JobError/from-edn (get arg :error))))
    (when (some? (get arg :model)) (.model builder (get arg :model)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :outputInfo))
      (.outputInfo builder (BatchJobOutputInfo/from-edn (get arg :outputInfo))))
    (when (some? (get arg :src))
      (.src builder (BatchJobSource/from-edn (get arg :src))))
    (when (some? (get arg :startTime))
      (.startTime builder
                  (if (instance? java.time.Instant (get arg :startTime))
                    (get arg :startTime)
                    (.toInstant (get arg :startTime)))))
    (when (some? (get arg :state))
      (.state builder (JobState/from-edn (get arg :state))))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (.build builder)))

(defn to-edn
  [^BatchJob arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.completionStats arg))
                (assoc :completionStats
                  (when (.isPresent (.completionStats arg))
                    (CompletionStats/to-edn (.get (.completionStats arg)))))
              (.isPresent (.createTime arg)) (assoc :createTime
                                               (when (.isPresent (.createTime
                                                                   arg))
                                                 (.get (.createTime arg))))
              (.isPresent (.dest arg)) (assoc :dest
                                         (when (.isPresent (.dest arg))
                                           (BatchJobDestination/to-edn
                                             (.get (.dest arg)))))
              (.isPresent (.displayName arg)) (assoc :displayName
                                                (when (.isPresent (.displayName
                                                                    arg))
                                                  (.get (.displayName arg))))
              (.isPresent (.endTime arg)) (assoc :endTime
                                            (when (.isPresent (.endTime arg))
                                              (.get (.endTime arg))))
              (.isPresent (.error arg)) (assoc :error
                                          (when (.isPresent (.error arg))
                                            (JobError/to-edn (.get (.error
                                                                     arg)))))
              (.isPresent (.model arg)) (assoc :model
                                          (when (.isPresent (.model arg))
                                            (.get (.model arg))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.outputInfo arg))
                (assoc :outputInfo
                  (when (.isPresent (.outputInfo arg))
                    (BatchJobOutputInfo/to-edn (.get (.outputInfo arg)))))
              (.isPresent (.src arg)) (assoc :src
                                        (when (.isPresent (.src arg))
                                          (BatchJobSource/to-edn
                                            (.get (.src arg)))))
              (.isPresent (.startTime arg))
                (assoc :startTime
                  (when (.isPresent (.startTime arg)) (.get (.startTime arg))))
              (.isPresent (.state arg)) (assoc :state
                                          (when (.isPresent (.state arg))
                                            (JobState/to-edn (.get (.state
                                                                     arg)))))
              (.isPresent (.updateTime arg)) (assoc :updateTime
                                               (when (.isPresent (.updateTime
                                                                   arg))
                                                 (.get (.updateTime arg)))))]
      (global/strict! :gcp.genai.types/BatchJob res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for batches.create return value.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/BatchJob}
   [:completionStats
    {:optional true,
     :getter-doc
       "Statistics on completed and failed prediction instances. This field is for Gemini platform\nonly.",
     :setter-doc
       "Setter for completionStats.\n\n<p>completionStats: Statistics on completed and failed prediction instances. This field is\nfor Gemini platform only."}
    :gcp.genai.types/CompletionStats]
   [:createTime
    {:optional true,
     :getter-doc "The time when the BatchJob was created.",
     :setter-doc
       "Setter for createTime.\n\n<p>createTime: The time when the BatchJob was created."}
    :inst]
   [:dest
    {:optional true,
     :getter-doc "Configuration for the output data.",
     :setter-doc
       "Setter for dest.\n\n<p>dest: Configuration for the output data."}
    :gcp.genai.types/BatchJobDestination]
   [:displayName
    {:optional true,
     :getter-doc "The display name of the BatchJob.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: The display name of the BatchJob."}
    [:string {:min 1, :gen/max 1}]]
   [:endTime
    {:optional true,
     :getter-doc
       "The time when the BatchJob was completed. This field is for Gemini platform only.",
     :setter-doc
       "Setter for endTime.\n\n<p>endTime: The time when the BatchJob was completed. This field is for Gemini platform only."}
    :inst]
   [:error
    {:optional true,
     :getter-doc
       "Output only. Only populated when the job's state is JOB_STATE_FAILED or JOB_STATE_CANCELLED.",
     :setter-doc
       "Setter for error.\n\n<p>error: Output only. Only populated when the job's state is JOB_STATE_FAILED or\nJOB_STATE_CANCELLED."}
    :gcp.genai.types/JobError]
   [:model
    {:optional true,
     :getter-doc
       "The name of the model that produces the predictions via the BatchJob.",
     :setter-doc
       "Setter for model.\n\n<p>model: The name of the model that produces the predictions via the BatchJob."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc "The resource name of the BatchJob. Output only.\".",
     :setter-doc
       "Setter for name.\n\n<p>name: The resource name of the BatchJob. Output only.\"."}
    [:string {:min 1, :gen/max 1}]]
   [:outputInfo
    {:optional true,
     :getter-doc
       "Information further describing the output of this job. Output only.",
     :setter-doc
       "Setter for outputInfo.\n\n<p>outputInfo: Information further describing the output of this job. Output only."}
    :gcp.genai.types/BatchJobOutputInfo]
   [:src
    {:optional true,
     :getter-doc
       "Configuration for the input data. This field is for Gemini platform only.",
     :setter-doc
       "Setter for src.\n\n<p>src: Configuration for the input data. This field is for Gemini platform only."}
    :gcp.genai.types/BatchJobSource]
   [:startTime
    {:optional true,
     :getter-doc
       "Output only. Time when the Job for the first time entered the `JOB_STATE_RUNNING` state.",
     :setter-doc
       "Setter for startTime.\n\n<p>startTime: Output only. Time when the Job for the first time entered the\n`JOB_STATE_RUNNING` state."}
    :inst]
   [:state
    {:optional true,
     :getter-doc "The state of the BatchJob.",
     :setter-doc "Setter for state.\n\n<p>state: The state of the BatchJob."}
    :gcp.genai.types/JobState]
   [:updateTime
    {:optional true,
     :getter-doc "The time when the BatchJob was last updated.",
     :setter-doc
       "Setter for updateTime.\n\n<p>updateTime: The time when the BatchJob was last updated."}
    :inst]])

(global/include-registry! "gcp.genai.types.BatchJob"
                          {:gcp.genai.types/BatchJob schema})