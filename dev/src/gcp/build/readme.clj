(ns gcp.build.readme
  "Deterministic upstream link metadata, root README.md package table sync,
   and dual-role per-package README.md projection from resources/gcp/<pkg>/README.md."
  (:require
    [clojure.java.io :as io]
    [clojure.string :as string]
    [gcp.dev.pkg :as p]
    [gcp.dev.pkg.layout :as layout]
    [gcp.dev.pkg.sync :as sync])
  (:import
    (java.io File)))

(def ^:private table-start-marker "<!-- PACKAGES-TABLE:START -->")
(def ^:private table-end-marker "<!-- PACKAGES-TABLE:END -->")
(def ^:private default-excluded #{:vertexai :monitoring})
(def ^:private repo-blob-base "https://github.com/pkpkpk/gcp/blob/main/")

(defn- compact-map
  [m]
  (reduce-kv (fn [acc k v]
               (if (nil? v) acc (assoc acc k v)))
             {}
             m))

(defn ^File root-readme-file []
  (io/file layout/gcp-repo-root "README.md"))

(defn pkg-dir-name
  [pkg]
  (.getName ^File (:package-root pkg)))

(defn ^File classpath-readme-file
  [pkg-or-key]
  (let [pkg (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        dir (pkg-dir-name pkg)]
    (io/file (:package-root pkg) "resources" "gcp" dir "README.md")))

(defn ^File package-readme-file
  [pkg-or-key]
  (let [pkg (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))]
    (io/file (:package-root pkg) "README.md")))

(defn- support-package-keys []
  (into #{} (mapcat :support-packages (vals (p/packages)))))

(defn active-package-keys []
  (let [excluded (into default-excluded (support-package-keys))]
    (->> (keys (p/packages))
         (remove excluded)
         sort
         vec)))

(defn readme-table-package-keys []
  (->> (active-package-keys)
       (remove #(:readme-hidden? (p/as-pkg %)))
       vec))

(defn- resolve-subdir
  [pkg repo]
  (or (:googleapis/git-upstream-subdir pkg)
      (:googleapis/git-repo-root pkg)
      (when (and (= "google-api-java-client-services" repo)
                 (seq (:include pkg)))
        (string/replace (first (:include pkg)) #"^/" ""))))

(defn upstream-info
  "Joins registered gcp.dev.packages.* config with dev/state/<pkg>/manifest.edn
   to build an immutable GitHub upstream link descriptor.
   Omits absent/nil keys."
  [pkg-or-key]
  (let [pkg      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        manifest (sync/load-manifest pkg)
        org      (or (:googleapis/git-org pkg) "googleapis")
        repo     (or (:googleapis/git-repo manifest)
                     (:googleapis/git-repo pkg))
        subdir   (resolve-subdir pkg repo)
        tag      (:googleapis/git-tag manifest)
        sha      (:googleapis/git-sha manifest)
        artifact (or (:googleapis/mvn-artifact manifest)
                     (:googleapis/mvn-artifact pkg))
        release  (:googleapis/mvn-release manifest)
        url      (when (and repo sha)
                   (str "https://github.com/" org "/" repo "/tree/" sha
                        (when (and subdir (not (string/blank? subdir)))
                          (str "/" subdir))))
        label    (when (and artifact release)
                   (str artifact "@" release))
        supports (when (seq (:support-packages pkg))
                   (->> (:support-packages pkg)
                        (mapv upstream-info)
                        (filterv :url)))]
    (compact-map
      {:org      org
       :repo     repo
       :subdir   (when (and subdir (not (string/blank? subdir))) subdir)
       :tag      tag
       :sha      sha
       :artifact artifact
       :release  release
       :url      url
       :label    label
       :support  (when (seq supports) supports)})))

(defn- format-upstream-cell
  [info]
  (if-let [url (:url info)]
    (str "[`" (or (:label info) (:repo info)) "`](" url ")")
    "—"))

(defn- ns-source-rel
  [pkg ns-sym]
  (str "packages/" (pkg-dir-name pkg) "/src/main/"
       (string/replace (string/replace (name ns-sym) "-" "_") "." "/")
       ".clj"))

(defn- facade-link-label
  [pkg-name-str ns-sym]
  (let [s (name ns-sym)]
    (cond
      (= s pkg-name-str) s
      (string/starts-with? s (str pkg-name-str "."))
      (subs s (count pkg-name-str))
      :else s)))

(defn- facade-ns-list
  [pkg]
  (let [pkg-name-str (name (:name pkg))
        dir          (pkg-dir-name pkg)
        declared     (map :facade-ns (:facades pkg))
        ;; For manual multi-namespace packages like gcp.genai, list every public facade under src/main/gcp/<pkg>/
        manual-sub   (when (some #(= false (:generated? %)) (:facades pkg))
                       (let [^File sub (io/file (:package-root pkg) "src/main/gcp" (string/replace dir "-" "_"))]
                         (when (.isDirectory sub)
                           (->> (.listFiles sub)
                                (filter #(and (.isFile ^File %)
                                              (string/ends-with? (.getName ^File %) ".clj")
                                              (not= "core.clj" (.getName ^File %))))
                                (map (fn [^File f]
                                       (let [base (subs (.getName f) 0 (- (count (.getName f)) 4))]
                                         (symbol (str pkg-name-str "." (string/replace base "_" "-"))))))
                                sort))))
        aux-ns       (let [aux-sym  (symbol (str pkg-name-str ".aux"))
                           aux-file (io/file layout/gcp-repo-root (ns-source-rel pkg aux-sym))]
                       (when (.exists aux-file) [aux-sym]))]
    (vec (distinct (concat declared manual-sub aux-ns)))))

(defn- format-facades-cell
  [pkg]
  (let [pkg-name-str (name (:name pkg))
        nss          (facade-ns-list pkg)]
    (if (seq nss)
      (->> nss
           (map (fn [ns-sym]
                  (let [label (facade-link-label pkg-name-str ns-sym)
                        rel   (ns-source-rel pkg ns-sym)]
                    (str "[`" label "`](" repo-blob-base rel ")"))))
           (string/join ", "))
      "—")))

(defn- clojars-badge
  [lib-sym]
  (let [s (str lib-sym)]
    (str "[![Clojars Project](https://img.shields.io/clojars/v/" s
         ".svg?include_prereleases)](https://clojars.org/" s ")")))

(defn- cljdoc-badge
  [lib-sym]
  (let [s (str lib-sym)]
    (str "[![cljdoc badge](https://cljdoc.org/badge/" s
         ")](https://cljdoc.org/d/" s ")")))

(defn- render-package-row
  [pkg-key]
  (let [pkg       (p/as-pkg pkg-key)
        dir       (pkg-dir-name pkg)
        lib-sym   (:lib pkg)
        lib-cell  (str "[`" lib-sym "`](" repo-blob-base "packages/" dir "/README.md)")
        fac-cell  (format-facades-cell pkg)
        up-cell   (format-upstream-cell (upstream-info pkg-key))
        deployed? (.exists (io/file (:state-root pkg) "deployment.edn"))
        rel-cell  (if (and (false? (:releasable? pkg)) (not deployed?))
                    "—"
                    (clojars-badge lib-sym))
        cl-file   (io/file (:package-root pkg) "CHANGELOG.md")
        cl-cell   (if (.exists cl-file)
                    (str "[CHANGELOG](" repo-blob-base "packages/" dir "/CHANGELOG.md)")
                    "—")]
    (str lib-cell " | " fac-cell " | " up-cell " | " rel-cell " | " cl-cell)))

(defn- render-global-row []
  (let [cl-file (io/file layout/packages-root "global" "CHANGELOG.md")
        cl-cell (if (.exists cl-file)
                  (str "[CHANGELOG](" repo-blob-base "packages/global/CHANGELOG.md)")
                  "—")]
    (str "`com.github.pkpkpk/gcp.global` | "
         "[`gcp.global`](" repo-blob-base "packages/global/src/gcp/global.clj), "
         "[`gcp.dwim`](" repo-blob-base "packages/global/src/gcp/dwim.clj), "
         "[`gcp.global.discovery`](" repo-blob-base "packages/global/src/gcp/global/discovery.clj) | "
         "— | "
         (clojars-badge 'com.github.pkpkpk/gcp.global) " | "
         cl-cell)))

(defn- render-vertexai-row []
  (let [up (when (contains? (p/packages) :vertexai)
             (upstream-info :vertexai))]
    (str "~com.github.pkpkpk/gcp.vertexai~ | — | "
         (if (:url up) (format-upstream-cell up) "—")
         " | 💀 | —")))

(defn render-packages-table
  "Deterministically renders the root README.md packages table including
   gcp.global, all visible active packages sorted alphabetically, and deprecated gcp.vertexai."
  []
  (let [header " lib | facades | upstream | release | changelog\n-----|---------|----------|---------|----------"
        rows   (concat [(render-global-row)]
                       (map render-package-row (readme-table-package-keys))
                       [(render-vertexai-row)])]
    (string/join "\n" (cons header rows))))

(defn- replace-table-block
  [content table-md]
  (let [start-idx (string/index-of content table-start-marker)
        end-idx   (string/index-of content table-end-marker)]
    (when (or (nil? start-idx) (nil? end-idx) (< end-idx start-idx))
      (throw (ex-info "Root README.md is missing PACKAGES-TABLE markers"
                      {:file (.getPath (root-readme-file))
                       :start table-start-marker
                       :end   table-end-marker})))
    (str (subs content 0 (+ start-idx (count table-start-marker)))
         "\n" table-md "\n"
         (subs content end-idx))))

(defn root-readme-stale?
  "Returns true when root README.md's packages table differs from render-packages-table."
  []
  (let [^File f (root-readme-file)]
    (if-not (.exists f)
      true
      (let [cur      (slurp f)
            expected (replace-table-block cur (render-packages-table))]
        (not= cur expected)))))

(defn sync-root-readme!
  "Replaces the PACKAGES-TABLE marker block in root README.md deterministically."
  []
  (let [^File f  (root-readme-file)
        cur      (slurp f)
        expected (replace-table-block cur (render-packages-table))
        changed? (not= cur expected)]
    (when changed?
      (spit f expected))
    {:file     (.getPath f)
     :changed? changed?}))

#!----------------------------------------------------------------------------------------------------------------------
#! Per-Package README.md Projection (from canonical resources/gcp/<pkg>/README.md)

(defn- strip-leading-h1
  [md]
  (-> (string/trim (str md))
      (string/replace #"^#\s+[^\r\n]+\r?\n+" "")
      string/trim))

(defn- guide-files
  [pkg]
  (let [dir (pkg-dir-name pkg)
        ^File gdir (io/file (:package-root pkg) "resources" "gcp" dir "guides")]
    (if (.isDirectory gdir)
      (->> (.listFiles gdir)
           (filter #(and (.isFile ^File %) (string/ends-with? (.getName ^File %) ".md")))
           (sort-by #(.getName ^File %))
           vec)
      [])))

(defn render-package-readme
  "Deterministically projects packages/<pkg>/README.md from resources/gcp/<pkg>/README.md
   wrapped with a top badge/metadata bar and footer links."
  [pkg-or-key]
  (let [pkg      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        ^File rf (classpath-readme-file pkg)
        _        (when-not (.exists rf)
                   (throw (ex-info (str "Missing resources/gcp/" (pkg-dir-name pkg) "/README.md for " (:name pkg))
                                   {:package (:name pkg) :file (.getPath rf)})))
        dir      (pkg-dir-name pkg)
        lib-sym  (:lib pkg)
        up       (upstream-info pkg)
        body     (strip-leading-h1 (slurp rf))
        cl-file  (io/file (:package-root pkg) "CHANGELOG.md")
        guides   (guide-files pkg)
        up-links (cond-> []
                   (:url up) (conj (format-upstream-cell up))
                   (seq (:support up)) (into (map format-upstream-cell (:support up))))
        top-bar  (str (clojars-badge lib-sym) " " (cljdoc-badge lib-sym) "\n\n"
                      (string/join " · "
                                   (cond-> []
                                     (seq up-links)     (conj (str "Upstream: " (string/join ", " up-links)))
                                     (.exists cl-file)  (conj "[CHANGELOG.md](./CHANGELOG.md)")
                                     true               (conj "[All GCP Packages](../../README.md)"))))
        footer   (str "---\n\n"
                      (when (seq guides)
                        (str "### Guides\n\n"
                             (string/join "\n"
                                          (map (fn [^File gf]
                                                 (let [nm (.getName gf)]
                                                   (str "- [" nm "](./resources/gcp/" dir "/guides/" nm ")")))
                                               guides))
                             "\n\n"))
                      "### See Also\n\n"
                      "- [Root `README.md`](../../README.md) — DWIM, offline `discover`, async & LROs, client lifecycle, and consumer AOT (`compile-clj`).\n"
                      "- Offline copy bundled in JAR (`(pkg/discover :readme)`): `resources/gcp/" dir "/README.md`.\n")]
    (str "# " (:name pkg) "\n\n"
         top-bar "\n\n"
         body "\n\n"
         footer)))

(defn emit-readme!
  "Writes packages/<pkg>/README.md projected from resources/gcp/<pkg>/README.md."
  [pkg-or-key]
  (let [pkg      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        ^File rf (package-readme-file pkg)
        content  (render-package-readme pkg)]
    (io/make-parents rf)
    (spit rf content)
    {:package (:name pkg)
     :file    (.getPath rf)
     :bytes   (alength (.getBytes content "UTF-8"))}))

(defn emit-all-readmes!
  "Emits packages/<pkg>/README.md for all active packages."
  []
  (mapv emit-readme! (active-package-keys)))

(defn package-readme-stale?
  "Returns true when packages/<pkg>/README.md is missing or differs from the
   deterministic projection of resources/gcp/<pkg>/README.md."
  [pkg-or-key]
  (let [pkg      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        ^File rf (package-readme-file pkg)
        ^File cf (classpath-readme-file pkg)]
    (cond
      (not (.exists cf)) true
      (not (.exists rf)) true
      :else (not= (slurp rf) (render-package-readme pkg)))))

(defn all-package-readmes-stale?
  "Returns a map of {pkg-key true} for stale package READMEs, or false when 0 are stale."
  []
  (let [stale (into (sorted-map)
                    (keep (fn [pk]
                            (when (package-readme-stale? pk)
                              [pk true])))
                    (active-package-keys))]
    (if (seq stale) stale false)))

(defn assert-package-readme-fresh!
  "Read-only release gate: throws ex-info when resources/gcp/<pkg>/README.md or
   packages/<pkg>/README.md is missing or out of sync."
  [pkg-or-key]
  (let [pkg (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))]
    (when (package-readme-stale? pkg)
      (throw (ex-info (str "Stale or missing README.md for " (:name pkg)
                           ". Run (gcp.build.readme/emit-readme! " (pr-str (:name pkg)) ") and commit before releasing.")
                      {:package (:name pkg)
                       :reason  :stale-package-readme
                       :file    (.getPath (package-readme-file pkg))})))
    {:ok? true :package (:name pkg)}))

(defn assert-root-readme-fresh!
  "Read-only release gate: throws ex-info when root README.md's packages table
   (including upstream hotlinks) is out of sync."
  []
  (when (root-readme-stale?)
    (throw (ex-info "Root README.md packages table is stale. Run (gcp.build.readme/sync-root-readme!) and commit before releasing."
                    {:reason :stale-root-readme
                     :file   (.getPath (root-readme-file))})))
  {:ok? true :file (.getPath (root-readme-file))})
