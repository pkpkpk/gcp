;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.Cluster
  {:doc
     "Message containing the information about one cluster.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.Cluster"
   :gcp.dev/certification
     {:base-seed 1798637194245
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637194245 :standard 1798637194246 :stress 1798637194247}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:34.251770969Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq some? when])
  (:require [gcp.api.services.bigquery.model.FeatureValue :as FeatureValue]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model Cluster]))

(declare from-edn to-edn)

(defn ^Cluster from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/Cluster arg :from-edn)
  (let [o (new Cluster)]
    (when (some? (get arg :centroidId))
      (.setCentroidId o (long (get arg :centroidId))))
    (when (some? (get arg :count)) (.setCount o (long (get arg :count))))
    (when (some? (get arg :featureValues))
      (.setFeatureValues o
                         (mapv FeatureValue/from-edn (get arg :featureValues))))
    o))

(defn to-edn
  [^Cluster arg]
  (when arg
    (let [res (cond-> {}
                (.getCentroidId arg) (assoc :centroidId (.getCentroidId arg))
                (.getCount arg) (assoc :count (.getCount arg))
                (seq (.getFeatureValues arg)) (assoc :featureValues
                                                (mapv FeatureValue/to-edn
                                                  (.getFeatureValues arg))))]
      (global/strict! :gcp.api.services.bigquery.model/Cluster res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message containing the information about one cluster.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/Cluster}
   [:centroidId
    {:getter-doc "Centroid id.\n\n@return value or {@code null} for none",
     :setter-doc
       "Centroid id.\n\n@param centroidId centroidId or {@code null} for none",
     :optional true} :i64]
   [:count
    {:getter-doc
       "Count of training data rows that were assigned to this cluster.\n\n@return value or {@code null} for none",
     :setter-doc
       "Count of training data rows that were assigned to this cluster.\n\n@param count count or {@code null} for none",
     :optional true} :i64]
   [:featureValues
    {:getter-doc
       "Values of highly variant features for this cluster.\n\n@return value or {@code null} for none",
     :setter-doc
       "Values of highly variant features for this cluster.\n\n@param featureValues featureValues or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/FeatureValue]]])

(global/include-registry! "gcp.api.services.bigquery.model.Cluster"
                          {:gcp.api.services.bigquery.model/Cluster schema})