(ns gcp.storage.aux.hive-writer-unit-test
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is testing]]
   [gcp.storage :as storage]
   [gcp.storage.aux.hive-writer :as hw]
   [jsonista.core :as j])
  (:import
   (com.google.api.core ApiFutures)
   (com.google.cloud.storage BlobWriteSession)
   (java.io ByteArrayOutputStream)
   (java.nio ByteBuffer)
   (java.nio.channels WritableByteChannel)
   (java.time Duration)))

(defn- make-fake-session
  [sessions-atom {:keys [max-write-bytes fail-on-open? fail-on-finalize?]}]
  (let [out (ByteArrayOutputStream.)
        closed? (atom false)
        ch (proxy [Object WritableByteChannel] []
             (isOpen [] (not @closed?))
             (close []
               (reset! closed? true)
               (when fail-on-finalize?
                 (throw (ex-info "finalize failed" {}))))
             (write [^ByteBuffer bb]
               (let [avail (.remaining bb)
                     n (if max-write-bytes (min avail (int max-write-bytes)) avail)
                     buf (byte-array n)]
                 (.get bb buf)
                 (.write out buf)
                 (int n))))
        entry {:out out :closed? closed?}]
    (reify BlobWriteSession
      (open [_]
        (when fail-on-open?
          (throw (ex-info "open failed" {})))
        (swap! sessions-atom conj entry)
        ch)
      (getResult [_]
        (ApiFutures/immediateFuture nil)))))

(deftest hive-writer-creation-test
  (testing "Writer creates successfully with GAX settings and parses numeric seconds delayThreshold"
    (let [writer (hw/create-hive-writer
                   nil
                   {:bucketName "test-bucket"
                    :servicePrefix "test/requests"
                    :replicaId "test-pod-1"
                    :batchingSettings {:flowControlSettings {:maxOutstandingElementCount 500
                                                             :limitExceededBehavior :Ignore}
                                       :delayThreshold 10
                                       :requestByteThreshold 2048}})]
      (is (= "test-bucket" (:bucketName writer)))
      (is (= "test/requests" (:servicePrefix writer)))
      (is (= "test-pod-1" (:replicaId writer)))
      (is (= 10000 (:maxSessionMs writer)))
      (is (= 2048 (:maxSessionBytes writer)))
      (is (= :running @(:state writer)))
      (is (= 500 (.remainingCapacity (:queue writer))))))
  (testing "Writer accepts java.time.Duration for :delayThreshold"
    (let [writer (hw/create-hive-writer
                   nil
                   {:bucketName "test-bucket"
                    :servicePrefix "test/requests"
                    :replicaId "test-pod-2"
                    :batchingSettings {:delayThreshold (Duration/ofSeconds 15)}})]
      (is (= 15000 (:maxSessionMs writer))))))

(deftest hive-writer-block-prevention-test
  (testing "Writer strictly rejects :Block limit behavior to prevent OOM/Serving thread locking"
    (is (thrown-with-msg? Exception
                          #"limitExceededBehavior to be :Ignore"
                          (hw/create-hive-writer
                            nil
                            {:bucketName "test-bucket"
                             :servicePrefix "test"
                             :replicaId "pod-1"
                             :batchingSettings {:flowControlSettings {:limitExceededBehavior :Block}}})))))

(deftest hive-writer-offer-test
  (testing "Writer accepts elements until full, then correctly drops and returns false"
    (let [writer (hw/create-hive-writer
                   nil
                   {:bucketName "test-bucket"
                    :servicePrefix "test"
                    :replicaId "pod-1"
                    :batchingSettings {:flowControlSettings {:maxOutstandingElementCount 2
                                                             :limitExceededBehavior :Ignore}}})]
      (is (true? (hw/offer! writer {:event 1})))
      (is (true? (hw/offer! writer {:event 2})))
      (is (false? (hw/offer! writer {:event 3}))))))

(deftest rotation-logic-test
  (testing "rotate? triggers correctly based on time and volume thresholds"
    (let [rotate? #'hw/rotate?
          max-age-ms 10000
          max-bytes 1024
          start-time (System/currentTimeMillis)]
      (is (false? (rotate? start-time 500 max-age-ms max-bytes)))
      (is (true? (rotate? start-time 1025 max-age-ms max-bytes)))
      (is (true? (rotate? (- start-time 15000) 500 max-age-ms max-bytes))))))

(deftest hive-path-format-test
  (testing "Writer generates strict dt=YYYY-MM-DD/hr=HH format for BigQuery partitions"
    (is (re-matches #"^dt=\d{4}-\d{2}-\d{2}/hr=\d{2}$" (#'hw/current-hive-prefix)))))

(deftest graceful-shutdown-test
  (testing "stop! sets state to :stopping and allows queue to drain"
    (let [writer (hw/create-hive-writer
                   nil
                   {:bucketName "test-bucket"
                    :servicePrefix "test"
                    :replicaId "pod-1"
                    :batchingSettings {:flowControlSettings {:maxOutstandingElementCount 5
                                                             :limitExceededBehavior :Ignore}}})]
      (is (= :running @(:state writer)))
      (hw/stop! writer)
      (is (= :stopping @(:state writer))))))

(deftest idle-opens-zero-sessions-test
  (testing "idle startup and stop opens 0 GCS sessions (no 0-byte files)"
    (let [sessions (atom [])
          writer (hw/create-hive-writer
                   nil
                   {:bucketName "test-bucket"
                    :servicePrefix "test/idle"
                    :replicaId "pod-idle"
                    :batchingSettings {:delayThreshold (Duration/ofMinutes 5)}})]
      (with-redefs [storage/blob-write-session (fn [& _] (make-fake-session sessions {}))]
        (let [fut (future (hw/run-loop! writer))]
          (Thread/sleep 220)
          (hw/stop! writer)
          (is (= :stopped @fut))
          (is (zero? (count @sessions))))))))

(deftest session-bytes-reset-and-partial-write-test
  (testing "session-bytes resets to 0 on rotation and partial writes drain completely"
    (let [sessions (atom [])
          ;; Each event is ~26 bytes JSON + 1 newline = 27 bytes.
          ;; With maxSessionBytes = 50:
          ;;   ev1 (27 bytes) -> session 1 (27 < 50)
          ;;   ev2 (27 bytes) -> session 1 (54 >= 50)
          ;;   ev3 (rotate -> 0, +27) -> session 2 (27 < 50)
          ;;   ev4 (27 bytes) -> session 2 (54 >= 50)
          ;; Total: 2 sessions (NOT 4!).
          writer (hw/create-hive-writer
                   nil
                   {:bucketName "test-bucket"
                    :servicePrefix "test/rotate"
                    :replicaId "pod-rot"
                    :batchingSettings {:requestByteThreshold 50
                                       :delayThreshold (Duration/ofMinutes 5)}})]
      (with-redefs [storage/blob-write-session (fn [& _] (make-fake-session sessions {:max-write-bytes 4}))]
        (let [fut (future (hw/run-loop! writer))]
          (doseq [i (range 4)]
            (hw/offer! writer {:id (str "event-000" i) :v i}))
          (hw/stop! writer)
          (is (= :stopped @fut))
          (is (= 2 (count @sessions)))
          (is (every? #(deref (:closed? %)) @sessions))
          (let [all-lines (->> @sessions
                               (mapcat #(string/split-lines (.toString ^ByteArrayOutputStream (:out %) "UTF-8")))
                               (map #(j/read-value % j/keyword-keys-object-mapper)))]
            (is (= ["event-0000" "event-0001" "event-0002" "event-0003"]
                   (mapv :id all-lines)))))))))

(deftest error-recovery-test
  (testing "transient open failure invokes :onError, recovers, and writes subsequent events"
    (let [sessions (atom [])
          errors   (atom [])
          attempts (atom 0)
          writer   (hw/create-hive-writer
                     nil
                     {:bucketName "test-bucket"
                      :servicePrefix "test/recover"
                      :replicaId "pod-rec"
                      :openBackoffMs 10
                      :onError (fn [phase ex ctx]
                                 (swap! errors conj {:phase phase :msg (.getMessage ex) :ctx ctx}))})]
      (with-redefs [storage/blob-write-session (fn [& _]
                                                 (let [n (swap! attempts inc)]
                                                   (if (= 1 n)
                                                     (throw (ex-info "transient gcs error" {}))
                                                     (make-fake-session sessions {}))))]
        (let [fut (future (hw/run-loop! writer))]
          (hw/offer! writer {:id "ev-1"})
          (Thread/sleep 60)
          (hw/offer! writer {:id "ev-2"})
          (hw/stop! writer)
          (is (= :stopped @fut))
          (is (= 1 (count @errors)))
          (is (= :open-or-write (:phase (first @errors))))
          (is (= 1 (count @sessions)))
          (let [content (.toString ^ByteArrayOutputStream (:out (first @sessions)) "UTF-8")]
            (is (string/includes? content "ev-2")))))))

  (testing "finalize failure invokes :onError instead of silently swallowing"
    (let [sessions (atom [])
          errors   (atom [])
          writer   (hw/create-hive-writer
                     nil
                     {:bucketName "test-bucket"
                      :servicePrefix "test/finalize-err"
                      :replicaId "pod-fin"
                      :onError (fn [phase ex ctx]
                                 (swap! errors conj {:phase phase :msg (.getMessage ex) :ctx ctx}))})]
      (with-redefs [storage/blob-write-session (fn [& _] (make-fake-session sessions {:fail-on-finalize? true}))]
        (let [fut (future (hw/run-loop! writer))]
          (hw/offer! writer {:id "ev-fin"})
          (hw/stop! writer)
          (is (= :stopped @fut))
          (is (= 1 (count @errors)))
          (is (= :stop (:phase (first @errors)))))))))
