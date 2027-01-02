;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.FeatureValue
  {:doc
     "Representative value of a single feature within the cluster.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.FeatureValue"
   :gcp.dev/certification
     {:base-seed 1798842817362
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817362 :standard 1798842817363 :stress 1798842817364}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.368125981Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let not= some->> some?
                   when])
  (:require [gcp.api.services.bigquery.model.CategoricalValue :as
             CategoricalValue]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model FeatureValue]))

(declare from-edn to-edn)

(defn ^FeatureValue from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/FeatureValue arg :from-edn)
  (let [o (new FeatureValue)]
    (when (some? (get arg :categoricalValue))
      (.setCategoricalValue o
                            (CategoricalValue/from-edn
                              (get arg :categoricalValue))))
    (when (some? (get arg :featureColumn))
      (.setFeatureColumn o (get arg :featureColumn)))
    (when (some? (get arg :numericalValue))
      (.setNumericalValue o (double (get arg :numericalValue))))
    o))

(defn to-edn
  [^FeatureValue arg]
  (when arg
    (let [res (cond-> {}
                (.getCategoricalValue arg) (assoc :categoricalValue
                                             (CategoricalValue/to-edn
                                               (.getCategoricalValue arg)))
                (some->> (.getFeatureColumn arg)
                         (not= ""))
                  (assoc :featureColumn (.getFeatureColumn arg))
                (.getNumericalValue arg) (assoc :numericalValue
                                           (.getNumericalValue arg)))]
      (global/strict! :gcp.api.services.bigquery.model/FeatureValue res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Representative value of a single feature within the cluster.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/FeatureValue}
   [:categoricalValue {:optional true, :doc "The categorical feature value."}
    :gcp.api.services.bigquery.model/CategoricalValue]
   [:featureColumn {:optional true, :doc "The feature column name."}
    [:string {:min 1, :gen/max 1}]]
   [:numericalValue
    {:optional true,
     :doc
       "The numerical feature value. This is the centroid value for this feature."}
    :f64]])

(global/include-registry! "gcp.api.services.bigquery.model.FeatureValue"
                          {:gcp.api.services.bigquery.model/FeatureValue
                             schema})