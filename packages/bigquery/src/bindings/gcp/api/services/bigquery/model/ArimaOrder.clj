;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ArimaOrder
  {:doc
     "Arima order, can be used for both non-seasonal and seasonal parts.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ArimaOrder"
   :gcp.dev/certification
     {:base-seed 1798842806433
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842806433 :standard 1798842806434 :stress 1798842806435}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:26.436609718Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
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
  (when arg
    (let [res (cond-> {}
                (.getD arg) (assoc :d (.getD arg))
                (.getP arg) (assoc :p (.getP arg))
                (.getQ arg) (assoc :q (.getQ arg)))]
      (global/strict! :gcp.api.services.bigquery.model/ArimaOrder res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Arima order, can be used for both non-seasonal and seasonal parts.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ArimaOrder}
   [:d {:optional true, :doc "Order of the differencing part."} :i64]
   [:p {:optional true, :doc "Order of the autoregressive part."} :i64]
   [:q {:optional true, :doc "Order of the moving-average part."} :i64]])

(global/include-registry! "gcp.api.services.bigquery.model.ArimaOrder"
                          {:gcp.api.services.bigquery.model/ArimaOrder schema})