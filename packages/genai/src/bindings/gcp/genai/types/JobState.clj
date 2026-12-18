;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.JobState
  {:doc "Job state."
   :file-git-sha "db8f5b5002559246cbf87223dbc327aa1bee341c"
   :fqcn "com.google.genai.types.JobState"
   :gcp.dev/certification
     {:base-seed 1797534565472
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534565472 :standard 1797534565473 :stress 1797534565474}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:26.424925185Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types JobState JobState$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for JobState.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/JobState.Known} "JOB_STATE_UNSPECIFIED"
   "JOB_STATE_QUEUED" "JOB_STATE_PENDING" "JOB_STATE_RUNNING"
   "JOB_STATE_SUCCEEDED" "JOB_STATE_FAILED" "JOB_STATE_CANCELLING"
   "JOB_STATE_CANCELLED" "JOB_STATE_PAUSED" "JOB_STATE_EXPIRED"
   "JOB_STATE_UPDATING" "JOB_STATE_PARTIALLY_SUCCEEDED"])

(defn ^JobState from-edn
  [arg]
  (global/strict! :gcp.genai.types/JobState arg :from-edn)
  (JobState. arg))

(defn to-edn
  [^JobState arg]
  {:post [(global/strict! :gcp.genai.types/JobState % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Job state.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/JobState} "JOB_STATE_UNSPECIFIED"
   "JOB_STATE_QUEUED" "JOB_STATE_PENDING" "JOB_STATE_RUNNING"
   "JOB_STATE_SUCCEEDED" "JOB_STATE_FAILED" "JOB_STATE_CANCELLING"
   "JOB_STATE_CANCELLED" "JOB_STATE_PAUSED" "JOB_STATE_EXPIRED"
   "JOB_STATE_UPDATING" "JOB_STATE_PARTIALLY_SUCCEEDED"])

(global/include-registry! "gcp.genai.types.JobState"
                          {:gcp.genai.types/JobState schema,
                           :gcp.genai.types/JobState.Known Known-schema})