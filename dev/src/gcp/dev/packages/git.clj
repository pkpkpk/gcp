(ns gcp.dev.packages.git
  (:require
   [clojure.java.io :as io]
   [clojure.string :as string])
  (:import
   (java.io File InputStream StringWriter)
   (java.lang ProcessBuilder ProcessBuilder$Redirect)))

(defn- capture
  "Reads from input-stream until EOF and returns a String (or nil if 0 length)."
  [^InputStream input-stream]
  (let [writer (StringWriter.)]
    (io/copy input-stream writer)
    (let [s (string/trim (.toString writer))]
      (when-not (zero? (.length s))
        s))))

(defmacro background
  [& body]
  `(let [result# (promise)]
     (doto (Thread. (fn [] (deliver result# (do ~@body))))
       (.setDaemon true)
       (.start))
     result#))

(defonce *git-cache (atom {}))

(defn clear-cache!
  "Clears cached git lookup results."
  []
  (reset! *git-cache {}))

(defn- cached-git
  [cache-key f]
  (let [sentinel ::miss
        cached (get @*git-cache cache-key sentinel)]
    (if (not= cached sentinel)
      cached
      (let [res (f)]
        (swap! *git-cache assoc cache-key res)
        res))))

(defn- exec-git
  [dir redirect-err args]
  (let [command-args (cons "git" args)
        proc-builder (doto (ProcessBuilder. ^java.util.List command-args)
                       (.directory (io/file dir))
                       (.redirectError redirect-err))
        proc (.start proc-builder)
        out (background (capture (.getInputStream proc)))
        exit (.waitFor proc)]
    (if (zero? exit)
      @out
      (throw (ex-info (str "Git command failed: " (string/join " " command-args))
                      {:dir dir :args args :exit exit})))))

(defn run-git
  [dir & args]
  (exec-git dir ProcessBuilder$Redirect/INHERIT args))

(defn run-git-quiet
  "Executes a git command with stderr discarded, suitable for probing refs and files."
  [dir & args]
  (exec-git dir ProcessBuilder$Redirect/DISCARD args))

(defn current-branch
  "Returns the name of the current git branch."
  [repo-path]
  (try
    (run-git repo-path "branch" "--show-current")
    (catch Exception _ nil)))

(defn dirty?
  "Returns true if the git repository at repo-path has uncommitted changes
   OR if the current branch is not 'main'.
   Optionally scopes the uncommitted changes check to a specific path within the repo."
  ([repo-path]
   (dirty? repo-path nil))
  ([repo-path path]
   (if (not= "main" (current-branch repo-path))
     true
     (let [args (cond-> ["status" "--porcelain"]
                  path (conj "--" path))
           out (apply run-git repo-path args)]
       (not (string/blank? out))))))

(defn fetch
  "Fetches updates from the remote."
  [repo-path]
  (let [res (run-git repo-path "fetch" "--all" "--tags" "--prune")]
    (clear-cache!)
    res))

(defn pull
  "Pulls updates from the remote."
  [repo-path]
  (let [res (run-git repo-path "pull")]
    (clear-cache!)
    res))

(defn tags
  "Returns a sorted list of tags."
  [repo-path]
  (let [out (run-git repo-path "tag" "--sort=v:refname")]
    (if (string/blank? out)
      []
      (string/split-lines out))))

(defn current-tag
  "Returns the current tag if the HEAD is exactly on a tag, otherwise nil."
  [repo-path]
  (try
    (run-git repo-path "describe" "--tags" "--exact-match" "HEAD")
    (catch Exception _ nil)))

(defn checkout
  "Checks out the specified tag or revision."
  [repo-path rev]
  (run-git repo-path "checkout" rev))

(defn checkout-detach
  "Detaches HEAD to the specified tag or revision in-place."
  [worktree-path rev]
  (run-git worktree-path "checkout" "--detach" rev))

(defn git-common-dir
  "Returns the canonical File pointing to the shared .git directory for dir, or nil."
  [dir]
  (try
    (when-let [out (run-git-quiet dir "rev-parse" "--git-common-dir")]
      (let [f (io/file out)]
        (.getCanonicalFile (if (.isAbsolute f) f (io/file dir out)))))
    (catch Exception _ nil)))

(defn worktree-list
  "Parses `git worktree list --porcelain` into a vector of worktree info maps."
  [repo-path]
  (let [out (run-git-quiet repo-path "worktree" "list" "--porcelain")]
    (if (string/blank? out)
      []
      (->> (string/split out #"\r?\n\r?\n")
           (remove string/blank?)
           (mapv (fn [block]
                   (reduce
                     (fn [acc line]
                       (cond
                         (string/starts-with? line "worktree ")
                         (assoc acc :path (subs line (count "worktree ")))

                         (string/starts-with? line "HEAD ")
                         (assoc acc :head (subs line (count "HEAD ")))

                         (string/starts-with? line "branch ")
                         (assoc acc :branch (subs line (count "branch ")))

                         (= line "detached")
                         (assoc acc :detached? true)

                         (= line "prunable")
                         (assoc acc :prunable? true)

                         (string/starts-with? line "prunable ")
                         (assoc acc
                                :prunable? true
                                :prunable-reason (subs line (count "prunable ")))

                         :else acc))
                     {:detached? false :prunable? false}
                     (string/split-lines block))))))))

(defn create-worktree
  "Creates a new worktree for the given tag/rev at the target path."
  [repo-path rev target-path]
  (let [abs-target (.getAbsolutePath (io/file target-path))]
    (run-git repo-path "worktree" "add" "--detach" abs-target rev)))

(defn remove-worktree
  "Removes the worktree at the target path. 
   repo-path should be the main repository path."
  [repo-path worktree-path]
  (let [abs-target (.getAbsolutePath (io/file worktree-path))]
    (run-git repo-path "worktree" "remove" "--force" abs-target)))

(defn prune-worktrees
  "Prunes stale worktree information."
  [repo-path]
  (run-git repo-path "worktree" "prune"))

(defn rev-parse
  "Returns the full SHA-1 for the given revision."
  [repo-path rev]
  (run-git repo-path "rev-parse" rev))

(defn rev-exists?
  "Returns true if rev resolves to a commit in repo-path."
  [repo-path rev]
  (boolean
    (try
      (run-git-quiet repo-path "rev-parse" "--verify" "--quiet" (str rev "^{commit}"))
      (catch Exception _ nil))))

(defn show-file
  "Returns the contents of path at rev in repo-path, or nil if absent."
  [repo-path rev path]
  (try
    (run-git-quiet repo-path "show" (str rev ":" path))
    (catch Exception _ nil)))

(defn tags-at
  "Returns a vector of tag names pointing directly at rev."
  [repo-path rev]
  (try
    (let [out (run-git-quiet repo-path "tag" "--points-at" rev)]
      (if (string/blank? out)
        []
        (string/split-lines out)))
    (catch Exception _ [])))

(defn monorepo?
  "Returns true if pkg represents a submodule inside a monorepo."
  [pkg]
  (boolean (or (:monorepo? pkg)
               (some? (:googleapis/git-repo-root pkg)))))

(defn- normalize-pathspecs
  [path-or-paths]
  (cond
    (nil? path-or-paths) nil
    (string? path-or-paths) (when-not (string/blank? path-or-paths) [path-or-paths])
    (sequential? path-or-paths) (vec (remove string/blank? path-or-paths))
    :else [(str path-or-paths)]))

(defn- commits-between-impl
  "Returns a list of commit summaries between two revisions, optionally scoped by a path or pathspecs."
  [repo-path old-rev new-rev & [path-or-paths]]
  (let [paths (normalize-pathspecs path-or-paths)
        args (cond-> ["log" "--format=%h %s" (str old-rev ".." new-rev)]
               (seq paths) (-> (conj "--") (into paths)))
        out (apply run-git repo-path args)]
    (if (string/blank? out)
      []
      (string/split-lines out))))

(defn commits-between
  "Returns a list of commit summaries between two revisions, optionally scoped by a path or pathspecs."
  [repo-path old-rev new-rev & [path-or-paths]]
  (cached-git [:commits-between (str repo-path) old-rev new-rev (normalize-pathspecs path-or-paths)]
              #(commits-between-impl repo-path old-rev new-rev path-or-paths)))

(defn- diff-files-impl
  "Returns a map of file changes between two revisions, optionally scoped by a path or pathspecs."
  [repo-path old-rev new-rev & [path-or-paths]]
  (let [paths (normalize-pathspecs path-or-paths)
        args (cond-> ["diff" "--name-status" (str old-rev ".." new-rev)]
               (seq paths) (-> (conj "--") (into paths)))
        out (apply run-git repo-path args)]
    (if (string/blank? out)
      {:added [] :modified [] :deleted [] :renamed [] :copied []}
      (reduce
        (fn [acc line]
          (let [[status file] (string/split line #"\s+" 2)
                status-key (case (first status)
                             \A :added
                             \M :modified
                             \D :deleted
                             \R :renamed
                             \C :copied
                             :modified)]
            (update acc status-key (fnil conj []) file)))
        {:added [] :modified [] :deleted [] :renamed [] :copied []}
        (string/split-lines out)))))

(defn diff-files
  "Returns a map of file changes between two revisions, optionally scoped by a path or pathspecs."
  [repo-path old-rev new-rev & [path-or-paths]]
  (cached-git [:diff-files (str repo-path) old-rev new-rev (normalize-pathspecs path-or-paths)]
              #(diff-files-impl repo-path old-rev new-rev path-or-paths)))

(defn diff-patch
  "Returns the unified diff patch between two revisions for the given paths."
  [repo-path old-rev new-rev paths]
  (if (empty? paths)
    ""
    (let [args (concat ["diff" (str old-rev ".." new-rev) "--"] paths)
          out (apply run-git repo-path args)]
      out)))

(defn- ls-remote-tags-impl
  "Lists tags from the remote matching a pattern."
  [repo-path pattern]
  (let [out (run-git repo-path "ls-remote" "--tags" "origin" pattern)]
    (if (string/blank? out)
      []
      (->> (string/split-lines out)
           (map #(second (string/split % #"\s+")))
           (remove #(string/ends-with? % "^{}"))
           (map #(string/replace % "refs/tags/" ""))))))

(defn ls-remote-tags
  "Lists tags from the remote matching a pattern."
  [repo-path pattern]
  (cached-git [:ls-remote-tags (str repo-path) pattern]
              #(ls-remote-tags-impl repo-path pattern)))

(defn fetch-tag
  "Fetches a specific tag from the remote."
  [repo-path tag]
  (let [res (run-git repo-path "fetch" "origin" (str "refs/tags/" tag ":refs/tags/" tag))]
    (clear-cache!)
    res))

(defn fetch-all
  "Fetches all updates (branches and tags) from the remote."
  [repo-path]
  (let [res (run-git repo-path "fetch" "--all" "--tags" "--prune")]
    (clear-cache!)
    res))

(defn- parse-versions-txt-line
  [content artifact-id]
  (when content
    (let [prefix (str artifact-id ":")]
      (some (fn [line]
              (when (string/starts-with? line prefix)
                (let [[_ released current] (string/split line #":")]
                  {:released released :current current})))
            (string/split-lines content)))))

(defn version-in-versions-txt
  "Reads versions.txt (or <git-repo-root>/versions.txt) at rev in repo-path and returns
   the released version for artifact-id, or nil."
  ([repo-path rev artifact-id]
   (version-in-versions-txt repo-path rev artifact-id nil))
  ([repo-path rev artifact-id git-repo-root]
   (or (:released (parse-versions-txt-line (show-file repo-path rev "versions.txt") artifact-id))
       (when (not (string/blank? git-repo-root))
         (:released (parse-versions-txt-line (show-file repo-path rev (str git-repo-root "/versions.txt"))
                                             artifact-id))))))

(defn- versions-txt-has-line?
  [repo-path rev versions-path target-line]
  (when-let [content (show-file repo-path rev versions-path)]
    (boolean (some #(= target-line %) (string/split-lines content)))))

(defn- pick-best-monorepo-tag
  [tags artifact-id version]
  (let [artifact-slash-tag (str artifact-id "/v" version)
        artifact-dash-tag (str artifact-id "-v" version)]
    (or (some #(when (re-matches #"^v\d+\.\d+\.\d+$" %) %) tags)
        (some #(when (re-matches #"^v\d+\.\d+\.\d+.*$" %) %) tags)
        (some #(when (or (= % artifact-slash-tag) (= % artifact-dash-tag)) %) tags)
        (first tags))))

(defn- find-monorepo-tag-in-file
  [repo-path artifact-id version versions-path]
  (let [target (str artifact-id ":" version ":" version)
        out (try
              (run-git-quiet repo-path "log" "--all" "--full-history" "--format=%H" "-S" target "--" versions-path)
              (catch Exception _ nil))
        candidate-shas (when-not (string/blank? out)
                         (string/split-lines out))
        verified-shas (filterv #(versions-txt-has-line? repo-path % versions-path target) candidate-shas)]
    (when (seq verified-shas)
      (or (some (fn [sha]
                  (let [tags (tags-at repo-path sha)]
                    (when (seq tags)
                      (pick-best-monorepo-tag tags artifact-id version))))
                verified-shas)
          (some (fn [sha]
                  (let [containing-out (try
                                         (run-git-quiet repo-path "tag" "--contains" sha "--sort=v:refname")
                                         (catch Exception _ nil))
                        v-tags (when-not (string/blank? containing-out)
                                 (filter #(re-matches #"^v\d+\.\d+\.\d+.*$" %)
                                         (string/split-lines containing-out)))]
                    (some #(when (versions-txt-has-line? repo-path % versions-path target) %) v-tags)))
                verified-shas)
          (first verified-shas)))))

(defn find-monorepo-tag-for-artifact
  "Derives the monorepo release tag (or commit SHA fallback) where artifact-id was released at version
   by searching versions.txt history (and <git-repo-root>/versions.txt for pre-migration history)."
  ([repo-path artifact-id version]
   (find-monorepo-tag-for-artifact repo-path artifact-id version nil))
  ([repo-path artifact-id version git-repo-root]
   (or (find-monorepo-tag-in-file repo-path artifact-id version "versions.txt")
       (when (not (string/blank? git-repo-root))
         (find-monorepo-tag-in-file repo-path artifact-id version (str git-repo-root "/versions.txt"))))))

(defn- semver-tuple
  [v]
  (when-let [[_ maj min pat] (re-matches #"^v?(\d+)\.(\d+)\.(\d+).*" (str v))]
    [(Integer/parseInt maj) (Integer/parseInt min) (Integer/parseInt pat)]))

(defn- scan-versions-file-releases
  [repo-path artifact-id versions-path]
  (let [escaped (string/replace artifact-id #"[.+*?^$()\[\]{}|\\]" "\\\\$0")
        regex (str "^" escaped ":[0-9]+\\.[0-9]+\\.[0-9]+:[0-9]+\\.[0-9]+\\.[0-9]+$")
        out (try
              (run-git-quiet repo-path "log" "--all" "--full-history" "--format=%H" "-G" regex "--" versions-path)
              (catch Exception _ nil))
        shas (when-not (string/blank? out) (string/split-lines out))]
    (keep (fn [sha]
            (let [{:keys [released current]} (parse-versions-txt-line (show-file repo-path sha versions-path)
                                                                       artifact-id)]
              (when (and released (= released current))
                (let [tags (tags-at repo-path sha)
                      best-tag (when (seq tags) (pick-best-monorepo-tag tags artifact-id released))]
                  (cond-> {:version released
                           :rev (or best-tag sha)
                           :sha sha}
                    best-tag (assoc :tag best-tag))))))
          shas)))

(defn monorepo-releases
  "Returns a sorted vector of {:version :rev :sha [:tag]} entries for artifact-id in a monorepo."
  [repo-path artifact-id & [git-repo-root]]
  (cached-git [:monorepo-releases (str repo-path) artifact-id git-repo-root]
              (fn []
                (let [root-entries (scan-versions-file-releases repo-path artifact-id "versions.txt")
                      sub-entries (when (not (string/blank? git-repo-root))
                                    (scan-versions-file-releases repo-path artifact-id (str git-repo-root "/versions.txt")))
                      by-ver (reduce (fn [acc {:keys [version] :as entry}]
                                       (let [existing (get acc version)]
                                         (if (or (nil? existing)
                                                 (and (:tag entry) (not (:tag existing))))
                                           (assoc acc version entry)
                                           acc)))
                                     {}
                                     (concat root-entries sub-entries))]
                  (->> (vals by-ver)
                       (sort-by (comp semver-tuple :version))
                       vec)))))

(defn list-releases
  "Lists known releases for pkg in repo-path, optionally filtered to [from-ver .. to-ver] inclusive."
  ([pkg repo-path]
   (if (monorepo? pkg)
     (monorepo-releases repo-path (:googleapis/mvn-artifact pkg) (:googleapis/git-repo-root pkg))
     (->> (tags repo-path)
          (keep (fn [t]
                  (when (re-matches #"^v\d+\.\d+\.\d+$" t)
                    {:version (subs t 1)
                     :rev t
                     :tag t})))
          (sort-by (comp semver-tuple :version))
          vec)))
  ([pkg repo-path from-ver to-ver]
   (let [all (list-releases pkg repo-path)
         from-t (semver-tuple from-ver)
         to-t (semver-tuple to-ver)]
     (filterv (fn [{:keys [version]}]
                (let [vt (semver-tuple version)]
                  (and vt
                       (or (nil? from-t) (not (neg? (compare vt from-t))))
                       (or (nil? to-t) (not (pos? (compare vt to-t)))))))
              all))))

(defn- find-tag-for-artifact-impl
  "Finds the git tag corresponding to the artifact version.
   Tries local tags first, then queries remote and fetches if found.
   Handles various tagging conventions (e.g. vX.Y.Z, artifact/vX.Y.Z, artifact-vX.Y.Z, artifact-X.Y.Z).
   For monorepos (pkg :monorepo? true or :googleapis/git-repo-root set), checks artifact-specific
   tags first and otherwise derives the monorepo tag from versions.txt without falling back blindly
   to the latest monorepo tag."
  ([repo-path artifact-id version]
   (find-tag-for-artifact-impl repo-path artifact-id version "v*"))
  ([repo-path artifact-id version tag-pattern]
   (find-tag-for-artifact-impl nil repo-path artifact-id version tag-pattern))
  ([pkg repo-path artifact-id version tag-pattern]
   (let [mono? (monorepo? pkg)
         simple-tag (str "v" version)
         artifact-slash-v (str artifact-id "/v" version)
         artifact-tag-v (str artifact-id "-v" version)
         artifact-tag (str artifact-id "-" version)
         candidates (if mono?
                      [artifact-slash-v artifact-tag-v artifact-tag]
                      [simple-tag artifact-slash-v artifact-tag-v artifact-tag])
         local-check (fn [t]
                       (try
                         (run-git-quiet repo-path "rev-parse" "--verify" "--quiet" (str "refs/tags/" t))
                         t
                         (catch Exception _ nil)))]
     (if mono?
       (or (some local-check candidates)
           (find-monorepo-tag-for-artifact repo-path artifact-id version (:googleapis/git-repo-root pkg)))
       (or (some local-check candidates)
           ;; Try remote with a broader search or specific pattern
           (let [pattern (if tag-pattern tag-pattern (str "*" artifact-id "*" version))
                 remote-tags (into #{} (ls-remote-tags repo-path pattern))]
             (cond
               (contains? remote-tags artifact-slash-v)
               (do (fetch-tag repo-path artifact-slash-v) artifact-slash-v)

               (contains? remote-tags artifact-tag-v)
               (do (fetch-tag repo-path artifact-tag-v) artifact-tag-v)

               (contains? remote-tags artifact-tag)
               (do (fetch-tag repo-path artifact-tag) artifact-tag)

               (contains? remote-tags simple-tag)
               (do (fetch-tag repo-path simple-tag) simple-tag)

               ;; Fallback: look for any tag ending in the version
               :else
               (when-let [match (first (filter #(string/ends-with? % (str "v" version)) remote-tags))]
                 (fetch-tag repo-path match)
                 match))))))))

(defn find-tag-for-artifact
  "Finds the git tag corresponding to the artifact version, caching non-nil results."
  ([repo-path artifact-id version]
   (find-tag-for-artifact repo-path artifact-id version "v*"))
  ([repo-path artifact-id version tag-pattern]
   (find-tag-for-artifact nil repo-path artifact-id version tag-pattern))
  ([pkg repo-path artifact-id version tag-pattern]
   (let [cache-key [:find-tag (:name pkg) (str repo-path) artifact-id version tag-pattern]
         sentinel ::miss
         cached (get @*git-cache cache-key sentinel)]
     (if (not= cached sentinel)
       cached
       (let [res (find-tag-for-artifact-impl pkg repo-path artifact-id version tag-pattern)]
         (when res
           (swap! *git-cache assoc cache-key res))
         res)))))

(defn resolve-rev
  "Resolves rev-or-version to a git revision (tag or SHA) in repo-path.
   If rev-or-version already exists as a git commit-ish, returns it directly;
   otherwise treats it as an SDK Maven version and resolves the release tag."
  [pkg repo-path rev-or-version]
  (when rev-or-version
    (if (rev-exists? repo-path rev-or-version)
      rev-or-version
      (find-tag-for-artifact pkg
                             repo-path
                             (:googleapis/mvn-artifact pkg)
                             rev-or-version
                             (:googleapis/tag-pattern pkg)))))

(defn commit-states
  "Stages the dev/state directory and commits with the given message."
  [repo-path message]
  (run-git repo-path "add" "dev/state/")
  (run-git repo-path "commit" "-m" message))

(defn tag
  "Creates a lightweight git tag."
  [repo-path tag-name]
  (run-git repo-path "tag" tag-name))

(defn push-release
  "Pushes the main branch and tags to the origin remote."
  [repo-path]
  (run-git repo-path "push" "origin" "main" "--tags"))
