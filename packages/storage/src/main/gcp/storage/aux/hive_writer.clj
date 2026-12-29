(ns gcp.storage.aux.hive-writer
  "A non-blocking, Hive-partitioned GCS writer for high-volume telemetry.
   - Non-blocking 'offer!' API using a bounded queue.
   - Background thread for GCS I/O and session rotation.
   - Automatic Hive-path resolution (dt=.../hr=...).
   - Soft OTel metrics for dropped events and session failures."
  (:require
   [clojure.string :as string]
   [gcp.global :as g]
   [gcp.storage :as storage]
   [jsonista.core :as j])
  (:import
   (com.google.api.core ApiFuture)
   (com.google.cloud.storage BlobWriteSession)
   (io.opentelemetry.api GlobalOpenTelemetry)
   (io.opentelemetry.api.metrics LongCounter ObservableLongMeasurement)
   (java.nio ByteBuffer)
   (java.nio.channels WritableByteChannel)
   (java.nio.charset StandardCharsets)
   (java.time Duration Instant ZoneOffset)
   (java.time.format DateTimeFormatter)
   (java.util.concurrent ArrayBlockingQueue TimeUnit)))

(def options-schema
  [:map {:closed true
         :gcp/key :gcp.storage.aux.hive-writer/options
         :doc "Options map for gcp.storage.aux.hive-writer/create-hive-writer."}
   [:bucketName :non-empty-string]
   [:servicePrefix :non-empty-string]
   [:replicaId :non-empty-string]
   [:batchingSettings
    {:optional true}
    [:map
     [:flowControlSettings
      {:optional true}
      [:map
       [:maxOutstandingElementCount {:optional true} :pi64]
       [:maxOutstandingRequestBytes {:optional true} :pi64]
       [:limitExceededBehavior {:optional true} :keyword]]]
     [:delayThreshold {:optional true} [:or (g/instance-schema java.time.Duration) number?]]
     [:requestByteThreshold {:optional true} :pi64]
     [:elementCountThreshold {:optional true} :pi64]
     [:isEnabled {:optional true} :boolean]]]
   [:onError {:optional true} 'ifn?]
   [:openBackoffMs {:optional true} :pi64]])

(g/include-registry! "gcp.storage.aux.hive-writer"
                      {:gcp.storage.aux.hive-writer/options options-schema})

(def ^:private ^DateTimeFormatter date-formatter
  (-> (DateTimeFormatter/ofPattern "yyyy-MM-dd")
      (.withZone ZoneOffset/UTC)))

(def ^:private ^DateTimeFormatter hour-formatter
  (-> (DateTimeFormatter/ofPattern "HH")
      (.withZone ZoneOffset/UTC)))

(defn- current-hive-prefix
  "Returns a Hive-partitioned path prefix based on current UTC time.
   Example: dt=2026-05-18/hr=14"
  []
  (let [now (Instant/now)]
    (str "dt=" (.format date-formatter now)
         "/hr=" (.format hour-formatter now))))

(def ^:private json-mapper (j/object-mapper {:encode-key-fn name}))

#!=============================================================================
#! OTel

(defonce ^:private counter-cache (atom {}))

(defn- ^LongCounter get-counter
  [metric-name description]
  (let [k [metric-name description]]
    (or (get @counter-cache k)
        (let [c (-> (GlobalOpenTelemetry/getMeter "gcp.storage.aux.hive-writer")
                    (.counterBuilder metric-name)
                    (.setDescription description)
                    (.build))]
          (swap! counter-cache assoc k c)
          c))))

(defn- inc-metric!
  "Increments a cached counter using the GlobalOpenTelemetry API.
   Fails gracefully if OTel is not initialized or available."
  [metric-name description]
  (try
    (.add ^LongCounter (get-counter metric-name description) 1)
    (catch Throwable _)))

(defn- register-queue-gauge!
  "Registers an asynchronous Gauge to observe the current size of the queue.
   This provides early-warning visibility before dropped events occur."
  [^ArrayBlockingQueue queue service-prefix]
  (try
    (-> (GlobalOpenTelemetry/getMeter "gcp.storage.aux.hive-writer")
        (.gaugeBuilder (str "telemetry.queue_depth." (string/replace service-prefix #"/" "_")))
        (.setDescription "Current number of telemetry events buffered in the Hive-Writer queue")
        (.setUnit "events")
        (.ofLongs)
        (.buildWithCallback (reify java.util.function.Consumer
                              (accept [_ m]
                                (.record ^ObservableLongMeasurement m (long (.size queue)))))))
    (catch Throwable _)))

#!=============================================================================

(defn- report-error!
  [on-error phase ex context]
  (inc-metric! "telemetry.session_failures" "Count of Hive-Writer GCS write failures")
  (when on-error
    (try
      (on-error phase ex context)
      (catch Throwable _))))

(defn- write-fully!
  [^WritableByteChannel ch ^ByteBuffer buf]
  (while (.hasRemaining buf)
    (.write ch buf)))

(defn- open-session
  "Opens a new BlobWriteSession for the specified bucket and path using idiomatic gcp.storage."
  [storage-client bucketName path]
  (let [blob-info {:blobId {:bucket bucketName
                            :name path}
                   :contentType "application/x-jsonlines"}]
    (storage/blob-write-session storage-client blob-info {})))

(defn- rotate?
  "Checks if the current session should be rotated based on time or volume."
  [session-start session-bytes max-age-ms max-bytes]
  (or (> (- (System/currentTimeMillis) session-start) max-age-ms)
      (>= session-bytes max-bytes)))

(defn- finalize-session!
  "Closes the WritableByteChannel and blocks until the BlobWriteSession future resolves,
   ensuring the file is fully committed to GCS."
  [^BlobWriteSession session channel]
  (when channel
    (.close ^WritableByteChannel channel))
  (when session
    (.get ^ApiFuture (.getResult session)))) ; block until flushed

(defn- safe-finalize!
  [on-error phase session channel context]
  (when (or session channel)
    (try
      (finalize-session! session channel)
      (catch Exception e
        (report-error! on-error phase e context)))))

(defn- open-new-session!
  [storage bucketName servicePrefix replicaId]
  (let [new-stream-id (System/currentTimeMillis)
        path          (str servicePrefix "/" (current-hive-prefix) "/"
                           replicaId "-" new-stream-id "-" (random-uuid) ".jsonl")
        _             (inc-metric! "telemetry.session_rotations" "Count of Hive-Writer session rotations")
        ^BlobWriteSession s (open-session storage bucketName path)
        ch            (.open s)]
    [s ch (System/currentTimeMillis) path]))

(defn run-loop!
  "Executes the background I/O loop.
   This function blocks and runs indefinitely until `stop!` is called.
   Consumers should execute this within their preferred thread management system.

   Guarantees:
   - Never opens 0-byte GCS sessions while idle (sessions open lazily on first event).
   - Resets `session-bytes` to 0 on every rotation.
   - Guards `open-session`/`.open` and writes with error recovery and backoff.
   - Loops `WritableByteChannel.write` until buffers are drained.
   - Surfaces errors to optional `:onError` callback `(fn [phase ex ctx] ...)`."
  {:gcp/contract {:arities {1 [:catn [:writer :map]]}
                  :returns {:schema :keyword}}}
  [{:keys [queue storage bucketName servicePrefix replicaId
           maxSessionMs maxSessionBytes state onError openBackoffMs]
    :or   {openBackoffMs 500}}]
  (loop [session nil
         channel nil
         session-start nil
         session-bytes nil
         current-path nil]
    (let [event (.poll ^ArrayBlockingQueue queue 100 TimeUnit/MILLISECONDS)]
      (if (and (nil? event) (= :stopping @state))
        (do
          (safe-finalize! onError :stop session channel {:path current-path})
          (reset! state :stopped)
          :stopped)
        (if (nil? event)
          ;; Invariant 1 — idle tick: never open a 0-byte GCS object; only flush an aged-out session.
          (if (and session (rotate? (long (or session-start 0)) (long (or session-bytes 0)) maxSessionMs maxSessionBytes))
            (do
              (safe-finalize! onError :rotate-idle session channel {:path current-path})
              (recur nil nil nil nil nil))
            (recur session channel session-start session-bytes current-path))
          ;; Invariant 2 — rotation resets base-bytes to 0 BEFORE opening/writing the next event.
          (let [need-rotate? (and session (rotate? (long (or session-start 0)) (long (or session-bytes 0)) maxSessionMs maxSessionBytes))
                _            (when need-rotate?
                               (safe-finalize! onError :rotate session channel {:path current-path}))
                base-session (if need-rotate? nil session)
                base-channel (if need-rotate? nil channel)
                base-start   (if need-rotate? 0 (long (or session-start 0)))
                base-bytes   (if need-rotate? 0 (long (or session-bytes 0)))
                base-path    (if need-rotate? nil current-path)
                [next-s next-c next-start next-bytes next-path]
                ;; Invariant 3 — `opened` atom tracks freshly opened sessions so mid-write errors still finalize them.
                (let [opened (atom (when base-session [base-session base-channel base-path]))]
                  (try
                    (let [[s ch started path] (if (nil? base-session)
                                                (let [res (open-new-session! storage bucketName servicePrefix replicaId)]
                                                  (reset! opened [(nth res 0) (nth res 1) (nth res 3)])
                                                  res)
                                                [base-session base-channel base-start base-path])
                          json-bytes          (j/write-value-as-bytes event json-mapper)
                          newline-bytes       (.getBytes "\n" StandardCharsets/UTF_8)]
                      (write-fully! ch (ByteBuffer/wrap json-bytes))
                      (write-fully! ch (ByteBuffer/wrap newline-bytes))
                      [s ch started (+ base-bytes (alength json-bytes) (alength newline-bytes)) path])
                    (catch Exception e
                      (let [[os och opath] @opened
                            phase          (if (nil? base-session) :open-or-write :write)]
                        (report-error! onError phase e {:path (or opath base-path) :bucket bucketName})
                        (when os
                          (safe-finalize! onError :error-cleanup os och {:path (or opath base-path)}))
                        (when (and (pos? (long openBackoffMs)) (= :running @state))
                          (try (Thread/sleep (long openBackoffMs))
                               (catch InterruptedException _
                                 (.interrupt (Thread/currentThread)))))
                        [nil nil nil nil nil]))))]
            (recur next-s next-c next-start next-bytes next-path)))))))

(defn- resolve-max-session-ms
  [delay-threshold]
  (cond
    (instance? Duration delay-threshold) (.toMillis ^Duration delay-threshold)
    (number? delay-threshold)            (long (* (double delay-threshold) 1000.0))
    :else                                300000))

(defn create-hive-writer
  "Creates a Hive-partitioned GCS telemetry writer.

   Options:
   - :bucketName (Required)
   - :servicePrefix (Required) e.g. 'my-service/events'
   - :replicaId (Required) e.g. pod name.
      WARNING: If creating multiple writers on the same node/pod for the same servicePrefix,
      ensure the replicaId is strictly unique (e.g., append a UUID). Target files must be
      unique to prevent BlobWriteSession collisions across threads.
   - :batchingSettings (Optional) A GAX BatchingSettings-compatible map.
      `:delayThreshold` accepts either `java.time.Duration` or numeric seconds.
      see (gcp.global/get-schema :gcp.foreign.com.google.api.gax.batching/BatchingSettings)
   - :onError (Optional) Callback `(fn [phase exception context] ...)` for open/write/finalize errors.
   - :openBackoffMs (Optional) Sleep duration in ms before retrying after a failed open/write (default 500)."
  {:gcp/contract {:arities {2 [:catn [:client :any] [:opts :gcp.storage.aux.hive-writer/options]]}
                  :returns {:schema :map}}}
  [client {:keys [bucketName servicePrefix replicaId batchingSettings onError openBackoffMs] :as opts}]
  (g/strict! :gcp.storage.aux.hive-writer/options opts)
  (let [fc-settings       (:flowControlSettings batchingSettings)
        queue-size        (int (or (:maxOutstandingElementCount fc-settings) 10000))
        limit-behavior    (or (:limitExceededBehavior fc-settings) :Ignore)
        _                 (when (= limit-behavior :Block) ;; Ensure we are strictly dropping elements to prevent OOM
                            (throw (ex-info "Hive-Writer requires limitExceededBehavior to be :Ignore (drop) to prevent blocking the serving thread." {})))
        max-session-ms    (resolve-max-session-ms (:delayThreshold batchingSettings))
        max-session-bytes (long (or (:requestByteThreshold batchingSettings)
                                    67108864)) ;; default 64MB
        queue             (ArrayBlockingQueue. queue-size)]
    (register-queue-gauge! queue servicePrefix)
    (cond-> {:queue queue
             :storage client
             :bucketName bucketName
             :servicePrefix servicePrefix
             :replicaId replicaId
             :maxSessionMs max-session-ms
             :maxSessionBytes max-session-bytes
             :openBackoffMs (long (or openBackoffMs 500))
             :state (atom :running)}
      onError (assoc :onError onError))))

(defn offer!
  "Attempts to add an event to the writer.
   Returns true if accepted, false (and increments dropped metric) if queue is full."
  {:gcp/contract {:arities {2 [:catn [:writer :map] [:event :any]]}
                  :returns {:schema :boolean}}}
  [writer event]
  (if (.offer ^ArrayBlockingQueue (:queue writer) event)
    true
    (do
      (inc-metric! "telemetry.dropped_events" "Count of telemetry events dropped due to buffer overflow")
      false)))

(defn stop!
  "Signals the writer loop to gracefully flush pending events and stop.
   Note: If the loop is running in a managed executor, the consumer must
   await termination of the executor task after calling this."
  {:gcp/contract {:arities {1 [:catn [:writer :map]]}
                  :returns {:schema :keyword}}}
  [writer]
  (reset! (:state writer) :stopping))

(comment
  ;; End-to-end GCS Hive-Writer + BigQuery Hive-partitioned external table setup:
  (require '[gcp.storage :as storage]
           '[gcp.storage.aux.hive-writer :as hw]
           '[gcp.bigquery :as bq])

  (let [writer (hw/create-hive-writer
                 (storage/client)
                 {:bucketName    "my-telemetry-bucket"
                  :servicePrefix "my-service/events"
                  :replicaId     (str (random-uuid))
                  :batchingSettings {:flowControlSettings {:maxOutstandingElementCount 10000
                                                           :limitExceededBehavior      :Ignore}
                                     :delayThreshold       (Duration/ofMinutes 5)
                                     :requestByteThreshold (* 64 1024 1024)}
                  :onError (fn [phase ex ctx]
                             ;; Route to your structured logger / alerting sink
                             {:phase phase :ctx ctx :message (.getMessage ex)})})
        fut (future (hw/run-loop! writer))]
    (hw/offer! writer {:requestId "req-1" :path "/api/v1/items" :status 200})
    (hw/stop! writer)
    @fut)

  ;; Query directly from BigQuery without streaming-insert fees:
  (let [uri-prefix "gs://my-telemetry-bucket/my-service/events/"]
    (bq/create-table
      {:tableId    {:dataset "analytics" :table "service_events_ext"}
       :definition {:type                    "EXTERNAL"
                    :autodetect              true
                    :sourceUris              [(str uri-prefix "*")]
                    :formatOptions           {:type "NEWLINE_DELIMITED_JSON"}
                    :hivePartitioningOptions {:mode            "AUTO"
                                              :sourceUriPrefix uri-prefix}}}))
  (bq/query "SELECT dt, hr, count(*) AS cnt FROM `analytics.service_events_ext` WHERE dt = CURRENT_DATE() GROUP BY 1, 2"))
