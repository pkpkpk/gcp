;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.DimensionalityReductionMetrics
  {:doc
     "Model evaluation metrics for dimensionality reduction models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.DimensionalityReductionMetrics"
   :gcp.dev/certification
     {:base-seed 1798637194543
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637194543 :standard 1798637194544 :stress 1798637194545}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:34.545405329Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model
            DimensionalityReductionMetrics]))

(declare from-edn to-edn)

(defn ^DimensionalityReductionMetrics from-edn
  [arg]
  (global/strict!
    :gcp.api.services.bigquery.model/DimensionalityReductionMetrics
    arg
    :from-edn)
  (let [o (new DimensionalityReductionMetrics)]
    (when (some? (get arg :totalExplainedVarianceRatio))
      (.setTotalExplainedVarianceRatio
        o
        (double (get arg :totalExplainedVarianceRatio))))
    o))

(defn to-edn
  [^DimensionalityReductionMetrics arg]
  (when arg
    (let [res (cond-> {}
                (.getTotalExplainedVarianceRatio arg)
                  (assoc :totalExplainedVarianceRatio
                    (.getTotalExplainedVarianceRatio arg)))]
      (global/strict!
        :gcp.api.services.bigquery.model/DimensionalityReductionMetrics
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Model evaluation metrics for dimensionality reduction models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/DimensionalityReductionMetrics}
   [:totalExplainedVarianceRatio
    {:getter-doc
       "Total percentage of variance explained by the selected principal components.\n\n@return value or {@code null} for none",
     :setter-doc
       "Total percentage of variance explained by the selected principal components.\n\n@param totalExplainedVarianceRatio totalExplainedVarianceRatio or {@code null} for none",
     :optional true} :f64]])

(global/include-registry!
  "gcp.api.services.bigquery.model.DimensionalityReductionMetrics"
  {:gcp.api.services.bigquery.model/DimensionalityReductionMetrics schema})