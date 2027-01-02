;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.ArimaModelInfo
  {:doc
     "Arima model information.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.ArimaModelInfo"
   :gcp.dev/certification
     {:base-seed 1798842806479
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842806479 :standard 1798842806480 :stress 1798842806481}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:26.489772602Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.api.services.bigquery.model.ArimaCoefficients :as
             ArimaCoefficients]
            [gcp.api.services.bigquery.model.ArimaFittingMetrics :as
             ArimaFittingMetrics]
            [gcp.api.services.bigquery.model.ArimaOrder :as ArimaOrder]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model ArimaModelInfo]))

(declare from-edn to-edn)

(defn ^ArimaModelInfo from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/ArimaModelInfo arg :from-edn)
  (let [o (new ArimaModelInfo)]
    (when (some? (get arg :arimaCoefficients))
      (.setArimaCoefficients o
                             (ArimaCoefficients/from-edn
                               (get arg :arimaCoefficients))))
    (when (some? (get arg :arimaFittingMetrics))
      (.setArimaFittingMetrics o
                               (ArimaFittingMetrics/from-edn
                                 (get arg :arimaFittingMetrics))))
    (when (some? (get arg :hasDrift)) (.setHasDrift o (get arg :hasDrift)))
    (when (some? (get arg :hasHolidayEffect))
      (.setHasHolidayEffect o (get arg :hasHolidayEffect)))
    (when (some? (get arg :hasSpikesAndDips))
      (.setHasSpikesAndDips o (get arg :hasSpikesAndDips)))
    (when (some? (get arg :hasStepChanges))
      (.setHasStepChanges o (get arg :hasStepChanges)))
    (when (some? (get arg :nonSeasonalOrder))
      (.setNonSeasonalOrder o
                            (ArimaOrder/from-edn (get arg :nonSeasonalOrder))))
    (when (some? (get arg :seasonalPeriods))
      (.setSeasonalPeriods o (seq (get arg :seasonalPeriods))))
    (when (some? (get arg :timeSeriesId))
      (.setTimeSeriesId o (get arg :timeSeriesId)))
    (when (some? (get arg :timeSeriesIds))
      (.setTimeSeriesIds o (seq (get arg :timeSeriesIds))))
    o))

(defn to-edn
  [^ArimaModelInfo arg]
  (when arg
    (let [res (cond-> {}
                (.getArimaCoefficients arg) (assoc :arimaCoefficients
                                              (ArimaCoefficients/to-edn
                                                (.getArimaCoefficients arg)))
                (.getArimaFittingMetrics arg)
                  (assoc :arimaFittingMetrics
                    (ArimaFittingMetrics/to-edn (.getArimaFittingMetrics arg)))
                (.getHasDrift arg) (assoc :hasDrift (.getHasDrift arg))
                (.getHasHolidayEffect arg) (assoc :hasHolidayEffect
                                             (.getHasHolidayEffect arg))
                (.getHasSpikesAndDips arg) (assoc :hasSpikesAndDips
                                             (.getHasSpikesAndDips arg))
                (.getHasStepChanges arg) (assoc :hasStepChanges
                                           (.getHasStepChanges arg))
                (.getNonSeasonalOrder arg) (assoc :nonSeasonalOrder
                                             (ArimaOrder/to-edn
                                               (.getNonSeasonalOrder arg)))
                (seq (.getSeasonalPeriods arg))
                  (assoc :seasonalPeriods (seq (.getSeasonalPeriods arg)))
                (some->> (.getTimeSeriesId arg)
                         (not= ""))
                  (assoc :timeSeriesId (.getTimeSeriesId arg))
                (seq (.getTimeSeriesIds arg)) (assoc :timeSeriesIds
                                                (seq (.getTimeSeriesIds arg))))]
      (global/strict! :gcp.api.services.bigquery.model/ArimaModelInfo
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Arima model information.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/ArimaModelInfo}
   [:arimaCoefficients {:optional true, :doc "Arima coefficients."}
    :gcp.api.services.bigquery.model/ArimaCoefficients]
   [:arimaFittingMetrics {:optional true, :doc "Arima fitting metrics."}
    :gcp.api.services.bigquery.model/ArimaFittingMetrics]
   [:hasDrift
    {:optional true,
     :doc
       "Whether Arima model fitted with drift or not. It is always false when d is not 1."}
    :boolean]
   [:hasHolidayEffect
    {:optional true,
     :doc
       "If true, holiday_effect is a part of time series decomposition result."}
    :boolean]
   [:hasSpikesAndDips
    {:optional true,
     :doc
       "If true, spikes_and_dips is a part of time series decomposition result."}
    :boolean]
   [:hasStepChanges
    {:optional true,
     :doc
       "If true, step_changes is a part of time series decomposition result."}
    :boolean]
   [:nonSeasonalOrder {:optional true, :doc "Non-seasonal order."}
    :gcp.api.services.bigquery.model/ArimaOrder]
   [:seasonalPeriods
    {:optional true,
     :doc
       "Seasonal periods. Repeated because multiple periods are supported for one time series."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:timeSeriesId
    {:optional true,
     :doc
       "The time_series_id value for this time series. It will be one of the unique values from the\ntime_series_id_column specified during ARIMA model training. Only present when\ntime_series_id_column training option was used."}
    [:string {:min 1, :gen/max 1}]]
   [:timeSeriesIds
    {:optional true,
     :doc
       "The tuple of time_series_ids identifying this time series. It will be one of the unique tuples\nof values present in the time_series_id_columns specified during ARIMA model training. Only\npresent when time_series_id_columns training option was used and the order of values here are\nsame as the order of time_series_id_columns."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.api.services.bigquery.model.ArimaModelInfo"
                          {:gcp.api.services.bigquery.model/ArimaModelInfo
                             schema})