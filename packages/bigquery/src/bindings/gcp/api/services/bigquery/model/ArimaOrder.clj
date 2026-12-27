;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ArimaOrder
  {:doc
     "Arima order, can be used for both non-seasonal and seasonal parts.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ArimaOrder"
   :gcp.dev/certification
     {:base-seed 1798404801785
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798404801785 :standard 1798404801786 :stress 1798404801787}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:53:23.154907432Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model ArimaOrder]))

(declare from-edn to-edn)

(defn ^ArimaOrder from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/ArimaOrder arg :from-edn)
  (let [o (new ArimaOrder)]
    (when (some? (get arg :d)) (.setD o (long (get arg :d))))
    (when (some? (get arg :p)) (.setP o (long (get arg :p))))
    (when (some? (get arg :q)) (.setQ o (long (get arg :q))))
    o))

(defn to-edn
  [^ArimaOrder arg]
  {:post
     [(global/strict! :gcp.api.services.bigquery.model/ArimaOrder % :to-edn)]}
  (when arg
    (cond-> {}
      (.getD arg) (assoc :d (.getD arg))
      (.getP arg) (assoc :p (.getP arg))
      (.getQ arg) (assoc :q (.getQ arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "Arima order, can be used for both non-seasonal and seasonal parts.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ArimaOrder}
   [:d
    {:getter-doc
       "Order of the differencing part.\n\n@return value or {@code null} for none",
     :setter-doc
       "Order of the differencing part.\n\n@param d d or {@code null} for none",
     :optional true} :i64]
   [:p
    {:getter-doc
       "Order of the autoregressive part.\n\n@return value or {@code null} for none",
     :setter-doc
       "Order of the autoregressive part.\n\n@param p p or {@code null} for none",
     :optional true} :i64]
   [:q
    {:getter-doc
       "Order of the moving-average part.\n\n@return value or {@code null} for none",
     :setter-doc
       "Order of the moving-average part.\n\n@param q q or {@code null} for none",
     :optional true} :i64]])

(global/include-registry! "gcp.api.services.bigquery.model.ArimaOrder"
                          {:gcp.api.services.bigquery.model/ArimaOrder schema})