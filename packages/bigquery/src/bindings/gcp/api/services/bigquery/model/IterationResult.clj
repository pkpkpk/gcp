;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.IterationResult
  {:doc
     "Information about a single iteration of the training run.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.IterationResult"
   :gcp.dev/certification
     {:base-seed 1798842806655
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842806655 :standard 1798842806656 :stress 1798842806657}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:26.675508698Z"}}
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
      "Information about a single iteration of the training run.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/IterationResult}
   [:arimaResult {:optional true, :doc "Arima result."}
    :gcp.api.services.bigquery.model/ArimaResult]
   [:clusterInfos
    {:optional true,
     :doc "Information about top clusters for clustering models."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/ClusterInfo]]
   [:durationMs
    {:optional true, :doc "Time taken to run the iteration in milliseconds."}
    :i64]
   [:evalLoss
    {:optional true,
     :doc "Loss computed on the eval data at the end of iteration."} :f64]
   [:learnRate {:optional true, :doc "Learn rate used for this iteration."}
    :f64]
   [:principalComponentInfos
    {:optional true, :doc "The information of the principal components."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/PrincipalComponentInfo]]
   [:trainingLoss
    {:optional true,
     :doc "Loss computed on the training data at the end of iteration."} :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.IterationResult"
                          {:gcp.api.services.bigquery.model/IterationResult
                             schema})