(ns gcp.global.discovery
  "Offline-first progressive disclosure and validation runtime for gcp packages.

   Zero extra dependencies beyond gcp.global. Supports embedded classpath resources,
   local cache files, optional HTTPS mirrors, and a pluggable GCS fetcher hook."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.string :as string]
    [gcp.dwim :as dwim]
    [gcp.global :as g]
    [malli.core :as m])
  (:import
    (java.io ByteArrayInputStream ByteArrayOutputStream File InputStream PushbackReader)
    (java.net URI)
    (java.net.http HttpClient HttpRequest HttpResponse$BodyHandlers)
    (java.nio.charset StandardCharsets)
    (java.util.zip GZIPInputStream)))

(defonce ^:dynamic *packages* (atom {}))
(defonce ^:dynamic *discovery-cache* (atom {}))

(defonce ^:dynamic *cache-dir*
  (or (System/getenv "GCP_CACHE_DIR")
      (str (System/getProperty "user.home") "/.cache/gcp-clj")))

(defonce ^:dynamic *gcs-fetcher* (atom nil))

(def ^:private default-search-limit 10)
(def ^:private default-schemas-limit 50)
(def ^:private default-expand-depth 2)

(defn- pkg->sym
  [pkg]
  (cond
    (symbol? pkg) pkg
    (keyword? pkg) (symbol (if-let [ns-part (namespace pkg)]
                             (str ns-part "." (name pkg))
                             (name pkg)))
    (string? pkg) (symbol pkg)
    :else (throw (ex-info (str "Invalid package identifier: " (pr-str pkg))
                          {:package pkg}))))

(defn- pkg->resource-path
  "Maps 'gcp.developer-knowledge -> \"gcp/developer-knowledge/discovery.edn\"
   and 'gcp.storage.transfer-manager -> \"gcp/storage/transfer-manager/discovery.edn\"."
  [pkg-sym]
  (str (string/replace (name (pkg->sym pkg-sym)) "." "/") "/discovery.edn"))

(defn- pkg->schema-prefix
  [pkg-sym]
  (str (name (pkg->sym pkg-sym))))

(defn- compact-map
  "Removes entries whose value is nil."
  [m]
  (reduce-kv (fn [acc k v]
               (if (nil? v) acc (assoc acc k v)))
             {}
             m))

(defn register-package!
  "Registers package metadata for discovery. Merges over any prior registration."
  [pkg-sym meta-map]
  (let [sym (pkg->sym pkg-sym)]
    (swap! *packages* update sym (fn [prev] (merge prev (compact-map meta-map))))
    (swap! *discovery-cache* dissoc sym)
    sym))

(defn packages
  "Returns the map of registered packages keyed by package symbol."
  []
  @*packages*)

(defn clear-cache!
  "Clears cached discovery.edn payloads."
  []
  (reset! *discovery-cache* {})
  nil)

(defn- gunzip-bytes
  [^bytes raw]
  (with-open [gz  (GZIPInputStream. (ByteArrayInputStream. raw))
              out (ByteArrayOutputStream.)]
    (io/copy gz out)
    (.toByteArray out)))

(defn- decode-bytes
  [^bytes raw path-or-name]
  (let [lower     (string/lower-case (str path-or-name))
        gzipped?  (string/ends-with? lower ".gz")
        plain     (if gzipped? (gunzip-bytes raw) raw)
        text      (String. plain StandardCharsets/UTF_8)
        base-name (if gzipped? (subs lower 0 (- (count lower) 3)) lower)]
    (if (string/ends-with? base-name ".edn")
      (with-open [r (PushbackReader. (io/reader (ByteArrayInputStream. plain)))]
        (edn/read r))
      text)))

(defn- read-stream-bytes
  [^InputStream in]
  (with-open [in  in
              out (ByteArrayOutputStream.)]
    (io/copy in out)
    (.toByteArray out)))

(defn- cache-file-for
  [spec]
  (when-let [rel (or (:resource spec) (:cache-path spec))]
    (let [f (io/file *cache-dir* rel)]
      f)))

(defn- write-cache-file!
  [^File f ^bytes raw]
  (when f
    (io/make-parents f)
    (with-open [out (io/output-stream f)]
      (.write out raw))))

(defn- fetch-https-bytes
  [url]
  (let [client (HttpClient/newHttpClient)
        req    (-> (HttpRequest/newBuilder (URI/create url))
                   (.GET)
                   (.build))
        resp   (.send client req (HttpResponse$BodyHandlers/ofByteArray))
        status (.statusCode resp)]
    (if (<= 200 status 299)
      (.body resp)
      (throw (ex-info (str "HTTP " status " fetching " url)
                      {:url url :status status})))))

(defn load-resource
  "Loads a resource descriptor map using the priority chain:
     1. Classpath resource (:resource)
     2. Local cache file under *cache-dir*
     3. HTTPS mirror (:https-url) when (:fetch? opts) is true
     4. Pluggable @*gcs-fetcher* hook when (:gcs-uri spec) is present
   Automatically gunzips .gz files and parses .edn / .edn.gz payloads.
   Returns nil when the resource cannot be located."
  [spec & [{:keys [fetch? cache?] :or {fetch? false cache? true} :as opts}]]
  (let [spec     (if (string? spec) {:resource spec} spec)
        res-path (:resource spec)
        hint     (or res-path (:https-url spec) (:gcs-uri spec) "")]
    (or
      ;; 1. Classpath
      (when res-path
        (when-let [url (io/resource res-path)]
          (decode-bytes (read-stream-bytes (io/input-stream url)) res-path)))
      ;; 2. Local cache
      (when-let [^File cf (cache-file-for spec)]
        (when (.exists cf)
          (decode-bytes (read-stream-bytes (io/input-stream cf)) (.getName cf))))
      ;; 3. HTTPS mirror
      (when (and fetch? (:https-url spec))
        (let [^bytes raw (fetch-https-bytes (:https-url spec))]
          (when cache?
            (when-let [^File cf (cache-file-for spec)]
              (write-cache-file! cf raw)))
          (decode-bytes raw hint)))
      ;; 4. Pluggable GCS hook
      (when-let [fetcher (and fetch? (:gcs-uri spec) @*gcs-fetcher*)]
        (when-let [raw (fetcher spec opts)]
          (let [^bytes raw-bytes (if (bytes? raw)
                                   raw
                                   (.getBytes (str raw) StandardCharsets/UTF_8))]
            (when cache?
              (when-let [^File cf (cache-file-for spec)]
                (write-cache-file! cf raw-bytes)))
            (decode-bytes raw-bytes hint)))))))

(defn load-package-discovery
  "Loads gcp/<path>/discovery.edn from classpath and merges any registered metadata."
  [pkg-sym]
  (let [sym (pkg->sym pkg-sym)]
    (if-let [cached (get @*discovery-cache* sym)]
      cached
      (let [res-path (pkg->resource-path sym)
            disk     (load-resource {:resource res-path})
            reg      (get @*packages* sym)
            merged   (compact-map (merge {:package sym} disk reg))]
        (swap! *discovery-cache* assoc sym merged)
        merged))))

(defn- schema-belongs-to-pkg?
  [pkg-sym schema-k]
  (when (keyword? schema-k)
    (when-let [kns (namespace schema-k)]
      (let [prefix (pkg->schema-prefix pkg-sym)]
        (or (= kns prefix)
            (string/starts-with? kns (str prefix ".")))))))

(defn- pkg-schema-keys
  [pkg-sym]
  (sort (filter #(schema-belongs-to-pkg? pkg-sym %)
                (keys (g/get-all-schemas)))))

(defn- command->op-entry
  [cmd]
  (compact-map
    {:cmd         (:cmd cmd)
     :facade      (:facade cmd)
     :group       (:group cmd)
     :semantics   (:semantics cmd)
     :returns     (:returns cmd)
     :return-tag  (:return-tag cmd)
     :aliases     (:aliases cmd)
     :java/method (:java/method cmd)
     :arities     (when-let [ar (:arities cmd)]
                    (if (sequential? ar)
                      (mapv :name ar)
                      ar))}))

(defn- live-ops-for-pkg
  [pkg-sym]
  (let [sym (pkg->sym pkg-sym)]
    (into {}
          (map (fn [[_ cmd]]
                 [(:facade cmd) (command->op-entry cmd)]))
          (dwim/commands-for-ns sym))))

(defn ops
  "Returns merged discovery.edn :ops and live dwim/*commands* metadata for pkg-sym."
  [pkg-sym]
  (let [sym      (pkg->sym pkg-sym)
        disc     (load-package-discovery sym)
        disc-ops (or (:ops disc) {})
        live     (live-ops-for-pkg sym)
        all-keys (into (sorted-set) (concat (keys disc-ops) (keys live)))]
    (into (sorted-map)
          (map (fn [k]
                 [k (compact-map (merge (get live k) (get disc-ops k)))]))
          all-keys)))

(defn- resolve-op-key
  [pkg-sym ops-map op-sym-or-kw]
  (let [sym (pkg->sym pkg-sym)]
    (cond
      (contains? ops-map op-sym-or-kw)
      op-sym-or-kw

      (symbol? op-sym-or-kw)
      (if (namespace op-sym-or-kw)
        op-sym-or-kw
        (let [qualified (symbol (name sym) (name op-sym-or-kw))]
          (when (contains? ops-map qualified)
            qualified)))

      (keyword? op-sym-or-kw)
      (or (some (fn [[k v]]
                  (when (= (:cmd v) op-sym-or-kw)
                    k))
                ops-map)
          (let [qualified (symbol (name sym) (name op-sym-or-kw))]
            (when (contains? ops-map qualified)
              qualified)))

      (string? op-sym-or-kw)
      (resolve-op-key sym ops-map (symbol op-sym-or-kw)))))

(defn op
  "Returns the merged op descriptor for a single op (facade symbol, unqualified symbol,
   :cmd keyword, or string), or nil if not found."
  [pkg-sym op-sym-or-kw]
  (let [sym     (pkg->sym pkg-sym)
        ops-map (ops sym)]
    (when-let [k (resolve-op-key sym ops-map op-sym-or-kw)]
      (assoc (get ops-map k) :op k))))

(defn summary
  "Returns a compact orientation map for pkg-sym, preserving legacy keys when present."
  [pkg-sym]
  (let [sym      (pkg->sym pkg-sym)
        disc     (load-package-discovery sym)
        ops-map  (ops sym)
        guide-m  (or (:guides disc) {})
        ex-idx   (or (:examples-index disc) {})
        sch-keys (pkg-schema-keys sym)]
    (compact-map
      (merge (select-keys disc [:package :service :version :sdk-version
                                :discovery-url :dk-filter :name :groups])
             {:package        sym
              :ops-count      (count ops-map)
              :guides         (vec (sort (keys guide-m)))
              :examples-count (count ex-idx)
              :schemas-count  (count sch-keys)}))))

(defn readme
  "Loads the package README markdown if bundled, else returns a descriptive :not-bundled map.
   Falls back to legacy :primer resource descriptor when :readme is absent."
  [pkg-sym]
  (let [sym  (pkg->sym pkg-sym)
        disc (load-package-discovery sym)]
    (if-let [spec (or (:readme disc) (:primer disc))]
      (or (load-resource spec)
          {:status  :not-bundled
           :package sym
           :message "README resource declared but not found."})
      {:status  :not-bundled
       :package sym
       :message "README not yet bundled for this package."})))

(defn primer
  "Backward-compatible alias for `readme`."
  [pkg-sym]
  (readme pkg-sym))

(defn- safe-schema-obj
  [schema-k]
  (try
    (when-let [raw (g/get-schema schema-k)]
      (m/schema raw (g/mopts)))
    (catch Exception _
      nil)))

(defn- unwrap-schema-type
  [s]
  (when s
    (let [t (m/type s)]
      (if (or (= :ref t) (= :malli.core/schema t))
        (recur (m/deref s))
        s))))

(defn schema-keys
  "Returns a vector of map entry keys for a :map Malli schema key, or nil if not a :map."
  [schema-kw]
  (when-let [s (unwrap-schema-type (safe-schema-obj schema-kw))]
    (when (= :map (m/type s))
      (mapv first (m/entries s)))))

(defn- compact-type-label
  [s]
  (try
    (let [t (m/type s)]
      (case t
        :enum              (vec (m/children s))
        :ref               (first (m/children s))
        :malli.core/schema (let [f (m/form s)]
                             (if (keyword? f) f (compact-type-label (m/deref s))))
        :=                 (list := (first (m/children s)))
        (:string :int :double :boolean :keyword :symbol :any :nil :uuid) t
        :fn                (or (:error/message (m/properties s)) :fn)
        t))
    (catch Exception _
      (pr-str (g/form s)))))

(defn- expand-schema-node
  [s depth seen template?]
  (when s
    (let [props (m/properties s)
          t     (m/type s)]
      (cond
        (= :malli.core/schema t)
        (let [ref-k (let [f (m/form s)] (when (keyword? f) f))
              target (m/deref s)]
          (cond
            (and ref-k (or (seen ref-k) (<= depth 0)))
            (if template? ref-k {:ref ref-k})

            target
            (let [inner (expand-schema-node target
                                            (if ref-k (dec depth) depth)
                                            (if ref-k (conj seen ref-k) seen)
                                            template?)]
              (if template?
                inner
                (if ref-k
                  (cond-> {:ref ref-k :schema inner}
                    (:doc props) (assoc :doc (:doc props)))
                  inner)))

            :else
            (if template? ref-k (compact-type-label s))))

        (= := t)
        (let [v (first (m/children s))]
          (if template? v {:= v}))

        (= :ref t)
        (let [ref-k (first (m/children s))]
          (if (or (seen ref-k) (<= depth 0))
            (if template? ref-k {:ref ref-k})
            (if-let [target (safe-schema-obj ref-k)]
              (let [inner (expand-schema-node target (dec depth) (conj seen ref-k) template?)]
                (if template?
                  inner
                  (cond-> {:ref ref-k :schema inner}
                    (:doc props) (assoc :doc (:doc props)))))
              (if template? ref-k {:ref ref-k}))))

        (= :map t)
        (let [entries (m/children s)]
          (if template?
            (reduce (fn [acc [k entry-props child-s]]
                      (if (:optional entry-props)
                        acc
                        (assoc acc k (expand-schema-node child-s (dec depth) seen true))))
                    {}
                    entries)
            (into (sorted-map)
                  (map (fn [[k entry-props child-s]]
                         (let [req?     (not (:optional entry-props))
                               doc-str  (or (:doc entry-props)
                                            (:getter-doc entry-props))
                               expanded (if (<= depth 0)
                                          (compact-type-label child-s)
                                          (expand-schema-node child-s (dec depth) seen false))]
                           [k (compact-map {:type     expanded
                                            :required req?
                                            :doc      doc-str})])))
                  entries)))

        (= :enum t)
        (let [vals (vec (m/children s))]
          (if template? (first vals) {:enum vals}))

        (or (= :sequential t) (= :vector t) (= :set t))
        (let [child (first (m/children s))
              inner (if (<= depth 0)
                      (compact-type-label child)
                      (expand-schema-node child (dec depth) seen template?))]
          (if template?
            (if (= :set t) #{inner} [inner])
            [t inner]))

        (= :map-of t)
        (let [[k-s v-s] (m/children s)]
          (if template?
            {(expand-schema-node k-s (dec depth) seen true)
             (expand-schema-node v-s (dec depth) seen true)}
            [:map-of
             (expand-schema-node k-s (dec depth) seen false)
             (expand-schema-node v-s (dec depth) seen false)]))

        (or (= :or t) (= :orn t))
        (let [children (if (= :orn t)
                         (map (fn [[_ _ c]] c) (m/children s))
                         (m/children s))]
          (if template?
            (expand-schema-node (first children) depth seen true)
            (into [:or] (map #(expand-schema-node % depth seen false) children))))

        (= :and t)
        (let [first-child (first (m/children s))]
          (if template?
            (expand-schema-node first-child depth seen true)
            (into [:and] (map #(expand-schema-node % depth seen false) (m/children s)))))

        (= :maybe t)
        (let [child (first (m/children s))]
          (if template?
            (expand-schema-node child depth seen true)
            (expand-schema-node child depth seen false)))

        :else
        (if template?
          (case t
            :string  "example"
            :int     0
            :double  0.0
            :boolean false
            :keyword :keyword
            :symbol  'sym
            (compact-type-label s))
          (compact-type-label s))))))

(defn expand-schema
  "Bounded recursive expansion of a Malli schema key.
   Options:
     :depth    — recursion depth limit (default 2)
     :template — when true, returns a minimal valid EDN skeleton map (default false)"
  [schema-kw & [{:keys [depth template]
                 :or   {depth default-expand-depth template false}}]]
  (when-let [s (safe-schema-obj schema-kw)]
    (expand-schema-node s depth #{schema-kw} (boolean template))))

(defn schema-template
  "Returns a minimal valid EDN skeleton for schema-kw."
  [schema-kw]
  (expand-schema schema-kw {:depth default-expand-depth :template true}))

(defn schemas
  "Lists or filters Malli schema keys belonging to pkg-sym, bounded by :limit (default 50)."
  [pkg-sym & [query-or-opts]]
  (let [sym      (pkg->sym pkg-sym)
        opts     (cond
                   (map? query-or-opts) query-or-opts
                   (string? query-or-opts) {:query query-or-opts}
                   :else {})
        limit    (or (:limit opts) default-schemas-limit)
        q        (some-> (:query opts) string/lower-case)
        all-keys (pkg-schema-keys sym)
        matched  (if (and q (not (string/blank? q)))
                   (filter #(string/includes? (string/lower-case (str %)) q) all-keys)
                   all-keys)]
    (vec (take limit matched))))

(defn- matches-query?
  [q-tokens text]
  (let [hay (string/lower-case (str text))]
    (every? #(string/includes? hay %) q-tokens)))

(defn search
  "Offline case-insensitive token/substring search across ops, schemas, schema keys,
   guides, and examples-index for pkg-sym. Bounded by :limit (default 10)."
  [pkg-sym query & [{:keys [limit] :or {limit default-search-limit}}]]
  (let [sym      (pkg->sym pkg-sym)
        q-tokens (if (string/blank? (str query))
                   []
                   (string/split (string/lower-case (string/trim (str query))) #"\s+"))
        disc     (load-package-discovery sym)
        ops-m    (ops sym)
        op-hits  (for [[k v] ops-m
                       :when (matches-query?
                               q-tokens
                               (str k " " (:cmd v) " " (:group v) " " (:summary v)))]
                   (compact-map {:kind :op :id k :cmd (:cmd v) :summary (:summary v)}))
        sch-hits (for [k (pkg-schema-keys sym)
                       :let [ks (schema-keys k)]
                       :when (matches-query?
                               q-tokens
                               (str k " " (string/join " " (map name (or ks [])))))]
                   (compact-map {:kind :schema :id k :keys (when (seq ks) (vec (take 10 ks)))}))
        g-hits   (for [[id g] (:guides disc)
                       :when (matches-query?
                               q-tokens
                               (str id " " (:title g) " " (:summary g)))]
                   (compact-map {:kind :guide :id id :title (:title g) :summary (:summary g)}))
        ex-hits  (for [[id ex] (:examples-index disc)
                       :when (matches-query?
                               q-tokens
                               (str id " " (:title ex) " " (string/join " " (map str (:ops ex)))))]
                   (compact-map {:kind :example :id id :title (:title ex)}))]
    (vec (take limit (concat op-hits sch-hits g-hits ex-hits)))))

(defn search-all
  "Runs `search` across all registered packages, bounded by :limit (default 10)."
  [query & [{:keys [limit] :or {limit default-search-limit} :as opts}]]
  (vec (take limit
             (mapcat (fn [pkg-sym]
                       (map #(assoc % :package pkg-sym)
                            (search pkg-sym query opts)))
                     (sort (keys @*packages*))))))

(defn check
  "Dry-run dwim/_match-arity validation without executing cloud calls.
   Returns {:ok true :cmd parsed} or {:ok false :error msg :data ex-data}."
  [facade-sym args]
  (let [cmd (dwim/command-by-facade facade-sym)]
    (if-not cmd
      {:ok    false
       :error (str "No defdwim command registered for facade " (pr-str facade-sym))
       :data  {:facade facade-sym}}
      (let [res (dwim/_match-arity (assoc cmd :argv (vec args)))]
        (if-let [err (:error res)]
          (compact-map {:ok    false
                        :error (ex-message err)
                        :data  (ex-data err)})
          {:ok true :cmd (:ok res)})))))

(defn guides
  "Lists available guides for pkg-sym ([] when absent)."
  [pkg-sym]
  (let [sym  (pkg->sym pkg-sym)
        disc (load-package-discovery sym)]
    (if-let [gm (:guides disc)]
      (vec (sort-by :id (vals gm)))
      [])))

(defn guide
  "Loads a cookbook guide markdown by id for pkg-sym."
  [pkg-sym guide-id]
  (let [sym  (pkg->sym pkg-sym)
        disc (load-package-discovery sym)]
    (if-let [entry (get-in disc [:guides guide-id])]
      (or (when (:resource entry)
            (load-resource entry))
          {:status  :not-found
           :package sym
           :guide   guide-id
           :message "Guide resource declared but not found."})
      {:status  :not-found
       :package sym
       :guide   guide-id
       :message "Guide not found for this package."})))

(defn examples
  "Searches :examples-index for pkg-sym ([] when absent), bounded by :limit (default 10)."
  [pkg-sym & [op-or-query {:keys [limit] :or {limit default-search-limit}}]]
  (let [sym  (pkg->sym pkg-sym)
        disc (load-package-discovery sym)
        idx  (:examples-index disc)]
    (if-not (seq idx)
      []
      (let [q-tokens (when (some? op-or-query)
                       (string/split (string/lower-case (string/trim (str op-or-query))) #"\s+"))
            matched  (for [[id ex] (sort-by key idx)
                           :when (or (empty? q-tokens)
                                     (matches-query?
                                       q-tokens
                                       (str id " " (:title ex) " "
                                            (string/join " " (map str (:ops ex))) " "
                                            (string/join " " (map name (:tags ex))))))]
                       (assoc ex :id id))]
        (vec (take limit matched))))))

(defn example
  "Loads a single translated example from examples.edn.gz via the locator chain."
  [pkg-sym example-id & [opts]]
  (let [sym  (pkg->sym pkg-sym)
        disc (load-package-discovery sym)]
    (if-let [entry (get-in disc [:examples-index example-id])]
      (let [bundle (load-resource entry opts)]
        (if (map? bundle)
          (or (get bundle example-id)
              {:status  :not-found
               :package sym
               :example example-id
               :message "Example id missing from bundle."})
          {:status  :not-found
           :package sym
           :example example-id
           :message "Example bundle could not be loaded."}))
      {:status  :not-found
       :package sym
       :example example-id
       :message "Example not found for this package."})))

(defn links
  "Returns canonical doc URLs, :discovery-url, and :dk-filter for pkg-sym."
  [pkg-sym]
  (let [sym  (pkg->sym pkg-sym)
        disc (load-package-discovery sym)
        urls (into (sorted-set)
                   (concat
                     (keep :url (:groups disc))
                     (mapcat :official-urls (vals (:guides disc)))
                     (mapcat :urls (vals (:ops disc)))))]
    (compact-map
      {:package       sym
       :discovery-url (:discovery-url disc)
       :dk-filter     (:dk-filter disc)
       :urls          (vec urls)})))

(defn dk-query
  "Synthesizes a Developer Knowledge search query map {:query ... :filter ...}
   for a facade op symbol or Malli schema keyword."
  [key-or-op]
  (let [pkg-sym (when (and (instance? clojure.lang.Named key-or-op)
                           (namespace key-or-op))
                  (let [ns-parts (string/split (namespace key-or-op) #"\.")]
                    (when (>= (count ns-parts) 2)
                      (symbol (string/join "." (take 2 ns-parts))))))
        disc    (when pkg-sym (load-package-discovery pkg-sym))
        op-meta (when (and pkg-sym (symbol? key-or-op))
                  (get-in disc [:ops key-or-op]))
        props   (when (keyword? key-or-op)
                  (g/properties key-or-op))
        terms   (cond-> []
                  (:dk-query op-meta)    (conj (:dk-query op-meta))
                  (seq (:dk-keywords op-meta)) (into (:dk-keywords op-meta))
                  (empty? op-meta)       (conj (name key-or-op))
                  (:fqcn props)          (conj (:fqcn props)))
        q-str   (string/join " " (distinct (remove string/blank? terms)))]
    (compact-map
      {:query  q-str
       :filter (:dk-filter disc)})))

(defn contract
  "Returns pure-data contract metadata and lazily derived Malli [:function ...] form
   for a defdwim command or non-defdwim facade var carrying :gcp/contract metadata."
  [pkg-sym op-sym-or-kw]
  (let [sym      (pkg->sym pkg-sym)
        resolved (or (resolve-op-key sym (ops sym) op-sym-or-kw)
                     (if (and (symbol? op-sym-or-kw) (not (namespace op-sym-or-kw)))
                       (symbol (name sym) (name op-sym-or-kw))
                       op-sym-or-kw))
        cmd      (or (when (symbol? resolved) (dwim/command-by-facade resolved))
                     (when (symbol? resolved)
                       (when-let [v (try (requiring-resolve resolved) (catch Throwable _ nil))]
                         (when-let [c (:gcp/contract (meta v))]
                           (let [arglists (:arglists (meta v))]
                             (cond-> (assoc c :facade resolved)
                               (and (nil? (:arities c)) (seq arglists))
                               (assoc :arities
                                      (into (sorted-map)
                                            (keep (fn [al]
                                                    (when (and (vector? al) (not-any? #{'&} al))
                                                      [(count al)
                                                       (into [:catn]
                                                             (map-indexed (fn [i p]
                                                                            [(keyword (if (symbol? p) (name p) (str "arg" i)))
                                                                             :any])
                                                                          al))])))
                                            arglists))))))))]
    (if-not cmd
      {:status  :not-found
       :package sym
       :op      op-sym-or-kw
       :message "No contract found for operation."}
      (compact-map
        {:facade    (:facade cmd)
         :cmd       (:cmd cmd)
         :arities   (:arities cmd)
         :returns   (some-> (:returns cmd) g/normalize-return-contract)
         :fn-schema (dwim/command->fn-schema cmd)}))))

(defn discover
  "Unified Design A multi-arity discovery dispatcher for gcp package facades.

   Usage:
     (discover pkg)
     (discover pkg :readme)
     (discover pkg :ops)
     (discover pkg :op op-sym-or-kw)
     (discover pkg :contract op-sym-or-kw)
     (discover pkg :search query & [opts])
     (discover pkg :schemas & [query-or-opts])
     (discover pkg :schema schema-kw & [opts])
     (discover pkg :validate op-sym-or-kw & args)
     (discover pkg :guides)
     (discover pkg :guide guide-id)
     (discover pkg :examples & [op-or-query opts])
     (discover pkg :example example-id & [opts])
     (discover pkg :links)"
  ([pkg-sym]
   (summary pkg-sym))
  ([pkg-sym action & args]
   (let [sym (pkg->sym pkg-sym)]
     (case action
       (:readme :primer) (readme sym)
       :ops      (ops sym)
       :op       (op sym (first args))
       :contract (contract sym (first args))
       :search   (apply search sym args)
       :schemas  (apply schemas sym args)
       :schema   (apply expand-schema args)
       :validate (let [[op-id & call-args] args
                       resolved (or (resolve-op-key sym (ops sym) op-id)
                                    (if (and (symbol? op-id) (not (namespace op-id)))
                                      (symbol (name sym) (name op-id))
                                      op-id))]
                   (check resolved call-args))
       :guides   (guides sym)
       :guide    (guide sym (first args))
       :examples (apply examples sym args)
       :example  (apply example sym args)
       :links    (links sym)
       (throw (ex-info (str "Unknown discover action: " (pr-str action))
                       {:package sym
                        :action  action
                        :valid   [:readme :ops :op :contract :search :schemas :schema
                                  :validate :guides :guide :examples :example :links]}))))))
