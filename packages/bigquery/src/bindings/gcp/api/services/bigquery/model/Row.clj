;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.Row
  {:doc
     "A single row in the confusion matrix.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.Row"
   :gcp.dev/certification
     {:base-seed 1798637188478
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637188478 :standard 1798637188479 :stress 1798637188480}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:28.482674410Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.api.services.bigquery.model.BigqueryEntry :as BigqueryEntry]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model Row]))

(declare from-edn to-edn)

(defn ^Row from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/Row arg :from-edn)
  (let [o (new Row)]
    (when (some? (get arg :actualLabel))
      (.setActualLabel o (get arg :actualLabel)))
    (when (some? (get arg :entries))
      (.setEntries o (mapv BigqueryEntry/from-edn (get arg :entries))))
    o))

(defn to-edn
  [^Row arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getActualLabel arg)
                         (not= ""))
                  (assoc :actualLabel (.getActualLabel arg))
                (seq (.getEntries arg)) (assoc :entries
                                          (mapv BigqueryEntry/to-edn
                                            (.getEntries arg))))]
      (global/strict! :gcp.api.services.bigquery.model/Row res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A single row in the confusion matrix.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/Row}
   [:actualLabel
    {:getter-doc
       "The original label of this row.\n\n@return value or {@code null} for none",
     :setter-doc
       "The original label of this row.\n\n@param actualLabel actualLabel or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]
   [:entries
    {:getter-doc
       "Info describing predicted label distribution.\n\n@return value or {@code null} for none",
     :setter-doc
       "Info describing predicted label distribution.\n\n@param entries entries or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/BigqueryEntry]]])

(global/include-registry! "gcp.api.services.bigquery.model.Row"
                          {:gcp.api.services.bigquery.model/Row schema})