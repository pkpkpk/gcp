(ns gcp.dev.packages.secretmanager
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.secretmanager."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :secretmanager)

(def main-namespaces
  ['gcp.secretmanager.core
   'gcp.secretmanager])

(def client-fqcns
  ["com.google.cloud.secretmanager.v1.SecretManagerServiceClient"])

(def package
  {:name                     'gcp.secretmanager
   :lib                      'com.github.pkpkpk/gcp.secretmanager
   :description              "edn bindings for the google-cloud-secretmanager sdk"
   :package-root             (io/file layout/packages-root "secretmanager")
   :bindings-target-root     (io/file layout/packages-root "secretmanager/src/bindings")
   :state-root               (io/file layout/state-root "secretmanager")
   :type                     :static
   :monorepo?                true
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-secretmanager"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-secretmanager"
   :main-namespaces          main-namespaces
   :client-fqcns             client-fqcns
   :facades                  [{:facade-ns   'gcp.secretmanager
                               :core-ns     'gcp.secretmanager.core
                               :client-fqcn "com.google.cloud.secretmanager.v1.SecretManagerServiceClient"}]
   :api-roots                ["com.google.cloud.secretmanager.v1.SecretManagerServiceClient"
                              "com.google.cloud.secretmanager.v1.SecretManagerServiceSettings"]
   :certify-roots            ["com.google.cloud.secretmanager.v1.AccessSecretVersionRequest"
                              "com.google.cloud.secretmanager.v1.AccessSecretVersionResponse"
                              "com.google.cloud.secretmanager.v1.AddSecretVersionRequest"
                              "com.google.cloud.secretmanager.v1.Backup"
                              "com.google.cloud.secretmanager.v1.BackupName"
                              "com.google.cloud.secretmanager.v1.CloudSqlSingleUserCredentials"
                              "com.google.cloud.secretmanager.v1.CreateBackupRequest"
                              "com.google.cloud.secretmanager.v1.CreateSecretRequest"
                              "com.google.cloud.secretmanager.v1.CryptoKeyName"
                              "com.google.cloud.secretmanager.v1.CustomerManagedEncryption"
                              "com.google.cloud.secretmanager.v1.CustomerManagedEncryptionStatus"
                              "com.google.cloud.secretmanager.v1.DeleteBackupRequest"
                              "com.google.cloud.secretmanager.v1.DeleteSecretRequest"
                              "com.google.cloud.secretmanager.v1.DestroySecretVersionRequest"
                              "com.google.cloud.secretmanager.v1.DisableSecretVersionRequest"
                              "com.google.cloud.secretmanager.v1.EnableManagedRotationRequest"
                              "com.google.cloud.secretmanager.v1.EnableSecretVersionRequest"
                              "com.google.cloud.secretmanager.v1.GetBackupRequest"
                              "com.google.cloud.secretmanager.v1.GetSecretRequest"
                              "com.google.cloud.secretmanager.v1.GetSecretVersionRequest"
                              "com.google.cloud.secretmanager.v1.ListBackupsRequest"
                              "com.google.cloud.secretmanager.v1.ListBackupsResponse"
                              "com.google.cloud.secretmanager.v1.ListSecretVersionsRequest"
                              "com.google.cloud.secretmanager.v1.ListSecretVersionsResponse"
                              "com.google.cloud.secretmanager.v1.ListSecretsRequest"
                              "com.google.cloud.secretmanager.v1.ListSecretsResponse"
                              "com.google.cloud.secretmanager.v1.LocationName"
                              "com.google.cloud.secretmanager.v1.OperationMetadata"
                              "com.google.cloud.secretmanager.v1.ProjectName"
                              "com.google.cloud.secretmanager.v1.Replication"
                              "com.google.cloud.secretmanager.v1.ReplicationStatus"
                              "com.google.cloud.secretmanager.v1.RestoreBackupRequest"
                              "com.google.cloud.secretmanager.v1.RotateSecretRequest"
                              "com.google.cloud.secretmanager.v1.Rotation"
                              "com.google.cloud.secretmanager.v1.Secret"
                              "com.google.cloud.secretmanager.v1.SecretName"
                              "com.google.cloud.secretmanager.v1.SecretPayload"
                              "com.google.cloud.secretmanager.v1.SecretVersion"
                              "com.google.cloud.secretmanager.v1.SecretVersionName"
                              "com.google.cloud.secretmanager.v1.Topic"
                              "com.google.cloud.secretmanager.v1.UpdateBackupRequest"
                              "com.google.cloud.secretmanager.v1.UpdateSecretRequest"]
   :custom-namespace-mappings '{com.google.cloud.secretmanager.v1.SecretManagerServiceSettings gcp.secretmanager.SecretManagerServiceSettings}
   :exempt-types             #{"com.google.cloud.secretmanager.v1.SecretManagerServiceClient.ListSecretsPagedResponse"
                               "com.google.cloud.secretmanager.v1.SecretManagerServiceClient.ListSecretVersionsPagedResponse"
                               "com.google.cloud.secretmanager.v1.SecretOperationsServiceClient"
                               "com.google.cloud.secretmanager.v1.SecretOperationsServiceSettings"}
   :include                  ["/google-cloud-secretmanager/src/main/java/com/google/cloud/secretmanager/v1"
                              "/proto-google-cloud-secretmanager-v1/src/main/java/com/google/cloud/secretmanager/v1"]
   :exclude                  ["/google-cloud-secretmanager/src/main/java/com/google/cloud/secretmanager/v1/stub"]
   :package-prefixes         #{"com.google.cloud.secretmanager"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.secretmanager."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.secretmanager."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-secretmanager releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.secretmanager."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.secretmanager."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.secretmanager."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.secretmanager files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.secretmanager.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.secretmanager class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.secretmanager update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.secretmanager manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.secretmanager per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.secretmanager namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.secretmanager."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.secretmanager API types grouped by category."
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
  ;; 3-tier gcp.secretmanager update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "SecretManagerServiceClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
