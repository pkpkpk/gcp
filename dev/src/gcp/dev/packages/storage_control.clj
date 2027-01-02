(ns gcp.dev.packages.storage-control
  "Package definition for gcp.storage-control."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]))

(def pkg-key :storage-control)

(def main-namespaces
  ['gcp.storage-control.core
   'gcp.storage-control])

(def client-fqcns
  ["com.google.storage.control.v2.StorageControlClient"])

(def package
  {:name                    'gcp.storage-control
   :lib                     'com.github.pkpkpk/gcp.storage-control
   :description             "edn bindings for the google-cloud-storage-control sdk"
   :package-root            (io/file layout/packages-root "storage-control")
   :bindings-target-root    (io/file layout/packages-root "storage-control/src/bindings")
   :state-root              (io/file layout/state-root "storage-control")
   :type                    :static
   :monorepo?               true
   :googleapis/mvn-org      "com.google.cloud"
   :googleapis/mvn-artifact "google-cloud-storage-control"
   :googleapis/git-repo        "google-cloud-java"
   :googleapis/git-repo-root   "java-storage"
   :googleapis/git-upstream-subdir "java-storage/google-cloud-storage-control"
   :main-namespaces         main-namespaces
   :client-fqcns            client-fqcns
   :facades                 [{:facade-ns   'gcp.storage-control
                              :core-ns     'gcp.storage-control.core
                              :client-fqcn "com.google.storage.control.v2.StorageControlClient"
                              :dk-filter   "uri = \"https://docs.cloud.google.com/storage/*\""}]
   :api-roots               ["com.google.storage.control.v2.StorageControlClient"
                             "com.google.storage.control.v2.StorageControlSettings"]
   :certify-roots           ["com.google.storage.control.v2.AnywhereCache"
                             "com.google.storage.control.v2.AnywhereCacheName"
                             "com.google.storage.control.v2.BucketName"
                             "com.google.storage.control.v2.CommonLongRunningOperationMetadata"
                             "com.google.storage.control.v2.CreateAnywhereCacheMetadata"
                             "com.google.storage.control.v2.CreateAnywhereCacheRequest"
                             "com.google.storage.control.v2.CreateFolderRequest"
                             "com.google.storage.control.v2.CreateManagedFolderRequest"
                             "com.google.storage.control.v2.CreateRapidCacheMetadata"
                             "com.google.storage.control.v2.CreateRapidCacheRequest"
                             "com.google.storage.control.v2.DeleteFolderRecursiveMetadata"
                             "com.google.storage.control.v2.DeleteFolderRecursiveRequest"
                             "com.google.storage.control.v2.DeleteFolderRequest"
                             "com.google.storage.control.v2.DeleteManagedFolderRequest"
                             "com.google.storage.control.v2.DisableAnywhereCacheRequest"
                             "com.google.storage.control.v2.DisableRapidCacheMetadata"
                             "com.google.storage.control.v2.DisableRapidCacheRequest"
                             "com.google.storage.control.v2.FindingSummary"
                             "com.google.storage.control.v2.Folder"
                             "com.google.storage.control.v2.FolderName"
                             "com.google.storage.control.v2.GetAnywhereCacheRequest"
                             "com.google.storage.control.v2.GetFolderIntelligenceConfigRequest"
                             "com.google.storage.control.v2.GetFolderRequest"
                             "com.google.storage.control.v2.GetIntelligenceFindingRequest"
                             "com.google.storage.control.v2.GetIntelligenceFindingRevisionRequest"
                             "com.google.storage.control.v2.GetManagedFolderRequest"
                             "com.google.storage.control.v2.GetOrganizationIntelligenceConfigRequest"
                             "com.google.storage.control.v2.GetProjectIntelligenceConfigRequest"
                             "com.google.storage.control.v2.GetRapidCacheRequest"
                             "com.google.storage.control.v2.GetStorageLayoutRequest"
                             "com.google.storage.control.v2.IntelligenceConfig"
                             "com.google.storage.control.v2.IntelligenceConfigName"
                             "com.google.storage.control.v2.IntelligenceFinding"
                             "com.google.storage.control.v2.IntelligenceFindingName"
                             "com.google.storage.control.v2.IntelligenceFindingRevision"
                             "com.google.storage.control.v2.IntelligenceFindingRevisionName"
                             "com.google.storage.control.v2.ListAnywhereCachesRequest"
                             "com.google.storage.control.v2.ListAnywhereCachesResponse"
                             "com.google.storage.control.v2.ListFoldersRequest"
                             "com.google.storage.control.v2.ListFoldersResponse"
                             "com.google.storage.control.v2.ListIntelligenceFindingRevisionsRequest"
                             "com.google.storage.control.v2.ListIntelligenceFindingRevisionsResponse"
                             "com.google.storage.control.v2.ListIntelligenceFindingsRequest"
                             "com.google.storage.control.v2.ListIntelligenceFindingsResponse"
                             "com.google.storage.control.v2.ListManagedFoldersRequest"
                             "com.google.storage.control.v2.ListManagedFoldersResponse"
                             "com.google.storage.control.v2.ListRapidCachesRequest"
                             "com.google.storage.control.v2.ListRapidCachesResponse"
                             "com.google.storage.control.v2.LocationName"
                             "com.google.storage.control.v2.ManagedFolder"
                             "com.google.storage.control.v2.ManagedFolderName"
                             "com.google.storage.control.v2.ObjectFullContext"
                             "com.google.storage.control.v2.ObjectName"
                             "com.google.storage.control.v2.PauseAnywhereCacheRequest"
                             "com.google.storage.control.v2.PendingRenameInfo"
                             "com.google.storage.control.v2.RapidCache"
                             "com.google.storage.control.v2.RapidCacheName"
                             "com.google.storage.control.v2.RenameFolderMetadata"
                             "com.google.storage.control.v2.RenameFolderRequest"
                             "com.google.storage.control.v2.ResumeAnywhereCacheRequest"
                             "com.google.storage.control.v2.StorageLayout"
                             "com.google.storage.control.v2.StorageLayoutName"
                             "com.google.storage.control.v2.SummarizeIntelligenceFindingsRequest"
                             "com.google.storage.control.v2.SummarizeIntelligenceFindingsResponse"
                             "com.google.storage.control.v2.UpdateAnywhereCacheMetadata"
                             "com.google.storage.control.v2.UpdateAnywhereCacheRequest"
                             "com.google.storage.control.v2.UpdateFolderIntelligenceConfigRequest"
                             "com.google.storage.control.v2.UpdateManagedFolderRequest"
                             "com.google.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest"
                             "com.google.storage.control.v2.UpdateProjectIntelligenceConfigRequest"
                             "com.google.storage.control.v2.UpdateRapidCacheMetadata"
                             "com.google.storage.control.v2.UpdateRapidCacheRequest"
                             "com.google.storage.control.v2.ViewObjectFullContextRequest"]
   :custom-namespace-mappings '{com.google.storage.control.v2.StorageControlSettings gcp.storage-control.StorageControlSettings
                                com.google.type.Interval gcp.foreign.com.google.type
                                com.google.type.Interval.Builder gcp.foreign.com.google.type
                                com.google.protobuf.Any gcp.foreign.com.google.protobuf
                                com.google.protobuf.Any.Builder gcp.foreign.com.google.protobuf}
   :exempt-types            #{"com.google.storage.control.v2.StorageControlClient.ListFoldersPagedResponse"
                              "com.google.storage.control.v2.StorageControlClient.ListManagedFoldersPagedResponse"
                              "com.google.storage.control.v2.StorageControlClient.ListAnywhereCachesPagedResponse"
                              "com.google.storage.control.v2.StorageControlClient.ListRapidCachesPagedResponse"
                              "com.google.storage.control.v2.StorageControlClient.ListIntelligenceFindingsPagedResponse"
                              "com.google.storage.control.v2.StorageControlClient.SummarizeIntelligenceFindingsPagedResponse"
                              "com.google.storage.control.v2.StorageControlClient.ListIntelligenceFindingRevisionsPagedResponse"}
   :include                 ["/google-cloud-storage-control/src/main/java/com/google/storage/control/v2"
                             "/proto-google-cloud-storage-control-v2/src/main/java/com/google/storage/control/v2"]
   :exclude                 ["/google-cloud-storage-control/src/main/java/com/google/storage/control/v2/stub"]
   :package-prefixes        #{"com.google.storage.control"}})

(reg/register! :storage-control package)
