(ns gcp.dev.packages.run
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.run."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :run)

(def main-namespaces
  ['gcp.run.services.core
   'gcp.run.services
   'gcp.run.jobs.core
   'gcp.run.jobs
   'gcp.run.executions.core
   'gcp.run.executions
   'gcp.run.tasks.core
   'gcp.run.tasks
   'gcp.run.revisions.core
   'gcp.run.revisions
   'gcp.run.worker-pools.core
   'gcp.run.worker-pools
   'gcp.run.instances.core
   'gcp.run.instances
   'gcp.run.builds.core
   'gcp.run.builds
   'gcp.run.source-upload.core
   'gcp.run.source-upload])

(def client-fqcns
  ["com.google.cloud.run.v2.BuildsClient"
   "com.google.cloud.run.v2.ExecutionsClient"
   "com.google.cloud.run.v2.InstancesClient"
   "com.google.cloud.run.v2.JobsClient"
   "com.google.cloud.run.v2.RevisionsClient"
   "com.google.cloud.run.v2.ServicesClient"
   "com.google.cloud.run.v2.SourceUploadClient"
   "com.google.cloud.run.v2.TasksClient"
   "com.google.cloud.run.v2.WorkerPoolsClient"])

(def package
  {:name                       'gcp.run
   :lib                        'com.github.pkpkpk/gcp.run
   :description                "edn bindings for the google-cloud-run sdk"
   :package-root               (io/file layout/packages-root "run")
   :bindings-target-root       (io/file layout/packages-root "run/src/bindings")
   :state-root                 (io/file layout/state-root "run")
   :type                       :static
   :monorepo?                  true
   :googleapis/mvn-org         "com.google.cloud"
   :googleapis/mvn-artifact    "google-cloud-run"
   :googleapis/git-repo        "google-cloud-java"
   :googleapis/git-repo-root   "java-run"
   :main-namespaces            main-namespaces
   :client-fqcns               client-fqcns
   :facades                    [{:facade-ns   'gcp.run.services
                                 :core-ns     'gcp.run.services.core
                                 :client-fqcn "com.google.cloud.run.v2.ServicesClient"}
                                {:facade-ns   'gcp.run.jobs
                                 :core-ns     'gcp.run.jobs.core
                                 :client-fqcn "com.google.cloud.run.v2.JobsClient"}
                                {:facade-ns   'gcp.run.executions
                                 :core-ns     'gcp.run.executions.core
                                 :client-fqcn "com.google.cloud.run.v2.ExecutionsClient"}
                                {:facade-ns   'gcp.run.tasks
                                 :core-ns     'gcp.run.tasks.core
                                 :client-fqcn "com.google.cloud.run.v2.TasksClient"}
                                {:facade-ns   'gcp.run.revisions
                                 :core-ns     'gcp.run.revisions.core
                                 :client-fqcn "com.google.cloud.run.v2.RevisionsClient"}
                                {:facade-ns   'gcp.run.worker-pools
                                 :core-ns     'gcp.run.worker-pools.core
                                 :client-fqcn "com.google.cloud.run.v2.WorkerPoolsClient"}
                                {:facade-ns   'gcp.run.instances
                                 :core-ns     'gcp.run.instances.core
                                 :client-fqcn "com.google.cloud.run.v2.InstancesClient"}
                                {:facade-ns   'gcp.run.builds
                                 :core-ns     'gcp.run.builds.core
                                 :client-fqcn "com.google.cloud.run.v2.BuildsClient"}
                                {:facade-ns   'gcp.run.source-upload
                                 :core-ns     'gcp.run.source-upload.core
                                 :client-fqcn "com.google.cloud.run.v2.SourceUploadClient"}]
   :api-roots                  ["com.google.cloud.run.v2.BuildsClient"
                                "com.google.cloud.run.v2.BuildsSettings"
                                "com.google.cloud.run.v2.ExecutionsClient"
                                "com.google.cloud.run.v2.ExecutionsSettings"
                                "com.google.cloud.run.v2.InstancesClient"
                                "com.google.cloud.run.v2.InstancesSettings"
                                "com.google.cloud.run.v2.JobsClient"
                                "com.google.cloud.run.v2.JobsSettings"
                                "com.google.cloud.run.v2.RevisionsClient"
                                "com.google.cloud.run.v2.RevisionsSettings"
                                "com.google.cloud.run.v2.ServicesClient"
                                "com.google.cloud.run.v2.ServicesSettings"
                                "com.google.cloud.run.v2.SourceUploadClient"
                                "com.google.cloud.run.v2.SourceUploadSettings"
                                "com.google.cloud.run.v2.TasksClient"
                                "com.google.cloud.run.v2.TasksSettings"
                                "com.google.cloud.run.v2.WorkerPoolsClient"
                                "com.google.cloud.run.v2.WorkerPoolsSettings"]
   :certify-roots              ["com.google.cloud.run.v2.AmbientNetworking"
                                "com.google.cloud.run.v2.BinaryAuthorization"
                                "com.google.cloud.run.v2.BuildConfig"
                                "com.google.cloud.run.v2.BuildInfo"
                                "com.google.cloud.run.v2.BuildWorkerPoolName"
                                "com.google.cloud.run.v2.CancelExecutionRequest"
                                "com.google.cloud.run.v2.CloudSqlInstance"
                                "com.google.cloud.run.v2.Condition"
                                "com.google.cloud.run.v2.Container"
                                "com.google.cloud.run.v2.ContainerPort"
                                "com.google.cloud.run.v2.ContainerStatus"
                                "com.google.cloud.run.v2.CpuScaling"
                                "com.google.cloud.run.v2.CreateInstanceRequest"
                                "com.google.cloud.run.v2.CreateJobRequest"
                                "com.google.cloud.run.v2.CreateServiceRequest"
                                "com.google.cloud.run.v2.CreateWorkerPoolRequest"
                                "com.google.cloud.run.v2.DeleteExecutionRequest"
                                "com.google.cloud.run.v2.DeleteInstanceRequest"
                                "com.google.cloud.run.v2.DeleteJobRequest"
                                "com.google.cloud.run.v2.DeleteRevisionRequest"
                                "com.google.cloud.run.v2.DeleteServiceRequest"
                                "com.google.cloud.run.v2.DeleteWorkerPoolRequest"
                                "com.google.cloud.run.v2.EmptyDirVolumeSource"
                                "com.google.cloud.run.v2.EnvVar"
                                "com.google.cloud.run.v2.EnvVarSource"
                                "com.google.cloud.run.v2.Execution"
                                "com.google.cloud.run.v2.ExecutionName"
                                "com.google.cloud.run.v2.ExecutionReference"
                                "com.google.cloud.run.v2.ExecutionTemplate"
                                "com.google.cloud.run.v2.GCSVolumeSource"
                                "com.google.cloud.run.v2.GRPCAction"
                                "com.google.cloud.run.v2.GetExecutionRequest"
                                "com.google.cloud.run.v2.GetInstanceRequest"
                                "com.google.cloud.run.v2.GetJobRequest"
                                "com.google.cloud.run.v2.GetRevisionRequest"
                                "com.google.cloud.run.v2.GetServiceRequest"
                                "com.google.cloud.run.v2.GetTaskRequest"
                                "com.google.cloud.run.v2.GetWorkerPoolRequest"
                                "com.google.cloud.run.v2.HTTPGetAction"
                                "com.google.cloud.run.v2.HTTPHeader"
                                "com.google.cloud.run.v2.Instance"
                                "com.google.cloud.run.v2.InstanceName"
                                "com.google.cloud.run.v2.InstanceSplit"
                                "com.google.cloud.run.v2.InstanceSplitStatus"
                                "com.google.cloud.run.v2.Job"
                                "com.google.cloud.run.v2.JobName"
                                "com.google.cloud.run.v2.ListExecutionsRequest"
                                "com.google.cloud.run.v2.ListExecutionsResponse"
                                "com.google.cloud.run.v2.ListInstancesRequest"
                                "com.google.cloud.run.v2.ListInstancesResponse"
                                "com.google.cloud.run.v2.ListJobsRequest"
                                "com.google.cloud.run.v2.ListJobsResponse"
                                "com.google.cloud.run.v2.ListRevisionsRequest"
                                "com.google.cloud.run.v2.ListRevisionsResponse"
                                "com.google.cloud.run.v2.ListServicesRequest"
                                "com.google.cloud.run.v2.ListServicesResponse"
                                "com.google.cloud.run.v2.ListTasksRequest"
                                "com.google.cloud.run.v2.ListTasksResponse"
                                "com.google.cloud.run.v2.ListWorkerPoolsRequest"
                                "com.google.cloud.run.v2.ListWorkerPoolsResponse"
                                "com.google.cloud.run.v2.LocationName"
                                "com.google.cloud.run.v2.NFSVolumeSource"
                                "com.google.cloud.run.v2.NodeSelector"
                                "com.google.cloud.run.v2.Probe"
                                "com.google.cloud.run.v2.ResourceRequirements"
                                "com.google.cloud.run.v2.Revision"
                                "com.google.cloud.run.v2.RevisionName"
                                "com.google.cloud.run.v2.RevisionScaling"
                                "com.google.cloud.run.v2.RevisionScalingStatus"
                                "com.google.cloud.run.v2.RevisionTemplate"
                                "com.google.cloud.run.v2.RunJobRequest"
                                "com.google.cloud.run.v2.SandboxConfiguration"
                                "com.google.cloud.run.v2.SandboxTemplate"
                                "com.google.cloud.run.v2.SecretKeySelector"
                                "com.google.cloud.run.v2.SecretVolumeSource"
                                "com.google.cloud.run.v2.Service"
                                "com.google.cloud.run.v2.ServiceMesh"
                                "com.google.cloud.run.v2.ServiceName"
                                "com.google.cloud.run.v2.ServiceScaling"
                                "com.google.cloud.run.v2.SourceCode"
                                "com.google.cloud.run.v2.StartInstanceRequest"
                                "com.google.cloud.run.v2.StopInstanceRequest"
                                "com.google.cloud.run.v2.StorageSource"
                                "com.google.cloud.run.v2.SubmitBuildRequest"
                                "com.google.cloud.run.v2.SubmitBuildResponse"
                                "com.google.cloud.run.v2.TCPSocketAction"
                                "com.google.cloud.run.v2.Task"
                                "com.google.cloud.run.v2.TaskAttemptResult"
                                "com.google.cloud.run.v2.TaskName"
                                "com.google.cloud.run.v2.TaskTemplate"
                                "com.google.cloud.run.v2.TrafficTarget"
                                "com.google.cloud.run.v2.TrafficTargetStatus"
                                "com.google.cloud.run.v2.UpdateInstanceRequest"
                                "com.google.cloud.run.v2.UpdateJobRequest"
                                "com.google.cloud.run.v2.UpdateServiceRequest"
                                "com.google.cloud.run.v2.UpdateWorkerPoolRequest"
                                "com.google.cloud.run.v2.UploadSourceRequest"
                                "com.google.cloud.run.v2.UploadSourceResponse"
                                "com.google.cloud.run.v2.VersionToPath"
                                "com.google.cloud.run.v2.Volume"
                                "com.google.cloud.run.v2.VolumeMount"
                                "com.google.cloud.run.v2.VpcAccess"
                                "com.google.cloud.run.v2.WorkerPool"
                                "com.google.cloud.run.v2.WorkerPoolName"
                                "com.google.cloud.run.v2.WorkerPoolRevisionTemplate"
                                "com.google.cloud.run.v2.WorkerPoolScaling"
                                "com.google.cloud.run.v2.WorkloadIdentityConfig"]
   :custom-namespace-mappings  '{com.google.cloud.run.v2.BuildsSettings       gcp.run.BuildsSettings
                                 com.google.cloud.run.v2.ExecutionsSettings   gcp.run.ExecutionsSettings
                                 com.google.cloud.run.v2.InstancesSettings    gcp.run.InstancesSettings
                                 com.google.cloud.run.v2.JobsSettings         gcp.run.JobsSettings
                                 com.google.cloud.run.v2.RevisionsSettings    gcp.run.RevisionsSettings
                                 com.google.cloud.run.v2.ServicesSettings     gcp.run.ServicesSettings
                                 com.google.cloud.run.v2.SourceUploadSettings gcp.run.SourceUploadSettings
                                 com.google.cloud.run.v2.TasksSettings        gcp.run.TasksSettings
                                 com.google.cloud.run.v2.WorkerPoolsSettings  gcp.run.WorkerPoolsSettings}
   :exempt-types               #{"com.google.cloud.run.v2.ServicesClient.ListServicesPagedResponse"
                                 "com.google.cloud.run.v2.JobsClient.ListJobsPagedResponse"
                                 "com.google.cloud.run.v2.ExecutionsClient.ListExecutionsPagedResponse"
                                 "com.google.cloud.run.v2.TasksClient.ListTasksPagedResponse"
                                 "com.google.cloud.run.v2.RevisionsClient.ListRevisionsPagedResponse"
                                 "com.google.cloud.run.v2.WorkerPoolsClient.ListWorkerPoolsPagedResponse"
                                 "com.google.cloud.run.v2.InstancesClient.ListInstancesPagedResponse"
                                 "com.google.cloud.run.v2.InstanceOuterClass"}
   :include                    ["/google-cloud-run/src/main/java/com/google/cloud/run/v2"
                                "/proto-google-cloud-run-v2/src/main/java/com/google/cloud/run/v2"]
   :exclude                    ["/google-cloud-run/src/main/java/com/google/cloud/run/v2/stub"]
   :package-prefixes           #{"com.google.cloud.run"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.run."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.run."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-run releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.run."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.run."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.run."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.run files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.run.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.run class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.run update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.run manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.run per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.run namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.run."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.run API types grouped by category."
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
  ;; 3-tier gcp.run update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "BuildsClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
