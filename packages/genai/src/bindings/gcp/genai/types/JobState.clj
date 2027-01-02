;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.JobState
  {:doc "Job state."
   :file-git-sha "db8f5b5002559246cbf87223dbc327aa1bee341c"
   :fqcn "com.google.genai.types.JobState"
   :gcp.dev/certification
     {:base-seed 1798842855394
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842855394 :standard 1798842855395 :stress 1798842855396}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:15.397590003Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/JobState res :to-edn)
      res)))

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