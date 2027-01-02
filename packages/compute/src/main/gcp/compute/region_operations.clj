;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.region-operations
  {:gcp.dev/facade-hash "215fe01e-1e07-5882-b3c5-2d0044de0e46"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.region-operations.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.region-operations."
  ([] (discovery/discover 'gcp.compute.region-operations))
  ([action & args] (apply discovery/discover 'gcp.compute.region-operations action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.region-operations."
  []
  (manifest/build-info 'gcp.compute.region-operations))

#!----------------------------------------------------------------------------------------------------------------------
#! REGION-OPERATIONS

(defn delete
  "Invokes gcp.compute.region-operations/delete.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.compute.region-operations/delete {:request {:operation \"example\", :project \"example\", :region \"example\"}})

Arities:
  1 arg:
    (gcp.compute.region-operations/delete <cmd>)
    (gcp.compute.region-operations/delete <request>)
  2 args:
    (gcp.compute.region-operations/delete <client> <request>)

Parameters:
  <client>  :gcp.compute.region-operations.core/client — A RegionOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.region-operations.core/Delete — {:client :gcp.compute.region-operations.core/client (opt), :op {:= :gcp.compute.region-operations.core/Delete} (opt), :request :gcp.compute.v1/DeleteRegionOperationRequest (req)}
  <request> :gcp.compute.v1/DeleteRegionOperationRequest — A request message for RegionOperations.Delete.

Returns:
  :gcp.compute.v1/DeleteRegionOperationResponse.

See Also:
  Validate:     (gcp.compute.region-operations/discover :validate 'delete [...])
  Schemas:      (gcp.compute.region-operations/discover :schema :gcp.compute.region-operations.core/Delete {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.region-operations.core/client {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.v1/DeleteRegionOperationRequest {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.v1/DeleteRegionOperationResponse {:depth 2})
                (gcp.global/get-schema :gcp.compute.region-operations.core/Delete)
                (gcp.global/explain :gcp.compute.region-operations.core/Delete <args>)"
  {:gcp/cmd :gcp.compute.region-operations.core/Delete}
  [& args]
  (g/execute! (core/->Delete (vec args))))

(defn get
  "Invokes gcp.compute.region-operations/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.region-operations/get {:request {:operation \"example\", :project \"example\", :region \"example\"}})

Arities:
  1 arg:
    (gcp.compute.region-operations/get <cmd>)
    (gcp.compute.region-operations/get <request>)
  2 args:
    (gcp.compute.region-operations/get <client> <request>)

Parameters:
  <client>  :gcp.compute.region-operations.core/client — A RegionOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.region-operations.core/Get — {:client :gcp.compute.region-operations.core/client (opt), :op {:= :gcp.compute.region-operations.core/Get} (opt), :request :gcp.compute.v1/GetRegionOperationRequest (req)}
  <request> :gcp.compute.v1/GetRegionOperationRequest — A request message for RegionOperations.Get.

Returns:
  :gcp.compute.v1/Operation.

See Also:
  Validate:     (gcp.compute.region-operations/discover :validate 'get [...])
  Schemas:      (gcp.compute.region-operations/discover :schema :gcp.compute.region-operations.core/Get {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.region-operations.core/client {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.v1/GetRegionOperationRequest {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.region-operations.core/Get)
                (gcp.global/explain :gcp.compute.region-operations.core/Get <args>)"
  {:gcp/cmd :gcp.compute.region-operations.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn list
  "Invokes gcp.compute.region-operations/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.region-operations/list {:request {:project \"example\", :region \"example\"}})

Arities:
  1 arg:
    (gcp.compute.region-operations/list <cmd>)
    (gcp.compute.region-operations/list <request>)
  2 args:
    (gcp.compute.region-operations/list <client> <request>)

Parameters:
  <client>  :gcp.compute.region-operations.core/client — A RegionOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.region-operations.core/List — {:client :gcp.compute.region-operations.core/client (opt), :op {:= :gcp.compute.region-operations.core/List} (opt), :request :gcp.compute.v1/ListRegionOperationsRequest (req)}
  <request> :gcp.compute.v1/ListRegionOperationsRequest — A request message for RegionOperations.List.

Returns:
  lazy-seq of :gcp.compute.v1/Operation.

See Also:
  Validate:     (gcp.compute.region-operations/discover :validate 'list [...])
  Schemas:      (gcp.compute.region-operations/discover :schema :gcp.compute.region-operations.core/List {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.region-operations.core/client {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.v1/ListRegionOperationsRequest {:depth 2})
                (gcp.compute.region-operations/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.region-operations.core/List)
                (gcp.global/explain :gcp.compute.region-operations.core/List <args>)"
  {:gcp/cmd :gcp.compute.region-operations.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))
