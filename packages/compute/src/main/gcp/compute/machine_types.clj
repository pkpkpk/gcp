;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.machine-types
  {:gcp.dev/facade-hash "3ae868be-87c0-5b4f-9c9e-36fb19c99767"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.machine-types.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.machine-types."
  ([] (discovery/discover 'gcp.compute.machine-types))
  ([action & args] (apply discovery/discover 'gcp.compute.machine-types action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.machine-types."
  []
  (manifest/build-info 'gcp.compute.machine-types))

#!----------------------------------------------------------------------------------------------------------------------
#! MACHINE-TYPES

(defn aggregated-list
  "Invokes gcp.compute.machine-types/aggregated-list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.machine-types/aggregated-list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.machine-types/aggregated-list <cmd>)
    (gcp.compute.machine-types/aggregated-list <request>)
  2 args:
    (gcp.compute.machine-types/aggregated-list <client> <request>)

Parameters:
  <client>  :gcp.compute.machine-types.core/client — A MachineTypesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.machine-types.core/AggregatedList — {:client :gcp.compute.machine-types.core/client (opt), :op {:= :gcp.compute.machine-types.core/AggregatedList} (opt), :request :gcp.compute.v1/AggregatedListMachineTypesRequest (req)}
  <request> :gcp.compute.v1/AggregatedListMachineTypesRequest — A request message for MachineTypes.AggregatedList.

Returns:
  [:map-of :string :gcp.compute.v1/MachineTypesScopedList].

See Also:
  Validate:     (gcp.compute.machine-types/discover :validate 'aggregated-list [...])
  Schemas:      (gcp.compute.machine-types/discover :schema :gcp.compute.machine-types.core/AggregatedList {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.machine-types.core/client {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.v1/AggregatedListMachineTypesRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.machine-types.core/AggregatedList)
                (gcp.global/explain :gcp.compute.machine-types.core/AggregatedList <args>)"
  {:gcp/cmd :gcp.compute.machine-types.core/AggregatedList}
  [& args]
  (g/execute! (core/->AggregatedList (vec args))))

(defn get
  "Invokes gcp.compute.machine-types/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.machine-types/get {:request {:machineType \"example\", :project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.machine-types/get <cmd>)
    (gcp.compute.machine-types/get <request>)
  2 args:
    (gcp.compute.machine-types/get <client> <request>)
  3 args:
    (gcp.compute.machine-types/get <project> <zone> <machineType>)
  4 args:
    (gcp.compute.machine-types/get <client> <project> <zone> <machineType>)

Parameters:
  <client>      :gcp.compute.machine-types.core/client — A MachineTypesClient instance, or nil for the default client.
  <cmd>         :gcp.compute.machine-types.core/Get — {:client :gcp.compute.machine-types.core/client (opt), :op {:= :gcp.compute.machine-types.core/Get} (opt), :request :gcp.compute.v1/GetMachineTypeRequest (req)}
  <machineType> :string
  <project>     :string
  <request>     :gcp.compute.v1/GetMachineTypeRequest — A request message for MachineTypes.Get.
  <zone>        :string

Returns:
  :gcp.compute.v1/MachineType.

See Also:
  Validate:     (gcp.compute.machine-types/discover :validate 'get [...])
  Schemas:      (gcp.compute.machine-types/discover :schema :gcp.compute.machine-types.core/Get {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.machine-types.core/client {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.v1/GetMachineTypeRequest {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.v1/MachineType {:depth 2})
                (gcp.global/get-schema :gcp.compute.machine-types.core/Get)
                (gcp.global/explain :gcp.compute.machine-types.core/Get <args>)"
  {:gcp/cmd :gcp.compute.machine-types.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn list
  "Invokes gcp.compute.machine-types/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.machine-types/list {:request {:project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.machine-types/list <cmd>)
    (gcp.compute.machine-types/list <request>)
  2 args:
    (gcp.compute.machine-types/list <client> <request>)

Parameters:
  <client>  :gcp.compute.machine-types.core/client — A MachineTypesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.machine-types.core/List — {:client :gcp.compute.machine-types.core/client (opt), :op {:= :gcp.compute.machine-types.core/List} (opt), :request :gcp.compute.v1/ListMachineTypesRequest (req)}
  <request> :gcp.compute.v1/ListMachineTypesRequest — A request message for MachineTypes.List.

Returns:
  lazy-seq of :gcp.compute.v1/MachineType.

See Also:
  Validate:     (gcp.compute.machine-types/discover :validate 'list [...])
  Schemas:      (gcp.compute.machine-types/discover :schema :gcp.compute.machine-types.core/List {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.machine-types.core/client {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.v1/ListMachineTypesRequest {:depth 2})
                (gcp.compute.machine-types/discover :schema :gcp.compute.v1/MachineType {:depth 2})
                (gcp.global/get-schema :gcp.compute.machine-types.core/List)
                (gcp.global/explain :gcp.compute.machine-types.core/List <args>)"
  {:gcp/cmd :gcp.compute.machine-types.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))
