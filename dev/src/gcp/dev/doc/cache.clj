(ns gcp.dev.doc.cache
  "Success-only konserve + hasch cache for LLM and Decisions API calls,
   with pending batch handle persistence and git-tracked EDN seed export/read.

   Two-tier lookup hierarchy:
     L1 — Local konserve filestore (`gcp-doc-cache`, under `gcp.dev.store/root`).
     L2 — Read-only git-tracked seed file (`dev/state/<pkg>/doc-cache.edn`).

   Key invariants:
     - Only non-error, non-blocked responses are persisted (`success-response?`).
     - Responses pass through `sanitize-for-cache` before konserve writes to strip
       `:thoughtSignature` byte vectors (which fail Fressian serialization) and
       normalize stray `java.lang.Byte` values.
     - `*touched-keys*` / `with-key-tracking` records every cache key read or written
       during a pipeline run so `export-seed!` persists the exact minimal closure
       needed for 0-LLM-call regeneration on fresh clones."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.pprint :as pprint]
    [gcp.dev.pkg.layout :as layout]
    [gcp.dev.store :as store]
    [gcp.dev.util :as u])
  (:import
    (java.io File PushbackReader)))

(def doc-store-name "gcp-doc-cache")
(def batch-store-name "gcp-doc-batches")

(defonce ^:dynamic *seed-cache* (atom {}))
(def ^:dynamic *touched-keys* nil)

(defn track-key!
  "Records `k` in `*touched-keys*` when dynamic key tracking is active."
  [k]
  (when (and *touched-keys* k)
    (swap! *touched-keys* conj k))
  k)

(defmacro with-key-tracking
  "Executes `body` while recording all accessed/stored cache keys into `keys-atom`."
  [keys-atom & body]
  `(binding [*touched-keys* ~keys-atom]
     ~@body))

(defn cache-key
  "Computes a deterministic content hash for a full canonical request map
   (including :op, :prompt-version, :model, :config / :api-version+:questions, and :input)."
  [req-map]
  (u/hasch req-map))

(defn ^File seed-file
  "Returns dev/state/<pkg>/doc-cache.edn for the given package key."
  [pkg-key]
  (io/file layout/state-root (name pkg-key) "doc-cache.edn"))

(defn clear-seed-cache!
  "Clears the in-memory seed file cache."
  []
  (reset! *seed-cache* {})
  nil)

(defn load-seed
  "Loads dev/state/<pkg>/doc-cache.edn as a read-only seed map (cached in memory).
   Returns {} when the seed file does not exist."
  [pkg-key]
  (when pkg-key
    (let [k (keyword (name pkg-key))]
      (if-let [cached (get @*seed-cache* k)]
        cached
        (let [^File f (seed-file k)
              data    (if (.exists f)
                        (with-open [r (PushbackReader. (io/reader f))]
                          (or (edn/read r) {}))
                        {})]
          (swap! *seed-cache* assoc k data)
          data)))))

(defn success-response?
  "Returns true only when a response represents a clean, non-blocked, non-error result."
  [resp]
  (cond
    (nil? resp) false
    (map? resp) (and (not (contains? resp :error))
                     (nil? (get-in resp [:promptFeedback :blockReason])))
    :else true))

(defn get-cached
  "Looks up a cached entry by key in konserve first, then in the git-tracked seed map."
  ([k] (get-cached k nil))
  ([k pkg-key]
   (let [v (store/get doc-store-name k)]
     (if (some? v)
       (do (track-key! k) v)
       (when pkg-key
         (when-some [sv (get (load-seed pkg-key) k)]
           (track-key! k)
           sv))))))

(defn sanitize-for-cache
  "Removes non-Fressian / bulky binary fields (such as :thoughtSignature byte vectors)
   and normalizes any stray java.lang.Byte values so konserve serialization always succeeds."
  [x]
  (cond
    (map? x)
    (reduce-kv (fn [acc k v]
                 (if (= k :thoughtSignature)
                   acc
                   (assoc acc k (sanitize-for-cache v))))
               {}
               x)

    (vector? x) (mapv sanitize-for-cache x)
    (set? x)    (into #{} (map sanitize-for-cache) x)
    (sequential? x) (doall (map sanitize-for-cache x))
    (instance? Byte x) (long x)
    :else x))

(defn put-cached!
  "Persists value to konserve only when it passes `success-response?`."
  [k value]
  (when (success-response? value)
    (store/put! doc-store-name k (sanitize-for-cache value))
    (track-key! k)
    true))

(defn evict!
  "Removes a single key from the doc cache store."
  [k]
  (store/evict! doc-store-name k))

(defn with-cache
  "Cache-aside wrapper keyed by (cache-key req-map).
   On miss, invokes (compute-fn) and caches the result only if (valid? res) is true
   (defaults to `success-response?`)."
  ([req-map compute-fn]
   (with-cache req-map compute-fn nil))
  ([req-map compute-fn {:keys [pkg-key valid?] :or {valid? success-response?}}]
   (let [k      (cache-key req-map)
         cached (get-cached k pkg-key)]
     (if (some? cached)
       (do (track-key! k) cached)
       (let [res (compute-fn)]
         (when (valid? res)
           (store/put! doc-store-name k (sanitize-for-cache res))
           (track-key! k))
         res)))))

(defn save-pending-batch!
  "Persists an in-flight batch handle (batch-name -> metadata map) for resumable polling."
  [batch-name metadata]
  (store/put! batch-store-name batch-name metadata)
  batch-name)

(defn get-pending-batch
  "Returns persisted metadata for an in-flight batch job, or nil."
  [batch-name]
  (store/get batch-store-name batch-name))

(defn remove-pending-batch!
  "Removes a completed/failed batch handle from the pending store."
  [batch-name]
  (store/evict! batch-store-name batch-name))

(defn list-pending-batches
  "Returns a map of {batch-name metadata} for all pending batch handles."
  []
  (into (sorted-map)
        (keep (fn [entry]
                (let [k (if (map? entry) (:key entry) entry)]
                  (when k
                    [k (store/get batch-store-name k)]))))
        (try
          (store/list-keys batch-store-name)
          (catch Exception _ []))))

(defn export-seed!
  "Exports present entries for `cache-keys` from konserve (falling back to existing seed)
   into a sorted EDN seed file at dev/state/<pkg>/doc-cache.edn.
   When :merge? is true (default), preserves previously exported seed entries.
   Returns {:file File :count N}."
  ([pkg-key cache-keys]
   (export-seed! pkg-key cache-keys nil))
  ([pkg-key cache-keys {:keys [merge?] :or {merge? true}}]
   (let [base    (if merge? (or (load-seed pkg-key) {}) {})
         fresh   (into {}
                       (keep (fn [k]
                               (when-some [v (get-cached k pkg-key)]
                                 [k v])))
                       cache-keys)
         entries (into (sorted-map) (merge base fresh))
         ^File f (seed-file pkg-key)]
     (io/make-parents f)
     (with-open [w (io/writer f)]
       (binding [*print-namespace-maps* false]
         (pprint/pprint entries w)))
     (swap! *seed-cache* assoc (keyword (name pkg-key)) entries)
     {:file f :count (count entries)})))
