(ns gcp.dev.packages.developer-knowledge
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.developer-knowledge."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :developer-knowledge)

(def main-namespaces
  ['gcp.developer-knowledge.core
   'gcp.developer-knowledge])

(def client-fqcns
  ["com.google.developers.knowledge.v1.DeveloperKnowledgeClient"])

(def package
  {:name                     'gcp.developer-knowledge
   :lib                      'com.github.pkpkpk/gcp.developer-knowledge
   :description              "edn bindings for the google-cloud-developer-knowledge sdk"
   :package-root             (io/file layout/packages-root "developer-knowledge")
   :bindings-target-root     (io/file layout/packages-root "developer-knowledge/src/bindings")
   :state-root               (io/file layout/state-root "developer-knowledge")
   :type                     :static
   :monorepo?                true
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-developer-knowledge"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-developerknowledge"
   :main-namespaces          main-namespaces
   :client-fqcns             client-fqcns
   :facades                  [{:facade-ns   'gcp.developer-knowledge
                               :core-ns     'gcp.developer-knowledge.core
                               :client-fqcn "com.google.developers.knowledge.v1.DeveloperKnowledgeClient"}]
   :api-roots                ["com.google.developers.knowledge.v1.DeveloperKnowledgeClient"
                              "com.google.developers.knowledge.v1.DeveloperKnowledgeSettings"]
   :certify-roots            ["com.google.developers.knowledge.v1.Answer"
                              "com.google.developers.knowledge.v1.AnswerQueryRequest"
                              "com.google.developers.knowledge.v1.AnswerQueryResponse"
                              "com.google.developers.knowledge.v1.BatchGetDocumentsRequest"
                              "com.google.developers.knowledge.v1.BatchGetDocumentsResponse"
                              "com.google.developers.knowledge.v1.Document"
                              "com.google.developers.knowledge.v1.DocumentChunk"
                              "com.google.developers.knowledge.v1.DocumentName"
                              "com.google.developers.knowledge.v1.GetDocumentRequest"
                              "com.google.developers.knowledge.v1.SearchDocumentChunksRequest"
                              "com.google.developers.knowledge.v1.SearchDocumentChunksResponse"]
   :custom-namespace-mappings '{com.google.developers.knowledge.v1.DeveloperKnowledgeSettings gcp.developer-knowledge.DeveloperKnowledgeSettings}
   :exempt-types             #{"com.google.developers.knowledge.v1.DeveloperKnowledgeClient.SearchDocumentChunksPagedResponse"}
   :include                  ["/google-cloud-developer-knowledge/src/main/java/com/google/developers/knowledge/v1"
                              "/proto-google-cloud-developer-knowledge-v1/src/main/java/com/google/developers/knowledge/v1"]
   :exclude                  ["/google-cloud-developer-knowledge/src/main/java/com/google/developers/knowledge/v1/stub"]
   :package-prefixes         #{"com.google.developers.knowledge"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.developer-knowledge."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.developer-knowledge."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-developer-knowledge releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.developer-knowledge."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.developer-knowledge."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.developer-knowledge."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.developer-knowledge files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.developer-knowledge.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.developer-knowledge class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.developer-knowledge update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.developer-knowledge manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.developer-knowledge per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.developer-knowledge namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.developer-knowledge."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.developer-knowledge API types grouped by category."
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
  ;; 3-tier gcp.developer-knowledge update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "DeveloperKnowledgeClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
