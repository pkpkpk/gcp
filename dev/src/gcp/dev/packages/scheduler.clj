(ns gcp.dev.packages.scheduler
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.scheduler."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :scheduler)

(def main-namespaces
  ['gcp.scheduler.core
   'gcp.scheduler])

(def client-fqcns
  ["com.google.cloud.scheduler.v1.CloudSchedulerClient"])

(def package
  {:name                       'gcp.scheduler
   :lib                        'com.github.pkpkpk/gcp.scheduler
   :description                "edn bindings for the google-cloud-scheduler sdk"
   :package-root               (io/file layout/packages-root "scheduler")
   :bindings-target-root       (io/file layout/packages-root "scheduler/src/bindings")
   :state-root                 (io/file layout/state-root "scheduler")
   :type                       :static
   :monorepo?                  true
   :googleapis/mvn-org         "com.google.cloud"
   :googleapis/mvn-artifact    "google-cloud-scheduler"
   :googleapis/git-repo        "google-cloud-java"
   :googleapis/git-repo-root   "java-scheduler"
   :main-namespaces            main-namespaces
   :client-fqcns               client-fqcns
   :facades                    [{:facade-ns   'gcp.scheduler
                                 :core-ns     'gcp.scheduler.core
                                 :client-fqcn "com.google.cloud.scheduler.v1.CloudSchedulerClient"}]
   :api-roots                  ["com.google.cloud.scheduler.v1.CloudSchedulerClient"
                                "com.google.cloud.scheduler.v1.CloudSchedulerSettings"]
   :certify-roots              ["com.google.cloud.scheduler.v1.AppEngineHttpTarget"
                                "com.google.cloud.scheduler.v1.AppEngineRouting"
                                "com.google.cloud.scheduler.v1.CreateJobRequest"
                                "com.google.cloud.scheduler.v1.DeleteJobRequest"
                                "com.google.cloud.scheduler.v1.GetJobRequest"
                                "com.google.cloud.scheduler.v1.HttpTarget"
                                "com.google.cloud.scheduler.v1.Job"
                                "com.google.cloud.scheduler.v1.JobName"
                                "com.google.cloud.scheduler.v1.ListJobsRequest"
                                "com.google.cloud.scheduler.v1.ListJobsResponse"
                                "com.google.cloud.scheduler.v1.LocationName"
                                "com.google.cloud.scheduler.v1.OAuthToken"
                                "com.google.cloud.scheduler.v1.OidcToken"
                                "com.google.cloud.scheduler.v1.PauseJobRequest"
                                "com.google.cloud.scheduler.v1.ProjectName"
                                "com.google.cloud.scheduler.v1.PubsubTarget"
                                "com.google.cloud.scheduler.v1.ResumeJobRequest"
                                "com.google.cloud.scheduler.v1.RetryConfig"
                                "com.google.cloud.scheduler.v1.RunJobRequest"
                                "com.google.cloud.scheduler.v1.UpdateJobRequest"]
   :custom-namespace-mappings  '{com.google.cloud.scheduler.v1.CloudSchedulerSettings gcp.scheduler.CloudSchedulerSettings}
   :exempt-types               #{"com.google.cloud.scheduler.v1.CloudSchedulerClient.ListJobsPagedResponse"
                                 "com.google.cloud.scheduler.v1.CloudSchedulerClient.ListLocationsPagedResponse"}
   :include                    ["/google-cloud-scheduler/src/main/java/com/google/cloud/scheduler/v1"
                                "/proto-google-cloud-scheduler-v1/src/main/java/com/google/cloud/scheduler/v1"]
   :exclude                    ["/google-cloud-scheduler/src/main/java/com/google/cloud/scheduler/v1/stub"]
   :package-prefixes           #{"com.google.cloud.scheduler"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.scheduler."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.scheduler."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-scheduler releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.scheduler."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.scheduler."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.scheduler."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.scheduler files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.scheduler.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.scheduler class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.scheduler update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.scheduler manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.scheduler per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.scheduler namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.scheduler."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.scheduler API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))

(defn user-types
  "Returns topologically ordered peer types reachable from client-fqcns."
  ([] (apply upd/user-types client-fqcns))
  ([& fqcns] (apply upd/user-types fqcns)))

(defn client-methods
  "Returns cleaned method signatures for client-fqcn (or across all clients)."
  ([] (into {} (map (juxt identity client-methods)) client-fqcns))
  ([client-fqcn] (map upd/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))

(comment
  ;; 3-tier gcp.scheduler update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "CloudSchedulerClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
