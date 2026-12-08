;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ArimaOrder
  {:doc
     "Arima order, can be used for both non-seasonal and seasonal parts.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ArimaOrder"
   :gcp.dev/certification
     {:base-seed 1796746110928
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1796746110928 :standard 1796746110929 :stress 1796746110930}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:08:32.470233749Z"}}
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