;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.disks
  {:gcp.dev/facade-hash "19480f8a-789b-51a8-b6d9-038764bf56c5"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.disks.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.disks."
  ([] (discovery/discover 'gcp.compute.disks))
  ([action & args] (apply discovery/discover 'gcp.compute.disks action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.disks."
  []
  (manifest/build-info 'gcp.compute.disks))

#!----------------------------------------------------------------------------------------------------------------------
#! DISKS

(defn add-resource-policies-async
  "Invokes gcp.compute.disks/add-resource-policies-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/add-resource-policies-async <cmd>)
    (gcp.compute.disks/add-resource-policies-async <request>)
  2 args:
    (gcp.compute.disks/add-resource-policies-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/AddResourcePoliciesAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/AddResourcePoliciesAsync} (opt), :request :gcp.compute.v1/AddResourcePoliciesDiskRequest (req)}
  <request> :gcp.compute.v1/AddResourcePoliciesDiskRequest — A request message for Disks.AddResourcePolicies.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'add-resource-policies-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/AddResourcePoliciesAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/AddResourcePoliciesDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/AddResourcePoliciesAsync)
                (gcp.global/explain :gcp.compute.disks.core/AddResourcePoliciesAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/AddResourcePoliciesAsync}
  [& args]
  (g/execute! (core/->AddResourcePoliciesAsync (vec args))))

(defn aggregated-list
  "Invokes gcp.compute.disks/aggregated-list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.disks/aggregated-list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.disks/aggregated-list <cmd>)
    (gcp.compute.disks/aggregated-list <request>)
  2 args:
    (gcp.compute.disks/aggregated-list <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/AggregatedList — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/AggregatedList} (opt), :request :gcp.compute.v1/AggregatedListDisksRequest (req)}
  <request> :gcp.compute.v1/AggregatedListDisksRequest — A request message for Disks.AggregatedList.

Returns:
  [:map-of :string :gcp.compute.v1/DisksScopedList].

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'aggregated-list [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/AggregatedList {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/AggregatedListDisksRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/AggregatedList)
                (gcp.global/explain :gcp.compute.disks.core/AggregatedList <args>)"
  {:gcp/cmd :gcp.compute.disks.core/AggregatedList}
  [& args]
  (g/execute! (core/->AggregatedList (vec args))))

(defn bulk-insert-async
  "Invokes gcp.compute.disks/bulk-insert-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/bulk-insert-async <cmd>)
    (gcp.compute.disks/bulk-insert-async <request>)
  2 args:
    (gcp.compute.disks/bulk-insert-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/BulkInsertAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/BulkInsertAsync} (opt), :request :gcp.compute.v1/BulkInsertDiskRequest (req)}
  <request> :gcp.compute.v1/BulkInsertDiskRequest — A request message for Disks.BulkInsert.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'bulk-insert-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/BulkInsertAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/BulkInsertDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/BulkInsertAsync)
                (gcp.global/explain :gcp.compute.disks.core/BulkInsertAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/BulkInsertAsync}
  [& args]
  (g/execute! (core/->BulkInsertAsync (vec args))))

(defn bulk-set-labels-async
  "Invokes gcp.compute.disks/bulk-set-labels-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/bulk-set-labels-async <cmd>)
    (gcp.compute.disks/bulk-set-labels-async <request>)
  2 args:
    (gcp.compute.disks/bulk-set-labels-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/BulkSetLabelsAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/BulkSetLabelsAsync} (opt), :request :gcp.compute.v1/BulkSetLabelsDiskRequest (req)}
  <request> :gcp.compute.v1/BulkSetLabelsDiskRequest — A request message for Disks.BulkSetLabels.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'bulk-set-labels-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/BulkSetLabelsAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/BulkSetLabelsDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/BulkSetLabelsAsync)
                (gcp.global/explain :gcp.compute.disks.core/BulkSetLabelsAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/BulkSetLabelsAsync}
  [& args]
  (g/execute! (core/->BulkSetLabelsAsync (vec args))))

(defn create-snapshot-async
  "Invokes gcp.compute.disks/create-snapshot-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/create-snapshot-async <cmd>)
    (gcp.compute.disks/create-snapshot-async <request>)
  2 args:
    (gcp.compute.disks/create-snapshot-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/CreateSnapshotAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/CreateSnapshotAsync} (opt), :request :gcp.compute.v1/CreateSnapshotDiskRequest (req)}
  <request> :gcp.compute.v1/CreateSnapshotDiskRequest — A request message for Disks.CreateSnapshot.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'create-snapshot-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/CreateSnapshotAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/CreateSnapshotDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/CreateSnapshotAsync)
                (gcp.global/explain :gcp.compute.disks.core/CreateSnapshotAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/CreateSnapshotAsync}
  [& args]
  (g/execute! (core/->CreateSnapshotAsync (vec args))))

(defn delete-async
  "Invokes gcp.compute.disks/delete-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.disks/delete-async {:request {:disk \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.disks/delete-async <cmd>)
    (gcp.compute.disks/delete-async <request>)
  2 args:
    (gcp.compute.disks/delete-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/DeleteAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/DeleteAsync} (opt), :request :gcp.compute.v1/DeleteDiskRequest (req)}
  <request> :gcp.compute.v1/DeleteDiskRequest — A request message for Disks.Delete.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'delete-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/DeleteAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/DeleteDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/DeleteAsync)
                (gcp.global/explain :gcp.compute.disks.core/DeleteAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/DeleteAsync}
  [& args]
  (g/execute! (core/->DeleteAsync (vec args))))

(defn get
  "Invokes gcp.compute.disks/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.disks/get {:request {:disk \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.disks/get <cmd>)
    (gcp.compute.disks/get <request>)
  2 args:
    (gcp.compute.disks/get <client> <request>)
  3 args:
    (gcp.compute.disks/get <project> <zone> <disk>)
  4 args:
    (gcp.compute.disks/get <client> <project> <zone> <disk>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/Get — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/Get} (opt), :request :gcp.compute.v1/GetDiskRequest (req)}
  <disk>    :string
  <project> :string
  <request> :gcp.compute.v1/GetDiskRequest — A request message for Disks.Get.
  <zone>    :string

Returns:
  :gcp.compute.v1/Disk.

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'get [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/Get {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Disk {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/GetDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/Get)
                (gcp.global/explain :gcp.compute.disks.core/Get <args>)"
  {:gcp/cmd :gcp.compute.disks.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn get-iam-policy
  "Invokes gcp.compute.disks/get-iam-policy.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.disks/get-iam-policy {:request {:project \"example\", :resource \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.disks/get-iam-policy <cmd>)
    (gcp.compute.disks/get-iam-policy <request>)
  2 args:
    (gcp.compute.disks/get-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/GetIamPolicy — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/GetIamPolicy} (opt), :request :gcp.compute.v1/GetIamPolicyDiskRequest (req)}
  <request> :gcp.compute.v1/GetIamPolicyDiskRequest — A request message for Disks.GetIamPolicy.

Returns:
  :gcp.compute.v1/Policy.

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/GetIamPolicy {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/GetIamPolicyDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Policy {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/GetIamPolicy)
                (gcp.global/explain :gcp.compute.disks.core/GetIamPolicy <args>)"
  {:gcp/cmd :gcp.compute.disks.core/GetIamPolicy}
  [& args]
  (g/execute! (core/->GetIamPolicy (vec args))))

(defn insert-async
  "Invokes gcp.compute.disks/insert-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/insert-async <cmd>)
    (gcp.compute.disks/insert-async <request>)
  2 args:
    (gcp.compute.disks/insert-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/InsertAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/InsertAsync} (opt), :request :gcp.compute.v1/InsertDiskRequest (req)}
  <request> :gcp.compute.v1/InsertDiskRequest — A request message for Disks.Insert.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'insert-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/InsertAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/InsertDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/InsertAsync)
                (gcp.global/explain :gcp.compute.disks.core/InsertAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/InsertAsync}
  [& args]
  (g/execute! (core/->InsertAsync (vec args))))

(defn list
  "Invokes gcp.compute.disks/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.disks/list {:request {:project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.disks/list <cmd>)
    (gcp.compute.disks/list <request>)
  2 args:
    (gcp.compute.disks/list <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/List — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/List} (opt), :request :gcp.compute.v1/ListDisksRequest (req)}
  <request> :gcp.compute.v1/ListDisksRequest — A request message for Disks.List.

Returns:
  lazy-seq of :gcp.compute.v1/Disk.

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'list [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/List {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Disk {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/ListDisksRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/List)
                (gcp.global/explain :gcp.compute.disks.core/List <args>)"
  {:gcp/cmd :gcp.compute.disks.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))

(defn resize-async
  "Invokes gcp.compute.disks/resize-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/resize-async <cmd>)
    (gcp.compute.disks/resize-async <request>)
  2 args:
    (gcp.compute.disks/resize-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/ResizeAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/ResizeAsync} (opt), :request :gcp.compute.v1/ResizeDiskRequest (req)}
  <request> :gcp.compute.v1/ResizeDiskRequest — A request message for Disks.Resize.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'resize-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/ResizeAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/ResizeDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/ResizeAsync)
                (gcp.global/explain :gcp.compute.disks.core/ResizeAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/ResizeAsync}
  [& args]
  (g/execute! (core/->ResizeAsync (vec args))))

(defn set-iam-policy
  "Invokes gcp.compute.disks/set-iam-policy.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/set-iam-policy <cmd>)
    (gcp.compute.disks/set-iam-policy <request>)
  2 args:
    (gcp.compute.disks/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/SetIamPolicy — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/SetIamPolicy} (opt), :request :gcp.compute.v1/SetIamPolicyDiskRequest (req)}
  <request> :gcp.compute.v1/SetIamPolicyDiskRequest — A request message for Disks.SetIamPolicy.

Returns:
  :gcp.compute.v1/Policy.

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/SetIamPolicy {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Policy {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/SetIamPolicyDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/SetIamPolicy)
                (gcp.global/explain :gcp.compute.disks.core/SetIamPolicy <args>)"
  {:gcp/cmd :gcp.compute.disks.core/SetIamPolicy}
  [& args]
  (g/execute! (core/->SetIamPolicy (vec args))))

(defn set-labels-async
  "Invokes gcp.compute.disks/set-labels-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/set-labels-async <cmd>)
    (gcp.compute.disks/set-labels-async <request>)
  2 args:
    (gcp.compute.disks/set-labels-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/SetLabelsAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/SetLabelsAsync} (opt), :request :gcp.compute.v1/SetLabelsDiskRequest (req)}
  <request> :gcp.compute.v1/SetLabelsDiskRequest — A request message for Disks.SetLabels.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'set-labels-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/SetLabelsAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/SetLabelsDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/SetLabelsAsync)
                (gcp.global/explain :gcp.compute.disks.core/SetLabelsAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/SetLabelsAsync}
  [& args]
  (g/execute! (core/->SetLabelsAsync (vec args))))

(defn start-async-replication-async
  "Invokes gcp.compute.disks/start-async-replication-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/start-async-replication-async <cmd>)
    (gcp.compute.disks/start-async-replication-async <request>)
  2 args:
    (gcp.compute.disks/start-async-replication-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/StartAsyncReplicationAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/StartAsyncReplicationAsync} (opt), :request :gcp.compute.v1/StartAsyncReplicationDiskRequest (req)}
  <request> :gcp.compute.v1/StartAsyncReplicationDiskRequest — A request message for Disks.StartAsyncReplication.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'start-async-replication-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/StartAsyncReplicationAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/StartAsyncReplicationDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/StartAsyncReplicationAsync)
                (gcp.global/explain :gcp.compute.disks.core/StartAsyncReplicationAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/StartAsyncReplicationAsync}
  [& args]
  (g/execute! (core/->StartAsyncReplicationAsync (vec args))))

(defn stop-async-replication-async
  "Invokes gcp.compute.disks/stop-async-replication-async.

Semantics: Async · Destructive

Preferred:
  (gcp.compute.disks/stop-async-replication-async {:request {:disk \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.disks/stop-async-replication-async <cmd>)
    (gcp.compute.disks/stop-async-replication-async <request>)
  2 args:
    (gcp.compute.disks/stop-async-replication-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/StopAsyncReplicationAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/StopAsyncReplicationAsync} (opt), :request :gcp.compute.v1/StopAsyncReplicationDiskRequest (req)}
  <request> :gcp.compute.v1/StopAsyncReplicationDiskRequest — A request message for Disks.StopAsyncReplication.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'stop-async-replication-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/StopAsyncReplicationAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/StopAsyncReplicationDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/StopAsyncReplicationAsync)
                (gcp.global/explain :gcp.compute.disks.core/StopAsyncReplicationAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/StopAsyncReplicationAsync}
  [& args]
  (g/execute! (core/->StopAsyncReplicationAsync (vec args))))

(defn stop-group-async-replication-async
  "Invokes gcp.compute.disks/stop-group-async-replication-async.

Semantics: Async · Destructive

Arities:
  1 arg:
    (gcp.compute.disks/stop-group-async-replication-async <cmd>)
    (gcp.compute.disks/stop-group-async-replication-async <request>)
  2 args:
    (gcp.compute.disks/stop-group-async-replication-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/StopGroupAsyncReplicationAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/StopGroupAsyncReplicationAsync} (opt), :request :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest (req)}
  <request> :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest — A request message for Disks.StopGroupAsyncReplication.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'stop-group-async-replication-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/StopGroupAsyncReplicationAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/StopGroupAsyncReplicationAsync)
                (gcp.global/explain :gcp.compute.disks.core/StopGroupAsyncReplicationAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/StopGroupAsyncReplicationAsync}
  [& args]
  (g/execute! (core/->StopGroupAsyncReplicationAsync (vec args))))

(defn test-iam-permissions
  "Invokes gcp.compute.disks/test-iam-permissions.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/test-iam-permissions <cmd>)
    (gcp.compute.disks/test-iam-permissions <request>)
  2 args:
    (gcp.compute.disks/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/TestIamPermissions — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/TestIamPermissions} (opt), :request :gcp.compute.v1/TestIamPermissionsDiskRequest (req)}
  <request> :gcp.compute.v1/TestIamPermissionsDiskRequest — A request message for Disks.TestIamPermissions.

Returns:
  :gcp.compute.v1/TestPermissionsResponse.

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/TestIamPermissions {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/TestIamPermissionsDiskRequest {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/TestPermissionsResponse {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/TestIamPermissions)
                (gcp.global/explain :gcp.compute.disks.core/TestIamPermissions <args>)"
  {:gcp/cmd :gcp.compute.disks.core/TestIamPermissions}
  [& args]
  (g/execute! (core/->TestIamPermissions (vec args))))

(defn update-async
  "Invokes gcp.compute.disks/update-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/update-async <cmd>)
    (gcp.compute.disks/update-async <request>)
  2 args:
    (gcp.compute.disks/update-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/UpdateAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/UpdateAsync} (opt), :request :gcp.compute.v1/UpdateDiskRequest (req)}
  <request> :gcp.compute.v1/UpdateDiskRequest — A request message for Disks.Update.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'update-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/UpdateAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/UpdateDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/UpdateAsync)
                (gcp.global/explain :gcp.compute.disks.core/UpdateAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/UpdateAsync}
  [& args]
  (g/execute! (core/->UpdateAsync (vec args))))

(defn update-kms-key-async
  "Invokes gcp.compute.disks/update-kms-key-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.disks/update-kms-key-async <cmd>)
    (gcp.compute.disks/update-kms-key-async <request>)
  2 args:
    (gcp.compute.disks/update-kms-key-async <client> <request>)

Parameters:
  <client>  :gcp.compute.disks.core/client — A DisksClient instance, or nil for the default client.
  <cmd>     :gcp.compute.disks.core/UpdateKmsKeyAsync — {:client :gcp.compute.disks.core/client (opt), :op {:= :gcp.compute.disks.core/UpdateKmsKeyAsync} (opt), :request :gcp.compute.v1/UpdateKmsKeyDiskRequest (req)}
  <request> :gcp.compute.v1/UpdateKmsKeyDiskRequest — A request message for Disks.UpdateKmsKey.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.disks/discover :validate 'update-kms-key-async [...])
  Schemas:      (gcp.compute.disks/discover :schema :gcp.compute.disks.core/UpdateKmsKeyAsync {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.disks.core/client {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.disks/discover :schema :gcp.compute.v1/UpdateKmsKeyDiskRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.disks.core/UpdateKmsKeyAsync)
                (gcp.global/explain :gcp.compute.disks.core/UpdateKmsKeyAsync <args>)"
  {:gcp/cmd :gcp.compute.disks.core/UpdateKmsKeyAsync}
  [& args]
  (g/execute! (core/->UpdateKmsKeyAsync (vec args))))
