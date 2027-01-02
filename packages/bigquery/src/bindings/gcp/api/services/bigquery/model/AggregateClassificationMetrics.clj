;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.AggregateClassificationMetrics
  {:doc
     "Aggregate metrics for classification/classifier models. For multi-class models, the metrics are\neither macro-averaged or micro-averaged. When macro-averaged, the metrics are calculated for each\nlabel and then an unweighted average is taken of those values. When micro-averaged, the metric is\ncalculated globally by counting the total number of correctly predicted rows.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.AggregateClassificationMetrics"
   :gcp.dev/certification
     {:base-seed 1798842817698
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817698 :standard 1798842817699 :stress 1798842817700}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.702323878Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model
            AggregateClassificationMetrics]))

(declare from-edn to-edn)

(defn ^AggregateClassificationMetrics from-edn
  [arg]
  (global/strict!
    :gcp.api.services.bigquery.model/AggregateClassificationMetrics
    arg
    :from-edn)
  (let [o (new AggregateClassificationMetrics)]
    (when (some? (get arg :accuracy))
      (.setAccuracy o (double (get arg :accuracy))))
    (when (some? (get arg :f1Score))
      (.setF1Score o (double (get arg :f1Score))))
    (when (some? (get arg :logLoss))
      (.setLogLoss o (double (get arg :logLoss))))
    (when (some? (get arg :precision))
      (.setPrecision o (double (get arg :precision))))
    (when (some? (get arg :recall)) (.setRecall o (double (get arg :recall))))
    (when (some? (get arg :rocAuc)) (.setRocAuc o (double (get arg :rocAuc))))
    (when (some? (get arg :threshold))
      (.setThreshold o (double (get arg :threshold))))
    o))

(defn to-edn
  [^AggregateClassificationMetrics arg]
  (when arg
    (let [res (cond-> {}
                (.getAccuracy arg) (assoc :accuracy (.getAccuracy arg))
                (.getF1Score arg) (assoc :f1Score (.getF1Score arg))
                (.getLogLoss arg) (assoc :logLoss (.getLogLoss arg))
                (.getPrecision arg) (assoc :precision (.getPrecision arg))
                (.getRecall arg) (assoc :recall (.getRecall arg))
                (.getRocAuc arg) (assoc :rocAuc (.getRocAuc arg))
                (.getThreshold arg) (assoc :threshold (.getThreshold arg)))]
      (global/strict!
        :gcp.api.services.bigquery.model/AggregateClassificationMetrics
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Aggregate metrics for classification/classifier models. For multi-class models, the metrics are\neither macro-averaged or micro-averaged. When macro-averaged, the metrics are calculated for each\nlabel and then an unweighted average is taken of those values. When micro-averaged, the metric is\ncalculated globally by counting the total number of correctly predicted rows.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/AggregateClassificationMetrics}
   [:accuracy
    {:optional true,
     :doc
       "Accuracy is the fraction of predictions given the correct label. For multiclass this is a\nmicro-averaged metric."}
    :f64]
   [:f1Score
    {:optional true,
     :doc
       "The F1 score is an average of recall and precision. For multiclass this is a macro-averaged\nmetric."}
    :f64]
   [:logLoss
    {:optional true,
     :doc "Logarithmic Loss. For multiclass this is a macro-averaged metric."}
    :f64]
   [:precision
    {:optional true,
     :doc
       "Precision is the fraction of actual positive predictions that had positive actual labels. For\nmulticlass this is a macro-averaged metric treating each class as a binary classifier."}
    :f64]
   [:recall
    {:optional true,
     :doc
       "Recall is the fraction of actual positive labels that were given a positive prediction. For\nmulticlass this is a macro-averaged metric."}
    :f64]
   [:rocAuc
    {:optional true,
     :doc
       "Area Under a ROC Curve. For multiclass this is a macro-averaged metric."}
    :f64]
   [:threshold
    {:optional true,
     :doc
       "Threshold at which the metrics are computed. For binary classification models this is the\npositive class threshold. For multi-class classification models this is the confidence\nthreshold."}
    :f64]])

(global/include-registry!
  "gcp.api.services.bigquery.model.AggregateClassificationMetrics"
  {:gcp.api.services.bigquery.model/AggregateClassificationMetrics schema})