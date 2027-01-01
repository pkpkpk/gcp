;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ConfusionMatrix
  {:doc
     "Confusion matrix for multi-class classification models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ConfusionMatrix"
   :gcp.dev/certification
     {:base-seed 1798637194569
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637194569 :standard 1798637194570 :stress 1798637194571}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:34.574577733Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let mapv seq some?
                   when])
  (:require [gcp.api.services.bigquery.model.Row :as Row]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model ConfusionMatrix]))

(declare from-edn to-edn)

(defn ^ConfusionMatrix from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/ConfusionMatrix
                  arg
                  :from-edn)
  (let [o (new ConfusionMatrix)]
    (when (some? (get arg :confidenceThreshold))
      (.setConfidenceThreshold o (double (get arg :confidenceThreshold))))
    (when (some? (get arg :rows))
      (.setRows o (mapv Row/from-edn (get arg :rows))))
    o))

(defn to-edn
  [^ConfusionMatrix arg]
  (when arg
    (let [res (cond-> {}
                (.getConfidenceThreshold arg) (assoc :confidenceThreshold
                                                (.getConfidenceThreshold arg))
                (seq (.getRows arg)) (assoc :rows
                                       (mapv Row/to-edn (.getRows arg))))]
      (global/strict! :gcp.api.services.bigquery.model/ConfusionMatrix
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Confusion matrix for multi-class classification models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ConfusionMatrix}
   [:confidenceThreshold
    {:getter-doc
       "Confidence threshold used when computing the entries of the confusion matrix.\n\n@return value or {@code null} for none",
     :setter-doc
       "Confidence threshold used when computing the entries of the confusion matrix.\n\n@param confidenceThreshold confidenceThreshold or {@code null} for none",
     :optional true} :f64]
   [:rows
    {:getter-doc
       "One row per actual label.\n\n@return value or {@code null} for none",
     :setter-doc
       "One row per actual label.\n\n@param rows rows or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2} :gcp.api.services.bigquery.model/Row]]])

(global/include-registry! "gcp.api.services.bigquery.model.ConfusionMatrix"
                          {:gcp.api.services.bigquery.model/ConfusionMatrix
                             schema})