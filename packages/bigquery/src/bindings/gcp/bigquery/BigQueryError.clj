;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.BigQueryError
  {:doc
     "Google Cloud BigQuery Error. Objects of this class represent errors encountered by the BigQuery\nservice while executing a request. A BigQuery Job that terminated with an error has a non-null\n{@link JobStatus#getError()}. A job can also encounter errors during its execution that do not\ncause the whole job to fail (see {@link JobStatus#getExecutionErrors()}). Similarly, queries and\ninsert all requests can cause BigQuery errors that do not mean the whole operation failed (see\n{@link JobStatus#getExecutionErrors()} and {@link InsertAllResponse#getInsertErrors()}). When a\n{@link BigQueryException} is thrown the BigQuery Error that caused it, if any, can be accessed\nwith {@link BigQueryException#getError()}."
   :file-git-sha "c4d09b70dba7605d71ec8467c5446ca63e9b1ab1"
   :fqcn "com.google.cloud.bigquery.BigQueryError"
   :gcp.dev/certification
     {:base-seed 1798637191311
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637191311 :standard 1798637191312 :stress 1798637191313}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:31.315705110Z"}}
  (:refer-clojure :only
                  [and assoc cond cond-> declare defn every? ex-info filter get
                   into keys let not= some->> when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery BigQueryError]))

(declare from-edn to-edn)

(defn ^BigQueryError from-edn
  [arg]
  (global/strict! :gcp.bigquery/BigQueryError arg :from-edn)
  (let [provided-ctor-keys (into #{}
                                 (filter #{:debugInfo :reason :location
                                           :message})
                                 (keys arg))]
    (cond
      (and (every? #{:reason :location :message} provided-ctor-keys))
        (new BigQueryError
             (get arg :reason)
             (get arg :location)
             (get arg :message))
      (and (every? #{:debugInfo :reason :location :message} provided-ctor-keys))
        (new BigQueryError
             (get arg :reason)
             (get arg :location)
             (get arg :message)
             (get arg :debugInfo))
      :else
        (throw
          (ex-info
            "No matching constructor found for com.google.cloud.bigquery.BigQueryError"
            {:arg arg})))))

(defn to-edn
  [^BigQueryError arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getDebugInfo arg)
                         (not= ""))
                  (assoc :debugInfo (.getDebugInfo arg))
                (some->> (.getLocation arg)
                         (not= ""))
                  (assoc :location (.getLocation arg))
                (some->> (.getMessage arg)
                         (not= ""))
                  (assoc :message (.getMessage arg))
                (some->> (.getReason arg)
                         (not= ""))
                  (assoc :reason (.getReason arg)))]
      (global/strict! :gcp.bigquery/BigQueryError res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google Cloud BigQuery Error. Objects of this class represent errors encountered by the BigQuery\nservice while executing a request. A BigQuery Job that terminated with an error has a non-null\n{@link JobStatus#getError()}. A job can also encounter errors during its execution that do not\ncause the whole job to fail (see {@link JobStatus#getExecutionErrors()}). Similarly, queries and\ninsert all requests can cause BigQuery errors that do not mean the whole operation failed (see\n{@link JobStatus#getExecutionErrors()} and {@link InsertAllResponse#getInsertErrors()}). When a\n{@link BigQueryException} is thrown the BigQuery Error that caused it, if any, can be accessed\nwith {@link BigQueryException#getError()}.",
    :gcp/category :pojo,
    :gcp/key :gcp.bigquery/BigQueryError}
   [:debugInfo {:optional true} [:string {:min 1, :gen/max 1}]]
   [:location
    {:doc "Returns where the error occurred, if present.", :optional true}
    [:string {:min 1, :gen/max 1}]]
   [:message
    {:doc "Returns a human-readable description of the error.", :optional true}
    [:string {:min 1, :gen/max 1}]]
   [:reason
    {:doc
       "Returns a short error code that summarizes the error (for example, {@code rateLimitExceeded},\n{@code backendError}, or {@code notFound}).\n\n<p>Inspect this reason alongside the HTTP status code when classifying transient versus\npermanent failures, because distinct BigQuery errors can share an HTTP status code or occur\nasynchronously in job status without an HTTP status code.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/errors\">BigQuery API HTTP status and\n    error codes</a>",
     :optional true} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.BigQueryError"
                          {:gcp.bigquery/BigQueryError schema})