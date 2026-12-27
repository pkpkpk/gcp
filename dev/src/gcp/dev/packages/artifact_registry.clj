(ns gcp.dev.packages.artifact-registry
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.artifact-registry."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :artifact-registry)

(def main-namespaces
  ['gcp.artifact-registry.core
   'gcp.artifact-registry])

(def client-fqcns
  ["com.google.devtools.artifactregistry.v1.ArtifactRegistryClient"])

(def package
  {:name                     'gcp.artifact-registry
   :lib                      'com.github.pkpkpk/gcp.artifact-registry
   :description              "edn bindings for the google-cloud-artifact-registry sdk"
   :package-root             (io/file layout/packages-root "artifact-registry")
   :bindings-target-root     (io/file layout/packages-root "artifact-registry/src/bindings")
   :state-root               (io/file layout/state-root "artifact-registry")
   :type                     :static
   :monorepo?                true
   :discovery-url            "https://artifactregistry.googleapis.com/$discovery/rest?version=v1"
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-artifact-registry"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-artifact-registry"
   :main-namespaces          main-namespaces
   :client-fqcns             client-fqcns
   :facades                  [{:facade-ns   'gcp.artifact-registry
                               :core-ns     'gcp.artifact-registry.core
                               :client-fqcn "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient"}]
   :api-roots                ["com.google.devtools.artifactregistry.v1.ArtifactRegistryClient"
                              "com.google.devtools.artifactregistry.v1.ArtifactRegistrySettings"]
   :certify-roots            ["com.google.devtools.artifactregistry.v1.AptArtifact"
                              "com.google.devtools.artifactregistry.v1.Attachment"
                              "com.google.devtools.artifactregistry.v1.AttachmentName"
                              "com.google.devtools.artifactregistry.v1.BatchDeleteVersionsMetadata"
                              "com.google.devtools.artifactregistry.v1.BatchDeleteVersionsRequest"
                              "com.google.devtools.artifactregistry.v1.CleanupPolicy"
                              "com.google.devtools.artifactregistry.v1.CleanupPolicyCondition"
                              "com.google.devtools.artifactregistry.v1.CleanupPolicyMostRecentVersions"
                              "com.google.devtools.artifactregistry.v1.CreateAttachmentRequest"
                              "com.google.devtools.artifactregistry.v1.CreateRepositoryRequest"
                              "com.google.devtools.artifactregistry.v1.CreateRuleRequest"
                              "com.google.devtools.artifactregistry.v1.CreateTagRequest"
                              "com.google.devtools.artifactregistry.v1.DeleteAttachmentRequest"
                              "com.google.devtools.artifactregistry.v1.DeleteFileRequest"
                              "com.google.devtools.artifactregistry.v1.DeletePackageRequest"
                              "com.google.devtools.artifactregistry.v1.DeleteRepositoryRequest"
                              "com.google.devtools.artifactregistry.v1.DeleteRuleRequest"
                              "com.google.devtools.artifactregistry.v1.DeleteTagRequest"
                              "com.google.devtools.artifactregistry.v1.DeleteVersionRequest"
                              "com.google.devtools.artifactregistry.v1.DockerImage"
                              "com.google.devtools.artifactregistry.v1.DockerImageName"
                              "com.google.devtools.artifactregistry.v1.ExportArtifactMetadata"
                              "com.google.devtools.artifactregistry.v1.ExportArtifactRequest"
                              "com.google.devtools.artifactregistry.v1.ExportArtifactResponse"
                              "com.google.devtools.artifactregistry.v1.File"
                              "com.google.devtools.artifactregistry.v1.FileName"
                              "com.google.devtools.artifactregistry.v1.GenericArtifact"
                              "com.google.devtools.artifactregistry.v1.GetAttachmentRequest"
                              "com.google.devtools.artifactregistry.v1.GetDockerImageRequest"
                              "com.google.devtools.artifactregistry.v1.GetFileRequest"
                              "com.google.devtools.artifactregistry.v1.GetMavenArtifactRequest"
                              "com.google.devtools.artifactregistry.v1.GetNpmPackageRequest"
                              "com.google.devtools.artifactregistry.v1.GetPackageRequest"
                              "com.google.devtools.artifactregistry.v1.GetProjectSettingsRequest"
                              "com.google.devtools.artifactregistry.v1.GetPythonPackageRequest"
                              "com.google.devtools.artifactregistry.v1.GetRepositoryRequest"
                              "com.google.devtools.artifactregistry.v1.GetRuleRequest"
                              "com.google.devtools.artifactregistry.v1.GetTagRequest"
                              "com.google.devtools.artifactregistry.v1.GetVPCSCConfigRequest"
                              "com.google.devtools.artifactregistry.v1.GetVersionRequest"
                              "com.google.devtools.artifactregistry.v1.GoModule"
                              "com.google.devtools.artifactregistry.v1.Hash"
                              "com.google.devtools.artifactregistry.v1.ImageManifest"
                              "com.google.devtools.artifactregistry.v1.ImportAptArtifactsErrorInfo"
                              "com.google.devtools.artifactregistry.v1.ImportAptArtifactsGcsSource"
                              "com.google.devtools.artifactregistry.v1.ImportAptArtifactsMetadata"
                              "com.google.devtools.artifactregistry.v1.ImportAptArtifactsRequest"
                              "com.google.devtools.artifactregistry.v1.ImportAptArtifactsResponse"
                              "com.google.devtools.artifactregistry.v1.ImportYumArtifactsErrorInfo"
                              "com.google.devtools.artifactregistry.v1.ImportYumArtifactsGcsSource"
                              "com.google.devtools.artifactregistry.v1.ImportYumArtifactsMetadata"
                              "com.google.devtools.artifactregistry.v1.ImportYumArtifactsRequest"
                              "com.google.devtools.artifactregistry.v1.ImportYumArtifactsResponse"
                              "com.google.devtools.artifactregistry.v1.KfpArtifact"
                              "com.google.devtools.artifactregistry.v1.ListAttachmentsRequest"
                              "com.google.devtools.artifactregistry.v1.ListAttachmentsResponse"
                              "com.google.devtools.artifactregistry.v1.ListDockerImagesRequest"
                              "com.google.devtools.artifactregistry.v1.ListDockerImagesResponse"
                              "com.google.devtools.artifactregistry.v1.ListFilesRequest"
                              "com.google.devtools.artifactregistry.v1.ListFilesResponse"
                              "com.google.devtools.artifactregistry.v1.ListMavenArtifactsRequest"
                              "com.google.devtools.artifactregistry.v1.ListMavenArtifactsResponse"
                              "com.google.devtools.artifactregistry.v1.ListNpmPackagesRequest"
                              "com.google.devtools.artifactregistry.v1.ListNpmPackagesResponse"
                              "com.google.devtools.artifactregistry.v1.ListPackagesRequest"
                              "com.google.devtools.artifactregistry.v1.ListPackagesResponse"
                              "com.google.devtools.artifactregistry.v1.ListPythonPackagesRequest"
                              "com.google.devtools.artifactregistry.v1.ListPythonPackagesResponse"
                              "com.google.devtools.artifactregistry.v1.ListRepositoriesRequest"
                              "com.google.devtools.artifactregistry.v1.ListRepositoriesResponse"
                              "com.google.devtools.artifactregistry.v1.ListRulesRequest"
                              "com.google.devtools.artifactregistry.v1.ListRulesResponse"
                              "com.google.devtools.artifactregistry.v1.ListTagsRequest"
                              "com.google.devtools.artifactregistry.v1.ListTagsResponse"
                              "com.google.devtools.artifactregistry.v1.ListVersionsRequest"
                              "com.google.devtools.artifactregistry.v1.ListVersionsResponse"
                              "com.google.devtools.artifactregistry.v1.LocationName"
                              "com.google.devtools.artifactregistry.v1.MavenArtifact"
                              "com.google.devtools.artifactregistry.v1.MavenArtifactName"
                              "com.google.devtools.artifactregistry.v1.NpmPackage"
                              "com.google.devtools.artifactregistry.v1.NpmPackageName"
                              "com.google.devtools.artifactregistry.v1.OperationMetadata"
                              "com.google.devtools.artifactregistry.v1.Package"
                              "com.google.devtools.artifactregistry.v1.PackageName"
                              "com.google.devtools.artifactregistry.v1.ProjectSettings"
                              "com.google.devtools.artifactregistry.v1.ProjectSettingsName"
                              "com.google.devtools.artifactregistry.v1.PythonPackage"
                              "com.google.devtools.artifactregistry.v1.PythonPackageName"
                              "com.google.devtools.artifactregistry.v1.RemoteRepositoryConfig"
                              "com.google.devtools.artifactregistry.v1.Repository"
                              "com.google.devtools.artifactregistry.v1.RepositoryName"
                              "com.google.devtools.artifactregistry.v1.Rule"
                              "com.google.devtools.artifactregistry.v1.RuleName"
                              "com.google.devtools.artifactregistry.v1.Tag"
                              "com.google.devtools.artifactregistry.v1.TagName"
                              "com.google.devtools.artifactregistry.v1.UpdateFileRequest"
                              "com.google.devtools.artifactregistry.v1.UpdatePackageRequest"
                              "com.google.devtools.artifactregistry.v1.UpdateProjectSettingsRequest"
                              "com.google.devtools.artifactregistry.v1.UpdateRepositoryRequest"
                              "com.google.devtools.artifactregistry.v1.UpdateRuleRequest"
                              "com.google.devtools.artifactregistry.v1.UpdateTagRequest"
                              "com.google.devtools.artifactregistry.v1.UpdateVPCSCConfigRequest"
                              "com.google.devtools.artifactregistry.v1.UpdateVersionRequest"
                              "com.google.devtools.artifactregistry.v1.UpstreamPolicy"
                              "com.google.devtools.artifactregistry.v1.VPCSCConfig"
                              "com.google.devtools.artifactregistry.v1.Version"
                              "com.google.devtools.artifactregistry.v1.VersionName"
                              "com.google.devtools.artifactregistry.v1.VirtualRepositoryConfig"
                              "com.google.devtools.artifactregistry.v1.VpcscConfigName"
                              "com.google.devtools.artifactregistry.v1.YumArtifact"]
   :custom-namespace-mappings '{com.google.devtools.artifactregistry.v1.ArtifactRegistrySettings gcp.artifact-registry.ArtifactRegistrySettings}
   :exempt-types             #{"com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListAttachmentsPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListDockerImagesPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListFilesPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListLocationsPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListMavenArtifactsPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListNpmPackagesPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListPackagesPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListPythonPackagesPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListRepositoriesPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListRulesPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListTagsPagedResponse"
                               "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient.ListVersionsPagedResponse"}
   :include                  ["/google-cloud-artifact-registry/src/main/java/com/google/devtools/artifactregistry/v1"
                              "/proto-google-cloud-artifact-registry-v1/src/main/java/com/google/devtools/artifactregistry/v1"]
   :exclude                  ["/google-cloud-artifact-registry/src/main/java/com/google/devtools/artifactregistry/v1/stub"]
   :package-prefixes         #{"com.google.cloud.artifactregistry" "com.google.devtools.artifactregistry"}})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.artifact-registry."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.artifact-registry."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-artifact-registry releases and resolved tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.artifact-registry."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.artifact-registry."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.artifact-registry."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.artifact-registry files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.artifact-registry.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.artifact-registry class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.artifact-registry update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.artifact-registry manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.artifact-registry per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.artifact-registry namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.artifact-registry."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.artifact-registry API types grouped by category."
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
  ;; 3-tier gcp.artifact-registry update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "ArtifactRegistryClient"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
