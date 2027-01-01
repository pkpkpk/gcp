(ns gcp.dev.pkg.scaffold
  "Scaffolding and monorepo discovery utilities for onboarding new GCP packages.

   Generates the standard 3-root package layout:
   - packages/<name>/deps.edn
   - packages/<name>/src/{bindings,custom,main} and test/
   - packages/<name>/src/main/gcp/<ns>/core.clj (skeleton)
   - packages/<name>/src/main/gcp/<ns>.clj (facade skeleton)
   - dev/src/gcp/dev/packages/<ns>.clj (definition + explicit REPL controller)

   All file writes are non-destructive by default (existing files are skipped unless
   :overwrite? true is passed) and support :dry-run? true previews."
  (:require
   [clojure.java.io :as io]
   [clojure.pprint :as pprint]
   [clojure.string :as string]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.maven :as mvn]
   [gcp.dev.pkg.update :as upd]
   [gcp.dev.util :as u])
  (:import
   (java.io File)))

#!----------------------------------------------------------------------------------------------------------------------
#! Naming & path helpers

(defn- normalize-token
  "Lowercases and strips non-alphanumeric characters for fuzzy directory matching
   (e.g. :developer-knowledge <-> \"java-developerknowledge\")."
  [s]
  (string/replace (string/lower-case (name s)) #"[^a-z0-9]" ""))

(defn pkg-key->ns-segment
  "Converts a package key (e.g. :developer-knowledge) to a Clojure namespace segment."
  [pkg-key]
  (name pkg-key))

(defn pkg-key->file-segment
  "Converts a package key (e.g. :developer-knowledge) to a Clojure filename segment
   with hyphens replaced by underscores."
  [pkg-key]
  (string/replace (name pkg-key) "-" "_"))

#!----------------------------------------------------------------------------------------------------------------------
#! Upstream discovery (google-cloud-java monorepo)

(defn find-monorepo-module
  "Finds the java-* module directory under google-cloud-java matching pkg-key or an
   explicit module name. Returns the directory name (e.g. \"java-developerknowledge\")
   or nil if not found."
  [pkg-key-or-module]
  (let [repo-dir (io/file layout/googleapis-root "google-cloud-java")]
    (when (.isDirectory repo-dir)
      (let [raw (name pkg-key-or-module)
            exact (io/file repo-dir raw)
            prefixed (io/file repo-dir (str "java-" raw))]
        (cond
          (.isDirectory exact) raw
          (.isDirectory prefixed) (str "java-" raw)
          :else
          (let [target (normalize-token raw)
                target-with-java (str "java" target)]
            (->> (.listFiles repo-dir)
                 (filter #(.isDirectory %))
                 (map #(.getName %))
                 (filter (fn [dir-name]
                           (let [norm (normalize-token dir-name)]
                             (or (= norm target)
                                 (= norm target-with-java)))))
                 sort
                 first)))))))

(defn- read-pom-coordinates
  "Extracts {:mvn-org ..., :mvn-artifact ...} from a Maven pom.xml file."
  [^File pom-file]
  (when (.isFile pom-file)
    (let [content (slurp pom-file)
          ;; Strip <parent>...</parent> so we read the module's own groupId/artifactId first
          without-parent (string/replace content #"(?s)<parent>.*?</parent>" "")
          artifact-id (second (re-find #"<artifactId>([^<]+)</artifactId>" without-parent))
          group-id (or (second (re-find #"<groupId>([^<]+)</groupId>" without-parent))
                       (second (re-find #"<groupId>([^<]+)</groupId>" content)))]
      (when (and group-id artifact-id)
        {:googleapis/mvn-org group-id
         :googleapis/mvn-artifact artifact-id}))))

(defn- java-package-dirs
  "Finds all directories containing .java files directly under <module-subdir>/src/main/java,
   returning paths relative to mod-root (with leading slash)."
  [^File mod-root ^File subdir]
  (let [java-root (io/file subdir "src/main/java")
        mod-prefix (.getPath mod-root)]
    (when (.isDirectory java-root)
      (->> (file-seq java-root)
           (filter #(.isDirectory %))
           (filter (fn [^File d]
                     (some #(and (.isFile ^File %)
                                 (string/ends-with? (.getName ^File %) ".java"))
                           (.listFiles d))))
           (map (fn [^File d]
                  (subs (.getPath d) (count mod-prefix))))
           sort
           vec))))

(def ^:private excluded-leaf-segments
  "Java subpackage names that are excluded from binding generation by convention."
  #{"stub" "spi" "testing"})

(defn- excluded-java-dir?
  [rel-path]
  (some excluded-leaf-segments (string/split rel-path #"/")))

(defn- path->java-package
  "Extracts the Java package name from a path containing /src/main/java/."
  [rel-path]
  (when-let [idx (string/index-of rel-path "/src/main/java/")]
    (-> (subs rel-path (+ idx (count "/src/main/java/")))
        (string/replace #"^/" "")
        (string/replace "/" "."))))

(defn- collapse-version-prefix
  "Collapses a versioned Java package (e.g. com.google.developers.knowledge.v1)
   to its unversioned prefix (com.google.developers.knowledge) when applicable."
  [java-pkg]
  (string/replace java-pkg #"\.v[0-9][a-z0-9]*$" ""))

(defn- discover-client-and-settings-fqcns
  "Scans non-proto, non-excluded Java source dirs for *Client.java and *Settings.java."
  [^File mod-root include-paths]
  (let [client-includes (remove #(string/starts-with? % "/proto-") include-paths)]
    (->> client-includes
         (mapcat (fn [rel-dir]
                   (let [dir (io/file mod-root (subs rel-dir 1))
                         pkg (path->java-package rel-dir)]
                     (when (and pkg (.isDirectory dir))
                       (->> (.listFiles dir)
                            (filter #(and (.isFile ^File %)
                                          (string/ends-with? (.getName ^File %) ".java")))
                            (map (fn [^File f]
                                   (let [cls (string/replace (.getName f) #"\.java$" "")]
                                     (when (or (string/ends-with? cls "Client")
                                               (string/ends-with? cls "Settings"))
                                       (str pkg "." cls)))))
                            (remove nil?))))))
         distinct
         sort
         vec)))

(defn discover
  "Inspects the local google-cloud-java monorepo and Maven Central to infer a package
   spec map for pkg-key.

   Options (all optional overrides):
   - :git-repo          defaults to \"google-cloud-java\"
   - :git-repo-root     explicit monorepo module dir (auto-detected if omitted)
   - :mvn-org           override Maven groupId
   - :mvn-artifact      override Maven artifactId
   - :description       override package description
   - :discovery-url     optional Google Discovery REST URL
   - :monorepo?         defaults to true when :git-repo is \"google-cloud-java\""
  ([pkg-key]
   (discover pkg-key {}))
  ([pkg-key opts]
   (assert (keyword? pkg-key) "pkg-key must be a keyword, e.g. :developer-knowledge")
   (let [pkg-name (name pkg-key)
         git-repo (or (:git-repo opts) "google-cloud-java")
         monorepo? (if (contains? opts :monorepo?)
                     (:monorepo? opts)
                     (= git-repo "google-cloud-java"))
         git-repo-root (or (:git-repo-root opts)
                           (when monorepo? (find-monorepo-module pkg-key)))
         mod-root (if git-repo-root
                    (io/file layout/googleapis-root git-repo git-repo-root)
                    (io/file layout/googleapis-root git-repo))
         _ (when-not (.isDirectory mod-root)
             (throw (ex-info (str "Could not locate upstream module directory for " pkg-key)
                             {:pkg-key pkg-key
                              :git-repo git-repo
                              :git-repo-root git-repo-root
                              :mod-root (.getPath mod-root)})))
         subdirs (->> (.listFiles mod-root)
                      (filter #(.isDirectory %))
                      (sort-by #(.getName %)))
         ;; Primary SDK module: google-cloud-* (excluding *-bom)
         primary-dir (first (filter (fn [^File d]
                                      (let [n (.getName d)]
                                        (and (string/starts-with? n "google-cloud-")
                                             (not (string/ends-with? n "-bom")))))
                                    subdirs))
         proto-dirs (filter (fn [^File d]
                              (string/starts-with? (.getName d) "proto-google-cloud-"))
                            subdirs)
         pom-coords (when primary-dir (read-pom-coordinates (io/file primary-dir "pom.xml")))
         mvn-org (or (:mvn-org opts) (:googleapis/mvn-org pom-coords) "com.google.cloud")
         mvn-artifact (or (:mvn-artifact opts)
                          (:googleapis/mvn-artifact pom-coords)
                          (str "google-cloud-" pkg-name))
         all-java-dirs (vec (mapcat #(java-package-dirs mod-root %)
                                    (concat (when primary-dir [primary-dir]) proto-dirs)))
         includes (or (:include opts)
                      (vec (remove excluded-java-dir? all-java-dirs)))
         excludes (or (:exclude opts)
                      (vec (filter excluded-java-dir? all-java-dirs)))
         pkg-prefixes (or (:package-prefixes opts)
                          (->> includes
                               (keep path->java-package)
                               (map collapse-version-prefix)
                               (into (sorted-set))))
         api-roots (or (:api-roots opts)
                       (discover-client-and-settings-fqcns mod-root includes))
         client-fqcns (or (:client-fqcns opts)
                          (vec (filter #(string/ends-with? % "Client") api-roots)))
         latest-version (or (:version opts)
                            (try
                              (mvn/latest-stable-release mvn-org mvn-artifact)
                              (catch Exception _ nil)))]
     (cond-> {:pkg-key pkg-key
              :name (symbol (str "gcp." pkg-name))
              :lib (symbol "com.github.pkpkpk" (str "gcp." pkg-name))
              :description (or (:description opts)
                               (str "edn bindings for the " mvn-artifact " sdk"))
              :type :static
              :monorepo? monorepo?
              :googleapis/mvn-org mvn-org
              :googleapis/mvn-artifact mvn-artifact
              :googleapis/git-repo git-repo
              :main-namespaces [(symbol (str "gcp." pkg-name ".core"))
                                (symbol (str "gcp." pkg-name))]
              :api-roots api-roots
              :client-fqcns client-fqcns
              :include includes
              :package-prefixes pkg-prefixes}
       git-repo-root (assoc :googleapis/git-repo-root git-repo-root)
       (seq excludes) (assoc :exclude excludes)
       (:discovery-url opts) (assoc :discovery-url (:discovery-url opts))
       latest-version (assoc :latest-version latest-version)))))

#!----------------------------------------------------------------------------------------------------------------------
#! File template renderers

(defn render-deps-edn
  "Renders the standard 3-root packages/<name>/deps.edn string for a discovered spec."
  [{:keys [googleapis/mvn-org googleapis/mvn-artifact latest-version]}]
  (let [mvn-coord (symbol mvn-org mvn-artifact)
        deps-map {:paths ["src/bindings" "src/custom" "src/main" "resources"]
                  :deps {mvn-coord {:mvn/version (or latest-version "TODO")}
                         'gcp/global {:local/root "../global"}}}]
    (with-out-str
      (binding [*print-namespace-maps* false]
        (pprint/pprint deps-map)))))

(defn render-core-clj
  "Renders a minimal packages/<name>/src/main/gcp/<ns>/core.clj skeleton."
  [{:keys [pkg-key client-fqcns]}]
  (let [ns-seg (pkg-key->ns-segment pkg-key)
        primary-client (first client-fqcns)]
    (str "(ns gcp." ns-seg ".core\n"
         "  (:require\n"
         "   [gcp.dwim :as dwim]\n"
         "   [gcp.global :as g]))\n\n"
         "(defonce ^:dynamic *client* nil)\n\n"
         "(defonce *clients (atom {}))\n\n"
         ";; TODO: implement client constructor and command records"
         (when primary-client
           (str " for " primary-client))
         "\n")))

(defn render-facade-clj
  "Renders a minimal packages/<name>/src/main/gcp/<ns>.clj facade skeleton,
   including Design A discover wrapper and build-info stub."
  [{:keys [pkg-key]}]
  (let [ns-seg (pkg-key->ns-segment pkg-key)]
    (str "(ns gcp." ns-seg "\n"
         "  (:require\n"
         "   [gcp." ns-seg ".core :as core]\n"
         "   [gcp.global.discovery :as discovery]))\n\n"
         "(def client core/client)\n\n"
         "(def new-client core/new-client)\n\n"
         "(def close-clients! core/close-clients!)\n\n"
         "(defn discover\n"
         "  \"Unified discovery & validation entry point for gcp." ns-seg ".\"\n"
         "  ([] (discovery/discover 'gcp." ns-seg "))\n"
         "  ([action & args] (apply discovery/discover 'gcp." ns-seg " action args)))\n\n"
         "(defn build-info\n"
         "  \"Returns build and SDK version metadata for gcp." ns-seg ".\"\n"
         "  []\n"
         "  ;; TODO: implement build-info metadata\n"
         "  {:package 'gcp." ns-seg "})\n\n"
         ";; TODO: expose public facade functions delegating to gcp." ns-seg ".core\n")))

(defn- format-vec-lines
  [items indent]
  (let [pad (apply str (repeat indent " "))]
    (if (empty? items)
      "[]"
      (str "[" (string/join (str "\n" pad) (map pr-str items)) "]"))))

(defn- format-set-lines
  [items]
  (str "#{" (string/join " " (map pr-str (sort items))) "}"))

(defn render-controller-clj
  "Renders dev/src/gcp/dev/packages/<ns>.clj containing the package definition map,
   registry registration, and explicit REPL workflow functions."
  [{:keys [pkg-key name lib description monorepo? discovery-url
           googleapis/mvn-org googleapis/mvn-artifact googleapis/git-repo googleapis/git-repo-root
           main-namespaces api-roots client-fqcns include exclude package-prefixes]}]
  (let [ns-seg (pkg-key->ns-segment pkg-key)
        pkg-str (str name)
        primary-client (first client-fqcns)
        simple-client (when primary-client (last (string/split primary-client #"\.")))]
    (str "(ns gcp.dev.packages." ns-seg "\n"
         "  \"Package definition, REPL workflow, and 3-tier update protocol for " pkg-str ".\"\n"
         "  (:require\n"
         "   [clojure.java.io :as io]\n"
         "   [gcp.dev.pkg :as p]\n"
         "   [gcp.dev.pkg.layout :as layout]\n"
         "   [gcp.dev.pkg.registry :as reg]\n"
         "   [gcp.dev.pkg.sync :as sync]\n"
         "   [gcp.dev.pkg.update :as upd]))\n\n"
         "(def pkg-key " (pr-str pkg-key) ")\n\n"
         "(def main-namespaces\n"
         "  [" (string/join "\n   " (map #(str "'" %) main-namespaces)) "])\n\n"
         (when (seq client-fqcns)
           (str "(def client-fqcns\n"
                "  " (format-vec-lines client-fqcns 3) ")\n\n"))
         "(def package\n"
         "  {:name                     '" name "\n"
         "   :lib                      '" lib "\n"
         "   :description              " (pr-str description) "\n"
         "   :package-root             (io/file layout/packages-root " (pr-str ns-seg) ")\n"
         "   :bindings-target-root     (io/file layout/packages-root " (pr-str (str ns-seg "/src/bindings")) ")\n"
         "   :state-root               (io/file layout/state-root " (pr-str ns-seg) ")\n"
         "   :type                     :static\n"
         (when monorepo?
           "   :monorepo?                true\n")
         (when discovery-url
           (str "   :discovery-url            " (pr-str discovery-url) "\n"))
         "   :googleapis/mvn-org       " (pr-str mvn-org) "\n"
         "   :googleapis/mvn-artifact  " (pr-str mvn-artifact) "\n"
         "   :googleapis/git-repo      " (pr-str git-repo) "\n"
         (when git-repo-root
           (str "   :googleapis/git-repo-root " (pr-str git-repo-root) "\n"))
         "   :main-namespaces          main-namespaces\n"
         (when (seq client-fqcns)
           "   :client-fqcns             client-fqcns\n")
         "   :api-roots                " (format-vec-lines api-roots 30) "\n"
         "   :include                  " (format-vec-lines include 30) "\n"
         (when (seq exclude)
           (str "   :exclude                  " (format-vec-lines exclude 30) "\n"))
         "   :package-prefixes         " (format-set-lines package-prefixes) "})\n\n"
         "(reg/register! pkg-key package)\n\n"
         "#!----------------------------------------------------------------------------------------------------------------------\n\n"
         "(defn fetch!\n"
         "  \"Fetches all upstream commits and tags for " pkg-str ".\"\n"
         "  []\n"
         "  (p/fetch-all-upstream pkg-key))\n\n"
         "(defn status\n"
         "  \"Returns sync, manifest, runtime SDK, and worktree status for " pkg-str ".\"\n"
         "  []\n"
         "  (p/status pkg-key))\n\n"
         "(defn releases\n"
         "  \"Lists " mvn-artifact " releases and resolved tags,\n"
         "   optionally sliced to [from-ver .. to-ver] inclusive.\"\n"
         "  ([] (sync/releases (p/as-pkg pkg-key)))\n"
         "  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))\n\n"
         "(defn delta\n"
         "  \"Returns SDK-scoped commits and raw file changes for " pkg-str ".\"\n"
         "  ([] (p/delta pkg-key))\n"
         "  ([new-rev] (p/delta pkg-key new-rev))\n"
         "  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))\n\n"
         "(defn summary\n"
         "  \"Returns classified commits, AST-analyzed Java changes, and 3-tier triage for " pkg-str ".\"\n"
         "  ([] (p/summary pkg-key))\n"
         "  ([new-rev] (p/summary pkg-key new-rev))\n"
         "  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))\n\n"
         "(defn tier\n"
         "  \"Returns :superficial, :regenerate, or :interpret for " pkg-str ".\"\n"
         "  ([] (tier (summary)))\n"
         "  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))\n\n"
         "(defn needs-interpretation?\n"
         "  \"Returns true if the update is tier :interpret (requires human/LLM review).\"\n"
         "  ([] (needs-interpretation? (summary)))\n"
         "  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))\n\n"
         "(defn handoff\n"
         "  \"Builds a structured handoff report mapping upstream changes onto local " pkg-str " files.\"\n"
         "  ([] (sync/handoff (p/as-pkg pkg-key)))\n"
         "  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))\n\n"
         "(defn patch\n"
         "  \"Returns the unified diff patch for " pkg-str ".\n"
         "   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts).\"\n"
         "  ([] (p/patch pkg-key (summary)))\n"
         "  ([arg]\n"
         "   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))\n"
         "     (p/patch pkg-key arg)\n"
         "     (p/patch pkg-key (summary) arg)))\n"
         "  ([summary-or-delta opts]\n"
         "   (p/patch pkg-key summary-or-delta opts)))\n\n"
         "(defn class-patch\n"
         "  \"Returns the unified git diff for a single " pkg-str " class (FQCN or simple class name).\"\n"
         "  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))\n"
         "  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))\n\n"
         "(defn inspect\n"
         "  \"Inspects " pkg-str " update status, 3-tier classification, local custom files, and next steps.\"\n"
         "  [& opts]\n"
         "  (apply upd/inspect pkg-key opts))\n\n"
         "(defn sync!\n"
         "  \"Syncs " pkg-str " manifest.edn, deps.edn, and worktree to the latest Maven release.\"\n"
         "  []\n"
         "  (upd/sync! pkg-key))\n\n"
         "(defn regenerate!\n"
         "  \"Regenerates and fuzz-certifies bindings for " pkg-str " per the 3-tier gate.\"\n"
         "  [& opts]\n"
         "  (apply upd/regenerate! pkg-key opts))\n\n"
         "(defn verify!\n"
         "  \"Verifies runtime SDK, certification freshness, and reloads main " pkg-str " namespaces.\"\n"
         "  []\n"
         "  (upd/verify! pkg-key main-namespaces))\n\n"
         "(defn release-status\n"
         "  \"Returns read-only release readiness, next version, and global status for " pkg-str ".\"\n"
         "  []\n"
         "  (upd/release-status pkg-key))\n\n"
         "(defn remaining\n"
         "  \"Returns uncertified " pkg-str " API types grouped by category.\"\n"
         "  []\n"
         "  (upd/remaining-by-category pkg-key))\n\n"
         (if (seq client-fqcns)
           (str "(defn user-types\n"
                "  \"Returns topologically ordered peer types reachable from client-fqcns.\"\n"
                "  ([] (apply upd/user-types client-fqcns))\n"
                "  ([& fqcns] (apply upd/user-types fqcns)))\n\n"
                "(defn client-methods\n"
                "  \"Returns cleaned method signatures for client-fqcn (or across all clients).\"\n"
                "  ([] "
                (if (= 1 (count client-fqcns))
                  "(client-methods (first client-fqcns))"
                  "(into {} (map (juxt identity client-methods)) client-fqcns)")
                ")\n"
                "  ([client-fqcn] (map upd/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))\n\n")
           "")
         "(comment\n"
         "  ;; 3-tier " pkg-str " update protocol:\n"
         "  (fetch!)\n"
         "  (inspect)\n"
         "  (sync!)\n"
         "  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.\n"
         "  ;; Tier :superficial -> done (or verify!)\n"
         "  ;; Tier :regenerate  -> (regenerate!) then (verify!)\n"
         "  ;; Tier :interpret   -> review (handoff)"
         (when simple-client (str " / (class-patch " (pr-str simple-client) ")"))
         ", update custom/main/definitions,\n"
         "  ;;                      then (regenerate! :force? true) and (verify!)\n"
         "  )\n")))

#!----------------------------------------------------------------------------------------------------------------------
#! Plan & execution

(defn plan
  "Builds a pure scaffold plan for a discovered package spec:
   {:spec ..., :dirs [...], :files [{:path ..., :content ...}], :snippets {:all-clj ..., :dev-deps ...}}."
  [spec]
  (let [pkg-key (:pkg-key spec)
        ns-seg (pkg-key->ns-segment pkg-key)
        file-seg (pkg-key->file-segment pkg-key)
        pkg-root (io/file layout/packages-root ns-seg)
        dev-src-root (io/file layout/gcp-repo-root "dev/src")]
    {:spec spec
     :dirs [(io/file pkg-root "src/bindings")
            (io/file pkg-root "src/custom")
            (io/file pkg-root "src/main/gcp" file-seg)
            (io/file pkg-root "test/gcp" file-seg)]
     :files [{:path (io/file pkg-root "deps.edn")
              :content (render-deps-edn spec)}
             {:path (io/file pkg-root "src/main/gcp" file-seg "core.clj")
              :content (render-core-clj spec)}
             {:path (io/file pkg-root "src/main/gcp" (str file-seg ".clj"))
              :content (render-facade-clj spec)}
             {:path (io/file dev-src-root "gcp/dev/packages" (str file-seg ".clj"))
              :content (render-controller-clj spec)}]
     :snippets {:all-clj (str "[gcp.dev.packages." ns-seg "]")
                :dev-deps (str "gcp/" ns-seg " {:local/root \"../packages/" ns-seg "\"}")}}))

(defn scaffold!
  "Materializes a scaffold plan on disk. Non-destructive by default: skips existing files
   unless :overwrite? true. Pass :dry-run? true to preview actions without writing."
  [scaffold-plan & {:keys [dry-run? overwrite?] :or {dry-run? false overwrite? false}}]
  (let [created-dirs (atom [])
        created-files (atom [])
        skipped-files (atom [])]
    (doseq [^File d (:dirs scaffold-plan)]
      (when-not (.exists d)
        (when-not dry-run?
          (.mkdirs d))
        (swap! created-dirs conj (.getPath d))))
    (doseq [{:keys [^File path content]} (:files scaffold-plan)]
      (if (and (.exists path) (not overwrite?))
        (swap! skipped-files conj (.getPath path))
        (do
          (when-not dry-run?
            (io/make-parents path)
            (spit path content))
          (swap! created-files conj (.getPath path)))))
    {:package (get-in scaffold-plan [:spec :name])
     :dry-run? dry-run?
     :created-dirs @created-dirs
     :created-files @created-files
     :skipped-files @skipped-files
     :snippets (:snippets scaffold-plan)}))

(defn bootstrap!
  "End-to-end helper: discovers upstream SDK metadata for pkg-key, builds the scaffold
   plan, and writes the package skeleton + dev controller.

   Options:
   - Any override accepted by `discover` (:git-repo, :git-repo-root, :mvn-org, :mvn-artifact, ...)
   - :dry-run?   preview without writing files (default false)
   - :overwrite? overwrite existing files (default false)"
  ([pkg-key]
   (bootstrap! pkg-key {}))
  ([pkg-key {:keys [dry-run? overwrite?] :as opts}]
   (let [spec (discover pkg-key (dissoc opts :dry-run? :overwrite?))
         p (plan spec)]
     (scaffold! p :dry-run? (boolean dry-run?) :overwrite? (boolean overwrite?)))))

#!----------------------------------------------------------------------------------------------------------------------
#! Client-method introspection & core/facade operation emitters

(def ^:private lifecycle-methods
  "GAPIC client lifecycle and boilerplate methods excluded from RPC scaffolding."
  #{"create" "getSettings" "getStub" "close" "shutdown" "isShutdown"
    "isTerminated" "shutdownNow" "awaitTermination"
    "getOperationsClient" "getHttpJsonOperationsClient"})

(defn- camel->kebab
  "Converts a camelCase Java method name (e.g. \"searchDocumentChunks\")
   to kebab-case (\"search-document-chunks\")."
  [s]
  (-> s
      (string/replace #"([a-z0-9])([A-Z])" "$1-$2")
      (string/replace #"([A-Z]+)([A-Z][a-z])" "$1-$2")
      string/lower-case))

(defn- camel->pascal
  "Converts a camelCase Java method name (e.g. \"searchDocumentChunks\")
   to PascalCase (\"SearchDocumentChunks\")."
  [s]
  (str (string/upper-case (subs s 0 1)) (subs s 1)))

(defn client-rpc-methods
  "Introspects a parsed GAPIC client class and returns a sorted map of
   {method-name -> [cleaned-overload-maps ...]}, excluding lifecycle and *Callable methods."
  [pkg-key client-fqcn]
  (let [node (p/lookup-class pkg-key client-fqcn)
        _ (when-not node
            (throw (ex-info (str "Could not find parsed client class " client-fqcn " in " pkg-key)
                            {:pkg-key pkg-key :client-fqcn client-fqcn})))
        methods (->> (:methods node)
                     (remove (fn [{:keys [name]}]
                               (or (contains? lifecycle-methods name)
                                   (string/ends-with? name "Callable"))))
                     (map upd/clean-method))]
    (into (sorted-map) (group-by :name methods))))

(defn- primary-request-overload
  "Selects the canonical single-Request-object overload for a GAPIC RPC method,
   falling back to the first overload if none takes a single *Request parameter."
  [overloads]
  (or (first (filter (fn [{:keys [parameters]}]
                       (and (= 1 (count parameters))
                            (string/ends-with? (str (:type (first parameters))) "Request")))
                     overloads))
      (first overloads)))

(defn- paged-response-type?
  [ret-type]
  (string/ends-with? (str ret-type) "PagedResponse"))

(defn- fqcn->simple-class
  [fqcn]
  (last (string/split (str fqcn) #"\.")))

(defn- resolve-type-spec
  "Maps a parsed Java parameter or return type (symbol or parameterized vector like
   [java.util.List T]) into {:schema ..., :requires [[ns alias] ...], :to-java-fn (fn [expr] ...)}."
  [pkg-key t]
  (let [pkg (p/as-pkg pkg-key)
        all-prefixes (into (set (:package-prefixes pkg))
                           (mapcat #(:package-prefixes (p/as-pkg %)))
                           (:support-packages pkg))
        in-pkg? (fn [fqcn-str]
                  (some #(string/starts-with? fqcn-str %) all-prefixes))]
    (cond
      (vector? t)
      (let [[outer inner] t]
        (if (contains? #{'java.util.List 'java.lang.Iterable 'java.util.Collection} outer)
          (let [elem (resolve-type-spec pkg-key inner)]
            {:schema (str "[:sequential " (:schema elem) "]")
             :requires (:requires elem)
             :to-java (fn [expr]
                        (if (:identity? elem)
                          expr
                          (str "(mapv (fn [x] " ((:to-java elem) "x") ") " expr ")")))})
          {:schema ":any"
           :requires []
           :identity? true
           :to-java identity}))

      :else
      (let [s (str t)]
        (cond
          (= s "java.lang.String") {:schema ":string" :requires [] :identity? true :to-java identity}
          (#{"int" "long" "java.lang.Integer" "java.lang.Long"} s) {:schema ":int" :requires [] :identity? true :to-java identity}
          (#{"boolean" "java.lang.Boolean"} s) {:schema ":boolean" :requires [] :identity? true :to-java identity}
          (#{"double" "float" "java.lang.Double" "java.lang.Float"} s) {:schema ":double" :requires [] :identity? true :to-java identity}
          (in-pkg? s)
          (let [ns-sym (get (:custom-namespace-mappings pkg) (symbol s) (u/fqcn->gcp-ns s))
                alias-sym (fqcn->simple-class s)
                key-kw (u/fqcn->gcp-key s)]
            {:schema (pr-str key-kw)
             :requires [[ns-sym alias-sym]]
             :to-java (fn [expr] (str "(" alias-sym "/from-edn " expr ")"))})
          (get (:mappings p/foreign) (symbol s))
          (let [foreign-ns (get (:mappings p/foreign) (symbol s))
                alias-sym (symbol (last (string/split (name foreign-ns) #"\.")))
                simple (fqcn->simple-class s)
                key-kw (keyword (name foreign-ns) (str simple))]
            {:schema (pr-str key-kw)
             :requires [[foreign-ns alias-sym]]
             :to-java (fn [expr] (str "(" alias-sym "/" simple "-from-edn " expr ")"))})
          :else
          {:schema (str "(g/instance-schema " s ")")
           :requires []
           :identity? true
           :to-java identity})))))

(defn- resolve-return-converter
  "Resolves a Java return/type symbol to {:to-edn-expr, :requires, :schema-kw, :empty?}
   for wrapping OperationFuture responses and metadata."
  [pkg-key ret-type]
  (let [s (str ret-type)]
    (if (= s "com.google.protobuf.Empty")
      {:empty? true
       :to-edn-expr "(constantly nil)"
       :requires []}
      (let [ret-node (some #(p/lookup-class % s)
                           (cons pkg-key (:support-packages (p/as-pkg pkg-key))))
            ret-binding? (and ret-node
                              (contains? #{:accessor-with-builder :protobuf-message :sentinel :enum :union-protobuf-oneof}
                                         (:category ret-node)))
            ret-foreign-ns (when-not ret-binding?
                             (get (:mappings p/foreign) (symbol s)))
            ret-simple (fqcn->simple-class s)]
        (cond
          ret-binding?
          {:to-edn-expr (str ret-simple "/to-edn")
           :requires [[(u/fqcn->gcp-ns s) ret-simple]]
           :schema-kw (u/fqcn->gcp-key s)}

          ret-foreign-ns
          (let [alias-sym (symbol (last (string/split (name ret-foreign-ns) #"\.")))]
            {:to-edn-expr (str alias-sym "/" ret-simple "-to-edn")
             :requires [[ret-foreign-ns alias-sym]]
             :schema-kw (keyword (name ret-foreign-ns) ret-simple)})

          :else
          {:to-edn-expr "identity"
           :requires []})))))

(defn- resolve-paged-response-spec
  "Uses JVM reflection on a *PagedResponse class to inspect the 3rd type argument `Elem`
   of `AbstractPagedListResponse<Req, Resp, Elem, Page, Coll>`.
   Returns:
   - {:kind :aggregated-map :val-conv ... :schema \"[:map-of :string ...]\" :requires [...]}
     when Elem is `java.util.Map$Entry<String, *ScopedList>`
   - {:kind :seq :elem-conv ... :schema ... :requires [...]}
     when Elem is a concrete proto/binding class
   - {:kind :raw :requires []} if reflection fails or Elem is unresolved."
  [pkg-key ret-fqcn]
  (try
    (let [jname (u/fqcn->java-name ret-fqcn)
          cls   (Class/forName jname)
          sup   (.getGenericSuperclass cls)]
      (if (instance? java.lang.reflect.ParameterizedType sup)
        (let [t (nth (.getActualTypeArguments ^java.lang.reflect.ParameterizedType sup) 2)]
          (if (instance? java.lang.reflect.ParameterizedType t)
            (let [raw-name (.getTypeName (.getRawType ^java.lang.reflect.ParameterizedType t))
                  args     (.getActualTypeArguments ^java.lang.reflect.ParameterizedType t)]
              (if (and (= raw-name "java.util.Map$Entry") (= 2 (count args)))
                (let [val-fqcn (.replace (.getTypeName ^java.lang.reflect.Type (second args)) "$" ".")
                      val-conv (resolve-return-converter pkg-key val-fqcn)]
                  {:kind     :aggregated-map
                   :val-conv val-conv
                   :requires (:requires val-conv)
                   :schema   (if-let [sk (:schema-kw val-conv)]
                               (str "[:map-of :string " (pr-str sk) "]")
                               ":map")})
                {:kind :raw :requires []}))
            (let [elem-fqcn (.replace (.getTypeName ^java.lang.reflect.Type t) "$" ".")
                  elem-conv (resolve-return-converter pkg-key elem-fqcn)]
              {:kind      :seq
               :elem-conv elem-conv
               :requires  (:requires elem-conv)
               :schema-kw (:schema-kw elem-conv)})))
        {:kind :raw :requires []}))
    (catch Throwable _
      {:kind :raw :requires []})))

(defn- infer-semantics
  [meth-name op-future? paged?]
  (cond
    op-future?
    (if (re-find #"(?i)^(delete|remove|detach|terminate|stop|reset)" meth-name)
      "#{:async :destructive}"
      "#{:async :write}")

    (or paged? (re-find #"(?i)^(get|list|aggregatedList|search|find|fetch|describe|read)" meth-name))
    "#{:sync :read-only}"

    (re-find #"(?i)^(delete|remove)" meth-name)
    "#{:sync :destructive}"

    :else
    "#{:sync :write}"))

(defn render-core-ops-clj
  "Renders an initial core.clj from a parsed client's RPC methods: client constructor,
   Malli command registry, execute! multimethod, and per-operation dwim/defdwim + defmethod skeletons.

   Options:
   - :sub-ns            optional sub-namespace segment for secondary clients (e.g. \"multipart-upload\"
                        emits gcp.<pkg>.multipart-upload.core instead of gcp.<pkg>.core)
   - :settings-fqcn     override the Settings/Config FQCN (defaults to replacing Client$ with Settings)
   - :settings-require  optional [ns-sym alias-sym] for a shared settings factory (e.g. ['gcp.compute.settings 'settings])
   - :settings-schema   optional schema keyword for the shared settings factory (e.g. :gcp.compute/Settings)
   - :extra-imports     optional vector of extra FQCN strings to import (e.g. [\"com.google.cloud.compute.v1.InstancesSettings\"])
   - :client-factory    override the Java client creation expression string
   - :group             optional keyword group for all defdwim ops (defaults to (keyword sub-ns) when set)"
  ([pkg-key client-fqcn]
   (render-core-ops-clj pkg-key client-fqcn {}))
  ([pkg-key client-fqcn {:keys [sub-ns settings-fqcn settings-require settings-schema extra-imports client-factory group]}]
   (let [pkg (p/as-pkg pkg-key)
         ns-seg (pkg-key->ns-segment pkg-key)
         base-ns (if sub-ns (str "gcp." ns-seg "." (name sub-ns)) (str "gcp." ns-seg))
         core-ns (str base-ns ".core")
         facade-ns base-ns
         default-group (or group (when sub-ns (keyword (name sub-ns))))
         client-simple (fqcn->simple-class client-fqcn)
         settings-fqcn (or settings-fqcn
                           (when (and (not settings-require) (string/ends-with? client-fqcn "Client"))
                             (string/replace client-fqcn #"Client$" "Settings")))
         settings-ns (when (and settings-fqcn (not settings-require))
                       (get (:custom-namespace-mappings pkg) (symbol settings-fqcn)
                            (u/fqcn->gcp-ns settings-fqcn)))
         settings-simple (when settings-fqcn (fqcn->simple-class settings-fqcn))
         settings-key (or settings-schema
                          (when settings-fqcn
                            (if (contains? (:custom-namespace-mappings pkg) (symbol settings-fqcn))
                              (keyword (str "gcp." ns-seg) settings-simple)
                              (u/fqcn->gcp-key settings-fqcn))))
         factory-expr (or client-factory
                          (if settings-simple
                            (str "(" client-simple "/create (" settings-simple "/from-edn arg))")
                            (str "(" client-simple "/create)")))
         rpc-map (client-rpc-methods pkg-key client-fqcn)
         ops (for [[meth-name overloads] rpc-map
                   :let [primary (primary-request-overload overloads)
                         params (mapv (fn [{p-name :name p-type :type}]
                                        (merge {:name p-name
                                                :kw (keyword p-name)
                                                :type p-type}
                                               (resolve-type-spec pkg-key p-type)))
                                      (:parameters primary))
                         ret-type (:returnType primary)
                         op-future? (and (vector? ret-type)
                                         (= 'com.google.api.gax.longrunning.OperationFuture (first ret-type)))
                         resp-conv (when op-future? (resolve-return-converter pkg-key (second ret-type)))
                         meta-conv (when (and op-future? (<= 3 (count ret-type)))
                                     (resolve-return-converter pkg-key (nth ret-type 2)))
                         ret-fqcn (str ret-type)
                         paged? (and (not op-future?) (paged-response-type? ret-fqcn))
                         paged-spec (when paged? (resolve-paged-response-spec pkg-key ret-fqcn))
                         ret-node (when-not (or op-future? paged? (= "void" ret-fqcn))
                                    (some #(p/lookup-class % ret-fqcn)
                                          (cons pkg-key (:support-packages pkg))))
                         ret-binding? (and ret-node
                                           (contains? #{:accessor-with-builder :protobuf-message :sentinel :enum :union-protobuf-oneof}
                                                      (:category ret-node)))
                         ret-foreign-ns (when-not (or op-future? paged? (= "void" ret-fqcn) ret-binding?)
                                          (get (:mappings p/foreign) (symbol ret-fqcn)))
                         ret-foreign-alias (when ret-foreign-ns
                                             (symbol (last (string/split (name ret-foreign-ns) #"\."))))
                         ret-ns (when ret-binding? (u/fqcn->gcp-ns ret-fqcn))
                         ret-simple (fqcn->simple-class ret-fqcn)
                         ret-conv (when (and (not op-future?) (not paged?) (or ret-binding? ret-foreign-alias))
                                    (resolve-return-converter pkg-key ret-fqcn))
                         op-name (camel->pascal meth-name)
                         kebab-name (camel->kebab meth-name)]]
               {:method-name meth-name
                :op-name op-name
                :kebab-name kebab-name
                :cmd-key (keyword core-ns op-name)
                :params params
                :ret-fqcn ret-fqcn
                :ret-ns ret-ns
                :ret-foreign-ns ret-foreign-ns
                :ret-foreign-alias ret-foreign-alias
                :ret-simple ret-simple
                :ret-binding? ret-binding?
                :paged? paged?
                :paged-spec paged-spec
                :op-future? op-future?
                :resp-conv resp-conv
                :meta-conv meta-conv
                :ret-conv ret-conv
                :semantics (infer-semantics meth-name op-future? paged?)
                :overloads overloads})
         needs-map-entry? (some #(= :aggregated-map (:kind (:paged-spec %))) ops)
         needs-paged-import? (some :paged? ops)
         binding-requires (->> (concat (when settings-require [settings-require])
                                       (when settings-ns [[settings-ns settings-simple]])
                                       (mapcat (fn [{:keys [params]}] (mapcat :requires params)) ops)
                                       (mapcat (fn [{:keys [op-future? paged? paged-spec resp-conv meta-conv ret-ns ret-simple ret-foreign-ns ret-foreign-alias]}]
                                                 (cond
                                                   op-future? (concat (:requires resp-conv) (:requires meta-conv))
                                                   paged? (:requires paged-spec)
                                                   ret-ns [[ret-ns ret-simple]]
                                                   ret-foreign-ns [[ret-foreign-ns ret-foreign-alias]]))
                                               ops))
                               distinct
                               (sort-by (comp str first)))
         imports-by-pkg (->> (concat [client-fqcn] extra-imports)
                             (map (fn [fq]
                                    (let [{:keys [package class]} (u/split-fqcn fq)]
                                      [package class])))
                             (group-by first)
                             (into (sorted-map)
                                   (map (fn [[pkg-name entries]]
                                          [pkg-name (vec (sort (distinct (map second entries))))]))))
         imports-by-pkg (if needs-map-entry?
                          (update imports-by-pkg "java.util" (fnil #(vec (sort (distinct (conj % "Map$Entry")))) []))
                          imports-by-pkg)
         imports-by-pkg (if needs-paged-import?
                          (update imports-by-pkg "com.google.api.gax.paging" (fnil #(vec (sort (distinct (conj % "AbstractPagedListResponse")))) []))
                          imports-by-pkg)]
     (str "(ns " core-ns "\n"
          "  (:require\n"
          "   [gcp.dwim :as dwim]\n"
          "   [gcp.global :as g]\n"
          (string/join "\n"
                       (map (fn [[ns-sym alias-sym]]
                              (str "   [" ns-sym " :as " alias-sym "]"))
                            binding-requires))
          ")\n"
          "  (:import\n"
          (string/join "\n"
                       (map (fn [[pkg-name classes]]
                              (str "   (" pkg-name " " (string/join " " classes) ")"))
                            imports-by-pkg))
          "))\n\n"
          "(defonce ^:dynamic *client* nil)\n\n"
          "(defonce *clients (atom {}))\n\n"
          "(defn new-client\n"
          "  \"Creates a fresh, uncached, AutoCloseable " client-simple " instance.\n"
          "   Close with `gcp.global/close!` or manage via `gcp.global/with-client`.\"\n"
          "  ([]\n"
          "   (new-client nil))\n"
          "  ([arg]\n"
          "   " factory-expr "))\n\n"
          "(defn client\n"
          "  \"Returns a cached shared " client-simple " singleton for `arg` (or `*client*` if bound,\n"
          "   or `arg` directly if already a " client-simple " instance).\n"
          "   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`\n"
          "   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown.\"\n"
          "  ([]\n"
          "   (client nil))\n"
          "  ([arg]\n"
          "   (or *client*\n"
          "       (if (instance? " client-simple " arg)\n"
          "         arg\n"
          "         (or (get @*clients arg)\n"
          "             (let [c (new-client arg)]\n"
          "               (swap! *clients assoc arg c)\n"
          "               c))))))\n\n"
          "(defn close-clients!\n"
          "  \"Closes and evicts all cached clients in `*clients`. Optional `opts` forwarded to `g/close!`.\"\n"
          "  ([]\n"
          "   (close-clients! nil))\n"
          "  ([opts]\n"
          "   (let [[old _] (reset-vals! *clients {})]\n"
          "     (doseq [c (vals old)]\n"
          "       (g/close! c opts)))\n"
          "   nil))\n\n"
          "(def registry\n"
          "  {:" core-ns "/client\n"
          "   [:or\n"
          "    {:gcp/key       :" core-ns "/client\n"
          "     :doc           \"A " client-simple " instance"
          (when settings-simple (str ", " settings-simple " map/instance"))
          ", or nil for the default client.\"\n"
          "     :error/message \"a " client-simple
          (when settings-simple (str ", " settings-simple))
          ", or nil for default\"}\n"
          "    (g/instance-schema " client-fqcn ")"
          (when settings-key (str "\n    " (pr-str settings-key)))
          "]\n\n"
          (string/join
            "\n\n"
            (for [{:keys [cmd-key method-name params]} ops]
              (str "   " cmd-key "\n"
                   "   [:map {:closed true :doc \"cmd definition for " client-simple "." method-name "\"}\n"
                   "    [:op {:optional true} [:= " cmd-key "]]\n"
                   "    [:client {:optional true} [:ref :" core-ns "/client]]"
                   (apply str
                          (for [{:keys [kw schema]} params]
                            (str "\n    [" kw " " schema "]")))
                   "]")))
          "})\n\n"
          "(g/include-registry! \"" core-ns "\" registry)\n\n"
          "(def execute! g/execute!)\n\n"
          (string/join
            "\n"
            (for [{:keys [op-name kebab-name cmd-key method-name params ret-simple ret-binding? ret-foreign-alias ret-fqcn paged? paged-spec op-future? resp-conv meta-conv ret-conv semantics]} ops
                  :let [n (count params)
                        param-syms (map :name params)
                        catn-entries (string/join " " (for [{:keys [kw schema]} params]
                                                        (str "[" kw " " schema "]")))
                        arities-str (cond
                                      (= n 0)
                                      (str "  {0 [:catn]\n"
                                           "   1 [:altn\n"
                                           "      [:cmd [:catn [:cmd " cmd-key "]]]\n"
                                           "      [:client [:catn [:client :" core-ns "/client]]]]}")

                                      (= n 1)
                                      (let [{:keys [kw]} (first params)]
                                        (str "  {1 [:altn\n"
                                             "      [:cmd [:catn [:cmd " cmd-key "]]]\n"
                                             "      [" kw " [:catn " catn-entries "]]]\n"
                                             "   2 [:altn\n"
                                             "      [:client-" (name kw) " [:catn [:client :" core-ns "/client] " catn-entries "]]]}"))

                                      :else
                                      (str "  {1 [:altn\n"
                                           "      [:cmd [:catn [:cmd " cmd-key "]]]]\n"
                                           "   " n " [:altn\n"
                                           "      [:params [:catn " catn-entries "]]]\n"
                                           "   " (inc n) " [:altn\n"
                                           "      [:client-params [:catn [:client :" core-ns "/client] " catn-entries "]]]}"))
                        java-args (string/join " " (for [{:keys [name to-java]} params]
                                                     (to-java name)))
                        returns-line (cond
                                       op-future?
                                       (let [resp-kw (cond
                                                       (:empty? resp-conv) ":nil"
                                                       (:schema-kw resp-conv) (pr-str (:schema-kw resp-conv))
                                                       :else ":any")
                                             meta-kw (when-let [mk (:schema-kw meta-conv)]
                                                       (str " :metadata " (pr-str mk)))]
                                         (str "   :returns   {:future :operation-future :schema " resp-kw meta-kw "}\n"))

                                       paged?
                                       (case (:kind paged-spec)
                                         :aggregated-map
                                         (str "   :returns   {:schema " (:schema paged-spec) "}\n")

                                         :seq
                                         (str "   :returns   {:collection :lazy-seq :schema "
                                              (if-let [sk (:schema-kw paged-spec)] (pr-str sk) ":any")
                                              "}\n")

                                         "   :returns   {:collection :lazy-seq :schema :any}\n")

                                       (= "void" ret-fqcn)
                                       "   :returns   {:schema :nil}\n"

                                       (= "com.google.protobuf.Empty" ret-fqcn)
                                       "   :returns   {:schema :nil}\n"

                                       (or ret-binding? ret-foreign-alias)
                                       (if-let [sk (:schema-kw ret-conv)]
                                         (str "   :returns   {:schema " (pr-str sk) "}\n")
                                         (str "   :returns   {:schema :any}\n"))

                                       :else
                                       (str "   :returns   {:handle true :class '" ret-fqcn "}\n"))]]
              (str "#!----------------------------------------------------------------------------------------------------------------------\n"
                   "#! " op-name "\n\n"
                   "(def ^:private " op-name "-arities\n"
                   arities-str ")\n\n"
                   "(dwim/defdwim ->" op-name "\n"
                   "  {:facade    " facade-ns "/" kebab-name "\n"
                   "   :cmd       " cmd-key "\n"
                   (when default-group
                     (str "   :group     " (pr-str default-group) "\n"))
                   "   :semantics " semantics "\n"
                   "   :java/method " (pr-str method-name) "\n"
                   returns-line
                   "   :arities   " op-name "-arities\n"
                   "   :normalize (fn [{:keys [cmd client"
                   (when (seq param-syms) (str " " (string/join " " param-syms)))
                   "]}]\n"
                   "                (or (some-> cmd (assoc :op " cmd-key "))\n"
                   "                    (cond-> {:op " cmd-key
                   (apply str (for [{:keys [kw name]} params]
                                (str "\n                             " kw " " name)))
                   "}\n"
                   "                      (some? client) (assoc :client client))))})\n\n"
                   "(defmethod g/-execute! " cmd-key " [{c :client"
                   (when (seq param-syms) (str " :keys [" (string/join " " param-syms) "]"))
                   "}]\n"
                   "  (let [^" client-simple " cli (client c)]\n"
                   (if op-future?
                     (str "    (g/wrap-operation-future\n"
                          "      (." method-name " cli"
                          (when (seq java-args) (str " " java-args))
                          ")\n"
                          "      " (:to-edn-expr resp-conv)
                          (when meta-conv (str "\n      " (:to-edn-expr meta-conv)))
                          ")))\n")
                     (str "    (let [" (when paged? "^AbstractPagedListResponse ") "response (." method-name " cli"
                          (when (seq java-args) (str " " java-args))
                          ")]\n"
                          (cond
                            paged?
                            (case (:kind paged-spec)
                              :aggregated-map
                              (str "      (into {}\n"
                                   "            (map (fn [^Map$Entry e]\n"
                                   "                   [(.getKey e) (" (get-in paged-spec [:val-conv :to-edn-expr]) " (.getValue e))]))\n"
                                   "            (.iterateAll response)))))\n")

                              :seq
                              (str "      (map " (get-in paged-spec [:elem-conv :to-edn-expr]) " (seq (.iterateAll response))))))\n")

                              "      (map identity (seq (.iterateAll response))))))\n")

                            (= "void" ret-fqcn)
                            "      nil)))\n"

                            ret-binding?
                            (str "      (" ret-simple "/to-edn response))))\n")

                            ret-foreign-alias
                            (str "      (" ret-foreign-alias "/" ret-simple "-to-edn response))))\n")

                            :else
                            (str "      ;; Returns " ret-fqcn " handle directly (refine if unwrapping/to-edn is desired)\n"
                                 "      response))))\n")))))))))))

(defn render-facade-ops-clj
  "Renders an initial facade namespace delegating each discovered RPC operation to
   its corresponding .core namespace, plus Design A discover and build-info stubs.

   Options:
   - :sub-ns  optional sub-namespace segment for secondary clients (e.g. \"multipart-upload\")"
  ([pkg-key client-fqcn]
   (render-facade-ops-clj pkg-key client-fqcn {}))
  ([pkg-key client-fqcn {:keys [sub-ns]}]
   (let [ns-seg (pkg-key->ns-segment pkg-key)
         facade-ns (if sub-ns (str "gcp." ns-seg "." (name sub-ns)) (str "gcp." ns-seg))
         rpc-map (client-rpc-methods pkg-key client-fqcn)]
     (str "(ns " facade-ns "\n"
          "  (:require\n"
          "   [" facade-ns ".core :as core]\n"
          "   [gcp.global :as g]\n"
          "   [gcp.global.discovery :as discovery]))\n\n"
          "(def client core/client)\n\n"
          "(def new-client core/new-client)\n\n"
          "(def close-clients! core/close-clients!)\n\n"
          "(defn discover\n"
          "  \"Unified discovery & validation entry point for " facade-ns ".\"\n"
          "  ([] (discovery/discover '" facade-ns "))\n"
          "  ([action & args] (apply discovery/discover '" facade-ns " action args)))\n\n"
          "(defn build-info\n"
          "  \"Returns build and SDK version metadata for " facade-ns ".\"\n"
          "  []\n"
          "  ;; TODO: implement build-info metadata\n"
          "  {:package '" facade-ns "})\n\n"
          "#!----------------------------------------------------------------------------------------------------------------------\n\n"
          (string/join
            "\n"
            (for [[meth-name _] rpc-map
                  :let [kebab-name (camel->kebab meth-name)
                        op-name (camel->pascal meth-name)]]
              (str "(defn " kebab-name " [& args]\n"
                   "  (g/execute! (core/->" op-name " (vec args))))\n")))))))

(defn scaffold-ops!
  "Introspects a parsed client for pkg-key and emits initial core.clj and facade files.
   Works for both primary package clients and secondary sub-clients inside existing packages.
   Requires the package's worktree to be synced first.

   Options:
   - :client-fqcn     explicit client FQCN (defaults to first entry in :client-fqcns)
   - :sub-ns          optional sub-namespace segment (e.g. \"multipart-upload\" -> gcp.<pkg>.multipart-upload)
   - :settings-fqcn   override Settings/Config FQCN (e.g. TransferManagerConfig)
   - :client-factory  override Java client instantiation expression
   - :dry-run?        preview generated file paths without writing (default false)
   - :overwrite?      overwrite existing core.clj / facade files (default false)"
  ([pkg-key]
   (scaffold-ops! pkg-key {}))
  ([pkg-key {:keys [client-fqcn sub-ns settings-fqcn settings-require settings-schema extra-imports client-factory group dry-run? overwrite?]
             :or {dry-run? false overwrite? false}}]
   (let [pkg (p/as-pkg pkg-key)
         target-client (or client-fqcn (first (:client-fqcns pkg)))
         _ (when-not target-client
             (throw (ex-info (str "No :client-fqcn provided or configured in :client-fqcns for " pkg-key)
                             {:pkg-key pkg-key})))
         ns-seg (pkg-key->ns-segment pkg-key)
         file-seg (pkg-key->file-segment pkg-key)
         sub-file (when sub-ns (pkg-key->file-segment sub-ns))
         pkg-root (io/file layout/packages-root ns-seg)
         main-dir (if sub-file
                    (io/file pkg-root "src/main/gcp" file-seg)
                    (io/file pkg-root "src/main/gcp"))
         core-file (if sub-file
                     (io/file main-dir sub-file "core.clj")
                     (io/file main-dir file-seg "core.clj"))
         facade-file (if sub-file
                       (io/file main-dir (str sub-file ".clj"))
                       (io/file main-dir (str file-seg ".clj")))
         render-opts (cond-> {}
                       sub-ns (assoc :sub-ns sub-ns)
                       settings-fqcn (assoc :settings-fqcn settings-fqcn)
                       settings-require (assoc :settings-require settings-require)
                       settings-schema (assoc :settings-schema settings-schema)
                       extra-imports (assoc :extra-imports extra-imports)
                       client-factory (assoc :client-factory client-factory)
                       group (assoc :group group))
         plan-map {:spec {:name (if sub-ns
                                  (symbol (str (:name pkg) "." (name sub-ns)))
                                  (:name pkg))}
                   :dirs []
                   :files [{:path core-file
                            :content (render-core-ops-clj pkg-key target-client render-opts)}
                           {:path facade-file
                            :content (render-facade-ops-clj pkg-key target-client render-opts)}]
                   :snippets {}}]
     (scaffold! plan-map :dry-run? (boolean dry-run?) :overwrite? (boolean overwrite?)))))

(comment
  ;; Preview discovery & scaffold for a new monorepo package:
  (discover :developer-knowledge)
  (bootstrap! :developer-knowledge {:dry-run? true})
  (bootstrap! :developer-knowledge)
  ;; After (sync!) and certifying bindings, emit initial core & facade operations:
  (scaffold-ops! :developer-knowledge {:dry-run? true}))
