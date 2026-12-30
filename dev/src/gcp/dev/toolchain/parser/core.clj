(ns gcp.dev.toolchain.parser.core
  "Core analysis logic for Java projects.
   Orchestrates the parsing process, including file discovery, caching, and Git integration."
  (:require
   [clojure.java.io :as io]
   [clojure.java.shell :as sh]
   [clojure.string :as string]
   [gcp.dev.toolchain.parser.ast :as ast]
   [taoensso.telemere :as tel])
  (:import
   (com.github.javaparser StaticJavaParser)
   (com.github.javaparser.ast.comments JavadocComment)
   (java.io File FileInputStream)
   (java.security MessageDigest)))

(def cache-dir (or (System/getenv "GCP_CACHE_PATH") ".gcp_cache"))

;; Bumped on every reload of parser.core (intentionally def, not defonce).
(def LOADED (System/nanoTime))

(defonce ^:private *package-ast-cache (atom {}))
(defonce ^:private *file-git-sha-cache (atom {}))
(defonce ^:private *parser-hash-cache (atom nil))

(tel/add-handler! :default/console (tel/handler:console {:stream :err}))

(defn clear-memory-cache!
  "Clears in-memory package AST and git SHA caches."
  []
  (reset! *package-ast-cache {})
  (reset! *file-git-sha-cache {})
  (reset! *parser-hash-cache nil))

(defn clear-cache
  "Clears in-memory caches and deletes the entire cache directory."
  []
  (clear-memory-cache!)
  (let [dir (io/file cache-dir)]
    (when (.exists dir)
      (run! io/delete-file (reverse (file-seq dir)))
      (tel/log! "Cache cleared."))))

(defn gc-cache
  "Deletes cache files older than 'days' (default 7)."
  ([] (gc-cache 7))
  ([days]
   (let [cutoff (- (System/currentTimeMillis) (* days 24 60 60 1000))
         dir (io/file cache-dir)]
     (when (.exists dir)
       (let [deleted (count (for [f (file-seq dir)
                                  :when (and (.isFile f)
                                             (< (.lastModified f) cutoff))]
                              (do (io/delete-file f) 1)))]
         (tel/log! ["GC complete. Deleted" deleted "files."]))))))

(defn sha256
  "Computes the SHA-256 hash of a string."
  [s]
  (let [digest (MessageDigest/getInstance "SHA-256")
        bytes (.digest digest (.getBytes s "UTF-8"))]
    (apply str (map (partial format "%02x") bytes))))

(defn- compute-parser-source-hash []
  (try
    (let [res (io/resource "gcp/dev/toolchain/parser/ast.clj")]
      (if res
        (sha256 (slurp res))
        "unknown"))
    (catch Exception _ "unknown")))

(def parser-source-hash (compute-parser-source-hash))

(defn current-parser-source-hash
  "Returns the current SHA-256 of parser/ast.clj, recomputing automatically whenever
   gcp.dev.toolchain.parser.ast is reloaded (even without reloading parser.core)."
  []
  (let [ast-loaded ast/LOADED
        cached @*parser-hash-cache]
    (if (= (:ast-loaded cached) ast-loaded)
      (:hash cached)
      (let [h (compute-parser-source-hash)]
        (reset! *parser-hash-cache {:ast-loaded ast-loaded :hash h})
        h))))

(defn parser-version-key
  "Composite reload/source version key for in-memory AST caches."
  []
  [LOADED ast/LOADED (current-parser-source-hash)])

(defmacro time-stage [name & body]
  `(let [start# (System/nanoTime)
         res# (do ~@body)
         end# (System/nanoTime)
         ms# (/ (double (- end# start#)) 1000000.0)]
     (tel/log! (format "Stage '%s' took %.2f ms" ~name ms#))
     res#))

(defn get-file-git-sha
  "Gets the latest git commit SHA for a specific file (memoized in-memory by [path mtime length])."
  [file-path]
  (let [^File file (io/file file-path)
        abs-path (.getAbsolutePath file)
        cache-key [abs-path (.lastModified file) (.length file)]]
    (if-let [cached (get @*file-git-sha-cache cache-key)]
      cached
      (try
        (let [dir (.getParent file)
              name (.getName file)
              {:keys [exit out]} (sh/sh "git" "log" "-n" "1" "--format=%H" name :dir dir)
              sha (when (zero? exit) (string/trim out))]
          (when (seq sha)
            (swap! *file-git-sha-cache assoc cache-key sha))
          sha)
        (catch Exception _ nil)))))

(defn get-cache-path
  "Determines the cache file path for a given file based on its content hash and parser version."
  [file-git-sha file-path]
  (let [hash-key (sha256 (str (current-parser-source-hash) file-git-sha (.getAbsolutePath (io/file file-path))))]
    (io/file cache-dir (str hash-key ".edn"))))

(defn parse-file-cached
  "Parses a single Java file, using a persistent cache if the file hasn't changed.
   Returns a vector of AST nodes."
  [file-path options]
  (let [file-git-sha (get-file-git-sha file-path)
        cache-file (get-cache-path file-git-sha file-path)]
    (if (.exists cache-file)
      (try
        (read-string (slurp cache-file))
        (catch Exception e
          (tel/log! :error ["Error reading cache for" file-path "at" (.getAbsolutePath cache-file) ":" (.getMessage e)])
          (let [ast (ast/parse file-path options file-git-sha)]
            (io/make-parents cache-file)
            (binding [*print-length* nil
                      *print-level* nil]
              (spit cache-file (pr-str ast)))
            ast)))
      (let [ast (ast/parse file-path options file-git-sha)]
        (io/make-parents cache-file)
        (binding [*print-length* nil
                  *print-level* nil]
          (spit cache-file (pr-str ast)))
        ast))))

(defn extract-javadoc
  "Extracts Javadoc from a node, if available."
  [node]
  (try
    (if (.isPresent (.getJavadoc node))
      (.toText (.get (.getJavadoc node)))
      nil)
    (catch IllegalArgumentException _
      ;; Fallback for nodes that don't have getJavadoc (like PackageDeclaration in some versions)
      (let [comment (.getComment node)]
        (if (and (.isPresent comment)
                 (instance? JavadocComment (.get comment)))
          (.toText (.parse (.asJavadocComment (.get comment))))
          nil)))))

(defn- find-git-dir
  "Finds the effective git metadata directory for `dir`, resolving worktree `.git` files."
  ^File [dir]
  (loop [^File curr (let [f (io/file dir)]
                      (if (.isDirectory f) f (.getParentFile f)))]
    (when curr
      (let [dot-git (io/file curr ".git")]
        (cond
          (.isDirectory dot-git)
          dot-git

          (.isFile dot-git)
          (let [line (string/trim (slurp dot-git))]
            (when (string/starts-with? line "gitdir:")
              (let [target (string/trim (subs line (count "gitdir:")))
                    f (io/file target)]
                (if (.isAbsolute f) f (io/file curr target)))))

          :else
          (recur (.getParentFile curr)))))))

(defn- read-packed-ref
  [^File common-dir ref-name]
  (let [packed (io/file common-dir "packed-refs")]
    (when (.isFile packed)
      (some (fn [line]
              (when (and (not (string/blank? line))
                         (not (string/starts-with? line "#"))
                         (not (string/starts-with? line "^")))
                (let [[sha r] (string/split (string/trim line) #"\s+" 2)]
                  (when (= r ref-name) sha))))
            (string/split-lines (slurp packed))))))

(defn- read-git-head-sha
  "Reads HEAD SHA directly from `.git/HEAD` (works for both standard repos and worktrees)
   with zero subprocess forks so HEAD changes are always observed immediately."
  [dir]
  (try
    (when-let [^File git-dir (find-git-dir dir)]
      (let [head-file (io/file git-dir "HEAD")]
        (when (.isFile head-file)
          (let [head (string/trim (slurp head-file))]
            (cond
              (re-matches #"[0-9a-fA-F]{40}" head)
              head

              (string/starts-with? head "ref:")
              (let [ref-name (string/trim (subs head (count "ref:")))
                    direct-ref (io/file git-dir ref-name)
                    common-dir (let [cd (io/file git-dir "commondir")]
                                 (if (.isFile cd)
                                   (let [p (string/trim (slurp cd))
                                         f (io/file p)]
                                     (if (.isAbsolute f) f (.getCanonicalFile (io/file git-dir p))))
                                   git-dir))
                    common-ref (io/file common-dir ref-name)]
                (cond
                  (.isFile direct-ref) (string/trim (slurp direct-ref))
                  (.isFile common-ref) (string/trim (slurp common-ref))
                  :else (read-packed-ref common-dir ref-name))))))))
    (catch Exception _ nil)))

(defn get-git-sha
  "Gets the current HEAD SHA for a git directory. Reads `.git/HEAD` directly in Java
   (zero subprocess fork, always fresh on HEAD changes), falling back to `git rev-parse HEAD`."
  [dir]
  (when dir
    (or (read-git-head-sha dir)
        (try
          (let [{:keys [exit out]} (sh/sh "git" "rev-parse" "HEAD" :dir (.getAbsolutePath (io/file dir)))
                sha (when (zero? exit) (string/trim out))]
            (when (seq sha) sha))
          (catch Exception _ nil)))))

(defn get-git-tag
  "Gets the latest tag for a git directory."
  [dir]
  (try
    (let [{:keys [exit out]} (clojure.java.shell/sh "git" "describe" "--tags" "--abbrev=0" :dir dir)]
      (when (zero? exit) (string/trim out)))
    (catch Exception _ nil)))

(defn get-pom-version
  "Extracts the version from a pom.xml file in the given directory."
  [dir]
  (let [pom-file (io/file dir "pom.xml")]
    (when (.exists pom-file)
      (try
        (let [content (slurp pom-file)
              ;; Simple regex to find <version>...</version> inside <project> or <parent>
              ;; We prioritize the first one found which is usually the artifact version
              matcher (re-matcher #"<version>(.+?)</version>" content)]
          (when (re-find matcher)
            (second (re-groups matcher))))
        (catch Exception _ nil)))))

(defn get-sdk-name
  "Infers the SDK name from the directory path."
  [path]
  (let [parts (string/split (str path) #"/")
        src-index (.indexOf parts "src")]
    (if (and (pos? src-index) (< src-index (count parts)))
      (nth parts (dec src-index))
      (last parts))))

(defn find-pom-root
  "Walks up the directory tree to find the first directory containing a pom.xml file."
  [dir]
  (let [d (io/file dir)]
    (if (or (nil? d) (not (.exists d)))
      nil
      (if (.exists (io/file d "pom.xml"))
        (.getAbsolutePath d)
        (recur (.getParent d))))))

(defn flatten-nodes
  "Recursively flattens a tree of AST nodes (with :nested types) into a flat sequence."
  [nodes]
  (mapcat (fn [node]
            (cons node
                  (flatten-nodes (:nested node))))
          nodes))

(defn- fluent-config-class?
  [node]
  (let [self-sym (symbol (:fqcn node))]
    (some (fn [m]
            (and (not (:private? m))
                 (not (:static? m))
                 (string/starts-with? (:name m) "with")
                 (> (count (:name m)) 4)
                 (= 1 (count (:parameters m)))
                 (= self-sym (:returnType m))))
          (:methods node))))

(defn- promote-fluent-config-factories
  [by-fqcn]
  (reduce-kv
    (fn [acc fqcn node]
      (if (= :factory (:category node))
        (let [return-nodes (into {}
                                 (keep (fn [m]
                                         (when (and (:static? m)
                                                    (not (:private? m)))
                                           (let [ret-fqcn (str (:returnType m))]
                                             (when-let [ret-node (get by-fqcn ret-fqcn)]
                                               (when (fluent-config-class? ret-node)
                                                 [ret-fqcn (select-keys ret-node [:fqcn :className :methods :deps])]))))))
                                 (:methods node))]
          (if (seq return-nodes)
            (assoc acc fqcn (assoc node
                                   :category :fluent-config-factory
                                   :fluent-return-nodes return-nodes))
            acc))
        acc))
    by-fqcn
    by-fqcn))

(defn analyze-package
  "Analyzes a package (directory of Java files).
   Orchestrates parsing of individual files (cached), and aggregates the results into a package AST.
   Also manages an in-memory and package-level disk cache to skip re-aggregation if nothing has changed."
  [path files options]
  (let [sdk-root (or (find-pom-root path)
                     (if (.isDirectory (io/file path)) path (.getParent (io/file path))))
        repo-sha (get-git-sha sdk-root)
        files-hash (sha256 (string/join "," (sort (map #(.getAbsolutePath %) files))))
        src-hash (current-parser-source-hash)
        package-cache-key (sha256 (str src-hash repo-sha (.getAbsolutePath (io/file path)) files-hash))
        mem-key [(parser-version-key) package-cache-key options]
        package-cache-file (io/file cache-dir (str "pkg-" package-cache-key ".edn"))]
    (tel/log! :debug (str "Analyzing package path: " path))
    (if-let [cached (get @*package-ast-cache mem-key)]
      (do
        (tel/log! :debug (str "Package memory cache hit: " package-cache-key))
        cached)
      (if (.exists package-cache-file)
        (do
          (tel/log! :debug (str "Package cache hit: " (.getName package-cache-file)))
          (try
            (let [pkg-ast (read-string (slurp package-cache-file))]
              (swap! *package-ast-cache assoc mem-key pkg-ast)
              pkg-ast)
            (catch Exception e
              (tel/log! :error (str "Error reading package cache file: " (.getAbsolutePath package-cache-file) " Error: " (.getMessage e)))
              ;; If read fails, rename to .bad and recurse to re-generate (safe fallback)
              (.renameTo package-cache-file (io/file (str (.getAbsolutePath package-cache-file) ".bad")))
              (analyze-package path files options))))
        (do
          (tel/log! :debug "Package cache miss. Analyzing package...")
          (let [;; Create a map of directory -> set of simple class names (peers)
                ;; This ensures that we only consider classes in the SAME directory/package as peers,
                ;; avoiding issues with name collisions across sibling/nested packages.
                dir-peers (reduce
                            (fn [acc file]
                              (if (string/ends-with? (.getName file) ".java")
                                (let [dir (.getAbsolutePath (.getParentFile file))
                                      name (let [n (.getName file)] (subs n 0 (- (count n) 5)))]
                                  (update acc dir (fnil conj #{}) name))
                                acc))
                            {}
                            files)

                ;; Scan for nested types to resolve inherited nested classes (e.g. Type in TableDefinition)
                nested-peers (reduce
                               (fn [acc file]
                                 (if (string/ends-with? (.getName file) ".java")
                                   (try
                                     (let [dir (.getAbsolutePath (.getParentFile file))
                                           cu (StaticJavaParser/parse (FileInputStream. file))
                                           nested-map (ast/scan-nested-types cu)]
                                       (if (seq nested-map)
                                         (update acc dir (fnil merge {}) nested-map)
                                         acc))
                                     (catch Exception e
                                       (tel/log! :warn ["Failed to scan nested types for" (.getName file) ":" (.getMessage e)])
                                       acc))
                                   acc))
                               {}
                               files)

                options-with-peers (assoc options :dir-peers dir-peers :nested-peers nested-peers)

                ;; To find the "root" package of the artifact, we look for files with the shortest path.
                ;; We scan until we find one that yields a valid package declaration.
                sorted-files (->> files
                                  (remove #(let [n (.getName %)]
                                             (or (string/ends-with? n "module-info.java")
                                                 (string/ends-with? n "package-info.java"))))
                                  (sort-by #(count (.getPath %))))
                package-name (some (fn [f]
                                     (let [nodes (parse-file-cached (.getPath f) options-with-peers)]
                                       (:package (first nodes))))
                                   sorted-files)
                ;; We still look for package-info.java for documentation, preferentially the one at the root
                root-package-info (->> files
                                       (filter #(string/ends-with? (.getName %) "package-info.java"))
                                       (sort-by #(count (.getPath %)))
                                       first)

                ;; Create a hash of the file paths to ensure cache invalidation if the file set changes
                ;; files-hash (sha256 (string/join "," (sort (map #(.getAbsolutePath %) files))))
                ;; ALREADY CALCULATED ABOVE

                class-name-map (time-stage "Parsing Classes (Cached)"
                                 (reduce (fn [acc f]
                                           (let [res (parse-file-cached (.getPath f) options-with-peers)]
                                             (if (seq res)
                                               (reduce (fn [inner-acc node]
                                                         (let [fqcn (:fqcn node)
                                                               key-str (if (and package-name fqcn
                                                                                (string/starts-with? fqcn package-name))
                                                                         (let [suffix (subs fqcn (count package-name))]
                                                                           (if (string/starts-with? suffix ".")
                                                                             (subs suffix 1)
                                                                             suffix))
                                                                         (or fqcn (:className node)))]
                                                           (assoc inner-acc key-str node)))
                                                       acc
                                                       (flatten-nodes res))
                                               acc)))
                                         {}
                                         files))
                by-fqcn (reduce-kv (fn [m _ {:keys [fqcn] :as node}]
                                     (assoc m fqcn node))
                                   {}
                                   class-name-map)
                name->fqcn (reduce-kv (fn [m name {:keys [fqcn] :as node}]
                                        (assoc m name fqcn))
                                      {}
                                      class-name-map)
                git-sha (time-stage "Getting Repo SHA" repo-sha) ;; Use pre-calculated
                git-tag (time-stage "Getting Repo Tag" (or (get-git-tag sdk-root)
                                                           (get-pom-version sdk-root)))
                package-doc (time-stage "Extracting Package Doc"
                              (when root-package-info
                                (let [cu (StaticJavaParser/parse (FileInputStream. root-package-info))]
                                  (when-let [pkg (.getPackageDeclaration cu)]
                                    (if (.isPresent pkg)
                                      (extract-javadoc (.get pkg))
                                      nil)))))
                by-fqcn (let [inheritance-map (reduce-kv
                                                (fn [acc fqcn node]
                                                  (reduce (fn [inner-acc parent]
                                                            (update inner-acc (str parent) (fnil conj #{}) fqcn))
                                                          acc
                                                          (concat (:extends node) (:implements node))))
                                                {}
                                                by-fqcn)]
                          (reduce-kv
                            (fn [acc fqcn node]
                              (if-let [sub-fqcns (get inheritance-map fqcn)]
                                (let [sub-nodes (keep #(get by-fqcn %) sub-fqcns)
                                      variant-map (reduce (fn [m sub]
                                                            (if-let [d (:discriminator sub)]
                                                              (assoc m d (symbol (:fqcn sub)))
                                                              m))
                                                          {}
                                                          sub-nodes)
                                      node' (assoc node :subclasses (into #{} (map symbol) sub-fqcns))]
                                  (assoc acc fqcn (if (seq variant-map)
                                                    (assoc node' :variant-mappings variant-map)
                                                    node')))
                                acc))
                            by-fqcn
                            by-fqcn))
                by-fqcn (letfn [(sync-nested [node]
                                  (if (seq (:nested node))
                                    (assoc node :nested (mapv #(sync-nested (get by-fqcn (:fqcn %))) (:nested node)))
                                    node))]
                          (reduce-kv
                            (fn [acc fqcn node]
                              (assoc acc fqcn (sync-nested node)))
                            {}
                            by-fqcn))
                by-fqcn (promote-fluent-config-factories by-fqcn)
                service-clients (->> (vals class-name-map)
                                     (filter #(= (:category %) :client))
                                     (mapv #(symbol (:fqcn %))))
                pkg-ast (sorted-map :sdk-name (get-sdk-name path)
                                    :path (.getAbsolutePath (io/file path))
                                    :package-name package-name
                                    :git-sha git-sha
                                    :git-tag git-tag
                                    :doc package-doc
                                    :service-clients service-clients
                                    :class/by-fqcn by-fqcn
                                    :class/name->fqcn name->fqcn)]
            (io/make-parents package-cache-file)
            (time-stage "Writing Package Cache"
              (binding [*print-length* nil
                        *print-level* nil]
                (tel/log! :info (str "Writing package cache for " (get-sdk-name path) " to: " (.getAbsolutePath package-cache-file)))
                (spit package-cache-file (pr-str pkg-ast))))
            (swap! *package-ast-cache assoc mem-key pkg-ast)
            pkg-ast))))))
