(ns gcp.dev.doc.cache
  "Success-only konserve + hasch cache for LLM and Decisions API calls,
   with pending batch handle persistence and git-tracked EDN seed export/read."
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

(defonce *seed-cache* (atom {}))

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
       v
       (when pkg-key
         (get (load-seed pkg-key) k))))))

(defn put-cached!
  "Persists value to konserve only when it passes `success-response?`."
  [k value]
  (when (success-response? value)
    (store/put! doc-store-name k value)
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
       cached
       (let [res (compute-fn)]
         (when (valid? res)
           (store/put! doc-store-name k res))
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
        (map (fn [k] [k (store/get batch-store-name k)]))
        (try
          (store/list-keys batch-store-name)
          (catch Exception _ []))))

(defn export-seed!
  "Exports present entries for `cache-keys` from konserve into a sorted EDN seed file
   at dev/state/<pkg>/doc-cache.edn. Returns {:file File :count N}."
  [pkg-key cache-keys]
  (let [entries (into (sorted-map)
                      (keep (fn [k]
                              (when-some [v (store/get doc-store-name k)]
                                [k v])))
                      cache-keys)
        ^File f (seed-file pkg-key)]
    (io/make-parents f)
    (with-open [w (io/writer f)]
      (binding [*print-namespace-maps* false]
        (pprint/pprint entries w)))
    (swap! *seed-cache* assoc (keyword (name pkg-key)) entries)
    {:file f :count (count entries)}))
