;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.projects
  {:gcp.dev/facade-hash "14c7e9ab-49c6-5a75-bb7b-282ecb5cbc79"}
  (:refer-clojure :exclude [get])
  (:require
   [gcp.compute.projects.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.compute.projects."
  ([] (discovery/discover 'gcp.compute.projects))
  ([action & args] (apply discovery/discover 'gcp.compute.projects action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.compute.projects."
  []
  (manifest/build-info 'gcp.compute.projects))

#!----------------------------------------------------------------------------------------------------------------------
#! PROJECTS

(defn disable-xpn-host-async
  "Invokes gcp.compute.projects/disable-xpn-host-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.projects/disable-xpn-host-async {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.projects/disable-xpn-host-async <cmd>)
    (gcp.compute.projects/disable-xpn-host-async <request>)
  2 args:
    (gcp.compute.projects/disable-xpn-host-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/DisableXpnHostAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/DisableXpnHostAsync} (opt), :request :gcp.compute.v1/DisableXpnHostProjectRequest (req)}
  <request> :gcp.compute.v1/DisableXpnHostProjectRequest — A request message for Projects.DisableXpnHost.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'disable-xpn-host-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/DisableXpnHostAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/DisableXpnHostProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/DisableXpnHostAsync)
                (gcp.global/explain :gcp.compute.projects.core/DisableXpnHostAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/DisableXpnHostAsync}
  [& args]
  (g/execute! (core/->DisableXpnHostAsync (vec args))))

(defn disable-xpn-resource-async
  "Invokes gcp.compute.projects/disable-xpn-resource-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/disable-xpn-resource-async <cmd>)
    (gcp.compute.projects/disable-xpn-resource-async <request>)
  2 args:
    (gcp.compute.projects/disable-xpn-resource-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/DisableXpnResourceAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/DisableXpnResourceAsync} (opt), :request :gcp.compute.v1/DisableXpnResourceProjectRequest (req)}
  <request> :gcp.compute.v1/DisableXpnResourceProjectRequest — A request message for Projects.DisableXpnResource.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'disable-xpn-resource-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/DisableXpnResourceAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/DisableXpnResourceProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/DisableXpnResourceAsync)
                (gcp.global/explain :gcp.compute.projects.core/DisableXpnResourceAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/DisableXpnResourceAsync}
  [& args]
  (g/execute! (core/->DisableXpnResourceAsync (vec args))))

(defn enable-xpn-host-async
  "Invokes gcp.compute.projects/enable-xpn-host-async.

Semantics: Async · Create/Write

Preferred:
  (gcp.compute.projects/enable-xpn-host-async {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.projects/enable-xpn-host-async <cmd>)
    (gcp.compute.projects/enable-xpn-host-async <request>)
  2 args:
    (gcp.compute.projects/enable-xpn-host-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/EnableXpnHostAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/EnableXpnHostAsync} (opt), :request :gcp.compute.v1/EnableXpnHostProjectRequest (req)}
  <request> :gcp.compute.v1/EnableXpnHostProjectRequest — A request message for Projects.EnableXpnHost.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'enable-xpn-host-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/EnableXpnHostAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/EnableXpnHostProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/EnableXpnHostAsync)
                (gcp.global/explain :gcp.compute.projects.core/EnableXpnHostAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/EnableXpnHostAsync}
  [& args]
  (g/execute! (core/->EnableXpnHostAsync (vec args))))

(defn enable-xpn-resource-async
  "Invokes gcp.compute.projects/enable-xpn-resource-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/enable-xpn-resource-async <cmd>)
    (gcp.compute.projects/enable-xpn-resource-async <request>)
  2 args:
    (gcp.compute.projects/enable-xpn-resource-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/EnableXpnResourceAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/EnableXpnResourceAsync} (opt), :request :gcp.compute.v1/EnableXpnResourceProjectRequest (req)}
  <request> :gcp.compute.v1/EnableXpnResourceProjectRequest — A request message for Projects.EnableXpnResource.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'enable-xpn-resource-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/EnableXpnResourceAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/EnableXpnResourceProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/EnableXpnResourceAsync)
                (gcp.global/explain :gcp.compute.projects.core/EnableXpnResourceAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/EnableXpnResourceAsync}
  [& args]
  (g/execute! (core/->EnableXpnResourceAsync (vec args))))

(defn get
  "Invokes gcp.compute.projects/get.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.projects/get {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.projects/get <cmd>)
    (gcp.compute.projects/get <request>)
    (gcp.compute.projects/get <project>)
  2 args:
    (gcp.compute.projects/get <client> <request>)
    (gcp.compute.projects/get <client> <project>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/Get — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/Get} (opt), :request :gcp.compute.v1/GetProjectRequest (req)}
  <project> :string
  <request> :gcp.compute.v1/GetProjectRequest — A request message for Projects.Get.

Returns:
  :gcp.compute.v1/Project.

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'get [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/Get {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/GetProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Project {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/Get)
                (gcp.global/explain :gcp.compute.projects.core/Get <args>)"
  {:gcp/cmd :gcp.compute.projects.core/Get}
  [& args]
  (g/execute! (core/->Get (vec args))))

(defn get-xpn-host
  "Invokes gcp.compute.projects/get-xpn-host.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.projects/get-xpn-host {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.projects/get-xpn-host <cmd>)
    (gcp.compute.projects/get-xpn-host <request>)
  2 args:
    (gcp.compute.projects/get-xpn-host <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/GetXpnHost — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/GetXpnHost} (opt), :request :gcp.compute.v1/GetXpnHostProjectRequest (req)}
  <request> :gcp.compute.v1/GetXpnHostProjectRequest — A request message for Projects.GetXpnHost.

Returns:
  :gcp.compute.v1/Project.

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'get-xpn-host [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/GetXpnHost {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/GetXpnHostProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Project {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/GetXpnHost)
                (gcp.global/explain :gcp.compute.projects.core/GetXpnHost <args>)"
  {:gcp/cmd :gcp.compute.projects.core/GetXpnHost}
  [& args]
  (g/execute! (core/->GetXpnHost (vec args))))

(defn get-xpn-resources
  "Invokes gcp.compute.projects/get-xpn-resources.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.compute.projects/get-xpn-resources {:request {:project \"example\"}})

Arities:
  1 arg:
    (gcp.compute.projects/get-xpn-resources <cmd>)
    (gcp.compute.projects/get-xpn-resources <request>)
  2 args:
    (gcp.compute.projects/get-xpn-resources <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/GetXpnResources — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/GetXpnResources} (opt), :request :gcp.compute.v1/GetXpnResourcesProjectsRequest (req)}
  <request> :gcp.compute.v1/GetXpnResourcesProjectsRequest — A request message for Projects.GetXpnResources.

Returns:
  lazy-seq of :gcp.compute.v1/XpnResourceId.

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'get-xpn-resources [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/GetXpnResources {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/GetXpnResourcesProjectsRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/XpnResourceId {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/GetXpnResources)
                (gcp.global/explain :gcp.compute.projects.core/GetXpnResources <args>)"
  {:gcp/cmd :gcp.compute.projects.core/GetXpnResources}
  [& args]
  (g/execute! (core/->GetXpnResources (vec args))))

(defn list-xpn-hosts
  "Invokes gcp.compute.projects/list-xpn-hosts.

Semantics: Sync/Blocking · Read-only

Arities:
  1 arg:
    (gcp.compute.projects/list-xpn-hosts <cmd>)
    (gcp.compute.projects/list-xpn-hosts <request>)
  2 args:
    (gcp.compute.projects/list-xpn-hosts <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/ListXpnHosts — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/ListXpnHosts} (opt), :request :gcp.compute.v1/ListXpnHostsProjectsRequest (req)}
  <request> :gcp.compute.v1/ListXpnHostsProjectsRequest — A request message for Projects.ListXpnHosts.

Returns:
  lazy-seq of :gcp.compute.v1/Project.

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'list-xpn-hosts [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/ListXpnHosts {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/ListXpnHostsProjectsRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Project {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/ListXpnHosts)
                (gcp.global/explain :gcp.compute.projects.core/ListXpnHosts <args>)"
  {:gcp/cmd :gcp.compute.projects.core/ListXpnHosts}
  [& args]
  (g/execute! (core/->ListXpnHosts (vec args))))

(defn move-disk-async
  "Invokes gcp.compute.projects/move-disk-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/move-disk-async <cmd>)
    (gcp.compute.projects/move-disk-async <request>)
  2 args:
    (gcp.compute.projects/move-disk-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/MoveDiskAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/MoveDiskAsync} (opt), :request :gcp.compute.v1/MoveDiskProjectRequest (req)}
  <request> :gcp.compute.v1/MoveDiskProjectRequest — A request message for Projects.MoveDisk.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'move-disk-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/MoveDiskAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/MoveDiskProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/MoveDiskAsync)
                (gcp.global/explain :gcp.compute.projects.core/MoveDiskAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/MoveDiskAsync}
  [& args]
  (g/execute! (core/->MoveDiskAsync (vec args))))

(defn move-instance-async
  "Invokes gcp.compute.projects/move-instance-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/move-instance-async <cmd>)
    (gcp.compute.projects/move-instance-async <request>)
  2 args:
    (gcp.compute.projects/move-instance-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/MoveInstanceAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/MoveInstanceAsync} (opt), :request :gcp.compute.v1/MoveInstanceProjectRequest (req)}
  <request> :gcp.compute.v1/MoveInstanceProjectRequest — A request message for Projects.MoveInstance.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'move-instance-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/MoveInstanceAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/MoveInstanceProjectRequest {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/MoveInstanceAsync)
                (gcp.global/explain :gcp.compute.projects.core/MoveInstanceAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/MoveInstanceAsync}
  [& args]
  (g/execute! (core/->MoveInstanceAsync (vec args))))

(defn set-cloud-armor-tier-async
  "Invokes gcp.compute.projects/set-cloud-armor-tier-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/set-cloud-armor-tier-async <cmd>)
    (gcp.compute.projects/set-cloud-armor-tier-async <request>)
  2 args:
    (gcp.compute.projects/set-cloud-armor-tier-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/SetCloudArmorTierAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/SetCloudArmorTierAsync} (opt), :request :gcp.compute.v1/SetCloudArmorTierProjectRequest (req)}
  <request> :gcp.compute.v1/SetCloudArmorTierProjectRequest — A request message for Projects.SetCloudArmorTier.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'set-cloud-armor-tier-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/SetCloudArmorTierAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/SetCloudArmorTierProjectRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/SetCloudArmorTierAsync)
                (gcp.global/explain :gcp.compute.projects.core/SetCloudArmorTierAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/SetCloudArmorTierAsync}
  [& args]
  (g/execute! (core/->SetCloudArmorTierAsync (vec args))))

(defn set-common-instance-metadata-async
  "Invokes gcp.compute.projects/set-common-instance-metadata-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/set-common-instance-metadata-async <cmd>)
    (gcp.compute.projects/set-common-instance-metadata-async <request>)
  2 args:
    (gcp.compute.projects/set-common-instance-metadata-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/SetCommonInstanceMetadataAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/SetCommonInstanceMetadataAsync} (opt), :request :gcp.compute.v1/SetCommonInstanceMetadataProjectRequest (req)}
  <request> :gcp.compute.v1/SetCommonInstanceMetadataProjectRequest — A request message for Projects.SetCommonInstanceMetadata.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'set-common-instance-metadata-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/SetCommonInstanceMetadataAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/SetCommonInstanceMetadataProjectRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/SetCommonInstanceMetadataAsync)
                (gcp.global/explain :gcp.compute.projects.core/SetCommonInstanceMetadataAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/SetCommonInstanceMetadataAsync}
  [& args]
  (g/execute! (core/->SetCommonInstanceMetadataAsync (vec args))))

(defn set-default-network-tier-async
  "Invokes gcp.compute.projects/set-default-network-tier-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/set-default-network-tier-async <cmd>)
    (gcp.compute.projects/set-default-network-tier-async <request>)
  2 args:
    (gcp.compute.projects/set-default-network-tier-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/SetDefaultNetworkTierAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/SetDefaultNetworkTierAsync} (opt), :request :gcp.compute.v1/SetDefaultNetworkTierProjectRequest (req)}
  <request> :gcp.compute.v1/SetDefaultNetworkTierProjectRequest — A request message for Projects.SetDefaultNetworkTier.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'set-default-network-tier-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/SetDefaultNetworkTierAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/SetDefaultNetworkTierProjectRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/SetDefaultNetworkTierAsync)
                (gcp.global/explain :gcp.compute.projects.core/SetDefaultNetworkTierAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/SetDefaultNetworkTierAsync}
  [& args]
  (g/execute! (core/->SetDefaultNetworkTierAsync (vec args))))

(defn set-usage-export-bucket-async
  "Invokes gcp.compute.projects/set-usage-export-bucket-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.compute.projects/set-usage-export-bucket-async <cmd>)
    (gcp.compute.projects/set-usage-export-bucket-async <request>)
  2 args:
    (gcp.compute.projects/set-usage-export-bucket-async <client> <request>)

Parameters:
  <client>  :gcp.compute.projects.core/client — A ProjectsClient instance, or nil for the default client.
  <cmd>     :gcp.compute.projects.core/SetUsageExportBucketAsync — {:client :gcp.compute.projects.core/client (opt), :op {:= :gcp.compute.projects.core/SetUsageExportBucketAsync} (opt), :request :gcp.compute.v1/SetUsageExportBucketProjectRequest (req)}
  <request> :gcp.compute.v1/SetUsageExportBucketProjectRequest — A request message for Projects.SetUsageExportBucket.

Returns:
  wrapped OperationFuture (@fut -> :gcp.compute.v1/Operation; g/operation-metadata -> :gcp.compute.v1/Operation).

See Also:
  Validate:     (gcp.compute.projects/discover :validate 'set-usage-export-bucket-async [...])
  Schemas:      (gcp.compute.projects/discover :schema :gcp.compute.projects.core/SetUsageExportBucketAsync {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.projects.core/client {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/Operation {:depth 2})
                (gcp.compute.projects/discover :schema :gcp.compute.v1/SetUsageExportBucketProjectRequest {:depth 2})
                (gcp.global/get-schema :gcp.compute.projects.core/SetUsageExportBucketAsync)
                (gcp.global/explain :gcp.compute.projects.core/SetUsageExportBucketAsync <args>)"
  {:gcp/cmd :gcp.compute.projects.core/SetUsageExportBucketAsync}
  [& args]
  (g/execute! (core/->SetUsageExportBucketAsync (vec args))))
