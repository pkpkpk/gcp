;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.RankingMetrics
  {:doc
     "Evaluation metrics used by weighted-ALS models specified by feedback_type=implicit.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.RankingMetrics"
   :gcp.dev/certification
     {:base-seed 1796747481370
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1796747481370 :standard 1796747481371 :stress 1796747481372}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:31:22.891751094Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model RankingMetrics]))

(declare from-edn to-edn)

(defn ^RankingMetrics from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/RankingMetrics arg :from-edn)
  (let [o (new RankingMetrics)]
    (when (some? (get arg :averageRank))
      (.setAverageRank o (double (get arg :averageRank))))
    (when (some? (get arg :meanAveragePrecision))
      (.setMeanAveragePrecision o (double (get arg :meanAveragePrecision))))
    (when (some? (get arg :meanSquaredError))
      (.setMeanSquaredError o (double (get arg :meanSquaredError))))
    (when (some? (get arg :normalizedDiscountedCumulativeGain))
      (.setNormalizedDiscountedCumulativeGain
        o
        (double (get arg :normalizedDiscountedCumulativeGain))))
    o))

(defn to-edn
  [^RankingMetrics arg]
  {:post [(global/strict! :gcp.api.services.bigquery.model/RankingMetrics
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.getAverageRank arg) (assoc :averageRank (.getAverageRank arg))
      (.getMeanAveragePrecision arg) (assoc :meanAveragePrecision
                                       (.getMeanAveragePrecision arg))
      (.getMeanSquaredError arg) (assoc :meanSquaredError
                                   (.getMeanSquaredError arg))
      (.getNormalizedDiscountedCumulativeGain arg)
        (assoc :normalizedDiscountedCumulativeGain
          (.getNormalizedDiscountedCumulativeGain arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "Evaluation metrics used by weighted-ALS models specified by feedback_type=implicit.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/RankingMetrics}
   [:averageRank
    {:getter-doc
       "Determines the goodness of a ranking by computing the percentile rank from the predicted\nconfidence and dividing it by the original rank.\n\n@return value or {@code null} for none",
     :setter-doc
       "Determines the goodness of a ranking by computing the percentile rank from the predicted\nconfidence and dividing it by the original rank.\n\n@param averageRank averageRank or {@code null} for none",
     :optional true} :f64]
   [:meanAveragePrecision
    {:getter-doc
       "Calculates a precision per user for all the items by ranking them and then averages all the\nprecisions across all the users.\n\n@return value or {@code null} for none",
     :setter-doc
       "Calculates a precision per user for all the items by ranking them and then averages all the\nprecisions across all the users.\n\n@param meanAveragePrecision meanAveragePrecision or {@code null} for none",
     :optional true} :f64]
   [:meanSquaredError
    {:getter-doc
       "Similar to the mean squared error computed in regression and explicit recommendation models\nexcept instead of computing the rating directly, the output from evaluate is computed against a\npreference which is 1 or 0 depending on if the rating exists or not.\n\n@return value or {@code null} for none",
     :setter-doc
       "Similar to the mean squared error computed in regression and explicit recommendation models\nexcept instead of computing the rating directly, the output from evaluate is computed against a\npreference which is 1 or 0 depending on if the rating exists or not.\n\n@param meanSquaredError meanSquaredError or {@code null} for none",
     :optional true} :f64]
   [:normalizedDiscountedCumulativeGain
    {:getter-doc
       "A metric to determine the goodness of a ranking calculated from the predicted confidence by\ncomparing it to an ideal rank measured by the original ratings.\n\n@return value or {@code null} for none",
     :setter-doc
       "A metric to determine the goodness of a ranking calculated from the predicted confidence by\ncomparing it to an ideal rank measured by the original ratings.\n\n@param normalizedDiscountedCumulativeGain normalizedDiscountedCumulativeGain or {@code null} for none",
     :optional true} :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.RankingMetrics"
                          {:gcp.api.services.bigquery.model/RankingMetrics
                             schema})