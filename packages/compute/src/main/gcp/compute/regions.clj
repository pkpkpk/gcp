;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.regions
  {:gcp.dev/facade-hash "2ec949bb-454a-58c7-a307-8cee5e0ad46e"}
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.compute.regions.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.regions."
  ([] (discovery/discover 'gcp.compute.regions))
  ([action & args] (apply discovery/discover 'gcp.compute.regions action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.regions."
  []
  (manifest/build-info 'gcp.compute.regions))

#!----------------------------------------------------------------------------------------------------------------------
#! REGIONS

(defn get
  "Invokes gcp.compute.regions/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.regions/get {:request {:project \"example\", :region \"example\"}})

Arities:
  1 arg:
    (gcp.compute.regions/get <cmd>)
    (gcp.compute.regions/get <request>)
  2 args:
    (gcp.compute.regions/get <client> <request>)

Parameters:
  <client>  :gcp.compute.regions.core/client — A RegionsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.regions.core/Get — {:client :gcp.compute.regions.core/client (opt), :op {:= :gcp.compute.regions.core/Get} (opt), :request :gcp.compute.v1/GetRegionRequest (req)}
  <request> :gcp.compute.v1/GetRegionRequest — A request message for Regions.Get.

Returns:
  :gcp.compute.v1/Region.

See Also:
  Validate:     (gcp.compute.regions/discover :validate 'get [...])
  Schemas:      (gcp.compute.regions/discover :schema :gcp.compute.regions.core/Get {:depth 2})
                (gcp.compute.regions/discover :schema :gcp.compute.regions.core/client {:depth 2})
                (gcp.compute.regions/discover :schema :gcp.compute.v1/GetRegionRequest {:depth 2})
                (gcp.compute.regions/discover :schema :gcp.compute.v1/Region {:depth 2})
                (gcp.global/get-schema :gcp.compute.regions.core/Get)
                (gcp.global/explain :gcp.compute.regions.core/Get <args>)"
  {:gcp/cmd :gcp.compute.regions.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn list
  "Invokes gcp.compute.regions/list.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.regions/list {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.regions/list <cmd>)
    (gcp.compute.regions/list <request>)
    (gcp.compute.regions/list <project>)
  2 args:
    (gcp.compute.regions/list <client> <request>)
    (gcp.compute.regions/list <client> <project>)

Parameters:
  <client>  :gcp.compute.regions.core/client — A RegionsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.regions.core/List — {:client :gcp.compute.regions.core/client (opt), :op {:= :gcp.compute.regions.core/List} (opt), :request :gcp.compute.v1/ListRegionsRequest (req)}
  <project> :string
  <request> :gcp.compute.v1/ListRegionsRequest — A request message for Regions.List.

Returns:
  lazy-seq of :gcp.compute.v1/Region.

See Also:
  Validate:     (gcp.compute.regions/discover :validate 'list [...])
  Schemas:      (gcp.compute.regions/discover :schema :gcp.compute.regions.core/List {:depth 2})
                (gcp.compute.regions/discover :schema :gcp.compute.regions.core/client {:depth 2})
                (gcp.compute.regions/discover :schema :gcp.compute.v1/ListRegionsRequest {:depth 2})
                (gcp.compute.regions/discover :schema :gcp.compute.v1/Region {:depth 2})
                (gcp.global/get-schema :gcp.compute.regions.core/List)
                (gcp.global/explain :gcp.compute.regions.core/List <args>)"
  {:gcp/cmd :gcp.compute.regions.core/List}
  [& args]
  (g/execute! (core/->List (vec args))))
