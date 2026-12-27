(ns gcp.dev.doc.batch
  "Cache-miss-only inline Batch API runner and resumable poller built on
   gcp.genai.batches and gcp.dev.doc.cache."
  (:require
    [gcp.dev.doc.cache :as cache]
    [gcp.genai.batches :as batches]))

(def default-model "gemini-3.5-flash-lite")

(def terminal-states
  #{"JOB_STATE_SUCCEEDED"
    "JOB_STATE_FAILED"
    "JOB_STATE_CANCELLED"
    "JOB_STATE_EXPIRED"})

(defn- normalize-request-key
  [model prompt-version req]
  (let [canonical {:op             (or (:op req) :generate-content)
                   :prompt-version prompt-version
                   :model          model
                   :config         (:config req)
                   :input          (:contents req)}]
    (cache/cache-key canonical)))

(defn submit-inline-batch!
  "Computes cache keys for each request map in `requests`, separates konserve/seed hits
   from misses, and submits ONLY misses via gcp.genai.batches/create.
   Persists the pending batch handle in doc.cache for resumable polling.

   Each request map supports: {:contents ... :config ... :op ... :metadata ...}
   Returns {:hits {cache-key val} :batch-name str-or-nil :submitted-count N :cache-keys [...]}."
  [client {:keys [model requests prompt-version pkg-key]
           :or   {model default-model prompt-version "v1"}}]
  (let [keyed  (mapv (fn [req]
                       (let [ck (or (:cache-key req)
                                    (normalize-request-key model prompt-version req))]
                         {:cache-key ck
                          :request   req
                          :hit       (cache/get-cached ck pkg-key)}))
                     requests)
        hits   (into {}
                     (keep (fn [{:keys [cache-key hit]}]
                             (when (some? hit) [cache-key hit])))
                     keyed)
        misses (filterv #(nil? (:hit %)) keyed)]
    (if (empty? misses)
      {:hits            hits
       :batch-name      nil
       :submitted-count 0
       :cache-keys      (mapv :cache-key keyed)}
      (let [inlined (mapv (fn [{:keys [cache-key request]}]
                            ;; InlinedRequest/from-edn treats a bare String :contents as a
                            ;; sequential of Characters, emitting empty Content objects that
                            ;; fail server-side with INVALID_ARGUMENT (code 3). Always wrap
                            ;; string prompts in a single user Content map.
                            (let [raw-contents (:contents request)
                                  contents     (if (string? raw-contents)
                                                 [{:role "user" :parts [{:text raw-contents}]}]
                                                 raw-contents)]
                              (cond-> {:contents contents
                                       :metadata (assoc (:metadata request) :cache-key cache-key)}
                                (:config request) (assoc :config (:config request)))))
                          misses)
            job     (batches/create client model {:inlinedRequests inlined})
            bname   (:name job)]
        (when bname
          (cache/save-pending-batch!
            bname
            {:model        model
             :pkg-key      pkg-key
             :cache-keys   (mapv :cache-key misses)
             :submitted-at (str (java.time.Instant/now))}))
        {:hits            hits
         :batch-name      bname
         :job             job
         :submitted-count (count misses)
         :cache-keys      (mapv :cache-key keyed)}))))

(defn- process-completed-batch!
  [batch-name pending job]
  (let [inlined-resps (get-in job [:dest :inlinedResponses] [])
        ck-order      (:cache-keys pending [])
        results-atom  (atom {})
        errors-atom   (atom [])]
    (doseq [[idx resp] (map-indexed vector inlined-resps)]
      (let [ck (or (get-in resp [:metadata :cache-key])
                   (nth ck-order idx nil))]
        (if (or (contains? resp :error)
                (nil? (:response resp)))
          (swap! errors-atom conj {:cache-key ck :index idx :error (or (:error resp) :empty-response)})
          (do
            (when ck
              (cache/put-cached! ck (:response resp)))
            (when ck
              (swap! results-atom assoc ck (:response resp)))))))
    (cache/remove-pending-batch! batch-name)
    {:state   (:state job)
     :results @results-atom
     :errors  @errors-atom
     :job     job}))

(defn poll-batch!
  "Polls gcp.genai.batches/get until `batch-name` reaches a terminal state.
   Persists each successful InlinedResponse back to doc.cache under its :cache-key
   and removes the pending handle."
  [client batch-name & [{:keys [interval-ms max-wait-ms]
                         :or   {interval-ms 5000 max-wait-ms 600000}}]]
  (let [pending  (cache/get-pending-batch batch-name)
        deadline (+ (System/currentTimeMillis) max-wait-ms)]
    (loop []
      (let [job   (batches/get client batch-name)
            state (:state job)]
        (cond
          (terminal-states state)
          (process-completed-batch! batch-name pending job)

          (>= (System/currentTimeMillis) deadline)
          {:state   state
           :timeout true
           :job     job}

          :else
          (do
            (Thread/sleep ^long interval-ms)
            (recur)))))))

(defn run-inline-batch!
  "Submits only cache-missed requests as an inline batch and polls to completion.
   Makes 0 API calls when every request hits doc.cache."
  [client opts]
  (let [{:keys [hits batch-name submitted-count] :as sub} (submit-inline-batch! client opts)]
    (if (zero? submitted-count)
      {:state   "CACHE_HIT"
       :results hits
       :errors  []}
      (let [polled (poll-batch! client batch-name (:poll-opts opts))]
        (update polled :results #(merge hits %))))))
