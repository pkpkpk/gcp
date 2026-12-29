(ns gcp.pubsub.aux.subscriber
  {:fqcn "com.google.cloud.pubsub.v1.Subscriber"}
  (:require
   [clojure.core.async :as a]
   [clojure.core.async.impl.protocols :as impl :refer [ReadPort]]
   [gcp.foreign.com.google.api.gax.batching :as batching]
   [gcp.global :as g]
   [gcp.pubsub.v1.PubsubMessage :as PubsubMessage]
   [gcp.pubsub.v1.SubscriptionName :as SubscriptionName])
  (:import
   (com.google.api.gax.core CredentialsProvider NoCredentialsProvider)
   (com.google.api.gax.grpc GrpcTransportChannel)
   (com.google.api.gax.rpc FixedTransportChannelProvider TransportChannelProvider)
   (com.google.cloud.pubsub.v1 AckReplyConsumer AckReplyConsumerWithResponse MessageReceiver MessageReceiverWithAckResponse Subscriber Subscriber$Builder SubscriberShutdownSettings SubscriberShutdownSettings$ShutdownMode)
   (com.google.pubsub.v1 Subscription)
   (io.grpc ManagedChannel ManagedChannelBuilder)
   (java.io Closeable)
   (java.time Duration)
   (java.util.concurrent TimeUnit)))

(def duration-schema
  [:or (g/instance-schema java.time.Duration) :pi64])

(def shutdown-settings-schema
  [:map {:closed true
         :gcp/key :gcp.pubsub.aux.subscriber/shutdown-settings}
   [:mode {:optional true} [:enum :WAIT_FOR_PROCESSING :NACK_IMMEDIATELY "WAIT_FOR_PROCESSING" "NACK_IMMEDIATELY"]]
   [:timeout {:optional true} duration-schema]])

(def schema
  [:map {:closed true
         :gcp/key :gcp.pubsub.aux.subscriber/options
         :doc "Options map for gcp.pubsub.aux.subscriber/subscribe-channel and subscribe."}
   [:subscription
    [:or
     (g/instance-schema com.google.pubsub.v1.Subscription)
     :gcp.pubsub.v1/SubscriptionName
     :non-empty-string
     [:map {:closed true}
      [:name [:or :non-empty-string :gcp.pubsub.v1/SubscriptionName]]]]]
   [:channel-buffer {:optional true} :pi32]
   [:xform {:optional true} 'ifn?]
   [:ack-mode {:optional true} [:enum :auto :manual]]
   [:decode-edn? {:optional true} :boolean]
   [:exactly-once? {:optional true} :boolean]
   [:handler {:optional true} 'ifn?]
   [:flowControlSettings {:optional true} :gcp.foreign.com.google.api.gax.batching/FlowControlSettings]
   [:subscriberShutdownSettings {:optional true} :gcp.pubsub.aux.subscriber/shutdown-settings]
   [:parallelPullCount {:optional true} :pi32]
   [:maxAckExtensionPeriod {:optional true} duration-schema]
   [:minDurationPerAckExtension {:optional true} duration-schema]
   [:maxDurationPerAckExtension {:optional true} duration-schema]
   [:endpoint {:optional true} :non-empty-string]
   [:credentialsProvider {:optional true} (g/instance-schema com.google.api.gax.core.CredentialsProvider)]
   [:channelProvider {:optional true} (g/instance-schema com.google.api.gax.rpc.TransportChannelProvider)]
   [:emulatorHost {:optional true} :non-empty-string]])

(g/include-registry! "gcp.pubsub.aux.subscriber"
                      {:gcp.pubsub.aux.subscriber/shutdown-settings shutdown-settings-schema
                       :gcp.pubsub.aux.subscriber/options           schema})

(declare shutdown)

(defrecord ReadportSubscriber [chan subscriber mc]
  ReadPort
  (take! [_ handler] (impl/take! chan handler))
  Closeable
  (close [this] (shutdown this)))

(defn- ^Duration ->duration
  [v]
  (if (instance? Duration v)
    v
    (Duration/ofMillis (long v))))

(defn- ^SubscriberShutdownSettings build-shutdown-settings
  [{:keys [mode timeout]}]
  (let [b (SubscriberShutdownSettings/newBuilder)]
    (when mode
      (.setMode b (SubscriberShutdownSettings$ShutdownMode/valueOf (name mode))))
    (when timeout
      (.setTimeout b (->duration timeout)))
    (.build b)))

(defn- resolve-subscription-name
  ^String [subscription]
  (if (instance? Subscription subscription)
    (.getName ^Subscription subscription)
    (if (map? subscription)
      (if (g/valid? :gcp.pubsub.v1/SubscriptionName subscription)
        (str (SubscriptionName/from-edn subscription))
        (if (string? (:name subscription))
          (:name subscription)
          (str (SubscriptionName/from-edn (:name subscription)))))
      (g/coerce :string subscription))))

(defn- deliver-message
  [message ack-fn nack-fn {:keys [chan ack-mode decode-edn? handler]
                           :or   {ack-mode :auto}}]
  (let [payload (if decode-edn? (PubsubMessage/to-edn message) message)]
    (if handler
      ;; compare-and-set! guarantees at-most-one settlement per message and auto-nacks
      ;; if the handler throws before explicitly acking or nacking.
      (let [settled? (atom false)
            once-ack  (fn [] (when (compare-and-set! settled? false true) (ack-fn)))
            once-nack (fn [] (when (compare-and-set! settled? false true) (nack-fn)))]
        (try
          (handler payload once-ack once-nack)
          (catch Throwable _
            (once-nack))))
      (case ack-mode
        :manual
        (when-not (a/offer! chan {:message payload :ack ack-fn :nack nack-fn})
          (nack-fn))

        :auto
        (if (a/offer! chan payload)
          (ack-fn)
          (nack-fn))))))

(defn make-receiver
  "Builds either a MessageReceiver or MessageReceiverWithAckResponse depending on `:exactly-once?`.
   Supports `:decode-edn?`, `:ack-mode` (:auto or :manual), and callback `:handler`."
  [{:keys [exactly-once?] :as opts}]
  (if exactly-once?
    (reify MessageReceiverWithAckResponse
      (receiveMessage [_ message consumer]
        (let [^AckReplyConsumerWithResponse c consumer]
          (deliver-message message #(.ack c) #(.nack c) opts))))
    (reify MessageReceiver
      (receiveMessage [_ message consumer]
        (let [^AckReplyConsumer c consumer]
          (deliver-message message #(.ack c) #(.nack c) opts))))))

(defn build-subscriber-config
  "Validates options and builds a Subscriber.Builder (plus optional core.async channel
   and tracked emulator ManagedChannel) without starting the subscriber."
  [{:keys [channel-buffer xform subscription ack-mode decode-edn? exactly-once? handler
           flowControlSettings subscriberShutdownSettings parallelPullCount
           maxAckExtensionPeriod minDurationPerAckExtension maxDurationPerAckExtension
           endpoint credentialsProvider channelProvider emulatorHost]
    :or   {channel-buffer 10 ack-mode :auto}
    :as   arg}]
  (g/strict! :gcp.pubsub.aux.subscriber/options arg)
  (let [chan (when-not handler
               (if xform
                 (a/chan channel-buffer xform)
                 (a/chan channel-buffer)))
        sub-name (resolve-subscription-name subscription)
        receiver (make-receiver (cond-> {:ack-mode      ack-mode
                                         :decode-edn?   (boolean decode-edn?)
                                         :exactly-once? (boolean exactly-once?)}
                                  chan    (assoc :chan chan)
                                  handler (assoc :handler handler)))
        builder  (if exactly-once?
                   (Subscriber/newBuilder sub-name ^MessageReceiverWithAckResponse receiver)
                   (Subscriber/newBuilder sub-name ^MessageReceiver receiver))]
    (when flowControlSettings
      (.setFlowControlSettings builder (batching/FlowControlSettings-from-edn flowControlSettings)))
    (when subscriberShutdownSettings
      (.setSubscriberShutdownSettings builder (build-shutdown-settings subscriberShutdownSettings)))
    (when parallelPullCount
      (.setParallelPullCount builder (int parallelPullCount)))
    (when maxAckExtensionPeriod
      (.setMaxAckExtensionPeriodDuration builder (->duration maxAckExtensionPeriod)))
    (when minDurationPerAckExtension
      (.setMinDurationPerAckExtensionDuration builder (->duration minDurationPerAckExtension)))
    (when maxDurationPerAckExtension
      (.setMaxDurationPerAckExtensionDuration builder (->duration maxDurationPerAckExtension)))
    (when endpoint
      (.setEndpoint builder ^String endpoint))
    (when credentialsProvider
      (.setCredentialsProvider builder ^CredentialsProvider credentialsProvider))
    (when channelProvider
      (.setChannelProvider builder ^TransportChannelProvider channelProvider))
    (let [host (when (nil? channelProvider)
                 (or emulatorHost (System/getenv "PUBSUB_EMULATOR_HOST")))
          ?mc  (when host
                 (let [mc ^ManagedChannel (-> (ManagedChannelBuilder/forTarget host)
                                              (.usePlaintext)
                                              (.build))
                       tp ^TransportChannelProvider (FixedTransportChannelProvider/create (GrpcTransportChannel/create mc))]
                   (when (nil? credentialsProvider)
                     (.setCredentialsProvider builder (NoCredentialsProvider/create)))
                   (.setChannelProvider builder tp)
                   mc))]
      {:builder  builder
       :receiver receiver
       :chan     chan
       :mc       ?mc})))

(defn subscribe-channel
  "Starts a Pub/Sub Subscriber backed by a core.async ReadPort (unless `:handler` is provided).
   Supports `:ack-mode` (:auto or :manual), `:decode-edn?`, `:exactly-once?`, flow control,
   shutdown settings, ack-extension durations, `:endpoint`, `:credentialsProvider`, and `:emulatorHost`.
   Implements java.io.Closeable (delegating to `shutdown`)."
  {:gcp/contract {:arities {1 [:catn [:opts :gcp.pubsub.aux.subscriber/options]]}
                  :returns {:handle true :class 'gcp.pubsub.aux.subscriber.ReadportSubscriber :doc "Closeable ReadportSubscriber handle"}}}
  [arg]
  (let [{:keys [^Subscriber$Builder builder chan mc]} (build-subscriber-config arg)
        ^Subscriber subscriber (.build builder)]
    (.startAsync subscriber)
    (.awaitRunning subscriber)
    (ReadportSubscriber. chan subscriber mc)))

(defn subscribe
  "Starts a callback-driven Pub/Sub Subscriber invoking `(handler payload ack-fn nack-fn)`
   without allocating a core.async channel. Automatically nacks if `handler` throws before settling.
   Returns a Closeable ReadportSubscriber handle (pass to `shutdown` or `with-open`)."
  {:gcp/contract {:arities {2 [:catn [:opts :gcp.pubsub.aux.subscriber/options] [:handler 'ifn?]]}
                  :returns {:handle true :class 'gcp.pubsub.aux.subscriber.ReadportSubscriber :doc "Closeable subscriber handle"}}}
  [opts handler]
  (subscribe-channel (assoc opts :handler handler)))

(defn shutdown
  "Stops the Subscriber, awaits termination, shuts down any tracked emulator ManagedChannel,
   and closes the core.async channel (when present)."
  {:gcp/contract {:arities {1 [:catn [:sub :map]]}
                  :returns {:schema :nil}}}
  [{:keys [chan subscriber mc]}]
  (try
    (when subscriber
      (.stopAsync ^Subscriber subscriber)
      (.awaitTerminated ^Subscriber subscriber))
    (finally
      (when mc
        (.shutdown ^ManagedChannel mc)
        (try
          (when-not (.awaitTermination ^ManagedChannel mc 5 TimeUnit/SECONDS)
            (.shutdownNow ^ManagedChannel mc))
          (catch InterruptedException _
            (.shutdownNow ^ManagedChannel mc)
            (.interrupt (Thread/currentThread)))))
      (when chan
        (a/close! chan))))
  nil)
