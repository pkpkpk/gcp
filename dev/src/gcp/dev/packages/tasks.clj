(ns gcp.dev.packages.tasks
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.tasks."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :tasks)

(def main-namespaces
  ['gcp.tasks.core
   'gcp.tasks])

(def client-fqcns
  ["com.google.cloud.tasks.v2.CloudTasksClient"])

(def package
  {:name                     'gcp.tasks
   :lib                      'com.github.pkpkpk/gcp.tasks
   :description              "edn bindings for the google-cloud-tasks sdk"
   :package-root             (io/file layout/packages-root "tasks")
   :bindings-target-root     (io/file layout/packages-root "tasks/src/bindings")
   :state-root               (io/file layout/state-root "tasks")
   :type                     :static
   :monorepo?                true
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-tasks"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-tasks"
   :main-namespaces          main-namespaces
   :client-fqcns             client-fqcns
   :facades                  [{:facade-ns   'gcp.tasks
                               :core-ns     'gcp.tasks.core
                               :client-fqcn "com.google.cloud.tasks.v2.CloudTasksClient"}]
   :api-roots                ["com.google.cloud.tasks.v2.CloudTasksClient"
                              "com.google.cloud.tasks.v2.CloudTasksSettings"]
   :certify-roots            ["com.google.cloud.tasks.v2.AppEngineHttpRequest"
                              "com.google.cloud.tasks.v2.AppEngineRouting"
                              "com.google.cloud.tasks.v2.Attempt"
                              "com.google.cloud.tasks.v2.BatchCreateTasksMetadata"
                              "com.google.cloud.tasks.v2.BatchCreateTasksRequest"
                              "com.google.cloud.tasks.v2.BatchCreateTasksResponse"
                              "com.google.cloud.tasks.v2.BatchDeleteTasksMetadata"
                              "com.google.cloud.tasks.v2.BatchDeleteTasksRequest"
                              "com.google.cloud.tasks.v2.CmekConfig"
                              "com.google.cloud.tasks.v2.CmekConfigName"
                              "com.google.cloud.tasks.v2.CreateQueueRequest"
                              "com.google.cloud.tasks.v2.CreateTaskRequest"
                              "com.google.cloud.tasks.v2.DeleteQueueRequest"
                              "com.google.cloud.tasks.v2.DeleteTaskRequest"
                              "com.google.cloud.tasks.v2.GetCmekConfigRequest"
                              "com.google.cloud.tasks.v2.GetQueueRequest"
                              "com.google.cloud.tasks.v2.GetTaskRequest"
                              "com.google.cloud.tasks.v2.HttpRequest"
                              "com.google.cloud.tasks.v2.HttpTarget"
                              "com.google.cloud.tasks.v2.ListQueuesRequest"
                              "com.google.cloud.tasks.v2.ListQueuesResponse"
                              "com.google.cloud.tasks.v2.ListTasksRequest"
                              "com.google.cloud.tasks.v2.ListTasksResponse"
                              "com.google.cloud.tasks.v2.LocationName"
                              "com.google.cloud.tasks.v2.OAuthToken"
                              "com.google.cloud.tasks.v2.OidcToken"
                              "com.google.cloud.tasks.v2.PathOverride"
                              "com.google.cloud.tasks.v2.PauseQueueRequest"
                              "com.google.cloud.tasks.v2.ProjectName"
                              "com.google.cloud.tasks.v2.PurgeQueueRequest"
                              "com.google.cloud.tasks.v2.QueryOverride"
                              "com.google.cloud.tasks.v2.Queue"
                              "com.google.cloud.tasks.v2.QueueName"
                              "com.google.cloud.tasks.v2.RateLimits"
                              "com.google.cloud.tasks.v2.ResumeQueueRequest"
                              "com.google.cloud.tasks.v2.RetryConfig"
                              "com.google.cloud.tasks.v2.RunTaskRequest"
                              "com.google.cloud.tasks.v2.StackdriverLoggingConfig"
                              "com.google.cloud.tasks.v2.Task"
                              "com.google.cloud.tasks.v2.TaskName"
                              "com.google.cloud.tasks.v2.UpdateCmekConfigRequest"
                              "com.google.cloud.tasks.v2.UpdateQueueRequest"
                              "com.google.cloud.tasks.v2.UriOverride"]
   :custom-namespace-mappings '{com.google.cloud.tasks.v2.CloudTasksSettings gcp.tasks.CloudTasksSettings}
   :exempt-types             #{"com.google.cloud.tasks.v2.CloudTasksClient.ListLocationsPagedResponse"
                               "com.google.cloud.tasks.v2.CloudTasksClient.ListQueuesPagedResponse"
                               "com.google.cloud.tasks.v2.CloudTasksClient.ListTasksPagedResponse"}
   :include                  ["/google-cloud-tasks/src/main/java/com/google/cloud/tasks/v2"
                              "/proto-google-cloud-tasks-v2/src/main/java/com/google/cloud/tasks/v2"]
   :exclude                  ["/google-cloud-tasks/src/main/java/com/google/cloud/tasks/v2/stub"]
   :package-prefixes         #{"com.google.cloud.tasks"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.tasks."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.tasks."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-tasks releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.tasks."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.tasks."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.tasks."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.tasks files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.tasks.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.tasks class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.tasks update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.tasks manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.tasks per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.tasks namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.tasks."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.tasks API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))

(defn user-types
  "Returns topologically ordered peer types reachable from client-fqcns."
  ([] (apply upd/user-types client-fqcns))
  ([& fqcns] (apply upd/user-types fqcns)))

(defn client-methods
  "Returns cleaned method signatures for client-fqcn (or across all clients)."
  ([] (client-methods (first client-fqcns)))
  ([client-fqcn] (map upd/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))

(comment
  ;; 3-tier gcp.tasks update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "CloudTasksClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
