(ns gcp.build.core
  "
  ======================================================================
  VERSIONING SCHEMA & DEPLOYMENT LIFECYCLE
  ======================================================================
  
  This namespace coordinates the building of wrapper packages (like bigquery 
  and storage) while decoupling them from the internal `global` package 
  versioning.

  We adopt a clean, independent schema mapping to the Clojure ecosystem 
  standard for wrapper libraries:
  
    <sdk-version>.<wrapper-revision> (e.g., 2.62.0.0, 2.62.0.1)

  State Management:
  Each package maintains its own `deployment.edn` state file, storing:
    1. The Hash of its `src/` directory and `deps.edn`.
    2. The SDK Version it was last built against (e.g., \"2.62.0\").
    3. The Revision Integer (e.g., 0, 1, 2).

  Lifecycle & Bumping Strategy:
  When `build` is called on a package:
    1. Check Git State: We first check if the package directory is dirty
       (has uncommitted changes).
       - If DIRTY: We build a transient `<sdk-version>.<revision>-DIRTY` 
         version. We DO NOT increment the official revision or update 
         `deployment.edn`. This prevents polluting the state with uncommitted 
         experiments.
       - If CLEAN: We proceed to hash and evaluate.
    2. Detect Changes: Hash the package's `src/` and `deps.edn`. Extract 
       the current underlying `sdk-version` from its `deps.edn`.
    3. Evaluate State:
       - No changes: If the hash matches the persisted state, `needs-deploy?` 
         is false. We do nothing and return the existing version.
       - SDK Bumped: If the `sdk-version` has changed (e.g., upgraded from 
         2.62.0 to 2.63.0), we trigger a build, set the revision to 0, 
         and the new artifact becomes `2.63.0.0`.
       - Wrapper Updated: If the `sdk-version` remains the same but the 
         hash differs (e.g., custom helper added), we trigger a build, 
         increment the existing revision by 1, and the artifact becomes 
         `2.62.0.1`.
         
  This provides zero noise for consumers, allows independent releases of 
  sibling packages, and preserves traceability to the underlying Google SDK.
  ======================================================================
  "
  (:require
   [clojure.java.io :as io]
   [clojure.string :as string]
   [clojure.tools.build.api :as b]
   [gcp.build.contracts :as contracts]
   [gcp.build.global :as global]
   [gcp.build.publishability :as pub]
   [gcp.build.readme :as readme]
   [gcp.build.util :as util]
   [gcp.dev.pkg.changelog :as changelog]
   [gcp.dev.pkg.git :as git]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.toolchain.fuzz :as fuzz]
   [gcp.dev.util :as dev-util]))

(defn package-state-file [pkg]
  (io/file (:state-root pkg) "deployment.edn"))

(defn current-state [pkg]
  (let [f (package-state-file pkg)]
    (if (.exists f)
      (merge {:revision 0 :hash nil :sdk-version nil :global-version nil}
             (read-string (slurp f)))
      {:revision 0 :hash nil :sdk-version nil :global-version nil})))

(defn current-hash [pkg deps-map]
  (let [root (:package-root pkg)
        paths (map #(io/file root %) (:paths deps-map))
        deps-file (io/file root "deps.edn")]
    (util/hash-dir (conj paths deps-file))))

(defn sibling-packages
  "Returns a sorted vector of [dep-sym sibling-pkg] pairs for any non-gcp/global
   :local/root dependencies in deps-map. Throws if a local-root dep cannot be
   resolved to a registered sibling package."
  [pkg deps-map]
  (let [pkg-root  (:package-root pkg)
        all-pkgs  (reg/packages)
        by-root   (into {}
                        (map (fn [[_ p]]
                               [(.getCanonicalPath (io/file (:package-root p))) p]))
                        all-pkgs)]
    (->> (:deps deps-map)
         (keep (fn [[dep-sym coord]]
                 (when (and (:local/root coord)
                            (not= dep-sym 'gcp/global))
                   (let [canon   (.getCanonicalPath (io/file pkg-root (:local/root coord)))
                         sibling (or (get by-root canon)
                                     (when (= "gcp" (namespace dep-sym))
                                       (get all-pkgs (keyword (name dep-sym)))))]
                     (when-not sibling
                       (throw (ex-info (str "Unresolvable :local/root dependency " dep-sym
                                            " in " (:name pkg))
                                       {:package    (:name pkg)
                                        :dep        dep-sym
                                        :local/root (:local/root coord)
                                        :canonical  canon})))
                     [dep-sym sibling]))))
         (sort-by (fn [[_ spkg]] (str (:lib spkg))))
         vec)))

(defn determine-version
  ([state current-sdk-version current-hash current-global-version is-dirty?]
   (determine-version state current-sdk-version current-hash current-global-version is-dirty? nil))
  ([state current-sdk-version current-hash current-global-version is-dirty? sibling-versions]
   (let [revision      (or (:revision state) 0)
         state-sibs    (not-empty (:sibling-versions state))
         current-sibs  (not-empty sibling-versions)]
     (if is-dirty?
       {:needs-deploy? true
        :dirty? true
        :version (str current-sdk-version "." revision "-DIRTY")}
       (if (and (= (:hash state) current-hash)
                (= (:global-version state) current-global-version)
                (= state-sibs current-sibs))
         {:needs-deploy? false
          :dirty? false
          :version (str current-sdk-version "." revision)}
         (let [new-revision (if (= (:sdk-version state) current-sdk-version)
                              (inc revision)
                              0)]
           {:needs-deploy? true
            :dirty? false
            :revision new-revision
            :version (str current-sdk-version "." new-revision)}))))))

(declare inspect-package)

(defn sibling-versions
  "Computes a sorted map of {sibling-lib version-str} for all sibling :local/root
   wrapper dependencies of pkg. Optional opts:
     :sibling-version-overrides - map of {pkg-name-or-lib published-version}
     :snapshot?                 - append -SNAPSHOT when resolving un-overridden siblings needing deploy"
  [pkg deps-map global-version & [{:keys [sibling-version-overrides snapshot?] :as opts}]]
  (let [sibs (sibling-packages pkg deps-map)]
    (when (seq sibs)
      (into (sorted-map)
            (map (fn [[_ spkg]]
                   (let [slib (:lib spkg)
                         over (or (get sibling-version-overrides (:name spkg))
                                  (get sibling-version-overrides slib))
                         ver  (or over
                                  (let [sinfo (inspect-package spkg global-version opts)]
                                    (cond-> (:version sinfo)
                                      (and snapshot?
                                           (:needs-deploy? sinfo)
                                           (not (string/ends-with? (:version sinfo) "-SNAPSHOT")))
                                      (str "-SNAPSHOT"))))]
                     [slib ver])))
            sibs))))

(defn pom
  ([pkg version global-version deps-map]
   (pom pkg version global-version deps-map nil))
  ([pkg version global-version deps-map {:keys [sibling-version-overrides snapshot?] :as opts}]
   (let [package-root (:package-root pkg)
         sibs         (sibling-packages pkg deps-map)
         sib-vers     (when (seq sibs)
                        (sibling-versions pkg deps-map global-version opts))
         project-deps (reduce (fn [acc [dep-sym spkg]]
                                (let [slib (:lib spkg)
                                      sver (get sib-vers slib)]
                                  (-> acc
                                      (dissoc dep-sym)
                                      (assoc slib {:mvn/version sver}))))
                              (-> (:deps deps-map)
                                  (dissoc 'gcp/global)
                                  (assoc (:lib reg/global) {:mvn/version global-version}
                                         'org.clojure/clojure {:mvn/version "1.12.0"}))
                              sibs)
         leftover-local (filter (fn [[_ coord]] (:local/root coord)) project-deps)]
     (when (seq leftover-local)
       (throw (ex-info (str "Refusing to build POM with unresolved :local/root deps for " (:name pkg))
                       {:package (:name pkg)
                        :local-deps (into {} leftover-local)})))
     (let [project (assoc deps-map :deps project-deps)
           basis (b/create-basis {:project project :dir (.getPath package-root)})
           src-dirs (mapv #(.getPath (io/file package-root %)) (:paths project))
           target-root (.getPath (io/file package-root "target"))
           clean-version (string/replace version #"-SNAPSHOT$" "")]
       {:src-dirs    src-dirs
        :lib         (:lib pkg)
        :version     version
        :basis       basis
        :target-root target-root
        :pom-data    (util/pom-template {:version     version
                                         :description (:description pkg)
                                         :url         "https://github.com/pkpkpk/gcp"
                                         :tag         (str (name (:name pkg)) "-" clean-version)})}))))

(defn inspect-package
  "Reads deps.edn, hashes source files, checks git dirty status, and computes
   the next version info for pkg without building or modifying state files."
  ([pkg global-version]
   (inspect-package pkg global-version nil))
  ([pkg global-version opts]
   (let [package-root (:package-root pkg)
         deps-file (io/file package-root "deps.edn")
         deps-map (read-string (slurp deps-file))
         sdk-dep (symbol (str (:googleapis/mvn-org pkg) "/" (:googleapis/mvn-artifact pkg)))
         sdk-version (get-in deps-map [:deps sdk-dep :mvn/version])
         repo-root (dev-util/get-gcp-repo-root)
         rel-path (dev-util/relative-path repo-root package-root)
         is-dirty? (git/dirty? repo-root rel-path)
         pkg-hash (current-hash pkg deps-map)
         state (current-state pkg)
         sib-vers (sibling-versions pkg deps-map global-version opts)
         version-info (determine-version state sdk-version pkg-hash global-version is-dirty? sib-vers)]
     (cond-> {:package (:name pkg)
              :lib (:lib pkg)
              :sdk-version sdk-version
              :version (:version version-info)
              :needs-deploy? (:needs-deploy? version-info)
              :dirty? (:dirty? version-info)
              :hash pkg-hash
              :global-version global-version
              :deps-map deps-map
              :state state}
       (:revision version-info) (assoc :revision (:revision version-info))
       (seq sib-vers) (assoc :sibling-versions sib-vers)))))

(defn stale-bindings
  "Returns a sorted vector of package-relative binding file paths whose
   certification is missing or stale relative to manifest.edn."
  [pkg]
  (let [bindings-root (layout/package-bindings-root pkg)
        package-root (:package-root pkg)]
    (if (and bindings-root (.exists bindings-root))
      (->> (file-seq bindings-root)
           (filter #(and (.isFile ^java.io.File %)
                         (string/ends-with? (.getName ^java.io.File %) ".clj")))
           (filter fuzz/certification-stale?)
           (mapv #(dev-util/relative-path package-root %))
           sort
           vec)
      [])))

(defn release-status
  "Returns a read-only release readiness report for pkg, combining deployment
   version state, manifest/deps alignment, binding certification freshness,
   git branch cleanliness, and gcp.global status."
  [pkg]
  (let [global-st (global/status)
        global-version (or (:next-version global-st) (:current-version global-st))
        pkg-info (inspect-package pkg global-version)
        manifest (sync/load-manifest pkg)
        manifest-ver (or (:googleapis/mvn-release manifest) (:version manifest))
        stale (stale-bindings pkg)
        cl-st (changelog/changelog-status pkg (:version pkg-info))
        readme-fresh? (not (readme/package-readme-stale? pkg))
        lint-res (pub/lint-package pkg)
        cd-st (contracts/contract-diff-status pkg)
        repo-root (dev-util/get-gcp-repo-root)
        branch (git/current-branch repo-root)
        on-main? (= "main" branch)
        state (:state pkg-info)
        current-version (when-let [sv (:sdk-version state)]
                          (str sv "." (or (:revision state) 0)))
        manifest-aligned? (and (some? (:sdk-version pkg-info))
                               (= (:sdk-version pkg-info) manifest-ver))]
    (cond-> {:package (:name pkg)
             :lib (:lib pkg)
             :sdk-version (:sdk-version pkg-info)
             :manifest-aligned? manifest-aligned?
             :next-version (:version pkg-info)
             :needs-deploy? (:needs-deploy? pkg-info)
             :dirty? (:dirty? pkg-info)
             :branch branch
             :on-main? on-main?
             :bindings-fresh? (empty? stale)
             :changelog-ready? (:ready? cl-st)
             :readme-fresh? readme-fresh?
             :releasable? (not (false? (:releasable? pkg)))
             :lint-ok? (:ok? lint-res)
             :contracts-compatible? (:compatible? cd-st)
             :global (dissoc global-st :hash)
             :ready? (boolean
                       (and on-main?
                            (not (false? (:releasable? pkg)))
                            (not (:dirty? pkg-info))
                            (not (:dirty? global-st))
                            manifest-aligned?
                            (empty? stale)
                            (:ready? cl-st)
                            readme-fresh?
                            (:ok? lint-res)
                            (:compatible? cd-st)))}
      manifest-ver (assoc :manifest-version manifest-ver)
      current-version (assoc :current-version current-version)
      (seq (:sibling-versions pkg-info)) (assoc :sibling-versions (:sibling-versions pkg-info))
      (seq stale) (assoc :stale-bindings stale)
      (not (:ready? cl-st)) (assoc :changelog cl-st)
      (not (:ok? lint-res)) (assoc :lint-violations (:violations lint-res))
      (or (seq (:breaking cd-st)) (seq (:additive cd-st))) (assoc :contract-diff cd-st))))

(defn write-state!
  "Persists deployment.edn for pkg after a successful remote deploy."
  [pkg state-map]
  (let [f (package-state-file pkg)]
    (io/make-parents f)
    (spit f (pr-str state-map))))

(defn build-package-result
  "Evaluates, jars, and locally installs pkg when needed without mutating
   deployment.edn. Returns full build metadata (including :pom and :next-state
   when built) so callers can persist state after remote deploy succeeds."
  ([pkg global-version snapshot?]
   (build-package-result pkg global-version snapshot? nil))
  ([pkg global-version snapshot? opts]
   (let [inspect-opts (assoc (or opts {}) :snapshot? snapshot?)
         {:keys [sdk-version version revision needs-deploy? dirty? hash deps-map sibling-versions]}
         (inspect-package pkg global-version inspect-opts)
         published-version (cond-> version
                             snapshot? (str "-SNAPSHOT"))
         next-state (when (and needs-deploy? (not dirty?))
                      (cond-> {:hash hash
                               :sdk-version sdk-version
                               :global-version global-version
                               :revision revision}
                        (seq sibling-versions) (assoc :sibling-versions sibling-versions)))]
     (if (or needs-deploy? snapshot?)
       (let [p (pom pkg published-version global-version deps-map inspect-opts)]
         (if dirty?
           (println "Building DIRTY package version:" published-version "(state will not be updated)")
           (println "Building" (:name pkg) "package version:" published-version))
         (util/jar p)
         (util/install-local p)
         (cond-> {:package (name (:name pkg))
                  :version version
                  :published-version published-version
                  :needs-deploy? needs-deploy?
                  :dirty? dirty?
                  :pom p}
           next-state (assoc :next-state next-state)))
       (do
         (println "Package" (:name pkg) "up to date:" published-version)
         {:package (name (:name pkg))
          :version version
          :published-version published-version
          :needs-deploy? needs-deploy?
          :dirty? dirty?})))))

(defn build-package
  ([pkg global-version snapshot?]
   (build-package pkg global-version snapshot? nil))
  ([pkg global-version snapshot? opts]
   (:published-version (build-package-result pkg global-version snapshot? opts))))
