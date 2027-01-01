;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.BinaryConfusionMatrix
  {:doc
     "Confusion matrix for binary classification models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.BinaryConfusionMatrix"
   :gcp.dev/certification
     {:base-seed 1798637194279
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637194279 :standard 1798637194280 :stress 1798637194281}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:34.284059405Z"}}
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
      "Confusion matrix for binary classification models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/BinaryConfusionMatrix}
   [:accuracy
    {:getter-doc
       "The fraction of predictions given the correct label.\n\n@return value or {@code null} for none",
     :setter-doc
       "The fraction of predictions given the correct label.\n\n@param accuracy accuracy or {@code null} for none",
     :optional true} :f64]
   [:f1Score
    {:getter-doc
       "The equally weighted average of recall and precision.\n\n@return value or {@code null} for none",
     :setter-doc
       "The equally weighted average of recall and precision.\n\n@param f1Score f1Score or {@code null} for none",
     :optional true} :f64]
   [:falseNegatives
    {:getter-doc
       "Number of false samples predicted as false.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of false samples predicted as false.\n\n@param falseNegatives falseNegatives or {@code null} for none",
     :optional true} :i64]
   [:falsePositives
    {:getter-doc
       "Number of false samples predicted as true.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of false samples predicted as true.\n\n@param falsePositives falsePositives or {@code null} for none",
     :optional true} :i64]
   [:positiveClassThreshold
    {:getter-doc
       "Threshold value used when computing each of the following metric.\n\n@return value or {@code null} for none",
     :setter-doc
       "Threshold value used when computing each of the following metric.\n\n@param positiveClassThreshold positiveClassThreshold or {@code null} for none",
     :optional true} :f64]
   [:precision
    {:getter-doc
       "The fraction of actual positive predictions that had positive actual labels.\n\n@return value or {@code null} for none",
     :setter-doc
       "The fraction of actual positive predictions that had positive actual labels.\n\n@param precision precision or {@code null} for none",
     :optional true} :f64]
   [:recall
    {:getter-doc
       "The fraction of actual positive labels that were given a positive prediction.\n\n@return value or {@code null} for none",
     :setter-doc
       "The fraction of actual positive labels that were given a positive prediction.\n\n@param recall recall or {@code null} for none",
     :optional true} :f64]
   [:trueNegatives
    {:getter-doc
       "Number of true samples predicted as false.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of true samples predicted as false.\n\n@param trueNegatives trueNegatives or {@code null} for none",
     :optional true} :i64]
   [:truePositives
    {:getter-doc
       "Number of true samples predicted as true.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of true samples predicted as true.\n\n@param truePositives truePositives or {@code null} for none",
     :optional true} :i64]])

(global/include-registry!
  "gcp.api.services.bigquery.model.BinaryConfusionMatrix"
  {:gcp.api.services.bigquery.model/BinaryConfusionMatrix schema})