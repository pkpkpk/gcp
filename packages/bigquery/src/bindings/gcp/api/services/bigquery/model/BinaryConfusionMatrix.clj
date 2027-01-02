;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.BinaryConfusionMatrix
  {:doc
     "Confusion matrix for binary classification models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.BinaryConfusionMatrix"
   :gcp.dev/certification
     {:base-seed 1798842817442
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817442 :standard 1798842817443 :stress 1798842817444}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.447089583Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model BinaryConfusionMatrix]))

(declare from-edn to-edn)

(defn ^BinaryConfusionMatrix from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/BinaryConfusionMatrix
                  arg
                  :from-edn)
  (let [o (new BinaryConfusionMatrix)]
    (when (some? (get arg :accuracy))
      (.setAccuracy o (double (get arg :accuracy))))
    (when (some? (get arg :f1Score))
      (.setF1Score o (double (get arg :f1Score))))
    (when (some? (get arg :falseNegatives))
      (.setFalseNegatives o (long (get arg :falseNegatives))))
    (when (some? (get arg :falsePositives))
      (.setFalsePositives o (long (get arg :falsePositives))))
    (when (some? (get arg :positiveClassThreshold))
      (.setPositiveClassThreshold o (double (get arg :positiveClassThreshold))))
    (when (some? (get arg :precision))
      (.setPrecision o (double (get arg :precision))))
    (when (some? (get arg :recall)) (.setRecall o (double (get arg :recall))))
    (when (some? (get arg :trueNegatives))
      (.setTrueNegatives o (long (get arg :trueNegatives))))
    (when (some? (get arg :truePositives))
      (.setTruePositives o (long (get arg :truePositives))))
    o))

(defn to-edn
  [^BinaryConfusionMatrix arg]
  (when arg
    (let [res (cond-> {}
                (.getAccuracy arg) (assoc :accuracy (.getAccuracy arg))
                (.getF1Score arg) (assoc :f1Score (.getF1Score arg))
                (.getFalseNegatives arg) (assoc :falseNegatives
                                           (.getFalseNegatives arg))
                (.getFalsePositives arg) (assoc :falsePositives
                                           (.getFalsePositives arg))
                (.getPositiveClassThreshold arg) (assoc :positiveClassThreshold
                                                   (.getPositiveClassThreshold
                                                     arg))
                (.getPrecision arg) (assoc :precision (.getPrecision arg))
                (.getRecall arg) (assoc :recall (.getRecall arg))
                (.getTrueNegatives arg) (assoc :trueNegatives
                                          (.getTrueNegatives arg))
                (.getTruePositives arg) (assoc :truePositives
                                          (.getTruePositives arg)))]
      (global/strict! :gcp.api.services.bigquery.model/BinaryConfusionMatrix
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Confusion matrix for binary classification models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/BinaryConfusionMatrix}
   [:accuracy
    {:optional true,
     :doc "The fraction of predictions given the correct label."} :f64]
   [:f1Score
    {:optional true,
     :doc "The equally weighted average of recall and precision."} :f64]
   [:falseNegatives
    {:optional true, :doc "Number of false samples predicted as false."} :i64]
   [:falsePositives
    {:optional true, :doc "Number of false samples predicted as true."} :i64]
   [:positiveClassThreshold
    {:optional true,
     :doc "Threshold value used when computing each of the following metric."}
    :f64]
   [:precision
    {:optional true,
     :doc
       "The fraction of actual positive predictions that had positive actual labels."}
    :f64]
   [:recall
    {:optional true,
     :doc
       "The fraction of actual positive labels that were given a positive prediction."}
    :f64]
   [:trueNegatives
    {:optional true, :doc "Number of true samples predicted as false."} :i64]
   [:truePositives
    {:optional true, :doc "Number of true samples predicted as true."} :i64]])

(global/include-registry!
  "gcp.api.services.bigquery.model.BinaryConfusionMatrix"
  {:gcp.api.services.bigquery.model/BinaryConfusionMatrix schema})