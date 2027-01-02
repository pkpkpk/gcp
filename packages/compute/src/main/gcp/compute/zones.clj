;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.zones
  {:gcp.dev/facade-hash "2b429c48-78df-5e14-854f-99c31ab6736a"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.zones.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.zones."
  ([] (discovery/discover 'gcp.compute.zones))
  ([action & args] (apply discovery/discover 'gcp.compute.zones action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.zones."
  []
  (manifest/build-info 'gcp.compute.zones))

#!----------------------------------------------------------------------------------------------------------------------
#! ZONES

(defn get
  "Invokes gcp.compute.zones/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.zones/get {:request {:project \"example\", :zone \"example\"}})

Arities:
  1 arg:
    (gcp.compute.zones/get <cmd>)
    (gcp.compute.zones/get <request>)
  2 args:
    (gcp.compute.zones/get <client> <request>)

Parameters:
  <client>  :gcp.compute.zones.core/client — A ZonesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.zones.core/Get — {:client :gcp.compute.zones.core/client (opt), :op {:= :gcp.compute.zones.core/Get} (opt), :request :gcp.compute.v1/GetZoneRequest (req)}
  <request> :gcp.compute.v1/GetZoneRequest — A request message for Zones.Get.

Returns:
  :gcp.compute.v1/Zone.

See Also:
  Validate:     (gcp.compute.zones/discover :validate 'get [...])
  Schemas:      (gcp.compute.zones/discover :schema :gcp.compute.v1/GetZoneRequest {:depth 2})
                (gcp.compute.zones/discover :schema :gcp.compute.v1/Zone {:depth 2})
                (gcp.compute.zones/discover :schema :gcp.compute.zones.core/Get {:depth 2})
                (gcp.compute.zones/discover :schema :gcp.compute.zones.core/client {:depth 2})
                (gcp.global/get-schema :gcp.compute.zones.core/Get)
                (gcp.global/explain :gcp.compute.zones.core/Get <args>)"
  {:gcp/cmd :gcp.compute.zones.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn list
  "Invokes gcp.compute.zones/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.zones/list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.zones/list <cmd>)
    (gcp.compute.zones/list <request>)
    (gcp.compute.zones/list <project>)
  2 args:
    (gcp.compute.zones/list <client> <request>)
    (gcp.compute.zones/list <client> <project>)

Parameters:
  <client>  :gcp.compute.zones.core/client — A ZonesClient instance, or nil for the default client.
  <cmd>     :gcp.compute.zones.core/List — {:client :gcp.compute.zones.core/client (opt), :op {:= :gcp.compute.zones.core/List} (opt), :request :gcp.compute.v1/ListZonesRequest (req)}
  <project> :string
  <request> :gcp.compute.v1/ListZonesRequest — A request message for Zones.List.

Returns:
  lazy-seq of :gcp.compute.v1/Zone.

See Also:
  Validate:     (gcp.compute.zones/discover :validate 'list [...])
  Schemas:      (gcp.compute.zones/discover :schema :gcp.compute.v1/ListZonesRequest {:depth 2})
                (gcp.compute.zones/discover :schema :gcp.compute.v1/Zone {:depth 2})
                (gcp.compute.zones/discover :schema :gcp.compute.zones.core/List {:depth 2})
                (gcp.compute.zones/discover :schema :gcp.compute.zones.core/client {:depth 2})
                (gcp.global/get-schema :gcp.compute.zones.core/List)
                (gcp.global/explain :gcp.compute.zones.core/List <args>)"
  {:gcp/cmd :gcp.compute.zones.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))
