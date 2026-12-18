(ns gcp.genai.tunings.core
  "Core execution helpers for gcp.genai.tunings."
  (:require
   [gcp.genai.types.CancelTuningJobConfig :as CancelTuningJobConfig]
   [gcp.genai.types.CancelTuningJobResponse :as CancelTuningJobResponse]
   [gcp.genai.types.GetTuningJobConfig :as GetTuningJobConfig]
   [gcp.genai.types.ListTuningJobsConfig :as ListTuningJobsConfig]
   [gcp.genai.types.TuningDataset :as TuningDataset])
  (:import
   [com.google.genai Client Pager]
   [com.google.genai.types CreateTuningJobConfig TuningJob]))

(defn tune
  [^Client cli ^String base-model dataset ^CreateTuningJobConfig config]
  (let [ds (if (map? dataset) (TuningDataset/from-edn dataset) dataset)]
    (.tune (.tunings cli) base-model ^com.google.genai.types.TuningDataset ds config)))

(defn get-job
  [^Client cli ^String name config]
  (let [cfg (when config (GetTuningJobConfig/from-edn config))]
    (.get (.tunings cli) name cfg)))

(defn cancel
  [^Client cli ^String name config]
  (let [cfg (when config (CancelTuningJobConfig/from-edn config))]
    (CancelTuningJobResponse/to-edn (.cancel (.tunings cli) name cfg))))

(defn list-jobs
  [^Client cli config]
  (let [cfg   (when config (ListTuningJobsConfig/from-edn config))
        ^Pager pager (.list (.tunings cli) cfg)]
    (seq pager)))
