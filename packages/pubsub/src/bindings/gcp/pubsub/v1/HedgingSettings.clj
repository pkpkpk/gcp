;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.HedgingSettings
  {:doc "Settings for configuring publish hedging."
   :file-git-sha "b30261580448957aac78023b18f28874411369c1"
   :fqcn "com.google.cloud.pubsub.v1.HedgingSettings"
   :gcp.dev/certification
     {:base-seed 1798407935759
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407935759 :standard 1798407935760 :stress 1798407935761}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:45:45.270516899Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.pubsub.v1 HedgingSettings
            HedgingSettings$Builder]))

(declare from-edn to-edn)

(defn ^HedgingSettings from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/HedgingSettings arg :from-edn)
  (let [builder (HedgingSettings/newBuilder)]
    (when (some? (get arg :hedgeDelay))
      (.setHedgeDelay builder (get arg :hedgeDelay)))
    (when (some? (get arg :maxTokens))
      (.setMaxTokens builder (int (get arg :maxTokens))))
    (when (some? (get arg :refillRatio))
      (.setRefillRatio builder (float (get arg :refillRatio))))
    (.build builder)))

(defn to-edn
  [^HedgingSettings arg]
  {:post [(global/strict! :gcp.pubsub.v1/HedgingSettings % :to-edn)]}
  (when arg
    (cond-> {}
      (.getHedgeDelay arg) (assoc :hedgeDelay (.getHedgeDelay arg))
      (.getMaxTokens arg) (assoc :maxTokens (.getMaxTokens arg))
      (.getRefillRatio arg) (assoc :refillRatio (.getRefillRatio arg)))))

(def schema
  [:map
   {:closed true,
    :doc "Settings for configuring publish hedging.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.pubsub.v1/HedgingSettings}
   [:hedgeDelay
    {:optional true,
     :getter-doc
       "Returns the configured hedging delay.\n\n@return the hedging delay.",
     :setter-doc
       "Allows hedging delay to be configurable.\n\n@param delay the hedging delay, must be 0.1s <= HedgeDelay <= 10s.\n@return this builder."}
    (global/duration-range {:min-ms 100, :max-ms 10000})]
   [:maxTokens
    {:optional true,
     :getter-doc
       "Returns the maximum number of tokens in the token bucket rate limiter.\n\n@return the max tokens.",
     :setter-doc
       "Allows the maximum number of tokens in the bucket to be configurable.\n\n@param maxTokens the maximum number of tokens, must be 0 < MaxTokens <= 250.\n@return this builder."}
    [:int {:min 1, :max 250}]]
   [:refillRatio
    {:optional true,
     :getter-doc
       "Returns the token bucket refill ratio per successful request.\n\n@return the refill ratio.",
     :setter-doc
       "Allows the token bucket refill rate to be configurable.\n\n@param refillRatio the refill rate (tokens per successful request), must be 0.001 <=\n    RefillRatio <= 0.2.\n@return this builder."}
    (global/float-range {:min 0.001, :max 0.2, :base :f32})]])

(global/include-registry! "gcp.pubsub.v1.HedgingSettings"
                          {:gcp.pubsub.v1/HedgingSettings schema})