(ns gcp.dev.pkg.changelog
  "Per-package CHANGELOG.md drafting, backfill, and release-gate validation.

   Uses Keep a Changelog headings (`## <wrapper-version> (YYYY-MM-DD)`) under
   `packages/<pkg>/CHANGELOG.md` (package root only; not bundled in JARs)."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.string :as string]
    [gcp.dev.pkg.git :as git]
    [gcp.dev.pkg.layout :as layout]
    [gcp.dev.pkg.registry :as reg]
    [gcp.dev.pkg.sync :as sync]
    [gcp.dev.util :as u])
  (:import
    (java.io File)
    (java.time LocalDate ZoneOffset)
    (java.util.regex Pattern)))

(def draft-marker "<!-- DRAFT: REVIEW BEFORE RELEASE -->")

(def ^:private default-excluded-packages
  #{:vertexai :monitoring})

(defn- support-package-keys
  []
  (into #{} (mapcat :support-packages (vals (reg/packages)))))

(defn- as-pkg
  [pkg-or-key]
  (if (map? pkg-or-key)
    pkg-or-key
    (or (get (reg/packages) pkg-or-key)
        (throw (ex-info (str "Unknown package key: " (pr-str pkg-or-key))
                        {:package pkg-or-key})))))

(defn- pkg-key-for
  [pkg]
  (some (fn [[k v]] (when (= (:name v) (:name pkg)) k))
        (reg/packages)))

(defn ^File changelog-file
  "Returns packages/<pkg>/CHANGELOG.md."
  [pkg]
  (io/file (:package-root pkg) "CHANGELOG.md"))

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

(defn unresolved-draft?
  "Returns true when the `## <version>` section still contains `draft-marker`."
  [content version]
  (boolean
    (some-> (extract-version-section content version)
            (string/includes? draft-marker))))

(defn changelog-status
  "Evaluates packages/<pkg>/CHANGELOG.md readiness for `next-version`."
  [pkg next-version]
  (let [^File f    (changelog-file pkg)
        exists?    (.exists f)
        content    (when exists? (slurp f))
        has-ver?   (when (and exists? next-version)
                     (boolean (has-version-heading? content next-version)))
        draft?     (when (and exists? has-ver?)
                     (boolean (unresolved-draft? content next-version)))
        ready?     (boolean (and exists? has-ver? (not draft?)))]
    (cond-> {:file    (.getPath f)
             :exists? exists?
             :ready?  ready?}
      next-version (assoc :version next-version
                          :has-version? (boolean has-ver?)
                          :unresolved-draft? (boolean draft?)))))

(defn assert-changelog-ready!
  "Throws actionable ex-info if packages/<pkg>/CHANGELOG.md is missing, lacks a heading
   for `next-version`, or still contains an unresolved draft marker."
  [pkg next-version]
  (let [st      (changelog-status pkg next-version)
        pkg-key (or (pkg-key-for pkg) (:name pkg))]
    (cond
      (not (:exists? st))
      (throw (ex-info (str "Missing CHANGELOG.md for " (:name pkg)
                           ". Run (gcp.dev.pkg.changelog/backfill! " (pr-str pkg-key) ")"
                           " or (gcp.dev.pkg.changelog/draft! " (pr-str pkg-key) ").")
                      (assoc st :package (:name pkg) :reason :missing-changelog)))

      (not (:has-version? st))
      (throw (ex-info (str "CHANGELOG.md for " (:name pkg)
                           " is missing heading for version " next-version
                           ". Run (gcp.dev.pkg.changelog/draft! " (pr-str pkg-key) ").")
                      (assoc st :package (:name pkg) :reason :missing-changelog-version)))

      (:unresolved-draft? st)
      (throw (ex-info (str "CHANGELOG.md section " next-version " for " (:name pkg)
                           " still contains draft marker " draft-marker
                           ". Review the entry and remove the marker before releasing.")
                      (assoc st :package (:name pkg) :reason :unresolved-changelog-draft)))

      :else st)))

(defn sdk-version-from-wrapper-version
  "Extracts the first 3 dot-separated segments (e.g. \"3.101.0.1\" -> \"3.101.0\")."
  [ver]
  (when (string? ver)
    (let [parts (string/split ver #"\.")]
      (if (>= (count parts) 3)
        (string/join "." (take 3 parts))
        ver))))

(defn package-tags
  "Lists existing git release tags for `pkg` newest-first as [{:tag :version :date}]."
  [pkg]
  (let [repo-root (u/get-gcp-repo-root)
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
  [pkg from-ref to-ref]
  (let [repo-root (u/get-gcp-repo-root)
        rel-dir   (u/relative-path repo-root (:package-root pkg))
        range-arg (if from-ref
                    (str from-ref ".." (or to-ref "HEAD"))
                    (or to-ref "HEAD"))
        out       (try
                    (git/run-git-quiet repo-root
                                       "log" range-arg
                                       "--no-merges"
                                       "--format=%h %s"
                                       "--" rel-dir)
                    (catch Exception _ nil))]
    (if (string/blank? out)
      []
      (->> (string/split-lines out)
           (map string/trim)
           (remove string/blank?)
           vec))))

(defn- sdk-coordinate
  [pkg]
  (let [org (:googleapis/mvn-org pkg)
        art (:googleapis/mvn-artifact pkg)]
    (when (and org art)
      (str org "/" art))))

(defn render-section
  "Renders a Keep a Changelog section string for a single wrapper release."
  [{:keys [version date sdk-artifact sdk-version prev-sdk-version tier
           upstream-commits local-commits draft?]}]
  (let [sdk-line (cond
                   (and sdk-artifact prev-sdk-version sdk-version
                        (not= prev-sdk-version sdk-version))
                   (str "- Upstream SDK: `" sdk-artifact "` `" prev-sdk-version "` -> `" sdk-version "`")

                   (and sdk-artifact sdk-version)
                   (str "- Upstream SDK: `" sdk-artifact "` `" sdk-version "`")

                   sdk-version
                   (str "- Upstream SDK: `" sdk-version "`")

                   :else nil)
        lines (cond-> [(str "## " version " (" date ")")]
                draft?
                (into ["" draft-marker])

                true
                (conj "")

                sdk-line
                (conj sdk-line)

                tier
                (conj (str "- Tier: `" (pr-str tier) "`"))

                (seq upstream-commits)
                (into (cons "- Upstream changes:"
                            (map #(str "  - " (if (map? %)
                                                (or (:subject %) (:message %) (pr-str %))
                                                %))
                                 (take 20 upstream-commits))))

                (seq local-commits)
                (into (map #(str "- " %) local-commits))

                (and (empty? local-commits) (empty? upstream-commits))
                (conj "- Maintenance release."))]
    (str (string/join "\n" lines) "\n")))

(defn- compute-next-version
  [pkg]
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
        (str sdk-ver ".0")))))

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

(defn draft!
  "Prepends (or replaces with :overwrite-section? true) a `## <version> (YYYY-MM-DD)` entry
   in packages/<pkg>/CHANGELOG.md using 3-tier handoff signals and local git commits since
   the latest release tag."
  [pkg-or-key & [{:keys [version date tier draft? overwrite-section?]
                  :or   {overwrite-section? false}}]]
  (let [pkg          (as-pkg pkg-or-key)
        ^File f      (changelog-file pkg)
        next-ver     (or version (compute-next-version pkg))
        _            (when-not next-ver
                       (throw (ex-info (str "Could not determine next version for " (:name pkg))
                                       {:package (:name pkg)})))
        today        (or date (str (LocalDate/now ZoneOffset/UTC)))
        tags         (package-tags pkg)
        latest-tag   (first tags)
        sdk-art      (sdk-coordinate pkg)
        sdk-ver      (sdk-version-from-wrapper-version next-ver)
        prev-sdk-ver (some-> latest-tag :version sdk-version-from-wrapper-version)
        sdk-changed? (and prev-sdk-ver (not= prev-sdk-ver sdk-ver))
        handoff      (when sdk-changed?
                       (try (sync/handoff pkg) (catch Exception _ nil)))
        eff-tier     (or tier (:tier handoff) :superficial)
        eff-draft?   (if (some? draft?)
                       (boolean draft?)
                       (= eff-tier :interpret))
        up-commits   (when (map? handoff) (:commits handoff))
        loc-commits  (local-commits-between pkg (:tag latest-tag) "HEAD")
        section      (render-section {:version          next-ver
                                      :date             today
                                      :sdk-artifact     sdk-art
                                      :sdk-version      sdk-ver
                                      :prev-sdk-version prev-sdk-ver
                                      :tier             eff-tier
                                      :upstream-commits up-commits
                                      :local-commits    loc-commits
                                      :draft?           eff-draft?})
        existing     (when (.exists f) (slurp f))
        updated      (clean-replace-or-prepend existing next-ver section overwrite-section?)]
    (io/make-parents f)
    (spit f (str (string/trimr updated) "\n"))
    {:package  (:name pkg)
     :file     (.getPath f)
     :version  next-ver
     :tier     eff-tier
     :draft?   eff-draft?
     :updated? (not= existing updated)}))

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
  (let [excluded (into default-excluded-packages (support-package-keys))
        targets  (or (seq pkg-keys)
                     (->> (reg/packages)
                          (keep (fn [[k pkg]]
                                  (when (and (not (contains? excluded k))
                                             (:lib pkg)
                                             (:googleapis/mvn-org pkg)
                                             (:googleapis/mvn-artifact pkg)
                                             (.exists (io/file (:package-root pkg) "deps.edn")))
                                    k)))
                          sort
                          vec))]
    (into (sorted-map)
          (map (fn [k] [k (backfill! k {:overwrite? overwrite?})]))
          targets)))
