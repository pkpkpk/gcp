;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ArimaForecastingMetrics
  {:doc
     "Model evaluation metrics for ARIMA forecasting models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ArimaForecastingMetrics"
   :gcp.dev/certification
     {:base-seed 1798842817654
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817654 :standard 1798842817655 :stress 1798842817656}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.667117258Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.api.services.bigquery.model.ArimaFittingMetrics :as
             ArimaFittingMetrics]
            [gcp.api.services.bigquery.model.ArimaOrder :as ArimaOrder]
            [gcp.api.services.bigquery.model.ArimaSingleModelForecastingMetrics
             :as ArimaSingleModelForecastingMetrics]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model ArimaForecastingMetrics]))

(declare from-edn to-edn)

(defn ^ArimaForecastingMetrics from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/ArimaForecastingMetrics
                  arg
                  :from-edn)
  (let [o (new ArimaForecastingMetrics)]
    (when (some? (get arg :arimaFittingMetrics))
      (.setArimaFittingMetrics o
                               (mapv ArimaFittingMetrics/from-edn
                                 (get arg :arimaFittingMetrics))))
    (when (some? (get arg :arimaSingleModelForecastingMetrics))
      (.setArimaSingleModelForecastingMetrics
        o
        (mapv ArimaSingleModelForecastingMetrics/from-edn
          (get arg :arimaSingleModelForecastingMetrics))))
    (when (some? (get arg :hasDrift))
      (.setHasDrift o (seq (get arg :hasDrift))))
    (when (some? (get arg :nonSeasonalOrder))
      (.setNonSeasonalOrder o
                            (mapv ArimaOrder/from-edn
                              (get arg :nonSeasonalOrder))))
    (when (some? (get arg :seasonalPeriods))
      (.setSeasonalPeriods o (seq (get arg :seasonalPeriods))))
    (when (some? (get arg :timeSeriesId))
      (.setTimeSeriesId o (seq (get arg :timeSeriesId))))
    o))

(defn to-edn
  [^ArimaForecastingMetrics arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getArimaFittingMetrics arg))
                  (assoc :arimaFittingMetrics
                    (mapv ArimaFittingMetrics/to-edn
                      (.getArimaFittingMetrics arg)))
                (seq (.getArimaSingleModelForecastingMetrics arg))
                  (assoc :arimaSingleModelForecastingMetrics
                    (mapv ArimaSingleModelForecastingMetrics/to-edn
                      (.getArimaSingleModelForecastingMetrics arg)))
                (seq (.getHasDrift arg)) (assoc :hasDrift
                                           (seq (.getHasDrift arg)))
                (seq (.getNonSeasonalOrder arg))
                  (assoc :nonSeasonalOrder
                    (mapv ArimaOrder/to-edn (.getNonSeasonalOrder arg)))
                (seq (.getSeasonalPeriods arg))
                  (assoc :seasonalPeriods (seq (.getSeasonalPeriods arg)))
                (seq (.getTimeSeriesId arg)) (assoc :timeSeriesId
                                               (seq (.getTimeSeriesId arg))))]
      (global/strict! :gcp.api.services.bigquery.model/ArimaForecastingMetrics
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Model evaluation metrics for ARIMA forecasting models.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ArimaForecastingMetrics}
   [:arimaFittingMetrics {:optional true, :doc "Arima model fitting metrics."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/ArimaFittingMetrics]]
   [:arimaSingleModelForecastingMetrics
    {:optional true,
     :doc
       "Repeated as there can be many metric sets (one for each model) in auto-arima and the large-\nscale case."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/ArimaSingleModelForecastingMetrics]]
   [:hasDrift
    {:optional true,
     :doc
       "Whether Arima model fitted with drift or not. It is always false when d is not 1."}
    [:sequential {:min 1, :gen/max 2} :boolean]]
   [:nonSeasonalOrder {:optional true, :doc "Non-seasonal order."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.api.services.bigquery.model/ArimaOrder]]
   [:seasonalPeriods
    {:optional true,
     :doc
       "Seasonal periods. Repeated because multiple periods are supported for one time series."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:timeSeriesId
    {:optional true,
     :doc "Id to differentiate different time series for the large-scale case."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry!
  "gcp.api.services.bigquery.model.ArimaForecastingMetrics"
  {:gcp.api.services.bigquery.model/ArimaForecastingMetrics schema})