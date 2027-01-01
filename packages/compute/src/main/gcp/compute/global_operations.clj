;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.global-operations
  {:gcp.dev/facade-hash "0974f47d-18cf-5ffe-847b-9690b5b20a97"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.global-operations.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.global-operations."
  ([] (discovery/discover 'gcp.compute.global-operations))
  ([action & args] (apply discovery/discover 'gcp.compute.global-operations action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.global-operations."
  []
  (manifest/build-info 'gcp.compute.global-operations))

#!----------------------------------------------------------------------------------------------------------------------
#! GLOBAL-OPERATIONS

(defn aggregated-list
  "Invokes gcp.compute.global-operations/aggregated-list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.global-operations/aggregated-list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.global-operations/aggregated-list <cmd>)
    (gcp.compute.global-operations/aggregated-list <request>)
  2 args:
    (gcp.compute.global-operations/aggregated-list <client> <request>)

Parameters:
  <client>  :gcp.compute.global-operations.core/client — A GlobalOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.global-operations.core/AggregatedList — {:client :gcp.compute.global-operations.core/client (opt), :op {:= :gcp.compute.global-operations.core/AggregatedList} (opt), :request :gcp.compute.v1/AggregatedListGlobalOperationsRequest (req)}
  <request> :gcp.compute.v1/AggregatedListGlobalOperationsRequest — A request message for GlobalOperations.AggregatedList.

Returns:
  [:map-of :string :gcp.compute.v1/OperationsScopedList].

See Also:
  Validate:     (gcp.compute.global-operations/discover :validate 'aggregated-list [...])
  Schemas:      (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/AggregatedList {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/client {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.v1/AggregatedListGlobalOperationsRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.global-operations.core/AggregatedList)
                (gcp.global/explain :gcp.compute.global-operations.core/AggregatedList <args>)"
  {:gcp/cmd :gcp.compute.global-operations.core/AggregatedList}
  [& args]
  (g/execute! (core/->AggregatedList (vec args))))

(defn delete
  "Invokes gcp.compute.global-operations/delete.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.compute.global-operations/delete {:request {:operation \"example\", :project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.global-operations/delete <cmd>)
    (gcp.compute.global-operations/delete <request>)
  2 args:
    (gcp.compute.global-operations/delete <client> <request>)

Parameters:
  <client>  :gcp.compute.global-operations.core/client — A GlobalOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.global-operations.core/Delete — {:client :gcp.compute.global-operations.core/client (opt), :op {:= :gcp.compute.global-operations.core/Delete} (opt), :request :gcp.compute.v1/DeleteGlobalOperationRequest (req)}
  <request> :gcp.compute.v1/DeleteGlobalOperationRequest — A request message for GlobalOperations.Delete.

Returns:
  :gcp.compute.v1/DeleteGlobalOperationResponse.

See Also:
  Validate:     (gcp.compute.global-operations/discover :validate 'delete [...])
  Schemas:      (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/Delete {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/client {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.v1/DeleteGlobalOperationRequest {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.v1/DeleteGlobalOperationResponse {:depth 2})
                (gcp.global/get-schema :gcp.compute.global-operations.core/Delete)
                (gcp.global/explain :gcp.compute.global-operations.core/Delete <args>)"
  {:gcp/cmd :gcp.compute.global-operations.core/Delete}
  [& args]
  (g/execute! (core/->Delete (vec args))))

(defn get
  "Invokes gcp.compute.global-operations/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.global-operations/get {:request {:operation \"example\", :project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.global-operations/get <cmd>)
    (gcp.compute.global-operations/get <request>)
  2 args:
    (gcp.compute.global-operations/get <client> <request>)

Parameters:
  <client>  :gcp.compute.global-operations.core/client — A GlobalOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.global-operations.core/Get — {:client :gcp.compute.global-operations.core/client (opt), :op {:= :gcp.compute.global-operations.core/Get} (opt), :request :gcp.compute.v1/GetGlobalOperationRequest (req)}
  <request> :gcp.compute.v1/GetGlobalOperationRequest — A request message for GlobalOperations.Get.

Returns:
  :gcp.compute.v1/Operation.

See Also:
  Validate:     (gcp.compute.global-operations/discover :validate 'get [...])
  Schemas:      (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/Get {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/client {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.v1/GetGlobalOperationRequest {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.global-operations.core/Get)
                (gcp.global/explain :gcp.compute.global-operations.core/Get <args>)"
  {:gcp/cmd :gcp.compute.global-operations.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn list
  "Invokes gcp.compute.global-operations/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.global-operations/list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.global-operations/list <cmd>)
    (gcp.compute.global-operations/list <request>)
  2 args:
    (gcp.compute.global-operations/list <client> <request>)

Parameters:
  <client>  :gcp.compute.global-operations.core/client — A GlobalOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.global-operations.core/List — {:client :gcp.compute.global-operations.core/client (opt), :op {:= :gcp.compute.global-operations.core/List} (opt), :request :gcp.compute.v1/ListGlobalOperationsRequest (req)}
  <request> :gcp.compute.v1/ListGlobalOperationsRequest — A request message for GlobalOperations.List.

Returns:
  lazy-seq of :gcp.compute.v1/Operation.

See Also:
  Validate:     (gcp.compute.global-operations/discover :validate 'list [...])
  Schemas:      (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/List {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.global-operations.core/client {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.v1/ListGlobalOperationsRequest {:depth 2})
                (gcp.compute.global-operations/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.global-operations.core/List)
                (gcp.global/explain :gcp.compute.global-operations.core/List <args>)"
  {:gcp/cmd :gcp.compute.global-operations.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))
