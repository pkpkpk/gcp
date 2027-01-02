;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.instances
  {:gcp.dev/facade-hash "00c9a2b4-9ed7-5629-adbb-9a0c21befa04"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.instances.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.instances."
  ([] (discovery/discover 'gcp.compute.instances))
  ([action & args] (apply discovery/discover 'gcp.compute.instances action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.instances."
  []
  (manifest/build-info 'gcp.compute.instances))

#!----------------------------------------------------------------------------------------------------------------------
#! INSTANCES

(defn add-access-config-async
  "Invokes gcp.compute.instances/add-access-config-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/add-access-config-async <cmd>)
    (gcp.compute.instances/add-access-config-async <request>)
  2 args:
    (gcp.compute.instances/add-access-config-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/AddAccessConfigAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/AddAccessConfigAsync} (opt), :request :gcp.compute.v1/AddAccessConfigInstanceRequest (req)}
  <request> :gcp.compute.v1/AddAccessConfigInstanceRequest — A request message for Instances.AddAccessConfig.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'add-access-config-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/AddAccessConfigAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/AddAccessConfigInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/AddAccessConfigAsync)
                (gcp.global/explain :gcp.compute.instances.core/AddAccessConfigAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/AddAccessConfigAsync}
  [& args]
  (g/execute! (core/->AddAccessConfigAsync (vec args))))

(defn add-network-interface-async
  "Invokes gcp.compute.instances/add-network-interface-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/add-network-interface-async <cmd>)
    (gcp.compute.instances/add-network-interface-async <request>)
  2 args:
    (gcp.compute.instances/add-network-interface-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/AddNetworkInterfaceAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/AddNetworkInterfaceAsync} (opt), :request :gcp.compute.v1/AddNetworkInterfaceInstanceRequest (req)}
  <request> :gcp.compute.v1/AddNetworkInterfaceInstanceRequest — A request message for Instances.AddNetworkInterface.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'add-network-interface-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/AddNetworkInterfaceAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/AddNetworkInterfaceInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/AddNetworkInterfaceAsync)
                (gcp.global/explain :gcp.compute.instances.core/AddNetworkInterfaceAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/AddNetworkInterfaceAsync}
  [& args]
  (g/execute! (core/->AddNetworkInterfaceAsync (vec args))))

(defn add-resource-policies-async
  "Invokes gcp.compute.instances/add-resource-policies-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/add-resource-policies-async <cmd>)
    (gcp.compute.instances/add-resource-policies-async <request>)
  2 args:
    (gcp.compute.instances/add-resource-policies-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/AddResourcePoliciesAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/AddResourcePoliciesAsync} (opt), :request :gcp.compute.v1/AddResourcePoliciesInstanceRequest (req)}
  <request> :gcp.compute.v1/AddResourcePoliciesInstanceRequest — A request message for Instances.AddResourcePolicies.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'add-resource-policies-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/AddResourcePoliciesAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/AddResourcePoliciesInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/AddResourcePoliciesAsync)
                (gcp.global/explain :gcp.compute.instances.core/AddResourcePoliciesAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/AddResourcePoliciesAsync}
  [& args]
  (g/execute! (core/->AddResourcePoliciesAsync (vec args))))

(defn aggregated-list
  "Invokes gcp.compute.instances/aggregated-list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/aggregated-list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/aggregated-list <cmd>)
    (gcp.compute.instances/aggregated-list <request>)
    (gcp.compute.instances/aggregated-list <project>)
  2 args:
    (gcp.compute.instances/aggregated-list <client> <request>)
    (gcp.compute.instances/aggregated-list <client> <project>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/AggregatedList — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/AggregatedList} (opt), :request :gcp.compute.v1/AggregatedListInstancesRequest (req)}
  <project> :string
  <request> :gcp.compute.v1/AggregatedListInstancesRequest — A request message for Instances.AggregatedList.

Returns:
  [:map-of :string :gcp.compute.v1/InstancesScopedList].

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'aggregated-list [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/AggregatedList {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/AggregatedListInstancesRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/AggregatedList)
                (gcp.global/explain :gcp.compute.instances.core/AggregatedList <args>)"
  {:gcp/cmd :gcp.compute.instances.core/AggregatedList}
  [& args]
  (g/execute! (core/->AggregatedList (vec args))))

(defn attach-disk-async
  "Invokes gcp.compute.instances/attach-disk-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/attach-disk-async <cmd>)
    (gcp.compute.instances/attach-disk-async <request>)
  2 args:
    (gcp.compute.instances/attach-disk-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/AttachDiskAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/AttachDiskAsync} (opt), :request :gcp.compute.v1/AttachDiskInstanceRequest (req)}
  <request> :gcp.compute.v1/AttachDiskInstanceRequest — A request message for Instances.AttachDisk.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'attach-disk-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/AttachDiskAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/AttachDiskInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/AttachDiskAsync)
                (gcp.global/explain :gcp.compute.instances.core/AttachDiskAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/AttachDiskAsync}
  [& args]
  (g/execute! (core/->AttachDiskAsync (vec args))))

(defn bulk-insert-async
  "Invokes gcp.compute.instances/bulk-insert-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/bulk-insert-async <cmd>)
    (gcp.compute.instances/bulk-insert-async <request>)
  2 args:
    (gcp.compute.instances/bulk-insert-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/BulkInsertAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/BulkInsertAsync} (opt), :request :gcp.compute.v1/BulkInsertInstanceRequest (req)}
  <request> :gcp.compute.v1/BulkInsertInstanceRequest — A request message for Instances.BulkInsert.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'bulk-insert-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/BulkInsertAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/BulkInsertInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/BulkInsertAsync)
                (gcp.global/explain :gcp.compute.instances.core/BulkInsertAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/BulkInsertAsync}
  [& args]
  (g/execute! (core/->BulkInsertAsync (vec args))))

(defn delete-access-config-async
  "Invokes gcp.compute.instances/delete-access-config-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.instances/delete-access-config-async {:request {:accessConfig \"example\", :instance \"example\", :networkInterface \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/delete-access-config-async <cmd>)
    (gcp.compute.instances/delete-access-config-async <request>)
  2 args:
    (gcp.compute.instances/delete-access-config-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/DeleteAccessConfigAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/DeleteAccessConfigAsync} (opt), :request :gcp.compute.v1/DeleteAccessConfigInstanceRequest (req)}
  <request> :gcp.compute.v1/DeleteAccessConfigInstanceRequest — A request message for Instances.DeleteAccessConfig.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'delete-access-config-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/DeleteAccessConfigAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/DeleteAccessConfigInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/DeleteAccessConfigAsync)
                (gcp.global/explain :gcp.compute.instances.core/DeleteAccessConfigAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/DeleteAccessConfigAsync}
  [& args]
  (g/execute! (core/->DeleteAccessConfigAsync (vec args))))

(defn delete-async
  "Invokes gcp.compute.instances/delete-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.instances/delete-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/delete-async <cmd>)
    (gcp.compute.instances/delete-async <request>)
  2 args:
    (gcp.compute.instances/delete-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/DeleteAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/DeleteAsync} (opt), :request :gcp.compute.v1/DeleteInstanceRequest (req)}
  <request> :gcp.compute.v1/DeleteInstanceRequest — A request message for Instances.Delete.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'delete-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/DeleteAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/DeleteInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/DeleteAsync)
                (gcp.global/explain :gcp.compute.instances.core/DeleteAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/DeleteAsync}
  [& args]
  (g/execute! (core/->DeleteAsync (vec args))))

(defn delete-network-interface-async
  "Invokes gcp.compute.instances/delete-network-interface-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.instances/delete-network-interface-async {:request {:instance \"example\", :networkInterfaceName \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/delete-network-interface-async <cmd>)
    (gcp.compute.instances/delete-network-interface-async <request>)
  2 args:
    (gcp.compute.instances/delete-network-interface-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/DeleteNetworkInterfaceAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/DeleteNetworkInterfaceAsync} (opt), :request :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest (req)}
  <request> :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest — A request message for Instances.DeleteNetworkInterface.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'delete-network-interface-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/DeleteNetworkInterfaceAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/DeleteNetworkInterfaceAsync)
                (gcp.global/explain :gcp.compute.instances.core/DeleteNetworkInterfaceAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/DeleteNetworkInterfaceAsync}
  [& args]
  (g/execute! (core/->DeleteNetworkInterfaceAsync (vec args))))

(defn detach-disk-async
  "Invokes gcp.compute.instances/detach-disk-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.instances/detach-disk-async {:request {:deviceName \"example\", :instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/detach-disk-async <cmd>)
    (gcp.compute.instances/detach-disk-async <request>)
  2 args:
    (gcp.compute.instances/detach-disk-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/DetachDiskAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/DetachDiskAsync} (opt), :request :gcp.compute.v1/DetachDiskInstanceRequest (req)}
  <request> :gcp.compute.v1/DetachDiskInstanceRequest — A request message for Instances.DetachDisk.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'detach-disk-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/DetachDiskAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/DetachDiskInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/DetachDiskAsync)
                (gcp.global/explain :gcp.compute.instances.core/DetachDiskAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/DetachDiskAsync}
  [& args]
  (g/execute! (core/->DetachDiskAsync (vec args))))

(defn get
  "Invokes gcp.compute.instances/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/get {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/get <cmd>)
    (gcp.compute.instances/get <request>)
  2 args:
    (gcp.compute.instances/get <client> <request>)
  3 args:
    (gcp.compute.instances/get <project> <zone> <instance>)
  4 args:
    (gcp.compute.instances/get <client> <project> <zone> <instance>)

Parameters:
  <client>   :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>      :gcp.compute.instances.core/Get — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/Get} (opt), :request :gcp.compute.v1/GetInstanceRequest (req)}
  <instance> :string
  <project>  :string
  <request>  :gcp.compute.v1/GetInstanceRequest — A request message for Instances.Get.
  <zone>     :string

Returns:
  :gcp.compute.v1/Instance.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'get [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/Get {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GetInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Instance {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/Get)
                (gcp.global/explain :gcp.compute.instances.core/Get <args>)"
  {:gcp/cmd :gcp.compute.instances.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn get-effective-firewalls
  "Invokes gcp.compute.instances/get-effective-firewalls.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/get-effective-firewalls {:request {:instance \"example\", :networkInterface \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/get-effective-firewalls <cmd>)
    (gcp.compute.instances/get-effective-firewalls <request>)
  2 args:
    (gcp.compute.instances/get-effective-firewalls <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/GetEffectiveFirewalls — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/GetEffectiveFirewalls} (opt), :request :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest (req)}
  <request> :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest — A request message for Instances.GetEffectiveFirewalls.

Returns:
  :gcp.compute.v1/InstancesGetEffectiveFirewallsResponse.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'get-effective-firewalls [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/GetEffectiveFirewalls {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GetEffectiveFirewallsInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/InstancesGetEffectiveFirewallsResponse {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/GetEffectiveFirewalls)
                (gcp.global/explain :gcp.compute.instances.core/GetEffectiveFirewalls <args>)"
  {:gcp/cmd :gcp.compute.instances.core/GetEffectiveFirewalls}
  [& args]
  (g/execute! (core/->GetEffectiveFirewalls (vec args))))

(defn get-guest-attributes
  "Invokes gcp.compute.instances/get-guest-attributes.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/get-guest-attributes {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/get-guest-attributes <cmd>)
    (gcp.compute.instances/get-guest-attributes <request>)
  2 args:
    (gcp.compute.instances/get-guest-attributes <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/GetGuestAttributes — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/GetGuestAttributes} (opt), :request :gcp.compute.v1/GetGuestAttributesInstanceRequest (req)}
  <request> :gcp.compute.v1/GetGuestAttributesInstanceRequest — A request message for Instances.GetGuestAttributes.

Returns:
  :gcp.compute.v1/GuestAttributes.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'get-guest-attributes [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/GetGuestAttributes {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GetGuestAttributesInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GuestAttributes {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/GetGuestAttributes)
                (gcp.global/explain :gcp.compute.instances.core/GetGuestAttributes <args>)"
  {:gcp/cmd :gcp.compute.instances.core/GetGuestAttributes}
  [& args]
  (g/execute! (core/->GetGuestAttributes (vec args))))

(defn get-iam-policy
  "Invokes gcp.compute.instances/get-iam-policy.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/get-iam-policy {:request {:project \"example\", :resource \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/get-iam-policy <cmd>)
    (gcp.compute.instances/get-iam-policy <request>)
  2 args:
    (gcp.compute.instances/get-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/GetIamPolicy — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/GetIamPolicy} (opt), :request :gcp.compute.v1/GetIamPolicyInstanceRequest (req)}
  <request> :gcp.compute.v1/GetIamPolicyInstanceRequest — A request message for Instances.GetIamPolicy.

Returns:
  :gcp.compute.v1/Policy.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/GetIamPolicy {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GetIamPolicyInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Policy {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/GetIamPolicy)
                (gcp.global/explain :gcp.compute.instances.core/GetIamPolicy <args>)"
  {:gcp/cmd :gcp.compute.instances.core/GetIamPolicy}
  [& args]
  (g/execute! (core/->GetIamPolicy (vec args))))

(defn get-screenshot
  "Invokes gcp.compute.instances/get-screenshot.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/get-screenshot {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/get-screenshot <cmd>)
    (gcp.compute.instances/get-screenshot <request>)
  2 args:
    (gcp.compute.instances/get-screenshot <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/GetScreenshot — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/GetScreenshot} (opt), :request :gcp.compute.v1/GetScreenshotInstanceRequest (req)}
  <request> :gcp.compute.v1/GetScreenshotInstanceRequest — A request message for Instances.GetScreenshot.

Returns:
  :gcp.compute.v1/Screenshot.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'get-screenshot [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/GetScreenshot {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GetScreenshotInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Screenshot {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/GetScreenshot)
                (gcp.global/explain :gcp.compute.instances.core/GetScreenshot <args>)"
  {:gcp/cmd :gcp.compute.instances.core/GetScreenshot}
  [& args]
  (g/execute! (core/->GetScreenshot (vec args))))

(defn get-serial-port-output
  "Invokes gcp.compute.instances/get-serial-port-output.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/get-serial-port-output {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/get-serial-port-output <cmd>)
    (gcp.compute.instances/get-serial-port-output <request>)
  2 args:
    (gcp.compute.instances/get-serial-port-output <client> <request>)
  3 args:
    (gcp.compute.instances/get-serial-port-output <project> <zone> <instance>)
  4 args:
    (gcp.compute.instances/get-serial-port-output <client> <project> <zone> <instance>)

Parameters:
  <client>   :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>      :gcp.compute.instances.core/GetSerialPortOutput — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/GetSerialPortOutput} (opt), :request :gcp.compute.v1/GetSerialPortOutputInstanceRequest (req)}
  <instance> :string
  <project>  :string
  <request>  :gcp.compute.v1/GetSerialPortOutputInstanceRequest — A request message for Instances.GetSerialPortOutput.
  <zone>     :string

Returns:
  :gcp.compute.v1/SerialPortOutput.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'get-serial-port-output [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/GetSerialPortOutput {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GetSerialPortOutputInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SerialPortOutput {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/GetSerialPortOutput)
                (gcp.global/explain :gcp.compute.instances.core/GetSerialPortOutput <args>)"
  {:gcp/cmd :gcp.compute.instances.core/GetSerialPortOutput}
  [& args]
  (g/execute! (core/->GetSerialPortOutput (vec args))))

(defn get-shielded-instance-identity
  "Invokes gcp.compute.instances/get-shielded-instance-identity.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/get-shielded-instance-identity {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/get-shielded-instance-identity <cmd>)
    (gcp.compute.instances/get-shielded-instance-identity <request>)
  2 args:
    (gcp.compute.instances/get-shielded-instance-identity <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/GetShieldedInstanceIdentity — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/GetShieldedInstanceIdentity} (opt), :request :gcp.compute.v1/GetShieldedInstanceIdentityInstanceRequest (req)}
  <request> :gcp.compute.v1/GetShieldedInstanceIdentityInstanceRequest — A request message for Instances.GetShieldedInstanceIdentity.

Returns:
  :gcp.compute.v1/ShieldedInstanceIdentity.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'get-shielded-instance-identity [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/GetShieldedInstanceIdentity {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/GetShieldedInstanceIdentityInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/ShieldedInstanceIdentity {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/GetShieldedInstanceIdentity)
                (gcp.global/explain :gcp.compute.instances.core/GetShieldedInstanceIdentity <args>)"
  {:gcp/cmd :gcp.compute.instances.core/GetShieldedInstanceIdentity}
  [& args]
  (g/execute! (core/->GetShieldedInstanceIdentity (vec args))))

(defn insert-async
  "Invokes gcp.compute.instances/insert-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/insert-async <cmd>)
    (gcp.compute.instances/insert-async <request>)
  2 args:
    (gcp.compute.instances/insert-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/InsertAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/InsertAsync} (opt), :request :gcp.compute.v1/InsertInstanceRequest (req)}
  <request> :gcp.compute.v1/InsertInstanceRequest — A request message for Instances.Insert.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'insert-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/InsertAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/InsertInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/InsertAsync)
                (gcp.global/explain :gcp.compute.instances.core/InsertAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/InsertAsync}
  [& args]
  (g/execute! (core/->InsertAsync (vec args))))

(defn list
  "Invokes gcp.compute.instances/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/list {:request {:project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/list <cmd>)
    (gcp.compute.instances/list <request>)
  2 args:
    (gcp.compute.instances/list <client> <request>)
    (gcp.compute.instances/list <project> <zone>)
  3 args:
    (gcp.compute.instances/list <client> <project> <zone>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/List — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/List} (opt), :request :gcp.compute.v1/ListInstancesRequest (req)}
  <project> :string
  <request> :gcp.compute.v1/ListInstancesRequest — A request message for Instances.List.
  <zone>    :string

Returns:
  lazy-seq of :gcp.compute.v1/Instance.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'list [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/List {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Instance {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/ListInstancesRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/List)
                (gcp.global/explain :gcp.compute.instances.core/List <args>)"
  {:gcp/cmd :gcp.compute.instances.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))

(defn list-referrers
  "Invokes gcp.compute.instances/list-referrers.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.instances/list-referrers {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/list-referrers <cmd>)
    (gcp.compute.instances/list-referrers <request>)
  2 args:
    (gcp.compute.instances/list-referrers <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/ListReferrers — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/ListReferrers} (opt), :request :gcp.compute.v1/ListReferrersInstancesRequest (req)}
  <request> :gcp.compute.v1/ListReferrersInstancesRequest — A request message for Instances.ListReferrers.

Returns:
  lazy-seq of :gcp.compute.v1/Reference.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'list-referrers [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/ListReferrers {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/ListReferrersInstancesRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Reference {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/ListReferrers)
                (gcp.global/explain :gcp.compute.instances.core/ListReferrers <args>)"
  {:gcp/cmd :gcp.compute.instances.core/ListReferrers}
  [& args]
  (g/execute! (core/->ListReferrers (vec args))))

(defn perform-maintenance-async
  "Invokes gcp.compute.instances/perform-maintenance-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.instances/perform-maintenance-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/perform-maintenance-async <cmd>)
    (gcp.compute.instances/perform-maintenance-async <request>)
  2 args:
    (gcp.compute.instances/perform-maintenance-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/PerformMaintenanceAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/PerformMaintenanceAsync} (opt), :request :gcp.compute.v1/PerformMaintenanceInstanceRequest (req)}
  <request> :gcp.compute.v1/PerformMaintenanceInstanceRequest — A request message for Instances.PerformMaintenance.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'perform-maintenance-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/PerformMaintenanceAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/PerformMaintenanceInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/PerformMaintenanceAsync)
                (gcp.global/explain :gcp.compute.instances.core/PerformMaintenanceAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/PerformMaintenanceAsync}
  [& args]
  (g/execute! (core/->PerformMaintenanceAsync (vec args))))

(defn report-host-as-faulty-async
  "Invokes gcp.compute.instances/report-host-as-faulty-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/report-host-as-faulty-async <cmd>)
    (gcp.compute.instances/report-host-as-faulty-async <request>)
  2 args:
    (gcp.compute.instances/report-host-as-faulty-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/ReportHostAsFaultyAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/ReportHostAsFaultyAsync} (opt), :request :gcp.compute.v1/ReportHostAsFaultyInstanceRequest (req)}
  <request> :gcp.compute.v1/ReportHostAsFaultyInstanceRequest — A request message for Instances.ReportHostAsFaulty.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'report-host-as-faulty-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/ReportHostAsFaultyAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/ReportHostAsFaultyInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/ReportHostAsFaultyAsync)
                (gcp.global/explain :gcp.compute.instances.core/ReportHostAsFaultyAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/ReportHostAsFaultyAsync}
  [& args]
  (g/execute! (core/->ReportHostAsFaultyAsync (vec args))))

(defn reset-async
  "Invokes gcp.compute.instances/reset-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.instances/reset-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/reset-async <cmd>)
    (gcp.compute.instances/reset-async <request>)
  2 args:
    (gcp.compute.instances/reset-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/ResetAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/ResetAsync} (opt), :request :gcp.compute.v1/ResetInstanceRequest (req)}
  <request> :gcp.compute.v1/ResetInstanceRequest — A request message for Instances.Reset.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'reset-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/ResetAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/ResetInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/ResetAsync)
                (gcp.global/explain :gcp.compute.instances.core/ResetAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/ResetAsync}
  [& args]
  (g/execute! (core/->ResetAsync (vec args))))

(defn resume-async
  "Invokes gcp.compute.instances/resume-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.instances/resume-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/resume-async <cmd>)
    (gcp.compute.instances/resume-async <request>)
  2 args:
    (gcp.compute.instances/resume-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/ResumeAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/ResumeAsync} (opt), :request :gcp.compute.v1/ResumeInstanceRequest (req)}
  <request> :gcp.compute.v1/ResumeInstanceRequest — A request message for Instances.Resume.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'resume-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/ResumeAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/ResumeInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/ResumeAsync)
                (gcp.global/explain :gcp.compute.instances.core/ResumeAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/ResumeAsync}
  [& args]
  (g/execute! (core/->ResumeAsync (vec args))))

(defn send-diagnostic-interrupt
  "Invokes gcp.compute.instances/send-diagnostic-interrupt.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.compute.instances/send-diagnostic-interrupt {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/send-diagnostic-interrupt <cmd>)
    (gcp.compute.instances/send-diagnostic-interrupt <request>)
  2 args:
    (gcp.compute.instances/send-diagnostic-interrupt <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SendDiagnosticInterrupt — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SendDiagnosticInterrupt} (opt), :request :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest (req)}
  <request> :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest — A request message for Instances.SendDiagnosticInterrupt.

Returns:
  :gcp.compute.v1/SendDiagnosticInterruptInstanceResponse.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'send-diagnostic-interrupt [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SendDiagnosticInterrupt {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SendDiagnosticInterruptInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SendDiagnosticInterruptInstanceResponse {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SendDiagnosticInterrupt)
                (gcp.global/explain :gcp.compute.instances.core/SendDiagnosticInterrupt <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SendDiagnosticInterrupt}
  [& args]
  (g/execute! (core/->SendDiagnosticInterrupt (vec args))))

(defn set-deletion-protection-async
  "Invokes gcp.compute.instances/set-deletion-protection-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.instances/set-deletion-protection-async {:request {:project \"example\", :resource \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/set-deletion-protection-async <cmd>)
    (gcp.compute.instances/set-deletion-protection-async <request>)
  2 args:
    (gcp.compute.instances/set-deletion-protection-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetDeletionProtectionAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetDeletionProtectionAsync} (opt), :request :gcp.compute.v1/SetDeletionProtectionInstanceRequest (req)}
  <request> :gcp.compute.v1/SetDeletionProtectionInstanceRequest — A request message for Instances.SetDeletionProtection.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-deletion-protection-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetDeletionProtectionAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetDeletionProtectionInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetDeletionProtectionAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetDeletionProtectionAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetDeletionProtectionAsync}
  [& args]
  (g/execute! (core/->SetDeletionProtectionAsync (vec args))))

(defn set-disk-auto-delete-async
  "Invokes gcp.compute.instances/set-disk-auto-delete-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.instances/set-disk-auto-delete-async {:request {:autoDelete false, :deviceName \"example\", :instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/set-disk-auto-delete-async <cmd>)
    (gcp.compute.instances/set-disk-auto-delete-async <request>)
  2 args:
    (gcp.compute.instances/set-disk-auto-delete-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetDiskAutoDeleteAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetDiskAutoDeleteAsync} (opt), :request :gcp.compute.v1/SetDiskAutoDeleteInstanceRequest (req)}
  <request> :gcp.compute.v1/SetDiskAutoDeleteInstanceRequest — A request message for Instances.SetDiskAutoDelete.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-disk-auto-delete-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetDiskAutoDeleteAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetDiskAutoDeleteInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetDiskAutoDeleteAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetDiskAutoDeleteAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetDiskAutoDeleteAsync}
  [& args]
  (g/execute! (core/->SetDiskAutoDeleteAsync (vec args))))

(defn set-iam-policy
  "Invokes gcp.compute.instances/set-iam-policy.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-iam-policy <cmd>)
    (gcp.compute.instances/set-iam-policy <request>)
  2 args:
    (gcp.compute.instances/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetIamPolicy — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetIamPolicy} (opt), :request :gcp.compute.v1/SetIamPolicyInstanceRequest (req)}
  <request> :gcp.compute.v1/SetIamPolicyInstanceRequest — A request message for Instances.SetIamPolicy.

Returns:
  :gcp.compute.v1/Policy.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetIamPolicy {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Policy {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetIamPolicyInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetIamPolicy)
                (gcp.global/explain :gcp.compute.instances.core/SetIamPolicy <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetIamPolicy}
  [& args]
  (g/execute! (core/->SetIamPolicy (vec args))))

(defn set-labels-async
  "Invokes gcp.compute.instances/set-labels-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-labels-async <cmd>)
    (gcp.compute.instances/set-labels-async <request>)
  2 args:
    (gcp.compute.instances/set-labels-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetLabelsAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetLabelsAsync} (opt), :request :gcp.compute.v1/SetLabelsInstanceRequest (req)}
  <request> :gcp.compute.v1/SetLabelsInstanceRequest — A request message for Instances.SetLabels.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-labels-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetLabelsAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetLabelsInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetLabelsAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetLabelsAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetLabelsAsync}
  [& args]
  (g/execute! (core/->SetLabelsAsync (vec args))))

(defn set-machine-resources-async
  "Invokes gcp.compute.instances/set-machine-resources-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-machine-resources-async <cmd>)
    (gcp.compute.instances/set-machine-resources-async <request>)
  2 args:
    (gcp.compute.instances/set-machine-resources-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetMachineResourcesAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetMachineResourcesAsync} (opt), :request :gcp.compute.v1/SetMachineResourcesInstanceRequest (req)}
  <request> :gcp.compute.v1/SetMachineResourcesInstanceRequest — A request message for Instances.SetMachineResources.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-machine-resources-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetMachineResourcesAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetMachineResourcesInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetMachineResourcesAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetMachineResourcesAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetMachineResourcesAsync}
  [& args]
  (g/execute! (core/->SetMachineResourcesAsync (vec args))))

(defn set-machine-type-async
  "Invokes gcp.compute.instances/set-machine-type-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-machine-type-async <cmd>)
    (gcp.compute.instances/set-machine-type-async <request>)
  2 args:
    (gcp.compute.instances/set-machine-type-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetMachineTypeAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetMachineTypeAsync} (opt), :request :gcp.compute.v1/SetMachineTypeInstanceRequest (req)}
  <request> :gcp.compute.v1/SetMachineTypeInstanceRequest — A request message for Instances.SetMachineType.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-machine-type-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetMachineTypeAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetMachineTypeInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetMachineTypeAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetMachineTypeAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetMachineTypeAsync}
  [& args]
  (g/execute! (core/->SetMachineTypeAsync (vec args))))

(defn set-metadata-async
  "Invokes gcp.compute.instances/set-metadata-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-metadata-async <cmd>)
    (gcp.compute.instances/set-metadata-async <request>)
  2 args:
    (gcp.compute.instances/set-metadata-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetMetadataAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetMetadataAsync} (opt), :request :gcp.compute.v1/SetMetadataInstanceRequest (req)}
  <request> :gcp.compute.v1/SetMetadataInstanceRequest — A request message for Instances.SetMetadata.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-metadata-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetMetadataAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetMetadataInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetMetadataAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetMetadataAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetMetadataAsync}
  [& args]
  (g/execute! (core/->SetMetadataAsync (vec args))))

(defn set-min-cpu-platform-async
  "Invokes gcp.compute.instances/set-min-cpu-platform-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-min-cpu-platform-async <cmd>)
    (gcp.compute.instances/set-min-cpu-platform-async <request>)
  2 args:
    (gcp.compute.instances/set-min-cpu-platform-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetMinCpuPlatformAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetMinCpuPlatformAsync} (opt), :request :gcp.compute.v1/SetMinCpuPlatformInstanceRequest (req)}
  <request> :gcp.compute.v1/SetMinCpuPlatformInstanceRequest — A request message for Instances.SetMinCpuPlatform.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-min-cpu-platform-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetMinCpuPlatformAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetMinCpuPlatformInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetMinCpuPlatformAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetMinCpuPlatformAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetMinCpuPlatformAsync}
  [& args]
  (g/execute! (core/->SetMinCpuPlatformAsync (vec args))))

(defn set-name-async
  "Invokes gcp.compute.instances/set-name-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-name-async <cmd>)
    (gcp.compute.instances/set-name-async <request>)
  2 args:
    (gcp.compute.instances/set-name-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetNameAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetNameAsync} (opt), :request :gcp.compute.v1/SetNameInstanceRequest (req)}
  <request> :gcp.compute.v1/SetNameInstanceRequest — A request message for Instances.SetName.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-name-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetNameAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetNameInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetNameAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetNameAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetNameAsync}
  [& args]
  (g/execute! (core/->SetNameAsync (vec args))))

(defn set-scheduling-async
  "Invokes gcp.compute.instances/set-scheduling-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-scheduling-async <cmd>)
    (gcp.compute.instances/set-scheduling-async <request>)
  2 args:
    (gcp.compute.instances/set-scheduling-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetSchedulingAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetSchedulingAsync} (opt), :request :gcp.compute.v1/SetSchedulingInstanceRequest (req)}
  <request> :gcp.compute.v1/SetSchedulingInstanceRequest — A request message for Instances.SetScheduling.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-scheduling-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetSchedulingAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetSchedulingInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetSchedulingAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetSchedulingAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetSchedulingAsync}
  [& args]
  (g/execute! (core/->SetSchedulingAsync (vec args))))

(defn set-security-policy-async
  "Invokes gcp.compute.instances/set-security-policy-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-security-policy-async <cmd>)
    (gcp.compute.instances/set-security-policy-async <request>)
  2 args:
    (gcp.compute.instances/set-security-policy-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetSecurityPolicyAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetSecurityPolicyAsync} (opt), :request :gcp.compute.v1/SetSecurityPolicyInstanceRequest (req)}
  <request> :gcp.compute.v1/SetSecurityPolicyInstanceRequest — A request message for Instances.SetSecurityPolicy.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-security-policy-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetSecurityPolicyAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetSecurityPolicyInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetSecurityPolicyAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetSecurityPolicyAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetSecurityPolicyAsync}
  [& args]
  (g/execute! (core/->SetSecurityPolicyAsync (vec args))))

(defn set-service-account-async
  "Invokes gcp.compute.instances/set-service-account-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-service-account-async <cmd>)
    (gcp.compute.instances/set-service-account-async <request>)
  2 args:
    (gcp.compute.instances/set-service-account-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetServiceAccountAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetServiceAccountAsync} (opt), :request :gcp.compute.v1/SetServiceAccountInstanceRequest (req)}
  <request> :gcp.compute.v1/SetServiceAccountInstanceRequest — A request message for Instances.SetServiceAccount.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-service-account-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetServiceAccountAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetServiceAccountInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetServiceAccountAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetServiceAccountAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetServiceAccountAsync}
  [& args]
  (g/execute! (core/->SetServiceAccountAsync (vec args))))

(defn set-shielded-instance-integrity-policy-async
  "Invokes gcp.compute.instances/set-shielded-instance-integrity-policy-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-shielded-instance-integrity-policy-async <cmd>)
    (gcp.compute.instances/set-shielded-instance-integrity-policy-async <request>)
  2 args:
    (gcp.compute.instances/set-shielded-instance-integrity-policy-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync} (opt), :request :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest (req)}
  <request> :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest — A request message for Instances.SetShieldedInstanceIntegrityPolicy.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-shielded-instance-integrity-policy-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetShieldedInstanceIntegrityPolicyInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetShieldedInstanceIntegrityPolicyAsync}
  [& args]
  (g/execute! (core/->SetShieldedInstanceIntegrityPolicyAsync (vec args))))

(defn set-tags-async
  "Invokes gcp.compute.instances/set-tags-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/set-tags-async <cmd>)
    (gcp.compute.instances/set-tags-async <request>)
  2 args:
    (gcp.compute.instances/set-tags-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SetTagsAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SetTagsAsync} (opt), :request :gcp.compute.v1/SetTagsInstanceRequest (req)}
  <request> :gcp.compute.v1/SetTagsInstanceRequest — A request message for Instances.SetTags.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'set-tags-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SetTagsAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SetTagsInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SetTagsAsync)
                (gcp.global/explain :gcp.compute.instances.core/SetTagsAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SetTagsAsync}
  [& args]
  (g/execute! (core/->SetTagsAsync (vec args))))

(defn simulate-maintenance-event-async
  "Invokes gcp.compute.instances/simulate-maintenance-event-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.instances/simulate-maintenance-event-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/simulate-maintenance-event-async <cmd>)
    (gcp.compute.instances/simulate-maintenance-event-async <request>)
  2 args:
    (gcp.compute.instances/simulate-maintenance-event-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SimulateMaintenanceEventAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SimulateMaintenanceEventAsync} (opt), :request :gcp.compute.v1/SimulateMaintenanceEventInstanceRequest (req)}
  <request> :gcp.compute.v1/SimulateMaintenanceEventInstanceRequest — A request message for Instances.SimulateMaintenanceEvent.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'simulate-maintenance-event-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SimulateMaintenanceEventAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SimulateMaintenanceEventInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SimulateMaintenanceEventAsync)
                (gcp.global/explain :gcp.compute.instances.core/SimulateMaintenanceEventAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SimulateMaintenanceEventAsync}
  [& args]
  (g/execute! (core/->SimulateMaintenanceEventAsync (vec args))))

(defn start-async
  "Invokes gcp.compute.instances/start-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.instances/start-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/start-async <cmd>)
    (gcp.compute.instances/start-async <request>)
  2 args:
    (gcp.compute.instances/start-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/StartAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/StartAsync} (opt), :request :gcp.compute.v1/StartInstanceRequest (req)}
  <request> :gcp.compute.v1/StartInstanceRequest — A request message for Instances.Start.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'start-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/StartAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/StartInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/StartAsync)
                (gcp.global/explain :gcp.compute.instances.core/StartAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/StartAsync}
  [& args]
  (g/execute! (core/->StartAsync (vec args))))

(defn start-with-encryption-key-async
  "Invokes gcp.compute.instances/start-with-encryption-key-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/start-with-encryption-key-async <cmd>)
    (gcp.compute.instances/start-with-encryption-key-async <request>)
  2 args:
    (gcp.compute.instances/start-with-encryption-key-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/StartWithEncryptionKeyAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/StartWithEncryptionKeyAsync} (opt), :request :gcp.compute.v1/StartWithEncryptionKeyInstanceRequest (req)}
  <request> :gcp.compute.v1/StartWithEncryptionKeyInstanceRequest — A request message for Instances.StartWithEncryptionKey.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'start-with-encryption-key-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/StartWithEncryptionKeyAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/StartWithEncryptionKeyInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/StartWithEncryptionKeyAsync)
                (gcp.global/explain :gcp.compute.instances.core/StartWithEncryptionKeyAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/StartWithEncryptionKeyAsync}
  [& args]
  (g/execute! (core/->StartWithEncryptionKeyAsync (vec args))))

(defn stop-async
  "Invokes gcp.compute.instances/stop-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.instances/stop-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/stop-async <cmd>)
    (gcp.compute.instances/stop-async <request>)
  2 args:
    (gcp.compute.instances/stop-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/StopAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/StopAsync} (opt), :request :gcp.compute.v1/StopInstanceRequest (req)}
  <request> :gcp.compute.v1/StopInstanceRequest — A request message for Instances.Stop.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'stop-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/StopAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/StopInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/StopAsync)
                (gcp.global/explain :gcp.compute.instances.core/StopAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/StopAsync}
  [& args]
  (g/execute! (core/->StopAsync (vec args))))

(defn suspend-async
  "Invokes gcp.compute.instances/suspend-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.instances/suspend-async {:request {:instance \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.instances/suspend-async <cmd>)
    (gcp.compute.instances/suspend-async <request>)
  2 args:
    (gcp.compute.instances/suspend-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/SuspendAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/SuspendAsync} (opt), :request :gcp.compute.v1/SuspendInstanceRequest (req)}
  <request> :gcp.compute.v1/SuspendInstanceRequest — A request message for Instances.Suspend.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'suspend-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/SuspendAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/SuspendInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/SuspendAsync)
                (gcp.global/explain :gcp.compute.instances.core/SuspendAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/SuspendAsync}
  [& args]
  (g/execute! (core/->SuspendAsync (vec args))))

(defn test-iam-permissions
  "Invokes gcp.compute.instances/test-iam-permissions.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/test-iam-permissions <cmd>)
    (gcp.compute.instances/test-iam-permissions <request>)
  2 args:
    (gcp.compute.instances/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/TestIamPermissions — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/TestIamPermissions} (opt), :request :gcp.compute.v1/TestIamPermissionsInstanceRequest (req)}
  <request> :gcp.compute.v1/TestIamPermissionsInstanceRequest — A request message for Instances.TestIamPermissions.

Returns:
  :gcp.compute.v1/TestPermissionsResponse.

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/TestIamPermissions {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/TestIamPermissionsInstanceRequest {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/TestPermissionsResponse {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/TestIamPermissions)
                (gcp.global/explain :gcp.compute.instances.core/TestIamPermissions <args>)"
  {:gcp/cmd :gcp.compute.instances.core/TestIamPermissions}
  [& args]
  (g/execute! (core/->TestIamPermissions (vec args))))

(defn update-access-config-async
  "Invokes gcp.compute.instances/update-access-config-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/update-access-config-async <cmd>)
    (gcp.compute.instances/update-access-config-async <request>)
  2 args:
    (gcp.compute.instances/update-access-config-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/UpdateAccessConfigAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/UpdateAccessConfigAsync} (opt), :request :gcp.compute.v1/UpdateAccessConfigInstanceRequest (req)}
  <request> :gcp.compute.v1/UpdateAccessConfigInstanceRequest — A request message for Instances.UpdateAccessConfig.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'update-access-config-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/UpdateAccessConfigAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/UpdateAccessConfigInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/UpdateAccessConfigAsync)
                (gcp.global/explain :gcp.compute.instances.core/UpdateAccessConfigAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/UpdateAccessConfigAsync}
  [& args]
  (g/execute! (core/->UpdateAccessConfigAsync (vec args))))

(defn update-async
  "Invokes gcp.compute.instances/update-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/update-async <cmd>)
    (gcp.compute.instances/update-async <request>)
  2 args:
    (gcp.compute.instances/update-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/UpdateAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/UpdateAsync} (opt), :request :gcp.compute.v1/UpdateInstanceRequest (req)}
  <request> :gcp.compute.v1/UpdateInstanceRequest — A request message for Instances.Update.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'update-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/UpdateAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/UpdateInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/UpdateAsync)
                (gcp.global/explain :gcp.compute.instances.core/UpdateAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/UpdateAsync}
  [& args]
  (g/execute! (core/->UpdateAsync (vec args))))

(defn update-display-device-async
  "Invokes gcp.compute.instances/update-display-device-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/update-display-device-async <cmd>)
    (gcp.compute.instances/update-display-device-async <request>)
  2 args:
    (gcp.compute.instances/update-display-device-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/UpdateDisplayDeviceAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/UpdateDisplayDeviceAsync} (opt), :request :gcp.compute.v1/UpdateDisplayDeviceInstanceRequest (req)}
  <request> :gcp.compute.v1/UpdateDisplayDeviceInstanceRequest — A request message for Instances.UpdateDisplayDevice.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'update-display-device-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/UpdateDisplayDeviceAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/UpdateDisplayDeviceInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/UpdateDisplayDeviceAsync)
                (gcp.global/explain :gcp.compute.instances.core/UpdateDisplayDeviceAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/UpdateDisplayDeviceAsync}
  [& args]
  (g/execute! (core/->UpdateDisplayDeviceAsync (vec args))))

(defn update-network-interface-async
  "Invokes gcp.compute.instances/update-network-interface-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/update-network-interface-async <cmd>)
    (gcp.compute.instances/update-network-interface-async <request>)
  2 args:
    (gcp.compute.instances/update-network-interface-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/UpdateNetworkInterfaceAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/UpdateNetworkInterfaceAsync} (opt), :request :gcp.compute.v1/UpdateNetworkInterfaceInstanceRequest (req)}
  <request> :gcp.compute.v1/UpdateNetworkInterfaceInstanceRequest — A request message for Instances.UpdateNetworkInterface.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'update-network-interface-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/UpdateNetworkInterfaceAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/UpdateNetworkInterfaceInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/UpdateNetworkInterfaceAsync)
                (gcp.global/explain :gcp.compute.instances.core/UpdateNetworkInterfaceAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/UpdateNetworkInterfaceAsync}
  [& args]
  (g/execute! (core/->UpdateNetworkInterfaceAsync (vec args))))

(defn update-shielded-instance-config-async
  "Invokes gcp.compute.instances/update-shielded-instance-config-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.instances/update-shielded-instance-config-async <cmd>)
    (gcp.compute.instances/update-shielded-instance-config-async <request>)
  2 args:
    (gcp.compute.instances/update-shielded-instance-config-async <client> <request>)

Parameters:
  <client>  :gcp.compute.instances.core/client — A InstancesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync — {:client :gcp.compute.instances.core/client (opt), :op {:= :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync} (opt), :request :gcp.compute.v1/UpdateShieldedInstanceConfigInstanceRequest (req)}
  <request> :gcp.compute.v1/UpdateShieldedInstanceConfigInstanceRequest — A request message for Instances.UpdateShieldedInstanceConfig.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.instances/discover :validate 'update-shielded-instance-config-async [...])
  Schemas:      (gcp.compute.instances/discover :schema :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.instances.core/client {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.instances/discover :schema :gcp.compute.v1/UpdateShieldedInstanceConfigInstanceRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync)
                (gcp.global/explain :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync <args>)"
  {:gcp/cmd :gcp.compute.instances.core/UpdateShieldedInstanceConfigAsync}
  [& args]
  (g/execute! (core/->UpdateShieldedInstanceConfigAsync (vec args))))
