(ns gcp.pubsub.tests.aux-tests
  (:require
    [clojure.core.async :as a]
    [clojure.test :refer [deftest is testing]]
    [gcp.global :as g]
    [gcp.pubsub.Publisher :as pub]
    [gcp.pubsub.aux.subscriber :as sub])
  (:import
    (com.google.api.core ApiFutures)
    (com.google.cloud.pubsub.v1 AckReplyConsumer AckReplyConsumerWithResponse MessageReceiver MessageReceiverWithAckResponse)
    (com.google.protobuf ByteString)
    (com.google.pubsub.v1 PubsubMessage)
    (io.grpc ManagedChannel)
    (java.time Duration)))

(deftest publisher-options-and-shutdown-cleanup-test
  (testing "from-edn wires batching/hedging/emulatorHost and shutdown closes ManagedChannel"
    (let [publisher (pub/from-edn
                      {:topicName {:project "test-proj" :topic "test-topic"}
                       :batchingSettings {:elementCountThreshold 25
                                          :requestByteThreshold 4096
                                          :delayThreshold 1}
                       :hedgingSettings {:hedgeDelay (Duration/ofSeconds 1)
                                         :maxTokens 10
                                         :refillRatio 0.1}
                       :emulatorHost "localhost:18085"})
          ^ManagedChannel mc (pub/tracked-emulator-channel publisher)]
      (is (some? mc))
      (is (not (.isShutdown mc)))
      (let [bs (pub/get-batching-settings publisher)
            hs (pub/get-hedging-settings publisher)]
        (is (= 25 (:elementCountThreshold bs)))
        (is (= 4096 (:requestByteThreshold bs)))
        (is (some? hs)))
      (pub/shutdown publisher)
      (is (.isShutdown mc))
      (is (nil? (pub/tracked-emulator-channel publisher)))))
  (testing "from-edn supports :enableMessageOrdering (mutually exclusive with hedging)"
    (let [publisher (pub/from-edn
                      {:topicName {:project "test-proj" :topic "test-topic-ord"}
                       :enableMessageOrdering true
                       :emulatorHost "localhost:18085"})
          ^ManagedChannel mc (pub/tracked-emulator-channel publisher)]
      (is (some? mc))
      (pub/shutdown publisher)
      (is (.isShutdown mc)))))

(deftest publisher-coerce-pubsub-message-test
  (testing "coerces full :gcp.pubsub.v1/PubsubMessage with attributes, orderingKey, and string/bytes/ByteString data"
    (let [m-str (pub/coerce-pubsub-message {:data "hello"
                                            :attributes {:env "dev"}
                                            :orderingKey "ord-1"})
          m-bin (pub/coerce-pubsub-message {:data (byte-array [1 2 3])
                                            :attributes {"k" "v"}})
          m-bs  (pub/coerce-pubsub-message {:data (ByteString/copyFromUtf8 "raw")})
          m-leg (pub/coerce-pubsub-message {:foo "bar" :n 42})]
      (is (= "hello" (.toStringUtf8 (.getData m-str))))
      (is (= "dev" (.getAttributesOrDefault m-str "env" nil)))
      (is (= "ord-1" (.getOrderingKey m-str)))
      (is (= [1 2 3] (vec (.toByteArray (.getData m-bin)))))
      (is (= "v" (.getAttributesOrDefault m-bin "k" nil)))
      (is (= "raw" (.toStringUtf8 (.getData m-bs))))
      (is (= "{\"foo\":\"bar\",\"n\":42}" (.toStringUtf8 (.getData m-leg))))
      (is (identical? m-str (pub/coerce-pubsub-message m-str))))))

(deftest subscriber-options-schema-test
  (testing "accepts expanded Subscriber options and rejects invalid ack-mode / unknown keys"
    (is (g/valid? :gcp.pubsub.aux.subscriber/options
                  {:subscription "projects/p/subscriptions/s"
                   :ack-mode :manual
                   :decode-edn? true
                   :exactly-once? true
                   :parallelPullCount 2
                   :flowControlSettings {:maxOutstandingElementCount 50}
                   :subscriberShutdownSettings {:mode :WAIT_FOR_PROCESSING
                                                :timeout (Duration/ofSeconds 10)}
                   :maxAckExtensionPeriod 60000
                   :minDurationPerAckExtension 10000
                   :maxDurationPerAckExtension 30000
                   :endpoint "localhost:8085"
                   :emulatorHost "localhost:8085"}))
    (is (not (g/valid? :gcp.pubsub.aux.subscriber/options
                       {:subscription "projects/p/subscriptions/s"
                        :ack-mode :bogus})))
    (is (not (g/valid? :gcp.pubsub.aux.subscriber/options
                       {:subscription "projects/p/subscriptions/s"
                        :unknownKey 1})))))

(deftest subscriber-receiver-modes-test
  (let [sample-msg (-> (PubsubMessage/newBuilder)
                       (.setData (ByteString/copyFromUtf8 "payload"))
                       (.putAttributes "src" "unit")
                       (.setOrderingKey "ok-1")
                       (.build))]
    (testing ":auto mode acks when offered and nacks when channel buffer is full"
      (let [ch (a/chan 1)
            acked (atom 0)
            nacked (atom 0)
            ^MessageReceiver r (sub/make-receiver {:chan ch :ack-mode :auto :decode-edn? true})
            consumer (reify AckReplyConsumer
                       (ack [_] (swap! acked inc))
                       (nack [_] (swap! nacked inc)))]
        (.receiveMessage r sample-msg consumer)
        (.receiveMessage r sample-msg consumer)
        (is (= 1 @acked))
        (is (= 1 @nacked))
        (let [edn (a/<!! ch)]
          (is (= {:src "unit"} (:attributes edn)))
          (is (= "ok-1" (:orderingKey edn))))
        (a/close! ch)))

    (testing ":manual mode delivers {:message :ack :nack} map without premature ack"
      (let [ch (a/chan 1)
            acked (atom 0)
            nacked (atom 0)
            ^MessageReceiver r (sub/make-receiver {:chan ch :ack-mode :manual :decode-edn? true})
            consumer (reify AckReplyConsumer
                       (ack [_] (swap! acked inc))
                       (nack [_] (swap! nacked inc)))]
        (.receiveMessage r sample-msg consumer)
        (is (zero? @acked))
        (is (zero? @nacked))
        (let [{:keys [message ack nack]} (a/<!! ch)]
          (is (= "ok-1" (:orderingKey message)))
          (ack)
          (is (= 1 @acked))
          (nack)
          (is (= 1 @nacked)))
        (a/close! ch)))

    (testing ":exactly-once? uses MessageReceiverWithAckResponse and handler auto-nacks on throw"
      (let [acked (atom 0)
            nacked (atom 0)
            ^MessageReceiverWithAckResponse r
            (sub/make-receiver {:exactly-once? true
                                :decode-edn? true
                                :handler (fn [_ _ _]
                                           (throw (ex-info "consumer boom" {})))})
            consumer (reify AckReplyConsumerWithResponse
                       (ack [_] (swap! acked inc) (ApiFutures/immediateFuture nil))
                       (nack [_] (swap! nacked inc) (ApiFutures/immediateFuture nil)))]
        (.receiveMessage r sample-msg consumer)
        (is (zero? @acked))
        (is (= 1 @nacked))))))

(deftest subscriber-build-config-test
  (testing "wires expanded builder options and cleans up tracked emulator channel"
    (let [{:keys [builder chan mc]}
          (sub/build-subscriber-config
            {:subscription "projects/test-proj/subscriptions/test-sub"
             :ack-mode :manual
             :decode-edn? true
             :exactly-once? true
             :parallelPullCount 2
             :flowControlSettings {:maxOutstandingElementCount 25}
             :subscriberShutdownSettings {:mode :NACK_IMMEDIATELY
                                          :timeout (Duration/ofSeconds 5)}
             :maxAckExtensionPeriod 60000
             :minDurationPerAckExtension 10000
             :maxDurationPerAckExtension 30000
             :emulatorHost "localhost:18085"})]
      (try
        (is (some? builder))
        (is (some? chan))
        (is (some? mc))
        (finally
          (sub/shutdown {:chan chan :mc mc})))
      (is (.isShutdown ^ManagedChannel mc)))))
