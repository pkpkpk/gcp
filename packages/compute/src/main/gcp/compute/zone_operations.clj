;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.zone-operations
  {:gcp.dev/facade-hash "2fa5bd88-989f-5581-aab7-4d06a27aaf48"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.zone-operations.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.zone-operations."
  ([] (discovery/discover 'gcp.compute.zone-operations))
  ([action & args] (apply discovery/discover 'gcp.compute.zone-operations action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.zone-operations."
  []
  (manifest/build-info 'gcp.compute.zone-operations))

#!----------------------------------------------------------------------------------------------------------------------
#! ZONE-OPERATIONS

(defn delete
  "Invokes gcp.compute.zone-operations/delete.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.compute.zone-operations/delete {:request {:operation \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.zone-operations/delete <cmd>)
    (gcp.compute.zone-operations/delete <request>)
  2 args:
    (gcp.compute.zone-operations/delete <client> <request>)

Parameters:
  <client>  :gcp.compute.zone-operations.core/client — A ZoneOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.zone-operations.core/Delete — {:client :gcp.compute.zone-operations.core/client (opt), :op {:= :gcp.compute.zone-operations.core/Delete} (opt), :request :gcp.compute.v1/DeleteZoneOperationRequest (req)}
  <request> :gcp.compute.v1/DeleteZoneOperationRequest — A request message for ZoneOperations.Delete.

Returns:
  :gcp.compute.v1/DeleteZoneOperationResponse.

See Also:
  Validate:     (gcp.compute.zone-operations/discover :validate 'delete [...])
  Schemas:      (gcp.compute.zone-operations/discover :schema :gcp.compute.v1/DeleteZoneOperationRequest {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.v1/DeleteZoneOperationResponse {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.zone-operations.core/Delete {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.zone-operations.core/client {:depth 2})
                (gcp.global/get-schema :gcp.compute.zone-operations.core/Delete)
                (gcp.global/explain :gcp.compute.zone-operations.core/Delete <args>)"
  {:gcp/cmd :gcp.compute.zone-operations.core/Delete}
  [& args]
  (g/execute! (core/->Delete (vec args))))

(defn get
  "Invokes gcp.compute.zone-operations/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.zone-operations/get {:request {:operation \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.zone-operations/get <cmd>)
    (gcp.compute.zone-operations/get <request>)
  2 args:
    (gcp.compute.zone-operations/get <client> <request>)
  3 args:
    (gcp.compute.zone-operations/get <project> <zone> <operation>)
  4 args:
    (gcp.compute.zone-operations/get <client> <project> <zone> <operation>)

Parameters:
  <client>    :gcp.compute.zone-operations.core/client — A ZoneOperationsClient instance, or nil for the default client.
  <cmd>       :gcp.compute.zone-operations.core/Get — {:client :gcp.compute.zone-operations.core/client (opt), :op {:= :gcp.compute.zone-operations.core/Get} (opt), :request :gcp.compute.v1/GetZoneOperationRequest (req)}
  <operation> :string
  <project>   :string
  <request>   :gcp.compute.v1/GetZoneOperationRequest — A request message for ZoneOperations.Get.
  <zone>      :string

Returns:
  :gcp.compute.v1/Operation.

See Also:
  Validate:     (gcp.compute.zone-operations/discover :validate 'get [...])
  Schemas:      (gcp.compute.zone-operations/discover :schema :gcp.compute.v1/GetZoneOperationRequest {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.zone-operations.core/Get {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.zone-operations.core/client {:depth 2})
                (gcp.global/get-schema :gcp.compute.zone-operations.core/Get)
                (gcp.global/explain :gcp.compute.zone-operations.core/Get <args>)"
  {:gcp/cmd :gcp.compute.zone-operations.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn list
  "Invokes gcp.compute.zone-operations/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.zone-operations/list {:request {:project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.zone-operations/list <cmd>)
    (gcp.compute.zone-operations/list <request>)
  2 args:
    (gcp.compute.zone-operations/list <client> <request>)

Parameters:
  <client>  :gcp.compute.zone-operations.core/client — A ZoneOperationsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.zone-operations.core/List — {:client :gcp.compute.zone-operations.core/client (opt), :op {:= :gcp.compute.zone-operations.core/List} (opt), :request :gcp.compute.v1/ListZoneOperationsRequest (req)}
  <request> :gcp.compute.v1/ListZoneOperationsRequest — A request message for ZoneOperations.List.

Returns:
  lazy-seq of :gcp.compute.v1/Operation.

See Also:
  Validate:     (gcp.compute.zone-operations/discover :validate 'list [...])
  Schemas:      (gcp.compute.zone-operations/discover :schema :gcp.compute.v1/ListZoneOperationsRequest {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.zone-operations.core/List {:depth 2})
                (gcp.compute.zone-operations/discover :schema :gcp.compute.zone-operations.core/client {:depth 2})
                (gcp.global/get-schema :gcp.compute.zone-operations.core/List)
                (gcp.global/explain :gcp.compute.zone-operations.core/List <args>)"
  {:gcp/cmd :gcp.compute.zone-operations.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))
