(ns gcp.storage-control
  (:require
   [gcp.storage-control.core :as core]))

(def client core/client)

(defn discovery
  "Returns discovery metadata for gcp.storage-control."
  []
  ;; TODO: implement discovery metadata
  {:package 'gcp.storage-control})

(defn build-info
  "Returns build and SDK version metadata for gcp.storage-control."
  []
  ;; TODO: implement build-info metadata
  {:package 'gcp.storage-control})

#!----------------------------------------------------------------------------------------------------------------------

(defn create-anywhere-cache-async [& args]
  (core/execute! (core/->CreateAnywhereCacheAsync (vec args))))

(defn create-folder [& args]
  (core/execute! (core/->CreateFolder (vec args))))

(defn create-managed-folder [& args]
  (core/execute! (core/->CreateManagedFolder (vec args))))

(defn create-rapid-cache-async [& args]
  (core/execute! (core/->CreateRapidCacheAsync (vec args))))

(defn delete-folder [& args]
  (core/execute! (core/->DeleteFolder (vec args))))

(defn delete-folder-recursive-async [& args]
  (core/execute! (core/->DeleteFolderRecursiveAsync (vec args))))

(defn delete-managed-folder [& args]
  (core/execute! (core/->DeleteManagedFolder (vec args))))

(defn disable-anywhere-cache [& args]
  (core/execute! (core/->DisableAnywhereCache (vec args))))

(defn disable-rapid-cache-async [& args]
  (core/execute! (core/->DisableRapidCacheAsync (vec args))))

(defn get-anywhere-cache [& args]
  (core/execute! (core/->GetAnywhereCache (vec args))))

(defn get-folder [& args]
  (core/execute! (core/->GetFolder (vec args))))

(defn get-folder-intelligence-config [& args]
  (core/execute! (core/->GetFolderIntelligenceConfig (vec args))))

(defn get-http-json-operations-client [& args]
  (core/execute! (core/->GetHttpJsonOperationsClient (vec args))))

(defn get-iam-policy [& args]
  (core/execute! (core/->GetIamPolicy (vec args))))

(defn get-intelligence-finding [& args]
  (core/execute! (core/->GetIntelligenceFinding (vec args))))

(defn get-intelligence-finding-revision [& args]
  (core/execute! (core/->GetIntelligenceFindingRevision (vec args))))

(defn get-managed-folder [& args]
  (core/execute! (core/->GetManagedFolder (vec args))))

(defn get-operations-client [& args]
  (core/execute! (core/->GetOperationsClient (vec args))))

(defn get-organization-intelligence-config [& args]
  (core/execute! (core/->GetOrganizationIntelligenceConfig (vec args))))

(defn get-project-intelligence-config [& args]
  (core/execute! (core/->GetProjectIntelligenceConfig (vec args))))

(defn get-rapid-cache [& args]
  (core/execute! (core/->GetRapidCache (vec args))))

(defn get-storage-layout [& args]
  (core/execute! (core/->GetStorageLayout (vec args))))

(defn list-anywhere-caches [& args]
  (core/execute! (core/->ListAnywhereCaches (vec args))))

(defn list-folders [& args]
  (core/execute! (core/->ListFolders (vec args))))

(defn list-intelligence-finding-revisions [& args]
  (core/execute! (core/->ListIntelligenceFindingRevisions (vec args))))

(defn list-intelligence-findings [& args]
  (core/execute! (core/->ListIntelligenceFindings (vec args))))

(defn list-managed-folders [& args]
  (core/execute! (core/->ListManagedFolders (vec args))))

(defn list-rapid-caches [& args]
  (core/execute! (core/->ListRapidCaches (vec args))))

(defn pause-anywhere-cache [& args]
  (core/execute! (core/->PauseAnywhereCache (vec args))))

(defn rename-folder-async [& args]
  (core/execute! (core/->RenameFolderAsync (vec args))))

(defn resume-anywhere-cache [& args]
  (core/execute! (core/->ResumeAnywhereCache (vec args))))

(defn set-iam-policy [& args]
  (core/execute! (core/->SetIamPolicy (vec args))))

(defn summarize-intelligence-findings [& args]
  (core/execute! (core/->SummarizeIntelligenceFindings (vec args))))

(defn test-iam-permissions [& args]
  (core/execute! (core/->TestIamPermissions (vec args))))

(defn update-anywhere-cache-async [& args]
  (core/execute! (core/->UpdateAnywhereCacheAsync (vec args))))

(defn update-folder-intelligence-config [& args]
  (core/execute! (core/->UpdateFolderIntelligenceConfig (vec args))))

(defn update-managed-folder [& args]
  (core/execute! (core/->UpdateManagedFolder (vec args))))

(defn update-organization-intelligence-config [& args]
  (core/execute! (core/->UpdateOrganizationIntelligenceConfig (vec args))))

(defn update-project-intelligence-config [& args]
  (core/execute! (core/->UpdateProjectIntelligenceConfig (vec args))))

(defn update-rapid-cache-async [& args]
  (core/execute! (core/->UpdateRapidCacheAsync (vec args))))

(defn view-object-full-context [& args]
  (core/execute! (core/->ViewObjectFullContext (vec args))))
