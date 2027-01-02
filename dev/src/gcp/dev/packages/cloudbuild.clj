(ns gcp.dev.packages.cloudbuild
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.cloudbuild."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :cloudbuild)

(def main-namespaces
  ['gcp.cloudbuild.core
   'gcp.cloudbuild
   'gcp.cloudbuild.repositories.core
   'gcp.cloudbuild.repositories])

(def client-fqcns
  ["com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient"
   "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient"])

(def package
  {:name                       'gcp.cloudbuild
   :lib                        'com.github.pkpkpk/gcp.cloudbuild
   :description                "edn bindings for the google-cloud-build sdk"
   :package-root               (io/file layout/packages-root "cloudbuild")
   :bindings-target-root       (io/file layout/packages-root "cloudbuild/src/bindings")
   :state-root                 (io/file layout/state-root "cloudbuild")
   :type                       :static
   :monorepo?                  true
   :googleapis/mvn-org         "com.google.cloud"
   :googleapis/mvn-artifact    "google-cloud-build"
   :googleapis/git-repo        "google-cloud-java"
   :googleapis/git-repo-root   "java-cloudbuild"
   :main-namespaces            main-namespaces
   :client-fqcns               client-fqcns
   :facades                    [{:facade-ns   'gcp.cloudbuild
                                 :core-ns     'gcp.cloudbuild.core
                                 :client-fqcn "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient"}
                                {:facade-ns   'gcp.cloudbuild.repositories
                                 :core-ns     'gcp.cloudbuild.repositories.core
                                 :client-fqcn "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient"}]
   :api-roots                  ["com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient"
                                "com.google.cloud.devtools.cloudbuild.v1.CloudBuildSettings"
                                "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient"
                                "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerSettings"]
   :certify-roots              ["com.google.cloudbuild.v1.ApprovalResult"
                                "com.google.cloudbuild.v1.ApproveBuildRequest"
                                "com.google.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesRequest"
                                "com.google.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponse"
                                "com.google.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata"
                                "com.google.cloudbuild.v1.BitbucketServerConfig"
                                "com.google.cloudbuild.v1.BitbucketServerConfigName"
                                "com.google.cloudbuild.v1.BitbucketServerRepository"
                                "com.google.cloudbuild.v1.Build"
                                "com.google.cloudbuild.v1.BuildName"
                                "com.google.cloudbuild.v1.BuildOperationMetadata"
                                "com.google.cloudbuild.v1.BuildTrigger"
                                "com.google.cloudbuild.v1.BuildTriggerName"
                                "com.google.cloudbuild.v1.CancelBuildRequest"
                                "com.google.cloudbuild.v1.CreateBitbucketServerConfigOperationMetadata"
                                "com.google.cloudbuild.v1.CreateBitbucketServerConfigRequest"
                                "com.google.cloudbuild.v1.CreateBuildRequest"
                                "com.google.cloudbuild.v1.CreateBuildTriggerRequest"
                                "com.google.cloudbuild.v1.CreateGitHubEnterpriseConfigOperationMetadata"
                                "com.google.cloudbuild.v1.CreateGitHubEnterpriseConfigRequest"
                                "com.google.cloudbuild.v1.CreateWorkerPoolOperationMetadata"
                                "com.google.cloudbuild.v1.CreateWorkerPoolRequest"
                                "com.google.cloudbuild.v1.DefaultServiceAccount"
                                "com.google.cloudbuild.v1.DefaultServiceAccountName"
                                "com.google.cloudbuild.v1.DeleteBitbucketServerConfigOperationMetadata"
                                "com.google.cloudbuild.v1.DeleteBitbucketServerConfigRequest"
                                "com.google.cloudbuild.v1.DeleteBuildTriggerRequest"
                                "com.google.cloudbuild.v1.DeleteGitHubEnterpriseConfigOperationMetadata"
                                "com.google.cloudbuild.v1.DeleteGitHubEnterpriseConfigRequest"
                                "com.google.cloudbuild.v1.DeleteWorkerPoolOperationMetadata"
                                "com.google.cloudbuild.v1.DeleteWorkerPoolRequest"
                                "com.google.cloudbuild.v1.GetBitbucketServerConfigRequest"
                                "com.google.cloudbuild.v1.GetBuildRequest"
                                "com.google.cloudbuild.v1.GetBuildTriggerRequest"
                                "com.google.cloudbuild.v1.GetDefaultServiceAccountRequest"
                                "com.google.cloudbuild.v1.GetGitHubEnterpriseConfigRequest"
                                "com.google.cloudbuild.v1.GetWorkerPoolRequest"
                                "com.google.cloudbuild.v1.GitHubEnterpriseConfig"
                                "com.google.cloudbuild.v1.ListBitbucketServerConfigsRequest"
                                "com.google.cloudbuild.v1.ListBitbucketServerRepositoriesRequest"
                                "com.google.cloudbuild.v1.ListBuildTriggersRequest"
                                "com.google.cloudbuild.v1.ListBuildsRequest"
                                "com.google.cloudbuild.v1.ListGithubEnterpriseConfigsRequest"
                                "com.google.cloudbuild.v1.ListGithubEnterpriseConfigsResponse"
                                "com.google.cloudbuild.v1.ListWorkerPoolsRequest"
                                "com.google.cloudbuild.v1.LocationName"
                                "com.google.cloudbuild.v1.ProjectName"
                                "com.google.cloudbuild.v1.ReceiveTriggerWebhookRequest"
                                "com.google.cloudbuild.v1.ReceiveTriggerWebhookResponse"
                                "com.google.cloudbuild.v1.RegionalWebhookRequest"
                                "com.google.cloudbuild.v1.RepoSource"
                                "com.google.cloudbuild.v1.RetryBuildRequest"
                                "com.google.cloudbuild.v1.RunBuildTriggerRequest"
                                "com.google.cloudbuild.v1.UpdateBitbucketServerConfigOperationMetadata"
                                "com.google.cloudbuild.v1.UpdateBitbucketServerConfigRequest"
                                "com.google.cloudbuild.v1.UpdateBuildTriggerRequest"
                                "com.google.cloudbuild.v1.UpdateGitHubEnterpriseConfigOperationMetadata"
                                "com.google.cloudbuild.v1.UpdateGitHubEnterpriseConfigRequest"
                                "com.google.cloudbuild.v1.UpdateWorkerPoolOperationMetadata"
                                "com.google.cloudbuild.v1.UpdateWorkerPoolRequest"
                                "com.google.cloudbuild.v1.WebhookRequest"
                                "com.google.cloudbuild.v1.WorkerPool"
                                "com.google.cloudbuild.v1.WorkerPoolName"
                                "com.google.cloudbuild.v2.BatchCreateRepositoriesRequest"
                                "com.google.cloudbuild.v2.BatchCreateRepositoriesResponse"
                                "com.google.cloudbuild.v2.Connection"
                                "com.google.cloudbuild.v2.ConnectionName"
                                "com.google.cloudbuild.v2.CreateConnectionRequest"
                                "com.google.cloudbuild.v2.CreateRepositoryRequest"
                                "com.google.cloudbuild.v2.DeleteConnectionRequest"
                                "com.google.cloudbuild.v2.DeleteRepositoryRequest"
                                "com.google.cloudbuild.v2.FetchGitRefsRequest"
                                "com.google.cloudbuild.v2.FetchGitRefsResponse"
                                "com.google.cloudbuild.v2.FetchLinkableRepositoriesRequest"
                                "com.google.cloudbuild.v2.FetchReadTokenRequest"
                                "com.google.cloudbuild.v2.FetchReadTokenResponse"
                                "com.google.cloudbuild.v2.FetchReadWriteTokenRequest"
                                "com.google.cloudbuild.v2.FetchReadWriteTokenResponse"
                                "com.google.cloudbuild.v2.GetConnectionRequest"
                                "com.google.cloudbuild.v2.GetRepositoryRequest"
                                "com.google.cloudbuild.v2.ListConnectionsRequest"
                                "com.google.cloudbuild.v2.ListRepositoriesRequest"
                                "com.google.cloudbuild.v2.LocationName"
                                "com.google.cloudbuild.v2.OperationMetadata"
                                "com.google.cloudbuild.v2.Repository"
                                "com.google.cloudbuild.v2.RepositoryName"
                                "com.google.cloudbuild.v2.UpdateConnectionRequest"]
   :custom-namespace-mappings  '{com.google.cloud.devtools.cloudbuild.v1.CloudBuildSettings        gcp.cloudbuild.CloudBuildSettings
                                 com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerSettings gcp.cloudbuild.RepositoryManagerSettings}
   :exempt-types               #{"com.google.cloudbuild.v1.Cloudbuild"
                                 "com.google.cloudbuild.v2.CloudBuildProto"
                                 "com.google.cloudbuild.v2.RepositoryManagerProto"
                                 "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient.ListBuildsPagedResponse"
                                 "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient.ListBuildTriggersPagedResponse"
                                 "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient.ListBitbucketServerConfigsPagedResponse"
                                 "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient.ListBitbucketServerRepositoriesPagedResponse"
                                 "com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient.ListWorkerPoolsPagedResponse"
                                 "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient.ListConnectionsPagedResponse"
                                 "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient.ListRepositoriesPagedResponse"
                                 "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerClient.FetchLinkableRepositoriesPagedResponse"}
   :exclude-suffixes           ["OrBuilder.java"]
   :include                    ["/google-cloud-build/src/main/java/com/google/cloud/devtools/cloudbuild/v1"
                                "/google-cloud-build/src/main/java/com/google/cloud/devtools/cloudbuild/v2"
                                "/proto-google-cloud-build-v1/src/main/java/com/google/cloudbuild/v1"
                                "/proto-google-cloud-build-v2/src/main/java/com/google/cloudbuild/v2"]
   :exclude                    ["/google-cloud-build/src/main/java/com/google/cloud/devtools/cloudbuild/v1/stub"
                                "/google-cloud-build/src/main/java/com/google/cloud/devtools/cloudbuild/v2/stub"]
   :package-prefixes           #{"com.google.cloud.devtools.cloudbuild" "com.google.cloudbuild"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.cloudbuild."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.cloudbuild."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-build releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.cloudbuild."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.cloudbuild."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.cloudbuild."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.cloudbuild files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.cloudbuild.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.cloudbuild class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.cloudbuild update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.cloudbuild manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.cloudbuild per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.cloudbuild namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.cloudbuild."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.cloudbuild API types grouped by category."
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
  ;; 3-tier gcp.cloudbuild update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "CloudBuildClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
