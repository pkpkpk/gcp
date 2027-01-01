;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ClusterInfo
  {:doc
     "Information about a single cluster for clustering model.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ClusterInfo"
   :gcp.dev/certification
     {:base-seed 1798637184486
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637184486 :standard 1798637184487 :stress 1798637184488}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:24.489615296Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model ClusterInfo]))

(declare from-edn to-edn)

(defn ^ClusterInfo from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/ClusterInfo arg :from-edn)
  (let [o (new ClusterInfo)]
    (when (some? (get arg :centroidId))
      (.setCentroidId o (long (get arg :centroidId))))
    (when (some? (get arg :clusterRadius))
      (.setClusterRadius o (double (get arg :clusterRadius))))
    (when (some? (get arg :clusterSize))
      (.setClusterSize o (long (get arg :clusterSize))))
    o))

(defn to-edn
  [^ClusterInfo arg]
  (when arg
    (let [res (cond-> {}
                (.getCentroidId arg) (assoc :centroidId (.getCentroidId arg))
                (.getClusterRadius arg) (assoc :clusterRadius
                                          (.getClusterRadius arg))
                (.getClusterSize arg) (assoc :clusterSize
                                        (.getClusterSize arg)))]
      (global/strict! :gcp.api.services.bigquery.model/ClusterInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Information about a single cluster for clustering model.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ClusterInfo}
   [:centroidId
    {:getter-doc "Centroid id.\n\n@return value or {@code null} for none",
     :setter-doc
       "Centroid id.\n\n@param centroidId centroidId or {@code null} for none",
     :optional true} :i64]
   [:clusterRadius
    {:getter-doc
       "Cluster radius, the average distance from centroid to each point assigned to the cluster.\n\n@return value or {@code null} for none",
     :setter-doc
       "Cluster radius, the average distance from centroid to each point assigned to the cluster.\n\n@param clusterRadius clusterRadius or {@code null} for none",
     :optional true} :f64]
   [:clusterSize
    {:getter-doc
       "Cluster size, the total number of points assigned to the cluster.\n\n@return value or {@code null} for none",
     :setter-doc
       "Cluster size, the total number of points assigned to the cluster.\n\n@param clusterSize clusterSize or {@code null} for none",
     :optional true} :i64]])

(global/include-registry! "gcp.api.services.bigquery.model.ClusterInfo"
                          {:gcp.api.services.bigquery.model/ClusterInfo schema})