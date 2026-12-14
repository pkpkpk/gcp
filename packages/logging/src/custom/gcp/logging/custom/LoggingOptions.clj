(ns gcp.logging.custom.LoggingOptions
  {:fqcn "com.google.cloud.logging.LoggingOptions"}
  (:require [gcp.foreign.com.google.api.gax.batching :as gax-batching]
            [gcp.foreign.com.google.api.gax.retrying :as gax-retrying]
            [gcp.global :as g])
  (:import (com.google.cloud.logging Logging LoggingOptions LoggingOptions$Builder)))

(def schema
  [:or
   {:closed       true
    :doc          nil
    :gcp/category :accessor-with-builder
    :gcp/key      :gcp.logging/LoggingOptions}
   (g/instance-schema com.google.cloud.logging.LoggingOptions)
   [:maybe
    [:map {:closed true}
     [:projectId {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:host {:optional true} :string]
     [:apiTracerFactory {:optional true} (g/instance-schema com.google.api.gax.tracing.ApiTracerFactory)]
     [:clientLibToken {:optional true} :string]
     [:clock {:optional true} (g/instance-schema com.google.api.core.ApiClock)]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]
     [:headerProvider {:optional true :write-only? true} (g/instance-schema com.google.api.gax.rpc.HeaderProvider)]
     [:universeDomain {:optional true} :string]
     [:useJwtAccessWithScope {:optional true} :boolean]
     [:retrySettings {:optional true} ::gax-retrying/RetrySettings]
     [:batchingSettings {:optional true} ::gax-batching/BatchingSettings]
     [:autoPopulateMetadata {:optional true} :boolean]
     [:transportOptions {:optional true} (g/instance-schema com.google.cloud.TransportOptions)]
     [:version {:optional true :read-only? true} :string]]]])

(defn ^LoggingOptions from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.logging/LoggingOptions arg)
   (cond
     (instance? LoggingOptions arg)
     arg

     (nil? arg)
     (LoggingOptions/getDefaultInstance)

     :else
     (let [^LoggingOptions$Builder builder (LoggingOptions/newBuilder)]
       (some->> (get arg :projectId) (.setProjectId builder))
       (some->> (get arg :quotaProjectId) (.setQuotaProjectId builder))
       (some->> (get arg :host) (.setHost builder))
       (some->> (get arg :apiTracerFactory) (.setApiTracerFactory builder))
       (some->> (get arg :clientLibToken) (.setClientLibToken builder))
       (some->> (get arg :clock) (.setClock builder))
       (some->> (get arg :credentials) (.setCredentials builder))
       (some->> (get arg :headerProvider) (.setHeaderProvider builder))
       (some->> (get arg :universeDomain) (.setUniverseDomain builder))
       (when (some? (get arg :useJwtAccessWithScope))
         (.setUseJwtAccessWithScope builder (boolean (get arg :useJwtAccessWithScope))))
       (when-let [retrySettings (get arg :retrySettings)]
         (.setRetrySettings builder (gax-retrying/RetrySettings-from-edn retrySettings)))
       (when-let [batchingSettings (get arg :batchingSettings)]
         (.setBatchingSettings builder (gax-batching/BatchingSettings-from-edn batchingSettings)))
       (when (some? (get arg :autoPopulateMetadata))
         (.setAutoPopulateMetadata builder (boolean (get arg :autoPopulateMetadata))))
       (when-some [transportOptions (get arg :transportOptions)]
         (.setTransportOptions builder transportOptions))
       (.build builder)))))

(defn to-edn [^LoggingOptions arg]
  {:post [(g/strict! :gcp.logging/LoggingOptions %)]}
  (cond-> {:version (.getLibraryVersion arg)}
    (.getProjectId arg)                   (assoc :projectId (.getProjectId arg))
    (.getQuotaProjectId arg)              (assoc :quotaProjectId (.getQuotaProjectId arg))
    (.getHost arg)                        (assoc :host (.getHost arg))
    (.getApiTracerFactory arg)            (assoc :apiTracerFactory (.getApiTracerFactory arg))
    (.getClientLibToken arg)              (assoc :clientLibToken (.getClientLibToken arg))
    (.getClock arg)                       (assoc :clock (.getClock arg))
    (.getCredentials arg)                 (assoc :credentials (.getCredentials arg))
    (.getUniverseDomain arg)              (assoc :universeDomain (.getUniverseDomain arg))
    (some? (.getUseJwtAccessWithScope arg)) (assoc :useJwtAccessWithScope (.getUseJwtAccessWithScope arg))
    (.getRetrySettings arg)               (assoc :retrySettings (gax-retrying/RetrySettings-to-edn (.getRetrySettings arg)))
    (.getBatchingSettings arg)            (assoc :batchingSettings (gax-batching/BatchingSettings-to-edn (.getBatchingSettings arg)))
    (some? (.getAutoPopulateMetadata arg)) (assoc :autoPopulateMetadata (.getAutoPopulateMetadata arg))
    (.getTransportOptions arg)            (assoc :transportOptions (.getTransportOptions arg))))

(defn ^String get-library-version
  ([]
   (get-library-version nil))
  ([arg]
   (.getLibraryVersion (from-edn arg))))

(defn ^Logging get-service [arg]
  (if (instance? Logging arg)
    arg
    (.getService (from-edn arg))))

(g/include-registry! "gcp.logging.LoggingOptions" {:gcp.logging/LoggingOptions schema})
