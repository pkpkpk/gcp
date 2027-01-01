(ns gcp.dev.packages.compute
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.compute."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :compute)

(def main-namespaces
  ['gcp.compute.instances.core
   'gcp.compute.instances
   'gcp.compute.zone-operations.core
   'gcp.compute.zone-operations
   'gcp.compute.region-operations.core
   'gcp.compute.region-operations
   'gcp.compute.global-operations.core
   'gcp.compute.global-operations
   'gcp.compute.disks.core
   'gcp.compute.disks
   'gcp.compute.images.core
   'gcp.compute.images
   'gcp.compute.machine-types.core
   'gcp.compute.machine-types
   'gcp.compute.zones.core
   'gcp.compute.zones
   'gcp.compute.regions.core
   'gcp.compute.regions
   'gcp.compute.projects.core
   'gcp.compute.projects])

(def client-fqcns
  ["com.google.cloud.compute.v1.InstancesClient"
   "com.google.cloud.compute.v1.ZoneOperationsClient"
   "com.google.cloud.compute.v1.RegionOperationsClient"
   "com.google.cloud.compute.v1.GlobalOperationsClient"
   "com.google.cloud.compute.v1.DisksClient"
   "com.google.cloud.compute.v1.ImagesClient"
   "com.google.cloud.compute.v1.MachineTypesClient"
   "com.google.cloud.compute.v1.ZonesClient"
   "com.google.cloud.compute.v1.RegionsClient"
   "com.google.cloud.compute.v1.ProjectsClient"])

(def package
  {:name                      'gcp.compute
   :lib                       'com.github.pkpkpk/gcp.compute
   :description               "edn bindings for the google-cloud-compute sdk"
   :package-root              (io/file layout/packages-root "compute")
   :bindings-target-root      (io/file layout/packages-root "compute/src/bindings")
   :state-root                (io/file layout/state-root "compute")
   :type                      :static
   :monorepo?                 true
   :googleapis/mvn-org        "com.google.cloud"
   :googleapis/mvn-artifact   "google-cloud-compute"
   :googleapis/git-repo       "google-cloud-java"
   :googleapis/git-repo-root  "java-compute"
   :main-namespaces           main-namespaces
   :client-fqcns              client-fqcns
   :facades                   [{:facade-ns   'gcp.compute.instances
                                :core-ns     'gcp.compute.instances.core
                                :client-fqcn "com.google.cloud.compute.v1.InstancesClient"}
                               {:facade-ns   'gcp.compute.zone-operations
                                :core-ns     'gcp.compute.zone-operations.core
                                :client-fqcn "com.google.cloud.compute.v1.ZoneOperationsClient"}
                               {:facade-ns   'gcp.compute.region-operations
                                :core-ns     'gcp.compute.region-operations.core
                                :client-fqcn "com.google.cloud.compute.v1.RegionOperationsClient"}
                               {:facade-ns   'gcp.compute.global-operations
                                :core-ns     'gcp.compute.global-operations.core
                                :client-fqcn "com.google.cloud.compute.v1.GlobalOperationsClient"}
                               {:facade-ns   'gcp.compute.disks
                                :core-ns     'gcp.compute.disks.core
                                :client-fqcn "com.google.cloud.compute.v1.DisksClient"}
                               {:facade-ns   'gcp.compute.images
                                :core-ns     'gcp.compute.images.core
                                :client-fqcn "com.google.cloud.compute.v1.ImagesClient"}
                               {:facade-ns   'gcp.compute.machine-types
                                :core-ns     'gcp.compute.machine-types.core
                                :client-fqcn "com.google.cloud.compute.v1.MachineTypesClient"}
                               {:facade-ns   'gcp.compute.zones
                                :core-ns     'gcp.compute.zones.core
                                :client-fqcn "com.google.cloud.compute.v1.ZonesClient"}
                               {:facade-ns   'gcp.compute.regions
                                :core-ns     'gcp.compute.regions.core
                                :client-fqcn "com.google.cloud.compute.v1.RegionsClient"}
                               {:facade-ns   'gcp.compute.projects
                                :core-ns     'gcp.compute.projects.core
                                :client-fqcn "com.google.cloud.compute.v1.ProjectsClient"}]
   :api-roots                 ["com.google.cloud.compute.v1.InstancesClient"
                               "com.google.cloud.compute.v1.InstancesSettings"
                               "com.google.cloud.compute.v1.ZoneOperationsClient"
                               "com.google.cloud.compute.v1.ZoneOperationsSettings"
                               "com.google.cloud.compute.v1.RegionOperationsClient"
                               "com.google.cloud.compute.v1.RegionOperationsSettings"
                               "com.google.cloud.compute.v1.GlobalOperationsClient"
                               "com.google.cloud.compute.v1.GlobalOperationsSettings"
                               "com.google.cloud.compute.v1.DisksClient"
                               "com.google.cloud.compute.v1.DisksSettings"
                               "com.google.cloud.compute.v1.ImagesClient"
                               "com.google.cloud.compute.v1.ImagesSettings"
                               "com.google.cloud.compute.v1.MachineTypesClient"
                               "com.google.cloud.compute.v1.MachineTypesSettings"
                               "com.google.cloud.compute.v1.ZonesClient"
                               "com.google.cloud.compute.v1.ZonesSettings"
                               "com.google.cloud.compute.v1.RegionsClient"
                               "com.google.cloud.compute.v1.RegionsSettings"
                               "com.google.cloud.compute.v1.ProjectsClient"
                               "com.google.cloud.compute.v1.ProjectsSettings"]
   :exempt-types              #{"com.google.cloud.compute.v1.Compute"}
   :include                   ["/google-cloud-compute/src/main/java/com/google/cloud/compute/v1"
                               "/proto-google-cloud-compute-v1/src/main/java/com/google/cloud/compute/v1"]
   :exclude                   ["/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/stub"
                               "/proto-google-cloud-compute-v1/src/main/java/com/google/cloud/compute/v1/Compute.java"]
   :package-prefixes          #{"com.google.cloud.compute"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.compute."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.compute."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-compute releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.compute."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.compute."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.compute."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.compute files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.compute.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.compute class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.compute update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.compute manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.compute per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.compute namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.compute."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.compute API types grouped by category."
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
  ;; 3-tier gcp.compute update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "InstancesClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
