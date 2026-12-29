(ns gcp.artifact-registry.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.cloud.location :as location]
   [gcp.foreign.com.google.iam.v1 :as iam]
   [gcp.global :as g]
   [gcp.artifact-registry.ArtifactRegistrySettings :as ArtifactRegistrySettings]
   [gcp.artifact-registry.v1.Attachment :as Attachment]
   [gcp.artifact-registry.v1.BatchDeleteVersionsMetadata :as BatchDeleteVersionsMetadata]
   [gcp.artifact-registry.v1.BatchDeleteVersionsRequest :as BatchDeleteVersionsRequest]
   [gcp.artifact-registry.v1.CreateAttachmentRequest :as CreateAttachmentRequest]
   [gcp.artifact-registry.v1.CreateRepositoryRequest :as CreateRepositoryRequest]
   [gcp.artifact-registry.v1.CreateRuleRequest :as CreateRuleRequest]
   [gcp.artifact-registry.v1.CreateTagRequest :as CreateTagRequest]
   [gcp.artifact-registry.v1.DeleteAttachmentRequest :as DeleteAttachmentRequest]
   [gcp.artifact-registry.v1.DeleteFileRequest :as DeleteFileRequest]
   [gcp.artifact-registry.v1.DeletePackageRequest :as DeletePackageRequest]
   [gcp.artifact-registry.v1.DeleteRepositoryRequest :as DeleteRepositoryRequest]
   [gcp.artifact-registry.v1.DeleteRuleRequest :as DeleteRuleRequest]
   [gcp.artifact-registry.v1.DeleteTagRequest :as DeleteTagRequest]
   [gcp.artifact-registry.v1.DeleteVersionRequest :as DeleteVersionRequest]
   [gcp.artifact-registry.v1.DockerImage :as DockerImage]
   [gcp.artifact-registry.v1.ExportArtifactMetadata :as ExportArtifactMetadata]
   [gcp.artifact-registry.v1.ExportArtifactRequest :as ExportArtifactRequest]
   [gcp.artifact-registry.v1.ExportArtifactResponse :as ExportArtifactResponse]
   [gcp.artifact-registry.v1.File :as File]
   [gcp.artifact-registry.v1.GetAttachmentRequest :as GetAttachmentRequest]
   [gcp.artifact-registry.v1.GetDockerImageRequest :as GetDockerImageRequest]
   [gcp.artifact-registry.v1.GetFileRequest :as GetFileRequest]
   [gcp.artifact-registry.v1.GetMavenArtifactRequest :as GetMavenArtifactRequest]
   [gcp.artifact-registry.v1.GetNpmPackageRequest :as GetNpmPackageRequest]
   [gcp.artifact-registry.v1.GetPackageRequest :as GetPackageRequest]
   [gcp.artifact-registry.v1.GetProjectSettingsRequest :as GetProjectSettingsRequest]
   [gcp.artifact-registry.v1.GetPythonPackageRequest :as GetPythonPackageRequest]
   [gcp.artifact-registry.v1.GetRepositoryRequest :as GetRepositoryRequest]
   [gcp.artifact-registry.v1.GetRuleRequest :as GetRuleRequest]
   [gcp.artifact-registry.v1.GetTagRequest :as GetTagRequest]
   [gcp.artifact-registry.v1.GetVPCSCConfigRequest :as GetVPCSCConfigRequest]
   [gcp.artifact-registry.v1.GetVersionRequest :as GetVersionRequest]
   [gcp.artifact-registry.v1.ImportAptArtifactsMetadata :as ImportAptArtifactsMetadata]
   [gcp.artifact-registry.v1.ImportAptArtifactsRequest :as ImportAptArtifactsRequest]
   [gcp.artifact-registry.v1.ImportAptArtifactsResponse :as ImportAptArtifactsResponse]
   [gcp.artifact-registry.v1.ImportYumArtifactsMetadata :as ImportYumArtifactsMetadata]
   [gcp.artifact-registry.v1.ImportYumArtifactsRequest :as ImportYumArtifactsRequest]
   [gcp.artifact-registry.v1.ImportYumArtifactsResponse :as ImportYumArtifactsResponse]
   [gcp.artifact-registry.v1.ListAttachmentsRequest :as ListAttachmentsRequest]
   [gcp.artifact-registry.v1.ListDockerImagesRequest :as ListDockerImagesRequest]
   [gcp.artifact-registry.v1.ListFilesRequest :as ListFilesRequest]
   [gcp.artifact-registry.v1.ListMavenArtifactsRequest :as ListMavenArtifactsRequest]
   [gcp.artifact-registry.v1.ListNpmPackagesRequest :as ListNpmPackagesRequest]
   [gcp.artifact-registry.v1.ListPackagesRequest :as ListPackagesRequest]
   [gcp.artifact-registry.v1.ListPythonPackagesRequest :as ListPythonPackagesRequest]
   [gcp.artifact-registry.v1.ListRepositoriesRequest :as ListRepositoriesRequest]
   [gcp.artifact-registry.v1.ListRulesRequest :as ListRulesRequest]
   [gcp.artifact-registry.v1.ListTagsRequest :as ListTagsRequest]
   [gcp.artifact-registry.v1.ListVersionsRequest :as ListVersionsRequest]
   [gcp.artifact-registry.v1.MavenArtifact :as MavenArtifact]
   [gcp.artifact-registry.v1.NpmPackage :as NpmPackage]
   [gcp.artifact-registry.v1.OperationMetadata :as OperationMetadata]
   [gcp.artifact-registry.v1.Package :as Package]
   [gcp.artifact-registry.v1.ProjectSettings :as ProjectSettings]
   [gcp.artifact-registry.v1.PythonPackage :as PythonPackage]
   [gcp.artifact-registry.v1.Repository :as Repository]
   [gcp.artifact-registry.v1.Rule :as Rule]
   [gcp.artifact-registry.v1.Tag :as Tag]
   [gcp.artifact-registry.v1.UpdateFileRequest :as UpdateFileRequest]
   [gcp.artifact-registry.v1.UpdatePackageRequest :as UpdatePackageRequest]
   [gcp.artifact-registry.v1.UpdateProjectSettingsRequest :as UpdateProjectSettingsRequest]
   [gcp.artifact-registry.v1.UpdateRepositoryRequest :as UpdateRepositoryRequest]
   [gcp.artifact-registry.v1.UpdateRuleRequest :as UpdateRuleRequest]
   [gcp.artifact-registry.v1.UpdateTagRequest :as UpdateTagRequest]
   [gcp.artifact-registry.v1.UpdateVPCSCConfigRequest :as UpdateVPCSCConfigRequest]
   [gcp.artifact-registry.v1.UpdateVersionRequest :as UpdateVersionRequest]
   [gcp.artifact-registry.v1.VPCSCConfig :as VPCSCConfig]
   [gcp.artifact-registry.v1.Version :as Version])
  (:import
   (com.google.devtools.artifactregistry.v1 ArtifactRegistryClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns an ArtifactRegistryClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? ArtifactRegistryClient arg)
         arg
         (or (get @*clients arg)
             (let [c (ArtifactRegistryClient/create (ArtifactRegistrySettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.artifact-registry.core/client
   [:or
    {:gcp/key       :gcp.artifact-registry.core/client
     :doc           "An ArtifactRegistryClient instance, ArtifactRegistrySettings map/instance, or nil for the default client."
     :error/message "an ArtifactRegistryClient, ArtifactRegistrySettings, or nil for default"}
    (g/instance-schema com.google.devtools.artifactregistry.v1.ArtifactRegistryClient)
    :gcp.artifact-registry/ArtifactRegistrySettings]

   :gcp.artifact-registry.core/BatchDeleteVersionsAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.batchDeleteVersionsAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/BatchDeleteVersionsAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/BatchDeleteVersionsRequest]]

   :gcp.artifact-registry.core/CreateAttachmentAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.createAttachmentAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/CreateAttachmentAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/CreateAttachmentRequest]]

   :gcp.artifact-registry.core/CreateRepositoryAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.createRepositoryAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/CreateRepositoryAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/CreateRepositoryRequest]]

   :gcp.artifact-registry.core/CreateRule
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.createRule"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/CreateRule]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/CreateRuleRequest]]

   :gcp.artifact-registry.core/CreateTag
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.createTag"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/CreateTag]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/CreateTagRequest]]

   :gcp.artifact-registry.core/DeleteAttachmentAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.deleteAttachmentAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/DeleteAttachmentAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/DeleteAttachmentRequest]]

   :gcp.artifact-registry.core/DeleteFileAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.deleteFileAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/DeleteFileAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/DeleteFileRequest]]

   :gcp.artifact-registry.core/DeletePackageAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.deletePackageAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/DeletePackageAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/DeletePackageRequest]]

   :gcp.artifact-registry.core/DeleteRepositoryAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.deleteRepositoryAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/DeleteRepositoryAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/DeleteRepositoryRequest]]

   :gcp.artifact-registry.core/DeleteRule
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.deleteRule"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/DeleteRule]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/DeleteRuleRequest]]

   :gcp.artifact-registry.core/DeleteTag
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.deleteTag"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/DeleteTag]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/DeleteTagRequest]]

   :gcp.artifact-registry.core/DeleteVersionAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.deleteVersionAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/DeleteVersionAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/DeleteVersionRequest]]

   :gcp.artifact-registry.core/ExportArtifactAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.exportArtifactAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ExportArtifactAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ExportArtifactRequest]]

   :gcp.artifact-registry.core/GetAttachment
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getAttachment"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetAttachment]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetAttachmentRequest]]

   :gcp.artifact-registry.core/GetDockerImage
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getDockerImage"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetDockerImage]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetDockerImageRequest]]

   :gcp.artifact-registry.core/GetFile
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getFile"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetFile]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetFileRequest]]

   :gcp.artifact-registry.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.artifact-registry.core/GetLocation
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getLocation"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetLocation]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]

   :gcp.artifact-registry.core/GetMavenArtifact
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getMavenArtifact"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetMavenArtifact]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetMavenArtifactRequest]]

   :gcp.artifact-registry.core/GetNpmPackage
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getNpmPackage"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetNpmPackage]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetNpmPackageRequest]]

   :gcp.artifact-registry.core/GetPackage
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getPackage"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetPackage]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetPackageRequest]]

   :gcp.artifact-registry.core/GetProjectSettings
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getProjectSettings"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetProjectSettings]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetProjectSettingsRequest]]

   :gcp.artifact-registry.core/GetPythonPackage
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getPythonPackage"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetPythonPackage]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetPythonPackageRequest]]

   :gcp.artifact-registry.core/GetRepository
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getRepository"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetRepository]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetRepositoryRequest]]

   :gcp.artifact-registry.core/GetRule
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getRule"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetRule]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetRuleRequest]]

   :gcp.artifact-registry.core/GetTag
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getTag"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetTag]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetTagRequest]]

   :gcp.artifact-registry.core/GetVPCSCConfig
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getVPCSCConfig"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetVPCSCConfig]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetVPCSCConfigRequest]]

   :gcp.artifact-registry.core/GetVersion
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.getVersion"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/GetVersion]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/GetVersionRequest]]

   :gcp.artifact-registry.core/ImportAptArtifactsAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.importAptArtifactsAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ImportAptArtifactsAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ImportAptArtifactsRequest]]

   :gcp.artifact-registry.core/ImportYumArtifactsAsync
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.importYumArtifactsAsync"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ImportYumArtifactsAsync]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ImportYumArtifactsRequest]]

   :gcp.artifact-registry.core/ListAttachments
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listAttachments"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListAttachments]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListAttachmentsRequest]]

   :gcp.artifact-registry.core/ListDockerImages
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listDockerImages"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListDockerImages]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListDockerImagesRequest]]

   :gcp.artifact-registry.core/ListFiles
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listFiles"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListFiles]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListFilesRequest]]

   :gcp.artifact-registry.core/ListLocations
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listLocations"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListLocations]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]

   :gcp.artifact-registry.core/ListMavenArtifacts
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listMavenArtifacts"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListMavenArtifacts]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListMavenArtifactsRequest]]

   :gcp.artifact-registry.core/ListNpmPackages
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listNpmPackages"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListNpmPackages]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListNpmPackagesRequest]]

   :gcp.artifact-registry.core/ListPackages
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listPackages"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListPackages]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListPackagesRequest]]

   :gcp.artifact-registry.core/ListPythonPackages
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listPythonPackages"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListPythonPackages]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListPythonPackagesRequest]]

   :gcp.artifact-registry.core/ListRepositories
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listRepositories"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListRepositories]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListRepositoriesRequest]]

   :gcp.artifact-registry.core/ListRules
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listRules"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListRules]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListRulesRequest]]

   :gcp.artifact-registry.core/ListTags
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listTags"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListTags]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListTagsRequest]]

   :gcp.artifact-registry.core/ListVersions
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.listVersions"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/ListVersions]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/ListVersionsRequest]]

   :gcp.artifact-registry.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.artifact-registry.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]

   :gcp.artifact-registry.core/UpdateFile
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updateFile"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdateFile]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdateFileRequest]]

   :gcp.artifact-registry.core/UpdatePackage
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updatePackage"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdatePackage]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdatePackageRequest]]

   :gcp.artifact-registry.core/UpdateProjectSettings
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updateProjectSettings"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdateProjectSettings]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdateProjectSettingsRequest]]

   :gcp.artifact-registry.core/UpdateRepository
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updateRepository"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdateRepository]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdateRepositoryRequest]]

   :gcp.artifact-registry.core/UpdateRule
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updateRule"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdateRule]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdateRuleRequest]]

   :gcp.artifact-registry.core/UpdateTag
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updateTag"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdateTag]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdateTagRequest]]

   :gcp.artifact-registry.core/UpdateVPCSCConfig
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updateVPCSCConfig"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdateVPCSCConfig]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest]]

   :gcp.artifact-registry.core/UpdateVersion
   [:map {:closed true :doc "cmd definition for ArtifactRegistryClient.updateVersion"}
    [:op {:optional true} [:= :gcp.artifact-registry.core/UpdateVersion]]
    [:client {:optional true} [:ref :gcp.artifact-registry.core/client]]
    [:request :gcp.artifact-registry.v1/UpdateVersionRequest]]})

(g/include-registry! "gcp.artifact-registry.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! BatchDeleteVersionsAsync

(def ^:private BatchDeleteVersionsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/BatchDeleteVersionsAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/BatchDeleteVersionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/BatchDeleteVersionsRequest]]]]})

(dwim/defdwim ->BatchDeleteVersionsAsync
  {:facade      gcp.artifact-registry/batch-delete-versions-async
   :cmd         :gcp.artifact-registry.core/BatchDeleteVersionsAsync
   :group       :versions
   :semantics   #{:async :destructive}
   :returns     {:future :operation-future :schema :nil :metadata :gcp.artifact-registry.v1/BatchDeleteVersionsMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "batchDeleteVersionsAsync"}
   :arities     BatchDeleteVersionsAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/BatchDeleteVersionsAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/BatchDeleteVersionsAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/BatchDeleteVersionsAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.batchDeleteVersionsAsync cli (BatchDeleteVersionsRequest/from-edn request))
      (constantly nil)
      BatchDeleteVersionsMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateAttachmentAsync

(def ^:private CreateAttachmentAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/CreateAttachmentAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/CreateAttachmentRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/CreateAttachmentRequest]]]]})

(dwim/defdwim ->CreateAttachmentAsync
  {:facade      gcp.artifact-registry/create-attachment-async
   :cmd         :gcp.artifact-registry.core/CreateAttachmentAsync
   :group       :attachments
   :semantics   #{:async :create}
   :returns     {:future :operation-future :schema :gcp.artifact-registry.v1/Attachment :metadata :gcp.artifact-registry.v1/OperationMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "createAttachmentAsync"}
   :arities     CreateAttachmentAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/CreateAttachmentAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/CreateAttachmentAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/CreateAttachmentAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.createAttachmentAsync cli (CreateAttachmentRequest/from-edn request))
      Attachment/to-edn
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateRepositoryAsync

(def ^:private CreateRepositoryAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/CreateRepositoryAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/CreateRepositoryRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/CreateRepositoryRequest]]]]})

(dwim/defdwim ->CreateRepositoryAsync
  {:facade      gcp.artifact-registry/create-repository-async
   :cmd         :gcp.artifact-registry.core/CreateRepositoryAsync
   :group       :repositories
   :semantics   #{:async :create}
   :returns     {:future :operation-future :schema :gcp.artifact-registry.v1/Repository :metadata :gcp.artifact-registry.v1/OperationMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "createRepositoryAsync"}
   :arities     CreateRepositoryAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/CreateRepositoryAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/CreateRepositoryAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/CreateRepositoryAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.createRepositoryAsync cli (CreateRepositoryRequest/from-edn request))
      Repository/to-edn
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateRule

(def ^:private CreateRule-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/CreateRule]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/CreateRuleRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/CreateRuleRequest]]]]})

(dwim/defdwim ->CreateRule
  {:facade      gcp.artifact-registry/create-rule
   :cmd         :gcp.artifact-registry.core/CreateRule
   :group       :rules
   :semantics   #{:create :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Rule}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "createRule"}
   :arities     CreateRule-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/CreateRule))
                      (cond-> {:op      :gcp.artifact-registry.core/CreateRule
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/CreateRule [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createRule cli (CreateRuleRequest/from-edn request))]
    (Rule/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateTag

(def ^:private CreateTag-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/CreateTag]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/CreateTagRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/CreateTagRequest]]]]})

(dwim/defdwim ->CreateTag
  {:facade      gcp.artifact-registry/create-tag
   :cmd         :gcp.artifact-registry.core/CreateTag
   :group       :tags
   :semantics   #{:create :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Tag}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "createTag"}
   :arities     CreateTag-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/CreateTag))
                      (cond-> {:op      :gcp.artifact-registry.core/CreateTag
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/CreateTag [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createTag cli (CreateTagRequest/from-edn request))]
    (Tag/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteAttachmentAsync

(def ^:private DeleteAttachmentAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/DeleteAttachmentAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/DeleteAttachmentRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/DeleteAttachmentRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteAttachmentAsync
  {:facade      gcp.artifact-registry/delete-attachment-async
   :cmd         :gcp.artifact-registry.core/DeleteAttachmentAsync
   :group       :attachments
   :semantics   #{:async :destructive}
   :returns     {:future :operation-future :schema :nil :metadata :gcp.artifact-registry.v1/OperationMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "deleteAttachmentAsync"}
   :arities     DeleteAttachmentAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/DeleteAttachmentAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/DeleteAttachmentAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/DeleteAttachmentAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteAttachmentAsync cli (DeleteAttachmentRequest/from-edn request))
      (constantly nil)
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteFileAsync

(def ^:private DeleteFileAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/DeleteFileAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/DeleteFileRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/DeleteFileRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteFileAsync
  {:facade      gcp.artifact-registry/delete-file-async
   :cmd         :gcp.artifact-registry.core/DeleteFileAsync
   :group       :files
   :semantics   #{:async :destructive}
   :returns     {:future :operation-future :schema :nil :metadata :gcp.artifact-registry.v1/OperationMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "deleteFileAsync"}
   :arities     DeleteFileAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/DeleteFileAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/DeleteFileAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/DeleteFileAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteFileAsync cli (DeleteFileRequest/from-edn request))
      (constantly nil)
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeletePackageAsync

(def ^:private DeletePackageAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/DeletePackageAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/DeletePackageRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/DeletePackageRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->DeletePackageAsync
  {:facade      gcp.artifact-registry/delete-package-async
   :cmd         :gcp.artifact-registry.core/DeletePackageAsync
   :group       :packages
   :semantics   #{:async :destructive}
   :returns     {:future :operation-future :schema :nil :metadata :gcp.artifact-registry.v1/OperationMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "deletePackageAsync"}
   :arities     DeletePackageAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/DeletePackageAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/DeletePackageAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/DeletePackageAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deletePackageAsync cli (DeletePackageRequest/from-edn request))
      (constantly nil)
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteRepositoryAsync

(def ^:private DeleteRepositoryAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/DeleteRepositoryAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/DeleteRepositoryRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/DeleteRepositoryRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteRepositoryAsync
  {:facade      gcp.artifact-registry/delete-repository-async
   :cmd         :gcp.artifact-registry.core/DeleteRepositoryAsync
   :group       :repositories
   :semantics   #{:async :destructive}
   :returns     {:future :operation-future :schema :nil :metadata :gcp.artifact-registry.v1/OperationMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "deleteRepositoryAsync"}
   :arities     DeleteRepositoryAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/DeleteRepositoryAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/DeleteRepositoryAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/DeleteRepositoryAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteRepositoryAsync cli (DeleteRepositoryRequest/from-edn request))
      (constantly nil)
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteRule

(def ^:private DeleteRule-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/DeleteRule]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/DeleteRuleRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/DeleteRuleRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteRule
  {:facade      gcp.artifact-registry/delete-rule
   :cmd         :gcp.artifact-registry.core/DeleteRule
   :group       :rules
   :semantics   #{:sync :destructive :blocking}
   :returns     {:schema :nil}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "deleteRule"}
   :arities     DeleteRule-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/DeleteRule))
                      (cond-> {:op      :gcp.artifact-registry.core/DeleteRule
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/DeleteRule [{c :client :keys [request]}]
  (let [cli (client c)]
    (.deleteRule cli (DeleteRuleRequest/from-edn request))
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteTag

(def ^:private DeleteTag-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/DeleteTag]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/DeleteTagRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/DeleteTagRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteTag
  {:facade      gcp.artifact-registry/delete-tag
   :cmd         :gcp.artifact-registry.core/DeleteTag
   :group       :tags
   :semantics   #{:sync :destructive :blocking}
   :returns     {:schema :nil}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "deleteTag"}
   :arities     DeleteTag-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/DeleteTag))
                      (cond-> {:op      :gcp.artifact-registry.core/DeleteTag
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/DeleteTag [{c :client :keys [request]}]
  (let [cli (client c)]
    (.deleteTag cli (DeleteTagRequest/from-edn request))
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteVersionAsync

(def ^:private DeleteVersionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/DeleteVersionAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/DeleteVersionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/DeleteVersionRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->DeleteVersionAsync
  {:facade      gcp.artifact-registry/delete-version-async
   :cmd         :gcp.artifact-registry.core/DeleteVersionAsync
   :group       :versions
   :semantics   #{:async :destructive}
   :returns     {:future :operation-future :schema :nil :metadata :gcp.artifact-registry.v1/OperationMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "deleteVersionAsync"}
   :arities     DeleteVersionAsync-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/DeleteVersionAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/DeleteVersionAsync
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/DeleteVersionAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.deleteVersionAsync cli (DeleteVersionRequest/from-edn request))
      (constantly nil)
      OperationMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! ExportArtifactAsync

(def ^:private ExportArtifactAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ExportArtifactAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ExportArtifactRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ExportArtifactRequest]]]]})

(dwim/defdwim ->ExportArtifactAsync
  {:facade      gcp.artifact-registry/export-artifact-async
   :cmd         :gcp.artifact-registry.core/ExportArtifactAsync
   :group       :artifacts
   :semantics   #{:async}
   :returns     {:future :operation-future :schema :gcp.artifact-registry.v1/ExportArtifactResponse :metadata :gcp.artifact-registry.v1/ExportArtifactMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "exportArtifactAsync"}
   :arities     ExportArtifactAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ExportArtifactAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/ExportArtifactAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ExportArtifactAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.exportArtifactAsync cli (ExportArtifactRequest/from-edn request))
      ExportArtifactResponse/to-edn
      ExportArtifactMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetAttachment

(def ^:private GetAttachment-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetAttachment]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetAttachmentRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetAttachmentRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetAttachment
  {:facade      gcp.artifact-registry/get-attachment
   :cmd         :gcp.artifact-registry.core/GetAttachment
   :group       :attachments
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Attachment}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getAttachment"}
   :arities     GetAttachment-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetAttachment))
                      (cond-> {:op      :gcp.artifact-registry.core/GetAttachment
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetAttachment [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getAttachment cli (GetAttachmentRequest/from-edn request))]
    (Attachment/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetDockerImage

(def ^:private GetDockerImage-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetDockerImage]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetDockerImageRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetDockerImageRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetDockerImage
  {:facade      gcp.artifact-registry/get-docker-image
   :cmd         :gcp.artifact-registry.core/GetDockerImage
   :group       :docker-images
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/DockerImage}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getDockerImage"}
   :arities     GetDockerImage-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetDockerImage))
                      (cond-> {:op      :gcp.artifact-registry.core/GetDockerImage
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetDockerImage [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getDockerImage cli (GetDockerImageRequest/from-edn request))]
    (DockerImage/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetFile

(def ^:private GetFile-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetFile]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetFileRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetFileRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetFile
  {:facade      gcp.artifact-registry/get-file
   :cmd         :gcp.artifact-registry.core/GetFile
   :group       :files
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/File}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getFile"}
   :arities     GetFile-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetFile))
                      (cond-> {:op      :gcp.artifact-registry.core/GetFile
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetFile [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getFile cli (GetFileRequest/from-edn request))]
    (File/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:resource [:catn [:resource :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-resource [:catn [:client :gcp.artifact-registry.core/client] [:resource :string]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade      gcp.artifact-registry/get-iam-policy
   :cmd         :gcp.artifact-registry.core/GetIamPolicy
   :group       :iam
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getIamPolicy"}
   :arities     GetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request resource]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetIamPolicy))
                      (cond-> {:op      :gcp.artifact-registry.core/GetIamPolicy
                               :request (or request {:resource resource})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli (iam/GetIamPolicyRequest-from-edn request))]
    (iam/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetLocation

(def ^:private GetLocation-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetLocation]]]
      [:request [:catn [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.foreign.com.google.cloud.location/GetLocationRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetLocation
  {:facade      gcp.artifact-registry/get-location
   :cmd         :gcp.artifact-registry.core/GetLocation
   :group       :locations
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.foreign.com.google.cloud.location/Location}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getLocation"}
   :arities     GetLocation-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetLocation))
                      (cond-> {:op      :gcp.artifact-registry.core/GetLocation
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetLocation [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getLocation cli (location/GetLocationRequest-from-edn request))]
    (location/Location-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetMavenArtifact

(def ^:private GetMavenArtifact-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetMavenArtifact]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetMavenArtifactRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetMavenArtifactRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetMavenArtifact
  {:facade      gcp.artifact-registry/get-maven-artifact
   :cmd         :gcp.artifact-registry.core/GetMavenArtifact
   :group       :maven-artifacts
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/MavenArtifact}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getMavenArtifact"}
   :arities     GetMavenArtifact-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetMavenArtifact))
                      (cond-> {:op      :gcp.artifact-registry.core/GetMavenArtifact
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetMavenArtifact [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getMavenArtifact cli (GetMavenArtifactRequest/from-edn request))]
    (MavenArtifact/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetNpmPackage

(def ^:private GetNpmPackage-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetNpmPackage]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetNpmPackageRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetNpmPackageRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetNpmPackage
  {:facade      gcp.artifact-registry/get-npm-package
   :cmd         :gcp.artifact-registry.core/GetNpmPackage
   :group       :npm-packages
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/NpmPackage}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getNpmPackage"}
   :arities     GetNpmPackage-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetNpmPackage))
                      (cond-> {:op      :gcp.artifact-registry.core/GetNpmPackage
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetNpmPackage [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getNpmPackage cli (GetNpmPackageRequest/from-edn request))]
    (NpmPackage/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetPackage

(def ^:private GetPackage-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetPackage]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetPackageRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetPackageRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetPackage
  {:facade      gcp.artifact-registry/get-package
   :cmd         :gcp.artifact-registry.core/GetPackage
   :group       :packages
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Package}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getPackage"}
   :arities     GetPackage-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetPackage))
                      (cond-> {:op      :gcp.artifact-registry.core/GetPackage
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetPackage [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getPackage cli (GetPackageRequest/from-edn request))]
    (Package/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetProjectSettings

(def ^:private GetProjectSettings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetProjectSettings]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetProjectSettingsRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetProjectSettingsRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetProjectSettings
  {:facade      gcp.artifact-registry/get-project-settings
   :cmd         :gcp.artifact-registry.core/GetProjectSettings
   :group       :settings
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/ProjectSettings}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getProjectSettings"}
   :arities     GetProjectSettings-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetProjectSettings))
                      (cond-> {:op      :gcp.artifact-registry.core/GetProjectSettings
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetProjectSettings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getProjectSettings cli (GetProjectSettingsRequest/from-edn request))]
    (ProjectSettings/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetPythonPackage

(def ^:private GetPythonPackage-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetPythonPackage]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetPythonPackageRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetPythonPackageRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetPythonPackage
  {:facade      gcp.artifact-registry/get-python-package
   :cmd         :gcp.artifact-registry.core/GetPythonPackage
   :group       :python-packages
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/PythonPackage}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getPythonPackage"}
   :arities     GetPythonPackage-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetPythonPackage))
                      (cond-> {:op      :gcp.artifact-registry.core/GetPythonPackage
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetPythonPackage [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getPythonPackage cli (GetPythonPackageRequest/from-edn request))]
    (PythonPackage/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetRepository

(def ^:private GetRepository-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetRepository]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetRepositoryRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetRepositoryRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetRepository
  {:facade      gcp.artifact-registry/get-repository
   :cmd         :gcp.artifact-registry.core/GetRepository
   :group       :repositories
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Repository}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getRepository"}
   :arities     GetRepository-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetRepository))
                      (cond-> {:op      :gcp.artifact-registry.core/GetRepository
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetRepository [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getRepository cli (GetRepositoryRequest/from-edn request))]
    (Repository/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetRule

(def ^:private GetRule-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetRule]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetRuleRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetRuleRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetRule
  {:facade      gcp.artifact-registry/get-rule
   :cmd         :gcp.artifact-registry.core/GetRule
   :group       :rules
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Rule}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getRule"}
   :arities     GetRule-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetRule))
                      (cond-> {:op      :gcp.artifact-registry.core/GetRule
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetRule [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getRule cli (GetRuleRequest/from-edn request))]
    (Rule/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetTag

(def ^:private GetTag-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetTag]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetTagRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetTagRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetTag
  {:facade      gcp.artifact-registry/get-tag
   :cmd         :gcp.artifact-registry.core/GetTag
   :group       :tags
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Tag}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getTag"}
   :arities     GetTag-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetTag))
                      (cond-> {:op      :gcp.artifact-registry.core/GetTag
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetTag [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getTag cli (GetTagRequest/from-edn request))]
    (Tag/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetVPCSCConfig

(def ^:private GetVPCSCConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetVPCSCConfig]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetVPCSCConfigRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetVPCSCConfigRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetVPCSCConfig
  {:facade      gcp.artifact-registry/get-vpcsc-config
   :cmd         :gcp.artifact-registry.core/GetVPCSCConfig
   :group       :vpcsc
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/VPCSCConfig}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getVPCSCConfig"}
   :arities     GetVPCSCConfig-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetVPCSCConfig))
                      (cond-> {:op      :gcp.artifact-registry.core/GetVPCSCConfig
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetVPCSCConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getVPCSCConfig cli (GetVPCSCConfigRequest/from-edn request))]
    (VPCSCConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetVersion

(def ^:private GetVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/GetVersion]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/GetVersionRequest]]]
      [:name [:catn [:name :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/GetVersionRequest]]]
      [:client-name [:catn [:client :gcp.artifact-registry.core/client] [:name :string]]]]})

(dwim/defdwim ->GetVersion
  {:facade      gcp.artifact-registry/get-version
   :cmd         :gcp.artifact-registry.core/GetVersion
   :group       :versions
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Version}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "getVersion"}
   :arities     GetVersion-arities
   :normalize   (fn [{:keys [cmd client request name]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/GetVersion))
                      (cond-> {:op      :gcp.artifact-registry.core/GetVersion
                               :request (or request {:name name})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/GetVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getVersion cli (GetVersionRequest/from-edn request))]
    (Version/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ImportAptArtifactsAsync

(def ^:private ImportAptArtifactsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ImportAptArtifactsAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ImportAptArtifactsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ImportAptArtifactsRequest]]]]})

(dwim/defdwim ->ImportAptArtifactsAsync
  {:facade      gcp.artifact-registry/import-apt-artifacts-async
   :cmd         :gcp.artifact-registry.core/ImportAptArtifactsAsync
   :group       :apt
   :semantics   #{:async :create}
   :returns     {:future :operation-future :schema :gcp.artifact-registry.v1/ImportAptArtifactsResponse :metadata :gcp.artifact-registry.v1/ImportAptArtifactsMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "importAptArtifactsAsync"}
   :arities     ImportAptArtifactsAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ImportAptArtifactsAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/ImportAptArtifactsAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ImportAptArtifactsAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.importAptArtifactsAsync cli (ImportAptArtifactsRequest/from-edn request))
      ImportAptArtifactsResponse/to-edn
      ImportAptArtifactsMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! ImportYumArtifactsAsync

(def ^:private ImportYumArtifactsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ImportYumArtifactsAsync]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ImportYumArtifactsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ImportYumArtifactsRequest]]]]})

(dwim/defdwim ->ImportYumArtifactsAsync
  {:facade      gcp.artifact-registry/import-yum-artifacts-async
   :cmd         :gcp.artifact-registry.core/ImportYumArtifactsAsync
   :group       :yum
   :semantics   #{:async :create}
   :returns     {:future :operation-future :schema :gcp.artifact-registry.v1/ImportYumArtifactsResponse :metadata :gcp.artifact-registry.v1/ImportYumArtifactsMetadata}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "importYumArtifactsAsync"}
   :arities     ImportYumArtifactsAsync-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ImportYumArtifactsAsync))
                      (cond-> {:op      :gcp.artifact-registry.core/ImportYumArtifactsAsync
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ImportYumArtifactsAsync [{c :client :keys [request]}]
  (let [cli (client c)]
    (g/wrap-operation-future
      (.importYumArtifactsAsync cli (ImportYumArtifactsRequest/from-edn request))
      ImportYumArtifactsResponse/to-edn
      ImportYumArtifactsMetadata/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListAttachments

(def ^:private ListAttachments-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListAttachments]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListAttachmentsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListAttachmentsRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListAttachments
  {:facade      gcp.artifact-registry/list-attachments
   :cmd         :gcp.artifact-registry.core/ListAttachments
   :group       :attachments
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/Attachment}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listAttachments"}
   :arities     ListAttachments-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListAttachments))
                      (cond-> {:op      :gcp.artifact-registry.core/ListAttachments
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListAttachments [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listAttachments cli (ListAttachmentsRequest/from-edn request))]
    (map Attachment/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListDockerImages

(def ^:private ListDockerImages-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListDockerImages]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListDockerImagesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListDockerImagesRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListDockerImages
  {:facade      gcp.artifact-registry/list-docker-images
   :cmd         :gcp.artifact-registry.core/ListDockerImages
   :group       :docker-images
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/DockerImage}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listDockerImages"}
   :arities     ListDockerImages-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListDockerImages))
                      (cond-> {:op      :gcp.artifact-registry.core/ListDockerImages
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListDockerImages [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listDockerImages cli (ListDockerImagesRequest/from-edn request))]
    (map DockerImage/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListFiles

(def ^:private ListFiles-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListFiles]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListFilesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListFilesRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListFiles
  {:facade      gcp.artifact-registry/list-files
   :cmd         :gcp.artifact-registry.core/ListFiles
   :group       :files
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/File}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listFiles"}
   :arities     ListFiles-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListFiles))
                      (cond-> {:op      :gcp.artifact-registry.core/ListFiles
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListFiles [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listFiles cli (ListFilesRequest/from-edn request))]
    (map File/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListLocations

(def ^:private ListLocations-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListLocations]]]
      [:request [:catn [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.foreign.com.google.cloud.location/ListLocationsRequest]]]]})

(dwim/defdwim ->ListLocations
  {:facade      gcp.artifact-registry/list-locations
   :cmd         :gcp.artifact-registry.core/ListLocations
   :group       :locations
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.foreign.com.google.cloud.location/Location}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listLocations"}
   :arities     ListLocations-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListLocations))
                      (cond-> {:op      :gcp.artifact-registry.core/ListLocations
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListLocations [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listLocations cli (location/ListLocationsRequest-from-edn request))]
    (map location/Location-to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListMavenArtifacts

(def ^:private ListMavenArtifacts-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListMavenArtifacts]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListMavenArtifactsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListMavenArtifactsRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListMavenArtifacts
  {:facade      gcp.artifact-registry/list-maven-artifacts
   :cmd         :gcp.artifact-registry.core/ListMavenArtifacts
   :group       :maven-artifacts
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/MavenArtifact}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listMavenArtifacts"}
   :arities     ListMavenArtifacts-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListMavenArtifacts))
                      (cond-> {:op      :gcp.artifact-registry.core/ListMavenArtifacts
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListMavenArtifacts [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listMavenArtifacts cli (ListMavenArtifactsRequest/from-edn request))]
    (map MavenArtifact/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListNpmPackages

(def ^:private ListNpmPackages-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListNpmPackages]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListNpmPackagesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListNpmPackagesRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListNpmPackages
  {:facade      gcp.artifact-registry/list-npm-packages
   :cmd         :gcp.artifact-registry.core/ListNpmPackages
   :group       :npm-packages
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/NpmPackage}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listNpmPackages"}
   :arities     ListNpmPackages-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListNpmPackages))
                      (cond-> {:op      :gcp.artifact-registry.core/ListNpmPackages
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListNpmPackages [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listNpmPackages cli (ListNpmPackagesRequest/from-edn request))]
    (map NpmPackage/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListPackages

(def ^:private ListPackages-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListPackages]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListPackagesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListPackagesRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListPackages
  {:facade      gcp.artifact-registry/list-packages
   :cmd         :gcp.artifact-registry.core/ListPackages
   :group       :packages
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/Package}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listPackages"}
   :arities     ListPackages-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListPackages))
                      (cond-> {:op      :gcp.artifact-registry.core/ListPackages
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListPackages [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listPackages cli (ListPackagesRequest/from-edn request))]
    (map Package/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListPythonPackages

(def ^:private ListPythonPackages-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListPythonPackages]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListPythonPackagesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListPythonPackagesRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListPythonPackages
  {:facade      gcp.artifact-registry/list-python-packages
   :cmd         :gcp.artifact-registry.core/ListPythonPackages
   :group       :python-packages
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/PythonPackage}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listPythonPackages"}
   :arities     ListPythonPackages-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListPythonPackages))
                      (cond-> {:op      :gcp.artifact-registry.core/ListPythonPackages
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListPythonPackages [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listPythonPackages cli (ListPythonPackagesRequest/from-edn request))]
    (map PythonPackage/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListRepositories

(def ^:private ListRepositories-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListRepositories]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListRepositoriesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListRepositoriesRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListRepositories
  {:facade      gcp.artifact-registry/list-repositories
   :cmd         :gcp.artifact-registry.core/ListRepositories
   :group       :repositories
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/Repository}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listRepositories"}
   :arities     ListRepositories-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListRepositories))
                      (cond-> {:op      :gcp.artifact-registry.core/ListRepositories
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListRepositories [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listRepositories cli (ListRepositoriesRequest/from-edn request))]
    (map Repository/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListRules

(def ^:private ListRules-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListRules]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListRulesRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListRulesRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListRules
  {:facade      gcp.artifact-registry/list-rules
   :cmd         :gcp.artifact-registry.core/ListRules
   :group       :rules
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/Rule}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listRules"}
   :arities     ListRules-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListRules))
                      (cond-> {:op      :gcp.artifact-registry.core/ListRules
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListRules [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listRules cli (ListRulesRequest/from-edn request))]
    (map Rule/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListTags

(def ^:private ListTags-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListTags]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListTagsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListTagsRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListTags
  {:facade      gcp.artifact-registry/list-tags
   :cmd         :gcp.artifact-registry.core/ListTags
   :group       :tags
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/Tag}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listTags"}
   :arities     ListTags-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListTags))
                      (cond-> {:op      :gcp.artifact-registry.core/ListTags
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListTags [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listTags cli (ListTagsRequest/from-edn request))]
    (map Tag/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListVersions

(def ^:private ListVersions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/ListVersions]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/ListVersionsRequest]]]
      [:parent [:catn [:parent :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/ListVersionsRequest]]]
      [:client-parent [:catn [:client :gcp.artifact-registry.core/client] [:parent :string]]]]})

(dwim/defdwim ->ListVersions
  {:facade      gcp.artifact-registry/list-versions
   :cmd         :gcp.artifact-registry.core/ListVersions
   :group       :versions
   :semantics   #{:lazy :read-only}
   :returns     {:collection :lazy-seq :schema :gcp.artifact-registry.v1/Version}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "listVersions"}
   :arities     ListVersions-arities
   :normalize   (fn [{:keys [cmd client request parent]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/ListVersions))
                      (cond-> {:op      :gcp.artifact-registry.core/ListVersions
                               :request (or request {:parent parent})}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/ListVersions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listVersions cli (ListVersionsRequest/from-edn request))]
    (map Version/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade      gcp.artifact-registry/set-iam-policy
   :cmd         :gcp.artifact-registry.core/SetIamPolicy
   :group       :iam
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/Policy}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "setIamPolicy"}
   :arities     SetIamPolicy-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/SetIamPolicy))
                      (cond-> {:op      :gcp.artifact-registry.core/SetIamPolicy
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli (iam/SetIamPolicyRequest-from-edn request))]
    (iam/Policy-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade      gcp.artifact-registry/test-iam-permissions
   :cmd         :gcp.artifact-registry.core/TestIamPermissions
   :group       :iam
   :semantics   #{:sync :read-only :blocking}
   :returns     {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "testIamPermissions"}
   :arities     TestIamPermissions-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/TestIamPermissions))
                      (cond-> {:op      :gcp.artifact-registry.core/TestIamPermissions
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli (iam/TestIamPermissionsRequest-from-edn request))]
    (iam/TestIamPermissionsResponse-to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateFile

(def ^:private UpdateFile-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdateFile]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdateFileRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdateFileRequest]]]]})

(dwim/defdwim ->UpdateFile
  {:facade      gcp.artifact-registry/update-file
   :cmd         :gcp.artifact-registry.core/UpdateFile
   :group       :files
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/File}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updateFile"}
   :arities     UpdateFile-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdateFile))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdateFile
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdateFile [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateFile cli (UpdateFileRequest/from-edn request))]
    (File/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdatePackage

(def ^:private UpdatePackage-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdatePackage]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdatePackageRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdatePackageRequest]]]]})

(dwim/defdwim ->UpdatePackage
  {:facade      gcp.artifact-registry/update-package
   :cmd         :gcp.artifact-registry.core/UpdatePackage
   :group       :packages
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Package}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updatePackage"}
   :arities     UpdatePackage-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdatePackage))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdatePackage
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdatePackage [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updatePackage cli (UpdatePackageRequest/from-edn request))]
    (Package/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateProjectSettings

(def ^:private UpdateProjectSettings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdateProjectSettings]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdateProjectSettingsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdateProjectSettingsRequest]]]]})

(dwim/defdwim ->UpdateProjectSettings
  {:facade      gcp.artifact-registry/update-project-settings
   :cmd         :gcp.artifact-registry.core/UpdateProjectSettings
   :group       :settings
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/ProjectSettings}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updateProjectSettings"}
   :arities     UpdateProjectSettings-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdateProjectSettings))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdateProjectSettings
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdateProjectSettings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateProjectSettings cli (UpdateProjectSettingsRequest/from-edn request))]
    (ProjectSettings/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateRepository

(def ^:private UpdateRepository-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdateRepository]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdateRepositoryRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdateRepositoryRequest]]]]})

(dwim/defdwim ->UpdateRepository
  {:facade      gcp.artifact-registry/update-repository
   :cmd         :gcp.artifact-registry.core/UpdateRepository
   :group       :repositories
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Repository}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updateRepository"}
   :arities     UpdateRepository-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdateRepository))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdateRepository
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdateRepository [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateRepository cli (UpdateRepositoryRequest/from-edn request))]
    (Repository/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateRule

(def ^:private UpdateRule-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdateRule]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdateRuleRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdateRuleRequest]]]]})

(dwim/defdwim ->UpdateRule
  {:facade      gcp.artifact-registry/update-rule
   :cmd         :gcp.artifact-registry.core/UpdateRule
   :group       :rules
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Rule}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updateRule"}
   :arities     UpdateRule-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdateRule))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdateRule
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdateRule [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateRule cli (UpdateRuleRequest/from-edn request))]
    (Rule/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateTag

(def ^:private UpdateTag-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdateTag]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdateTagRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdateTagRequest]]]]})

(dwim/defdwim ->UpdateTag
  {:facade      gcp.artifact-registry/update-tag
   :cmd         :gcp.artifact-registry.core/UpdateTag
   :group       :tags
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Tag}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updateTag"}
   :arities     UpdateTag-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdateTag))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdateTag
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdateTag [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateTag cli (UpdateTagRequest/from-edn request))]
    (Tag/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateVPCSCConfig

(def ^:private UpdateVPCSCConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdateVPCSCConfig]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest]]]]})

(dwim/defdwim ->UpdateVPCSCConfig
  {:facade      gcp.artifact-registry/update-vpcsc-config
   :cmd         :gcp.artifact-registry.core/UpdateVPCSCConfig
   :group       :vpcsc
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/VPCSCConfig}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updateVPCSCConfig"}
   :arities     UpdateVPCSCConfig-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdateVPCSCConfig))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdateVPCSCConfig
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdateVPCSCConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateVPCSCConfig cli (UpdateVPCSCConfigRequest/from-edn request))]
    (VPCSCConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateVersion

(def ^:private UpdateVersion-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.artifact-registry.core/UpdateVersion]]]
      [:request [:catn [:request :gcp.artifact-registry.v1/UpdateVersionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.artifact-registry.core/client] [:request :gcp.artifact-registry.v1/UpdateVersionRequest]]]]})

(dwim/defdwim ->UpdateVersion
  {:facade      gcp.artifact-registry/update-version
   :cmd         :gcp.artifact-registry.core/UpdateVersion
   :group       :versions
   :semantics   #{:update :sync :blocking}
   :returns     {:schema :gcp.artifact-registry.v1/Version}
   :java/method {:class "com.google.devtools.artifactregistry.v1.ArtifactRegistryClient" :method "updateVersion"}
   :arities     UpdateVersion-arities
   :normalize   (fn [{:keys [cmd client request]}]
                  (or (some-> cmd (assoc :op :gcp.artifact-registry.core/UpdateVersion))
                      (cond-> {:op      :gcp.artifact-registry.core/UpdateVersion
                               :request request}
                        (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.artifact-registry.core/UpdateVersion [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateVersion cli (UpdateVersionRequest/from-edn request))]
    (Version/to-edn response)))
