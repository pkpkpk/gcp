;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.RankingMetrics
  {:doc
     "Evaluation metrics used by weighted-ALS models specified by feedback_type=implicit.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.RankingMetrics"
   :gcp.dev/certification
     {:base-seed 1798842817890
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817890 :standard 1798842817891 :stress 1798842817892}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.894625022Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.getAverageRank arg) (assoc :averageRank (.getAverageRank arg))
                (.getMeanAveragePrecision arg) (assoc :meanAveragePrecision
                                                 (.getMeanAveragePrecision arg))
                (.getMeanSquaredError arg) (assoc :meanSquaredError
                                             (.getMeanSquaredError arg))
                (.getNormalizedDiscountedCumulativeGain arg)
                  (assoc :normalizedDiscountedCumulativeGain
                    (.getNormalizedDiscountedCumulativeGain arg)))]
      (global/strict! :gcp.api.services.bigquery.model/RankingMetrics
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Evaluation metrics used by weighted-ALS models specified by feedback_type=implicit.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/RankingMetrics}
   [:averageRank
    {:optional true,
     :doc
       "Determines the goodness of a ranking by computing the percentile rank from the predicted\nconfidence and dividing it by the original rank."}
    :f64]
   [:meanAveragePrecision
    {:optional true,
     :doc
       "Calculates a precision per user for all the items by ranking them and then averages all the\nprecisions across all the users."}
    :f64]
   [:meanSquaredError
    {:optional true,
     :doc
       "Similar to the mean squared error computed in regression and explicit recommendation models\nexcept instead of computing the rating directly, the output from evaluate is computed against a\npreference which is 1 or 0 depending on if the rating exists or not."}
    :f64]
   [:normalizedDiscountedCumulativeGain
    {:optional true,
     :doc
       "A metric to determine the goodness of a ranking calculated from the predicted confidence by\ncomparing it to an ideal rank measured by the original ratings."}
    :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.RankingMetrics"
                          {:gcp.api.services.bigquery.model/RankingMetrics
                             schema})