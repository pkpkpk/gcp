;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.IterationResult
  {:doc
     "Information about a single iteration of the training run.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.IterationResult"
   :gcp.dev/certification
     {:base-seed 1798637184545
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637184545 :standard 1798637184546 :stress 1798637184547}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:24.560014893Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let long mapv seq some?
                   when])
  (:require [gcp.api.services.bigquery.model.ArimaResult :as ArimaResult]
            [gcp.api.services.bigquery.model.ClusterInfo :as ClusterInfo]
            [gcp.api.services.bigquery.model.PrincipalComponentInfo :as
             PrincipalComponentInfo]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model IterationResult]))

(declare from-edn to-edn)

(defn ^IterationResult from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/IterationResult
                  arg
                  :from-edn)
  (let [o (new IterationResult)]
    (when (some? (get arg :arimaResult))
      (.setArimaResult o (ArimaResult/from-edn (get arg :arimaResult))))
    (when (some? (get arg :clusterInfos))
      (.setClusterInfos o (mapv ClusterInfo/from-edn (get arg :clusterInfos))))
    (when (some? (get arg :durationMs))
      (.setDurationMs o (long (get arg :durationMs))))
    (when (some? (get arg :evalLoss))
      (.setEvalLoss o (double (get arg :evalLoss))))
    (when (some? (get arg :learnRate))
      (.setLearnRate o (double (get arg :learnRate))))
    (when (some? (get arg :principalComponentInfos))
      (.setPrincipalComponentInfos o
                                   (mapv PrincipalComponentInfo/from-edn
                                     (get arg :principalComponentInfos))))
    (when (some? (get arg :trainingLoss))
      (.setTrainingLoss o (double (get arg :trainingLoss))))
    o))

(defn to-edn
  [^IterationResult arg]
  (when arg
    (let [res (cond-> {}
                (.getArimaResult arg) (assoc :arimaResult
                                        (ArimaResult/to-edn (.getArimaResult
                                                              arg)))
                (seq (.getClusterInfos arg)) (assoc :clusterInfos
                                               (mapv ClusterInfo/to-edn
                                                 (.getClusterInfos arg)))
                (.getDurationMs arg) (assoc :durationMs (.getDurationMs arg))
                (.getEvalLoss arg) (assoc :evalLoss (.getEvalLoss arg))
                (.getLearnRate arg) (assoc :learnRate (.getLearnRate arg))
                (seq (.getPrincipalComponentInfos arg))
                  (assoc :principalComponentInfos
                    (mapv PrincipalComponentInfo/to-edn
                      (.getPrincipalComponentInfos arg)))
                (.getTrainingLoss arg) (assoc :trainingLoss
                                         (.getTrainingLoss arg)))]
      (global/strict! :gcp.api.services.bigquery.model/IterationResult
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Information about a single iteration of the training run.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/IterationResult}
   [:arimaResult
    {:getter-doc "Arima result.\n\n@return value or {@code null} for none",
     :setter-doc
       "Arima result.\n\n@param arimaResult arimaResult or {@code null} for none",
     :optional true} :gcp.api.services.bigquery.model/ArimaResult]
   [:clusterInfos
    {:getter-doc
       "Information about top clusters for clustering models.\n\n@return value or {@code null} for none",
     :setter-doc
       "Information about top clusters for clustering models.\n\n@param clusterInfos clusterInfos or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/ClusterInfo]]
   [:durationMs
    {:getter-doc
       "Time taken to run the iteration in milliseconds.\n\n@return value or {@code null} for none",
     :setter-doc
       "Time taken to run the iteration in milliseconds.\n\n@param durationMs durationMs or {@code null} for none",
     :optional true} :i64]
   [:evalLoss
    {:getter-doc
       "Loss computed on the eval data at the end of iteration.\n\n@return value or {@code null} for none",
     :setter-doc
       "Loss computed on the eval data at the end of iteration.\n\n@param evalLoss evalLoss or {@code null} for none",
     :optional true} :f64]
   [:learnRate
    {:getter-doc
       "Learn rate used for this iteration.\n\n@return value or {@code null} for none",
     :setter-doc
       "Learn rate used for this iteration.\n\n@param learnRate learnRate or {@code null} for none",
     :optional true} :f64]
   [:principalComponentInfos
    {:getter-doc
       "The information of the principal components.\n\n@return value or {@code null} for none",
     :setter-doc
       "The information of the principal components.\n\n@param principalComponentInfos principalComponentInfos or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/PrincipalComponentInfo]]
   [:trainingLoss
    {:getter-doc
       "Loss computed on the training data at the end of iteration.\n\n@return value or {@code null} for none",
     :setter-doc
       "Loss computed on the training data at the end of iteration.\n\n@param trainingLoss trainingLoss or {@code null} for none",
     :optional true} :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.IterationResult"
                          {:gcp.api.services.bigquery.model/IterationResult
                             schema})