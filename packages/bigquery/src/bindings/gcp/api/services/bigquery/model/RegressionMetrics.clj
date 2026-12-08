;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.RegressionMetrics
  {:doc
     "Evaluation metrics for regression and explicit feedback type matrix factorization models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.RegressionMetrics"
   :gcp.dev/certification
     {:base-seed 1796747483306
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1796747483306 :standard 1796747483307 :stress 1796747483308}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:31:24.823732388Z"}}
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
  {:post [(global/strict! :gcp.api.services.bigquery.model/RegressionMetrics
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.getMeanAbsoluteError arg) (assoc :meanAbsoluteError
                                    (.getMeanAbsoluteError arg))
      (.getMeanSquaredError arg) (assoc :meanSquaredError
                                   (.getMeanSquaredError arg))
      (.getMeanSquaredLogError arg) (assoc :meanSquaredLogError
                                      (.getMeanSquaredLogError arg))
      (.getMedianAbsoluteError arg) (assoc :medianAbsoluteError
                                      (.getMedianAbsoluteError arg))
      (.getRSquared arg) (assoc :rSquared (.getRSquared arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "Evaluation metrics for regression and explicit feedback type matrix factorization models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/RegressionMetrics}
   [:meanAbsoluteError
    {:getter-doc
       "Mean absolute error.\n\n@return value or {@code null} for none",
     :setter-doc
       "Mean absolute error.\n\n@param meanAbsoluteError meanAbsoluteError or {@code null} for none",
     :optional true} :f64]
   [:meanSquaredError
    {:getter-doc
       "Mean squared error.\n\n@return value or {@code null} for none",
     :setter-doc
       "Mean squared error.\n\n@param meanSquaredError meanSquaredError or {@code null} for none",
     :optional true} :f64]
   [:meanSquaredLogError
    {:getter-doc
       "Mean squared log error.\n\n@return value or {@code null} for none",
     :setter-doc
       "Mean squared log error.\n\n@param meanSquaredLogError meanSquaredLogError or {@code null} for none",
     :optional true} :f64]
   [:medianAbsoluteError
    {:getter-doc
       "Median absolute error.\n\n@return value or {@code null} for none",
     :setter-doc
       "Median absolute error.\n\n@param medianAbsoluteError medianAbsoluteError or {@code null} for none",
     :optional true} :f64]
   [:rSquared
    {:getter-doc
       "R^2 score. This corresponds to r2_score in ML.EVALUATE.\n\n@return value or {@code null} for none",
     :setter-doc
       "R^2 score. This corresponds to r2_score in ML.EVALUATE.\n\n@param rSquared rSquared or {@code null} for none",
     :optional true} :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.RegressionMetrics"
                          {:gcp.api.services.bigquery.model/RegressionMetrics
                             schema})