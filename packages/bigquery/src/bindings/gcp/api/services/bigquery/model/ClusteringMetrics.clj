;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ClusteringMetrics
  {:doc
     "Evaluation metrics for clustering models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ClusteringMetrics"
   :gcp.dev/certification
     {:base-seed 1798842817606
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817606 :standard 1798842817607 :stress 1798842817608}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.614994360Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let mapv seq some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (seq (.getClusters arg))
                  (assoc :clusters (mapv Cluster/to-edn (.getClusters arg)))
                (.getDaviesBouldinIndex arg) (assoc :daviesBouldinIndex
                                               (.getDaviesBouldinIndex arg))
                (.getMeanSquaredDistance arg) (assoc :meanSquaredDistance
                                                (.getMeanSquaredDistance arg)))]
      (global/strict! :gcp.api.services.bigquery.model/ClusteringMetrics
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Evaluation metrics for clustering models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ClusteringMetrics}
   [:clusters {:optional true, :doc "Information for all clusters."}
    [:sequential {:min 1, :gen/max 2} :gcp.api.services.bigquery.model/Cluster]]
   [:daviesBouldinIndex {:optional true, :doc "Davies-Bouldin index."} :f64]
   [:meanSquaredDistance
    {:optional true,
     :doc
       "Mean of squared distances between each sample to its cluster centroid."}
    :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.ClusteringMetrics"
                          {:gcp.api.services.bigquery.model/ClusteringMetrics
                             schema})