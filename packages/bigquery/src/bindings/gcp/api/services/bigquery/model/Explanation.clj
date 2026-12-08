;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.Explanation
  {:doc
     "Explanation for a single feature.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.Explanation"
   :gcp.dev/certification
     {:base-seed 1796747489149
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1796747489149 :standard 1796747489150 :stress 1796747489151}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:31:30.667565354Z"}}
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
  {:post
     [(global/strict! :gcp.api.services.bigquery.model/Explanation % :to-edn)]}
  (when arg
    (cond-> {}
      (.getAttribution arg) (assoc :attribution (.getAttribution arg))
      (some->> (.getFeatureName arg)
               (not= ""))
        (assoc :featureName (.getFeatureName arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "Explanation for a single feature.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/Explanation}
   [:attribution
    {:getter-doc
       "Attribution of feature.\n\n@return value or {@code null} for none",
     :setter-doc
       "Attribution of feature.\n\n@param attribution attribution or {@code null} for none",
     :optional true} :f64]
   [:featureName
    {:getter-doc
       "The full feature name. For non-numerical features, will be formatted like `.`. Overall size of\nfeature name will always be truncated to first 120 characters.\n\n@return value or {@code null} for none",
     :setter-doc
       "The full feature name. For non-numerical features, will be formatted like `.`. Overall size of\nfeature name will always be truncated to first 120 characters.\n\n@param featureName featureName or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.api.services.bigquery.model.Explanation"
                          {:gcp.api.services.bigquery.model/Explanation schema})