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
   'gcp.compute.projects
   'gcp.compute.aux])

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
   :releasable?               false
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
                                :client-fqcn "com.google.cloud.compute.v1.InstancesClient"
                                :groups      [{:id    :aux
                                               :title "Aux Helpers (LROs, VM Configs, Ephemeral Instances)"
                                               :doc   "Operation error checking/waiting, Spot/boot-disk/network/metadata builders, serial-port log reads, and kill-switch-guarded ephemeral VMs."
                                               :url   "https://cloud.google.com/compute/docs"}]
                                :ops-overrides
                                {'gcp.compute.aux/ensure-operation-ok!
                                 {:group :aux :summary "Validates a Compute Operation EDN map, throwing structured ex-info on :error or :httpErrorStatusCode >= 400." :semantics #{:pure-local}}
                                 'gcp.compute.aux/wait-operation!
                                 {:group :aux :summary "Derefs a wrapped OperationFuture with timeout and validates via ensure-operation-ok!." :semantics #{:sync :blocking}}
                                 'gcp.compute.aux/boot-disk-from-family
                                 {:group :aux :summary "Builds a boot AttachedDisk EDN map from an image family with autoDelete true." :semantics #{:pure-local}}
                                 'gcp.compute.aux/spot-scheduling
                                 {:group :aux :summary "Builds a Spot Scheduling EDN map with instanceTerminationAction DELETE and optional maxRunDuration." :semantics #{:pure-local}}
                                 'gcp.compute.aux/default-network-interface
                                 {:group :aux :summary "Builds a NetworkInterface EDN map on the default VPC (or explicit network/subnetwork) with optional NAT external IP." :semantics #{:pure-local}}
                                 'gcp.compute.aux/metadata-items
                                 {:group :aux :summary "Converts a Clojure map {k v} into a Compute Metadata {:items [...]} EDN map." :semantics #{:pure-local}}
                                 'gcp.compute.aux/read-serial-port-log
                                 {:group :aux :summary "Reads serial port output for a Compute instance via instances/get-serial-port-output." :semantics #{:sync :read-only}}
                                 'gcp.compute.aux/with-ephemeral-instance
                                 {:group :aux :summary "Creates a VM with mandatory API-level maxRunDuration + DELETE kill-switch, optional serial boot marker wait, and guaranteed finally delete." :semantics #{:sync :write :destructive}}}}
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
   :certify-roots             ["com.google.cloud.compute.v1.AccessConfig"
                               "com.google.cloud.compute.v1.AddAccessConfigInstanceRequest"
                               "com.google.cloud.compute.v1.AddNetworkInterfaceInstanceRequest"
                               "com.google.cloud.compute.v1.AddResourcePoliciesDiskRequest"
                               "com.google.cloud.compute.v1.AddResourcePoliciesInstanceRequest"
                               "com.google.cloud.compute.v1.AggregatedListDisksRequest"
                               "com.google.cloud.compute.v1.AggregatedListGlobalOperationsRequest"
                               "com.google.cloud.compute.v1.AggregatedListInstancesRequest"
                               "com.google.cloud.compute.v1.AggregatedListMachineTypesRequest"
                               "com.google.cloud.compute.v1.AttachDiskInstanceRequest"
                               "com.google.cloud.compute.v1.AttachedDisk"
                               "com.google.cloud.compute.v1.BulkInsertDiskRequest"
                               "com.google.cloud.compute.v1.BulkInsertDiskResource"
                               "com.google.cloud.compute.v1.BulkInsertInstanceRequest"
                               "com.google.cloud.compute.v1.BulkInsertInstanceResource"
                               "com.google.cloud.compute.v1.BulkSetLabelsDiskRequest"
                               "com.google.cloud.compute.v1.BulkZoneSetLabelsRequest"
                               "com.google.cloud.compute.v1.CreateSnapshotDiskRequest"
                               "com.google.cloud.compute.v1.DeleteAccessConfigInstanceRequest"
                               "com.google.cloud.compute.v1.DeleteDiskRequest"
                               "com.google.cloud.compute.v1.DeleteGlobalOperationRequest"
                               "com.google.cloud.compute.v1.DeleteGlobalOperationResponse"
                               "com.google.cloud.compute.v1.DeleteImageRequest"
                               "com.google.cloud.compute.v1.DeleteInstanceRequest"
                               "com.google.cloud.compute.v1.DeleteNetworkInterfaceInstanceRequest"
                               "com.google.cloud.compute.v1.DeleteRegionOperationRequest"
                               "com.google.cloud.compute.v1.DeleteRegionOperationResponse"
                               "com.google.cloud.compute.v1.DeleteZoneOperationRequest"
                               "com.google.cloud.compute.v1.DeleteZoneOperationResponse"
                               "com.google.cloud.compute.v1.DeprecateImageRequest"
                               "com.google.cloud.compute.v1.DeprecationStatus"
                               "com.google.cloud.compute.v1.DetachDiskInstanceRequest"
                               "com.google.cloud.compute.v1.DisableXpnHostProjectRequest"
                               "com.google.cloud.compute.v1.DisableXpnResourceProjectRequest"
                               "com.google.cloud.compute.v1.Disk"
                               "com.google.cloud.compute.v1.DiskMoveRequest"
                               "com.google.cloud.compute.v1.DiskUpdateKmsKeyRequest"
                               "com.google.cloud.compute.v1.DisksAddResourcePoliciesRequest"
                               "com.google.cloud.compute.v1.DisksResizeRequest"
                               "com.google.cloud.compute.v1.DisksScopedList"
                               "com.google.cloud.compute.v1.DisksStartAsyncReplicationRequest"
                               "com.google.cloud.compute.v1.DisksStopGroupAsyncReplicationResource"
                               "com.google.cloud.compute.v1.DisplayDevice"
                               "com.google.cloud.compute.v1.EnableXpnHostProjectRequest"
                               "com.google.cloud.compute.v1.EnableXpnResourceProjectRequest"
                               "com.google.cloud.compute.v1.GetDiskRequest"
                               "com.google.cloud.compute.v1.GetEffectiveFirewallsInstanceRequest"
                               "com.google.cloud.compute.v1.GetFromFamilyImageRequest"
                               "com.google.cloud.compute.v1.GetGlobalOperationRequest"
                               "com.google.cloud.compute.v1.GetGuestAttributesInstanceRequest"
                               "com.google.cloud.compute.v1.GetIamPolicyDiskRequest"
                               "com.google.cloud.compute.v1.GetIamPolicyImageRequest"
                               "com.google.cloud.compute.v1.GetIamPolicyInstanceRequest"
                               "com.google.cloud.compute.v1.GetImageRequest"
                               "com.google.cloud.compute.v1.GetInstanceRequest"
                               "com.google.cloud.compute.v1.GetMachineTypeRequest"
                               "com.google.cloud.compute.v1.GetProjectRequest"
                               "com.google.cloud.compute.v1.GetRegionOperationRequest"
                               "com.google.cloud.compute.v1.GetRegionRequest"
                               "com.google.cloud.compute.v1.GetScreenshotInstanceRequest"
                               "com.google.cloud.compute.v1.GetSerialPortOutputInstanceRequest"
                               "com.google.cloud.compute.v1.GetShieldedInstanceIdentityInstanceRequest"
                               "com.google.cloud.compute.v1.GetXpnHostProjectRequest"
                               "com.google.cloud.compute.v1.GetXpnResourcesProjectsRequest"
                               "com.google.cloud.compute.v1.GetZoneOperationRequest"
                               "com.google.cloud.compute.v1.GetZoneRequest"
                               "com.google.cloud.compute.v1.GlobalSetLabelsRequest"
                               "com.google.cloud.compute.v1.GlobalSetPolicyRequest"
                               "com.google.cloud.compute.v1.GuestAttributes"
                               "com.google.cloud.compute.v1.Image"
                               "com.google.cloud.compute.v1.InsertDiskRequest"
                               "com.google.cloud.compute.v1.InsertImageRequest"
                               "com.google.cloud.compute.v1.InsertInstanceRequest"
                               "com.google.cloud.compute.v1.Instance"
                               "com.google.cloud.compute.v1.InstanceMoveRequest"
                               "com.google.cloud.compute.v1.InstancesAddResourcePoliciesRequest"
                               "com.google.cloud.compute.v1.InstancesGetEffectiveFirewallsResponse"
                               "com.google.cloud.compute.v1.InstancesReportHostAsFaultyRequest"
                               "com.google.cloud.compute.v1.InstancesScopedList"
                               "com.google.cloud.compute.v1.InstancesSetLabelsRequest"
                               "com.google.cloud.compute.v1.InstancesSetMachineResourcesRequest"
                               "com.google.cloud.compute.v1.InstancesSetMachineTypeRequest"
                               "com.google.cloud.compute.v1.InstancesSetMinCpuPlatformRequest"
                               "com.google.cloud.compute.v1.InstancesSetNameRequest"
                               "com.google.cloud.compute.v1.InstancesSetSecurityPolicyRequest"
                               "com.google.cloud.compute.v1.InstancesSetServiceAccountRequest"
                               "com.google.cloud.compute.v1.InstancesStartWithEncryptionKeyRequest"
                               "com.google.cloud.compute.v1.ListDisksRequest"
                               "com.google.cloud.compute.v1.ListGlobalOperationsRequest"
                               "com.google.cloud.compute.v1.ListImagesRequest"
                               "com.google.cloud.compute.v1.ListInstancesRequest"
                               "com.google.cloud.compute.v1.ListMachineTypesRequest"
                               "com.google.cloud.compute.v1.ListReferrersInstancesRequest"
                               "com.google.cloud.compute.v1.ListRegionOperationsRequest"
                               "com.google.cloud.compute.v1.ListRegionsRequest"
                               "com.google.cloud.compute.v1.ListXpnHostsProjectsRequest"
                               "com.google.cloud.compute.v1.ListZoneOperationsRequest"
                               "com.google.cloud.compute.v1.ListZonesRequest"
                               "com.google.cloud.compute.v1.MachineType"
                               "com.google.cloud.compute.v1.MachineTypesScopedList"
                               "com.google.cloud.compute.v1.Metadata"
                               "com.google.cloud.compute.v1.MoveDiskProjectRequest"
                               "com.google.cloud.compute.v1.MoveInstanceProjectRequest"
                               "com.google.cloud.compute.v1.NetworkInterface"
                               "com.google.cloud.compute.v1.Operation"
                               "com.google.cloud.compute.v1.OperationsScopedList"
                               "com.google.cloud.compute.v1.PatchImageRequest"
                               "com.google.cloud.compute.v1.PerformMaintenanceInstanceRequest"
                               "com.google.cloud.compute.v1.Policy"
                               "com.google.cloud.compute.v1.Project"
                               "com.google.cloud.compute.v1.ProjectsDisableXpnResourceRequest"
                               "com.google.cloud.compute.v1.ProjectsEnableXpnResourceRequest"
                               "com.google.cloud.compute.v1.ProjectsListXpnHostsRequest"
                               "com.google.cloud.compute.v1.ProjectsSetCloudArmorTierRequest"
                               "com.google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest"
                               "com.google.cloud.compute.v1.Reference"
                               "com.google.cloud.compute.v1.Region"
                               "com.google.cloud.compute.v1.ReportHostAsFaultyInstanceRequest"
                               "com.google.cloud.compute.v1.ResetInstanceRequest"
                               "com.google.cloud.compute.v1.ResizeDiskRequest"
                               "com.google.cloud.compute.v1.ResumeInstanceRequest"
                               "com.google.cloud.compute.v1.Scheduling"
                               "com.google.cloud.compute.v1.Screenshot"
                               "com.google.cloud.compute.v1.SendDiagnosticInterruptInstanceRequest"
                               "com.google.cloud.compute.v1.SendDiagnosticInterruptInstanceResponse"
                               "com.google.cloud.compute.v1.SerialPortOutput"
                               "com.google.cloud.compute.v1.SetCloudArmorTierProjectRequest"
                               "com.google.cloud.compute.v1.SetCommonInstanceMetadataProjectRequest"
                               "com.google.cloud.compute.v1.SetDefaultNetworkTierProjectRequest"
                               "com.google.cloud.compute.v1.SetDeletionProtectionInstanceRequest"
                               "com.google.cloud.compute.v1.SetDiskAutoDeleteInstanceRequest"
                               "com.google.cloud.compute.v1.SetIamPolicyDiskRequest"
                               "com.google.cloud.compute.v1.SetIamPolicyImageRequest"
                               "com.google.cloud.compute.v1.SetIamPolicyInstanceRequest"
                               "com.google.cloud.compute.v1.SetLabelsDiskRequest"
                               "com.google.cloud.compute.v1.SetLabelsImageRequest"
                               "com.google.cloud.compute.v1.SetLabelsInstanceRequest"
                               "com.google.cloud.compute.v1.SetMachineResourcesInstanceRequest"
                               "com.google.cloud.compute.v1.SetMachineTypeInstanceRequest"
                               "com.google.cloud.compute.v1.SetMetadataInstanceRequest"
                               "com.google.cloud.compute.v1.SetMinCpuPlatformInstanceRequest"
                               "com.google.cloud.compute.v1.SetNameInstanceRequest"
                               "com.google.cloud.compute.v1.SetSchedulingInstanceRequest"
                               "com.google.cloud.compute.v1.SetSecurityPolicyInstanceRequest"
                               "com.google.cloud.compute.v1.SetServiceAccountInstanceRequest"
                               "com.google.cloud.compute.v1.SetShieldedInstanceIntegrityPolicyInstanceRequest"
                               "com.google.cloud.compute.v1.SetTagsInstanceRequest"
                               "com.google.cloud.compute.v1.SetUsageExportBucketProjectRequest"
                               "com.google.cloud.compute.v1.ShieldedInstanceConfig"
                               "com.google.cloud.compute.v1.ShieldedInstanceIdentity"
                               "com.google.cloud.compute.v1.ShieldedInstanceIntegrityPolicy"
                               "com.google.cloud.compute.v1.SimulateMaintenanceEventInstanceRequest"
                               "com.google.cloud.compute.v1.Snapshot"
                               "com.google.cloud.compute.v1.StartAsyncReplicationDiskRequest"
                               "com.google.cloud.compute.v1.StartInstanceRequest"
                               "com.google.cloud.compute.v1.StartWithEncryptionKeyInstanceRequest"
                               "com.google.cloud.compute.v1.StopAsyncReplicationDiskRequest"
                               "com.google.cloud.compute.v1.StopGroupAsyncReplicationDiskRequest"
                               "com.google.cloud.compute.v1.StopInstanceRequest"
                               "com.google.cloud.compute.v1.SuspendInstanceRequest"
                               "com.google.cloud.compute.v1.Tags"
                               "com.google.cloud.compute.v1.TestIamPermissionsDiskRequest"
                               "com.google.cloud.compute.v1.TestIamPermissionsImageRequest"
                               "com.google.cloud.compute.v1.TestIamPermissionsInstanceRequest"
                               "com.google.cloud.compute.v1.TestPermissionsRequest"
                               "com.google.cloud.compute.v1.TestPermissionsResponse"
                               "com.google.cloud.compute.v1.UpdateAccessConfigInstanceRequest"
                               "com.google.cloud.compute.v1.UpdateDiskRequest"
                               "com.google.cloud.compute.v1.UpdateDisplayDeviceInstanceRequest"
                               "com.google.cloud.compute.v1.UpdateInstanceRequest"
                               "com.google.cloud.compute.v1.UpdateKmsKeyDiskRequest"
                               "com.google.cloud.compute.v1.UpdateNetworkInterfaceInstanceRequest"
                               "com.google.cloud.compute.v1.UpdateShieldedInstanceConfigInstanceRequest"
                               "com.google.cloud.compute.v1.UsageExportLocation"
                               "com.google.cloud.compute.v1.XpnResourceId"
                               "com.google.cloud.compute.v1.Zone"
                               "com.google.cloud.compute.v1.ZoneSetLabelsRequest"
                               "com.google.cloud.compute.v1.ZoneSetPolicyRequest"]
   :exempt-types              #{"com.google.cloud.compute.v1.Compute"
                                "com.google.cloud.compute.v1.InstancesClient.AggregatedListPagedResponse"
                                "com.google.cloud.compute.v1.InstancesClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.InstancesClient.ListReferrersPagedResponse"
                                "com.google.cloud.compute.v1.DisksClient.AggregatedListPagedResponse"
                                "com.google.cloud.compute.v1.DisksClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.ImagesClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.MachineTypesClient.AggregatedListPagedResponse"
                                "com.google.cloud.compute.v1.MachineTypesClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.ZonesClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.RegionsClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.ProjectsClient.GetXpnResourcesPagedResponse"
                                "com.google.cloud.compute.v1.ProjectsClient.ListXpnHostsPagedResponse"
                                "com.google.cloud.compute.v1.ZoneOperationsClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.RegionOperationsClient.ListPagedResponse"
                                "com.google.cloud.compute.v1.GlobalOperationsClient.AggregatedListPagedResponse"
                                "com.google.cloud.compute.v1.GlobalOperationsClient.ListPagedResponse"}
   :include                   ["/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/InstancesClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/InstancesSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ZoneOperationsClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ZoneOperationsSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/RegionOperationsClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/RegionOperationsSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/GlobalOperationsClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/GlobalOperationsSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/DisksClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/DisksSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ImagesClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ImagesSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/MachineTypesClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/MachineTypesSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ZonesClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ZonesSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/RegionsClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/RegionsSettings.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ProjectsClient.java"
                               "/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/ProjectsSettings.java"
                               "/proto-google-cloud-compute-v1/src/main/java/com/google/cloud/compute/v1"]
   :exclude                   ["/google-cloud-compute/src/main/java/com/google/cloud/compute/v1/stub"
                               "/proto-google-cloud-compute-v1/src/main/java/com/google/cloud/compute/v1/Compute.java"]
   :exclude-suffixes          ["OrBuilder.java"]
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
