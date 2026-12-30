(ns gcp.dev.pkg.update
  "Common 3-tier SDK update protocol shared across gcp packages:
   1. inspect / status / handoff (read-only analysis + local file mapping)
   2. sync! (advance manifest.edn, deps.edn, and worktree; warn on REPL restart)
   3. regenerate! (assert runtime SDK, refuse :interpret unless :force? true, skip :superficial)
   4. verify! (assert runtime SDK, check binding/certification freshness, reload main namespaces)"
  (:require
   [clojure.core.match :refer [match]]
   [clojure.set :as set]
   [clojure.string :as string]
   [gcp.build.core :as build-core]
   [gcp.dev.compiler :as compiler]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.changelog :as changelog]
   [gcp.dev.pkg.package :as pkg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.toolchain.emit.facade :as facade]
   [gcp.dev.toolchain.fuzz :as fuzz]
   [gcp.dev.util :as u]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [taoensso.telemere :as tel]))

(defn inspect
  "Inspects the update state of pkg-key without modifying state files or bindings.
   Pass :fetch? true to run git fetch --all --tags first."
  [pkg-key & {:keys [fetch?]}]
  (when fetch?
    (p/fetch-all-upstream pkg-key))
  (sync/handoff (p/as-pkg pkg-key)))

(defn sync!
  "Synchronizes pkg-key to the latest upstream Maven release (updating manifest.edn,
   deps.edn, and worktree), then returns the resulting inspect/handoff report."
  [pkg-key]
  (p/sync-to-release pkg-key)
  (inspect pkg-key))

(defn class-patch
  "Returns the unified git diff for a single class (FQCN or simple class name) in pkg-key."
  ([pkg-key fqcn-or-name]
   (class-patch pkg-key fqcn-or-name (p/summary pkg-key)))
  ([pkg-key fqcn-or-name summary-map]
   (p/patch pkg-key summary-map {:fqcns [fqcn-or-name]
                                 :include-internal? true
                                 :include-exempt? true
                                 :include-impl-only? true})))

(defn certify-fqcn
  "Compiles (if non-custom) and fuzz-certifies a single FQCN after asserting runtime SDK version.
   Optional ctx map supports {:parsed-pkgs :verified-sdks :manifest-hashes} to reuse pre-resolved state."
  ([fqcn]
   (certify-fqcn nil fqcn))
  ([ctx fqcn]
   (let [pkg-key (p/lookup-pkg-key fqcn)]
     (if (contains? (p/packages) pkg-key)
       (do
         (when-not (contains? (:verified-sdks ctx) pkg-key)
           (p/assert-runtime-sdk! pkg-key))
         (let [pkg     (or (get-in ctx [:parsed-pkgs pkg-key]) (p/parse pkg-key))
               custom? (contains? (:custom-namespace-mappings pkg) (symbol (str fqcn)))
               target  (p/target-file pkg fqcn)]
           (when-not custom?
             (let [node (p/analyze-class pkg fqcn)]
               (compiler/compile-to-file node target)))
           (fuzz/certify-file target {:pkg             pkg
                                      :pkg-key         pkg-key
                                      :fqcn            fqcn
                                      :skip-sdk-check? true
                                      :manifest-hash   (get-in ctx [:manifest-hashes pkg-key])})))
       (tel/log! :info ["Skipping certification for foreign type:" fqcn])))))

(defn certify-graph
  "Compiles and fuzz-certifies the dependency graph for fqcns in topological order."
  [& fqcns]
  (let [order (p/topological-order-many fqcns)
        pkg-keys (into #{}
                       (comp (keep p/lookup-pkg-key)
                             (filter #(contains? (p/packages) %)))
                       (concat fqcns order))
        _ (doseq [pkg-key pkg-keys]
            (p/assert-runtime-sdk! pkg-key))
        ctx {:verified-sdks   pkg-keys
             :parsed-pkgs     (into {} (map (juxt identity p/parse)) pkg-keys)
             :manifest-hashes (into {} (map (juxt identity (comp u/hasch p/manifest))) pkg-keys)}]
    (doseq [node order]
      (try
        (certify-fqcn ctx node)
        (catch Throwable t
          (tel/log! :error ["FAILED certifying" node])
          (throw t))))
    order))

(defn- package-certify-roots
  [pkg]
  (or (seq (concat (:certify-roots pkg)
                   (mapcat #(:certify-roots (p/as-pkg %)) (:support-packages pkg))))
      (:api-roots pkg)))

(defn regenerate!
  "Executes tier-gated binding regeneration and fuzz certification for pkg-key.
   Asserts the REPL runtime matches manifest.edn before touching any bindings.
   Options:
   - :fqcns   explicit seq of FQCNs to regenerate/certify
   - :full?   delete all generated bindings and rebuild from :certify-roots
   - :force?  allow regenerating even when tier is :interpret or :superficial"
  [pkg-key & {:keys [full? fqcns force?]}]
  (let [pkg (p/as-pkg pkg-key)
        _ (sync/assert-runtime-sdk! pkg)
        _ (sync/assert-worktree-ready! pkg)
        h (sync/handoff pkg)
        tier (:tier h)
        roots (package-certify-roots pkg)]
    (cond
      (seq fqcns)
      (let [certified (apply certify-graph fqcns)]
        {:package (:name pkg)
         :status :ok
         :tier tier
         :certified certified})

      full?
      (do
        (when (empty? roots)
          (throw (ex-info (str "No :certify-roots or :api-roots configured for " pkg-key)
                          {:package pkg-key})))
        (p/delete-bindings pkg-key)
        (let [certified (apply certify-graph roots)]
          {:package (:name pkg)
           :status :ok
           :tier tier
           :full? true
           :certified certified}))

      (and (= tier :superficial) (not force?))
      (do
        (tel/log! :info ["Skipping regeneration for" (:name pkg) "- update is :superficial."])
        {:package (:name pkg)
         :status :skipped
         :tier :superficial
         :reason "Update is superficial; no binding regeneration required."})

      (and (= tier :interpret) (not force?))
      (throw (ex-info (str "Update for " (:name pkg)
                           " is tier :interpret; review handoff actions before regenerating (or pass :force? true).")
                      {:package (:name pkg)
                       :status :blocked
                       :tier :interpret
                       :handoff h}))

      :else
      (let [targets (or (seq (get-in h [:triage :regenerate-targets]))
                        roots)]
        (when (empty? targets)
          (throw (ex-info (str "No regeneration targets or :certify-roots found for " pkg-key)
                          {:package pkg-key :handoff h})))
        (let [certified (apply certify-graph targets)]
          {:package (:name pkg)
           :status :ok
           :tier tier
           :certified certified})))))

(defn verify!
  "Asserts runtime SDK alignment, checks all :certify-roots binding files exist and have
   fresh certifications, and reloads main-namespaces with :reload."
  ([pkg-key]
   (verify! pkg-key (:main-namespaces (p/as-pkg pkg-key))))
  ([pkg-key main-namespaces]
   (let [pkg (p/as-pkg pkg-key)
         _ (sync/assert-runtime-sdk! pkg)
         _ (sync/assert-worktree-ready! pkg)
         roots (package-certify-roots pkg)
         order (if (seq roots) (p/topological-order-many roots) [])
         pkg-keys (into #{pkg-key}
                        (comp (keep p/lookup-pkg-key)
                              (filter #(contains? (p/packages) %)))
                        (concat (:support-packages pkg) order))
         parsed-pkgs     (into {} (map (juxt identity p/parse)) pkg-keys)
         manifest-hashes (into {} (map (juxt identity (comp u/hasch p/manifest))) pkg-keys)
         {:keys [missing stale]}
         (reduce (fn [acc fqcn]
                   (let [node-pkg-key (p/lookup-pkg-key fqcn)
                         node-pkg     (get parsed-pkgs node-pkg-key)
                         target       (p/target-file (or node-pkg node-pkg-key) fqcn)]
                     (cond
                       (or (nil? target) (not (.exists target)))
                       (update acc :missing conj {:fqcn fqcn :file (some-> target .getPath)})

                       (fuzz/certification-stale? target {:pkg           node-pkg
                                                          :pkg-key       node-pkg-key
                                                          :fqcn          fqcn
                                                          :manifest-hash (get manifest-hashes node-pkg-key)})
                       (update acc :stale conj {:fqcn fqcn :file (.getPath target)})

                       :else acc)))
                 {:missing [] :stale []}
                 order)]
     (binding [g/*verify-schemas* true]
       (doseq [ns-sym main-namespaces]
         (require :reload ns-sym)))
     (let [verified          (g/verify-registry! (name (:name pkg)))
           verified-commands (dwim/verify-commands! (name (:name pkg)))
           stale-facades     (when (seq (:facades pkg))
                               (facade/package-facades-stale? pkg-key))]
       (cond-> {:package           (:name pkg)
                :status            (if (and (empty? missing) (empty? stale) (not stale-facades)) :ok :stale)
                :total             (count order)
                :verified-schemas  (:verified verified)
                :verified-commands (:verified verified-commands)
                :missing           missing
                :stale             stale
                :reloaded          (vec main-namespaces)}
         stale-facades (assoc :stale-facades stale-facades))))))

(defn release-status
  "Returns read-only release readiness, next version, and global status for pkg-key."
  [pkg-key]
  (let [pkg    (p/as-pkg pkg-key)
        status (build-core/release-status pkg)]
    (if (seq (:facades pkg))
      (assoc status :facades-stale? (facade/package-facades-stale? pkg-key))
      status)))

(defn remaining-by-category
  "Returns uncertified API types grouped by category for pkg-key."
  [pkg-key]
  (into (sorted-map)
        (keep (fn [[cat fqcns]]
                (let [remaining (remove (fn [fqcn]
                                          (let [target (p/target-file pkg-key fqcn)]
                                            (and (.exists target)
                                                 (boolean (fuzz/certified? target)))))
                                        fqcns)]
                  (when (seq remaining)
                    [cat (vec remaining)]))))
        (p/api-types-by-category pkg-key)))

(defn reduce-types
  [acc t]
  (if (symbol? t)
    (conj acc t)
    (match t
      [(:or
         :array
         'java.util.List
         'java.lang.Iterable
         'com.google.api.gax.paging.Page
         'com.google.api.core.ApiFuture
         'com.google.common.util.concurrent.ListenableFuture) E] (reduce-types acc E)
      ['java.util.Map (K :guard symbol?) (V :guard symbol?)] (conj acc K V)
      [(:or 'com.google.api.gax.longrunning.OperationFuture) A B] (conj acc A B)

      :else (throw (Exception. (str "unmatched shape: " t))))))

(defn client-method-types
  [client-fqcn]
  (let [{:keys [category methods]} (p/lookup-class client-fqcn)
        _       (assert (= :client category))
        all     (reduce
                  (fn [acc {:keys [returnType parameters]}]
                    (let [acc (reduce-types acc returnType)]
                      (reduce reduce-types acc (map :type parameters))))
                  #{}
                  (remove #(string/ends-with? (:name %) "Callable") methods))
        {:keys [package]} (u/split-fqcn client-fqcn)
        native  (into (sorted-set) (filter pkg/native-types all))
        peer    (into (sorted-set) (filter #(string/starts-with? % package) all))
        foreign (into (sorted-set) (remove (set/union native peer pkg/scalars)) all)]
    {:peer    peer
     :foreign foreign
     :native  native}))

(defn clean-method [m]
  (-> (dissoc m :static? :private? :abstract? :beta? :parameter-mappings)
      (update :parameters (fn [ps] (mapv #(dissoc % :varArgs?) ps)))))

(defn draft-changelog!
  "Drafts or updates the release entry in packages/<pkg>/CHANGELOG.md."
  [pkg-key & [opts]]
  (changelog/draft! pkg-key opts))

(defn user-types [& client-fqcns]
  (let [ms    (map client-method-types client-fqcns)
        {:keys [peer]} (apply (partial merge-with into) ms)
        peers (into (sorted-set)
                    (map #(if (u/nested-fqcn? %)
                            (symbol (:parent-fqcn (u/split-fqcn %)))
                            %))
                    peer)]
    (p/topological-order-many peers)))
