(ns gcp.dev.pkg
  (:require
   [babashka.fs :as fs]
   [clojure.edn :as edn]
   [clojure.java.io :as io]
   [clojure.string :as string]
   [edamame.core :as eda]
   [gcp.dev.pkg.git :as git]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.maven :as mvn]
   [gcp.dev.pkg.package :as pkg]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.toolchain.analyzer :as analyzer]
   [gcp.dev.toolchain.parser :as parser]
   [gcp.dev.toolchain.parser.core :as parser-core]
   [gcp.dev.toolchain.shared :as shared]
   [gcp.dev.util :as u]
   [malli.core :as m])
  (:import
   (java.io File)))

(def global reg/global)
(def foreign reg/foreign)
(defn packages [] (reg/packages))

#!----------------------------------------------------------------------------------------------------------------------

(defn as-pkg [pkg-like]
  (if (keyword? pkg-like)
    (or (get (packages) pkg-like)
        (throw (Exception. (str "unknown package key " pkg-like))))
    pkg-like))

(defn update-package-deps [pkg-like]
  (sync/update-package-deps (as-pkg pkg-like)))

(defn update-all-deps
  "Updates deps.edn for all registered packages."
  []
  (doseq [pkg-key (keys (packages))]
    (update-package-deps pkg-key)))

(defn delete-bindings
  "Deletes the entire contents of the package's bindings-target-root directory."
  [pkg-like]
  (let [pkg (as-pkg pkg-like)
        root (io/file (layout/package-bindings-root pkg) "gcp")]
    (when (fs/exists? root)
      (println "Deleting bindings root:" (str root))
      (fs/delete-tree root))))

(defn status [pkg-like]
  (sync/status (as-pkg pkg-like)))

(defn status-all
  "Returns a sorted map of sync, deployment, and runtime status across all registered packages."
  []
  (sync/status-all))

(defn runtime-status [pkg-like]
  (sync/runtime-status (as-pkg pkg-like)))

(defn assert-runtime-sdk! [pkg-like]
  (sync/assert-runtime-sdk! (as-pkg pkg-like)))

(defn gc-worktrees
  [& opts]
  (apply sync/gc-worktrees opts))

(defn fetch-all-upstream [pkg-like]
  (sync/fetch-all-upstream (as-pkg pkg-like)))

(defn needs-sync? [pkg-like]
  (sync/needs-sync? (as-pkg pkg-like)))

(defn sync-to-release [pkg-like]
  (sync/sync-to-release (as-pkg pkg-like)))

(defn releases
  ([pkg-like] (sync/releases (as-pkg pkg-like)))
  ([pkg-like from-ver to-ver] (sync/releases (as-pkg pkg-like) from-ver to-ver)))

(defn delta
  ([pkg-like] (sync/delta (as-pkg pkg-like)))
  ([pkg-like new-rev] (sync/delta (as-pkg pkg-like) new-rev))
  ([pkg-like old-rev new-rev] (sync/delta (as-pkg pkg-like) old-rev new-rev)))

(defn summary
  ([pkg-like] (sync/summary (as-pkg pkg-like)))
  ([pkg-like new-rev] (sync/summary (as-pkg pkg-like) new-rev))
  ([pkg-like old-rev new-rev] (sync/summary (as-pkg pkg-like) old-rev new-rev)))

(defn superficial-file?
  ([path] (sync/superficial-file? path))
  ([pkg-like path] (sync/superficial-file? (as-pkg pkg-like) path)))

(defn- summary-map? [x]
  (and (map? x)
       (contains? x :package)
       (not (contains? x :googleapis/mvn-artifact))))

(defn- pkg-from-summary [m]
  (let [pkg-name (:package m)]
    (or (some #(when (= (:name %) pkg-name) %) (vals (packages)))
        (throw (ex-info (str "Unknown package in summary map: " pkg-name)
                        {:package pkg-name})))))

(defn update-tier
  ([pkg-or-summary]
   (if (summary-map? pkg-or-summary)
     (sync/update-tier (pkg-from-summary pkg-or-summary) pkg-or-summary)
     (let [pkg (as-pkg pkg-or-summary)]
       (sync/update-tier pkg (sync/summary pkg)))))
  ([pkg-like summary-or-delta]
   (sync/update-tier (as-pkg pkg-like) summary-or-delta)))

(defn needs-interpretation?
  ([pkg-or-summary]
   (if (summary-map? pkg-or-summary)
     (sync/needs-interpretation? (pkg-from-summary pkg-or-summary) pkg-or-summary)
     (let [pkg (as-pkg pkg-or-summary)]
       (sync/needs-interpretation? pkg (sync/summary pkg)))))
  ([pkg-like summary-or-delta]
   (sync/needs-interpretation? (as-pkg pkg-like) summary-or-delta)))

(defn handoff
  ([pkg-or-summary]
   (if (summary-map? pkg-or-summary)
     (sync/handoff (pkg-from-summary pkg-or-summary) pkg-or-summary)
     (sync/handoff (as-pkg pkg-or-summary))))
  ([pkg-like summary-map]
   (sync/handoff (as-pkg pkg-like) summary-map)))

(defn patch
  "Returns a unified diff patch string for meaningful files in a summary/delta map.
   Wraps sync/patch."
  ([pkg-or-summary]
   (if (summary-map? pkg-or-summary)
     (sync/patch (pkg-from-summary pkg-or-summary) pkg-or-summary)
     (let [pkg (as-pkg pkg-or-summary)]
       (sync/patch pkg (sync/summary pkg)))))
  ([arg1 arg2]
   (if (summary-map? arg1)
     (sync/patch (pkg-from-summary arg1) arg1 arg2)
     (sync/patch (as-pkg arg1) arg2)))
  ([pkg-like summary-map opts]
   (sync/patch (as-pkg pkg-like) summary-map opts)))

#!----------------------------------------------------------------------------------------------------------------------

(defonce ^:private *parse-cache (atom {}))

(defn clear-memory-cache!
  "Clears in-memory parsed package and parser/git SHA caches without deleting .gcp_cache."
  []
  (reset! *parse-cache {})
  (parser-core/clear-memory-cache!))

(defn clear-cache []
  (reset! *parse-cache {})
  (parser/clear-cache)
  (git/clear-cache!))

(defn package-root [pkg-like]
  (:package-root (as-pkg pkg-like)))

(defn manifest
  "Reads the manifest.edn file for the given package.
   Returns the manifest map or nil if not found."
  [pkg-like]
  (let [root (:state-root (as-pkg pkg-like))
        manifest-file (io/file root "manifest.edn")]
    (when (.exists manifest-file)
      (edn/read-string (slurp manifest-file)))))

(defn parse
  "Analyzes a package specified by keyword (e.g. :bigquery), static definition map, or path string.
   Returns the parsed package AST with :type :parsed. Memoized in-memory across calls until
   parser.core reloads, the package definition or repo HEAD changes, or clear-cache is called."
  [pkg-like]
  (cond
    (keyword? pkg-like)
    (if-let [pkg-def (get (packages) pkg-like)]
      (parse pkg-def)
      (throw (ex-info "Unknown package keyword" {:package pkg-like :available (keys (packages))})))
    (map? pkg-like)
    (if (= (:type pkg-like) :parsed)
      pkg-like
      (let [src-root (layout/package-source-root pkg-like)
            repo-sha (when src-root (parser-core/get-git-sha src-root))
            cache-key [(parser-core/parser-version-key)
                       (some-> src-root .getAbsolutePath)
                       repo-sha
                       (select-keys pkg-like [:name :package-root :bindings-target-root
                                              :include :exclude :exempt-types :opaque-types
                                              :custom-namespace-mappings :support-packages
                                              :package-prefixes :parser-options])]]
        (if-let [cached (get @*parse-cache cache-key)]
          cached
          (let [parsed (pkg/parse pkg-like)]
            (swap! *parse-cache assoc cache-key parsed)
            parsed))))
    :else
    (throw (ex-info "Invalid argument to parse" {:arg pkg-like}))))

(defn lookup-pkg-key [class-like]
  (let [fqcn (str (if (map? class-like)
                    (:fqcn class-like)
                    class-like))]
    (->> (packages)
         (keep (fn [[pkg-key {:keys [package-prefixes]}]]
                 (when-let [best (->> package-prefixes
                                      (filter #(string/starts-with? fqcn %))
                                      (sort-by count >)
                                      first)]
                   [(count best) pkg-key])))
         (sort-by first >)
         first
         second)))

(defn lookup-class
  ([class-like]
   (if (symbol? class-like)
     (lookup-class (str class-like))
     (when-let [pkg-key (lookup-pkg-key class-like)]
       (lookup-class pkg-key class-like))))
  ([pkg-like class-like]
   (let [pkg (parse pkg-like)]
     (when-let [node (pkg/lookup-class pkg class-like)]
       (into (sorted-map) node)))))

(defn target-file
  ([class-like]
   (if (symbol? class-like)
     (target-file (str class-like))
     (when-let [pkg-key (lookup-pkg-key class-like)]
       (target-file pkg-key class-like))))
  ([pkg-like class-like]
   (let [pkg (parse pkg-like)]
     (when-let [node (pkg/lookup-class pkg class-like)]
       (pkg/fqcn->target-file pkg (:fqcn node))))))

(defn target-file->fqcn
  ([file]
   (let [path (if (instance? File file)
                (.getPath file)
                (str file))
         services? (string/includes? path "services")
         candidates (->> (packages)
                         (filter (fn [[_ pkg]]
                                   (or (string/starts-with? path (.getPath (layout/package-bindings-root pkg)))
                                       (string/starts-with? path (.getPath (:package-root pkg))))))
                         (sort-by (fn [[_ pkg]] (- (count (.getPath (layout/package-bindings-root pkg)))))))
         preferred (filter (fn [[k _]] (= services? (string/ends-with? (name k) "-services"))) candidates)
         fallback  (remove (fn [[k _]] (= services? (string/ends-with? (name k) "-services"))) candidates)
         ordered-keys (map first (concat preferred fallback))]
     (when-not (seq ordered-keys)
       (throw (ex-info (str "Could not determine package for target file: " path)
                       {:path path})))
     (some #(target-file->fqcn % file) ordered-keys)))
  ([pkg-like file]
   (let [pkg (parse pkg-like)]
     (pkg/target-file->fqcn pkg file))))

(defn fqcn->target-file [fqcn]
  (let [pkg-key (lookup-pkg-key fqcn)
        pkg (parse pkg-key)]
    (pkg/fqcn->target-file pkg fqcn)))

(defn package-api-types
  "returns sorted list of all binding targets for the given package"
  [pkg-like]
  (let [{:keys [custom-namespace-mappings exempt-types] :as pkg} (parse pkg-like)
        pred (into (or exempt-types #{}) (map #(str %)) (keys custom-namespace-mappings))]
    (sort (remove (fn [fqcn]
                    (or (pred fqcn)
                        (:private? (get-in pkg [:class/by-fqcn fqcn]))))
                  (keys (:class/by-fqcn pkg))))))

(defn class-deps
  "Analyzes the dependencies of a node and returns a map separating them into
   :internal (same package/service) and :foreign (external, e.g. java.*, protobuf)."
  ([class-like]
   (class-deps (lookup-pkg-key class-like) class-like false))
  ([pkg-like class-like]
   (class-deps pkg-like class-like false))
  ([pkg-like class-like recursive?]
   (let [pkg  (parse pkg-like)
         support-pkgs (mapv #(parse %) (:support-packages pkg))]
     (pkg/class-deps pkg class-like (get foreign :mappings) support-pkgs recursive?))))

(defn _analyze-class
  ([class-like]
   (_analyze-class (lookup-pkg-key class-like) class-like))
  ([pkg-like class-like]
   (assert (some? pkg-like))
   (if-let [{:keys [custom-namespace-mappings exempt-types] :as pkg} (parse pkg-like)]
     (if-let [{:keys [fqcn] :as class-node} (lookup-class pkg class-like)]
       (if (contains? custom-namespace-mappings (symbol fqcn))
         (throw (Exception. (str "Class " fqcn " is listed as custom override and is exempt from analysis")))
         (if (contains? exempt-types fqcn)
           (throw (Exception. (str "Class " fqcn " is listed as exempt-type and is exempt from analysis")))
           (let [deps (class-deps pkg class-node)]
             (analyzer/analyze-class-node (assoc class-node :deps deps)))))
       (throw (ex-info (str "failed to find node for class-like '" class-like "'")
                       {:pkg-like pkg-like :class-like class-like})))
     (throw (Exception. (str "failed to parse package " pkg-like))))))

(def analyze-class
  (let [*cache (atom {})
        *ana-timestamp (atom analyzer/LOADED)]
    (fn analyze
      ([class-like]
       (analyze (lookup-pkg-key class-like) class-like))
      ([pkg-like class-like]
       (if (= @*ana-timestamp analyzer/LOADED)
         (do
           ;; read-aside
           (if-let [node (get @*cache class-like)]
             node
             (let [node (_analyze-class pkg-like class-like)]
               (swap! *cache assoc class-like node)
               node)))
         (do
           (reset! *cache {})
           (reset! *ana-timestamp analyzer/LOADED)
           (let [node (_analyze-class pkg-like class-like)]
             (swap! *cache assoc class-like node)
             node)))))))

(defn api-types-by-category [pkg-like]
  (let [pkg (parse pkg-like)]
    (reduce
      (fn [acc fqcn]
        (if (u/nested-fqcn? fqcn)
          acc
          (let [{:keys [category]} (lookup-class pkg fqcn)]
            (if (contains? acc category)
              (update-in acc [category] conj fqcn)
              (assoc acc category (sorted-set fqcn))))))
      (sorted-map)
      (package-api-types pkg))))

(defn global-api-types-by-category []
  (reduce
    (partial merge-with into)
    (map api-types-by-category (keys (packages)))))

(defn require-graph-many [fqcns]
  (let [visited (atom {})
        foreign (atom (sorted-set))
        pkg-cache (atom {})]
    (letfn [(get-parsed-pkg [pkg-key]
              (if-let [pkg (get @pkg-cache pkg-key)]
                pkg
                (let [pkg (parse pkg-key)
                      ns->fqcn (pkg/package-ns->fqcn pkg)
                      pkg (assoc pkg :ns->fqcn ns->fqcn)]
                  (swap! pkg-cache assoc pkg-key pkg)
                  pkg)))
            (visit [curr]
              (let [curr-fqcn (str curr)
                    pkg-key (lookup-pkg-key curr-fqcn)]
                (when-not (contains? @visited curr-fqcn)
                  (if-not (contains? (packages) pkg-key)
                    (do (swap! visited assoc curr-fqcn #{})
                        (swap! foreign conj curr-fqcn))
                    (let [pkg (get-parsed-pkg pkg-key)
                          custom-ns (get (:custom-namespace-mappings pkg) (symbol curr-fqcn))
                          exempt? (contains? (:exempt-types pkg) curr-fqcn)
                          requires (cond
                                     exempt? #{}
                                     custom-ns
                                     ;; For custom handwritten bindings, we STRICTLY rely on the parsed Clojure :require graph.
                                     ;; Including Java-level class-deps here would re-introduce the circular dependencies
                                     ;; (e.g., Field <-> FieldList) that the handwritten files are specifically designed to sever.
                                     (let [rel-path (str (-> (name custom-ns)
                                                             (string/replace "." "/")
                                                             (string/replace "-" "_"))
                                                         ".clj")
                                           ;; use io/resource to seamlessly find the file whether it's in src/ or src/custom/
                                           res (io/resource rel-path)
                                           clj-deps (if res
                                                      (let [content (slurp res)
                                                            ns-form (eda/parse-string content)
                                                            reqs (when (and (seq? ns-form) (= 'ns (first ns-form)))
                                                                   (->> ns-form
                                                                        (drop 2)
                                                                        (filter #(and (seq? %) (= :require (first %))))
                                                                        first
                                                                        rest))
                                                            ns-syms (map #(if (coll? %) (first %) %) reqs)
                                                            ;; Check all packages (including support packages like bigquery-services)
                                                            ;; so we can correctly resolve transitive targets (like QueryParameter).
                                                            all-pkgs (map get-parsed-pkg (keys (packages)))]
                                                        (->> ns-syms
                                                             (keep (fn [ns-sym]
                                                                     (some (fn [p] (get (:ns->fqcn p) ns-sym))
                                                                           all-pkgs)))
                                                             (into (sorted-set))))
                                                      #{})]
                                       clj-deps)
                                     :else
                                     (let [node (analyze-class curr-fqcn)]
                                       (doseq [[dep-fqcn type] (:require-types node)]
                                         (when (= :foreign type)
                                           (swap! foreign conj (str dep-fqcn))))
                                       (into (sorted-set) (map str) (keys (:require-types node)))))]
                      (swap! visited assoc curr-fqcn requires)
                      (doseq [dep requires]
                        (visit dep)))))))]
      (doseq [fqcn fqcns]
        (visit fqcn))
      {:graph @visited
       :foreign @foreign})))

(defn require-graph [fqcn]
  (:graph (require-graph-many [fqcn])))

(defn topological-order-many
  [fqcns]
  (let [fqcns (m/coerce [:seqable [:or :string symbol?]] fqcns)
        {:keys [graph]} (require-graph-many fqcns)
        visited (atom #{})
        visiting (atom #{})
        stack (atom [])]
    (letfn [(visit [node]
              (if (contains? @visiting node)
                (throw (ex-info "Circular dependency detected" {:node node :visiting @visiting}))
                (when-not (contains? @visited node)
                  (swap! visiting conj node)
                  (doseq [dep (get graph node)]
                    (visit dep))
                  (swap! visiting disj node)
                  (swap! visited conj node)
                  (swap! stack conj node))))]
      (doseq [node (keys graph)]
        (visit node))
      (->> @stack
           (map #(if (u/nested-fqcn? %)
                   (:parent-fqcn (u/split-fqcn %))
                   %))
           distinct
           (filterv (fn [node]
                      (let [pkg-key (lookup-pkg-key node)]
                        (if (contains? (packages) pkg-key)
                          (let [pkg (parse pkg-key)]
                            (not (or (contains? (:custom-namespace-mappings pkg) (symbol node))
                                     (contains? (:exempt-types pkg) node))))
                          false))))))))

(defn topological-order [fqcn]
  (topological-order-many [fqcn]))
