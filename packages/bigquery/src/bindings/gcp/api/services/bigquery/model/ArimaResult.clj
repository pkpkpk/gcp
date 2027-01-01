;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ArimaResult
  {:doc
     "(Auto-)arima fitting result. Wrap everything in ArimaResult for easier refactoring if we want to\nuse model-specific iteration results.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ArimaResult"
   :gcp.dev/certification
     {:base-seed 1798637184448
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637184448 :standard 1798637184449 :stress 1798637184450}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:24.463586932Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.api.services.bigquery.model.ArimaModelInfo :as ArimaModelInfo]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model ArimaResult]))

(declare from-edn to-edn)

(defn ^ArimaResult from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/ArimaResult arg :from-edn)
  (let [o (new ArimaResult)]
    (when (some? (get arg :arimaModelInfo))
      (.setArimaModelInfo o
                          (mapv ArimaModelInfo/from-edn
                            (get arg :arimaModelInfo))))
    (when (some? (get arg :seasonalPeriods))
      (.setSeasonalPeriods o (seq (get arg :seasonalPeriods))))
    o))

(defn to-edn
  [^ArimaResult arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getArimaModelInfo arg)) (assoc :arimaModelInfo
                                                 (mapv ArimaModelInfo/to-edn
                                                   (.getArimaModelInfo arg)))
                (seq (.getSeasonalPeriods arg))
                  (assoc :seasonalPeriods (seq (.getSeasonalPeriods arg))))]
      (global/strict! :gcp.api.services.bigquery.model/ArimaResult res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "(Auto-)arima fitting result. Wrap everything in ArimaResult for easier refactoring if we want to\nuse model-specific iteration results.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ArimaResult}
   [:arimaModelInfo
    {:getter-doc
       "This message is repeated because there are multiple arima models fitted in auto-arima. For non-\nauto-arima model, its size is one.\n\n@return value or {@code null} for none",
     :setter-doc
       "This message is repeated because there are multiple arima models fitted in auto-arima. For non-\nauto-arima model, its size is one.\n\n@param arimaModelInfo arimaModelInfo or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/ArimaModelInfo]]
   [:seasonalPeriods
    {:getter-doc
       "Seasonal periods. Repeated because multiple periods are supported for one time series.\n\n@return value or {@code null} for none",
     :setter-doc
       "Seasonal periods. Repeated because multiple periods are supported for one time series.\n\n@param seasonalPeriods seasonalPeriods or {@code null} for none",
     :optional true}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.api.services.bigquery.model.ArimaResult"
                          {:gcp.api.services.bigquery.model/ArimaResult schema})