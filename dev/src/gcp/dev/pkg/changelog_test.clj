(ns gcp.dev.pkg.changelog-test
  (:require
    [clojure.java.io :as io]
    [clojure.string :as string]
    [clojure.test :refer [deftest is testing]]
    [gcp.dev.pkg.changelog :as cl])
  (:import
    (java.io File)
    (java.nio.file Files)
    (java.nio.file.attribute FileAttribute)))

(defn- temp-dir
  ^File [prefix]
  (.toFile (Files/createTempDirectory prefix (make-array FileAttribute 0))))

(defn- rules-set
  [lint-res]
  (into #{} (map :rule) (:violations lint-res)))

(deftest lint-section-quality-rules
  (testing "accepts clean runtime-only and Keep a Changelog sections"
    (let [rt (str "- Upstream SDK unchanged (`com.google.cloud/google-cloud-tasks` `2.106.0`).\n"
                  "- Runtime: bumped `gcp.global` to `2026.12.29.120856` — AOT-safe `defdwim` ([global changelog](../global/CHANGELOG.md)).")
          res (cl/lint-section rt)]
      (is (:ok? res))
      (is (empty? (:violations res))))

    (let [sub (str "- Upstream SDK unchanged (`com.google.cloud/google-cloud-storage` `2.82.0`).\n"
                   "- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).\n\n"
                   "### Added\n"
                   "- Declared `org.clojure/data.fressian 1.0.0` in `deps.edn`.\n\n"
                   "### Fixed\n"
                   "- Hardened `hive-writer` rotation counters.")
          res (cl/lint-section sub {:evidence {:global-changed? true
                                               :next-global-version "2026.12.29.120856"
                                               :deps-diff {:added {'org.clojure/data.fressian {:mvn/version "1.0.0"}}}}})]
      (is (:ok? res))))

  (testing "rejects raw SHA, WIP, internal tier, maintenance stub, empty, and draft marker"
    (is (contains? (rules-set (cl/lint-section "- 2da1221 support run/tasks")) :raw-commit-sha))
    (is (contains? (rules-set (cl/lint-section "- gcs modernization WIP")) :wip-noise))
    (is (contains? (rules-set (cl/lint-section "- Tier: `:superficial`")) :internal-tier-jargon))
    (is (contains? (rules-set (cl/lint-section "- Maintenance release.")) :opaque-maintenance-stub))
    (is (contains? (rules-set (cl/lint-section "Just prose with no bullets.")) :empty-section))
    (is (contains? (rules-set (cl/lint-section (str cl/draft-marker "\n\n- Something"))) :unresolved-draft)))

  (testing "enforces evidence coherence checks"
    (let [ev {:global-changed? true
              :next-global-version "2026.12.29.120856"
              :deps-diff {:added {'org.clojure/data.fressian {:mvn/version "1.0.0"}}}
              :contracts {:breaking [{:op 'gcp.storage/foo :kind :removed-op}]}}
          bad "- Updated storage helpers."
          rs  (rules-set (cl/lint-section bad {:evidence ev}))]
      (is (contains? rs :missing-breaking-section))
      (is (contains? rs :missing-global-ref))
      (is (contains? rs :missing-dep-mention)))

    (let [g-bad "### Changed\n- AOT-safe `defdwim`."
          g-ok  "<!-- SUMMARY: AOT-safe defdwim and centralized execute!. -->\n\n### Changed\n- AOT-safe `defdwim`."]
      (is (contains? (rules-set (cl/lint-section g-bad {:evidence {:global? true}})) :missing-global-summary))
      (is (:ok? (cl/lint-section g-ok {:evidence {:global? true}}))))))

(deftest legacy-sections-do-not-fail-next-version-gate
  (let [dir (temp-dir "gcp-cl-legacy-")]
    (try
      (spit (io/file dir "CHANGELOG.md")
            (str "# Changelog\n\n"
                 "## 2.106.0.2 (2026-12-29)\n\n"
                 "- Upstream SDK unchanged (`com.google.cloud/google-cloud-tasks` `2.106.0`).\n"
                 "- Runtime: bumped `gcp.global` to `2026.12.29.120856` ([global changelog](../global/CHANGELOG.md)).\n\n"
                 "## 2.106.0.1 (2026-12-27)\n\n"
                 "- 0e0dc57 old legacy SHA entry WIP\n"
                 "- Maintenance release.\n"))
      (let [fake-pkg {:name 'gcp.tasks :package-root dir}
            st-new   (cl/changelog-status fake-pkg "2.106.0.2")
            st-old   (cl/changelog-status fake-pkg "2.106.0.1")]
        (is (:ready? st-new))
        (is (empty? (:lint-violations st-new)))
        (is (not (:ready? st-old)))
        (is (contains? (set (map :rule (:lint-violations st-old))) :raw-commit-sha)))
      (finally
        (doseq [f (reverse (file-seq dir))] (.delete ^File f))))))

(deftest classify-materiality-routing
  (is (= :global-release
         (cl/classify-materiality {:global? true})))
  (is (= :runtime-or-superficial
         (cl/classify-materiality {:global? false
                                   :generated-facades ["src/main/gcp/tasks.clj"]
                                   :global-changed? true})))
  (is (= :additive-regen
         (cl/classify-materiality {:global? false
                                   :bindings {:added ["src/bindings/gcp/foo/Bar.clj"]}
                                   :upstream-tier :regenerate})))
  (is (= :substantive
         (cl/classify-materiality {:global? false
                                   :handwritten-files ["src/main/gcp/storage/aux.clj"]
                                   :deps-diff {:added {'org.clojure/data.fressian {:mvn/version "1.0.0"}}}})))
  (is (= :substantive
         (cl/classify-materiality {:global? false
                                   :contracts {:breaking [{:op 'gcp.foo/bar :kind :removed-op}]}}))))

(deftest global-summary-and-runtime-renderer
  (let [content (str "# Changelog\n\n"
                     "## 2026.12.29.120856 (2026-12-29)\n\n"
                     "<!-- SUMMARY: AOT-safe defdwim with lazy arities and centralized execute!. -->\n\n"
                     "### Changed\n"
                     "- Pure-data `defdwim` expansion.\n")]
    (is (= "AOT-safe defdwim with lazy arities and centralized execute!."
           (cl/extract-summary content "2026.12.29.120856")))
    (is (= ["2026.12.29.120856"] (cl/list-versions content))))

  (let [ev {:package 'gcp.tasks
            :sdk-artifact "com.google.cloud/google-cloud-tasks"
            :sdk-version "2.106.0"
            :prev-sdk-version "2.106.0"
            :sdk-changed? false
            :global-changed? true
            :next-global-version "2026.12.29.120856"
            :global-summaries [{:version "2026.12.29.120856"
                                :summary "AOT-safe defdwim and centralized execute!."}]}
        body (cl/render-runtime-or-superficial ev)]
    (is (string/includes? body "gcp.global"))
    (is (string/includes? body "../global/CHANGELOG.md"))
    (is (:ok? (cl/lint-section body {:evidence ev})))))

(deftest render-structured-draft-is-lint-clean
  (let [ev {:package 'gcp.storage
            :sdk-artifact "com.google.cloud/google-cloud-storage"
            :sdk-version "2.82.0"
            :sdk-changed? false
            :global-changed? true
            :next-global-version "2026.12.29.120856"
            :deps-diff {:added {'org.clojure/data.fressian {:mvn/version "1.0.0"}}}
            :clj-kondo-export {:status :added}
            :handwritten-files ["src/main/gcp/storage/aux.clj" "src/main/gcp/storage/core.clj"]
            :mechanical-migrations [:centralized-execute]}
        body (cl/render-structured-draft ev)]
    (is (:ok? (cl/lint-section body {:evidence ev})))
    (is (string/includes? body "data.fressian"))
    (is (string/includes? body "gcp.global/execute!"))))

(deftest collect-release-evidence-real-repo
  (testing "storage detects dep addition, aux handwritten files, kondo export, global bump, and excludes noise"
    (let [ev (cl/collect-release-evidence :storage)]
      (is (contains? (get-in ev [:deps-diff :added]) 'org.clojure/data.fressian))
      (is (= :added (get-in ev [:clj-kondo-export :status])))
      (is (true? (:global-changed? ev)))
      (is (some #(string/includes? % "aux") (:handwritten-files ev)))
      (is (not-any? #(= "CHANGELOG.md" %) (:handwritten-files ev)))
      (is (not-any? #(string/starts-with? % "test/") (:handwritten-files ev)))
      (is (some #{:centralized-execute} (:mechanical-migrations ev)))))

  (testing "secretmanager excludes CHANGELOG.md/test and reports global bump + kondo export"
    (let [ev (cl/collect-release-evidence :secretmanager)]
      (is (true? (:global-changed? ev)))
      (is (= :added (get-in ev [:clj-kondo-export :status])))
      (is (not-any? #(= "CHANGELOG.md" %) (:handwritten-files ev)))
      (is (not-any? #(string/starts-with? % "test/") (:handwritten-files ev)))))

  (testing "global computes non-DIRTY deterministic version"
    (let [ev (cl/collect-release-evidence :global)]
      (is (true? (:global? ev)))
      (is (string? (:next-version ev)))
      (is (not (string/includes? (:next-version ev) "DIRTY")))
      (is (re-matches #"\d{4}\.\d{2}\.\d{2}\.\d{6}" (:next-version ev))))))
