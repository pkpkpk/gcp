(ns gcp.dev.packages.iam-admin
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.iam-admin."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :iam-admin)

(def main-namespaces
  ['gcp.iam-admin.core
   'gcp.iam-admin])

(def client-fqcns
  ["com.google.cloud.iam.admin.v1.IAMClient"])

(def package
  {:name                     'gcp.iam-admin
   :lib                      'com.github.pkpkpk/gcp.iam-admin
   :description              "edn bindings for the google-iam-admin sdk"
   :package-root             (io/file layout/packages-root "iam-admin")
   :bindings-target-root     (io/file layout/packages-root "iam-admin/src/bindings")
   :state-root               (io/file layout/state-root "iam-admin")
   :type                     :static
   :monorepo?                true
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-iam-admin"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-iam-admin"
   :main-namespaces          main-namespaces
   :client-fqcns             client-fqcns
   :facades                  [{:facade-ns   'gcp.iam-admin
                               :core-ns     'gcp.iam-admin.core
                               :client-fqcn "com.google.cloud.iam.admin.v1.IAMClient"}]
   :api-roots                ["com.google.cloud.iam.admin.v1.IAMClient"
                              "com.google.cloud.iam.admin.v1.IAMSettings"]
   :certify-roots            ["com.google.iam.admin.v1.AuditData"
                              "com.google.iam.admin.v1.CreateRoleRequest"
                              "com.google.iam.admin.v1.CreateServiceAccountKeyRequest"
                              "com.google.iam.admin.v1.CreateServiceAccountRequest"
                              "com.google.iam.admin.v1.DeleteRoleRequest"
                              "com.google.iam.admin.v1.DeleteServiceAccountKeyRequest"
                              "com.google.iam.admin.v1.DeleteServiceAccountRequest"
                              "com.google.iam.admin.v1.DisableServiceAccountKeyRequest"
                              "com.google.iam.admin.v1.DisableServiceAccountRequest"
                              "com.google.iam.admin.v1.EnableServiceAccountKeyRequest"
                              "com.google.iam.admin.v1.EnableServiceAccountRequest"
                              "com.google.iam.admin.v1.GetRoleRequest"
                              "com.google.iam.admin.v1.GetServiceAccountKeyRequest"
                              "com.google.iam.admin.v1.GetServiceAccountRequest"
                              "com.google.iam.admin.v1.KeyName"
                              "com.google.iam.admin.v1.LintPolicyRequest"
                              "com.google.iam.admin.v1.LintPolicyResponse"
                              "com.google.iam.admin.v1.LintResult"
                              "com.google.iam.admin.v1.ListRolesRequest"
                              "com.google.iam.admin.v1.ListRolesResponse"
                              "com.google.iam.admin.v1.ListServiceAccountKeysRequest"
                              "com.google.iam.admin.v1.ListServiceAccountKeysResponse"
                              "com.google.iam.admin.v1.ListServiceAccountsRequest"
                              "com.google.iam.admin.v1.ListServiceAccountsResponse"
                              "com.google.iam.admin.v1.PatchServiceAccountRequest"
                              "com.google.iam.admin.v1.Permission"
                              "com.google.iam.admin.v1.ProjectName"
                              "com.google.iam.admin.v1.QueryAuditableServicesRequest"
                              "com.google.iam.admin.v1.QueryAuditableServicesResponse"
                              "com.google.iam.admin.v1.QueryGrantableRolesRequest"
                              "com.google.iam.admin.v1.QueryGrantableRolesResponse"
                              "com.google.iam.admin.v1.QueryTestablePermissionsRequest"
                              "com.google.iam.admin.v1.QueryTestablePermissionsResponse"
                              "com.google.iam.admin.v1.Role"
                              "com.google.iam.admin.v1.ServiceAccount"
                              "com.google.iam.admin.v1.ServiceAccountKey"
                              "com.google.iam.admin.v1.ServiceAccountName"
                              "com.google.iam.admin.v1.SignBlobRequest"
                              "com.google.iam.admin.v1.SignBlobResponse"
                              "com.google.iam.admin.v1.SignJwtRequest"
                              "com.google.iam.admin.v1.SignJwtResponse"
                              "com.google.iam.admin.v1.UndeleteRoleRequest"
                              "com.google.iam.admin.v1.UndeleteServiceAccountRequest"
                              "com.google.iam.admin.v1.UndeleteServiceAccountResponse"
                              "com.google.iam.admin.v1.UpdateRoleRequest"
                              "com.google.iam.admin.v1.UploadServiceAccountKeyRequest"
                              "com.google.iam.admin.v1.WorkforcePoolAttributeSyncEventLog"]
   :custom-namespace-mappings '{com.google.cloud.iam.admin.v1.IAMSettings gcp.iam-admin.IAMSettings}
   :exempt-types             #{"com.google.cloud.iam.admin.v1.IAMClient.ListRolesPagedResponse"
                               "com.google.cloud.iam.admin.v1.IAMClient.ListServiceAccountsPagedResponse"
                               "com.google.cloud.iam.admin.v1.IAMClient.QueryGrantableRolesPagedResponse"
                               "com.google.cloud.iam.admin.v1.IAMClient.QueryTestablePermissionsPagedResponse"
                               "com.google.iam.admin.v1.Iam"}
   :include                  ["/google-iam-admin/src/main/java/com/google/cloud/iam/admin/v1"
                              "/proto-google-iam-admin-v1/src/main/java/com/google/iam/admin/v1"]
   :exclude                  ["/google-iam-admin/src/main/java/com/google/cloud/iam/admin/v1/stub"]
   :package-prefixes         #{"com.google.cloud.iam.admin" "com.google.iam.admin"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.iam-admin."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.iam-admin."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-iam-admin releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.iam-admin."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.iam-admin."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.iam-admin."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.iam-admin files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.iam-admin.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.iam-admin class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.iam-admin update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.iam-admin manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.iam-admin per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.iam-admin namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.iam-admin."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.iam-admin API types grouped by category."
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
  ;; 3-tier gcp.iam-admin update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "IAMClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
