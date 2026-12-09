(ns gcp.dev.bigquery
  "REPL workflow and 3-tier update protocol for gcp.bigquery."
  (:require
   [gcp.dev :as dev]
   [gcp.dev.bigquery.generators]
   [gcp.dev.packages :as p]
   [gcp.dev.packages.sync :as sync]
   [gcp.dev.update :as upd]))

(def pkg-key :bigquery)

(def main-namespaces
  ['gcp.bigquery.core
   'gcp.bigquery.aux
   'gcp.bigquery])

(defn fetch!
  "Fetches all upstream commits and tags for gcp.bigquery."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.bigquery."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-bigquery releases and resolved monorepo tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.bigquery."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.bigquery."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.bigquery."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.bigquery files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.bigquery.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single BigQuery class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.bigquery update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.bigquery manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.bigquery per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main BigQuery namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.bigquery."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified BigQuery API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))

(defn user-types
  "Returns topologically ordered peer types reachable from client-fqcns (defaults to BigQuery client)."
  ([] (user-types "com.google.cloud.bigquery.BigQuery"))
  ([& client-fqcns] (apply dev/user-types client-fqcns)))

(defn client-methods
  "Returns cleaned method signatures for client-fqcn (defaults to com.google.cloud.bigquery.BigQuery)."
  ([] (client-methods "com.google.cloud.bigquery.BigQuery"))
  ([client-fqcn] (map dev/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))

(comment
  ;; 3-tier BigQuery update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "TableResult"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
