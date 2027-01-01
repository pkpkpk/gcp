;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.DataSplitResult
  {:doc
     "Data split result. This contains references to the training and evaluation data tables that were\nused to train the model.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.DataSplitResult"
   :gcp.dev/certification
     {:base-seed 1798637194752
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637194752 :standard 1798637194753 :stress 1798637194754}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:34.758333371Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.api.services.bigquery.model.TableReference :as TableReference]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model DataSplitResult]))

(declare from-edn to-edn)

(defn ^DataSplitResult from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/DataSplitResult
                  arg
                  :from-edn)
  (let [o (new DataSplitResult)]
    (when (some? (get arg :evaluationTable))
      (.setEvaluationTable o
                           (TableReference/from-edn (get arg
                                                         :evaluationTable))))
    (when (some? (get arg :testTable))
      (.setTestTable o (TableReference/from-edn (get arg :testTable))))
    (when (some? (get arg :trainingTable))
      (.setTrainingTable o (TableReference/from-edn (get arg :trainingTable))))
    o))

(defn to-edn
  [^DataSplitResult arg]
  (when arg
    (let [res (cond-> {}
                (.getEvaluationTable arg) (assoc :evaluationTable
                                            (TableReference/to-edn
                                              (.getEvaluationTable arg)))
                (.getTestTable arg)
                  (assoc :testTable (TableReference/to-edn (.getTestTable arg)))
                (.getTrainingTable arg) (assoc :trainingTable
                                          (TableReference/to-edn
                                            (.getTrainingTable arg))))]
      (global/strict! :gcp.api.services.bigquery.model/DataSplitResult
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Data split result. This contains references to the training and evaluation data tables that were\nused to train the model.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/DataSplitResult}
   [:evaluationTable
    {:getter-doc
       "Table reference of the evaluation data after split.\n\n@return value or {@code null} for none",
     :setter-doc
       "Table reference of the evaluation data after split.\n\n@param evaluationTable evaluationTable or {@code null} for none",
     :optional true} :gcp.api.services.bigquery.model/TableReference]
   [:testTable
    {:getter-doc
       "Table reference of the test data after split.\n\n@return value or {@code null} for none",
     :setter-doc
       "Table reference of the test data after split.\n\n@param testTable testTable or {@code null} for none",
     :optional true} :gcp.api.services.bigquery.model/TableReference]
   [:trainingTable
    {:getter-doc
       "Table reference of the training data after split.\n\n@return value or {@code null} for none",
     :setter-doc
       "Table reference of the training data after split.\n\n@param trainingTable trainingTable or {@code null} for none",
     :optional true} :gcp.api.services.bigquery.model/TableReference]])

(global/include-registry! "gcp.api.services.bigquery.model.DataSplitResult"
                          {:gcp.api.services.bigquery.model/DataSplitResult
                             schema})