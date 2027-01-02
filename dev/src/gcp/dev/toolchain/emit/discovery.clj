(ns gcp.dev.toolchain.emit.discovery
  "Deterministic emitter for resources/gcp/<pkg>/discovery.edn.

   Merges live defdwim structural metadata from core namespaces, package config,
   SDK versions from deps.edn, and optional preserved/curated overrides into a
   canonical, reproducible discovery.edn with :gcp.dev/generated metadata."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.pprint :as pprint]
    [clojure.string :as string]
    [gcp.dev.pkg :as p]
    [gcp.dev.toolchain.emit.facade :as facade]
    [gcp.dev.util :as u])
  (:import
    (java.io File)))

(def emitter-version "v1")
(def generated-header ";; THIS FILE IS GENERATED; DO NOT EDIT")

(defn ^File discovery-file
  "Resolves the discovery.edn resource file for `facade-ns` within `pkg`."
  [pkg facade-ns]
  (facade/facade-discovery-file pkg facade-ns))

(defn sdk-version-from-deps
  "Extracts the :mvn/version for the package's primary Google SDK artifact from deps.edn."
  [pkg]
  (let [^File deps-file (io/file (:package-root pkg) "deps.edn")
        mvn-org         (:googleapis/mvn-org pkg)
        mvn-artifact    (:googleapis/mvn-artifact pkg)]
    (when (and (.exists deps-file) mvn-org mvn-artifact)
      (let [deps-data (edn/read-string (slurp deps-file))
            coord     (symbol mvn-org mvn-artifact)]
        (get-in deps-data [:deps coord :mvn/version])))))

(defn- compact-map
  [m]
  (reduce-kv (fn [acc k v]
               (if (nil? v) acc (assoc acc k v)))
             {}
             m))

(defn- read-existing-discovery
  [^File f]
  (when (.exists f)
    (let [m (edn/read-string (slurp f))]
      (when (map? m)
        (dissoc m :gcp.dev/generated)))))

(defn- build-ops-map
  [commands existing-ops overrides enriched-ops prefer-enriched?]
  (let [live-by-facade (into {}
                             (map (fn [cmd]
                                    [(:facade cmd)
                                     (compact-map
                                       (select-keys cmd [:cmd :group :semantics
                                                         :returns :java/method]))]))
                             commands)
        all-keys       (into (sorted-set)
                             (concat (keys live-by-facade)
                                     (keys existing-ops)
                                     (keys enriched-ops)
                                     (keys overrides)))]
    (into (sorted-map)
          (map (fn [op-sym]
                 (let [existing-op (or (get existing-ops op-sym) {})
                       enriched-op (or (get enriched-ops op-sym) {})
                       live-op     (or (get live-by-facade op-sym) {})
                       override-op (or (get overrides op-sym) {})
                       ;; 4-layer merge precedence (rightmost wins; nil keys omitted via compact-map):
                       ;;   prefer-enriched? = true  (default, stub-replacement packages):
                       ;;     existing-op < enriched-op < live-op < override-op
                       ;;   prefer-enriched? = false (hand-curated packages: bigquery, developer-knowledge):
                       ;;     enriched-op < existing-op < live-op < override-op
                       ;; So live defdwim structural fields and explicit :ops-overrides always win,
                       ;; while hand-curated prose/pitfalls/urls survive when prefer-enriched? is false.
                       merged      (if prefer-enriched?
                                     (merge (if (contains? enriched-ops op-sym)
                                              (dissoc existing-op :preferred :examples-code)
                                              existing-op)
                                            enriched-op live-op override-op)
                                     (merge enriched-op existing-op live-op override-op))]
                   [op-sym (compact-map merged)])))
          all-keys)))

(defn build-discovery-map
  "Builds a canonical discovery.edn map omitting absent/nil optional keys
   and attaching deterministic :gcp.dev/generated metadata."
  [{:keys [pkg facade-entry commands existing-disc enriched-ops prefer-enriched?]
    :or   {prefer-enriched? true}}]
  (let [facade-ns    (:facade-ns facade-entry)
        existing-ops (or (:ops existing-disc) {})
        overrides    (or (:ops-overrides facade-entry) {})
        ops-map      (build-ops-map commands existing-ops overrides (or enriched-ops {}) prefer-enriched?)
        service      (or (:service facade-entry)
                         (:service existing-disc)
                         (last (string/split (name facade-ns) #"\.")))
        version      (or (:version facade-entry)
                         (:version existing-disc))
        sdk-version  (or (:sdk-version facade-entry)
                         (sdk-version-from-deps pkg)
                         (:sdk-version existing-disc))
        disc-url     (or (:discovery-url facade-entry)
                         (:discovery-url pkg)
                         (:discovery-url existing-disc))
        dk-filter    (or (:dk-filter facade-entry)
                         (:dk-filter pkg)
                         (:dk-filter existing-disc))
        groups       (or (:groups facade-entry)
                         (:groups existing-disc))
        pkg-dir      (some-> (:package-root pkg) .getName)
        default-readme (when pkg-dir
                         (let [rf (io/file (:package-root pkg) "resources" "gcp" pkg-dir "README.md")]
                           (when (.exists rf)
                             {:resource (str "gcp/" pkg-dir "/README.md")})))
        readme       (or (:readme facade-entry)
                         (:readme pkg)
                         default-readme
                         (:readme existing-disc)
                         (:primer facade-entry)
                         (:primer pkg))
        guides       (or (:guides facade-entry)
                         (:guides pkg)
                         (:guides existing-disc))
        examples-idx (or (:examples-index facade-entry)
                         (:examples-index existing-disc))
        payload      (compact-map
                       {:package        facade-ns
                        :service        service
                        :version        version
                        :sdk-version    sdk-version
                        :discovery-url  disc-url
                        :dk-filter      dk-filter
                        :groups         (when (seq groups) (vec groups))
                        :readme         readme
                        :guides         (when (seq guides) guides)
                        :examples-index (when (seq examples-idx) examples-idx)
                        :ops            ops-map})
        h            (u/hasch {:emitter-version emitter-version
                               :payload         payload})]
    (assoc payload
           :gcp.dev/generated {:emitter 'gcp.dev.toolchain.emit.discovery
                               :version emitter-version
                               :hash    h})))

(defn render-discovery-edn
  "Renders a discovery.edn map with the generated header comment.
   Returns {:edn-map map :hash str :code str}."
  [args]
  (let [edn-map (build-discovery-map args)
        h       (get-in edn-map [:gcp.dev/generated :hash])
        body    (with-out-str
                  (binding [*print-namespace-maps* false]
                    (pprint/pprint edn-map)))]
    {:edn-map edn-map
     :hash    h
     :code    (str generated-header "\n" body)}))

(defn emit-discovery!
  "Emits discovery.edn for every facade declared in (:facades (p/as-pkg pkg-key)).
   When :preserve-existing? is true (default), preserves curated per-op metadata,
   :groups, :dk-filter, and optional OOB slots from any existing discovery.edn.
   Optional :enriched-ops maps {facade-ns {op-sym meta-map}}.
   When :prefer-enriched? is false, existing per-op keys win over :enriched-ops."
  [pkg-key & [{:keys [preserve-existing? enriched-ops prefer-enriched?]
               :or   {preserve-existing? true prefer-enriched? true}}]]
  (let [pkg     (p/as-pkg pkg-key)
        facades (:facades pkg)]
    (assert (seq facades) (str "No :facades declared on package " pkg-key))
    (vec
      (for [{:keys [facade-ns] :as entry} facades
            :let [commands (try
                             (facade/collect-facade-commands entry)
                             (catch Exception _ []))
                  ^File f  (discovery-file pkg facade-ns)
                  existing (when preserve-existing?
                             (read-existing-discovery f))
                  {:keys [edn-map hash code]} (render-discovery-edn
                                                {:pkg              pkg
                                                 :facade-entry     entry
                                                 :commands         commands
                                                 :existing-disc    existing
                                                 :enriched-ops     (get enriched-ops facade-ns)
                                                 :prefer-enriched? prefer-enriched?})]]
        (do
          (io/make-parents f)
          (spit f code)
          {:facade-ns facade-ns
           :file      f
           :hash      hash
           :ops-count (count (:ops edn-map))})))))
