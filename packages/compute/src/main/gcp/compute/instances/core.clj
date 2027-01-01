(ns gcp.compute.instances.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.compute.settings :as settings]
   [gcp.compute.v1.AddAccessConfigInstanceRequest :as AddAccessConfigInstanceRequest]
   [gcp.compute.v1.AddNetworkInterfaceInstanceRequest :as AddNetworkInterfaceInstanceRequest]
   [gcp.compute.v1.AddResourcePoliciesInstanceRequest :as AddResourcePoliciesInstanceRequest]
   [gcp.compute.v1.AggregatedListInstancesRequest :as AggregatedListInstancesRequest]
   [gcp.compute.v1.AttachDiskInstanceRequest :as AttachDiskInstanceRequest]
   [gcp.compute.v1.BulkInsertInstanceRequest :as BulkInsertInstanceRequest]
   [gcp.compute.v1.DeleteAccessConfigInstanceRequest :as DeleteAccessConfigInstanceRequest]
   [gcp.compute.v1.DeleteInstanceRequest :as DeleteInstanceRequest]
   [gcp.compute.v1.DeleteNetworkInterfaceInstanceRequest :as DeleteNetworkInterfaceInstanceRequest]
   [gcp.compute.v1.DetachDiskInstanceRequest :as DetachDiskInstanceRequest]
   [gcp.compute.v1.GetEffectiveFirewallsInstanceRequest :as GetEffectiveFirewallsInstanceRequest]
   [gcp.compute.v1.GetGuestAttributesInstanceRequest :as GetGuestAttributesInstanceRequest]
   [gcp.compute.v1.GetIamPolicyInstanceRequest :as GetIamPolicyInstanceRequest]
   [gcp.compute.v1.GetInstanceRequest :as GetInstanceRequest]
   [gcp.compute.v1.GetScreenshotInstanceRequest :as GetScreenshotInstanceRequest]
   [gcp.compute.v1.GetSerialPortOutputInstanceRequest :as GetSerialPortOutputInstanceRequest]
   [gcp.compute.v1.GetShieldedInstanceIdentityInstanceRequest :as GetShieldedInstanceIdentityInstanceRequest]
   [gcp.compute.v1.GuestAttributes :as GuestAttributes]
   [gcp.compute.v1.InsertInstanceRequest :as InsertInstanceRequest]
   [gcp.compute.v1.Instance :as Instance]
   [gcp.compute.v1.InstancesGetEffectiveFirewallsResponse :as InstancesGetEffectiveFirewallsResponse]
   [gcp.compute.v1.InstancesScopedList :as InstancesScopedList]
   [gcp.compute.v1.ListInstancesRequest :as ListInstancesRequest]
   [gcp.compute.v1.ListReferrersInstancesRequest :as ListReferrersInstancesRequest]
   [gcp.compute.v1.Operation :as Operation]
   [gcp.compute.v1.PerformMaintenanceInstanceRequest :as PerformMaintenanceInstanceRequest]
   [gcp.compute.v1.Policy :as Policy]
   [gcp.compute.v1.Reference :as Reference]
   [gcp.compute.v1.ReportHostAsFaultyInstanceRequest :as ReportHostAsFaultyInstanceRequest]
   [gcp.compute.v1.ResetInstanceRequest :as ResetInstanceRequest]
   [gcp.compute.v1.ResumeInstanceRequest :as ResumeInstanceRequest]
   [gcp.compute.v1.Screenshot :as Screenshot]
   [gcp.compute.v1.SendDiagnosticInterruptInstanceRequest :as SendDiagnosticInterruptInstanceRequest]
   [gcp.compute.v1.SendDiagnosticInterruptInstanceResponse :as SendDiagnosticInterruptInstanceResponse]
   [gcp.compute.v1.SerialPortOutput :as SerialPortOutput]
   [gcp.compute.v1.SetDeletionProtectionInstanceRequest :as SetDeletionProtectionInstanceRequest]
   [gcp.compute.v1.SetDiskAutoDeleteInstanceRequest :as SetDiskAutoDeleteInstanceRequest]
   [gcp.compute.v1.SetIamPolicyInstanceRequest :as SetIamPolicyInstanceRequest]
   [gcp.compute.v1.SetLabelsInstanceRequest :as SetLabelsInstanceRequest]
   [gcp.compute.v1.SetMachineResourcesInstanceRequest :as SetMachineResourcesInstanceRequest]
   [gcp.compute.v1.SetMachineTypeInstanceRequest :as SetMachineTypeInstanceRequest]
   [gcp.compute.v1.SetMetadataInstanceRequest :as SetMetadataInstanceRequest]
   [gcp.compute.v1.SetMinCpuPlatformInstanceRequest :as SetMinCpuPlatformInstanceRequest]
   [gcp.compute.v1.SetNameInstanceRequest :as SetNameInstanceRequest]
   [gcp.compute.v1.SetSchedulingInstanceRequest :as SetSchedulingInstanceRequest]
   [gcp.compute.v1.SetSecurityPolicyInstanceRequest :as SetSecurityPolicyInstanceRequest]
   [gcp.compute.v1.SetServiceAccountInstanceRequest :as SetServiceAccountInstanceRequest]
   [gcp.compute.v1.SetShieldedInstanceIntegrityPolicyInstanceRequest :as SetShieldedInstanceIntegrityPolicyInstanceRequest]
   [gcp.compute.v1.SetTagsInstanceRequest :as SetTagsInstanceRequest]
   [gcp.compute.v1.ShieldedInstanceIdentity :as ShieldedInstanceIdentity]
   [gcp.compute.v1.SimulateMaintenanceEventInstanceRequest :as SimulateMaintenanceEventInstanceRequest]
   [gcp.compute.v1.StartInstanceRequest :as StartInstanceRequest]
   [gcp.compute.v1.StartWithEncryptionKeyInstanceRequest :as StartWithEncryptionKeyInstanceRequest]
   [gcp.compute.v1.StopInstanceRequest :as StopInstanceRequest]
   [gcp.compute.v1.SuspendInstanceRequest :as SuspendInstanceRequest]
   [gcp.compute.v1.TestIamPermissionsInstanceRequest :as TestIamPermissionsInstanceRequest]
   [gcp.compute.v1.TestPermissionsResponse :as TestPermissionsResponse]
   [gcp.compute.v1.UpdateAccessConfigInstanceRequest :as UpdateAccessConfigInstanceRequest]
   [gcp.compute.v1.UpdateDisplayDeviceInstanceRequest :as UpdateDisplayDeviceInstanceRequest]
   [gcp.compute.v1.UpdateInstanceRequest :as UpdateInstanceRequest]
   [gcp.compute.v1.UpdateNetworkInterfaceInstanceRequest :as UpdateNetworkInterfaceInstanceRequest]
   [gcp.compute.v1.UpdateShieldedInstanceConfigInstanceRequest :as UpdateShieldedInstanceConfigInstanceRequest])
  (:import
   (com.google.api.gax.paging AbstractPagedListResponse)
   (com.google.cloud.compute.v1 InstancesClient InstancesSettings)
   (java.util Map$Entry)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn new-client
  "Creates a fresh, uncached, AutoCloseable InstancesClient instance.
   Close with `gcp.global/close!` or manage via `gcp.global/with-client`."
  ([]
   (new-client nil))
  ([arg]
   (InstancesClient/create ^InstancesSettings (settings/build-settings InstancesSettings #(InstancesSettings/newBuilder) arg))))

(defn client
  "Returns a cached shared InstancesClient singleton for `arg` (or `*client*` if bound,
   or `arg` directly if already a InstancesClient instance).
   Do NOT close the returned singleton with `with-open` or `g/close!`; use `new-client`
   with `gcp.global/with-client` for scoped disposable clients, or `close-clients!` on shutdown."
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? InstancesClient arg)
         arg
         (or (get @*clients arg)
             (let [c (new-client arg)]
               (swap! *clients assoc arg c)
               c))))))

(defn close-clients!
  "Closes and evicts all cached clients in `*clients`. Optional `opts` forwarded to `g/close!`."
  ([]
   (close-clients! nil))
  ([opts]
   (let [[old _] (reset-vals! *clients {})]
     (doseq [c (vals old)]
       (g/close! c opts)))
   nil))

(def registry
  {:gcp.compute.instances.core/client
   [:or
    {:gcp/key       :gcp.compute.instances.core/client
     :doc           "A InstancesClient instance, or nil for the default client."
     :error/message "a InstancesClient, or nil for default"}
    (g/instance-schema com.google.cloud.compute.v1.InstancesClient)
    :gcp.compute/Settings]

   :gcp.compute.instances.core/AddAccessConfigAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.addAccessConfigAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/AddAccessConfigAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/AddAccessConfigInstanceRequest]]

   :gcp.compute.instances.core/AddNetworkInterfaceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.addNetworkInterfaceAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/AddNetworkInterfaceAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/AddNetworkInterfaceInstanceRequest]]

   :gcp.compute.instances.core/AddResourcePoliciesAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.addResourcePoliciesAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/AddResourcePoliciesAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/AddResourcePoliciesInstanceRequest]]

   :gcp.compute.instances.core/AggregatedList
   [:map {:closed true :doc "cmd definition for InstancesClient.aggregatedList"}
    [:op {:optional true} [:= :gcp.compute.instances.core/AggregatedList]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/AggregatedListInstancesRequest]]

   :gcp.compute.instances.core/AttachDiskAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.attachDiskAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/AttachDiskAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/AttachDiskInstanceRequest]]

   :gcp.compute.instances.core/BulkInsertAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.bulkInsertAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/BulkInsertAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/BulkInsertInstanceRequest]]

   :gcp.compute.instances.core/DeleteAccessConfigAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.deleteAccessConfigAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/DeleteAccessConfigAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/DeleteAccessConfigInstanceRequest]]

   :gcp.compute.instances.core/DeleteAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.deleteAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/DeleteAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/DeleteInstanceRequest]]

   :gcp.compute.instances.core/DeleteNetworkInterfaceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.deleteNetworkInterfaceAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/DeleteNetworkInterfaceAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest]]

   :gcp.compute.instances.core/DetachDiskAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.detachDiskAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/DetachDiskAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/DetachDiskInstanceRequest]]

   :gcp.compute.instances.core/Get
   [:map {:closed true :doc "cmd definition for InstancesClient.get"}
    [:op {:optional true} [:= :gcp.compute.instances.core/Get]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/GetInstanceRequest]]

   :gcp.compute.instances.core/GetEffectiveFirewalls
   [:map {:closed true :doc "cmd definition for InstancesClient.getEffectiveFirewalls"}
    [:op {:optional true} [:= :gcp.compute.instances.core/GetEffectiveFirewalls]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest]]

   :gcp.compute.instances.core/GetGuestAttributes
   [:map {:closed true :doc "cmd definition for InstancesClient.getGuestAttributes"}
    [:op {:optional true} [:= :gcp.compute.instances.core/GetGuestAttributes]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/GetGuestAttributesInstanceRequest]]

   :gcp.compute.instances.core/GetIamPolicy
   [:map {:closed true :doc "cmd definition for InstancesClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.compute.instances.core/GetIamPolicy]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/GetIamPolicyInstanceRequest]]

   :gcp.compute.instances.core/GetScreenshot
   [:map {:closed true :doc "cmd definition for InstancesClient.getScreenshot"}
    [:op {:optional true} [:= :gcp.compute.instances.core/GetScreenshot]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/GetScreenshotInstanceRequest]]

   :gcp.compute.instances.core/GetSerialPortOutput
   [:map {:closed true :doc "cmd definition for InstancesClient.getSerialPortOutput"}
    [:op {:optional true} [:= :gcp.compute.instances.core/GetSerialPortOutput]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/GetSerialPortOutputInstanceRequest]]

   :gcp.compute.instances.core/GetShieldedInstanceIdentity
   [:map {:closed true :doc "cmd definition for InstancesClient.getShieldedInstanceIdentity"}
    [:op {:optional true} [:= :gcp.compute.instances.core/GetShieldedInstanceIdentity]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/GetShieldedInstanceIdentityInstanceRequest]]

   :gcp.compute.instances.core/InsertAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.insertAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/InsertAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/InsertInstanceRequest]]

   :gcp.compute.instances.core/List
   [:map {:closed true :doc "cmd definition for InstancesClient.list"}
    [:op {:optional true} [:= :gcp.compute.instances.core/List]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/ListInstancesRequest]]

   :gcp.compute.instances.core/ListReferrers
   [:map {:closed true :doc "cmd definition for InstancesClient.listReferrers"}
    [:op {:optional true} [:= :gcp.compute.instances.core/ListReferrers]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/ListReferrersInstancesRequest]]

   :gcp.compute.instances.core/PerformMaintenanceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.performMaintenanceAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/PerformMaintenanceAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/PerformMaintenanceInstanceRequest]]

   :gcp.compute.instances.core/ReportHostAsFaultyAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.reportHostAsFaultyAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/ReportHostAsFaultyAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/ReportHostAsFaultyInstanceRequest]]

   :gcp.compute.instances.core/ResetAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.resetAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/ResetAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/ResetInstanceRequest]]

   :gcp.compute.instances.core/ResumeAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.resumeAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/ResumeAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/ResumeInstanceRequest]]

   :gcp.compute.instances.core/SendDiagnosticInterrupt
   [:map {:closed true :doc "cmd definition for InstancesClient.sendDiagnosticInterrupt"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SendDiagnosticInterrupt]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest]]

   :gcp.compute.instances.core/SetDeletionProtectionAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setDeletionProtectionAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetDeletionProtectionAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetDeletionProtectionInstanceRequest]]

   :gcp.compute.instances.core/SetDiskAutoDeleteAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setDiskAutoDeleteAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetDiskAutoDeleteAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetDiskAutoDeleteInstanceRequest]]

   :gcp.compute.instances.core/SetIamPolicy
   [:map {:closed true :doc "cmd definition for InstancesClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetIamPolicy]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetIamPolicyInstanceRequest]]

   :gcp.compute.instances.core/SetLabelsAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setLabelsAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetLabelsAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetLabelsInstanceRequest]]

   :gcp.compute.instances.core/SetMachineResourcesAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setMachineResourcesAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetMachineResourcesAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetMachineResourcesInstanceRequest]]

   :gcp.compute.instances.core/SetMachineTypeAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setMachineTypeAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetMachineTypeAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetMachineTypeInstanceRequest]]

   :gcp.compute.instances.core/SetMetadataAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setMetadataAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetMetadataAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetMetadataInstanceRequest]]

   :gcp.compute.instances.core/SetMinCpuPlatformAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setMinCpuPlatformAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetMinCpuPlatformAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetMinCpuPlatformInstanceRequest]]

   :gcp.compute.instances.core/SetNameAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setNameAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetNameAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetNameInstanceRequest]]

   :gcp.compute.instances.core/SetSchedulingAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setSchedulingAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetSchedulingAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetSchedulingInstanceRequest]]

   :gcp.compute.instances.core/SetSecurityPolicyAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setSecurityPolicyAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetSecurityPolicyAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetSecurityPolicyInstanceRequest]]

   :gcp.compute.instances.core/SetServiceAccountAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setServiceAccountAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetServiceAccountAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetServiceAccountInstanceRequest]]

   :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setShieldedInstanceIntegrityPolicyAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest]]

   :gcp.compute.instances.core/SetTagsAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.setTagsAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SetTagsAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SetTagsInstanceRequest]]

   :gcp.compute.instances.core/SimulateMaintenanceEventAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.simulateMaintenanceEventAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SimulateMaintenanceEventAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SimulateMaintenanceEventInstanceRequest]]

   :gcp.compute.instances.core/StartAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.startAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/StartAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/StartInstanceRequest]]

   :gcp.compute.instances.core/StartWithEncryptionKeyAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.startWithEncryptionKeyAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/StartWithEncryptionKeyAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/StartWithEncryptionKeyInstanceRequest]]

   :gcp.compute.instances.core/StopAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.stopAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/StopAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/StopInstanceRequest]]

   :gcp.compute.instances.core/SuspendAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.suspendAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/SuspendAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/SuspendInstanceRequest]]

   :gcp.compute.instances.core/TestIamPermissions
   [:map {:closed true :doc "cmd definition for InstancesClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.compute.instances.core/TestIamPermissions]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/TestIamPermissionsInstanceRequest]]

   :gcp.compute.instances.core/UpdateAccessConfigAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.updateAccessConfigAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/UpdateAccessConfigAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/UpdateAccessConfigInstanceRequest]]

   :gcp.compute.instances.core/UpdateAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.updateAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/UpdateAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/UpdateInstanceRequest]]

   :gcp.compute.instances.core/UpdateDisplayDeviceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.updateDisplayDeviceAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/UpdateDisplayDeviceAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/UpdateDisplayDeviceInstanceRequest]]

   :gcp.compute.instances.core/UpdateNetworkInterfaceAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.updateNetworkInterfaceAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/UpdateNetworkInterfaceAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/UpdateNetworkInterfaceInstanceRequest]]

   :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync
   [:map {:closed true :doc "cmd definition for InstancesClient.updateShieldedInstanceConfigAsync"}
    [:op {:optional true} [:= :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync]]
    [:client {:optional true} [:ref :gcp.compute.instances.core/client]]
    [:request :gcp.compute.v1/UpdateShieldedInstanceConfigInstanceRequest]]})

(g/include-registry! "gcp.compute.instances.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! AddAccessConfigAsync

(def ^:private AddAccessConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/AddAccessConfigAsync]]]
      [:request [:catn [:request :gcp.compute.v1/AddAccessConfigInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/AddAccessConfigInstanceRequest]]]]})

(dwim/defdwim ->AddAccessConfigAsync
  {:facade    gcp.compute.instances/add-access-config-async
   :cmd       :gcp.compute.instances.core/AddAccessConfigAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "addAccessConfigAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   AddAccessConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/AddAccessConfigAsync))
                    (cond-> {:op :gcp.compute.instances.core/AddAccessConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/AddAccessConfigAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.addAccessConfigAsync cli (AddAccessConfigInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! AddNetworkInterfaceAsync

(def ^:private AddNetworkInterfaceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/AddNetworkInterfaceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/AddNetworkInterfaceInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/AddNetworkInterfaceInstanceRequest]]]]})

(dwim/defdwim ->AddNetworkInterfaceAsync
  {:facade    gcp.compute.instances/add-network-interface-async
   :cmd       :gcp.compute.instances.core/AddNetworkInterfaceAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "addNetworkInterfaceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   AddNetworkInterfaceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/AddNetworkInterfaceAsync))
                    (cond-> {:op :gcp.compute.instances.core/AddNetworkInterfaceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/AddNetworkInterfaceAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.addNetworkInterfaceAsync cli (AddNetworkInterfaceInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! AddResourcePoliciesAsync

(def ^:private AddResourcePoliciesAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/AddResourcePoliciesAsync]]]
      [:request [:catn [:request :gcp.compute.v1/AddResourcePoliciesInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/AddResourcePoliciesInstanceRequest]]]]})

(dwim/defdwim ->AddResourcePoliciesAsync
  {:facade    gcp.compute.instances/add-resource-policies-async
   :cmd       :gcp.compute.instances.core/AddResourcePoliciesAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "addResourcePoliciesAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   AddResourcePoliciesAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/AddResourcePoliciesAsync))
                    (cond-> {:op :gcp.compute.instances.core/AddResourcePoliciesAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/AddResourcePoliciesAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.addResourcePoliciesAsync cli (AddResourcePoliciesInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! AggregatedList

(def ^:private AggregatedList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/AggregatedList]]]
      [:request [:catn [:request :gcp.compute.v1/AggregatedListInstancesRequest]]]
      [:project [:catn [:project :string]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/AggregatedListInstancesRequest]]]
      [:client-project [:catn [:client :gcp.compute.instances.core/client] [:project :string]]]]})

(dwim/defdwim ->AggregatedList
  {:facade    gcp.compute.instances/aggregated-list
   :cmd       :gcp.compute.instances.core/AggregatedList
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "aggregatedList"
   :returns   {:schema [:map-of :string :gcp.compute.v1/InstancesScopedList]}
   :arities   AggregatedList-arities
   :normalize (fn [{:keys [cmd client request project]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/AggregatedList))
                    (cond-> {:op :gcp.compute.instances.core/AggregatedList
                             :request (or request {:project project})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/AggregatedList [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [^AbstractPagedListResponse response (.aggregatedList cli (AggregatedListInstancesRequest/from-edn request))]
      (into {}
            (map (fn [^Map$Entry e]
                   [(.getKey e) (InstancesScopedList/to-edn (.getValue e))]))
            (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! AttachDiskAsync

(def ^:private AttachDiskAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/AttachDiskAsync]]]
      [:request [:catn [:request :gcp.compute.v1/AttachDiskInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/AttachDiskInstanceRequest]]]]})

(dwim/defdwim ->AttachDiskAsync
  {:facade    gcp.compute.instances/attach-disk-async
   :cmd       :gcp.compute.instances.core/AttachDiskAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "attachDiskAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   AttachDiskAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/AttachDiskAsync))
                    (cond-> {:op :gcp.compute.instances.core/AttachDiskAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/AttachDiskAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.attachDiskAsync cli (AttachDiskInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! BulkInsertAsync

(def ^:private BulkInsertAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/BulkInsertAsync]]]
      [:request [:catn [:request :gcp.compute.v1/BulkInsertInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/BulkInsertInstanceRequest]]]]})

(dwim/defdwim ->BulkInsertAsync
  {:facade    gcp.compute.instances/bulk-insert-async
   :cmd       :gcp.compute.instances.core/BulkInsertAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "bulkInsertAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   BulkInsertAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/BulkInsertAsync))
                    (cond-> {:op :gcp.compute.instances.core/BulkInsertAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/BulkInsertAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.bulkInsertAsync cli (BulkInsertInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteAccessConfigAsync

(def ^:private DeleteAccessConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/DeleteAccessConfigAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteAccessConfigInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/DeleteAccessConfigInstanceRequest]]]]})

(dwim/defdwim ->DeleteAccessConfigAsync
  {:facade    gcp.compute.instances/delete-access-config-async
   :cmd       :gcp.compute.instances.core/DeleteAccessConfigAsync
   :group     :instances
   :semantics #{:async :destructive}
   :java/method "deleteAccessConfigAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DeleteAccessConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/DeleteAccessConfigAsync))
                    (cond-> {:op :gcp.compute.instances.core/DeleteAccessConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/DeleteAccessConfigAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.deleteAccessConfigAsync cli (DeleteAccessConfigInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteAsync

(def ^:private DeleteAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/DeleteAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/DeleteInstanceRequest]]]]})

(dwim/defdwim ->DeleteAsync
  {:facade    gcp.compute.instances/delete-async
   :cmd       :gcp.compute.instances.core/DeleteAsync
   :group     :instances
   :semantics #{:async :destructive}
   :java/method "deleteAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DeleteAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/DeleteAsync))
                    (cond-> {:op :gcp.compute.instances.core/DeleteAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/DeleteAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.deleteAsync cli (DeleteInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DeleteNetworkInterfaceAsync

(def ^:private DeleteNetworkInterfaceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/DeleteNetworkInterfaceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest]]]]})

(dwim/defdwim ->DeleteNetworkInterfaceAsync
  {:facade    gcp.compute.instances/delete-network-interface-async
   :cmd       :gcp.compute.instances.core/DeleteNetworkInterfaceAsync
   :group     :instances
   :semantics #{:async :destructive}
   :java/method "deleteNetworkInterfaceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DeleteNetworkInterfaceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/DeleteNetworkInterfaceAsync))
                    (cond-> {:op :gcp.compute.instances.core/DeleteNetworkInterfaceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/DeleteNetworkInterfaceAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.deleteNetworkInterfaceAsync cli (DeleteNetworkInterfaceInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! DetachDiskAsync

(def ^:private DetachDiskAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/DetachDiskAsync]]]
      [:request [:catn [:request :gcp.compute.v1/DetachDiskInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/DetachDiskInstanceRequest]]]]})

(dwim/defdwim ->DetachDiskAsync
  {:facade    gcp.compute.instances/detach-disk-async
   :cmd       :gcp.compute.instances.core/DetachDiskAsync
   :group     :instances
   :semantics #{:async :destructive}
   :java/method "detachDiskAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   DetachDiskAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/DetachDiskAsync))
                    (cond-> {:op :gcp.compute.instances.core/DetachDiskAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/DetachDiskAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.detachDiskAsync cli (DetachDiskInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! Get

(def ^:private Get-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/Get]]]
      [:request [:catn [:request :gcp.compute.v1/GetInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/GetInstanceRequest]]]]
   3 [:altn
      [:project-zone-instance [:catn [:project :string] [:zone :string] [:instance :string]]]]
   4 [:altn
      [:client-project-zone-instance [:catn [:client :gcp.compute.instances.core/client] [:project :string] [:zone :string] [:instance :string]]]]})

(dwim/defdwim ->Get
  {:facade    gcp.compute.instances/get
   :cmd       :gcp.compute.instances.core/Get
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "get"
   :returns   {:schema :gcp.compute.v1/Instance}
   :arities   Get-arities
   :normalize (fn [{:keys [cmd client request project zone instance]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/Get))
                    (cond-> {:op :gcp.compute.instances.core/Get
                             :request (or request {:project project :zone zone :instance instance})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/Get [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.get cli (GetInstanceRequest/from-edn request))]
      (Instance/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetEffectiveFirewalls

(def ^:private GetEffectiveFirewalls-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/GetEffectiveFirewalls]]]
      [:request [:catn [:request :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest]]]]})

(dwim/defdwim ->GetEffectiveFirewalls
  {:facade    gcp.compute.instances/get-effective-firewalls
   :cmd       :gcp.compute.instances.core/GetEffectiveFirewalls
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "getEffectiveFirewalls"
   :returns   {:schema :gcp.compute.v1/InstancesGetEffectiveFirewallsResponse}
   :arities   GetEffectiveFirewalls-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/GetEffectiveFirewalls))
                    (cond-> {:op :gcp.compute.instances.core/GetEffectiveFirewalls
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/GetEffectiveFirewalls [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.getEffectiveFirewalls cli (GetEffectiveFirewallsInstanceRequest/from-edn request))]
      (InstancesGetEffectiveFirewallsResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetGuestAttributes

(def ^:private GetGuestAttributes-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/GetGuestAttributes]]]
      [:request [:catn [:request :gcp.compute.v1/GetGuestAttributesInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/GetGuestAttributesInstanceRequest]]]]})

(dwim/defdwim ->GetGuestAttributes
  {:facade    gcp.compute.instances/get-guest-attributes
   :cmd       :gcp.compute.instances.core/GetGuestAttributes
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "getGuestAttributes"
   :returns   {:schema :gcp.compute.v1/GuestAttributes}
   :arities   GetGuestAttributes-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/GetGuestAttributes))
                    (cond-> {:op :gcp.compute.instances.core/GetGuestAttributes
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/GetGuestAttributes [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.getGuestAttributes cli (GetGuestAttributesInstanceRequest/from-edn request))]
      (GuestAttributes/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetIamPolicy

(def ^:private GetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/GetIamPolicy]]]
      [:request [:catn [:request :gcp.compute.v1/GetIamPolicyInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/GetIamPolicyInstanceRequest]]]]})

(dwim/defdwim ->GetIamPolicy
  {:facade    gcp.compute.instances/get-iam-policy
   :cmd       :gcp.compute.instances.core/GetIamPolicy
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "getIamPolicy"
   :returns   {:schema :gcp.compute.v1/Policy}
   :arities   GetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/GetIamPolicy))
                    (cond-> {:op :gcp.compute.instances.core/GetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/GetIamPolicy [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.getIamPolicy cli (GetIamPolicyInstanceRequest/from-edn request))]
      (Policy/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetScreenshot

(def ^:private GetScreenshot-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/GetScreenshot]]]
      [:request [:catn [:request :gcp.compute.v1/GetScreenshotInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/GetScreenshotInstanceRequest]]]]})

(dwim/defdwim ->GetScreenshot
  {:facade    gcp.compute.instances/get-screenshot
   :cmd       :gcp.compute.instances.core/GetScreenshot
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "getScreenshot"
   :returns   {:schema :gcp.compute.v1/Screenshot}
   :arities   GetScreenshot-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/GetScreenshot))
                    (cond-> {:op :gcp.compute.instances.core/GetScreenshot
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/GetScreenshot [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.getScreenshot cli (GetScreenshotInstanceRequest/from-edn request))]
      (Screenshot/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetSerialPortOutput

(def ^:private GetSerialPortOutput-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/GetSerialPortOutput]]]
      [:request [:catn [:request :gcp.compute.v1/GetSerialPortOutputInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/GetSerialPortOutputInstanceRequest]]]]
   3 [:altn
      [:project-zone-instance [:catn [:project :string] [:zone :string] [:instance :string]]]]
   4 [:altn
      [:client-project-zone-instance [:catn [:client :gcp.compute.instances.core/client] [:project :string] [:zone :string] [:instance :string]]]]})

(dwim/defdwim ->GetSerialPortOutput
  {:facade    gcp.compute.instances/get-serial-port-output
   :cmd       :gcp.compute.instances.core/GetSerialPortOutput
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "getSerialPortOutput"
   :returns   {:schema :gcp.compute.v1/SerialPortOutput}
   :arities   GetSerialPortOutput-arities
   :normalize (fn [{:keys [cmd client request project zone instance]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/GetSerialPortOutput))
                    (cond-> {:op :gcp.compute.instances.core/GetSerialPortOutput
                             :request (or request {:project project :zone zone :instance instance})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/GetSerialPortOutput [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.getSerialPortOutput cli (GetSerialPortOutputInstanceRequest/from-edn request))]
      (SerialPortOutput/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! GetShieldedInstanceIdentity

(def ^:private GetShieldedInstanceIdentity-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/GetShieldedInstanceIdentity]]]
      [:request [:catn [:request :gcp.compute.v1/GetShieldedInstanceIdentityInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/GetShieldedInstanceIdentityInstanceRequest]]]]})

(dwim/defdwim ->GetShieldedInstanceIdentity
  {:facade    gcp.compute.instances/get-shielded-instance-identity
   :cmd       :gcp.compute.instances.core/GetShieldedInstanceIdentity
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "getShieldedInstanceIdentity"
   :returns   {:schema :gcp.compute.v1/ShieldedInstanceIdentity}
   :arities   GetShieldedInstanceIdentity-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/GetShieldedInstanceIdentity))
                    (cond-> {:op :gcp.compute.instances.core/GetShieldedInstanceIdentity
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/GetShieldedInstanceIdentity [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.getShieldedInstanceIdentity cli (GetShieldedInstanceIdentityInstanceRequest/from-edn request))]
      (ShieldedInstanceIdentity/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! InsertAsync

(def ^:private InsertAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/InsertAsync]]]
      [:request [:catn [:request :gcp.compute.v1/InsertInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/InsertInstanceRequest]]]]})

(dwim/defdwim ->InsertAsync
  {:facade    gcp.compute.instances/insert-async
   :cmd       :gcp.compute.instances.core/InsertAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "insertAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   InsertAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/InsertAsync))
                    (cond-> {:op :gcp.compute.instances.core/InsertAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/InsertAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.insertAsync cli (InsertInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! List

(def ^:private List-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/List]]]
      [:request [:catn [:request :gcp.compute.v1/ListInstancesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/ListInstancesRequest]]]
      [:project-zone [:catn [:project :string] [:zone :string]]]]
   3 [:altn
      [:client-project-zone [:catn [:client :gcp.compute.instances.core/client] [:project :string] [:zone :string]]]]})

(dwim/defdwim ->List
  {:facade    gcp.compute.instances/list
   :cmd       :gcp.compute.instances.core/List
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "list"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Instance}
   :arities   List-arities
   :normalize (fn [{:keys [cmd client request project zone]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/List))
                    (cond-> {:op :gcp.compute.instances.core/List
                             :request (or request {:project project :zone zone})}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/List [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [^AbstractPagedListResponse response (.list cli (ListInstancesRequest/from-edn request))]
      (map Instance/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! ListReferrers

(def ^:private ListReferrers-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/ListReferrers]]]
      [:request [:catn [:request :gcp.compute.v1/ListReferrersInstancesRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/ListReferrersInstancesRequest]]]]})

(dwim/defdwim ->ListReferrers
  {:facade    gcp.compute.instances/list-referrers
   :cmd       :gcp.compute.instances.core/ListReferrers
   :group     :instances
   :semantics #{:sync :read-only}
   :java/method "listReferrers"
   :returns   {:collection :lazy-seq :schema :gcp.compute.v1/Reference}
   :arities   ListReferrers-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/ListReferrers))
                    (cond-> {:op :gcp.compute.instances.core/ListReferrers
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/ListReferrers [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [^AbstractPagedListResponse response (.listReferrers cli (ListReferrersInstancesRequest/from-edn request))]
      (map Reference/to-edn (seq (.iterateAll response))))))

#!----------------------------------------------------------------------------------------------------------------------
#! PerformMaintenanceAsync

(def ^:private PerformMaintenanceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/PerformMaintenanceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/PerformMaintenanceInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/PerformMaintenanceInstanceRequest]]]]})

(dwim/defdwim ->PerformMaintenanceAsync
  {:facade    gcp.compute.instances/perform-maintenance-async
   :cmd       :gcp.compute.instances.core/PerformMaintenanceAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "performMaintenanceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   PerformMaintenanceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/PerformMaintenanceAsync))
                    (cond-> {:op :gcp.compute.instances.core/PerformMaintenanceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/PerformMaintenanceAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.performMaintenanceAsync cli (PerformMaintenanceInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! ReportHostAsFaultyAsync

(def ^:private ReportHostAsFaultyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/ReportHostAsFaultyAsync]]]
      [:request [:catn [:request :gcp.compute.v1/ReportHostAsFaultyInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/ReportHostAsFaultyInstanceRequest]]]]})

(dwim/defdwim ->ReportHostAsFaultyAsync
  {:facade    gcp.compute.instances/report-host-as-faulty-async
   :cmd       :gcp.compute.instances.core/ReportHostAsFaultyAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "reportHostAsFaultyAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   ReportHostAsFaultyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/ReportHostAsFaultyAsync))
                    (cond-> {:op :gcp.compute.instances.core/ReportHostAsFaultyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/ReportHostAsFaultyAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.reportHostAsFaultyAsync cli (ReportHostAsFaultyInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! ResetAsync

(def ^:private ResetAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/ResetAsync]]]
      [:request [:catn [:request :gcp.compute.v1/ResetInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/ResetInstanceRequest]]]]})

(dwim/defdwim ->ResetAsync
  {:facade    gcp.compute.instances/reset-async
   :cmd       :gcp.compute.instances.core/ResetAsync
   :group     :instances
   :semantics #{:async :destructive}
   :java/method "resetAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   ResetAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/ResetAsync))
                    (cond-> {:op :gcp.compute.instances.core/ResetAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/ResetAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.resetAsync cli (ResetInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! ResumeAsync

(def ^:private ResumeAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/ResumeAsync]]]
      [:request [:catn [:request :gcp.compute.v1/ResumeInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/ResumeInstanceRequest]]]]})

(dwim/defdwim ->ResumeAsync
  {:facade    gcp.compute.instances/resume-async
   :cmd       :gcp.compute.instances.core/ResumeAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "resumeAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   ResumeAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/ResumeAsync))
                    (cond-> {:op :gcp.compute.instances.core/ResumeAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/ResumeAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.resumeAsync cli (ResumeInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SendDiagnosticInterrupt

(def ^:private SendDiagnosticInterrupt-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SendDiagnosticInterrupt]]]
      [:request [:catn [:request :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest]]]]})

(dwim/defdwim ->SendDiagnosticInterrupt
  {:facade    gcp.compute.instances/send-diagnostic-interrupt
   :cmd       :gcp.compute.instances.core/SendDiagnosticInterrupt
   :group     :instances
   :semantics #{:sync :write}
   :java/method "sendDiagnosticInterrupt"
   :returns   {:schema :gcp.compute.v1/SendDiagnosticInterruptInstanceResponse}
   :arities   SendDiagnosticInterrupt-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SendDiagnosticInterrupt))
                    (cond-> {:op :gcp.compute.instances.core/SendDiagnosticInterrupt
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SendDiagnosticInterrupt [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.sendDiagnosticInterrupt cli (SendDiagnosticInterruptInstanceRequest/from-edn request))]
      (SendDiagnosticInterruptInstanceResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetDeletionProtectionAsync

(def ^:private SetDeletionProtectionAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetDeletionProtectionAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetDeletionProtectionInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetDeletionProtectionInstanceRequest]]]]})

(dwim/defdwim ->SetDeletionProtectionAsync
  {:facade    gcp.compute.instances/set-deletion-protection-async
   :cmd       :gcp.compute.instances.core/SetDeletionProtectionAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setDeletionProtectionAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetDeletionProtectionAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetDeletionProtectionAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetDeletionProtectionAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetDeletionProtectionAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setDeletionProtectionAsync cli (SetDeletionProtectionInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetDiskAutoDeleteAsync

(def ^:private SetDiskAutoDeleteAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetDiskAutoDeleteAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetDiskAutoDeleteInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetDiskAutoDeleteInstanceRequest]]]]})

(dwim/defdwim ->SetDiskAutoDeleteAsync
  {:facade    gcp.compute.instances/set-disk-auto-delete-async
   :cmd       :gcp.compute.instances.core/SetDiskAutoDeleteAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setDiskAutoDeleteAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetDiskAutoDeleteAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetDiskAutoDeleteAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetDiskAutoDeleteAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetDiskAutoDeleteAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setDiskAutoDeleteAsync cli (SetDiskAutoDeleteInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetIamPolicy

(def ^:private SetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetIamPolicy]]]
      [:request [:catn [:request :gcp.compute.v1/SetIamPolicyInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetIamPolicyInstanceRequest]]]]})

(dwim/defdwim ->SetIamPolicy
  {:facade    gcp.compute.instances/set-iam-policy
   :cmd       :gcp.compute.instances.core/SetIamPolicy
   :group     :instances
   :semantics #{:sync :write}
   :java/method "setIamPolicy"
   :returns   {:schema :gcp.compute.v1/Policy}
   :arities   SetIamPolicy-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetIamPolicy))
                    (cond-> {:op :gcp.compute.instances.core/SetIamPolicy
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetIamPolicy [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.setIamPolicy cli (SetIamPolicyInstanceRequest/from-edn request))]
      (Policy/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! SetLabelsAsync

(def ^:private SetLabelsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetLabelsAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetLabelsInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetLabelsInstanceRequest]]]]})

(dwim/defdwim ->SetLabelsAsync
  {:facade    gcp.compute.instances/set-labels-async
   :cmd       :gcp.compute.instances.core/SetLabelsAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setLabelsAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetLabelsAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetLabelsAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetLabelsAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetLabelsAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setLabelsAsync cli (SetLabelsInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetMachineResourcesAsync

(def ^:private SetMachineResourcesAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetMachineResourcesAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetMachineResourcesInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetMachineResourcesInstanceRequest]]]]})

(dwim/defdwim ->SetMachineResourcesAsync
  {:facade    gcp.compute.instances/set-machine-resources-async
   :cmd       :gcp.compute.instances.core/SetMachineResourcesAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setMachineResourcesAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetMachineResourcesAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetMachineResourcesAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetMachineResourcesAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetMachineResourcesAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setMachineResourcesAsync cli (SetMachineResourcesInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetMachineTypeAsync

(def ^:private SetMachineTypeAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetMachineTypeAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetMachineTypeInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetMachineTypeInstanceRequest]]]]})

(dwim/defdwim ->SetMachineTypeAsync
  {:facade    gcp.compute.instances/set-machine-type-async
   :cmd       :gcp.compute.instances.core/SetMachineTypeAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setMachineTypeAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetMachineTypeAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetMachineTypeAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetMachineTypeAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetMachineTypeAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setMachineTypeAsync cli (SetMachineTypeInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetMetadataAsync

(def ^:private SetMetadataAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetMetadataAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetMetadataInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetMetadataInstanceRequest]]]]})

(dwim/defdwim ->SetMetadataAsync
  {:facade    gcp.compute.instances/set-metadata-async
   :cmd       :gcp.compute.instances.core/SetMetadataAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setMetadataAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetMetadataAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetMetadataAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetMetadataAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetMetadataAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setMetadataAsync cli (SetMetadataInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetMinCpuPlatformAsync

(def ^:private SetMinCpuPlatformAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetMinCpuPlatformAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetMinCpuPlatformInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetMinCpuPlatformInstanceRequest]]]]})

(dwim/defdwim ->SetMinCpuPlatformAsync
  {:facade    gcp.compute.instances/set-min-cpu-platform-async
   :cmd       :gcp.compute.instances.core/SetMinCpuPlatformAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setMinCpuPlatformAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetMinCpuPlatformAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetMinCpuPlatformAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetMinCpuPlatformAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetMinCpuPlatformAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setMinCpuPlatformAsync cli (SetMinCpuPlatformInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetNameAsync

(def ^:private SetNameAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetNameAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetNameInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetNameInstanceRequest]]]]})

(dwim/defdwim ->SetNameAsync
  {:facade    gcp.compute.instances/set-name-async
   :cmd       :gcp.compute.instances.core/SetNameAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setNameAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetNameAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetNameAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetNameAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetNameAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setNameAsync cli (SetNameInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetSchedulingAsync

(def ^:private SetSchedulingAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetSchedulingAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetSchedulingInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetSchedulingInstanceRequest]]]]})

(dwim/defdwim ->SetSchedulingAsync
  {:facade    gcp.compute.instances/set-scheduling-async
   :cmd       :gcp.compute.instances.core/SetSchedulingAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setSchedulingAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetSchedulingAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetSchedulingAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetSchedulingAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetSchedulingAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setSchedulingAsync cli (SetSchedulingInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetSecurityPolicyAsync

(def ^:private SetSecurityPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetSecurityPolicyAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetSecurityPolicyInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetSecurityPolicyInstanceRequest]]]]})

(dwim/defdwim ->SetSecurityPolicyAsync
  {:facade    gcp.compute.instances/set-security-policy-async
   :cmd       :gcp.compute.instances.core/SetSecurityPolicyAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setSecurityPolicyAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetSecurityPolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetSecurityPolicyAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetSecurityPolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetSecurityPolicyAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setSecurityPolicyAsync cli (SetSecurityPolicyInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetServiceAccountAsync

(def ^:private SetServiceAccountAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetServiceAccountAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetServiceAccountInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetServiceAccountInstanceRequest]]]]})

(dwim/defdwim ->SetServiceAccountAsync
  {:facade    gcp.compute.instances/set-service-account-async
   :cmd       :gcp.compute.instances.core/SetServiceAccountAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setServiceAccountAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetServiceAccountAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetServiceAccountAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetServiceAccountAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetServiceAccountAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setServiceAccountAsync cli (SetServiceAccountInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetShieldedInstanceIntegrityPolicyAsync

(def ^:private SetShieldedInstanceIntegrityPolicyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest]]]]})

(dwim/defdwim ->SetShieldedInstanceIntegrityPolicyAsync
  {:facade    gcp.compute.instances/set-shielded-instance-integrity-policy-async
   :cmd       :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setShieldedInstanceIntegrityPolicyAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetShieldedInstanceIntegrityPolicyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setShieldedInstanceIntegrityPolicyAsync cli (SetShieldedInstanceIntegrityPolicyInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SetTagsAsync

(def ^:private SetTagsAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SetTagsAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SetTagsInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SetTagsInstanceRequest]]]]})

(dwim/defdwim ->SetTagsAsync
  {:facade    gcp.compute.instances/set-tags-async
   :cmd       :gcp.compute.instances.core/SetTagsAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "setTagsAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SetTagsAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SetTagsAsync))
                    (cond-> {:op :gcp.compute.instances.core/SetTagsAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SetTagsAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.setTagsAsync cli (SetTagsInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SimulateMaintenanceEventAsync

(def ^:private SimulateMaintenanceEventAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SimulateMaintenanceEventAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SimulateMaintenanceEventInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SimulateMaintenanceEventInstanceRequest]]]]})

(dwim/defdwim ->SimulateMaintenanceEventAsync
  {:facade    gcp.compute.instances/simulate-maintenance-event-async
   :cmd       :gcp.compute.instances.core/SimulateMaintenanceEventAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "simulateMaintenanceEventAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SimulateMaintenanceEventAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SimulateMaintenanceEventAsync))
                    (cond-> {:op :gcp.compute.instances.core/SimulateMaintenanceEventAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SimulateMaintenanceEventAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.simulateMaintenanceEventAsync cli (SimulateMaintenanceEventInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! StartAsync

(def ^:private StartAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/StartAsync]]]
      [:request [:catn [:request :gcp.compute.v1/StartInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/StartInstanceRequest]]]]})

(dwim/defdwim ->StartAsync
  {:facade    gcp.compute.instances/start-async
   :cmd       :gcp.compute.instances.core/StartAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "startAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   StartAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/StartAsync))
                    (cond-> {:op :gcp.compute.instances.core/StartAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/StartAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.startAsync cli (StartInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! StartWithEncryptionKeyAsync

(def ^:private StartWithEncryptionKeyAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/StartWithEncryptionKeyAsync]]]
      [:request [:catn [:request :gcp.compute.v1/StartWithEncryptionKeyInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/StartWithEncryptionKeyInstanceRequest]]]]})

(dwim/defdwim ->StartWithEncryptionKeyAsync
  {:facade    gcp.compute.instances/start-with-encryption-key-async
   :cmd       :gcp.compute.instances.core/StartWithEncryptionKeyAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "startWithEncryptionKeyAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   StartWithEncryptionKeyAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/StartWithEncryptionKeyAsync))
                    (cond-> {:op :gcp.compute.instances.core/StartWithEncryptionKeyAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/StartWithEncryptionKeyAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.startWithEncryptionKeyAsync cli (StartWithEncryptionKeyInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! StopAsync

(def ^:private StopAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/StopAsync]]]
      [:request [:catn [:request :gcp.compute.v1/StopInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/StopInstanceRequest]]]]})

(dwim/defdwim ->StopAsync
  {:facade    gcp.compute.instances/stop-async
   :cmd       :gcp.compute.instances.core/StopAsync
   :group     :instances
   :semantics #{:async :destructive}
   :java/method "stopAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   StopAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/StopAsync))
                    (cond-> {:op :gcp.compute.instances.core/StopAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/StopAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.stopAsync cli (StopInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! SuspendAsync

(def ^:private SuspendAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/SuspendAsync]]]
      [:request [:catn [:request :gcp.compute.v1/SuspendInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/SuspendInstanceRequest]]]]})

(dwim/defdwim ->SuspendAsync
  {:facade    gcp.compute.instances/suspend-async
   :cmd       :gcp.compute.instances.core/SuspendAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "suspendAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   SuspendAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/SuspendAsync))
                    (cond-> {:op :gcp.compute.instances.core/SuspendAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/SuspendAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.suspendAsync cli (SuspendInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! TestIamPermissions

(def ^:private TestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/TestIamPermissions]]]
      [:request [:catn [:request :gcp.compute.v1/TestIamPermissionsInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/TestIamPermissionsInstanceRequest]]]]})

(dwim/defdwim ->TestIamPermissions
  {:facade    gcp.compute.instances/test-iam-permissions
   :cmd       :gcp.compute.instances.core/TestIamPermissions
   :group     :instances
   :semantics #{:sync :write}
   :java/method "testIamPermissions"
   :returns   {:schema :gcp.compute.v1/TestPermissionsResponse}
   :arities   TestIamPermissions-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/TestIamPermissions))
                    (cond-> {:op :gcp.compute.instances.core/TestIamPermissions
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/TestIamPermissions [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (let [response (.testIamPermissions cli (TestIamPermissionsInstanceRequest/from-edn request))]
      (TestPermissionsResponse/to-edn response))))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateAccessConfigAsync

(def ^:private UpdateAccessConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/UpdateAccessConfigAsync]]]
      [:request [:catn [:request :gcp.compute.v1/UpdateAccessConfigInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/UpdateAccessConfigInstanceRequest]]]]})

(dwim/defdwim ->UpdateAccessConfigAsync
  {:facade    gcp.compute.instances/update-access-config-async
   :cmd       :gcp.compute.instances.core/UpdateAccessConfigAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "updateAccessConfigAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   UpdateAccessConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/UpdateAccessConfigAsync))
                    (cond-> {:op :gcp.compute.instances.core/UpdateAccessConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/UpdateAccessConfigAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.updateAccessConfigAsync cli (UpdateAccessConfigInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateAsync

(def ^:private UpdateAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/UpdateAsync]]]
      [:request [:catn [:request :gcp.compute.v1/UpdateInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/UpdateInstanceRequest]]]]})

(dwim/defdwim ->UpdateAsync
  {:facade    gcp.compute.instances/update-async
   :cmd       :gcp.compute.instances.core/UpdateAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "updateAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   UpdateAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/UpdateAsync))
                    (cond-> {:op :gcp.compute.instances.core/UpdateAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/UpdateAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.updateAsync cli (UpdateInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateDisplayDeviceAsync

(def ^:private UpdateDisplayDeviceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/UpdateDisplayDeviceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/UpdateDisplayDeviceInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/UpdateDisplayDeviceInstanceRequest]]]]})

(dwim/defdwim ->UpdateDisplayDeviceAsync
  {:facade    gcp.compute.instances/update-display-device-async
   :cmd       :gcp.compute.instances.core/UpdateDisplayDeviceAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "updateDisplayDeviceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   UpdateDisplayDeviceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/UpdateDisplayDeviceAsync))
                    (cond-> {:op :gcp.compute.instances.core/UpdateDisplayDeviceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/UpdateDisplayDeviceAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.updateDisplayDeviceAsync cli (UpdateDisplayDeviceInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateNetworkInterfaceAsync

(def ^:private UpdateNetworkInterfaceAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/UpdateNetworkInterfaceAsync]]]
      [:request [:catn [:request :gcp.compute.v1/UpdateNetworkInterfaceInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/UpdateNetworkInterfaceInstanceRequest]]]]})

(dwim/defdwim ->UpdateNetworkInterfaceAsync
  {:facade    gcp.compute.instances/update-network-interface-async
   :cmd       :gcp.compute.instances.core/UpdateNetworkInterfaceAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "updateNetworkInterfaceAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   UpdateNetworkInterfaceAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/UpdateNetworkInterfaceAsync))
                    (cond-> {:op :gcp.compute.instances.core/UpdateNetworkInterfaceAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/UpdateNetworkInterfaceAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.updateNetworkInterfaceAsync cli (UpdateNetworkInterfaceInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! UpdateShieldedInstanceConfigAsync

(def ^:private UpdateShieldedInstanceConfigAsync-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync]]]
      [:request [:catn [:request :gcp.compute.v1/UpdateShieldedInstanceConfigInstanceRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.compute.instances.core/client] [:request :gcp.compute.v1/UpdateShieldedInstanceConfigInstanceRequest]]]]})

(dwim/defdwim ->UpdateShieldedInstanceConfigAsync
  {:facade    gcp.compute.instances/update-shielded-instance-config-async
   :cmd       :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync
   :group     :instances
   :semantics #{:async :write}
   :java/method "updateShieldedInstanceConfigAsync"
   :returns   {:future :operation-future :schema :gcp.compute.v1/Operation :metadata :gcp.compute.v1/Operation}
   :arities   UpdateShieldedInstanceConfigAsync-arities
   :normalize (fn [{:keys [cmd client request]}]
                (or (some-> cmd (assoc :op :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync))
                    (cond-> {:op :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync
                             :request request}
                      (some? client) (assoc :client client))))})

(defmethod g/-execute! :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync [{c :client :keys [request]}]
  (let [^InstancesClient cli (client c)]
    (g/wrap-operation-future
      (.updateShieldedInstanceConfigAsync cli (UpdateShieldedInstanceConfigInstanceRequest/from-edn request))
      Operation/to-edn
      Operation/to-edn)))
