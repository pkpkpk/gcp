;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.JobStatus
  {:doc
     "A Google BigQuery Job status. Objects of this class can be examined when polling an asynchronous\njob to see if the job completed."
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.JobStatus"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-08T16:30:05.692835541Z"}}
  (:require [gcp.bigquery.BigQueryError :as BigQueryError]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery JobStatus JobStatus$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc "Possible states that a BigQuery Job can assume.",
    :gcp/category :nested/string-enum,
    :gcp/key :gcp.bigquery/JobStatus.State} "PENDING" "RUNNING" "DONE"])

(defn ^JobStatus from-edn
  [arg]
  (throw (Exception. "Class com.google.cloud.bigquery.JobStatus is read-only")))

(defn to-edn
  [^JobStatus arg]
  {:post [(global/strict! :gcp.bigquery/JobStatus % :to-edn)]}
  (when arg
    (cond-> {}
      (.getError arg) (assoc :error (BigQueryError/to-edn (.getError arg)))
      (seq (.getExecutionErrors arg)) (assoc :executionErrors
                                        (mapv BigQueryError/to-edn
                                          (.getExecutionErrors arg)))
      (.getState arg) (assoc :state (.name (.getState arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A Google BigQuery Job status. Objects of this class can be examined when polling an asynchronous\njob to see if the job completed.",
    :gcp/category :read-only,
    :gcp/key :gcp.bigquery/JobStatus}
   [:error
    {:read-only? true,
     :optional true,
     :doc
       "Returns the final error result of the job. If present, indicates that the job has completed and\nwas unsuccessful.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/errors\">BigQuery API HTTP status and\n    error codes</a>"}
    :gcp.bigquery/BigQueryError]
   [:executionErrors
    {:read-only? true,
     :optional true,
     :doc
       "Returns all errors encountered during the running of the job. Errors here do not necessarily\nmean that the job has completed or was unsuccessful.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/errors\">BigQuery API HTTP status and\n    error codes</a>"}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/BigQueryError]]
   [:state
    {:read-only? true,
     :optional true,
     :doc
       "Returns the state of the job. A {@link JobStatus.State#PENDING} job is waiting to be executed.\nA {@link JobStatus.State#RUNNING} is being executed. A {@link JobStatus.State#DONE} job has\ncompleted either succeeding or failing. If failed {@link #getError()} will be non-null."}
    [:enum {:closed true} "PENDING" "RUNNING" "DONE"]]])

(global/include-registry! "gcp.bigquery.JobStatus"
                          {:gcp.bigquery/JobStatus schema,
                           :gcp.bigquery/JobStatus.State State-schema})