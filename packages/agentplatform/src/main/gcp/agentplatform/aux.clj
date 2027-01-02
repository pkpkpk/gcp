(ns gcp.agentplatform.aux
  "Helpers for polling custom Agent Platform `*Operation` AutoValue DTOs.")

(defn wait-operation!
  "Polls a custom Agent Platform `*Operation` EDN map using `poll-fn` (called with
   `(:name op)`) until `:done` is truthy or `timeout-ms` elapses.

   Throws `ex-info` with `{:type :agentplatform/operation-error :operation op}` if
   `:error` is present on the completed operation, or `{:type :agentplatform/operation-timeout}`
   if `timeout-ms` expires.

   Options:
   - `:timeout-ms` (default 120000)
   - `:interval-ms` (default 2000)"
  {:gcp/contract {:args    [:or
                            [:cat :map fn?]
                            [:cat :map fn? :map]]
                  :returns :map}}
  ([op poll-fn]
   (wait-operation! op poll-fn nil))
  ([op poll-fn {:keys [timeout-ms interval-ms]
                :or   {timeout-ms  120000
                       interval-ms 2000}}]
   (let [deadline (+ (System/currentTimeMillis) (long timeout-ms))]
     (loop [cur op]
       (cond
         (:error cur)
         (throw (ex-info (str "Agent Platform operation failed: " (:name cur))
                         {:type      :agentplatform/operation-error
                          :operation cur}))

         (true? (:done cur))
         cur

         (>= (System/currentTimeMillis) deadline)
         (throw (ex-info (str "Timed out waiting for Agent Platform operation: " (:name cur))
                         {:type       :agentplatform/operation-timeout
                          :timeout-ms timeout-ms
                          :operation  cur}))

         :else
         (do
           (when (pos? (long interval-ms))
             (Thread/sleep (long interval-ms)))
           (recur (poll-fn (:name cur)))))))))
