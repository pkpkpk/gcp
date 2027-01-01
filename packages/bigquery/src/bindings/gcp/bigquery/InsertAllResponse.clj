;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.InsertAllResponse
  {:doc
     "Google Cloud BigQuery insert all response. Objects of this class possibly contain errors for an\n{@link InsertAllRequest}. If a row failed to be inserted, the non-empty list of errors associated\nto that row's index can be obtained with {@link InsertAllResponse#getErrorsFor(long)}. {@link\nInsertAllResponse#getInsertErrors()} can be used to return all errors caused by a {@link\nInsertAllRequest} as a map."
   :file-git-sha "7fca6aa100d4ff89a98206852e7789f3d154fbc1"
   :fqcn "com.google.cloud.bigquery.InsertAllResponse"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-30T13:26:36.474640262Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn into let map mapv seq when])
  (:require [gcp.bigquery.BigQueryError :as BigQueryError]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery InsertAllResponse]))

(declare from-edn to-edn)

(defn ^InsertAllResponse from-edn
  [arg]
  (throw (Exception.
           "Class com.google.cloud.bigquery.InsertAllResponse is read-only")))

(defn to-edn
  [^InsertAllResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getInsertErrors arg))
                  (assoc :insertErrors
                    (into {}
                          (map (fn [[k v]] [k (mapv BigQueryError/to-edn v)]))
                          (.getInsertErrors arg))))]
      (global/strict! :gcp.bigquery/InsertAllResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google Cloud BigQuery insert all response. Objects of this class possibly contain errors for an\n{@link InsertAllRequest}. If a row failed to be inserted, the non-empty list of errors associated\nto that row's index can be obtained with {@link InsertAllResponse#getErrorsFor(long)}. {@link\nInsertAllResponse#getInsertErrors()} can be used to return all errors caused by a {@link\nInsertAllRequest} as a map.",
    :gcp/category :read-only,
    :gcp/key :gcp.bigquery/InsertAllResponse}
   [:insertErrors
    {:read-only? true,
     :optional true,
     :doc
       "Returns all insertion errors as a map whose keys are indexes of rows that failed to insert.\nEach failed row index is associated with a non-empty list of {@link BigQueryError}."}
    [:map-of :i64
     [:sequential {:min 1, :gen/max 2} :gcp.bigquery/BigQueryError]]]])

(global/include-registry! "gcp.bigquery.InsertAllResponse"
                          {:gcp.bigquery/InsertAllResponse schema})