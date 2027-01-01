;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.MultiClassClassificationMetrics
  {:doc
     "Evaluation metrics for multi-class classification/classifier models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.MultiClassClassificationMetrics"
   :gcp.dev/certification
     {:base-seed 1798637194601
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637194601 :standard 1798637194602 :stress 1798637194603}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:34.611564904Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.api.services.bigquery.model.AggregateClassificationMetrics :as
             AggregateClassificationMetrics]
            [gcp.api.services.bigquery.model.ConfusionMatrix :as
             ConfusionMatrix]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model
            MultiClassClassificationMetrics]))

(declare from-edn to-edn)

(defn ^MultiClassClassificationMetrics from-edn
  [arg]
  (global/strict!
    :gcp.api.services.bigquery.model/MultiClassClassificationMetrics
    arg
    :from-edn)
  (let [o (new MultiClassClassificationMetrics)]
    (when (some? (get arg :aggregateClassificationMetrics))
      (.setAggregateClassificationMetrics
        o
        (AggregateClassificationMetrics/from-edn
          (get arg :aggregateClassificationMetrics))))
    (when (some? (get arg :confusionMatrixList))
      (.setConfusionMatrixList o
                               (mapv ConfusionMatrix/from-edn
                                 (get arg :confusionMatrixList))))
    o))

(defn to-edn
  [^MultiClassClassificationMetrics arg]
  (when arg
    (let [res (cond-> {}
                (.getAggregateClassificationMetrics arg)
                  (assoc :aggregateClassificationMetrics
                    (AggregateClassificationMetrics/to-edn
                      (.getAggregateClassificationMetrics arg)))
                (seq (.getConfusionMatrixList arg))
                  (assoc :confusionMatrixList
                    (mapv ConfusionMatrix/to-edn
                      (.getConfusionMatrixList arg))))]
      (global/strict!
        :gcp.api.services.bigquery.model/MultiClassClassificationMetrics
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Evaluation metrics for multi-class classification/classifier models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/MultiClassClassificationMetrics}
   [:aggregateClassificationMetrics
    {:getter-doc
       "Aggregate classification metrics.\n\n@return value or {@code null} for none",
     :setter-doc
       "Aggregate classification metrics.\n\n@param aggregateClassificationMetrics aggregateClassificationMetrics or {@code null} for none",
     :optional true}
    :gcp.api.services.bigquery.model/AggregateClassificationMetrics]
   [:confusionMatrixList
    {:getter-doc
       "Confusion matrix at different thresholds.\n\n@return value or {@code null} for none",
     :setter-doc
       "Confusion matrix at different thresholds.\n\n@param confusionMatrixList confusionMatrixList or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/ConfusionMatrix]]])

(global/include-registry!
  "gcp.api.services.bigquery.model.MultiClassClassificationMetrics"
  {:gcp.api.services.bigquery.model/MultiClassClassificationMetrics schema})