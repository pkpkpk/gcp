;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.GlobalExplanation
  {:doc
     "Global explanations containing the top most important features after training.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.GlobalExplanation"
   :gcp.dev/certification
     {:base-seed 1798637194811
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637194811 :standard 1798637194812 :stress 1798637194813}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:34.815296403Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.api.services.bigquery.model.Explanation :as Explanation]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model GlobalExplanation]))

(declare from-edn to-edn)

(defn ^GlobalExplanation from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/GlobalExplanation
                  arg
                  :from-edn)
  (let [o (new GlobalExplanation)]
    (when (some? (get arg :classLabel))
      (.setClassLabel o (get arg :classLabel)))
    (when (some? (get arg :explanations))
      (.setExplanations o (mapv Explanation/from-edn (get arg :explanations))))
    o))

(defn to-edn
  [^GlobalExplanation arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getClassLabel arg)
                         (not= ""))
                  (assoc :classLabel (.getClassLabel arg))
                (seq (.getExplanations arg)) (assoc :explanations
                                               (mapv Explanation/to-edn
                                                 (.getExplanations arg))))]
      (global/strict! :gcp.api.services.bigquery.model/GlobalExplanation
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Global explanations containing the top most important features after training.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/GlobalExplanation}
   [:classLabel
    {:getter-doc
       "Class label for this set of global explanations. Will be empty/null for binary logistic and\nlinear regression models. Sorted alphabetically in descending order.\n\n@return value or {@code null} for none",
     :setter-doc
       "Class label for this set of global explanations. Will be empty/null for binary logistic and\nlinear regression models. Sorted alphabetically in descending order.\n\n@param classLabel classLabel or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]
   [:explanations
    {:getter-doc
       "A list of the top global explanations. Sorted by absolute value of attribution in descending\norder.\n\n@return value or {@code null} for none",
     :setter-doc
       "A list of the top global explanations. Sorted by absolute value of attribution in descending\norder.\n\n@param explanations explanations or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/Explanation]]])

(global/include-registry! "gcp.api.services.bigquery.model.GlobalExplanation"
                          {:gcp.api.services.bigquery.model/GlobalExplanation
                             schema})