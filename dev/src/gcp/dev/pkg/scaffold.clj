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
        deps-map {:paths ["src/bindings" "src/custom" "src/main"]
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
   including placeholder stubs for discovery and build-info."
  [{:keys [pkg-key]}]
  (let [ns-seg (pkg-key->ns-segment pkg-key)]
    (str "(ns gcp." ns-seg "\n"
         "  (:require\n"
         "   [gcp." ns-seg ".core :as core]))\n\n"
         "(def client core/client)\n\n"
         "(defn discovery\n"
         "  \"Returns discovery metadata for gcp." ns-seg ".\"\n"
         "  []\n"
         "  ;; TODO: implement discovery metadata\n"
         "  {:package 'gcp." ns-seg "})\n\n"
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
    "isTerminated" "shutdownNow" "awaitTermination"})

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

(defn render-core-ops-clj
  "Renders an initial packages/<name>/src/main/gcp/<ns>/core.clj from the parsed
   client's RPC methods: client constructor, Malli command registry, execute! multimethod,
   and per-operation dwim/defdwim + defmethod skeletons."
  [pkg-key client-fqcn]
  (let [pkg (p/as-pkg pkg-key)
        ns-seg (pkg-key->ns-segment pkg-key)
        core-ns (str "gcp." ns-seg ".core")
        facade-ns (str "gcp." ns-seg)
        client-simple (fqcn->simple-class client-fqcn)
        settings-fqcn (string/replace client-fqcn #"Client$" "Settings")
        settings-ns (get (:custom-namespace-mappings pkg) (symbol settings-fqcn)
                         (u/fqcn->gcp-ns settings-fqcn))
        settings-simple (fqcn->simple-class settings-fqcn)
        rpc-map (client-rpc-methods pkg-key client-fqcn)
        ops (for [[meth-name overloads] rpc-map
                  :let [primary (primary-request-overload overloads)
                        req-fqcn (str (:type (first (:parameters primary))))
                        ret-fqcn (str (:returnType primary))
                        paged? (paged-response-type? ret-fqcn)
                        op-name (camel->pascal meth-name)
                        kebab-name (camel->kebab meth-name)]]
              {:method-name meth-name
               :op-name op-name
               :kebab-name kebab-name
               :cmd-key (keyword core-ns op-name)
               :req-fqcn req-fqcn
               :req-ns (u/fqcn->gcp-ns req-fqcn)
               :req-key (u/fqcn->gcp-key req-fqcn)
               :req-simple (fqcn->simple-class req-fqcn)
               :ret-fqcn ret-fqcn
               :ret-ns (when-not paged? (u/fqcn->gcp-ns ret-fqcn))
               :ret-simple (fqcn->simple-class ret-fqcn)
               :paged? paged?
               :overloads overloads})
        binding-requires (->> (concat [[settings-ns settings-simple]]
                                      (map (fn [{:keys [req-ns req-simple]}] [req-ns req-simple]) ops)
                                      (keep (fn [{:keys [ret-ns ret-simple]}]
                                              (when ret-ns [ret-ns ret-simple]))
                                            ops))
                              distinct
                              (sort-by (comp str first)))]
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
         "   (" (:package (u/split-fqcn client-fqcn)) " " client-simple ")))\n\n"
         "(defonce ^:dynamic *client* nil)\n\n"
         "(defonce *clients (atom {}))\n\n"
         "(defn client\n"
         "  \"Returns a " client-simple " instance (cached per settings arg).\"\n"
         "  ([]\n"
         "   (client nil))\n"
         "  ([arg]\n"
         "   (or *client*\n"
         "       (if (instance? " client-simple " arg)\n"
         "         arg\n"
         "         (or (get @*clients arg)\n"
         "             (let [c (" client-simple "/create (" settings-simple "/from-edn arg))]\n"
         "               (swap! *clients assoc arg c)\n"
         "               c))))))\n\n"
         "(def registry\n"
         "  {:" core-ns "/client\n"
         "   [:or\n"
         "    {:gcp/key       :" core-ns "/client\n"
         "     :doc           \"A " client-simple " instance, " settings-simple " map/instance, or nil for the default client.\"\n"
         "     :error/message \"a " client-simple ", " settings-simple ", or nil for default\"}\n"
         "    (g/instance-schema " client-fqcn ")\n"
         "    " (pr-str (keyword (str "gcp." ns-seg) settings-simple)) "]\n\n"
         (string/join
           "\n\n"
           (for [{:keys [cmd-key method-name req-key]} ops]
             (str "   " cmd-key "\n"
                  "   [:map {:closed true :doc \"cmd definition for " client-simple "." method-name "\"}\n"
                  "    [:op {:optional true} [:= " cmd-key "]]\n"
                  "    [:client {:optional true} [:ref :" core-ns "/client]]\n"
                  "    [:request " req-key "]]")))
         "})\n\n"
         "(g/include-registry! \"" core-ns "\" registry)\n\n"
         "(defmulti execute! :op)\n\n"
         (string/join
           "\n"
           (for [{:keys [op-name kebab-name cmd-key method-name req-key req-simple ret-simple paged?]} ops]
             (str "#!----------------------------------------------------------------------------------------------------------------------\n"
                  "#! " op-name "\n\n"
                  "(def ^:private " op-name "-arities\n"
                  "  {1 [:altn\n"
                  "      [:cmd [:catn [:cmd " cmd-key "]]]\n"
                  "      [:request [:catn [:request " req-key "]]]]\n"
                  "   2 [:altn\n"
                  "      [:client-request [:catn [:client :" core-ns "/client] [:request " req-key "]]]]})\n\n"
                  "(dwim/defdwim ->" op-name "\n"
                  "  {:facade    " facade-ns "/" kebab-name "\n"
                  "   :cmd       " cmd-key "\n"
                  "   :arities   " op-name "-arities\n"
                  "   :normalize (fn [{:keys [cmd client request]}]\n"
                  "                (or (some-> cmd (assoc :op " cmd-key "))\n"
                  "                    (cond-> {:op      " cmd-key "\n"
                  "                             :request request}\n"
                  "                      (some? client) (assoc :client client))))})\n\n"
                  "(defmethod execute! " cmd-key " [{c :client :keys [request]}]\n"
                  "  (let [cli (client c)\n"
                  "        response (." method-name " cli (" req-simple "/from-edn request))]\n"
                  (if paged?
                    "    ;; TODO: replace identity with the element binding's to-edn fn\n    (map identity (seq (.iterateAll response)))))\n"
                    (str "    (" ret-simple "/to-edn response)))\n"))))))))

(defn render-facade-ops-clj
  "Renders an initial packages/<name>/src/main/gcp/<ns>.clj facade delegating each
   discovered RPC operation to gcp.<ns>.core, plus discovery and build-info stubs."
  [pkg-key client-fqcn]
  (let [ns-seg (pkg-key->ns-segment pkg-key)
        rpc-map (client-rpc-methods pkg-key client-fqcn)]
    (str "(ns gcp." ns-seg "\n"
         "  (:require\n"
         "   [gcp." ns-seg ".core :as core]))\n\n"
         "(def client core/client)\n\n"
         "(defn discovery\n"
         "  \"Returns discovery metadata for gcp." ns-seg ".\"\n"
         "  []\n"
         "  ;; TODO: implement discovery metadata\n"
         "  {:package 'gcp." ns-seg "})\n\n"
         "(defn build-info\n"
         "  \"Returns build and SDK version metadata for gcp." ns-seg ".\"\n"
         "  []\n"
         "  ;; TODO: implement build-info metadata\n"
         "  {:package 'gcp." ns-seg "})\n\n"
         "#!----------------------------------------------------------------------------------------------------------------------\n\n"
         (string/join
           "\n"
           (for [[meth-name _] rpc-map
                 :let [kebab-name (camel->kebab meth-name)
                       op-name (camel->pascal meth-name)]]
             (str "(defn " kebab-name " [& args]\n"
                  "  (core/execute! (core/->" op-name " (vec args))))\n"))))))

(defn scaffold-ops!
  "Introspects the parsed client for pkg-key and emits initial core.clj and facade files.
   Requires the package's worktree to be synced first.

   Options:
   - :client-fqcn  explicit client FQCN (defaults to first entry in :client-fqcns)
   - :dry-run?     preview generated file paths without writing (default false)
   - :overwrite?   overwrite existing core.clj / facade files (default false)"
  ([pkg-key]
   (scaffold-ops! pkg-key {}))
  ([pkg-key {:keys [client-fqcn dry-run? overwrite?] :or {dry-run? false overwrite? false}}]
   (let [pkg (p/as-pkg pkg-key)
         target-client (or client-fqcn (first (:client-fqcns pkg)))
         _ (when-not target-client
             (throw (ex-info (str "No :client-fqcn provided or configured in :client-fqcns for " pkg-key)
                             {:pkg-key pkg-key})))
         ns-seg (pkg-key->ns-segment pkg-key)
         file-seg (pkg-key->file-segment pkg-key)
         pkg-root (io/file layout/packages-root ns-seg)
         plan-map {:spec {:name (:name pkg)}
                   :dirs []
                   :files [{:path (io/file pkg-root "src/main/gcp" file-seg "core.clj")
                            :content (render-core-ops-clj pkg-key target-client)}
                           {:path (io/file pkg-root "src/main/gcp" (str file-seg ".clj"))
                            :content (render-facade-ops-clj pkg-key target-client)}]
                   :snippets {}}]
     (scaffold! plan-map :dry-run? (boolean dry-run?) :overwrite? (boolean overwrite?)))))

(comment
  ;; Preview discovery & scaffold for a new monorepo package:
  (discover :developer-knowledge)
  (bootstrap! :developer-knowledge {:dry-run? true})
  (bootstrap! :developer-knowledge)
  ;; After (sync!) and certifying bindings, emit initial core & facade operations:
  (scaffold-ops! :developer-knowledge {:dry-run? true}))
