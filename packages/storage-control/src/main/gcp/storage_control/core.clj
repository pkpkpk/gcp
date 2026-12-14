(ns gcp.storage-control.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.storage-control.StorageControlSettings :as StorageControlSettings]
   [gcp.storage.control.v2.AnywhereCache :as AnywhereCache]
   [gcp.storage.control.v2.CreateAnywhereCacheRequest :as CreateAnywhereCacheRequest]
   [gcp.storage.control.v2.CreateFolderRequest :as CreateFolderRequest]
   [gcp.storage.control.v2.CreateManagedFolderRequest :as CreateManagedFolderRequest]
   [gcp.storage.control.v2.CreateRapidCacheRequest :as CreateRapidCacheRequest]
   [gcp.storage.control.v2.DeleteFolderRecursiveRequest :as DeleteFolderRecursiveRequest]
   [gcp.storage.control.v2.DeleteFolderRequest :as DeleteFolderRequest]
   [gcp.storage.control.v2.DeleteManagedFolderRequest :as DeleteManagedFolderRequest]
   [gcp.storage.control.v2.DisableAnywhereCacheRequest :as DisableAnywhereCacheRequest]
   [gcp.storage.control.v2.DisableRapidCacheRequest :as DisableRapidCacheRequest]
   [gcp.storage.control.v2.Folder :as Folder]
   [gcp.storage.control.v2.GetAnywhereCacheRequest :as GetAnywhereCacheRequest]
   [gcp.storage.control.v2.GetFolderIntelligenceConfigRequest :as GetFolderIntelligenceConfigRequest]
   [gcp.storage.control.v2.GetFolderRequest :as GetFolderRequest]
   [gcp.storage.control.v2.GetIntelligenceFindingRequest :as GetIntelligenceFindingRequest]
   [gcp.storage.control.v2.GetIntelligenceFindingRevisionRequest :as GetIntelligenceFindingRevisionRequest]
   [gcp.storage.control.v2.GetManagedFolderRequest :as GetManagedFolderRequest]
   [gcp.storage.control.v2.GetOrganizationIntelligenceConfigRequest :as GetOrganizationIntelligenceConfigRequest]
   [gcp.storage.control.v2.GetProjectIntelligenceConfigRequest :as GetProjectIntelligenceConfigRequest]
   [gcp.storage.control.v2.GetRapidCacheRequest :as GetRapidCacheRequest]
   [gcp.storage.control.v2.GetStorageLayoutRequest :as GetStorageLayoutRequest]
   [gcp.storage.control.v2.IntelligenceConfig :as IntelligenceConfig]
   [gcp.storage.control.v2.IntelligenceFindingRevision :as IntelligenceFindingRevision]
   [gcp.storage.control.v2.ListAnywhereCachesRequest :as ListAnywhereCachesRequest]
   [gcp.storage.control.v2.ListFoldersRequest :as ListFoldersRequest]
   [gcp.storage.control.v2.ListIntelligenceFindingRevisionsRequest :as ListIntelligenceFindingRevisionsRequest]
   [gcp.storage.control.v2.ListIntelligenceFindingsRequest :as ListIntelligenceFindingsRequest]
   [gcp.storage.control.v2.ListManagedFoldersRequest :as ListManagedFoldersRequest]
   [gcp.storage.control.v2.ListRapidCachesRequest :as ListRapidCachesRequest]
   [gcp.storage.control.v2.ManagedFolder :as ManagedFolder]
   [gcp.storage.control.v2.ObjectFullContext :as ObjectFullContext]
   [gcp.storage.control.v2.PauseAnywhereCacheRequest :as PauseAnywhereCacheRequest]
   [gcp.storage.control.v2.RapidCache :as RapidCache]
   [gcp.storage.control.v2.RenameFolderRequest :as RenameFolderRequest]
   [gcp.storage.control.v2.ResumeAnywhereCacheRequest :as ResumeAnywhereCacheRequest]
   [gcp.storage.control.v2.StorageLayout :as StorageLayout]
   [gcp.storage.control.v2.SummarizeIntelligenceFindingsRequest :as SummarizeIntelligenceFindingsRequest]
   [gcp.storage.control.v2.UpdateAnywhereCacheRequest :as UpdateAnywhereCacheRequest]
   [gcp.storage.control.v2.UpdateFolderIntelligenceConfigRequest :as UpdateFolderIntelligenceConfigRequest]
   [gcp.storage.control.v2.UpdateManagedFolderRequest :as UpdateManagedFolderRequest]
   [gcp.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest :as UpdateOrganizationIntelligenceConfigRequest]
   [gcp.storage.control.v2.UpdateProjectIntelligenceConfigRequest :as UpdateProjectIntelligenceConfigRequest]
   [gcp.storage.control.v2.UpdateRapidCacheRequest :as UpdateRapidCacheRequest]
   [gcp.storage.control.v2.ViewObjectFullContextRequest :as ViewObjectFullContextRequest])
  (:import
   (com.google.storage.control.v2 StorageControlClient)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  "Returns a StorageControlClient instance (cached per settings arg)."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? StorageControlClient arg)
         arg
         (or (get @*clients arg)
             (let [c (StorageControlClient/create (StorageControlSettings/from-edn arg))]
               (swap! *clients assoc arg c)
               c))))))

(def registry
  {:gcp.storage-control.core/client
   [:or
    {:gcp/key       :gcp.storage-control.core/client
     :doc           "A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client."
     :error/message "a StorageControlClient, StorageControlSettings, or nil for default"}
    (g/instance-schema com.google.storage.control.v2.StorageControlClient)
    :gcp.storage-control/StorageControlSettings]

   :gcp.storage-control.core/CreateAnywhereCacheAsync
   [:map {:closed true :doc "cmd definition for StorageControlClient.createAnywhereCacheAsync"}
    [:op {:optional true} [:= :gcp.storage-control.core/CreateAnywhereCacheAsync]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/CreateAnywhereCacheRequest]]

   :gcp.storage-control.core/CreateFolder
   [:map {:closed true :doc "cmd definition for StorageControlClient.createFolder"}
    [:op {:optional true} [:= :gcp.storage-control.core/CreateFolder]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/CreateFolderRequest]]

   :gcp.storage-control.core/CreateManagedFolder
   [:map {:closed true :doc "cmd definition for StorageControlClient.createManagedFolder"}
    [:op {:optional true} [:= :gcp.storage-control.core/CreateManagedFolder]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/CreateManagedFolderRequest]]

   :gcp.storage-control.core/CreateRapidCacheAsync
   [:map {:closed true :doc "cmd definition for StorageControlClient.createRapidCacheAsync"}
    [:op {:optional true} [:= :gcp.storage-control.core/CreateRapidCacheAsync]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/CreateRapidCacheRequest]]

   :gcp.storage-control.core/DeleteFolder
   [:map {:closed true :doc "cmd definition for StorageControlClient.deleteFolder"}
    [:op {:optional true} [:= :gcp.storage-control.core/DeleteFolder]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/DeleteFolderRequest]]

   :gcp.storage-control.core/DeleteFolderRecursiveAsync
   [:map {:closed true :doc "cmd definition for StorageControlClient.deleteFolderRecursiveAsync"}
    [:op {:optional true} [:= :gcp.storage-control.core/DeleteFolderRecursiveAsync]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/DeleteFolderRecursiveRequest]]

   :gcp.storage-control.core/DeleteManagedFolder
   [:map {:closed true :doc "cmd definition for StorageControlClient.deleteManagedFolder"}
    [:op {:optional true} [:= :gcp.storage-control.core/DeleteManagedFolder]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/DeleteManagedFolderRequest]]

   :gcp.storage-control.core/DisableAnywhereCache
   [:map {:closed true :doc "cmd definition for StorageControlClient.disableAnywhereCache"}
    [:op {:optional true} [:= :gcp.storage-control.core/DisableAnywhereCache]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/DisableAnywhereCacheRequest]]

   :gcp.storage-control.core/DisableRapidCacheAsync
   [:map {:closed true :doc "cmd definition for StorageControlClient.disableRapidCacheAsync"}
    [:op {:optional true} [:= :gcp.storage-control.core/DisableRapidCacheAsync]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/DisableRapidCacheRequest]]

   :gcp.storage-control.core/GetAnywhereCache
   [:map {:closed true :doc "cmd definition for StorageControlClient.getAnywhereCache"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetAnywhereCache]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetAnywhereCacheRequest]]

   :gcp.storage-control.core/GetFolder
   [:map {:closed true :doc "cmd definition for StorageControlClient.getFolder"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetFolder]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetFolderRequest]]

   :gcp.storage-control.core/GetFolderIntelligenceConfig
   [:map {:closed true :doc "cmd definition for StorageControlClient.getFolderIntelligenceConfig"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetFolderIntelligenceConfig]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest]]

   :gcp.storage-control.core/GetHttpJsonOperationsClient
   [:map {:closed true :doc "cmd definition for StorageControlClient.getHttpJsonOperationsClient"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetHttpJsonOperationsClient]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]]

   :gcp.storage-control.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for StorageControlClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request (g/instance-schema com.google.iam.v1.GetIamPolicyRequest)]]

   :gcp.storage-control.core/GetIntelligenceFinding
   [:map {:closed true :doc "cmd definition for StorageControlClient.getIntelligenceFinding"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetIntelligenceFinding]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetIntelligenceFindingRequest]]

   :gcp.storage-control.core/GetIntelligenceFindingRevision
   [:map {:closed true :doc "cmd definition for StorageControlClient.getIntelligenceFindingRevision"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetIntelligenceFindingRevision]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest]]

   :gcp.storage-control.core/GetManagedFolder
   [:map {:closed true :doc "cmd definition for StorageControlClient.getManagedFolder"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetManagedFolder]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetManagedFolderRequest]]

   :gcp.storage-control.core/GetOperationsClient
   [:map {:closed true :doc "cmd definition for StorageControlClient.getOperationsClient"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetOperationsClient]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]]

   :gcp.storage-control.core/GetOrganizationIntelligenceConfig
   [:map {:closed true :doc "cmd definition for StorageControlClient.getOrganizationIntelligenceConfig"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetOrganizationIntelligenceConfig]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest]]

   :gcp.storage-control.core/GetProjectIntelligenceConfig
   [:map {:closed true :doc "cmd definition for StorageControlClient.getProjectIntelligenceConfig"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetProjectIntelligenceConfig]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest]]

   :gcp.storage-control.core/GetRapidCache
   [:map {:closed true :doc "cmd definition for StorageControlClient.getRapidCache"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetRapidCache]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetRapidCacheRequest]]

   :gcp.storage-control.core/GetStorageLayout
   [:map {:closed true :doc "cmd definition for StorageControlClient.getStorageLayout"}
    [:op {:optional true} [:= :gcp.storage-control.core/GetStorageLayout]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/GetStorageLayoutRequest]]

   :gcp.storage-control.core/ListAnywhereCaches
   [:map {:closed true :doc "cmd definition for StorageControlClient.listAnywhereCaches"}
    [:op {:optional true} [:= :gcp.storage-control.core/ListAnywhereCaches]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ListAnywhereCachesRequest]]

   :gcp.storage-control.core/ListFolders
   [:map {:closed true :doc "cmd definition for StorageControlClient.listFolders"}
    [:op {:optional true} [:= :gcp.storage-control.core/ListFolders]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ListFoldersRequest]]

   :gcp.storage-control.core/ListIntelligenceFindingRevisions
   [:map {:closed true :doc "cmd definition for StorageControlClient.listIntelligenceFindingRevisions"}
    [:op {:optional true} [:= :gcp.storage-control.core/ListIntelligenceFindingRevisions]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ListIntelligenceFindingRevisionsRequest]]

   :gcp.storage-control.core/ListIntelligenceFindings
   [:map {:closed true :doc "cmd definition for StorageControlClient.listIntelligenceFindings"}
    [:op {:optional true} [:= :gcp.storage-control.core/ListIntelligenceFindings]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ListIntelligenceFindingsRequest]]

   :gcp.storage-control.core/ListManagedFolders
   [:map {:closed true :doc "cmd definition for StorageControlClient.listManagedFolders"}
    [:op {:optional true} [:= :gcp.storage-control.core/ListManagedFolders]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ListManagedFoldersRequest]]

   :gcp.storage-control.core/ListRapidCaches
   [:map {:closed true :doc "cmd definition for StorageControlClient.listRapidCaches"}
    [:op {:optional true} [:= :gcp.storage-control.core/ListRapidCaches]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ListRapidCachesRequest]]

   :gcp.storage-control.core/PauseAnywhereCache
   [:map {:closed true :doc "cmd definition for StorageControlClient.pauseAnywhereCache"}
    [:op {:optional true} [:= :gcp.storage-control.core/PauseAnywhereCache]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/PauseAnywhereCacheRequest]]

   :gcp.storage-control.core/RenameFolderAsync
   [:map {:closed true :doc "cmd definition for StorageControlClient.renameFolderAsync"}
    [:op {:optional true} [:= :gcp.storage-control.core/RenameFolderAsync]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/RenameFolderRequest]]

   :gcp.storage-control.core/ResumeAnywhereCache
   [:map {:closed true :doc "cmd definition for StorageControlClient.resumeAnywhereCache"}
    [:op {:optional true} [:= :gcp.storage-control.core/ResumeAnywhereCache]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ResumeAnywhereCacheRequest]]

   :gcp.storage-control.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for StorageControlClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.storage-control.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request (g/instance-schema com.google.iam.v1.SetIamPolicyRequest)]]

   :gcp.storage-control.core/SummarizeIntelligenceFindings
   [:map {:closed true :doc "cmd definition for StorageControlClient.summarizeIntelligenceFindings"}
    [:op {:optional true} [:= :gcp.storage-control.core/SummarizeIntelligenceFindings]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest]]

   :gcp.storage-control.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for StorageControlClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.storage-control.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request (g/instance-schema com.google.iam.v1.TestIamPermissionsRequest)]]

   :gcp.storage-control.core/UpdateAnywhereCacheAsync
   [:map {:closed true :doc "cmd definition for StorageControlClient.updateAnywhereCacheAsync"}
    [:op {:optional true} [:= :gcp.storage-control.core/UpdateAnywhereCacheAsync]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/UpdateAnywhereCacheRequest]]

   :gcp.storage-control.core/UpdateFolderIntelligenceConfig
   [:map {:closed true :doc "cmd definition for StorageControlClient.updateFolderIntelligenceConfig"}
    [:op {:optional true} [:= :gcp.storage-control.core/UpdateFolderIntelligenceConfig]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest]]

   :gcp.storage-control.core/UpdateManagedFolder
   [:map {:closed true :doc "cmd definition for StorageControlClient.updateManagedFolder"}
    [:op {:optional true} [:= :gcp.storage-control.core/UpdateManagedFolder]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/UpdateManagedFolderRequest]]

   :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig
   [:map {:closed true :doc "cmd definition for StorageControlClient.updateOrganizationIntelligenceConfig"}
    [:op {:optional true} [:= :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest]]

   :gcp.storage-control.core/UpdateProjectIntelligenceConfig
   [:map {:closed true :doc "cmd definition for StorageControlClient.updateProjectIntelligenceConfig"}
    [:op {:optional true} [:= :gcp.storage-control.core/UpdateProjectIntelligenceConfig]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/UpdateProjectIntelligenceConfigRequest]]

   :gcp.storage-control.core/UpdateRapidCacheAsync
   [:map {:closed true :doc "cmd definition for StorageControlClient.updateRapidCacheAsync"}
    [:op {:optional true} [:= :gcp.storage-control.core/UpdateRapidCacheAsync]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/UpdateRapidCacheRequest]]

   :gcp.storage-control.core/ViewObjectFullContext
   [:map {:closed true :doc "cmd definition for StorageControlClient.viewObjectFullContext"}
    [:op {:optional true} [:= :gcp.storage-control.core/ViewObjectFullContext]]
    [:client {:optional true} [:ref :gcp.storage-control.core/client]]
    [:request :gcp.storage.control.v2/ViewObjectFullContextRequest]]})

(g/include-registry! "gcp.storage-control.core" registry)

(defmulti execute! :op)

#!----------------------------------------------------------------------------------------------------------------------
#! CreateAnywhereCacheAsync

(def ^:private CreateAnywhereCacheAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/CreateAnywhereCacheAsync]]]
      [:request [:catn [:request :gcp.storage.control.v2/CreateAnywhereCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/CreateAnywhereCacheRequest]]]]})

(dwim/defdwim ->CreateAnywhereCacheAsync
  {:facade    gcp.storage-control/create-anywhere-cache-async
   :cmd       :gcp.storage-control.core/CreateAnywhereCacheAsync
   :arities   CreateAnywhereCacheAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/CreateAnywhereCacheAsync))
                    (cond-> {:op :gcp.storage-control.core/CreateAnywhereCacheAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/CreateAnywhereCacheAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createAnywhereCacheAsync cli (CreateAnywhereCacheRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.storage.control.v2.AnywhereCache com.google.storage.control.v2.CreateAnywhereCacheMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateFolder

(def ^:private CreateFolder-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/CreateFolder]]]
      [:request [:catn [:request :gcp.storage.control.v2/CreateFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/CreateFolderRequest]]]]})

(dwim/defdwim ->CreateFolder
  {:facade    gcp.storage-control/create-folder
   :cmd       :gcp.storage-control.core/CreateFolder
   :arities   CreateFolder-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/CreateFolder))
                    (cond-> {:op :gcp.storage-control.core/CreateFolder
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/CreateFolder [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createFolder cli (CreateFolderRequest/from-edn request))]
    (Folder/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateManagedFolder

(def ^:private CreateManagedFolder-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/CreateManagedFolder]]]
      [:request [:catn [:request :gcp.storage.control.v2/CreateManagedFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/CreateManagedFolderRequest]]]]})

(dwim/defdwim ->CreateManagedFolder
  {:facade    gcp.storage-control/create-managed-folder
   :cmd       :gcp.storage-control.core/CreateManagedFolder
   :arities   CreateManagedFolder-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/CreateManagedFolder))
                    (cond-> {:op :gcp.storage-control.core/CreateManagedFolder
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/CreateManagedFolder [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createManagedFolder cli (CreateManagedFolderRequest/from-edn request))]
    (ManagedFolder/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! CreateRapidCacheAsync

(def ^:private CreateRapidCacheAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/CreateRapidCacheAsync]]]
      [:request [:catn [:request :gcp.storage.control.v2/CreateRapidCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/CreateRapidCacheRequest]]]]})

(dwim/defdwim ->CreateRapidCacheAsync
  {:facade    gcp.storage-control/create-rapid-cache-async
   :cmd       :gcp.storage-control.core/CreateRapidCacheAsync
   :arities   CreateRapidCacheAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/CreateRapidCacheAsync))
                    (cond-> {:op :gcp.storage-control.core/CreateRapidCacheAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/CreateRapidCacheAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.createRapidCacheAsync cli (CreateRapidCacheRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.storage.control.v2.RapidCache com.google.storage.control.v2.CreateRapidCacheMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteFolder

(def ^:private DeleteFolder-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/DeleteFolder]]]
      [:request [:catn [:request :gcp.storage.control.v2/DeleteFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/DeleteFolderRequest]]]]})

(dwim/defdwim ->DeleteFolder
  {:facade    gcp.storage-control/delete-folder
   :cmd       :gcp.storage-control.core/DeleteFolder
   :arities   DeleteFolder-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/DeleteFolder))
                    (cond-> {:op :gcp.storage-control.core/DeleteFolder
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/DeleteFolder [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deleteFolder cli (DeleteFolderRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteFolderRecursiveAsync

(def ^:private DeleteFolderRecursiveAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/DeleteFolderRecursiveAsync]]]
      [:request [:catn [:request :gcp.storage.control.v2/DeleteFolderRecursiveRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/DeleteFolderRecursiveRequest]]]]})

(dwim/defdwim ->DeleteFolderRecursiveAsync
  {:facade    gcp.storage-control/delete-folder-recursive-async
   :cmd       :gcp.storage-control.core/DeleteFolderRecursiveAsync
   :arities   DeleteFolderRecursiveAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/DeleteFolderRecursiveAsync))
                    (cond-> {:op :gcp.storage-control.core/DeleteFolderRecursiveAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/DeleteFolderRecursiveAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deleteFolderRecursiveAsync cli (DeleteFolderRecursiveRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.protobuf.Empty com.google.storage.control.v2.DeleteFolderRecursiveMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteManagedFolder

(def ^:private DeleteManagedFolder-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/DeleteManagedFolder]]]
      [:request [:catn [:request :gcp.storage.control.v2/DeleteManagedFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/DeleteManagedFolderRequest]]]]})

(dwim/defdwim ->DeleteManagedFolder
  {:facade    gcp.storage-control/delete-managed-folder
   :cmd       :gcp.storage-control.core/DeleteManagedFolder
   :arities   DeleteManagedFolder-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/DeleteManagedFolder))
                    (cond-> {:op :gcp.storage-control.core/DeleteManagedFolder
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/DeleteManagedFolder [{c :client :keys [request]}]
  (let [cli (client c)
        response (.deleteManagedFolder cli (DeleteManagedFolderRequest/from-edn request))]
    nil))

#!----------------------------------------------------------------------------------------------------------------------
#! DisableAnywhereCache

(def ^:private DisableAnywhereCache-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/DisableAnywhereCache]]]
      [:request [:catn [:request :gcp.storage.control.v2/DisableAnywhereCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/DisableAnywhereCacheRequest]]]]})

(dwim/defdwim ->DisableAnywhereCache
  {:facade    gcp.storage-control/disable-anywhere-cache
   :cmd       :gcp.storage-control.core/DisableAnywhereCache
   :arities   DisableAnywhereCache-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/DisableAnywhereCache))
                    (cond-> {:op :gcp.storage-control.core/DisableAnywhereCache
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/DisableAnywhereCache [{c :client :keys [request]}]
  (let [cli (client c)
        response (.disableAnywhereCache cli (DisableAnywhereCacheRequest/from-edn request))]
    (AnywhereCache/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! DisableRapidCacheAsync

(def ^:private DisableRapidCacheAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/DisableRapidCacheAsync]]]
      [:request [:catn [:request :gcp.storage.control.v2/DisableRapidCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/DisableRapidCacheRequest]]]]})

(dwim/defdwim ->DisableRapidCacheAsync
  {:facade    gcp.storage-control/disable-rapid-cache-async
   :cmd       :gcp.storage-control.core/DisableRapidCacheAsync
   :arities   DisableRapidCacheAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/DisableRapidCacheAsync))
                    (cond-> {:op :gcp.storage-control.core/DisableRapidCacheAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/DisableRapidCacheAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.disableRapidCacheAsync cli (DisableRapidCacheRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.storage.control.v2.RapidCache com.google.storage.control.v2.DisableRapidCacheMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetAnywhereCache

(def ^:private GetAnywhereCache-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetAnywhereCache]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetAnywhereCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetAnywhereCacheRequest]]]]})

(dwim/defdwim ->GetAnywhereCache
  {:facade    gcp.storage-control/get-anywhere-cache
   :cmd       :gcp.storage-control.core/GetAnywhereCache
   :arities   GetAnywhereCache-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetAnywhereCache))
                    (cond-> {:op :gcp.storage-control.core/GetAnywhereCache
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetAnywhereCache [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getAnywhereCache cli (GetAnywhereCacheRequest/from-edn request))]
    (AnywhereCache/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetFolder

(def ^:private GetFolder-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetFolder]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetFolderRequest]]]]})

(dwim/defdwim ->GetFolder
  {:facade    gcp.storage-control/get-folder
   :cmd       :gcp.storage-control.core/GetFolder
   :arities   GetFolder-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetFolder))
                    (cond-> {:op :gcp.storage-control.core/GetFolder
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetFolder [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getFolder cli (GetFolderRequest/from-edn request))]
    (Folder/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetFolderIntelligenceConfig

(def ^:private GetFolderIntelligenceConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetFolderIntelligenceConfig]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest]]]]})

(dwim/defdwim ->GetFolderIntelligenceConfig
  {:facade    gcp.storage-control/get-folder-intelligence-config
   :cmd       :gcp.storage-control.core/GetFolderIntelligenceConfig
   :arities   GetFolderIntelligenceConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetFolderIntelligenceConfig))
                    (cond-> {:op :gcp.storage-control.core/GetFolderIntelligenceConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetFolderIntelligenceConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getFolderIntelligenceConfig cli (GetFolderIntelligenceConfigRequest/from-edn request))]
    (IntelligenceConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetHttpJsonOperationsClient

(def ^:private GetHttpJsonOperationsClient-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetHttpJsonOperationsClient]]]
      [:client [:catn [:client :gcp.storage-control.core/client]]]]})

(dwim/defdwim ->GetHttpJsonOperationsClient
  {:facade    gcp.storage-control/get-http-json-operations-client
   :cmd       :gcp.storage-control.core/GetHttpJsonOperationsClient
   :arities   GetHttpJsonOperationsClient-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetHttpJsonOperationsClient))
                    (cond-> {:op :gcp.storage-control.core/GetHttpJsonOperationsClient}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetHttpJsonOperationsClient [{c :client}]
  (let [cli (client c)
        response (.getHttpJsonOperationsClient cli)]
    ;; Returns com.google.api.gax.httpjson.longrunning.OperationsClient handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetIamPolicy]]]
      [:request [:catn [:request (g/instance-schema com.google.iam.v1.GetIamPolicyRequest)]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request (g/instance-schema com.google.iam.v1.GetIamPolicyRequest)]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade    gcp.storage-control/get-iam-policy
   :cmd       :gcp.storage-control.core/GetIamPolicy
   :arities   GetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetIamPolicy))
                    (cond-> {:op :gcp.storage-control.core/GetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIamPolicy cli request)]
    ;; Returns com.google.iam.v1.Policy handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIntelligenceFinding

(def ^:private GetIntelligenceFinding-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetIntelligenceFinding]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetIntelligenceFindingRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetIntelligenceFindingRequest]]]]})

(dwim/defdwim ->GetIntelligenceFinding
  {:facade    gcp.storage-control/get-intelligence-finding
   :cmd       :gcp.storage-control.core/GetIntelligenceFinding
   :arities   GetIntelligenceFinding-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetIntelligenceFinding))
                    (cond-> {:op :gcp.storage-control.core/GetIntelligenceFinding
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetIntelligenceFinding [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIntelligenceFinding cli (GetIntelligenceFindingRequest/from-edn request))]
    ;; Returns com.google.storage.control.v2.IntelligenceFinding handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIntelligenceFindingRevision

(def ^:private GetIntelligenceFindingRevision-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetIntelligenceFindingRevision]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest]]]]})

(dwim/defdwim ->GetIntelligenceFindingRevision
  {:facade    gcp.storage-control/get-intelligence-finding-revision
   :cmd       :gcp.storage-control.core/GetIntelligenceFindingRevision
   :arities   GetIntelligenceFindingRevision-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetIntelligenceFindingRevision))
                    (cond-> {:op :gcp.storage-control.core/GetIntelligenceFindingRevision
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetIntelligenceFindingRevision [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getIntelligenceFindingRevision cli (GetIntelligenceFindingRevisionRequest/from-edn request))]
    (IntelligenceFindingRevision/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetManagedFolder

(def ^:private GetManagedFolder-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetManagedFolder]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetManagedFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetManagedFolderRequest]]]]})

(dwim/defdwim ->GetManagedFolder
  {:facade    gcp.storage-control/get-managed-folder
   :cmd       :gcp.storage-control.core/GetManagedFolder
   :arities   GetManagedFolder-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetManagedFolder))
                    (cond-> {:op :gcp.storage-control.core/GetManagedFolder
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetManagedFolder [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getManagedFolder cli (GetManagedFolderRequest/from-edn request))]
    (ManagedFolder/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetOperationsClient

(def ^:private GetOperationsClient-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetOperationsClient]]]
      [:client [:catn [:client :gcp.storage-control.core/client]]]]})

(dwim/defdwim ->GetOperationsClient
  {:facade    gcp.storage-control/get-operations-client
   :cmd       :gcp.storage-control.core/GetOperationsClient
   :arities   GetOperationsClient-arities
   :normalize (fn [{:keys [cmd client]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetOperationsClient))
                    (cond-> {:op :gcp.storage-control.core/GetOperationsClient}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetOperationsClient [{c :client}]
  (let [cli (client c)
        response (.getOperationsClient cli)]
    ;; Returns com.google.longrunning.OperationsClient handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! GetOrganizationIntelligenceConfig

(def ^:private GetOrganizationIntelligenceConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetOrganizationIntelligenceConfig]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest]]]]})

(dwim/defdwim ->GetOrganizationIntelligenceConfig
  {:facade    gcp.storage-control/get-organization-intelligence-config
   :cmd       :gcp.storage-control.core/GetOrganizationIntelligenceConfig
   :arities   GetOrganizationIntelligenceConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetOrganizationIntelligenceConfig))
                    (cond-> {:op :gcp.storage-control.core/GetOrganizationIntelligenceConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetOrganizationIntelligenceConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getOrganizationIntelligenceConfig cli (GetOrganizationIntelligenceConfigRequest/from-edn request))]
    (IntelligenceConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetProjectIntelligenceConfig

(def ^:private GetProjectIntelligenceConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetProjectIntelligenceConfig]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest]]]]})

(dwim/defdwim ->GetProjectIntelligenceConfig
  {:facade    gcp.storage-control/get-project-intelligence-config
   :cmd       :gcp.storage-control.core/GetProjectIntelligenceConfig
   :arities   GetProjectIntelligenceConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetProjectIntelligenceConfig))
                    (cond-> {:op :gcp.storage-control.core/GetProjectIntelligenceConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetProjectIntelligenceConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getProjectIntelligenceConfig cli (GetProjectIntelligenceConfigRequest/from-edn request))]
    (IntelligenceConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetRapidCache

(def ^:private GetRapidCache-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetRapidCache]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetRapidCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetRapidCacheRequest]]]]})

(dwim/defdwim ->GetRapidCache
  {:facade    gcp.storage-control/get-rapid-cache
   :cmd       :gcp.storage-control.core/GetRapidCache
   :arities   GetRapidCache-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetRapidCache))
                    (cond-> {:op :gcp.storage-control.core/GetRapidCache
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetRapidCache [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getRapidCache cli (GetRapidCacheRequest/from-edn request))]
    (RapidCache/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! GetStorageLayout

(def ^:private GetStorageLayout-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/GetStorageLayout]]]
      [:request [:catn [:request :gcp.storage.control.v2/GetStorageLayoutRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/GetStorageLayoutRequest]]]]})

(dwim/defdwim ->GetStorageLayout
  {:facade    gcp.storage-control/get-storage-layout
   :cmd       :gcp.storage-control.core/GetStorageLayout
   :arities   GetStorageLayout-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/GetStorageLayout))
                    (cond-> {:op :gcp.storage-control.core/GetStorageLayout
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/GetStorageLayout [{c :client :keys [request]}]
  (let [cli (client c)
        response (.getStorageLayout cli (GetStorageLayoutRequest/from-edn request))]
    (StorageLayout/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! ListAnywhereCaches

(def ^:private ListAnywhereCaches-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ListAnywhereCaches]]]
      [:request [:catn [:request :gcp.storage.control.v2/ListAnywhereCachesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ListAnywhereCachesRequest]]]]})

(dwim/defdwim ->ListAnywhereCaches
  {:facade    gcp.storage-control/list-anywhere-caches
   :cmd       :gcp.storage-control.core/ListAnywhereCaches
   :arities   ListAnywhereCaches-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ListAnywhereCaches))
                    (cond-> {:op :gcp.storage-control.core/ListAnywhereCaches
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ListAnywhereCaches [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listAnywhereCaches cli (ListAnywhereCachesRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListFolders

(def ^:private ListFolders-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ListFolders]]]
      [:request [:catn [:request :gcp.storage.control.v2/ListFoldersRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ListFoldersRequest]]]]})

(dwim/defdwim ->ListFolders
  {:facade    gcp.storage-control/list-folders
   :cmd       :gcp.storage-control.core/ListFolders
   :arities   ListFolders-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ListFolders))
                    (cond-> {:op :gcp.storage-control.core/ListFolders
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ListFolders [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listFolders cli (ListFoldersRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListIntelligenceFindingRevisions

(def ^:private ListIntelligenceFindingRevisions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ListIntelligenceFindingRevisions]]]
      [:request [:catn [:request :gcp.storage.control.v2/ListIntelligenceFindingRevisionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ListIntelligenceFindingRevisionsRequest]]]]})

(dwim/defdwim ->ListIntelligenceFindingRevisions
  {:facade    gcp.storage-control/list-intelligence-finding-revisions
   :cmd       :gcp.storage-control.core/ListIntelligenceFindingRevisions
   :arities   ListIntelligenceFindingRevisions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ListIntelligenceFindingRevisions))
                    (cond-> {:op :gcp.storage-control.core/ListIntelligenceFindingRevisions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ListIntelligenceFindingRevisions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listIntelligenceFindingRevisions cli (ListIntelligenceFindingRevisionsRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListIntelligenceFindings

(def ^:private ListIntelligenceFindings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ListIntelligenceFindings]]]
      [:request [:catn [:request :gcp.storage.control.v2/ListIntelligenceFindingsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ListIntelligenceFindingsRequest]]]]})

(dwim/defdwim ->ListIntelligenceFindings
  {:facade    gcp.storage-control/list-intelligence-findings
   :cmd       :gcp.storage-control.core/ListIntelligenceFindings
   :arities   ListIntelligenceFindings-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ListIntelligenceFindings))
                    (cond-> {:op :gcp.storage-control.core/ListIntelligenceFindings
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ListIntelligenceFindings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listIntelligenceFindings cli (ListIntelligenceFindingsRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListManagedFolders

(def ^:private ListManagedFolders-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ListManagedFolders]]]
      [:request [:catn [:request :gcp.storage.control.v2/ListManagedFoldersRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ListManagedFoldersRequest]]]]})

(dwim/defdwim ->ListManagedFolders
  {:facade    gcp.storage-control/list-managed-folders
   :cmd       :gcp.storage-control.core/ListManagedFolders
   :arities   ListManagedFolders-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ListManagedFolders))
                    (cond-> {:op :gcp.storage-control.core/ListManagedFolders
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ListManagedFolders [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listManagedFolders cli (ListManagedFoldersRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListRapidCaches

(def ^:private ListRapidCaches-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ListRapidCaches]]]
      [:request [:catn [:request :gcp.storage.control.v2/ListRapidCachesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ListRapidCachesRequest]]]]})

(dwim/defdwim ->ListRapidCaches
  {:facade    gcp.storage-control/list-rapid-caches
   :cmd       :gcp.storage-control.core/ListRapidCaches
   :arities   ListRapidCaches-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ListRapidCaches))
                    (cond-> {:op :gcp.storage-control.core/ListRapidCaches
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ListRapidCaches [{c :client :keys [request]}]
  (let [cli (client c)
        response (.listRapidCaches cli (ListRapidCachesRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! PauseAnywhereCache

(def ^:private PauseAnywhereCache-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/PauseAnywhereCache]]]
      [:request [:catn [:request :gcp.storage.control.v2/PauseAnywhereCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/PauseAnywhereCacheRequest]]]]})

(dwim/defdwim ->PauseAnywhereCache
  {:facade    gcp.storage-control/pause-anywhere-cache
   :cmd       :gcp.storage-control.core/PauseAnywhereCache
   :arities   PauseAnywhereCache-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/PauseAnywhereCache))
                    (cond-> {:op :gcp.storage-control.core/PauseAnywhereCache
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/PauseAnywhereCache [{c :client :keys [request]}]
  (let [cli (client c)
        response (.pauseAnywhereCache cli (PauseAnywhereCacheRequest/from-edn request))]
    (AnywhereCache/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! RenameFolderAsync

(def ^:private RenameFolderAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/RenameFolderAsync]]]
      [:request [:catn [:request :gcp.storage.control.v2/RenameFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/RenameFolderRequest]]]]})

(dwim/defdwim ->RenameFolderAsync
  {:facade    gcp.storage-control/rename-folder-async
   :cmd       :gcp.storage-control.core/RenameFolderAsync
   :arities   RenameFolderAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/RenameFolderAsync))
                    (cond-> {:op :gcp.storage-control.core/RenameFolderAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/RenameFolderAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.renameFolderAsync cli (RenameFolderRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.storage.control.v2.Folder com.google.storage.control.v2.RenameFolderMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! ResumeAnywhereCache

(def ^:private ResumeAnywhereCache-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ResumeAnywhereCache]]]
      [:request [:catn [:request :gcp.storage.control.v2/ResumeAnywhereCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ResumeAnywhereCacheRequest]]]]})

(dwim/defdwim ->ResumeAnywhereCache
  {:facade    gcp.storage-control/resume-anywhere-cache
   :cmd       :gcp.storage-control.core/ResumeAnywhereCache
   :arities   ResumeAnywhereCache-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ResumeAnywhereCache))
                    (cond-> {:op :gcp.storage-control.core/ResumeAnywhereCache
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ResumeAnywhereCache [{c :client :keys [request]}]
  (let [cli (client c)
        response (.resumeAnywhereCache cli (ResumeAnywhereCacheRequest/from-edn request))]
    (AnywhereCache/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/SetIamPolicy]]]
      [:request [:catn [:request (g/instance-schema com.google.iam.v1.SetIamPolicyRequest)]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request (g/instance-schema com.google.iam.v1.SetIamPolicyRequest)]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade    gcp.storage-control/set-iam-policy
   :cmd       :gcp.storage-control.core/SetIamPolicy
   :arities   SetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/SetIamPolicy))
                    (cond-> {:op :gcp.storage-control.core/SetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/SetIamPolicy [{c :client :keys [request]}]
  (let [cli (client c)
        response (.setIamPolicy cli request)]
    ;; Returns com.google.iam.v1.Policy handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! SummarizeIntelligenceFindings

(def ^:private SummarizeIntelligenceFindings-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/SummarizeIntelligenceFindings]]]
      [:request [:catn [:request :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest]]]]})

(dwim/defdwim ->SummarizeIntelligenceFindings
  {:facade    gcp.storage-control/summarize-intelligence-findings
   :cmd       :gcp.storage-control.core/SummarizeIntelligenceFindings
   :arities   SummarizeIntelligenceFindings-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/SummarizeIntelligenceFindings))
                    (cond-> {:op :gcp.storage-control.core/SummarizeIntelligenceFindings
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/SummarizeIntelligenceFindings [{c :client :keys [request]}]
  (let [cli (client c)
        response (.summarizeIntelligenceFindings cli (SummarizeIntelligenceFindingsRequest/from-edn request))]
    ;; TODO: replace identity with the element binding's to-edn fn
    (map identity (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/TestIamPermissions]]]
      [:request [:catn [:request (g/instance-schema com.google.iam.v1.TestIamPermissionsRequest)]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request (g/instance-schema com.google.iam.v1.TestIamPermissionsRequest)]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade    gcp.storage-control/test-iam-permissions
   :cmd       :gcp.storage-control.core/TestIamPermissions
   :arities   TestIamPermissions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/TestIamPermissions))
                    (cond-> {:op :gcp.storage-control.core/TestIamPermissions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/TestIamPermissions [{c :client :keys [request]}]
  (let [cli (client c)
        response (.testIamPermissions cli request)]
    ;; Returns com.google.iam.v1.TestIamPermissionsResponse handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateAnywhereCacheAsync

(def ^:private UpdateAnywhereCacheAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/UpdateAnywhereCacheAsync]]]
      [:request [:catn [:request :gcp.storage.control.v2/UpdateAnywhereCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/UpdateAnywhereCacheRequest]]]]})

(dwim/defdwim ->UpdateAnywhereCacheAsync
  {:facade    gcp.storage-control/update-anywhere-cache-async
   :cmd       :gcp.storage-control.core/UpdateAnywhereCacheAsync
   :arities   UpdateAnywhereCacheAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/UpdateAnywhereCacheAsync))
                    (cond-> {:op :gcp.storage-control.core/UpdateAnywhereCacheAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/UpdateAnywhereCacheAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateAnywhereCacheAsync cli (UpdateAnywhereCacheRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.storage.control.v2.AnywhereCache com.google.storage.control.v2.UpdateAnywhereCacheMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateFolderIntelligenceConfig

(def ^:private UpdateFolderIntelligenceConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/UpdateFolderIntelligenceConfig]]]
      [:request [:catn [:request :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest]]]]})

(dwim/defdwim ->UpdateFolderIntelligenceConfig
  {:facade    gcp.storage-control/update-folder-intelligence-config
   :cmd       :gcp.storage-control.core/UpdateFolderIntelligenceConfig
   :arities   UpdateFolderIntelligenceConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/UpdateFolderIntelligenceConfig))
                    (cond-> {:op :gcp.storage-control.core/UpdateFolderIntelligenceConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/UpdateFolderIntelligenceConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateFolderIntelligenceConfig cli (UpdateFolderIntelligenceConfigRequest/from-edn request))]
    (IntelligenceConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateManagedFolder

(def ^:private UpdateManagedFolder-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/UpdateManagedFolder]]]
      [:request [:catn [:request :gcp.storage.control.v2/UpdateManagedFolderRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/UpdateManagedFolderRequest]]]]})

(dwim/defdwim ->UpdateManagedFolder
  {:facade    gcp.storage-control/update-managed-folder
   :cmd       :gcp.storage-control.core/UpdateManagedFolder
   :arities   UpdateManagedFolder-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/UpdateManagedFolder))
                    (cond-> {:op :gcp.storage-control.core/UpdateManagedFolder
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/UpdateManagedFolder [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateManagedFolder cli (UpdateManagedFolderRequest/from-edn request))]
    (ManagedFolder/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateOrganizationIntelligenceConfig

(def ^:private UpdateOrganizationIntelligenceConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig]]]
      [:request [:catn [:request :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest]]]]})

(dwim/defdwim ->UpdateOrganizationIntelligenceConfig
  {:facade    gcp.storage-control/update-organization-intelligence-config
   :cmd       :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig
   :arities   UpdateOrganizationIntelligenceConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig))
                    (cond-> {:op :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateOrganizationIntelligenceConfig cli (UpdateOrganizationIntelligenceConfigRequest/from-edn request))]
    (IntelligenceConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateProjectIntelligenceConfig

(def ^:private UpdateProjectIntelligenceConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/UpdateProjectIntelligenceConfig]]]
      [:request [:catn [:request :gcp.storage.control.v2/UpdateProjectIntelligenceConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/UpdateProjectIntelligenceConfigRequest]]]]})

(dwim/defdwim ->UpdateProjectIntelligenceConfig
  {:facade    gcp.storage-control/update-project-intelligence-config
   :cmd       :gcp.storage-control.core/UpdateProjectIntelligenceConfig
   :arities   UpdateProjectIntelligenceConfig-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/UpdateProjectIntelligenceConfig))
                    (cond-> {:op :gcp.storage-control.core/UpdateProjectIntelligenceConfig
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/UpdateProjectIntelligenceConfig [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateProjectIntelligenceConfig cli (UpdateProjectIntelligenceConfigRequest/from-edn request))]
    (IntelligenceConfig/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateRapidCacheAsync

(def ^:private UpdateRapidCacheAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/UpdateRapidCacheAsync]]]
      [:request [:catn [:request :gcp.storage.control.v2/UpdateRapidCacheRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/UpdateRapidCacheRequest]]]]})

(dwim/defdwim ->UpdateRapidCacheAsync
  {:facade    gcp.storage-control/update-rapid-cache-async
   :cmd       :gcp.storage-control.core/UpdateRapidCacheAsync
   :arities   UpdateRapidCacheAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/UpdateRapidCacheAsync))
                    (cond-> {:op :gcp.storage-control.core/UpdateRapidCacheAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/UpdateRapidCacheAsync [{c :client :keys [request]}]
  (let [cli (client c)
        response (.updateRapidCacheAsync cli (UpdateRapidCacheRequest/from-edn request))]
    ;; Returns [com.google.api.gax.longrunning.OperationFuture com.google.storage.control.v2.RapidCache com.google.storage.control.v2.UpdateRapidCacheMetadata] handle directly (refine if unwrapping/to-edn is desired)
    response))

#!----------------------------------------------------------------------------------------------------------------------
#! ViewObjectFullContext

(def ^:private ViewObjectFullContext-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage-control.core/ViewObjectFullContext]]]
      [:request [:catn [:request :gcp.storage.control.v2/ViewObjectFullContextRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage-control.core/client] [:request :gcp.storage.control.v2/ViewObjectFullContextRequest]]]]})

(dwim/defdwim ->ViewObjectFullContext
  {:facade    gcp.storage-control/view-object-full-context
   :cmd       :gcp.storage-control.core/ViewObjectFullContext
   :arities   ViewObjectFullContext-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.storage-control.core/ViewObjectFullContext))
                    (cond-> {:op :gcp.storage-control.core/ViewObjectFullContext
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod execute! :gcp.storage-control.core/ViewObjectFullContext [{c :client :keys [request]}]
  (let [cli (client c)
        response (.viewObjectFullContext cli (ViewObjectFullContextRequest/from-edn request))]
    (ObjectFullContext/to-edn response)))
