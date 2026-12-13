(ns gcp.dev.pkg.sync
  (:require
   [babashka.fs :as fs]
   [clojure.edn :as edn]
   [clojure.java.io :as io]
   [clojure.pprint :as pprint]
   [clojure.string :as string]
   [clojure.tools.deps :as deps]
   [gcp.dev.pkg.diff :as diff]
   [gcp.dev.pkg.git :as git]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.maven :as mvn]
   [gcp.dev.pkg.package :as pkg]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.util :as u]
   [taoensso.telemere :as tel])
  (:import
   (java.io File)))

#!--------------------------------------------------------------------------------------
#! current runtime

(defn runtime-sdk-version
  "Returns the Maven SDK version currently loaded on the JVM classpath via pom.properties, or nil."
  ([pkg]
   (assert (map? pkg))
   (runtime-sdk-version (:googleapis/mvn-org pkg) (:googleapis/mvn-artifact pkg)))
  ([group artifact]
   (when (and group artifact)
     (let [path (format "META-INF/maven/%s/%s/pom.properties" group artifact)]
       (when-let [res (io/resource path)]
         (with-open [r (io/reader res)]
           (let [p (java.util.Properties.)]
             (.load p r)
             (.getProperty p "version"))))))))

(declare load-manifest)

(defn deps-sdk-version
  "Reads the Maven SDK version declared in the package's deps.edn, or nil."
  [pkg]
  (assert (map? pkg))
  (let [deps-file (io/file (:package-root pkg) "deps.edn")]
    (when (.exists deps-file)
      (let [deps-edn (edn/read-string (slurp deps-file))
            mvn-coord (symbol (:googleapis/mvn-org pkg) (:googleapis/mvn-artifact pkg))]
        (get-in deps-edn [:deps mvn-coord :mvn/version])))))

(defn runtime-status
  "Compares the JVM runtime SDK version against the expected version from manifest.edn (or deps.edn).
   Returns {:runtime-version ..., :expected-version ..., :status (:ok | :mismatch | :not-loaded | :no-manifest)}."
  [pkg]
  (assert (map? pkg))
  (let [manifest (load-manifest pkg)
        expected (or (:googleapis/mvn-release manifest) (deps-sdk-version pkg))
        runtime (runtime-sdk-version pkg)
        status (cond
                 (nil? expected) :no-manifest
                 (nil? runtime) :not-loaded
                 (= runtime expected) :ok
                 :else :mismatch)]
    {:runtime-version runtime
     :expected-version expected
     :status status}))

(defn assert-runtime-sdk!
  "Asserts that the running JVM has the expected SDK release loaded for pkg.
   Throws ex-info with actionable guidance on mismatch or missing dependency."
  [pkg]
  (assert (map? pkg))
  (let [{:keys [runtime-version expected-version status]} (runtime-status pkg)]
    (case status
      :mismatch
      (throw (ex-info (str "REPL runtime SDK mismatch for " (:name pkg)
                           ": JVM has " runtime-version " loaded, but manifest expects " expected-version
                           ". Restart the REPL to pick up updated deps.edn.")
                      {:package (:name pkg)
                       :runtime-version runtime-version
                       :expected-version expected-version
                       :status status}))

      :not-loaded
      (throw (ex-info (str "SDK dependency not loaded in REPL runtime for " (:name pkg)
                           " (expected " expected-version
                           "). Load it via ensure-dependency-loaded! / add-lib or include it in dev/deps.edn.")
                      {:package (:name pkg)
                       :expected-version expected-version
                       :status status}))

      true)))

(defn ensure-dependency-loaded!
  "Checks if a Maven dependency is loaded in the current runtime at the specified version.
   If not loaded at all, attempts to load it dynamically using add-lib.
   If already loaded at a different version, warns that a REPL restart is required."
  [group artifact version]
  (let [current-version (runtime-sdk-version group artifact)]
    (cond
      (= current-version version)
      true

      (some? current-version)
      (do
        (tel/log! :warn ["Runtime dependency mismatch for" (str group "/" artifact)
                         ": loaded=" current-version ", desired=" version
                         ". Startup classpath cannot be hot-upgraded; restart the REPL before certifying/analyzing."])
        false)

      :else
      (do
        (tel/log! :info ["Dependency" (str group "/" artifact) version "not on classpath; attempting dynamic add-lib..."])
        (try
          (let [lib-sym (symbol group artifact)]
            (if-let [add-lib (do (require 'clojure.repl.deps) (resolve 'clojure.repl.deps/add-lib))]
              (do (add-lib lib-sym {:mvn/version version}) true)
              (if-let [add-libs (do (require 'clojure.tools.deps.alpha.repl) (resolve 'clojure.tools.deps.alpha.repl/add-libs))]
                (do (add-libs {lib-sym {:mvn/version version}}) true)
                (do
                  (tel/log! :warn ["Neither clojure.repl.deps/add-lib nor add-libs found."])
                  false))))
          (catch Exception e
            (tel/log! :error ["Failed to dynamically load dependency:" (.getMessage e)])
            false))))))

#!---------------------------------------------------------------------------------------
#! maven

(defn- latest-stable-release-impl
  [pkg]
  (assert (map? pkg))
  (let [{:keys [googleapis/mvn-org googleapis/mvn-artifact]} pkg]
    (mvn/latest-stable-release mvn-org mvn-artifact)))

(def latest-stable-release (memoize latest-stable-release-impl))

#!----------------------------------------------------------------------------------------
#! manifest.edn & deployment.edn

(defn manifest-path
  "Returns the path to the manifest.edn file for a given package."
  [pkg]
  (assert (map? pkg))
  (io/file (:state-root pkg) "manifest.edn"))

(defn load-manifest
  "Loads the manifest.edn for a package, returning nil if it doesn't exist."
  [pkg]
  (assert (map? pkg))
  (let [f (manifest-path pkg)]
    (when (.exists f)
      (edn/read-string (slurp f)))))

(defn save-manifest
  "Saves the given manifest map to the package's manifest.edn file."
  [pkg-like manifest]
  (let [f (manifest-path pkg-like)]
    (io/make-parents f)
    (spit f (with-out-str (clojure.pprint/pprint manifest)))))

(defn load-deployment
  "Loads the deployment.edn for a package, returning nil if it doesn't exist."
  [pkg]
  (assert (map? pkg))
  (let [f (io/file (:state-root pkg) "deployment.edn")]
    (when (.exists f)
      (edn/read-string (slurp f)))))

#!----------------------------------------------------------------------------------------
#! deps.edn

(defn deps-dot-edn [pkg] (io/file (:package-root pkg) "deps.edn"))

(defn update-deps-dot-edn
  "Updates or creates deps.edn with the tracked SDK version."
  [pkg manifest]
  (assert (map? pkg))
  (let [deps-file (deps-dot-edn pkg)
        mvn-coord (symbol (:googleapis/mvn-org manifest)
                          (:googleapis/mvn-artifact manifest))
        version   (:googleapis/mvn-release manifest)]
    (if (.exists deps-file)
      (let [deps-edn (clojure.edn/read-string (slurp deps-file))
            updated (assoc-in deps-edn [:deps mvn-coord :mvn/version] version)]
        (spit deps-file (with-out-str
                          (binding [*print-namespace-maps* false]
                            (pprint/pprint updated)))))
      ;; Create new deps.edn using the standard 3-root package layout
      (let [new-deps {:paths ["src/bindings" "src/custom" "src/main"]
                      :deps {mvn-coord {:mvn/version version}
                             'gcp/global {:local/root "../global"}}}]
        (io/make-parents deps-file)
        (spit deps-file (with-out-str
                          (binding [*print-namespace-maps* false]
                            (pprint/pprint new-deps))))))))

(defn update-package-deps
  "Updates the deps.edn for a specific package with the latest upstream version."
  [pkg]
  (assert (map? pkg))
  (let [version (latest-stable-release pkg)
        manifest-data {:googleapis/mvn-org      (:googleapis/mvn-org pkg)
                       :googleapis/mvn-artifact (:googleapis/mvn-artifact pkg)
                       :googleapis/mvn-release  version}
        mvn-group (:googleapis/mvn-org pkg)
        mvn-artifact (:googleapis/mvn-artifact pkg)]
    (tel/log! :info ["Updating" (:name pkg) "deps to" version])
    (update-deps-dot-edn pkg manifest-data)
    (ensure-dependency-loaded! mvn-group mvn-artifact version)))

#!----------------------------------------------------------------------------------------

(defn sync-coordinates
  "Updates the manifest with the latest upstream coordinates.
   Returns the updated manifest map (unsaved)."
  [pkg]
  (let [manifest (or (load-manifest pkg) {})
        mvn-org      (:googleapis/mvn-org pkg)
        mvn-artifact (:googleapis/mvn-artifact pkg)
        latest-ver   (or (:pinned-version pkg)
                         (mvn/latest-stable-release mvn-org mvn-artifact))
        current-ver  (:googleapis/mvn-release manifest)]
    (if (= latest-ver current-ver)
      (do
        (tel/log! :info ["Package" (:name pkg) "is up to date (" current-ver ")"])
        manifest)
      (let [repo-path (layout/package-repo pkg)
            _ (tel/log! :info ["Syncing" (:name pkg) "to" latest-ver "in" repo-path])
            ;; Always fetch latest tags to ensure we have up-to-date info
            _ (git/fetch-all repo-path)
            _ (tel/log! :info ["Finished fetching" repo-path])
            tag-pattern (:googleapis/tag-pattern pkg)
            git-tag (or (:pinned-tag pkg)
                        (git/find-tag-for-artifact pkg repo-path mvn-artifact latest-ver tag-pattern))
            _ (when-not git-tag
                (throw (ex-info "Could not find git tag for release" {:package (:name pkg) :version latest-ver :artifact mvn-artifact :pattern tag-pattern})))
            git-sha (git/rev-parse repo-path git-tag)]
        (tel/log! :info ["Found tag:" git-tag "SHA:" git-sha])
        (merge manifest
               {:googleapis/mvn-org      mvn-org
                :googleapis/mvn-artifact mvn-artifact
                :googleapis/mvn-release  latest-ver
                :googleapis/repo         (:googleapis/git-repo pkg)
                :googleapis/git-repo     (:googleapis/git-repo pkg)
                :googleapis/git-tag      git-tag
                :googleapis/git-sha      git-sha
                ;; Bump our release version? Strategy: <mvn-ver>-0 for now
                :gcp/release             (str latest-ver "-0")})))))

#!----------------------------------------------------------------------------------------
#! git

(defn worktree-status ;; => return path, rev, tag
  [pkg]
  (let [w (layout/package-worktree pkg)
        expected-git-dir (.getCanonicalFile (io/file (layout/package-repo pkg) ".git"))]
    (if (.exists w)
      (try
        (let [actual-common (git/git-common-dir w)
              repo-mismatch? (boolean (and actual-common (not= actual-common expected-git-dir)))]
          (cond-> {:exists? true
                   :path w
                   :sha (git/rev-parse w "HEAD")}
            repo-mismatch? (assoc :repo-mismatch? true
                                  :actual-repo (.getName (.getParentFile actual-common))
                                  :expected-repo (:googleapis/git-repo pkg))))
        (catch Exception e
          {:exists? true
           :path w
           :error (.getMessage e)}))
      {:exists? false
       :path w})))

(defn assert-worktree-ready!
  "Asserts that pkg's source worktree exists, belongs to the expected git repository,
   and has a valid HEAD. Throws ex-info with actionable guidance otherwise."
  [pkg]
  (assert (map? pkg))
  (let [{:keys [exists? path repo-mismatch? actual-repo expected-repo error]} (worktree-status pkg)]
    (cond
      (not exists?)
      (throw (ex-info (str "Worktree not found for " (:name pkg) " at " path ". Run (sync!) first.")
                      {:package (:name pkg) :worktree path}))

      error
      (throw (ex-info (str "Worktree error for " (:name pkg) ": " error ". Run (sync!) first.")
                      {:package (:name pkg) :worktree path :error error}))

      repo-mismatch?
      (throw (ex-info (str "Worktree repository mismatch for " (:name pkg)
                           ": worktree is from " actual-repo ", expected " expected-repo
                           ". Run (sync!) to recreate the worktree.")
                      {:package (:name pkg)
                       :worktree path
                       :actual-repo actual-repo
                       :expected-repo expected-repo}))

      :else true)))

(defn remove-worktree
  [pkg]
  (let [repo-path (layout/package-repo pkg)
        worktree-path (layout/package-worktree pkg)]
    (tel/log! :info ["Removing worktree" (.getPath worktree-path)])
    (git/remove-worktree repo-path worktree-path)
    (git/prune-worktrees repo-path)))

(defn create-worktree
  [pkg rev]
  (assert (map? pkg))
  (let [repo-path (layout/package-repo pkg)
        w (layout/package-worktree pkg)
        status (worktree-status pkg)
        target-sha (git/rev-parse repo-path rev)
        expected-git-dir (.getCanonicalFile (io/file repo-path ".git"))]
    (if (:exists? status)
      (let [actual-git-dir (git/git-common-dir w)
            same-repo? (and actual-git-dir (= actual-git-dir expected-git-dir))]
        (cond
          (and same-repo? (= (:sha status) target-sha))
          (tel/log! :info ["Worktree already at" rev "(" target-sha ")"])

          (and same-repo? (not (:error status)))
          (do
            (tel/log! :info ["Updating worktree in-place at" w "from" (:sha status) "to" rev "(" target-sha ")"])
            (try
              (git/checkout-detach w target-sha)
              (catch Exception e
                (tel/log! :warn ["In-place checkout failed, recreating worktree:" (.getMessage e)])
                (remove-worktree pkg)
                (git/create-worktree repo-path rev w))))

          :else
          (do
            (tel/log! :warn ["Worktree belongs to different repo or is broken. Recreating at" w "for" rev])
            (try
              (remove-worktree pkg)
              (catch Exception _
                (fs/delete-tree w)
                (git/prune-worktrees repo-path)))
            (git/create-worktree repo-path rev w))))
      (do
        (tel/log! :info ["Creating worktree at" w "for" rev])
        (git/prune-worktrees repo-path)
        (git/create-worktree repo-path rev w)))))

(defn- remove-stale-cross-repo-admin!
  "Removes a stale .git/worktrees/<entry> admin directory inside old-repo-dir whose gitdir
   file points to target-worktree-path, then prunes old-repo-dir."
  [old-repo-dir target-worktree-path]
  (let [wt-admin-root (io/file old-repo-dir ".git" "worktrees")
        expected-gitdir (.getCanonicalFile (io/file target-worktree-path ".git"))]
    (when (.isDirectory wt-admin-root)
      (doseq [entry (.listFiles wt-admin-root)
              :when (.isDirectory entry)]
        (let [gitdir-file (io/file entry "gitdir")]
          (when (.exists gitdir-file)
            (let [recorded (.getCanonicalFile (io/file (string/trim (slurp gitdir-file))))]
              (when (= recorded expected-gitdir)
                (fs/delete-tree entry)))))))
    (git/prune-worktrees old-repo-dir)))

(defn gc-worktrees
  "Audits and cleans up prunable worktree entries, stale cross-repo registrations (e.g. after
   migrating a package to a monorepo), and reports any unregistered directories under __WORKTREE__."
  [& {:keys [clean-stale-cross-repo?] :or {clean-stale-cross-repo? true}}]
  (let [repos (->> (.listFiles (io/file layout/googleapis-root))
                   (filter #(and (.isDirectory %) (.exists (io/file % ".git")))))
        pruned (atom {})
        cross-repo-stale (atom [])
        registered-wt-names (into #{} (map (comp name :name) (vals (reg/packages))))]
    (doseq [repo-dir repos]
      (let [repo-name (.getName repo-dir)
            repo-canon (.getCanonicalFile repo-dir)
            repo-git-canon (.getCanonicalFile (io/file repo-dir ".git"))
            wts (git/worktree-list repo-dir)
            prunable-paths (->> wts (filter :prunable?) (mapv :path))]
        (when (seq prunable-paths)
          (git/prune-worktrees repo-dir)
          (swap! pruned assoc repo-name prunable-paths))
        (doseq [{:keys [path prunable?]} wts
                :when (and (not prunable?)
                           path
                           (not= (.getCanonicalFile (io/file path)) repo-canon)
                           (.exists (io/file path)))]
          (let [actual-common (git/git-common-dir path)]
            (when (and actual-common (not= actual-common repo-git-canon))
              (let [info {:registered-in repo-name
                          :worktree-path path
                          :actual-repo (.getName (.getParentFile actual-common))
                          :cleaned? (boolean clean-stale-cross-repo?)}]
                (when clean-stale-cross-repo?
                  (remove-stale-cross-repo-admin! repo-dir path))
                (swap! cross-repo-stale conj info)))))))
    (let [wt-root (io/file layout/worktrees-root)
          unregistered (if (.isDirectory wt-root)
                         (->> (.listFiles wt-root)
                              (filter #(.isDirectory %))
                              (map #(.getName %))
                              (remove registered-wt-names)
                              sort
                              vec)
                         [])]
      {:pruned @pruned
       :cross-repo-stale @cross-repo-stale
       :unregistered-worktrees unregistered})))

#!-------------------------------------------------------------------

(defn status [pkg]
  (let [manifest (load-manifest pkg)
        w-status (worktree-status pkg)
        r-status (runtime-status pkg)
        latest (try (latest-stable-release pkg) (catch Exception _ nil))]
    {:name (:name pkg)
     :release (:googleapis/mvn-release manifest)
     :latest-release latest
     :manifest manifest
     :runtime r-status
     :worktree w-status}))

(defn fetch-all-upstream
  "Fetches all upstream commits and tags for a package without updating coordinates."
  [pkg]
  (let [repo-path (layout/package-repo pkg)]
    (tel/log! :info ["Starting upstream fetch for package" (:name pkg) "in repo" repo-path])
    (let [start-time (System/currentTimeMillis)]
      (git/fetch-all repo-path)
      (tel/log! :info ["Completed upstream fetch for package" (:name pkg) "in" (- (System/currentTimeMillis) start-time) "ms"]))))

(defn needs-sync?
  "Returns true if the package needs to be synced (i.e., latest release differs from current)."
  [pkg]
  (let [{:keys [release latest-release]} (status pkg)]
    (not= release latest-release)))

#!----------------------------------------------------------------------------------------
#! SDK-scoped delta, summary, needs-interpretation?, patch

(defn- join-repo-path
  [prefix rel]
  (let [trimmed (string/replace rel #"^/" "")]
    (if (string/blank? prefix)
      trimmed
      (str prefix "/" trimmed))))

(defn pkg->source-pathspecs
  "Builds git pathspecs scoped to the package's actual Java/proto source directories,
   excluding test trees, Version.java, and package :exclude entries."
  [pkg]
  (let [prefix (:googleapis/git-repo-root pkg)
        includes (if (seq (:include pkg))
                   (mapv #(join-repo-path prefix %) (:include pkg))
                   (if (string/blank? prefix) [] [prefix]))
        excludes (mapcat (fn [ex]
                           (if (string/starts-with? ex "/")
                             [(str ":(exclude)" (join-repo-path prefix ex))]
                             [(str ":(exclude,glob)**/" ex "/**")
                              (str ":(exclude,glob)**/" ex)]))
                         (:exclude pkg))]
    (vec (concat includes
                 excludes
                 [":(exclude,glob)**/Version.java"
                  ":(exclude,glob)**/src/test/**"]))))

(defn- preferred-manifest-rev
  [pkg repo-path manifest]
  (let [tag (:googleapis/git-tag manifest)
        sha (:googleapis/git-sha manifest)
        ver (:googleapis/mvn-release manifest)]
    (cond
      (and tag (git/rev-exists? repo-path tag)) tag
      (and sha (git/rev-exists? repo-path sha)) sha
      ver (git/resolve-rev pkg repo-path ver)
      :else nil)))

(defn- infer-release-label
  [pkg repo-path rev-or-ver resolved-rev]
  (cond
    (and rev-or-ver (not= rev-or-ver resolved-rev))
    rev-or-ver

    (and (git/monorepo? pkg) resolved-rev)
    (or (git/version-in-versions-txt repo-path
                                     resolved-rev
                                     (:googleapis/mvn-artifact pkg)
                                     (:googleapis/git-repo-root pkg))
        resolved-rev)

    (and resolved-rev (string/starts-with? resolved-rev "v"))
    (subs resolved-rev 1)

    :else resolved-rev))

(defn delta
  "Returns a map containing commits and raw file changes between two revisions for a given package,
   scoped to the package's source pathspecs.
   - 1 arg: compares manifest->latest if unsynced, or deployed->manifest if synced but not yet released,
     or returns an empty :up-to-date delta.
   - 2 args: compares current manifest release to new-rev (accepts SDK version or git ref).
   - 3 args: compares old-rev to new-rev (accepts SDK versions or git refs).
   Does not perform network operations (like git fetch) - ensure the local repo is up-to-date."
  ([pkg]
   (let [manifest (load-manifest pkg)
         deployment (load-deployment pkg)
         repo-path (layout/package-repo pkg)
         latest-ver (try (latest-stable-release pkg) (catch Exception _ nil))
         manifest-ver (:googleapis/mvn-release manifest)
         deployed-ver (:sdk-version deployment)]
     (cond
       (nil? manifest)
       {:error "No manifest.edn found for package"
        :package (:name pkg)}

       (and latest-ver (not= manifest-ver latest-ver))
       (let [old-rev (preferred-manifest-rev pkg repo-path manifest)
             new-rev (or (:pinned-tag pkg)
                         (git/find-tag-for-artifact pkg
                                                    repo-path
                                                    (:googleapis/mvn-artifact pkg)
                                                    latest-ver
                                                    (:googleapis/tag-pattern pkg)))]
         (if (and old-rev new-rev)
           (assoc (delta pkg old-rev new-rev)
                  :basis :manifest->latest
                  :from-release manifest-ver
                  :to-release latest-ver)
           {:error "Could not determine current or latest tag for comparison"
            :basis :manifest->latest
            :from-release manifest-ver
            :to-release latest-ver
            :old-rev old-rev
            :new-rev new-rev
            :hint "Run (fetch-all-upstream ...) first if tags are missing locally."}))

       (and deployed-ver manifest-ver (not= deployed-ver manifest-ver))
       (let [old-rev (git/resolve-rev pkg repo-path deployed-ver)
             new-rev (preferred-manifest-rev pkg repo-path manifest)]
         (if (and old-rev new-rev)
           (assoc (delta pkg old-rev new-rev)
                  :basis :deployed->manifest
                  :from-release deployed-ver
                  :to-release manifest-ver)
           {:error "Could not resolve deployed or manifest revision for comparison"
            :basis :deployed->manifest
            :from-release deployed-ver
            :to-release manifest-ver
            :old-rev old-rev
            :new-rev new-rev
            :hint "Run (fetch-all-upstream ...) first if tags are missing locally."}))

       :else
       (let [cur-rev (preferred-manifest-rev pkg repo-path manifest)]
         {:package (:name pkg)
          :basis :up-to-date
          :from-release manifest-ver
          :to-release manifest-ver
          :old-rev cur-rev
          :new-rev cur-rev
          :commits []
          :files {:added [] :modified [] :deleted [] :renamed [] :copied []}}))))
  ([pkg new-rev]
   (let [manifest (load-manifest pkg)
         repo-path (layout/package-repo pkg)
         current (preferred-manifest-rev pkg repo-path manifest)
         resolved-new (git/resolve-rev pkg repo-path new-rev)]
     (if (and current resolved-new)
       (assoc (delta pkg current resolved-new)
              :from-release (:googleapis/mvn-release manifest)
              :to-release (infer-release-label pkg repo-path new-rev resolved-new))
       {:error "Could not determine current or target tag for comparison"
        :current current
        :new-rev new-rev
        :resolved-new resolved-new
        :hint "Run (fetch-all-upstream ...) first if tags are missing locally."})))
  ([pkg old-rev new-rev]
   (let [repo-path (layout/package-repo pkg)
         resolved-old (git/resolve-rev pkg repo-path old-rev)
         resolved-new (git/resolve-rev pkg repo-path new-rev)]
     (if (and resolved-old resolved-new)
       (let [pathspecs (pkg->source-pathspecs pkg)
             commits (git/commits-between repo-path resolved-old resolved-new pathspecs)
             files (git/diff-files repo-path resolved-old resolved-new pathspecs)]
         {:package (:name pkg)
          :from-release (infer-release-label pkg repo-path old-rev resolved-old)
          :to-release (infer-release-label pkg repo-path new-rev resolved-new)
          :old-rev resolved-old
          :new-rev resolved-new
          :commits commits
          :files files})
       {:error "Could not resolve old or new revision for comparison"
        :old-rev old-rev
        :new-rev new-rev
        :resolved-old resolved-old
        :resolved-new resolved-new
        :hint "Run (fetch-all-upstream ...) first if tags are missing locally."}))))

(def superficial-patterns
  [#"(?i)pom\.xml$"
   #"(?i)readme\.md$"
   #"(?i)changelog\.md$"
   #"(?i)build\.gradle.*"
   #"(?i)\.gitignore$"
   #"(?i)\.yml$"
   #"(?i)\.yaml$"
   #"(?i)\.json$"
   #"(?i)\.properties$"
   #"(?i)\.cfg$"
   #"(?i)versions\.txt$"
   #"(?i)\.github/.*"
   #"(?i)\.kokoro/.*"
   #"(?i)(?:^|/)Version\.java$"
   #"(?i)(?:^|/)package-info\.java$"])

(defn superficial-file?
  "Returns true if the file path represents a superficial file or matches package-specific exclude patterns."
  ([path] (superficial-file? nil path))
  ([pkg path]
   (let [patterns (if pkg
                    (let [excludes (:exclude pkg [])]
                      (into superficial-patterns
                            (map (fn [ex]
                                   (if (string? ex)
                                     ;; Convert string exclude to case-insensitive regex, removing leading slash
                                     (re-pattern (str "(?i)" (string/replace ex #"^/" "")))
                                     ex))
                                 excludes)))
                    superficial-patterns)]
     (boolean (some #(re-find % path) patterns)))))

(defn- filter-superficial
  [pkg delta-map]
  (if (:error delta-map)
    delta-map
    (let [filtered-files (into {}
                               (map (fn [[k v]]
                                      [k (vec (remove #(superficial-file? pkg %) v))]))
                               (:files delta-map))]
      (assoc delta-map :files filtered-files))))

(defn- meaningful-files-map
  [files-map changes]
  (let [mod-paths (into #{}
                        (map :path)
                        (concat (:api-changed changes) (:impl-only changes)))
        other-set (set (:other-files changes))]
    {:added    (vec (:added files-map))
     :modified (vec (filter #(or (contains? mod-paths %) (contains? other-set %))
                            (:modified files-map)))
     :deleted  (vec (:deleted files-map))
     :renamed  (vec (filter (fn [entry]
                              (let [np (last (string/split entry #"\t"))]
                                (or (contains? mod-paths np) (contains? other-set np))))
                            (:renamed files-map)))
     :copied   (vec (filter (fn [entry]
                              (let [np (last (string/split entry #"\t"))]
                                (or (contains? mod-paths np) (contains? other-set np))))
                            (:copied files-map)))}))

(defn- enrich-delta-summary
  [pkg delta-map]
  (if (:error delta-map)
    delta-map
    (let [filtered (filter-superficial pkg delta-map)
          repo-path (layout/package-repo pkg)
          {:keys [old-rev new-rev commits files]} filtered
          commits-summary (diff/summarize-commits commits)
          changes (if (some seq (vals files))
                    (diff/analyze-java-changes pkg repo-path old-rev new-rev files)
                    {:added []
                     :deleted []
                     :api-changed []
                     :impl-only []
                     :docs-or-format-only-count 0
                     :other-files []})
          triage (diff/triage commits-summary changes)
          meaningful-files (meaningful-files-map files changes)]
      (assoc filtered
             :commits commits-summary
             :changes changes
             :triage triage
             :files meaningful-files))))

(defn summary
  "Returns a high-level summary of changes by computing the SDK-scoped delta,
   filtering superficial files, classifying commits, and analyzing Java AST diffs."
  ([pkg] (enrich-delta-summary pkg (delta pkg)))
  ([pkg new-rev] (enrich-delta-summary pkg (delta pkg new-rev)))
  ([pkg old-rev new-rev] (enrich-delta-summary pkg (delta pkg old-rev new-rev))))

(defn update-tier
  "Returns :superficial, :regenerate, or :interpret for the given summary or delta map."
  [pkg summary-or-delta]
  (cond
    (:error summary-or-delta) nil
    (contains? summary-or-delta :triage) (get-in summary-or-delta [:triage :tier])
    :else (get-in (enrich-delta-summary pkg summary-or-delta) [:triage :tier])))

(defn needs-interpretation?
  "Returns true if the summary or delta indicates semantic changes requiring human/LLM interpretation."
  [pkg summary-or-delta]
  (= :interpret (update-tier pkg summary-or-delta)))

(defn- fqcn-matches?
  [target-set fqcn path]
  (let [fqcn-str (when fqcn (str fqcn))
        path-str (str path)]
    (some (fn [t]
            (let [ts (str t)]
              (or (= fqcn-str ts)
                  (and fqcn-str (string/ends-with? fqcn-str (str "." ts)))
                  (string/ends-with? path-str (str "/" ts ".java")))))
          target-set)))

(defn- role-allowed?
  [entry roles include-internal? include-exempt?]
  (let [role (:role entry)]
    (if (seq roles)
      (contains? (set roles) role)
      (and (or include-internal? (not= :internal role))
           (or include-exempt? (not= :exempt role))))))

(defn- collect-patch-paths
  [pkg summary-or-delta opts]
  (let [{:keys [fqcns roles include-internal? include-exempt? include-impl-only?]} opts
        target-set (when (seq fqcns)
                     (set (if (or (string? fqcns) (symbol? fqcns)) [fqcns] fqcns)))]
    (if-let [changes (:changes summary-or-delta)]
      (let [keep-entry? (fn [entry]
                          (and (role-allowed? entry roles include-internal? include-exempt?)
                               (or (nil? target-set)
                                   (fqcn-matches? target-set (:fqcn entry) (:path entry)))))
            impl-entries (filter (fn [entry]
                                   (and (keep-entry? entry)
                                        (or include-impl-only?
                                            (= :custom (:role entry))
                                            (some? target-set))))
                                 (:impl-only changes))
            main-entries (filter keep-entry?
                                 (concat (:added changes)
                                         (:deleted changes)
                                         (:api-changed changes)))
            other-entries (if (or target-set roles) [] (:other-files changes))]
        (->> (concat (map :path main-entries)
                     (map :path impl-entries)
                     other-entries)
             (remove nil?)
             distinct
             vec))
      (->> (mapcat val (:files summary-or-delta))
           (map #(last (string/split % #"\t")))
           (remove #(superficial-file? pkg %))
           (filter #(or (nil? target-set) (fqcn-matches? target-set nil %)))
           distinct
           vec))))

(defn patch
  "Returns the unified diff patch for meaningful non-superficial files in the summary or delta map.
   Defaults to excluding :internal, :exempt, and non-custom :impl-only files.
   Optional opts: :fqcns, :roles, :include-internal?, :include-exempt?, :include-impl-only?."
  ([pkg summary-or-delta]
   (patch pkg summary-or-delta nil))
  ([pkg summary-or-delta opts]
   (if (:error summary-or-delta)
     ""
     (let [important-files (collect-patch-paths pkg summary-or-delta opts)
           repo-path (layout/package-repo pkg)
           {:keys [old-rev new-rev]} summary-or-delta]
       (if (or (empty? important-files) (nil? old-rev) (nil? new-rev))
         ""
         (git/diff-patch repo-path old-rev new-rev important-files))))))

#!----------------------------------------------------------------------------------------
#! Handoff, status-all, releases

(defn resolve-custom-file
  "Resolves the local Clojure file path for a custom-mapped FQCN, or nil if not found."
  [pkg fqcn]
  (when-let [ns-sym (get (:custom-namespace-mappings pkg) (symbol (str fqcn)))]
    (let [rel-path (str (-> (name ns-sym)
                            (string/replace "." "/")
                            (string/replace "-" "_"))
                        ".clj")
          res-file (some-> (io/resource rel-path) io/as-file)
          custom-file (io/file (:package-root pkg) "src" "custom" rel-path)
          main-file (io/file (:package-root pkg) "src" "main" rel-path)]
      (some #(when (and % (.exists ^File %)) (.getAbsolutePath ^File %))
            [res-file custom-file main-file]))))

(defn- package-main-files
  [pkg]
  (let [main-dir (io/file (:package-root pkg) "src" "main")]
    (if (.isDirectory main-dir)
      (->> (file-seq main-dir)
           (filter #(and (.isFile ^File %) (string/ends-with? (.getName ^File %) ".clj")))
           (map #(.getAbsolutePath ^File %))
           sort
           vec)
      [])))

(defn- support-package-statuses
  [pkg]
  (mapv (fn [sp-key]
          (let [sp (get (reg/packages) sp-key)
                st (status sp)]
            (cond-> {:package (:name sp)
                     :needs-sync? (not= (:release st) (:latest-release st))
                     :runtime (:runtime st)}
              (:release st) (assoc :release (:release st))
              (:latest-release st) (assoc :latest-release (:latest-release st)))))
        (:support-packages pkg)))

(defn handoff
  "Builds a structured handoff report mapping upstream SDK changes onto local Clojure files,
   3-tier classification (:superficial | :regenerate | :interpret), and concrete next steps."
  ([pkg]
   (handoff pkg (summary pkg)))
  ([pkg summary-map]
   (let [r-status (runtime-status pkg)
         w-status (worktree-status pkg)]
     (if (:error summary-map)
       (cond-> {:package (:name pkg)
                :error (:error summary-map)
                :runtime r-status
                :worktree w-status}
         (:hint summary-map) (assoc :hint (:hint summary-map)))
       (let [{:keys [basis from-release to-release old-rev new-rev commits changes triage]} summary-map
             tier (:tier triage)
             main-files (package-main-files pkg)
             custom-files (->> (concat (map #(assoc % :change-kind :added) (:added changes))
                                       (map #(assoc % :change-kind :deleted) (:deleted changes))
                                       (map #(assoc % :change-kind :api-changed) (:api-changed changes))
                                       (map #(assoc % :change-kind :impl-only) (:impl-only changes)))
                               (filter #(= :custom (:role %)))
                               (mapv (fn [{:keys [fqcn path change-kind diff]}]
                                       (let [ns-sym (get (:custom-namespace-mappings pkg) (symbol (str fqcn)))
                                             file-path (resolve-custom-file pkg fqcn)]
                                         (cond-> {:fqcn fqcn
                                                  :java-path path
                                                  :change-kind change-kind}
                                           ns-sym (assoc :ns ns-sym)
                                           file-path (assoc :file file-path)
                                           diff (assoc :diff diff))))))
             api-roots (->> (:api-changed changes)
                            (filter :api-root?)
                            (mapv (fn [{:keys [fqcn path diff]}]
                                    (cond-> {:fqcn fqcn
                                             :java-path path
                                             :diff diff}
                                      (seq main-files) (assoc :main-files main-files)))))
             new-classes (filterv #(not (contains? #{:exempt :internal} (:role %))) (:added changes))
             deleted-classes (filterv #(not (contains? #{:exempt :internal} (:role %))) (:deleted changes))
             support-pkgs (support-package-statuses pkg)
             actions (cond-> {}
                       (seq (:regenerate-targets triage))
                       (assoc :regenerate-fqcns (:regenerate-targets triage))

                       (seq custom-files)
                       (assoc :custom-files custom-files)

                       (seq api-roots)
                       (assoc :api-roots api-roots)

                       (seq new-classes)
                       (assoc :new-classes new-classes)

                       (seq deleted-classes)
                       (assoc :deleted-classes deleted-classes)

                       (seq (:other-files changes))
                       (assoc :other-files (:other-files changes))

                       (seq support-pkgs)
                       (assoc :support-packages support-pkgs))
             next-steps (cond-> []
                          (= :manifest->latest basis)
                          (conj (str "Run (sync!) to advance manifest.edn, deps.edn, and worktree from "
                                     from-release " to " to-release "."))

                          (= :mismatch (:status r-status))
                          (conj (str "Restart REPL to load " (:expected-version r-status)
                                     " (JVM currently has " (:runtime-version r-status) " loaded)."))

                          (= :not-loaded (:status r-status))
                          (conj (str "Load " (:expected-version r-status)
                                     " in the REPL (ensure-dependency-loaded! or add to dev/deps.edn)."))

                          (= tier :superficial)
                          (conj "Tier :superficial — no binding regeneration or interpretation needed; run (verify!) if deploying.")

                          (= tier :regenerate)
                          (conj (str "Tier :regenerate — run (regenerate!) to recompile and fuzz-certify: "
                                     (string/join ", " (:regenerate-targets triage)) "."))

                          (= tier :interpret)
                          (conj "Tier :interpret — review handoff actions before regenerating:")

                          (and (= tier :interpret) (seq new-classes))
                          (conj (str "  • Classify new public classes (add to :certify-roots, :custom-namespace-mappings, or :exempt-types): "
                                     (string/join ", " (keep :fqcn new-classes))))

                          (and (= tier :interpret) (seq api-roots))
                          (conj (str "  • Review changed API roots and handwritten wrappers: "
                                     (string/join ", " (keep :fqcn api-roots))))

                          (and (= tier :interpret) (seq custom-files))
                          (conj (str "  • Review/update handwritten custom bindings: "
                                     (string/join ", " (distinct (keep :file custom-files)))))

                          (= tier :interpret)
                          (conj "  • Once custom/root updates are complete, run (regenerate! :force? true) and (verify!)."))]
         (cond-> {:package (:name pkg)
                  :tier tier
                  :from-release from-release
                  :to-release to-release
                  :old-rev old-rev
                  :new-rev new-rev
                  :runtime r-status
                  :worktree w-status
                  :triage triage
                  :commits commits
                  :docs-or-format-only-count (:docs-or-format-only-count changes)
                  :actions actions
                  :next-steps next-steps}
           basis (assoc :basis basis)))))))

(defn status-all
  "Returns a sorted map of synchronization, deployment, and runtime status across all registered packages."
  []
  (into (sorted-map)
        (for [[pkg-key pkg] (reg/packages)
              :let [manifest (load-manifest pkg)
                    deployment (load-deployment pkg)
                    r-status (runtime-status pkg)
                    latest (try (latest-stable-release pkg) (catch Exception _ nil))
                    rel (:googleapis/mvn-release manifest)
                    deployed (:sdk-version deployment)
                    needs-sync? (boolean (and latest (not= rel latest)))
                    unreleased? (boolean (and deployed rel (not= deployed rel)))]]
          [pkg-key (cond-> {:needs-sync? needs-sync?
                            :unreleased? unreleased?
                            :runtime-status (:status r-status)}
                     rel (assoc :release rel)
                     deployed (assoc :deployed deployed)
                     latest (assoc :latest-release latest))])))

(defn releases
  "Lists upstream SDK releases and resolved git tags/revisions for pkg,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([pkg]
   (git/list-releases pkg (layout/package-repo pkg)))
  ([pkg from-ver to-ver]
   (git/list-releases pkg (layout/package-repo pkg) from-ver to-ver)))

(defn sync-to-release
  [pkg]
  (tel/log! :info ["Starting sync for package:" (:name pkg)])
  (let [manifest (sync-coordinates pkg)
        _ (save-manifest pkg manifest)
        _ (update-deps-dot-edn pkg manifest)
        tag (:googleapis/git-tag manifest)]
    (if tag
      (create-worktree pkg tag)
      (tel/log! :warn ["No tag found for" (:name pkg) "skipping worktree creation."]))
    (when-let [ver (:googleapis/mvn-release manifest)]
      (ensure-dependency-loaded! (:googleapis/mvn-org manifest)
                                 (:googleapis/mvn-artifact manifest)
                                 ver))
    (tel/log! :info ["Sync complete for" (:name pkg)])))
