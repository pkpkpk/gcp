;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.DmlStats
  {:doc "Represents DML statistics information."
   :file-git-sha "19b3f01f6e68bb1a5f53ccb18989e9db8c28a475"
   :fqcn "com.google.cloud.bigquery.DmlStats"
   :gcp.dev/certification
     {:base-seed 1796747398125
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796747398125 :standard 1796747398126 :stress 1796747398127}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:29:59.668331334Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery DmlStats DmlStats$Builder]))

(declare from-edn to-edn)

(defn ^DmlStats from-edn
  [arg]
  (global/strict! :gcp.bigquery/DmlStats arg :from-edn)
  (let [builder (DmlStats/newBuilder)]
    (when (some? (get arg :deletedRowCount))
      (.setDeletedRowCount builder (long (get arg :deletedRowCount))))
    (when (some? (get arg :insertedRowCount))
      (.setInsertedRowCount builder (long (get arg :insertedRowCount))))
    (when (some? (get arg :updatedRowCount))
      (.setUpdatedRowCount builder (long (get arg :updatedRowCount))))
    (.build builder)))

(defn to-edn
  [^DmlStats arg]
  {:post [(global/strict! :gcp.bigquery/DmlStats % :to-edn)]}
  (when arg
    (cond-> {}
      (.getDeletedRowCount arg) (assoc :deletedRowCount
                                  (.getDeletedRowCount arg))
      (.getInsertedRowCount arg) (assoc :insertedRowCount
                                   (.getInsertedRowCount arg))
      (.getUpdatedRowCount arg) (assoc :updatedRowCount
                                  (.getUpdatedRowCount arg)))))

(def schema
  [:map
   {:closed true,
    :doc "Represents DML statistics information.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/DmlStats}
   [:deletedRowCount
    {:optional true,
     :getter-doc
       "Returns number of deleted Rows. populated by DML DELETE, MERGE and TRUNCATE statements.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of deleted Rows. populated by DML DELETE, MERGE and TRUNCATE statements.\n\n@param deletedRowCount deletedRowCount or {@code null} for none"}
    :i64]
   [:insertedRowCount
    {:optional true,
     :getter-doc
       "Returns number of inserted Rows. Populated by DML INSERT and MERGE statements.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of inserted Rows. Populated by DML INSERT and MERGE statements.\n\n@param insertedRowCount insertedRowCount or {@code null} for none"}
    :i64]
   [:updatedRowCount
    {:optional true,
     :getter-doc
       "Returns number of updated Rows. Populated by DML UPDATE and MERGE statements.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of updated Rows. Populated by DML UPDATE and MERGE statements.\n\n@param updatedRowCount updatedRowCount or {@code null} for none"}
    :i64]])

(global/include-registry! "gcp.bigquery.DmlStats"
                          {:gcp.bigquery/DmlStats schema})