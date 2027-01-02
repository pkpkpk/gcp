(ns gcp.dev.pkg.changelog
  "Per-package and `gcp.global` CHANGELOG.md evidence collection, interpretive
   drafting, deterministic linting, finalization, and release-gate validation.

   Uses Keep a Changelog headings (`## <version> (YYYY-MM-DD)`) under
   `packages/<pkg>/CHANGELOG.md` (package root only; not bundled in JARs)."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.string :as string]
    [gcp.build.contracts :as contracts]
    [gcp.build.global :as build-global]
    [gcp.dev.doc.cache :as doc-cache]
    [gcp.dev.doc.translate :as doc-tr]
    [gcp.dev.pkg.diff :as pkg-diff]
    [gcp.dev.pkg.git :as git]
    [gcp.dev.pkg.registry :as reg]
    [gcp.dev.pkg.sync :as sync]
    [gcp.dev.util :as u]
    [gcp.genai :as genai])
  (:import
    (java.io File)
    (java.time LocalDate ZoneOffset)
    (java.util.regex Pattern)))

(def draft-marker "<!-- DRAFT: REVIEW BEFORE RELEASE -->")
(def summary-prefix "<!-- SUMMARY: ")
(def summary-suffix " -->")
(def changelog-prompt-version "changelog-v1")

(def ^:private default-excluded-packages
  #{:vertexai :monitoring})

#!----------------------------------------------------------------------------------------------------------------------
#! Package resolution & helpers

(defn- support-package-keys
  []
  (into #{} (mapcat :support-packages (vals (reg/packages)))))

(defn global-pkg?
  "Returns true when `pkg` represents `gcp.global`."
  [pkg]
  (= (:name pkg) (:name reg/global)))

(defn- as-pkg
  [pkg-or-key]
  (cond
    (map? pkg-or-key) pkg-or-key
    (or (= pkg-or-key :global) (= pkg-or-key 'gcp.global)) reg/global
    :else (or (get (reg/packages) pkg-or-key)
              (throw (ex-info (str "Unknown package key: " (pr-str pkg-or-key))
                              {:package pkg-or-key})))))

(defn- pkg-key-for
  [pkg]
  (if (global-pkg? pkg)
    :global
    (some (fn [[k v]] (when (= (:name v) (:name pkg)) k))
          (reg/packages))))

(defn- active-wrapper-keys
  []
  (let [excluded (into default-excluded-packages (support-package-keys))]
    (->> (reg/packages)
         (keep (fn [[k pkg]]
                 (when (and (not (contains? excluded k))
                            (not (false? (:releasable? pkg)))
                            (:lib pkg)
                            (:googleapis/mvn-org pkg)
                            (:googleapis/mvn-artifact pkg)
                            (.exists (io/file (:package-root pkg) "deps.edn")))
                   k)))
         sort
         vec)))

(defn ^File changelog-file
  "Returns packages/<pkg>/CHANGELOG.md."
  [pkg-or-key]
  (let [pkg (as-pkg pkg-or-key)]
    (io/file (:package-root pkg) "CHANGELOG.md")))

(defn- sdk-coordinate
  [pkg]
  (let [org (:googleapis/mvn-org pkg)
        art (:googleapis/mvn-artifact pkg)]
    (when (and org art)
      (str org "/" art))))

(defn sdk-version-from-wrapper-version
  "Extracts the first 3 dot-separated segments (e.g. \"3.101.0.1\" -> \"3.101.0\")."
  [ver]
  (when (string? ver)
    (let [parts (string/split ver #"\.")]
      (if (>= (count parts) 3)
        (string/join "." (take 3 parts))
        ver))))

(defn compute-next-version
  "Computes the next release version for a wrapper package or `gcp.global`.
   For `gcp.global`, never returns a `-DIRTY` suffix so drafting works while
   CHANGELOG.md is uncommitted."
  [pkg-or-key]
  (let [pkg (as-pkg pkg-or-key)]
    (if (global-pkg? pkg)
      (if (build-global/needs-deploy?)
        (build-global/next-version)
        (or (:version (build-global/current-state))
            (build-global/next-version)))
      (let [deps-file (io/file (:package-root pkg) "deps.edn")
            deps-map  (when (.exists deps-file) (edn/read-string (slurp deps-file)))
            sdk-coord (when (and (:googleapis/mvn-org pkg) (:googleapis/mvn-artifact pkg))
                        (symbol (:googleapis/mvn-org pkg) (:googleapis/mvn-artifact pkg)))
            sdk-ver   (when (and deps-map sdk-coord)
                        (get-in deps-map [:deps sdk-coord :mvn/version]))
            state     (sync/load-deployment pkg)
            prev-sdk  (:sdk-version state)
            prev-rev  (or (:revision state) 0)]
        (when sdk-ver
          (if (= prev-sdk sdk-ver)
            (str sdk-ver "." (inc prev-rev))
            (str sdk-ver ".0")))))))

#!----------------------------------------------------------------------------------------------------------------------
#! Markdown section parsing & global summaries

(defn has-version-heading?
  "Returns true when `content` contains a level-2 heading matching `version`."
  [content version]
  (when (and (string? content) (not (string/blank? version)))
    (let [pat (re-pattern (str "(?m)^##\\s+" (Pattern/quote (str version)) "(?:\\s|$)"))]
      (boolean (re-find pat content)))))

(defn extract-version-section
  "Returns the body of the `## <version>` section up to the next `## ` heading or EOF."
  [content version]
  (when (and (string? content) (not (string/blank? version)))
    (let [pat (re-pattern (str "(?ms)^##\\s+" (Pattern/quote (str version))
                               "(?:\\s[^\\n]*)?\\r?\\n(.*?)(?=^##\\s|\\z)"))]
      (some-> (re-find pat content) second))))

(defn list-versions
  "Returns level-2 heading version strings from `content` in document order."
  [content]
  (if (string/blank? content)
    []
    (->> (re-seq #"(?m)^##\s+([^\s(]+)" content)
         (mapv second))))

(defn extract-summary-from-section
  "Extracts the machine-readable summary from `<!-- SUMMARY: ... -->` in a section body."
  [section-body]
  (when (string? section-body)
    (let [pat (re-pattern (str "(?s)" (Pattern/quote summary-prefix) "(.*?)" (Pattern/quote summary-suffix)))]
      (some-> (re-find pat section-body)
              second
              string/trim
              (not-empty)))))

(defn extract-summary
  "Extracts the `<!-- SUMMARY: ... -->` text for `version`, falling back to the first
   concise non-comment bullet or line when the marker is absent."
  [content version]
  (when-let [body (extract-version-section content version)]
    (or (extract-summary-from-section body)
        (->> (string/split-lines body)
             (map string/trim)
             (remove #(or (string/blank? %)
                          (string/starts-with? % "<!--")
                          (string/starts-with? % "#")))
             (map #(string/replace % #"^-\s+" ""))
             first))))

(defn global-summaries-between
  "Reads packages/global/CHANGELOG.md and returns [{:version v :summary s}]
   for versions in `(prev-global-ver, next-global-ver]` (oldest-first)."
  [prev-global-ver next-global-ver]
  (let [^File f (changelog-file reg/global)]
    (if-not (.exists f)
      []
      (let [content (slurp f)
            vers    (->> (list-versions content)
                         (filter (fn [v]
                                   (and (or (nil? prev-global-ver)
                                            (pos? (compare v prev-global-ver)))
                                        (or (nil? next-global-ver)
                                            (<= (compare v next-global-ver) 0)))))
                         (sort))]
        (->> vers
             (keep (fn [v]
                     (when-let [s (extract-summary content v)]
                       {:version v :summary s})))
             vec)))))

(defn unresolved-draft?
  "Returns true when the `## <version>` section still contains `draft-marker`."
  [content version]
  (boolean
    (some-> (extract-version-section content version)
            (string/includes? draft-marker))))

#!----------------------------------------------------------------------------------------------------------------------
#! Git helpers

(defn package-tags
  "Lists existing git release tags for `pkg` newest-first as [{:tag :version :date}]."
  [pkg-or-key]
  (let [pkg       (as-pkg pkg-or-key)
        repo-root (u/get-gcp-repo-root)
        prefix    (str (name (:name pkg)) "-")
        out       (try
                    (git/run-git-quiet repo-root
                                       "for-each-ref"
                                       "--sort=-creatordate"
                                       "--format=%(refname:short)|%(creatordate:short)"
                                       (str "refs/tags/" prefix "*"))
                    (catch Exception _ nil))]
    (if (string/blank? out)
      []
      (->> (string/split-lines out)
           (keep (fn [line]
                   (let [[tag date] (string/split line #"\|" 2)]
                     (when (and tag (string/starts-with? tag prefix))
                       (let [ver (subs tag (count prefix))]
                         (when (re-matches #"\d.*" ver)
                           {:tag     tag
                            :version ver
                            :date    date}))))))
           vec))))

(defn local-commits-between
  "Returns formatted commit summary lines touching packages/<pkg>/ in `(from-ref, to-ref]`."
  ([pkg-or-key from-ref to-ref]
   (local-commits-between pkg-or-key from-ref to-ref nil))
  ([pkg-or-key from-ref to-ref subpaths]
   (let [pkg       (as-pkg pkg-or-key)
         repo-root (u/get-gcp-repo-root)
         rel-dir   (u/relative-path repo-root (:package-root pkg))
         targets   (if (seq subpaths)
                     (mapv #(str rel-dir "/" %) subpaths)
                     [rel-dir])
         range-arg (if from-ref
                     (str from-ref ".." (or to-ref "HEAD"))
                     (or to-ref "HEAD"))
         out       (try
                     (apply git/run-git-quiet repo-root
                            (concat ["log" range-arg "--no-merges" "--format=%h %s" "--"]
                                    targets))
                     (catch Exception _ nil))]
     (if (string/blank? out)
       []
       (->> (string/split-lines out)
            (map string/trim)
            (remove string/blank?)
            vec)))))

(defn- git-show-file
  [repo-root rev rel-path]
  (when (and rev rel-path)
    (try
      (git/run-git-quiet repo-root "show" (str rev ":" rel-path))
      (catch Exception _ nil))))

(defn- git-diff-name-status
  [repo-root from-ref to-ref path-arg]
  (let [args (if from-ref
               ["diff" "--name-status" (str from-ref ".." (or to-ref "HEAD")) "--" path-arg]
               ["ls-files" path-arg])
        out  (try (apply git/run-git-quiet repo-root args)
                  (catch Exception _ nil))]
    (if (string/blank? out)
      []
      (->> (string/split-lines out)
           (keep (fn [line]
                   (let [trimmed (string/trim line)]
                     (when-not (string/blank? trimmed)
                       (if from-ref
                         (let [parts (string/split trimmed #"\t")
                               st    (first parts)
                               path  (last parts)
                               kw    (cond
                                       (string/starts-with? st "A") :A
                                       (string/starts-with? st "D") :D
                                       (string/starts-with? st "R") :R
                                       (string/starts-with? st "C") :C
                                       :else :M)]
                           {:status kw :path path})
                         {:status :A :path trimmed})))))
           vec))))

(defn- truncate-text
  [s max-chars]
  (if (or (nil? s) (nil? max-chars) (<= (count s) max-chars))
    s
    (str (subs s 0 max-chars) "\n... [truncated]")))

(defn- git-diff-patch
  [repo-root from-ref rel-paths]
  (when (and from-ref (seq rel-paths))
    (try
      (apply git/run-git-quiet repo-root
             (concat ["diff" "-U2" (str from-ref "..HEAD") "--"] rel-paths))
      (catch Exception _ nil))))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage 1 — Deterministic Net-Delta Evidence Collector

(defn- generated-facade-rel-paths
  [repo-root pkg]
  (into #{}
        (for [{:keys [facade-ns generated?] :or {generated? true}} (:facades pkg)
              :when generated?
              :let [rel-ns (-> (name facade-ns)
                               (string/replace "." "/")
                               (string/replace "-" "_")
                               (str ".clj"))
                    f      (io/file (:package-root pkg) "src/main" rel-ns)]]
          (u/relative-path repo-root f))))

(defn- excluded-path?
  [pkg-rel-path]
  (or (= "CHANGELOG.md" pkg-rel-path)
      (string/starts-with? pkg-rel-path "test/")
      (string/starts-with? pkg-rel-path "target/")
      (string/ends-with? pkg-rel-path ".iml")))

(defn- compact-core-diff
  "Compacts repetitive execute! -> g/-execute! defmethod migration hunks in core.clj
   diffs so substantive edits (async LRO docstrings, return wrapping, etc.) remain
   visible inside the diff budget."
  [patch-str]
  (when (string? patch-str)
    (let [lines           (string/split-lines patch-str)
          mig-defmethod?  (fn [l]
                            (or (re-matches #"-\(defmethod execute! .*" l)
                                (re-matches #"\+\(defmethod g/-execute! .*" l)
                                (= l "-(defmulti execute! :op)")
                                (= l "+(def execute! g/execute!)")))
          mig-count       (count (filter mig-defmethod? lines))
          kept            (if (>= mig-count 4)
                            (remove (fn [l]
                                      (and (mig-defmethod? l)
                                           (not (string/starts-with? l "+++"))
                                           (not (string/starts-with? l "---"))))
                                    lines)
                            lines)
          ;; Drop empty hunk headers left behind after stripping migration lines
          cleaned         (loop [acc [] rem kept]
                            (if (empty? rem)
                              acc
                              (let [line (first rem)
                                    rst  (rest rem)]
                                (if (and (string/starts-with? line "@@ ")
                                         (let [next-non-ctx (first (filter #(or (string/starts-with? % "@@ ")
                                                                                (string/starts-with? % "+")
                                                                                (string/starts-with? % "-")
                                                                                (string/starts-with? % "diff --git"))
                                                                           rst))]
                                           (or (nil? next-non-ctx)
                                               (string/starts-with? next-non-ctx "@@ ")
                                               (string/starts-with? next-non-ctx "diff --git"))))
                                  (recur acc (drop-while #(not (or (string/starts-with? % "@@ ")
                                                                   (string/starts-with? % "diff --git")))
                                                         rst))
                                  (recur (conj acc line) rst)))))]
      {:patch (string/join "\n" cleaned)
       :execute-migrated? (>= mig-count 2)})))

(defn- diff-deps-edn
  [repo-root pkg rel-dir prev-tag]
  (let [deps-file (io/file (:package-root pkg) "deps.edn")
        cur-map   (when (.exists deps-file) (edn/read-string (slurp deps-file)))
        old-str   (git-show-file repo-root prev-tag (str rel-dir "/deps.edn"))
        old-map   (when old-str (try (edn/read-string old-str) (catch Exception _ nil)))
        sdk-coord (when (and (:googleapis/mvn-org pkg) (:googleapis/mvn-artifact pkg))
                    (symbol (:googleapis/mvn-org pkg) (:googleapis/mvn-artifact pkg)))
        ignore    (cond-> #{'gcp/global} sdk-coord (conj sdk-coord))
        old-deps  (apply dissoc (or (:deps old-map) {}) ignore)
        cur-deps  (apply dissoc (or (:deps cur-map) {}) ignore)]
    (when (and old-map cur-map)
      (let [old-ks  (set (keys old-deps))
            cur-ks  (set (keys cur-deps))
            added   (into (sorted-map) (for [k (sort (remove old-ks cur-ks))] [k (get cur-deps k)]))
            removed (into (sorted-map) (for [k (sort (remove cur-ks old-ks))] [k (get old-deps k)]))
            changed (into (sorted-map)
                          (for [k (sort (filter cur-ks old-ks))
                                :let [ov (get old-deps k) nv (get cur-deps k)]
                                :when (not= ov nv)]
                            [k {:old ov :new nv}]))]
        (cond-> {}
          (seq added)   (assoc :added added)
          (seq removed) (assoc :removed removed)
          (seq changed) (assoc :changed changed))))))

(defn- diff-contracts-since-tag
  [repo-root pkg prev-tag]
  (when-not (global-pkg? pkg)
    (let [state-rel (u/relative-path repo-root (contracts/contracts-file pkg))
          old-str   (git-show-file repo-root prev-tag state-rel)
          old-snap  (when old-str (try (edn/read-string old-str) (catch Exception _ nil)))
          cur-snap  (or (contracts/read-contracts-snapshot pkg)
                        (try (contracts/snapshot-contracts pkg) (catch Throwable _ nil)))]
      (cond
        (and old-snap cur-snap)
        (assoc (contracts/diff-contracts old-snap cur-snap) :baseline :tag)

        cur-snap
        {:baseline :unavailable :current-ops (count cur-snap)}

        :else nil))))

(defn- summarize-discovery-diff
  [repo-root pkg prev-tag disc-entries]
  (when (seq disc-entries)
    (let [primary (first disc-entries)
          old-str (git-show-file repo-root prev-tag (:path primary))
          old-edn (when old-str (try (edn/read-string old-str) (catch Exception _ nil)))
          cur-f   (io/file repo-root (:path primary))
          cur-edn (when (.exists cur-f) (try (edn/read-string (slurp cur-f)) (catch Exception _ nil)))
          old-ops (set (keys (:ops old-edn)))
          cur-ops (set (keys (:ops cur-edn)))
          added   (when (and old-edn cur-edn) (vec (sort (remove old-ops cur-ops))))
          removed (when (and old-edn cur-edn) (vec (sort (remove cur-ops old-ops))))
          status  (cond
                    (every? #(= :A (:status %)) disc-entries) :added
                    (every? #(= :D (:status %)) disc-entries) :removed
                    :else :changed)]
      (cond-> {:status status}
        (seq added)   (assoc :added-ops added)
        (seq removed) (assoc :removed-ops removed)))))

(defn- summarize-bindings-diff
  [binding-entries pkg-rel-fn]
  (when (seq binding-entries)
    (let [added    (->> binding-entries (filter #(= :A (:status %))) (mapv #(pkg-rel-fn (:path %))) sort vec)
          removed  (->> binding-entries (filter #(= :D (:status %))) (mapv #(pkg-rel-fn (:path %))) sort vec)
          modified (count (filter #(not (#{:A :D} (:status %))) binding-entries))]
      (cond-> {}
        (seq added)       (assoc :added added)
        (seq removed)     (assoc :removed removed)
        (pos? modified)   (assoc :modified-count modified)))))

(defn- build-code-diff
  [repo-root prev-tag handwritten-entries max-diff-chars]
  (when (and prev-tag (seq handwritten-entries))
    (let [is-core? (fn [p] (string/ends-with? p "/core.clj"))
          non-core (->> handwritten-entries (remove #(is-core? (:path %))) (mapv :path) sort)
          core-ps  (->> handwritten-entries (filter #(is-core? (:path %))) (mapv :path) sort)
          nc-patch (when (seq non-core) (git-diff-patch repo-root prev-tag non-core))
          c-raw    (when (seq core-ps) (git-diff-patch repo-root prev-tag core-ps))
          c-comp   (when c-raw (compact-core-diff c-raw))
          c-patch  (:patch c-comp)
          parts    (cond-> []
                     (not (string/blank? nc-patch)) (conj nc-patch)
                     (not (string/blank? c-patch))  (conj c-patch))
          combined (when (seq parts) (string/join "\n\n" parts))]
      (cond-> {}
        (:execute-migrated? c-comp)
        (assoc :mechanical-migrations [:centralized-execute])

        (not (string/blank? combined))
        (assoc :code-diff (truncate-text combined max-diff-chars))))))

(defn- upstream-delta-summary
  [pkg]
  (when-let [handoff (try (sync/handoff pkg) (catch Exception _ nil))]
    (let [raw-commits (when (map? handoff) (:commits handoff))
          commit-lines (mapv #(if (map? %)
                                (str (or (:sha %) "0000000") " " (or (:subject %) (:message %) ""))
                                (str %))
                             raw-commits)
          summarized   (when (seq commit-lines)
                         (pkg-diff/summarize-commits commit-lines))
          tier         (:tier handoff)
          ast-changes  (when-let [fc (:file-changes handoff)]
                         (->> fc
                              (filter #(not= :superficial (:tier %)))
                              (take 25)
                              (mapv #(select-keys % [:fqcn :class :kind :tier :role]))))]
      (cond-> {}
        tier (assoc :upstream-tier tier)
        (and summarized
             (or (seq (:breaking summarized))
                 (seq (:features summarized))
                 (seq (:fixes summarized))
                 (seq (:other summarized))))
        (assoc :upstream-commits (select-keys summarized [:breaking :features :fixes :other]))
        (seq ast-changes) (assoc :upstream-ast ast-changes)))))

(defn collect-release-evidence
  "Collects a compact, deterministic net-delta evidence map comparing the package's
   latest release tag against HEAD/working tree. Excludes CHANGELOG.md, test/**,
   target/**, and raw generated facade/binding diffs."
  [pkg-or-key & [{:keys [version prev-tag max-diff-chars]
                  :or   {max-diff-chars 12000}}]]
  (let [pkg          (as-pkg pkg-or-key)
        pkg-key      (pkg-key-for pkg)
        is-global?   (global-pkg? pkg)
        repo-root    (u/get-gcp-repo-root)
        rel-dir      (u/relative-path repo-root (:package-root pkg))
        rel-prefix   (str rel-dir "/")
        pkg-rel-fn   (fn [p] (if (string/starts-with? p rel-prefix)
                               (subs p (count rel-prefix))
                               p))
        next-ver     (or version (compute-next-version pkg))
        tags         (package-tags pkg)
        latest-tag   (if prev-tag
                       (or (first (filter #(= prev-tag (:tag %)) tags))
                           {:tag prev-tag})
                       (first tags))
        eff-prev-tag (:tag latest-tag)
        prev-ver     (or (:version latest-tag)
                         (when is-global? (:version (build-global/current-state))))
        raw-entries  (git-diff-name-status repo-root eff-prev-tag "HEAD" rel-dir)
        kept-entries (remove #(excluded-path? (pkg-rel-fn (:path %))) raw-entries)
        gen-facades  (if is-global? #{} (generated-facade-rel-paths repo-root pkg))
        handwritten  (filterv (fn [{:keys [path]}]
                                (let [pr (pkg-rel-fn path)]
                                  (if is-global?
                                    (string/starts-with? pr "src/")
                                    (and (or (string/starts-with? pr "src/main/")
                                             (string/starts-with? pr "src/custom/"))
                                         (not (contains? gen-facades path))))))
                              kept-entries)
        fac-entries  (filterv #(contains? gen-facades (:path %)) kept-entries)
        bind-entries (filterv #(string/starts-with? (pkg-rel-fn (:path %)) "src/bindings/") kept-entries)
        kondo-ents   (filterv #(string/starts-with? (pkg-rel-fn (:path %)) "resources/clj-kondo.exports/") kept-entries)
        disc-ents    (filterv #(and (string/starts-with? (pkg-rel-fn (:path %)) "resources/")
                                    (string/ends-with? (:path %) "/discovery.edn"))
                              kept-entries)
        deps-diff    (diff-deps-edn repo-root pkg rel-dir eff-prev-tag)
        contracts-d  (diff-contracts-since-tag repo-root pkg eff-prev-tag)
        disc-diff    (summarize-discovery-diff repo-root pkg eff-prev-tag disc-ents)
        bind-diff    (summarize-bindings-diff bind-entries pkg-rel-fn)
        kondo-stat   (when (seq kondo-ents)
                       {:status (cond
                                  (every? #(= :A (:status %)) kondo-ents) :added
                                  (every? #(= :D (:status %)) kondo-ents) :removed
                                  :else :changed)})
        code-info    (build-code-diff repo-root eff-prev-tag handwritten max-diff-chars)
        hint-paths   (if is-global? ["src"] ["src/main" "src/custom"])
        hints        (local-commits-between pkg eff-prev-tag "HEAD" hint-paths)
        sdk-art      (when-not is-global? (sdk-coordinate pkg))
        sdk-ver      (when-not is-global? (sdk-version-from-wrapper-version next-ver))
        prev-sdk-ver (when-not is-global? (some-> prev-ver sdk-version-from-wrapper-version))
        sdk-changed? (boolean (and (not is-global?) prev-sdk-ver sdk-ver (not= prev-sdk-ver sdk-ver)))
        dep-state    (when-not is-global? (sync/load-deployment pkg))
        prev-gver    (when-not is-global? (:global-version dep-state))
        next-gver    (when-not is-global? (compute-next-version reg/global))
        g-changed?   (boolean (and (not is-global?) next-gver (not= prev-gver next-gver)))
        g-summaries  (when g-changed? (global-summaries-between prev-gver next-gver))
        upstream     (when sdk-changed? (upstream-delta-summary pkg))]
    (cond-> {:package      (:name pkg)
             :pkg-key      pkg-key
             :global?      is-global?
             :next-version next-ver}
      eff-prev-tag (assoc :prev-tag eff-prev-tag)
      prev-ver     (assoc :prev-version prev-ver)
      sdk-art      (assoc :sdk-artifact sdk-art)
      sdk-ver      (assoc :sdk-version sdk-ver)
      prev-sdk-ver (assoc :prev-sdk-version prev-sdk-ver)
      (not is-global?) (assoc :sdk-changed? sdk-changed?
                              :global-changed? g-changed?)
      prev-gver    (assoc :prev-global-version prev-gver)
      next-gver    (assoc :next-global-version next-gver)
      (seq g-summaries) (assoc :global-summaries g-summaries)
      (seq deps-diff)   (assoc :deps-diff deps-diff)
      contracts-d       (assoc :contracts contracts-d)
      (seq handwritten) (assoc :handwritten-files (mapv #(pkg-rel-fn (:path %)) handwritten))
      (seq fac-entries) (assoc :generated-facades (mapv #(pkg-rel-fn (:path %)) fac-entries))
      (seq bind-diff)   (assoc :bindings bind-diff)
      kondo-stat        (assoc :clj-kondo-export kondo-stat)
      disc-diff         (assoc :discovery disc-diff)
      (seq (:mechanical-migrations code-info))
      (assoc :mechanical-migrations (:mechanical-migrations code-info))
      (:code-diff code-info) (assoc :code-diff (:code-diff code-info))
      (:upstream-tier upstream) (assoc :upstream-tier (:upstream-tier upstream))
      (seq (:upstream-commits upstream)) (assoc :upstream-commits (:upstream-commits upstream))
      (seq (:upstream-ast upstream)) (assoc :upstream-ast (:upstream-ast upstream))
      (seq hints) (assoc :authoring-hints hints))))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage 2 — Materiality Router & Interpretive Synthesis

(defn classify-materiality
  "Classifies a Stage 1 evidence packet into:
   - :global-release
   - :runtime-or-superficial
   - :additive-regen
   - :substantive"
  [evidence]
  (let [contracts   (:contracts evidence)
        breaking?   (boolean (seq (:breaking contracts)))
        additive-c? (boolean (seq (:additive contracts)))
        bind        (:bindings evidence)
        bind-any?   (boolean (or (seq (:added bind))
                                 (seq (:removed bind))
                                 (pos? (or (:modified-count bind) 0))))
        disc        (:discovery evidence)
        disc-api?   (boolean (or (seq (:added-ops disc))
                                 (seq (:removed-ops disc))))
        kondo-new?  (= :added (get-in evidence [:clj-kondo-export :status]))
        hw?         (boolean (seq (:handwritten-files evidence)))
        deps?       (boolean (seq (:deps-diff evidence)))
        up-tier     (:upstream-tier evidence)]
    (cond
      (:global? evidence)
      :global-release

      (and (not deps?)
           (not hw?)
           (not breaking?)
           (not additive-c?)
           (not kondo-new?)
           (not disc-api?)
           (not bind-any?)
           (not= :interpret up-tier))
      :runtime-or-superficial

      (and (not deps?)
           (not hw?)
           (not breaking?)
           (not= :interpret up-tier)
           (or bind-any?
               additive-c?
               kondo-new?
               disc-api?
               (= :regenerate up-tier)))
      :additive-regen

      :else
      :substantive)))

(defn- format-sdk-line
  [{:keys [sdk-artifact sdk-version prev-sdk-version sdk-changed?]}]
  (cond
    (and sdk-changed? sdk-artifact prev-sdk-version sdk-version)
    (str "- Upstream SDK: `" sdk-artifact "` `" prev-sdk-version "` -> `" sdk-version "`")

    (and sdk-artifact sdk-version)
    (str "- Upstream SDK unchanged (`" sdk-artifact "` `" sdk-version "`).")

    sdk-version
    (str "- Upstream SDK: `" sdk-version "`.")

    :else nil))

(defn- format-runtime-line
  [{:keys [global-changed? next-global-version global-summaries]}]
  (when (and global-changed? next-global-version)
    (let [latest-summary (some-> (last global-summaries) :summary)]
      (if (not (string/blank? latest-summary))
        (str "- Runtime: bumped `gcp.global` to `" next-global-version "` — "
             (string/replace latest-summary #"\.+$" "")
             " ([global changelog](../global/CHANGELOG.md)).")
        (str "- Runtime: bumped `gcp.global` to `" next-global-version "` ([global changelog](../global/CHANGELOG.md)).")))))

(defn render-runtime-or-superficial
  "Renders a concise 1-2 line consumer entry for runtime-only or superficial SDK bumps."
  [evidence]
  (let [sdk-line (if (and (:sdk-changed? evidence) (:sdk-artifact evidence) (:prev-sdk-version evidence))
                   (str "- Upstream SDK: `" (:sdk-artifact evidence) "` `" (:prev-sdk-version evidence)
                        "` -> `" (:sdk-version evidence) "` (no Clojure API changes).")
                   (format-sdk-line evidence))
        rt-line  (format-runtime-line evidence)
        lines    (cond-> []
                   sdk-line (conj sdk-line)
                   rt-line  (conj rt-line)
                   (and (nil? sdk-line) (nil? rt-line))
                   (conj "- No user-visible API changes."))]
    (string/join "\n" lines)))

(defn render-structured-draft
  "Deterministic offline fallback for substantive/additive drafts when LLM synthesis
   is disabled (`:use-llm? false`). Produces zero raw git SHAs or `- Tier:` lines."
  [evidence]
  (let [sdk-line  (format-sdk-line evidence)
        rt-line   (format-runtime-line evidence)
        breaking  (get-in evidence [:contracts :breaking])
        additive  (get-in evidence [:contracts :additive])
        deps-add  (get-in evidence [:deps-diff :added])
        deps-rem  (get-in evidence [:deps-diff :removed])
        deps-chg  (get-in evidence [:deps-diff :changed])
        kondo     (:clj-kondo-export evidence)
        disc      (:discovery evidence)
        bind      (:bindings evidence)
        hw        (:handwritten-files evidence)
        migs      (:mechanical-migrations evidence)
        brk-lines (for [b breaking]
                    (str "- `" (:op b) "` (" (name (:kind b)) ")."))
        add-lines (cond-> []
                    (seq deps-add)
                    (into (for [[coord spec] deps-add]
                            (str "- Added dependency `" coord "` `" (or (:mvn/version spec) (pr-str spec)) "`.")))
                    (= :added (:status kondo))
                    (conj "- Added `clj-kondo` type/arity export metadata.")
                    (seq (:added-ops disc))
                    (conj (str "- Added discovery metadata for " (count (:added-ops disc)) " operation(s)."))
                    (seq (:added bind))
                    (conj (str "- Added " (count (:added bind)) " generated binding namespace(s)."))
                    (seq (filter #(= :added-op (:kind %)) additive))
                    (conj (str "- Added " (count (filter #(= :added-op (:kind %)) additive)) " facade operation(s).")))
        chg-lines (cond-> []
                    (seq deps-chg)
                    (into (for [[coord {:keys [old new]}] deps-chg]
                            (str "- Updated dependency `" coord "` from `" (or (:mvn/version old) (pr-str old))
                                 "` to `" (or (:mvn/version new) (pr-str new)) "`.")))
                    (seq deps-rem)
                    (into (for [[coord _] deps-rem]
                            (str "- Removed dependency `" coord "`.")))
                    (some #{:centralized-execute} migs)
                    (conj "- Routed facade execution through shared `gcp.global/execute!` (`gcp.global/-execute!`).")
                    (pos? (or (:modified-count bind) 0))
                    (conj (str "- Regenerated " (:modified-count bind) " binding namespace(s)."))
                    (and (empty? migs) (seq hw))
                    (conj (str "- Updated " (string/join ", " (map #(str "`" % "`") (take 6 hw))) "."))
                    (and (seq hw) (some #{:centralized-execute} migs)
                         (seq (remove #(string/ends-with? % "/core.clj") hw)))
                    (conj (str "- Updated "
                               (string/join ", "
                                            (map #(str "`" % "`")
                                                 (take 6 (remove #(string/ends-with? % "/core.clj") hw))))
                               ".")))
        meta-lines (cond-> []
                     sdk-line (conj sdk-line)
                     rt-line  (conj rt-line))
        parts      (cond-> []
                     (seq meta-lines) (conj (string/join "\n" meta-lines))
                     (seq brk-lines)  (conj (str "### Breaking\n" (string/join "\n" brk-lines)))
                     (seq add-lines)  (conj (str "### Added\n" (string/join "\n" add-lines)))
                     (seq chg-lines)  (conj (str "### Changed\n" (string/join "\n" chg-lines))))]
    (if (seq parts)
      (string/join "\n\n" parts)
      "- No user-visible API changes.")))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage 3 — Deterministic Changelog Lint (next-version scoped)

(defn lint-section
  "Validates a single version section body against consumer quality rules and
   optional Stage 1 `evidence` coherence checks."
  [section-body & [{:keys [evidence ignore-draft?]
                    :or   {ignore-draft? false}}]]
  (let [body       (or section-body "")
        violations (atom [])
        add!       (fn [rule msg]
                     (swap! violations conj {:rule rule :message msg}))]
    (when (and (not ignore-draft?)
               (string/includes? body draft-marker))
      (add! :unresolved-draft (str "Contains unresolved draft marker " draft-marker ".")))
    (when (or (string/blank? body)
              (not (re-find #"(?m)^\s*-\s+\S" body)))
      (add! :empty-section "Section must contain at least one non-empty markdown bullet."))
    (when-let [m (re-find #"(?m)^\s*-\s+[0-9a-f]{7,40}\s+" body)]
      (add! :raw-commit-sha (str "Contains raw git commit SHA bullet: " (string/trim m))))
    (when (re-find #"(?i)\bWIP\b" body)
      (add! :wip-noise "Contains WIP marker."))
    (when (re-find #"(?m)^\s*-\s+Tier:\s+" body)
      (add! :internal-tier-jargon "Contains internal `- Tier:` metadata line."))
    (when (re-find #"(?m)^\s*-\s+Maintenance release\.?\s*$" body)
      (add! :opaque-maintenance-stub "Contains opaque `- Maintenance release.` stub."))
    (when evidence
      (when (and (:global? evidence)
                 (string/blank? (extract-summary-from-section body)))
        (add! :missing-global-summary "Global changelog entry must include `<!-- SUMMARY: ... -->`."))
      (when (and (seq (get-in evidence [:contracts :breaking]))
                 (not (re-find #"(?m)^###\s+Breaking\b" body)))
        (add! :missing-breaking-section "Breaking contract delta detected but no `### Breaking` heading found."))
      (when (and (:global-changed? evidence)
                 (:next-global-version evidence)
                 (not (or (string/includes? body (:next-global-version evidence))
                          (string/includes? body "global/CHANGELOG.md"))))
        (add! :missing-global-ref
              (str "Expected mention of gcp.global `" (:next-global-version evidence) "` or link to `global/CHANGELOG.md`.")))
      (doseq [coord (concat (keys (get-in evidence [:deps-diff :added]))
                            (keys (get-in evidence [:deps-diff :removed])))]
        (let [dep-name (name coord)]
          (when-not (string/includes? body dep-name)
            (add! :missing-dep-mention
                  (str "Expected mention of changed dependency `" coord "`."))))))
    {:ok?        (empty? @violations)
     :violations @violations}))

#!----------------------------------------------------------------------------------------------------------------------
#! Cached LLM Interpretive Synthesizer

(defn- build-synthesis-prompt
  [evidence materiality feedback]
  (let [is-global? (:global? evidence)
        prompt-ev  (dissoc evidence :prev-tag)]
    (str "Write a concise, consumer-facing CHANGELOG.md section body in Markdown for Clojure library `"
         (:package evidence) "` version `" (:next-version evidence) "`.\n\n"
         "Rules:\n"
         "- Output ONLY the body below `## <version> (<date>)`. Do NOT include an H1/H2 heading or wrap the output in code fences.\n"
         "- Audience: Clojure developers deciding whether to bump this dependency in `deps.edn`.\n"
         "- Be crisp and proportionate: merge related changes, avoid filler, omit empty headings.\n"
         "- Use ONLY these optional Keep a Changelog headings when they have real bullets: `### Breaking`, `### Added`, `### Changed`, `### Fixed`.\n"
         "- Ground every claim strictly in the net diff and evidence below. Commit messages in `:authoring-hints` are secondary context — if something was added and reverted in the same cycle (e.g. intermediate multi-arity facades replaced back by `[& args]`), DO NOT mention it.\n"
         "- NEVER emit git commit SHAs, `WIP`, `- Tier:`, `- Maintenance release.`, or internal CI/build-gate/release-script chatter.\n"
         (if is-global?
           (str "- REQUIRED FIRST LINE: `<!-- SUMMARY: <single crisp sentence <= 140 chars summarizing this gcp.global release> -->`\n"
                "- Follow with a blank line and 3–7 tight Clojure-consumer bullets grouped under relevant headings.\n")
           (str "- Start with concise metadata bullets before headings:\n"
                "  1. Upstream SDK status (unchanged `<artifact>` `<ver>`, or `<prev>` -> `<ver>`).\n"
                (when (:global-changed? evidence)
                  (str "  2. Runtime: bumped `gcp.global` to `" (:next-global-version evidence)
                       "` ([global changelog](../global/CHANGELOG.md)). Do NOT re-list all gcp.global changes in detail here.\n"))
                "- Follow with ONLY this package's net user-visible changes (2–6 tight bullets max under relevant headings).\n"
                (when (seq (get-in evidence [:deps-diff :added]))
                  "- Explicitly name every added/removed dependency coordinate from `:deps-diff`.\n")
                (when (seq (get-in evidence [:contracts :breaking]))
                  "- Include a `### Breaking` section for breaking contract changes.\n")))
         "\nMateriality: " (name materiality) "\n\n"
         "Evidence packet (EDN):\n"
         (pr-str (dissoc prompt-ev :code-diff))
         (when-let [d (:code-diff evidence)]
           (str "\n\nNet handwritten diff (`" (or (:prev-tag evidence) "initial") "..HEAD`):\n```diff\n" d "\n```"))
         (when (seq feedback)
           (str "\n\nPrevious draft failed lint checks. Fix all of these issues:\n"
                (string/join "\n" (map #(str "- " (:rule %) ": " (:message %)) feedback))
                "\n")))))

(defn- strip-llm-wrappers
  [text]
  (let [trimmed (string/trim (or text ""))
        unfenced (if-let [[_ inner] (re-find #"(?s)^```(?:markdown|md)?\s*\r?\n(.*?)\r?\n```$" trimmed)]
                   (string/trim inner)
                   trimmed)]
    ;; Strip accidental leading ## <version> heading
    (string/trim
      (string/replace unfenced #"(?m)^##\s+[^\n]+\r?\n+" ""))))

(defn- call-llm-cached
  [client model pkg-key prompt]
  (let [canonical {:op             :changelog-synthesize
                   :prompt-version changelog-prompt-version
                   :model          model
                   :input          prompt}]
    (doc-cache/with-cache
      canonical
      #(genai/generate-content client model prompt nil)
      {:pkg-key pkg-key
       :valid?  (fn [resp]
                  (and (doc-cache/success-response? resp)
                       (not (string/blank? (doc-tr/extract-response-text resp)))))})))

(defn synthesize-section-llm
  "Synthesizes a focused changelog section body via cached Gemini call, retrying once
   with concrete lint feedback if the first output fails `lint-section`."
  [evidence & [{:keys [model client materiality]}]]
  (let [mat    (or materiality (classify-materiality evidence))
        mdl    (or model (if (= :additive-regen mat)
                           doc-tr/batch-model
                           doc-tr/escalation-model))
        cli    (or client (genai/client))
        prompt1 (build-synthesis-prompt evidence mat nil)
        resp1   (call-llm-cached cli mdl (:pkg-key evidence) prompt1)
        body1   (strip-llm-wrappers (doc-tr/extract-response-text resp1))
        lint1   (lint-section body1 {:evidence evidence :ignore-draft? true})]
    (if (:ok? lint1)
      {:body body1 :model mdl :attempts 1 :lint lint1}
      (let [prompt2 (build-synthesis-prompt evidence mat (:violations lint1))
            resp2   (call-llm-cached cli mdl (:pkg-key evidence) prompt2)
            body2   (strip-llm-wrappers (doc-tr/extract-response-text resp2))
            lint2   (lint-section body2 {:evidence evidence :ignore-draft? true})]
        {:body body2 :model mdl :attempts 2 :lint lint2 :first-violations (:violations lint1)}))))

#!----------------------------------------------------------------------------------------------------------------------
#! Section assembly & file management

(defn render-section
  "Renders a Keep a Changelog section string for a single release.
   Accepts either `:body` (preferred v2 path) or legacy keys."
  [{:keys [version date body sdk-artifact sdk-version prev-sdk-version
           upstream-commits local-commits draft?]}]
  (let [heading (str "## " version " (" date ")")
        eff-body (if (some? body)
                   (string/trim body)
                   (let [sdk-line (cond
                                    (and sdk-artifact prev-sdk-version sdk-version
                                         (not= prev-sdk-version sdk-version))
                                    (str "- Upstream SDK: `" sdk-artifact "` `" prev-sdk-version "` -> `" sdk-version "`")

                                    (and sdk-artifact sdk-version)
                                    (str "- Upstream SDK: `" sdk-artifact "` `" sdk-version "`")

                                    sdk-version
                                    (str "- Upstream SDK: `" sdk-version "`")

                                    :else nil)
                         lines (cond-> []
                                 sdk-line (conj sdk-line)
                                 (seq upstream-commits)
                                 (into (cons "- Upstream changes:"
                                             (map #(str "  - " (if (map? %)
                                                                 (or (:subject %) (:message %) (pr-str %))
                                                                 %))
                                                  (take 20 upstream-commits))))
                                 (seq local-commits)
                                 (into (map #(str "- " %) local-commits))
                                 (and (empty? local-commits) (empty? upstream-commits))
                                 (conj "- No user-visible API changes."))]
                     (string/join "\n" lines)))]
    (if draft?
      (str heading "\n\n" draft-marker "\n\n" eff-body "\n")
      (str heading "\n\n" eff-body "\n"))))

(defn- clean-replace-or-prepend
  [existing version section overwrite-section?]
  (let [header "# Changelog\n\n"]
    (cond
      (string/blank? existing)
      (str header section)

      (has-version-heading? existing version)
      (if overwrite-section?
        (let [pat (re-pattern (str "(?ms)^##\\s+" (Pattern/quote (str version))
                                   "(?:\\s[^\\n]*)?\\r?\\n.*?(?=^##\\s|\\z)"))
              m   (re-matcher pat existing)]
          (if (.find m)
            (str (subs existing 0 (.start m))
                 section "\n"
                 (subs existing (.end m)))
            existing))
        existing)

      :else
      (let [m (re-matcher #"(?m)^#\s+Changelog\s*\r?\n+" existing)]
        (if (.find m)
          (let [split (.end m)]
            (str (subs existing 0 split)
                 section "\n"
                 (subs existing split)))
          (str header section "\n" existing))))))

#!----------------------------------------------------------------------------------------------------------------------
#! Release-gate validation

(defn changelog-status
  "Evaluates packages/<pkg>/CHANGELOG.md readiness for `next-version` (defaulting
   to `compute-next-version`). Lints strictly the `next-version` section so legacy
   backfilled entries never block future releases."
  ([pkg-or-key]
   (changelog-status pkg-or-key (compute-next-version pkg-or-key)))
  ([pkg-or-key next-version]
   (changelog-status pkg-or-key next-version nil))
  ([pkg-or-key next-version {:keys [evidence]}]
   (let [pkg      (as-pkg pkg-or-key)
         ^File f  (changelog-file pkg)
         exists?  (.exists f)
         content  (when exists? (slurp f))
         has-ver? (when (and exists? next-version)
                    (boolean (has-version-heading? content next-version)))
         sec-body (when (and exists? has-ver?)
                    (extract-version-section content next-version))
         draft?   (when (and exists? has-ver?)
                    (boolean (unresolved-draft? content next-version)))
         lint-res (when (and exists? has-ver?)
                    (lint-section sec-body (cond-> {:ignore-draft? true}
                                             evidence (assoc :evidence evidence))))
         lint-ok? (if lint-res (:ok? lint-res) true)
         ready?   (boolean (and exists? has-ver? (not draft?) lint-ok?))]
     (cond-> {:file    (.getPath f)
              :exists? exists?
              :ready?  ready?}
       next-version (assoc :version next-version
                           :has-version? (boolean has-ver?)
                           :unresolved-draft? (boolean draft?))
       (seq (:violations lint-res)) (assoc :lint-violations (:violations lint-res))))))

(defn assert-changelog-ready!
  "Throws actionable ex-info if packages/<pkg>/CHANGELOG.md is missing, lacks a heading
   for `next-version`, contains an unresolved draft marker, or fails next-version lint."
  ([pkg-or-key]
   (assert-changelog-ready! pkg-or-key (compute-next-version pkg-or-key) nil))
  ([pkg-or-key next-version]
   (assert-changelog-ready! pkg-or-key next-version nil))
  ([pkg-or-key next-version opts]
   (let [pkg     (as-pkg pkg-or-key)
         st      (changelog-status pkg next-version opts)
         pkg-key (or (pkg-key-for pkg) (:name pkg))]
     (cond
       (not (:exists? st))
       (throw (ex-info (str "Missing CHANGELOG.md for " (:name pkg)
                            ". Run (gcp.dev.pkg.changelog/draft! " (pr-str pkg-key) ").")
                       (assoc st :package (:name pkg) :reason :missing-changelog)))

       (not (:has-version? st))
       (throw (ex-info (str "CHANGELOG.md for " (:name pkg)
                            " is missing heading for version " next-version
                            ". Run (gcp.dev.pkg.changelog/draft! " (pr-str pkg-key) ").")
                       (assoc st :package (:name pkg) :reason :missing-changelog-version)))

       (:unresolved-draft? st)
       (throw (ex-info (str "CHANGELOG.md section " next-version " for " (:name pkg)
                            " still contains draft marker " draft-marker
                            ". Review the entry and call (gcp.dev.pkg.changelog/finalize-draft! "
                            (pr-str pkg-key) ") before releasing.")
                       (assoc st :package (:name pkg) :reason :unresolved-changelog-draft)))

       (seq (:lint-violations st))
       (throw (ex-info (str "CHANGELOG.md section " next-version " for " (:name pkg)
                            " failed lint: "
                            (string/join "; " (map :message (:lint-violations st))))
                       (assoc st :package (:name pkg) :reason :changelog-lint-failed)))

       :else st))))

#!----------------------------------------------------------------------------------------------------------------------
#! Public drafting, suite orchestration, finalization & backfill

(defn draft!
  "Collects Stage 1 net-delta evidence, routes by materiality, generates a focused
   consumer changelog entry, and prepends (or replaces with :overwrite-section? true)
   `## <version> (YYYY-MM-DD)` in packages/<pkg>/CHANGELOG.md."
  [pkg-or-key & [{:keys [version date prev-tag use-llm? model client draft? overwrite-section?]
                  :or   {use-llm? true overwrite-section? false}}]]
  (let [pkg         (as-pkg pkg-or-key)
        pkg-key     (pkg-key-for pkg)
        ^File f     (changelog-file pkg)
        today       (or date (str (LocalDate/now ZoneOffset/UTC)))
        evidence    (collect-release-evidence pkg (cond-> {}
                                                    version  (assoc :version version)
                                                    prev-tag (assoc :prev-tag prev-tag)))
        next-ver    (:next-version evidence)
        _           (when-not next-ver
                      (throw (ex-info (str "Could not determine next version for " (:name pkg))
                                      {:package (:name pkg)})))
        materiality (classify-materiality evidence)
        eff-draft?  (if (some? draft?)
                      (boolean draft?)
                      (if (= :runtime-or-superficial materiality)
                        (boolean (and (:global-changed? evidence)
                                      (empty? (:global-summaries evidence))))
                        true))
        synth       (cond
                      (= :runtime-or-superficial materiality)
                      {:body (render-runtime-or-superficial evidence)}

                      use-llm?
                      (synthesize-section-llm evidence {:model model
                                                        :client client
                                                        :materiality materiality})

                      :else
                      {:body (render-structured-draft evidence)})
        body        (:body synth)
        lint-res    (or (:lint synth)
                        (lint-section body {:evidence evidence :ignore-draft? true}))
        section     (render-section {:version next-ver
                                     :date    today
                                     :body    body
                                     :draft?  eff-draft?})
        existing    (when (.exists f) (slurp f))
        updated     (clean-replace-or-prepend existing next-ver section overwrite-section?)]
    (io/make-parents f)
    (spit f (str (string/trimr updated) "\n"))
    (cond-> {:package     (:name pkg)
             :pkg-key     pkg-key
             :file        (.getPath f)
             :version     next-ver
             :materiality materiality
             :draft?      eff-draft?
             :lint        lint-res
             :updated?    (not= existing updated)}
      (:model synth)    (assoc :model (:model synth))
      (:attempts synth) (assoc :attempts (:attempts synth)))))

(defn draft-all!
  "Drafts release entries across the suite: drafts `:global` first when
   `include-global?` is true and `gcp.global` needs deploy, then drafts all
   target wrapper packages."
  [& [{:keys [pkg-keys include-global? use-llm? overwrite-section? client]
       :or   {include-global? true use-llm? true overwrite-section? false}}]]
  (let [targets (or (seq pkg-keys) (active-wrapper-keys))
        opts    (cond-> {:use-llm?           use-llm?
                         :overwrite-section? overwrite-section?}
                  client (assoc :client client))
        g-res   (when (and include-global? (build-global/needs-deploy?))
                  (draft! :global opts))
        p-res   (into (sorted-map)
                      (map (fn [k] [k (draft! k opts)]))
                      targets)]
    (cond-> p-res
      g-res (assoc :global g-res))))

(defn finalize-draft!
  "Removes `draft-marker` from the `## <version>` section of packages/<pkg>/CHANGELOG.md,
   runs `lint-section` (with full Stage 1 coherence checks when `check-coherence?` is true),
   and writes the finalized file only when lint passes."
  [pkg-or-key & [{:keys [version check-coherence?]
                  :or   {check-coherence? true}}]]
  (let [pkg      (as-pkg pkg-or-key)
        pkg-key  (pkg-key-for pkg)
        ^File f  (changelog-file pkg)
        _        (when-not (.exists f)
                   (throw (ex-info (str "Missing CHANGELOG.md for " (:name pkg))
                                   {:package (:name pkg) :file (.getPath f)})))
        next-ver (or version (compute-next-version pkg))
        content  (slurp f)
        _        (when-not (has-version-heading? content next-ver)
                   (throw (ex-info (str "Missing section " next-ver " in " (.getPath f))
                                   {:package (:name pkg) :version next-ver})))
        pat      (re-pattern (str "(?ms)(^##\\s+" (Pattern/quote (str next-ver))
                                  "(?:\\s[^\\n]*)?\\r?\\n)(.*?)(?=^##\\s|\\z)"))
        m        (re-matcher pat content)
        _        (when-not (.find m)
                   (throw (ex-info (str "Could not isolate section " next-ver " in " (.getPath f))
                                   {:package (:name pkg) :version next-ver})))
        heading  (.group m 1)
        raw-body (.group m 2)
        cleaned  (-> raw-body
                     (string/replace (re-pattern (str "(?m)^" (Pattern/quote draft-marker) "\\s*\\r?\\n+")) "")
                     (string/replace draft-marker "")
                     string/trim)
        evidence (when check-coherence?
                   (collect-release-evidence pkg {:version next-ver}))
        lint-res (lint-section cleaned (cond-> {}
                                         evidence (assoc :evidence evidence)))]
    (when-not (:ok? lint-res)
      (throw (ex-info (str "Cannot finalize CHANGELOG.md section " next-ver " for " (:name pkg)
                           ": " (string/join "; " (map :message (:violations lint-res))))
                      {:package    (:name pkg)
                       :pkg-key    pkg-key
                       :version    next-ver
                       :violations (:violations lint-res)
                       :reason     :changelog-lint-failed})))
    (let [tail    (subs content (.end m))
          updated (str (subs content 0 (.start m))
                       heading "\n" cleaned
                       (if (string/blank? tail) "\n" (str "\n\n" tail)))]
      (spit f (str (string/trimr updated) "\n"))
      {:package  (:name pkg)
       :pkg-key  pkg-key
       :file     (.getPath f)
       :version  next-ver
       :updated? (not= content updated)
       :ready?   true})))

(defn backfill!
  "Generates an initial packages/<pkg>/CHANGELOG.md from existing git release tags
   and commit history. Skips existing CHANGELOG.md unless :overwrite? true."
  [pkg-or-key & [{:keys [overwrite?] :or {overwrite? false}}]]
  (let [pkg     (as-pkg pkg-or-key)
        ^File f (changelog-file pkg)]
    (if (and (.exists f) (not overwrite?))
      {:package  (:name pkg)
       :file     (.getPath f)
       :skipped? true
       :reason   :already-exists}
      (let [tags    (package-tags pkg)
            sdk-art (sdk-coordinate pkg)
            pairs   (map-indexed
                      (fn [idx cur]
                        (let [prev (nth tags (inc idx) nil)]
                          {:cur cur :prev prev}))
                      tags)
            sections (if (seq pairs)
                       (mapv (fn [{:keys [cur prev]}]
                               (let [loc (local-commits-between pkg (:tag prev) (:tag cur))
                                     loc (if (and (empty? loc) (nil? prev))
                                           ["Initial release."]
                                           loc)]
                                 (render-section
                                   {:version          (:version cur)
                                    :date             (:date cur)
                                    :sdk-artifact     sdk-art
                                    :sdk-version      (sdk-version-from-wrapper-version (:version cur))
                                    :prev-sdk-version (some-> prev :version sdk-version-from-wrapper-version)
                                    :local-commits    loc
                                    :draft?           false})))
                             pairs)
                       (let [ver (or (compute-next-version pkg) "0.0.0.0")]
                         [(render-section
                            {:version       ver
                             :date          (str (LocalDate/now ZoneOffset/UTC))
                             :sdk-artifact  sdk-art
                             :sdk-version   (sdk-version-from-wrapper-version ver)
                             :local-commits ["Initial changelog entry."]
                             :draft?        false})]))
            content  (str "# Changelog\n\n"
                          (string/join "\n" sections))]
        (io/make-parents f)
        (spit f (str (string/trimr content) "\n"))
        {:package  (:name pkg)
         :file     (.getPath f)
         :tags     (count tags)
         :skipped? false}))))

(defn backfill-all!
  "Runs `backfill!` across all active releaseable wrapper packages."
  [& [{:keys [pkg-keys overwrite?] :or {overwrite? false}}]]
  (let [targets (or (seq pkg-keys) (active-wrapper-keys))]
    (into (sorted-map)
          (map (fn [k] [k (backfill! k {:overwrite? overwrite?})]))
          targets)))
