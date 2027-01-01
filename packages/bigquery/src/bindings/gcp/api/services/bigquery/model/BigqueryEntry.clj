;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.BigqueryEntry
  {:doc
     "A single entry in the confusion matrix.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.BigqueryEntry"
   :gcp.dev/certification
     {:base-seed 1798637188450
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637188450 :standard 1798637188451 :stress 1798637188452}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:28.453831511Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model BigqueryEntry]))

(declare from-edn to-edn)

(defn ^BigqueryEntry from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/BigqueryEntry arg :from-edn)
  (let [o (new BigqueryEntry)]
    (when (some? (get arg :itemCount))
      (.setItemCount o (long (get arg :itemCount))))
    (when (some? (get arg :predictedLabel))
      (.setPredictedLabel o (get arg :predictedLabel)))
    o))

(defn to-edn
  [^BigqueryEntry arg]
  (when arg
    (let [res (cond-> {}
                (.getItemCount arg) (assoc :itemCount (.getItemCount arg))
                (some->> (.getPredictedLabel arg)
                         (not= ""))
                  (assoc :predictedLabel (.getPredictedLabel arg)))]
      (global/strict! :gcp.api.services.bigquery.model/BigqueryEntry
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A single entry in the confusion matrix.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/BigqueryEntry}
   [:itemCount
    {:getter-doc
       "Number of items being predicted as this label.\n\n@return value or {@code null} for none",
     :setter-doc
       "Number of items being predicted as this label.\n\n@param itemCount itemCount or {@code null} for none",
     :optional true} :i64]
   [:predictedLabel
    {:getter-doc
       "The predicted label. For confidence_threshold > 0, we will also add an entry indicating the\nnumber of items under the confidence threshold.\n\n@return value or {@code null} for none",
     :setter-doc
       "The predicted label. For confidence_threshold > 0, we will also add an entry indicating the\nnumber of items under the confidence threshold.\n\n@param predictedLabel predictedLabel or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.api.services.bigquery.model.BigqueryEntry"
                          {:gcp.api.services.bigquery.model/BigqueryEntry
                             schema})