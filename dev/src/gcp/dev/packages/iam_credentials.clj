(ns gcp.dev.packages.iam-credentials
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.iam-credentials."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :iam-credentials)

(def main-namespaces
  ['gcp.iam-credentials.core
   'gcp.iam-credentials])

(def client-fqcns
  ["com.google.cloud.iam.credentials.v1.IamCredentialsClient"])

(def package
  {:name                     'gcp.iam-credentials
   :lib                      'com.github.pkpkpk/gcp.iam-credentials
   :description              "edn bindings for the google-cloud-iamcredentials sdk"
   :package-root             (io/file layout/packages-root "iam-credentials")
   :bindings-target-root     (io/file layout/packages-root "iam-credentials/src/bindings")
   :state-root               (io/file layout/state-root "iam-credentials")
   :type                     :static
   :monorepo?                true
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-iamcredentials"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-iamcredentials"
   :main-namespaces          main-namespaces
   :client-fqcns             client-fqcns
   :facades                  [{:facade-ns   'gcp.iam-credentials
                               :core-ns     'gcp.iam-credentials.core
                               :client-fqcn "com.google.cloud.iam.credentials.v1.IamCredentialsClient"}]
   :api-roots                ["com.google.cloud.iam.credentials.v1.IamCredentialsClient"
                              "com.google.cloud.iam.credentials.v1.IamCredentialsSettings"]
   :certify-roots            ["com.google.cloud.iam.credentials.v1.GenerateAccessTokenRequest"
                              "com.google.cloud.iam.credentials.v1.GenerateAccessTokenResponse"
                              "com.google.cloud.iam.credentials.v1.GenerateIdTokenRequest"
                              "com.google.cloud.iam.credentials.v1.GenerateIdTokenResponse"
                              "com.google.cloud.iam.credentials.v1.ServiceAccountName"
                              "com.google.cloud.iam.credentials.v1.SignBlobRequest"
                              "com.google.cloud.iam.credentials.v1.SignBlobResponse"
                              "com.google.cloud.iam.credentials.v1.SignJwtRequest"
                              "com.google.cloud.iam.credentials.v1.SignJwtResponse"]
   :custom-namespace-mappings '{com.google.cloud.iam.credentials.v1.IamCredentialsSettings gcp.iam-credentials.IamCredentialsSettings}
   :include                  ["/google-cloud-iamcredentials/src/main/java/com/google/cloud/iam/credentials/v1"
                              "/proto-google-cloud-iamcredentials-v1/src/main/java/com/google/cloud/iam/credentials/v1"]
   :exclude                  ["/google-cloud-iamcredentials/src/main/java/com/google/cloud/iam/credentials/v1/stub"]
   :package-prefixes         #{"com.google.cloud.iam.credentials"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.iam-credentials."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.iam-credentials."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-iamcredentials releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.iam-credentials."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.iam-credentials."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.iam-credentials."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.iam-credentials files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.iam-credentials.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.iam-credentials class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.iam-credentials update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.iam-credentials manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.iam-credentials per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.iam-credentials namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.iam-credentials."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.iam-credentials API types grouped by category."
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
  ;; 3-tier gcp.iam-credentials update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "IamCredentialsClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
