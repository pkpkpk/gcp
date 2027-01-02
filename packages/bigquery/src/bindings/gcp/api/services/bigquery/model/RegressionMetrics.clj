;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.RegressionMetrics
  {:doc
     "Evaluation metrics for regression and explicit feedback type matrix factorization models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.RegressionMetrics"
   :gcp.dev/certification
     {:base-seed 1798842817924
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817924 :standard 1798842817925 :stress 1798842817926}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.928881424Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model RegressionMetrics]))

(declare from-edn to-edn)

(defn ^RegressionMetrics from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/RegressionMetrics
                  arg
                  :from-edn)
  (let [o (new RegressionMetrics)]
    (when (some? (get arg :meanAbsoluteError))
      (.setMeanAbsoluteError o (double (get arg :meanAbsoluteError))))
    (when (some? (get arg :meanSquaredError))
      (.setMeanSquaredError o (double (get arg :meanSquaredError))))
    (when (some? (get arg :meanSquaredLogError))
      (.setMeanSquaredLogError o (double (get arg :meanSquaredLogError))))
    (when (some? (get arg :medianAbsoluteError))
      (.setMedianAbsoluteError o (double (get arg :medianAbsoluteError))))
    (when (some? (get arg :rSquared))
      (.setRSquared o (double (get arg :rSquared))))
    o))

(defn to-edn
  [^RegressionMetrics arg]
  (when arg
    (let [res (cond-> {}
                (.getMeanAbsoluteError arg) (assoc :meanAbsoluteError
                                              (.getMeanAbsoluteError arg))
                (.getMeanSquaredError arg) (assoc :meanSquaredError
                                             (.getMeanSquaredError arg))
                (.getMeanSquaredLogError arg) (assoc :meanSquaredLogError
                                                (.getMeanSquaredLogError arg))
                (.getMedianAbsoluteError arg) (assoc :medianAbsoluteError
                                                (.getMedianAbsoluteError arg))
                (.getRSquared arg) (assoc :rSquared (.getRSquared arg)))]
      (global/strict! :gcp.api.services.bigquery.model/RegressionMetrics
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Evaluation metrics for regression and explicit feedback type matrix factorization models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/RegressionMetrics}
   [:meanAbsoluteError {:optional true, :doc "Mean absolute error."} :f64]
   [:meanSquaredError {:optional true, :doc "Mean squared error."} :f64]
   [:meanSquaredLogError {:optional true, :doc "Mean squared log error."} :f64]
   [:medianAbsoluteError {:optional true, :doc "Median absolute error."} :f64]
   [:rSquared
    {:optional true,
     :doc "R^2 score. This corresponds to r2_score in ML.EVALUATE."} :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.RegressionMetrics"
                          {:gcp.api.services.bigquery.model/RegressionMetrics
                             schema})