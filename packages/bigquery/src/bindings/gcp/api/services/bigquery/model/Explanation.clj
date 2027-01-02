;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.Explanation
  {:doc
     "Explanation for a single feature.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.Explanation"
   :gcp.dev/certification
     {:base-seed 1798842818066
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842818066 :standard 1798842818067 :stress 1798842818068}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:38.069920073Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model Explanation]))

(declare from-edn to-edn)

(defn ^Explanation from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/Explanation arg :from-edn)
  (let [o (new Explanation)]
    (when (some? (get arg :attribution))
      (.setAttribution o (double (get arg :attribution))))
    (when (some? (get arg :featureName))
      (.setFeatureName o (get arg :featureName)))
    o))

(defn to-edn
  [^Explanation arg]
  (when arg
    (let [res (cond-> {}
                (.getAttribution arg) (assoc :attribution (.getAttribution arg))
                (some->> (.getFeatureName arg)
                         (not= ""))
                  (assoc :featureName (.getFeatureName arg)))]
      (global/strict! :gcp.api.services.bigquery.model/Explanation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Explanation for a single feature.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/Explanation}
   [:attribution {:optional true, :doc "Attribution of feature."} :f64]
   [:featureName
    {:optional true,
     :doc
       "The full feature name. For non-numerical features, will be formatted like `.`. Overall size of\nfeature name will always be truncated to first 120 characters."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.api.services.bigquery.model.Explanation"
                          {:gcp.api.services.bigquery.model/Explanation schema})