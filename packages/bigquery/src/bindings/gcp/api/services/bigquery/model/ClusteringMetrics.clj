;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ClusteringMetrics
  {:doc
     "Evaluation metrics for clustering models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ClusteringMetrics"
   :gcp.dev/certification
     {:base-seed 1796747430084
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1796747430084 :standard 1796747430085 :stress 1796747430086}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:30:31.658595620Z"}}
  (:require [gcp.api.services.bigquery.model.Cluster :as Cluster]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model ClusteringMetrics]))

(declare from-edn to-edn)

(defn ^ClusteringMetrics from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/ClusteringMetrics
                  arg
                  :from-edn)
  (let [o (new ClusteringMetrics)]
    (when (some? (get arg :clusters))
      (.setClusters o (mapv Cluster/from-edn (get arg :clusters))))
    (when (some? (get arg :daviesBouldinIndex))
      (.setDaviesBouldinIndex o (double (get arg :daviesBouldinIndex))))
    (when (some? (get arg :meanSquaredDistance))
      (.setMeanSquaredDistance o (double (get arg :meanSquaredDistance))))
    o))

(defn to-edn
  [^ClusteringMetrics arg]
  {:post [(global/strict! :gcp.api.services.bigquery.model/ClusteringMetrics
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getClusters arg)) (assoc :clusters
                                 (mapv Cluster/to-edn (.getClusters arg)))
      (.getDaviesBouldinIndex arg) (assoc :daviesBouldinIndex
                                     (.getDaviesBouldinIndex arg))
      (.getMeanSquaredDistance arg) (assoc :meanSquaredDistance
                                      (.getMeanSquaredDistance arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "Evaluation metrics for clustering models.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ClusteringMetrics}
   [:clusters
    {:getter-doc
       "Information for all clusters.\n\n@return value or {@code null} for none",
     :setter-doc
       "Information for all clusters.\n\n@param clusters clusters or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2} :gcp.api.services.bigquery.model/Cluster]]
   [:daviesBouldinIndex
    {:getter-doc
       "Davies-Bouldin index.\n\n@return value or {@code null} for none",
     :setter-doc
       "Davies-Bouldin index.\n\n@param daviesBouldinIndex daviesBouldinIndex or {@code null} for none",
     :optional true} :f64]
   [:meanSquaredDistance
    {:getter-doc
       "Mean of squared distances between each sample to its cluster centroid.\n\n@return value or {@code null} for none",
     :setter-doc
       "Mean of squared distances between each sample to its cluster centroid.\n\n@param meanSquaredDistance meanSquaredDistance or {@code null} for none",
     :optional true} :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.ClusteringMetrics"
                          {:gcp.api.services.bigquery.model/ClusteringMetrics
                             schema})