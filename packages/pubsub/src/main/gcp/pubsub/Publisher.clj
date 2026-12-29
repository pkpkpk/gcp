(ns gcp.pubsub.Publisher
  {:fqcn "com.google.cloud.pubsub.v1.Publisher"}
  (:require
   [gcp.foreign.com.google.api.gax.batching :as batching]
   [gcp.foreign.com.google.api.gax.retrying :as retrying]
   gcp.foreign.io.opentelemetry.api
   [gcp.global :as g]
   [gcp.pubsub.v1.HedgingSettings :as HedgingSettings]
   [gcp.pubsub.v1.PubsubMessage :as pubsub-msg]
   [gcp.pubsub.v1.TopicName :as TopicName]
   [jsonista.core :as j])
  (:import
   (com.google.api.core ApiFuture ApiFutureCallback ApiFutures)
   (com.google.api.gax.core CredentialsProvider NoCredentialsProvider)
   (com.google.api.gax.grpc GrpcTransportChannel)
   (com.google.api.gax.rpc FixedTransportChannelProvider TransportChannelProvider)
   (com.google.cloud.pubsub.v1 Publisher)
   (com.google.common.util.concurrent MoreExecutors)
   (com.google.protobuf ByteString)
   (com.google.pubsub.v1 PubsubMessage)
   (io.grpc ManagedChannel ManagedChannelBuilder)
   (java.util Collections IdentityHashMap Map)
   (java.util.concurrent TimeUnit)))

(def schema
  [:map {:closed true
         :gcp/category :accessor-with-builder
         :gcp/key :gcp.pubsub/Publisher}
   [:topicName :gcp.pubsub.v1/TopicName]
   [:batchingSettings {:optional true} ::batching/BatchingSettings]
   [:retrySettings {:optional true} ::retrying/RetrySettings]
   [:hedgingSettings {:optional true
                      :doc "Sets the hedging settings for configuring publish hedging."}
    :gcp.pubsub.v1/HedgingSettings]
   [:enableCompression {:optional true
                        :doc "Gives the ability to enable transport compression."}
    :boolean]
   [:compressionBytesThreshold {:optional true
                                  :doc "Sets the threshold (in bytes) above which messages are compressed for transport."}
    :i64]
   [:enableMessageOrdering {:optional true
                            :doc "Sets the message ordering option."}
    :boolean]
   [:endpoint {:optional true
               :doc "Gives the ability to override the gRPC endpoint."}
    :non-empty-string]
   [:universeDomain {:optional true
                     :doc "Gives the ability to override the universe domain."}
    :non-empty-string]
   [:enableOpenTelemetryTracing {:optional true
                                 :doc "Gives the ability to enable Open Telemetry Tracing"} :boolean]
   [:openTelemetry {:optional true
                    :doc "Sets the instance of OpenTelemetry for the Publisher class."}
    (g/instance-schema io.opentelemetry.api.OpenTelemetry)]
   [:credentialsProvider {:optional true
                          :doc "Sets the CredentialsProvider for authenticating publish calls."}
    (g/instance-schema com.google.api.gax.core.CredentialsProvider)]
   [:channelProvider {:optional true
                      :doc "Sets the TransportChannelProvider for Pub/Sub RPCs."}
    (g/instance-schema com.google.api.gax.rpc.TransportChannelProvider)]
   [:emulatorHost {:optional true
                   :doc "Explicit Pub/Sub emulator host:port override (falls back to PUBSUB_EMULATOR_HOST)."}
    :non-empty-string]])

;; Identity-keyed map lets from-edn return a raw ^Publisher (preserving Java interop)
;; while still guaranteeing any emulator ManagedChannel we created is closed on shutdown.
(defonce ^:private ^Map emulator-channels
  (Collections/synchronizedMap (IdentityHashMap.)))

(defn tracked-emulator-channel
  "Returns the managed emulator ManagedChannel associated with `publisher`, if any."
  ^ManagedChannel [publisher]
  (.get emulator-channels publisher))

(defn ^Publisher from-edn
  "Builds a com.google.cloud.pubsub.v1.Publisher from an EDN configuration map.
   When :emulatorHost or PUBSUB_EMULATOR_HOST is set (and :channelProvider is omitted),
   wires a plaintext ManagedChannel and tracks it for cleanup in `shutdown`."
  {:gcp/contract {:arities {1 [:catn [:arg :gcp.pubsub/Publisher]]}
                  :returns {:handle true :class 'com.google.cloud.pubsub.v1.Publisher :doc "Configured Pub/Sub Publisher instance"}}}
  [arg]
  (g/strict! :gcp.pubsub/Publisher arg)
  (let [topicName (TopicName/from-edn (:topicName arg))
        builder   (Publisher/newBuilder topicName)]
    (when-let [batchingSettings (:batchingSettings arg)]
      (.setBatchingSettings builder (batching/BatchingSettings-from-edn batchingSettings)))
    (when-let [retrySettings (:retrySettings arg)]
      (.setRetrySettings builder (retrying/RetrySettings-from-edn retrySettings)))
    (when-let [hedgingSettings (:hedgingSettings arg)]
      (.setHedgingSettings builder (HedgingSettings/from-edn hedgingSettings)))
    (when (some? (:enableCompression arg))
      (.setEnableCompression builder (boolean (:enableCompression arg))))
    (when (some? (:compressionBytesThreshold arg))
      (.setCompressionBytesThreshold builder (long (:compressionBytesThreshold arg))))
    (when (some? (:enableMessageOrdering arg))
      (.setEnableMessageOrdering builder (boolean (:enableMessageOrdering arg))))
    (when-let [endpoint (:endpoint arg)]
      (.setEndpoint builder endpoint))
    (when-let [universeDomain (:universeDomain arg)]
      (.setUniverseDomain builder universeDomain))
    (when (some? (:enableOpenTelemetryTracing arg))
      (.setEnableOpenTelemetryTracing builder (boolean (:enableOpenTelemetryTracing arg))))
    (some->> (:openTelemetry arg) (.setOpenTelemetry builder))
    (some->> (:credentialsProvider arg) (.setCredentialsProvider builder))
    (some->> (:channelProvider arg) (.setChannelProvider builder))
    (let [emulator-host (when (nil? (:channelProvider arg))
                          (or (:emulatorHost arg) (System/getenv "PUBSUB_EMULATOR_HOST")))
          ^ManagedChannel ch (when emulator-host
                               (let [channel            ^ManagedChannel (-> (ManagedChannelBuilder/forTarget emulator-host)
                                                                            (.usePlaintext)
                                                                            (.build))
                                     transport-provider ^TransportChannelProvider (FixedTransportChannelProvider/create (GrpcTransportChannel/create channel))]
                                 (when (nil? (:credentialsProvider arg))
                                   (.setCredentialsProvider builder (NoCredentialsProvider/create)))
                                 (.setChannelProvider builder transport-provider)
                                 channel))
          publisher (.build builder)]
      (when ch
        (.put emulator-channels publisher ch))
      publisher)))

(defn ^boolean shutdown
  "Shuts down `publisher`, awaits termination, and cleanly closes any tracked emulator ManagedChannel."
  {:gcp/contract {:arities {1 [:catn [:publisher :any]]
                            3 [:catn [:publisher :any] [:timeout :i64] [:unit :any]]}
                  :returns {:schema :boolean}}}
  ([^Publisher publisher]
   (shutdown publisher 30 TimeUnit/SECONDS))
  ([^Publisher publisher timeout ^TimeUnit unit]
   (try
     (.shutdown publisher)
     (.awaitTermination publisher (long timeout) unit)
     (finally
       (when-let [^ManagedChannel mc (.remove emulator-channels publisher)]
         (.shutdown mc)
         (try
           (when-not (.awaitTermination mc 5 TimeUnit/SECONDS)
             (.shutdownNow mc))
           (catch InterruptedException _
             (.shutdownNow mc)
             (.interrupt (Thread/currentThread)))))))))

(defn publish-all-outstanding
  "Immediately publishes all currently buffered messages on `publisher`."
  {:gcp/contract {:arities {1 [:catn [:publisher :any]]}
                  :returns {:schema :nil}}}
  [^Publisher publisher]
  (.publishAllOutstanding publisher)
  nil)

(defn resume-publish
  "Resumes publishing for `ordering-key` after an ordered-delivery failure."
  {:gcp/contract {:arities {2 [:catn [:publisher :any] [:ordering-key :non-empty-string]]}
                  :returns {:schema :nil}}}
  [^Publisher publisher ^String ordering-key]
  (.resumePublish publisher ordering-key)
  nil)

(defn get-batching-settings
  "Returns the Publisher's active BatchingSettings as EDN."
  {:gcp/contract {:arities {1 [:catn [:publisher :any]]}
                  :returns {:schema :gcp.foreign.com.google.api.gax.batching/BatchingSettings :nullable? true}}}
  [^Publisher publisher]
  (some-> (.getBatchingSettings publisher) batching/BatchingSettings-to-edn))

(defn get-hedging-settings
  "Returns the Publisher's active HedgingSettings as EDN."
  {:gcp/contract {:arities {1 [:catn [:publisher :any]]}
                  :returns {:schema :gcp.pubsub.v1/HedgingSettings :nullable? true}}}
  [^Publisher publisher]
  (some-> (.getHedgingSettings publisher) HedgingSettings/to-edn))

(defn default-on-failure [^Throwable throwable msg]
  (throw (ex-info (str "publish-message error: " (.getMessage throwable))
                  {:cause throwable
                   :msg   msg})))

(defonce ^:dynamic *on-error* default-on-failure)

(defn- pubsub-message-map?
  [x]
  (and (map? x)
       (or (contains? x :attributes)
           (contains? x :orderingKey)
           (contains? x :data))
       (every? #{:attributes :data :messageId :orderingKey :publishTime} (keys x))))

(defn ^PubsubMessage coerce-pubsub-message
  "Converts a PubsubMessage instance, a :gcp.pubsub.v1/PubsubMessage EDN map
   (with :data as ByteString, byte[], or UTF-8 String; optional :attributes and :orderingKey),
   or an arbitrary EDN map (JSON-encoded to UTF-8) into a com.google.pubsub.v1.PubsubMessage."
  [msg]
  (cond
    (instance? PubsubMessage msg)
    msg

    (pubsub-message-map? msg)
    (let [normalized (cond-> msg
                       (instance? ByteString (:data msg))
                       (update :data #(.toByteArray ^ByteString %)))]
      (pubsub-msg/from-edn normalized))

    :else
    (let [message-data (ByteString/copyFromUtf8 (j/write-value-as-string msg))]
      (-> (PubsubMessage/newBuilder)
          (.setData message-data)
          (.build)))))

(defn ^ApiFuture publish
  "Publishes a PubsubMessage instance, :gcp.pubsub.v1/PubsubMessage EDN map, or JSON-encoded EDN map
   and returns the ApiFuture<String> message ID."
  {:gcp/contract {:arities {2 [:catn [:publisher :any] [:msg :any]]}
                  :returns {:handle true :class 'com.google.api.core.ApiFuture :doc "ApiFuture<String> resolving to the published message ID"}}}
  [^Publisher publisher msg]
  (.publish publisher ^PubsubMessage (coerce-pubsub-message msg)))

(defn ^ApiFuture publish-message
  "Publishes a message via `publisher`, attaches an optional failure callback
   `(fn on-failure [throwable msg] ...)`, and returns the ApiFuture<String> message ID.

   Accepts a full :gcp.pubsub.v1/PubsubMessage map (supporting :attributes, :orderingKey,
   and binary/string/ByteString :data), a PubsubMessage instance, or a legacy arbitrary EDN map
   (JSON-encoded as UTF-8)."
  {:gcp/contract {:arities {2 [:catn [:publisher :any] [:msg :any]]
                            3 [:catn [:publisher :any] [:msg :any] [:on-failure [:maybe 'ifn?]]]}
                  :returns {:handle true :class 'com.google.api.core.ApiFuture :doc "ApiFuture<String> resolving to the published message ID"}}}
  ([publisher msg]
   (publish-message publisher msg *on-error*))
  ([publisher msg on-failure]
   (let [future (publish publisher msg)]
     (when on-failure
       (ApiFutures/addCallback ^ApiFuture future
                               (reify ApiFutureCallback
                                 (onSuccess [_ _])
                                 (onFailure [_ throwable]
                                   (on-failure throwable msg)))
                               (MoreExecutors/directExecutor)))
     future)))

(g/include-registry! "gcp.pubsub.Publisher"
                      {:gcp.pubsub/Publisher schema})

(comment
  {:name "setChannelProvider"
   :doc "{@code ChannelProvider} to use to create Channels, which must point at Cloud Pub/Sub
        endpoint.

        <p>For performance, this client benefits from having multiple underlying connections. See
        {@link com.google.api.gax.grpc.InstantiatingGrpcChannelProvider.Builder#setPoolSize(int)}."
   :parameters [{:name "channelProvider", :type com.google.api.gax.rpc.TransportChannelProvider}]}
  {:name "setCompressionBytesThreshold"
   :parameters [{:name "compressionBytesThreshold", :type long}]
   :doc "Sets the threshold (in bytes) above which messages are compressed for transport. Only takes
        effect if setEnableCompression(true) is also called.\""}
  {:name "setCredentialsProvider"
   :doc "{@code CredentialsProvider} to use to create Credentials to authenticate calls."
   :parameters [{:name "credentialsProvider", :type com.google.api.gax.core.CredentialsProvider}]}
  {:name "setEnableCompression"
   :parameters [{:name "enableCompression", :type boolean}]
   :doc "Gives the ability to enable transport compression."}
  {:name "setEnableMessageOrdering"
   :parameters [{:name "enableMessageOrdering", :type boolean}]
   :doc "Sets the message ordering option."}
  {:name "setEndpoint"
   :parameters [{:name "endpoint", :type java.lang.String}]
   :doc "Gives the ability to override the gRPC endpoint."}
  {:name "setExecutorProvider"
   :doc "Gives the ability to set a custom executor to be used by the library."
   :parameters [{:name "executorProvider", :type com.google.api.gax.core.ExecutorProvider}]}
  {:name "setHeaderProvider"
   :doc "Sets the static header provider. The header provider will be called during client
        construction only once. The headers returned by the provider will be cached and supplied as
        is for each request issued by the constructed client. Some reserved headers can be overridden
        (e.g. Content-Type) or merged with the default value (e.g. User-Agent) by the underlying
        transport layer.

        @param headerProvider the header provider
        @return the builder"
   :parameters [{:name "headerProvider", :type com.google.api.gax.rpc.HeaderProvider}]}
  {:name "setInternalHeaderProvider"
   :doc "Sets the static header provider for getting internal (library-defined) headers. The header
        provider will be called during client construction only once. The headers returned by the
        provider will be cached and supplied as is for each request issued by the constructed client.
        Some reserved headers can be overridden (e.g. Content-Type) or merged with the default value (e.g. User-Agent) by the underlying transport layer.

        @param internalHeaderProvider the internal header provider
        @return the builder"
   :parameters [{:name "internalHeaderProvider", :type com.google.api.gax.rpc.HeaderProvider}]}

  {:name "setTransform"
   :doc "Gives the ability to set an {@link ApiFunction} that will transform the {@link PubsubMessage}
        before it is sent"
   :parameters [{:name "messageTransform"
                 :type [com.google.api.core.ApiFunction
                        com.google.pubsub.v1.PubsubMessage
                        com.google.pubsub.v1.PubsubMessage]}]}
  {:name "setUniverseDomain"
   :parameters [{:name "universeDomain", :type java.lang.String}]
   :doc "Gives the ability to override the universe domain."})
