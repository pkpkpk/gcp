(ns gcp.build.release
  (:require
   [clojure.string :as string]
   [gcp.build.contracts :as contracts]
   [gcp.build.core :as core]
   [gcp.build.gate :as gate]
   [gcp.build.global :as global]
   [gcp.build.publishability :as pub]
   [gcp.build.util :as util]
   [gcp.dev.pkg.changelog :as changelog]
   [gcp.dev.pkg.git :as git]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.util :as dev-util]))

(defn assert-release-ready!
  "Asserts manifest.edn exists, aligns with deps.edn SDK version, has no stale bindings,
   passes Layer 1 publishability lint, has an updated CHANGELOG.md entry, and passes
   composite-hash test gates."
  [pkg & [{:keys [require-cloud? require-judge? require-arity-fuzz? skip-changelog? allow-breaking-contracts?]
           :or   {require-cloud? false require-judge? false require-arity-fuzz? false skip-changelog? false allow-breaking-contracts? false}}]]
  (let [manifest (sync/load-manifest pkg)
        manifest-ver (or (:googleapis/mvn-release manifest) (:version manifest))
        deps-ver (sync/deps-sdk-version pkg)]
    (when-not manifest-ver
      (throw (ex-info (str "Missing manifest.edn or :googleapis/mvn-release for " (:name pkg))
                      {:package (:name pkg)})))
    (when (not= manifest-ver deps-ver)
      (throw (ex-info (str "SDK version mismatch between manifest.edn (" manifest-ver
                           ") and deps.edn (" deps-ver ") for " (:name pkg))
                      {:package (:name pkg)
                       :manifest-version manifest-ver
                       :deps-version deps-ver})))
    (let [stale (core/stale-bindings pkg)]
      (when (seq stale)
        (throw (ex-info (str (count stale) " binding(s) are stale or uncertified for " (:name pkg))
                        {:package (:name pkg)
                         :stale-count (count stale)
                         :stale-bindings stale}))))
    (pub/assert-lint-passed! pkg)
    (when-not allow-breaking-contracts?
      (contracts/assert-contracts-compatible! pkg))
    (when-not skip-changelog?
      (let [gst      (global/status)
            gver     (or (:next-version gst) (:current-version gst))
            next-ver (:version (core/inspect-package pkg gver))]
        (changelog/assert-changelog-ready! pkg next-ver)))
    (gate/assert-tests-passed! pkg {:require-cloud?      require-cloud?
                                    :require-judge?      require-judge?
                                    :require-arity-fuzz? require-arity-fuzz?})))

(defn deploy-global
  [snapshot? & {:keys [skip-changelog?] :or {skip-changelog? false}}]
  (let [repo-root (dev-util/get-gcp-repo-root)
        package-root (:package-root reg/global)
        rel-path (dev-util/relative-path repo-root package-root)]
    (when (git/dirty? repo-root rel-path)
      (throw (ex-info "Cannot deploy global: directory is dirty." {:package "global"})))
    (let [{:keys [package version published-version needs-deploy? dirty? hash pom]}
          (global/build-result snapshot?)]
      (cond
        (or dirty? (string/ends-with? version "-DIRTY"))
        (throw (ex-info "Refusing to deploy DIRTY version of gcp.global"
                        {:package "global" :version published-version}))

        (or needs-deploy? snapshot?)
        (do
          (when-not skip-changelog?
            (let [clean-version (string/replace version #"-SNAPSHOT$" "")]
              (changelog/assert-changelog-ready! reg/global clean-version)))
          (println "Deploying global version:" published-version)
          (util/deploy pom)
          (when (and needs-deploy? (not snapshot?) (not dirty?))
            (global/write-state! hash version)))

        :else
        (println "Global package up to date, skipping Clojars deploy:" published-version))
      {:package package
       :version version
       :published-version published-version
       :deployed? needs-deploy?})))

(defn deploy-wrapper [pkg global-version snapshot?
                      & {:keys [skip-verify? require-cloud? require-judge? require-arity-fuzz? skip-changelog? allow-breaking-contracts?]}]
  (let [repo-root (dev-util/get-gcp-repo-root)
        package-root (:package-root pkg)
        rel-path (dev-util/relative-path repo-root package-root)]
    (when (git/dirty? repo-root rel-path)
      (throw (ex-info (str "Cannot deploy " (:name pkg) ": directory is dirty.")
                      {:package (:name pkg)})))
    (when-not skip-verify?
      (assert-release-ready! pkg {:require-cloud?            require-cloud?
                                  :require-judge?            require-judge?
                                  :require-arity-fuzz?       require-arity-fuzz?
                                  :skip-changelog?           skip-changelog?
                                  :allow-breaking-contracts? allow-breaking-contracts?}))
    (let [{:keys [package version published-version needs-deploy? dirty? pom next-state]}
          (core/build-package-result pkg global-version snapshot?)]
      (cond
        (or dirty? (string/ends-with? version "-DIRTY"))
        (throw (ex-info (str "Refusing to deploy DIRTY version of " (:name pkg))
                        {:package (:name pkg) :version published-version}))

        (or needs-deploy? snapshot?)
        (do
          (println "Deploying" (:name pkg) "version:" published-version)
          (util/deploy pom)
          (when (and needs-deploy? (not snapshot?) (not dirty?) next-state)
            (core/write-state! pkg next-state)))

        :else
        (println "Package" (:name pkg) "up to date, skipping Clojars deploy:" published-version))
      {:package package
       :version version
       :published-version published-version
       :deployed? needs-deploy?})))

(defn release-many
  [packages & {:keys [snapshot? skip-verify? require-cloud? require-judge? require-arity-fuzz? skip-changelog? allow-breaking-contracts?]}]
  (let [repo-root (dev-util/get-gcp-repo-root)]
    (println "Starting release orchestration for:" (map :name packages))
    ;; 1. Check if the repo root is on main and completely clean
    (when (not= "main" (git/current-branch repo-root))
      (throw (ex-info "Must be on main branch to release." {})))
    (let [status-out (or (try (git/run-git repo-root "status" "--porcelain") (catch Exception _ "")) "")
          dirty-lines (remove string/blank? (string/split-lines status-out))]
      (when (seq dirty-lines)
        (throw (ex-info "Working tree is dirty. Commit your changes before releasing."
                        {:status dirty-lines}))))

    ;; 2. Deploy global first
    (let [global-info (deploy-global snapshot? :skip-changelog? skip-changelog?)
          published-global-version (:published-version global-info)
          initial-info (if (:deployed? global-info) [global-info] [])
          deployed-info (atom initial-info)]
      ;; 3. Deploy requested wrapper packages
      (doseq [pkg packages]
        (let [info (deploy-wrapper pkg published-global-version snapshot?
                                   :skip-verify?              skip-verify?
                                   :require-cloud?            require-cloud?
                                   :require-judge?            require-judge?
                                   :require-arity-fuzz?       require-arity-fuzz?
                                   :skip-changelog?           skip-changelog?
                                   :allow-breaking-contracts? allow-breaking-contracts?)]
          (when (:deployed? info)
            (swap! deployed-info conj info))))
      (if (empty? @deployed-info)
        (println "Nothing new to deploy. All packages are up to date.")
        ;; 4. Commit dev/state/
        (let [msg-parts (map (fn [{:keys [package version]}] (str package "-" version)) @deployed-info)
              commit-msg (str "deploy " (string/join ", " msg-parts))]
          (println "Committing state files with message:" commit-msg)
          (git/commit-states repo-root commit-msg)
          ;; 5. Tag repository
          (doseq [{:keys [package version]} @deployed-info]
            (let [tag-name (str package "-" version)]
              (println "Creating tag:" tag-name)
              (git/tag repo-root tag-name)))
          ;; 6. Push to origin
          (println "Pushing branch and tags to origin...")
          (git/push-release repo-root)
          (println "Release complete!"))))))
