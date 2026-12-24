(ns gcp.dev.packages.iam-policy
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.iam-policy."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :iam-policy)

(def main-namespaces
  ['gcp.iam-policy.policies.core
   'gcp.iam-policy.policies
   'gcp.iam-policy.access-policies.core
   'gcp.iam-policy.access-policies
   'gcp.iam-policy.policy-bindings.core
   'gcp.iam-policy.policy-bindings
   'gcp.iam-policy.principal-access-boundary-policies.core
   'gcp.iam-policy.principal-access-boundary-policies])

(def client-fqcns
  ["com.google.iam.v2.PoliciesClient"
   "com.google.iam.v3.AccessPoliciesClient"
   "com.google.iam.v3.PolicyBindingsClient"
   "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient"])

(def package
  {:name                     'gcp.iam-policy
   :lib                      'com.github.pkpkpk/gcp.iam-policy
   :description              "edn bindings for the google-iam-policy sdk"
   :package-root             (io/file layout/packages-root "iam-policy")
   :bindings-target-root     (io/file layout/packages-root "iam-policy/src/bindings")
   :state-root               (io/file layout/state-root "iam-policy")
   :type                     :static
   :monorepo?                true
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-iam-policy"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-iam-policy"
   :main-namespaces          main-namespaces
   :client-fqcns             client-fqcns
   :facades                  [{:facade-ns   'gcp.iam-policy.policies
                               :core-ns     'gcp.iam-policy.policies.core
                               :client-fqcn "com.google.iam.v2.PoliciesClient"}
                              {:facade-ns   'gcp.iam-policy.access-policies
                               :core-ns     'gcp.iam-policy.access-policies.core
                               :client-fqcn "com.google.iam.v3.AccessPoliciesClient"}
                              {:facade-ns   'gcp.iam-policy.policy-bindings
                               :core-ns     'gcp.iam-policy.policy-bindings.core
                               :client-fqcn "com.google.iam.v3.PolicyBindingsClient"}
                              {:facade-ns   'gcp.iam-policy.principal-access-boundary-policies
                               :core-ns     'gcp.iam-policy.principal-access-boundary-policies.core
                               :client-fqcn "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient"}]
   :api-roots                ["com.google.iam.v2.PoliciesClient"
                              "com.google.iam.v2.PoliciesSettings"
                              "com.google.iam.v3.AccessPoliciesClient"
                              "com.google.iam.v3.AccessPoliciesSettings"
                              "com.google.iam.v3.PolicyBindingsClient"
                              "com.google.iam.v3.PolicyBindingsSettings"
                              "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient"
                              "com.google.iam.v3.PrincipalAccessBoundaryPoliciesSettings"]
   :custom-namespace-mappings '{com.google.iam.v2.PoliciesSettings gcp.iam-policy.PoliciesSettings
                                com.google.iam.v3.AccessPoliciesSettings gcp.iam-policy.AccessPoliciesSettings
                                com.google.iam.v3.PolicyBindingsSettings gcp.iam-policy.PolicyBindingsSettings
                                com.google.iam.v3.PrincipalAccessBoundaryPoliciesSettings gcp.iam-policy.PrincipalAccessBoundaryPoliciesSettings}
   :exempt-types             #{"com.google.iam.v2.PoliciesClient.ListPoliciesPagedResponse"
                               "com.google.iam.v3.AccessPoliciesClient.ListAccessPoliciesPagedResponse"
                               "com.google.iam.v3.AccessPoliciesClient.SearchAccessPolicyBindingsPagedResponse"
                               "com.google.iam.v3.PolicyBindingsClient.ListPolicyBindingsPagedResponse"
                               "com.google.iam.v3.PolicyBindingsClient.SearchTargetPolicyBindingsPagedResponse"
                               "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient.ListPrincipalAccessBoundaryPoliciesPagedResponse"
                               "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient.SearchPrincipalAccessBoundaryPolicyBindingsPagedResponse"}
   :include                  ["/google-iam-policy/src/main/java/com/google/iam/v2"
                              "/google-iam-policy/src/main/java/com/google/iam/v3"]
   :exclude                  ["/google-iam-policy/src/main/java/com/google/iam/v2/stub"
                              "/google-iam-policy/src/main/java/com/google/iam/v3/stub"]
   :package-prefixes         #{"com.google.iam.v2.PoliciesClient"
                               "com.google.iam.v2.PoliciesSettings"
                               "com.google.iam.v3.AccessPoliciesClient"
                               "com.google.iam.v3.AccessPoliciesSettings"
                               "com.google.iam.v3.PolicyBindingsClient"
                               "com.google.iam.v3.PolicyBindingsSettings"
                               "com.google.iam.v3.PrincipalAccessBoundaryPoliciesClient"
                               "com.google.iam.v3.PrincipalAccessBoundaryPoliciesSettings"}
   :support-packages         [:iam-policy-protos]})

(def protos-package
  {:name                     'gcp.iam-policy-protos
   :lib                      'com.github.pkpkpk/gcp.iam-policy-protos
   :description              "edn bindings for proto-google-iam v2/v3"
   :package-root             (io/file layout/packages-root "iam-policy")
   :bindings-target-root     (io/file layout/packages-root "iam-policy/src/bindings")
   :state-root               (io/file layout/state-root "iam-policy-protos")
   :type                     :static
   :monorepo?                true
   :googleapis/mvn-org       "com.google.api.grpc"
   :googleapis/mvn-artifact  "proto-google-iam-v3"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-iam"
   :certify-roots            ["com.google.iam.v2.CreatePolicyRequest"
                              "com.google.iam.v2.DeletePolicyRequest"
                              "com.google.iam.v2.DenyRule"
                              "com.google.iam.v2.GetPolicyRequest"
                              "com.google.iam.v2.ListPoliciesRequest"
                              "com.google.iam.v2.ListPoliciesResponse"
                              "com.google.iam.v2.Policy"
                              "com.google.iam.v2.PolicyOperationMetadata"
                              "com.google.iam.v2.PolicyRule"
                              "com.google.iam.v2.UpdatePolicyRequest"
                              "com.google.iam.v3.AccessPolicy"
                              "com.google.iam.v3.AccessPolicyDetails"
                              "com.google.iam.v3.AccessPolicyName"
                              "com.google.iam.v3.AccessPolicyRule"
                              "com.google.iam.v3.CreateAccessPolicyRequest"
                              "com.google.iam.v3.CreatePolicyBindingRequest"
                              "com.google.iam.v3.CreatePrincipalAccessBoundaryPolicyRequest"
                              "com.google.iam.v3.DeleteAccessPolicyRequest"
                              "com.google.iam.v3.DeletePolicyBindingRequest"
                              "com.google.iam.v3.DeletePrincipalAccessBoundaryPolicyRequest"
                              "com.google.iam.v3.FolderLocationName"
                              "com.google.iam.v3.GetAccessPolicyRequest"
                              "com.google.iam.v3.GetPolicyBindingRequest"
                              "com.google.iam.v3.GetPrincipalAccessBoundaryPolicyRequest"
                              "com.google.iam.v3.ListAccessPoliciesRequest"
                              "com.google.iam.v3.ListAccessPoliciesResponse"
                              "com.google.iam.v3.ListPolicyBindingsRequest"
                              "com.google.iam.v3.ListPolicyBindingsResponse"
                              "com.google.iam.v3.ListPrincipalAccessBoundaryPoliciesRequest"
                              "com.google.iam.v3.ListPrincipalAccessBoundaryPoliciesResponse"
                              "com.google.iam.v3.LocationName"
                              "com.google.iam.v3.OperationMetadata"
                              "com.google.iam.v3.OrganizationLocationName"
                              "com.google.iam.v3.PolicyBinding"
                              "com.google.iam.v3.PolicyBindingName"
                              "com.google.iam.v3.PrincipalAccessBoundaryPolicy"
                              "com.google.iam.v3.PrincipalAccessBoundaryPolicyDetails"
                              "com.google.iam.v3.PrincipalAccessBoundaryPolicyName"
                              "com.google.iam.v3.PrincipalAccessBoundaryPolicyRule"
                              "com.google.iam.v3.SearchAccessPolicyBindingsRequest"
                              "com.google.iam.v3.SearchAccessPolicyBindingsResponse"
                              "com.google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsRequest"
                              "com.google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsResponse"
                              "com.google.iam.v3.SearchTargetPolicyBindingsRequest"
                              "com.google.iam.v3.SearchTargetPolicyBindingsResponse"
                              "com.google.iam.v3.UpdateAccessPolicyRequest"
                              "com.google.iam.v3.UpdatePolicyBindingRequest"
                              "com.google.iam.v3.UpdatePrincipalAccessBoundaryPolicyRequest"]
   :include                  ["/proto-google-iam-v2/src/main/java/com/google/iam/v2"
                              "/proto-google-iam-v3/src/main/java/com/google/iam/v3"]
   :package-prefixes         #{"com.google.iam.v2" "com.google.iam.v3"}})

(reg/register! pkg-key package)
(reg/register! :iam-policy-protos protos-package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.iam-policy."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.iam-policy."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-iam-policy releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.iam-policy."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.iam-policy."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.iam-policy."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.iam-policy files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.iam-policy.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.iam-policy class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.iam-policy update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.iam-policy manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.iam-policy per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.iam-policy namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.iam-policy."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.iam-policy API types grouped by category."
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
  ;; 3-tier gcp.iam-policy update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "PoliciesClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
