(ns gcp.genai.tunings
  "Idiomatic Clojure facade for Google GenAI Tunings (client.tunings)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.tunings.core :as core])
  (:import
   [com.google.genai Client]))

(defn tune
  "Creates a supervised model fine-tuning job.

  Arities:
    [base-model dataset]
    [base-model dataset config]
    [cli base-model dataset]
    [cli base-model dataset config]

  Parameters:
    `dataset` — `:gcp.genai.types/TuningDataset` EDN map
    `config`  — optional tuning config EDN map"
  ([base-model dataset]
   (core/tune (genai-core/client) base-model dataset nil))
  ([a b c]
   (if (instance? Client a)
     (core/tune a b c nil)
     (core/tune (genai-core/client) a b c)))
  ([^Client cli base-model dataset config]
   (core/tune cli base-model dataset config)))

(defn get
  "Retrieves a tuning job status and metadata by resource name.

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/GetTuningJobConfig` EDN map"
  ([name]
   (core/get-job (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-job a b nil)
     (core/get-job (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-job cli name config)))

(defn cancel
  "Requests cancellation of a running tuning job by resource name.

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/CancelTuningJobConfig` EDN map

  Returns: `:gcp.genai.types/CancelTuningJobResponse` EDN map."
  ([name]
   (core/cancel (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/cancel a b nil)
     (core/cancel (genai-core/client) a b)))
  ([^Client cli name config]
   (core/cancel cli name config)))

(defn list
  "Lists tuning jobs as a lazy eduction.

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/ListTuningJobsConfig` EDN map (`:pageSize`, `:pageToken`)

  Pitfalls:
    - Returns a lazy eduction over a `Pager`; bound with `(take n ...)`."
  ([]
   (core/list-jobs (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-jobs arg nil)
     (core/list-jobs (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-jobs cli config)))
