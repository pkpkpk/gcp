(ns gcp.storage.custom.StorageOptions
  {:fqcn "com.google.cloud.storage.StorageOptions"}
  (:require [gcp.foreign.com.google.api.gax.retrying :as gax-retrying]
            gcp.foreign.io.opentelemetry.api
            [gcp.global :as g]
            [gcp.storage.BlobWriteSessionConfigs :as BlobWriteSessionConfigs]
            [gcp.storage.custom.StorageRetryStrategy :as StorageRetryStrategy])
  (:import (com.google.cloud.storage
             GrpcStorageOptions
             GrpcStorageOptions$Builder
             HttpStorageOptions
             Storage
             StorageOptions
             StorageOptions$Builder)))

(def ^:private grpc-only-keys
  #{:attemptDirectPath
    :attemptDirectPathXdsOverInterconnect
    :enableGrpcClientMetrics
    :terminationAwaitJavaTimeDuration
    :grpcInterceptorProvider})

(def schema
  [:or
   {:closed       true
    :doc          nil
    :gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage/StorageOptions}
   (g/instance-schema com.google.cloud.storage.StorageOptions)
   [:maybe
    [:map {:closed true}
     [:transport {:optional true} [:enum :http :grpc]]
     [:projectId {:optional true} :string]
     [:host {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:apiTracerFactory {:optional true} (g/instance-schema com.google.api.gax.tracing.ApiTracerFactory)]
     [:clientLibToken {:optional true} :string]
     [:clock {:optional true} (g/instance-schema com.google.api.core.ApiClock)]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]
     [:headerProvider {:optional true :write-only? true} (g/instance-schema com.google.api.gax.rpc.HeaderProvider)]
     [:universeDomain {:optional true} :string]
     [:useJwtAccessWithScope {:optional true} :boolean]
     [:retrySettings {:optional true} ::gax-retrying/RetrySettings]
     [:version {:optional true :read-only? true} :string]
     [:openTelemetry
      {:optional   true
       :getter-doc "@since 2.47.0 This new api is in preview and is subject to breaking changes."
       :setter-doc "Enable OpenTelemetry Tracing and provide an instance for the client to use.

                 @param openTelemetry User defined instance of OpenTelemetry to be used by the library
                 @since 2.47.0 This new api is in preview and is subject to breaking changes."}
      :gcp.foreign.io.opentelemetry.api/OpenTelemetry]
     [:blobWriteSessionConfig {:optional true :write-only? true} :gcp.storage/BlobWriteSessionConfigs]
     [:storageRetryStrategy {:optional true :write-only? true} :gcp.storage/StorageRetryStrategy]
     [:transportOptions {:optional true} (g/instance-schema com.google.cloud.TransportOptions)]
     [:enableOtelMetrics {:optional true} :boolean]
     [:enableOtelDebugMetrics {:optional true} :boolean]
     [:meterProvider {:optional true} (g/instance-schema io.opentelemetry.api.metrics.MeterProvider)]
     [:metricInterval {:optional true} :Duration]
     [:attemptDirectPath {:optional true :write-only? true} :boolean]
     [:attemptDirectPathXdsOverInterconnect {:optional true :write-only? true} :boolean]
     [:enableGrpcClientMetrics {:optional true :write-only? true} :boolean]
     [:terminationAwaitJavaTimeDuration {:optional true :write-only? true} :Duration]
     [:grpcInterceptorProvider {:optional true :write-only? true} (g/instance-schema com.google.api.gax.grpc.GrpcInterceptorProvider)]]]])

(defn- apply-common-options!
  [^StorageOptions$Builder builder arg]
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
  (some->> (:openTelemetry arg) (.setOpenTelemetry builder))
  (some->> (:blobWriteSessionConfig arg) BlobWriteSessionConfigs/from-edn (.setBlobWriteSessionConfig builder))
  (some->> (:storageRetryStrategy arg) StorageRetryStrategy/from-edn (.setStorageRetryStrategy builder))
  (when-some [transportOptions (get arg :transportOptions)]
    (.setTransportOptions builder transportOptions))
  (when (some? (get arg :enableOtelMetrics))
    (.setEnableOtelMetrics builder (boolean (get arg :enableOtelMetrics))))
  (when (some? (get arg :enableOtelDebugMetrics))
    (.setEnableOtelDebugMetrics builder (boolean (get arg :enableOtelDebugMetrics))))
  (some->> (get arg :meterProvider) (.setMeterProvider builder))
  (some->> (get arg :metricInterval) (.setMetricInterval builder))
  builder)

(defn ^StorageOptions from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.storage/StorageOptions arg)
   (cond
     (instance? StorageOptions arg)
     arg

     (nil? arg)
     (StorageOptions/getDefaultInstance)

     :else
     (let [has-grpc-keys? (some #(contains? arg %) grpc-only-keys)
           transport      (:transport arg)]
       (when (and (= :http transport) has-grpc-keys?)
         (throw (ex-info "gRPC-only StorageOptions keys cannot be used with :transport :http"
                         {:arg arg})))
       (if (or (= :grpc transport) has-grpc-keys?)
         (let [^GrpcStorageOptions$Builder builder (StorageOptions/grpc)]
           (apply-common-options! builder arg)
           (when (some? (get arg :attemptDirectPath))
             (.setAttemptDirectPath builder (boolean (get arg :attemptDirectPath))))
           (when (some? (get arg :attemptDirectPathXdsOverInterconnect))
             (.setAttemptDirectPathXdsOverInterconnect builder (boolean (get arg :attemptDirectPathXdsOverInterconnect))))
           (when (some? (get arg :enableGrpcClientMetrics))
             (.setEnableGrpcClientMetrics builder (boolean (get arg :enableGrpcClientMetrics))))
           (some->> (get arg :terminationAwaitJavaTimeDuration)
                    (.setTerminationAwaitJavaTimeDuration builder))
           (some->> (get arg :grpcInterceptorProvider)
                    (.setGrpcInterceptorProvider builder))
           (.build builder))
         (let [builder (StorageOptions/http)]
           (apply-common-options! builder arg)
           (.build builder)))))))

(defn to-edn [^StorageOptions arg]
  {:post [(g/strict! :gcp.storage/StorageOptions %)]}
  (cond-> {:version (.getLibraryVersion arg)}
    (instance? GrpcStorageOptions arg)    (assoc :transport :grpc)
    (instance? HttpStorageOptions arg)    (assoc :transport :http)
    (.getProjectId arg)                   (assoc :projectId (.getProjectId arg))
    (.getHost arg)                        (assoc :host (.getHost arg))
    (.getQuotaProjectId arg)              (assoc :quotaProjectId (.getQuotaProjectId arg))
    (.getApiTracerFactory arg)            (assoc :apiTracerFactory (.getApiTracerFactory arg))
    (.getClientLibToken arg)              (assoc :clientLibToken (.getClientLibToken arg))
    (.getClock arg)                       (assoc :clock (.getClock arg))
    (.getCredentials arg)                 (assoc :credentials (.getCredentials arg))
    (.getUniverseDomain arg)              (assoc :universeDomain (.getUniverseDomain arg))
    (some? (.getUseJwtAccessWithScope arg)) (assoc :useJwtAccessWithScope (.getUseJwtAccessWithScope arg))
    (.getRetrySettings arg)               (assoc :retrySettings (gax-retrying/RetrySettings-to-edn (.getRetrySettings arg)))
    (.getOpenTelemetry arg)               (assoc :openTelemetry (.getOpenTelemetry arg))
    (.getTransportOptions arg)            (assoc :transportOptions (.getTransportOptions arg))
    (some? (.isEnableOtelMetrics arg))      (assoc :enableOtelMetrics (.isEnableOtelMetrics arg))
    (some? (.isEnableOtelDebugMetrics arg)) (assoc :enableOtelDebugMetrics (.isEnableOtelDebugMetrics arg))
    (.getMeterProvider arg)                 (assoc :meterProvider (.getMeterProvider arg))
    (.getMetricInterval arg)                (assoc :metricInterval (.getMetricInterval arg))))

(defn ^String get-library-version
  ([]
   (get-library-version nil))
  ([arg]
   (.getLibraryVersion (from-edn arg))))

(defn ^Storage get-service [arg]
  (if (instance? Storage arg)
    arg
    (.getService (from-edn arg))))

(g/include-registry! "gcp.storage.StorageOptions" {:gcp.storage/StorageOptions schema})
