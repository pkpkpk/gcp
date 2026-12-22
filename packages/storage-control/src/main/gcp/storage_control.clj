;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage-control
  {:gcp.dev/facade-hash "1f523a0d-33db-5f26-8588-d2f6645c5d88"}
  (:require
   [gcp.storage-control.core :as core]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.storage-control."
  ([] (discovery/discover 'gcp.storage-control))
  ([action & args] (apply discovery/discover 'gcp.storage-control action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.storage-control."
  []
  (manifest/build-info 'gcp.storage-control))

#!----------------------------------------------------------------------------------------------------------------------
#! OPERATIONS

(defn create-anywhere-cache-async
  "Invokes gcp.storage-control/create-anywhere-cache-async.

Arities:
  1 arg:
    (gcp.storage-control/create-anywhere-cache-async <cmd>)
    (gcp.storage-control/create-anywhere-cache-async <request>)
  2 args:
    (gcp.storage-control/create-anywhere-cache-async <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/CreateAnywhereCacheAsync — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/CreateAnywhereCacheAsync} (opt), :request :gcp.storage.control.v2/CreateAnywhereCacheRequest (req)}
  <request> :gcp.storage.control.v2/CreateAnywhereCacheRequest — Request message for CreateAnywhereCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-anywhere-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateAnywhereCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateAnywhereCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/CreateAnywhereCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-anywhere-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->CreateAnywhereCacheAsync (vec args))))

(defn create-folder
  "Invokes gcp.storage-control/create-folder.

Arities:
  1 arg:
    (gcp.storage-control/create-folder <cmd>)
    (gcp.storage-control/create-folder <request>)
  2 args:
    (gcp.storage-control/create-folder <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/CreateFolder — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/CreateFolder} (opt), :request :gcp.storage.control.v2/CreateFolderRequest (req)}
  <request> :gcp.storage.control.v2/CreateFolderRequest — Request message for CreateFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateFolder)
                (gcp.global/explain :gcp.storage-control.core/CreateFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->CreateFolder (vec args))))

(defn create-managed-folder
  "Invokes gcp.storage-control/create-managed-folder.

Arities:
  1 arg:
    (gcp.storage-control/create-managed-folder <cmd>)
    (gcp.storage-control/create-managed-folder <request>)
  2 args:
    (gcp.storage-control/create-managed-folder <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/CreateManagedFolder — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/CreateManagedFolder} (opt), :request :gcp.storage.control.v2/CreateManagedFolderRequest (req)}
  <request> :gcp.storage.control.v2/CreateManagedFolderRequest — Request message for CreateManagedFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-managed-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateManagedFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateManagedFolder)
                (gcp.global/explain :gcp.storage-control.core/CreateManagedFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-managed-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->CreateManagedFolder (vec args))))

(defn create-rapid-cache-async
  "Invokes gcp.storage-control/create-rapid-cache-async.

Arities:
  1 arg:
    (gcp.storage-control/create-rapid-cache-async <cmd>)
    (gcp.storage-control/create-rapid-cache-async <request>)
  2 args:
    (gcp.storage-control/create-rapid-cache-async <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/CreateRapidCacheAsync — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/CreateRapidCacheAsync} (opt), :request :gcp.storage.control.v2/CreateRapidCacheRequest (req)}
  <request> :gcp.storage.control.v2/CreateRapidCacheRequest — Request message for CreateRapidCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-rapid-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateRapidCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateRapidCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateRapidCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/CreateRapidCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-rapid-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->CreateRapidCacheAsync (vec args))))

(defn delete-folder
  "Invokes gcp.storage-control/delete-folder.

Preferred:
  (gcp.storage-control/delete-folder {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/delete-folder <cmd>)
    (gcp.storage-control/delete-folder <request>)
  2 args:
    (gcp.storage-control/delete-folder <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/DeleteFolder — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/DeleteFolder} (opt), :request :gcp.storage.control.v2/DeleteFolderRequest (req)}
  <request> :gcp.storage.control.v2/DeleteFolderRequest — Request message for DeleteFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'delete-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DeleteFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DeleteFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DeleteFolder)
                (gcp.global/explain :gcp.storage-control.core/DeleteFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DeleteFolder (vec args))))

(defn delete-folder-recursive-async
  "Invokes gcp.storage-control/delete-folder-recursive-async.

Preferred:
  (gcp.storage-control/delete-folder-recursive-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/delete-folder-recursive-async <cmd>)
    (gcp.storage-control/delete-folder-recursive-async <request>)
  2 args:
    (gcp.storage-control/delete-folder-recursive-async <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/DeleteFolderRecursiveAsync — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/DeleteFolderRecursiveAsync} (opt), :request :gcp.storage.control.v2/DeleteFolderRecursiveRequest (req)}
  <request> :gcp.storage.control.v2/DeleteFolderRecursiveRequest — Request message for DeleteFolderRecursive.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'delete-folder-recursive-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DeleteFolderRecursiveAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DeleteFolderRecursiveRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DeleteFolderRecursiveAsync)
                (gcp.global/explain :gcp.storage-control.core/DeleteFolderRecursiveAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-folder-recursive-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DeleteFolderRecursiveAsync (vec args))))

(defn delete-managed-folder
  "Invokes gcp.storage-control/delete-managed-folder.

Preferred:
  (gcp.storage-control/delete-managed-folder {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/delete-managed-folder <cmd>)
    (gcp.storage-control/delete-managed-folder <request>)
  2 args:
    (gcp.storage-control/delete-managed-folder <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/DeleteManagedFolder — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/DeleteManagedFolder} (opt), :request :gcp.storage.control.v2/DeleteManagedFolderRequest (req)}
  <request> :gcp.storage.control.v2/DeleteManagedFolderRequest — DeleteManagedFolder RPC request message.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'delete-managed-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DeleteManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DeleteManagedFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DeleteManagedFolder)
                (gcp.global/explain :gcp.storage-control.core/DeleteManagedFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-managed-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DeleteManagedFolder (vec args))))

(defn disable-anywhere-cache
  "Invokes gcp.storage-control/disable-anywhere-cache.

Preferred:
  (gcp.storage-control/disable-anywhere-cache {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/disable-anywhere-cache <cmd>)
    (gcp.storage-control/disable-anywhere-cache <request>)
  2 args:
    (gcp.storage-control/disable-anywhere-cache <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/DisableAnywhereCache — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/DisableAnywhereCache} (opt), :request :gcp.storage.control.v2/DisableAnywhereCacheRequest (req)}
  <request> :gcp.storage.control.v2/DisableAnywhereCacheRequest — Request message for DisableAnywhereCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'disable-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DisableAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DisableAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DisableAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/DisableAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"disable-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DisableAnywhereCache (vec args))))

(defn disable-rapid-cache-async
  "Invokes gcp.storage-control/disable-rapid-cache-async.

Preferred:
  (gcp.storage-control/disable-rapid-cache-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/disable-rapid-cache-async <cmd>)
    (gcp.storage-control/disable-rapid-cache-async <request>)
  2 args:
    (gcp.storage-control/disable-rapid-cache-async <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/DisableRapidCacheAsync — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/DisableRapidCacheAsync} (opt), :request :gcp.storage.control.v2/DisableRapidCacheRequest (req)}
  <request> :gcp.storage.control.v2/DisableRapidCacheRequest — Request message for DisableRapidCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'disable-rapid-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DisableRapidCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DisableRapidCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DisableRapidCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/DisableRapidCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"disable-rapid-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DisableRapidCacheAsync (vec args))))

(defn get-anywhere-cache
  "Invokes gcp.storage-control/get-anywhere-cache.

Preferred:
  (gcp.storage-control/get-anywhere-cache {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-anywhere-cache <cmd>)
    (gcp.storage-control/get-anywhere-cache <request>)
  2 args:
    (gcp.storage-control/get-anywhere-cache <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetAnywhereCache — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetAnywhereCache} (opt), :request :gcp.storage.control.v2/GetAnywhereCacheRequest (req)}
  <request> :gcp.storage.control.v2/GetAnywhereCacheRequest — Request message for GetAnywhereCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/GetAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetAnywhereCache (vec args))))

(defn get-folder
  "Invokes gcp.storage-control/get-folder.

Preferred:
  (gcp.storage-control/get-folder {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-folder <cmd>)
    (gcp.storage-control/get-folder <request>)
  2 args:
    (gcp.storage-control/get-folder <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetFolder — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetFolder} (opt), :request :gcp.storage.control.v2/GetFolderRequest (req)}
  <request> :gcp.storage.control.v2/GetFolderRequest — Request message for GetFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetFolder)
                (gcp.global/explain :gcp.storage-control.core/GetFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetFolder (vec args))))

(defn get-folder-intelligence-config
  "Invokes gcp.storage-control/get-folder-intelligence-config.

Preferred:
  (gcp.storage-control/get-folder-intelligence-config {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-folder-intelligence-config <cmd>)
    (gcp.storage-control/get-folder-intelligence-config <request>)
  2 args:
    (gcp.storage-control/get-folder-intelligence-config <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetFolderIntelligenceConfig — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetFolderIntelligenceConfig} (opt), :request :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest (req)}
  <request> :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest — Request message to get the `IntelligenceConfig` resource associated with your folder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-folder-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetFolderIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetFolderIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/GetFolderIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-folder-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetFolderIntelligenceConfig (vec args))))

(defn get-http-json-operations-client
  "Invokes gcp.storage-control/get-http-json-operations-client.

Preferred:
  (gcp.storage-control/get-http-json-operations-client {})

Arities:
  0 args:
    (gcp.storage-control/get-http-json-operations-client)
  1 arg:
    (gcp.storage-control/get-http-json-operations-client <cmd>)
    (gcp.storage-control/get-http-json-operations-client <client>)

Parameters:
  <client> :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>    :gcp.storage-control.core/GetHttpJsonOperationsClient — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetHttpJsonOperationsClient} (opt)}

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-http-json-operations-client [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetHttpJsonOperationsClient {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetHttpJsonOperationsClient)
                (gcp.global/explain :gcp.storage-control.core/GetHttpJsonOperationsClient <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-http-json-operations-client\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetHttpJsonOperationsClient (vec args))))

(defn get-iam-policy
  "Invokes gcp.storage-control/get-iam-policy.

Arities:
  1 arg:
    (gcp.storage-control/get-iam-policy <cmd>)
    (gcp.storage-control/get-iam-policy <request>)
  2 args:
    (gcp.storage-control/get-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetIamPolicy — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetIamPolicy} (opt), :request \"not an instance of com.google.iam.v1.GetIamPolicyRequest\" (req)}
  <request> [:fn {:error/message \"not an instance of com.google.iam.v1.GetIamPolicyRequest\", :gcp/outer-type :scalar} (fn [v] (instance? com.google.iam.v1.GetIamPolicyRequest v))]

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetIamPolicy {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetIamPolicy)
                (gcp.global/explain :gcp.storage-control.core/GetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetIamPolicy (vec args))))

(defn get-intelligence-finding
  "Invokes gcp.storage-control/get-intelligence-finding.

Preferred:
  (gcp.storage-control/get-intelligence-finding {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-intelligence-finding <cmd>)
    (gcp.storage-control/get-intelligence-finding <request>)
  2 args:
    (gcp.storage-control/get-intelligence-finding <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetIntelligenceFinding — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetIntelligenceFinding} (opt), :request :gcp.storage.control.v2/GetIntelligenceFindingRequest (req)}
  <request> :gcp.storage.control.v2/GetIntelligenceFindingRequest — Request message to get the `IntelligenceFinding` resource associated with a project.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-intelligence-finding [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetIntelligenceFinding {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetIntelligenceFindingRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetIntelligenceFinding)
                (gcp.global/explain :gcp.storage-control.core/GetIntelligenceFinding <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-intelligence-finding\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetIntelligenceFinding (vec args))))

(defn get-intelligence-finding-revision
  "Invokes gcp.storage-control/get-intelligence-finding-revision.

Preferred:
  (gcp.storage-control/get-intelligence-finding-revision {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-intelligence-finding-revision <cmd>)
    (gcp.storage-control/get-intelligence-finding-revision <request>)
  2 args:
    (gcp.storage-control/get-intelligence-finding-revision <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetIntelligenceFindingRevision — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetIntelligenceFindingRevision} (opt), :request :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest (req)}
  <request> :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest — Request message to get the `IntelligenceFindingRevision` resource associated with a project.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-intelligence-finding-revision [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetIntelligenceFindingRevision {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetIntelligenceFindingRevision)
                (gcp.global/explain :gcp.storage-control.core/GetIntelligenceFindingRevision <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-intelligence-finding-revision\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetIntelligenceFindingRevision (vec args))))

(defn get-managed-folder
  "Invokes gcp.storage-control/get-managed-folder.

Preferred:
  (gcp.storage-control/get-managed-folder {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-managed-folder <cmd>)
    (gcp.storage-control/get-managed-folder <request>)
  2 args:
    (gcp.storage-control/get-managed-folder <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetManagedFolder — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetManagedFolder} (opt), :request :gcp.storage.control.v2/GetManagedFolderRequest (req)}
  <request> :gcp.storage.control.v2/GetManagedFolderRequest — Request message for GetManagedFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-managed-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetManagedFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetManagedFolder)
                (gcp.global/explain :gcp.storage-control.core/GetManagedFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-managed-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetManagedFolder (vec args))))

(defn get-operations-client
  "Invokes gcp.storage-control/get-operations-client.

Preferred:
  (gcp.storage-control/get-operations-client {})

Arities:
  0 args:
    (gcp.storage-control/get-operations-client)
  1 arg:
    (gcp.storage-control/get-operations-client <cmd>)
    (gcp.storage-control/get-operations-client <client>)

Parameters:
  <client> :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>    :gcp.storage-control.core/GetOperationsClient — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetOperationsClient} (opt)}

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-operations-client [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetOperationsClient {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetOperationsClient)
                (gcp.global/explain :gcp.storage-control.core/GetOperationsClient <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-operations-client\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetOperationsClient (vec args))))

(defn get-organization-intelligence-config
  "Invokes gcp.storage-control/get-organization-intelligence-config.

Preferred:
  (gcp.storage-control/get-organization-intelligence-config {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-organization-intelligence-config <cmd>)
    (gcp.storage-control/get-organization-intelligence-config <request>)
  2 args:
    (gcp.storage-control/get-organization-intelligence-config <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetOrganizationIntelligenceConfig — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetOrganizationIntelligenceConfig} (opt), :request :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest (req)}
  <request> :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest — Request message to get the `IntelligenceConfig` resource associated with your organization.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-organization-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetOrganizationIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetOrganizationIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/GetOrganizationIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-organization-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetOrganizationIntelligenceConfig (vec args))))

(defn get-project-intelligence-config
  "Invokes gcp.storage-control/get-project-intelligence-config.

Preferred:
  (gcp.storage-control/get-project-intelligence-config {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-project-intelligence-config <cmd>)
    (gcp.storage-control/get-project-intelligence-config <request>)
  2 args:
    (gcp.storage-control/get-project-intelligence-config <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetProjectIntelligenceConfig — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetProjectIntelligenceConfig} (opt), :request :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest (req)}
  <request> :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest — Request message to get the `IntelligenceConfig` resource associated with your project.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-project-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetProjectIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetProjectIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/GetProjectIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-project-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetProjectIntelligenceConfig (vec args))))

(defn get-rapid-cache
  "Invokes gcp.storage-control/get-rapid-cache.

Preferred:
  (gcp.storage-control/get-rapid-cache {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-rapid-cache <cmd>)
    (gcp.storage-control/get-rapid-cache <request>)
  2 args:
    (gcp.storage-control/get-rapid-cache <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetRapidCache — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetRapidCache} (opt), :request :gcp.storage.control.v2/GetRapidCacheRequest (req)}
  <request> :gcp.storage.control.v2/GetRapidCacheRequest — Request message for GetRapidCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-rapid-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetRapidCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetRapidCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetRapidCache)
                (gcp.global/explain :gcp.storage-control.core/GetRapidCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-rapid-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetRapidCache (vec args))))

(defn get-storage-layout
  "Invokes gcp.storage-control/get-storage-layout.

Preferred:
  (gcp.storage-control/get-storage-layout {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/get-storage-layout <cmd>)
    (gcp.storage-control/get-storage-layout <request>)
  2 args:
    (gcp.storage-control/get-storage-layout <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetStorageLayout — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetStorageLayout} (opt), :request :gcp.storage.control.v2/GetStorageLayoutRequest (req)}
  <request> :gcp.storage.control.v2/GetStorageLayoutRequest — Request message for GetStorageLayout.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-storage-layout [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetStorageLayout {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetStorageLayoutRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetStorageLayout)
                (gcp.global/explain :gcp.storage-control.core/GetStorageLayout <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-storage-layout\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->GetStorageLayout (vec args))))

(defn list-anywhere-caches
  "Invokes gcp.storage-control/list-anywhere-caches.

Preferred:
  (gcp.storage-control/list-anywhere-caches {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/list-anywhere-caches <cmd>)
    (gcp.storage-control/list-anywhere-caches <request>)
  2 args:
    (gcp.storage-control/list-anywhere-caches <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ListAnywhereCaches — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ListAnywhereCaches} (opt), :request :gcp.storage.control.v2/ListAnywhereCachesRequest (req)}
  <request> :gcp.storage.control.v2/ListAnywhereCachesRequest — Request message for ListAnywhereCaches.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-anywhere-caches [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListAnywhereCaches {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListAnywhereCachesRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListAnywhereCaches)
                (gcp.global/explain :gcp.storage-control.core/ListAnywhereCaches <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-anywhere-caches\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListAnywhereCaches (vec args))))

(defn list-folders
  "Invokes gcp.storage-control/list-folders.

Preferred:
  (gcp.storage-control/list-folders {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/list-folders <cmd>)
    (gcp.storage-control/list-folders <request>)
  2 args:
    (gcp.storage-control/list-folders <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ListFolders — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ListFolders} (opt), :request :gcp.storage.control.v2/ListFoldersRequest (req)}
  <request> :gcp.storage.control.v2/ListFoldersRequest — Request message for ListFolders.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-folders [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListFolders {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListFoldersRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListFolders)
                (gcp.global/explain :gcp.storage-control.core/ListFolders <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-folders\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListFolders (vec args))))

(defn list-intelligence-finding-revisions
  "Invokes gcp.storage-control/list-intelligence-finding-revisions.

Preferred:
  (gcp.storage-control/list-intelligence-finding-revisions {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/list-intelligence-finding-revisions <cmd>)
    (gcp.storage-control/list-intelligence-finding-revisions <request>)
  2 args:
    (gcp.storage-control/list-intelligence-finding-revisions <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ListIntelligenceFindingRevisions — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ListIntelligenceFindingRevisions} (opt), :request :gcp.storage.control.v2/ListIntelligenceFindingRevisionsRequest (req)}
  <request> :gcp.storage.control.v2/ListIntelligenceFindingRevisionsRequest — Request message to list `IntelligenceFindingRevision` resources associated with a project.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-intelligence-finding-revisions [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListIntelligenceFindingRevisions {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListIntelligenceFindingRevisionsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListIntelligenceFindingRevisions)
                (gcp.global/explain :gcp.storage-control.core/ListIntelligenceFindingRevisions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-intelligence-finding-revisions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListIntelligenceFindingRevisions (vec args))))

(defn list-intelligence-findings
  "Invokes gcp.storage-control/list-intelligence-findings.

Preferred:
  (gcp.storage-control/list-intelligence-findings {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/list-intelligence-findings <cmd>)
    (gcp.storage-control/list-intelligence-findings <request>)
  2 args:
    (gcp.storage-control/list-intelligence-findings <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ListIntelligenceFindings — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ListIntelligenceFindings} (opt), :request :gcp.storage.control.v2/ListIntelligenceFindingsRequest (req)}
  <request> :gcp.storage.control.v2/ListIntelligenceFindingsRequest — Request message to list `IntelligenceFinding` resources associated with a project.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-intelligence-findings [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListIntelligenceFindings {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListIntelligenceFindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListIntelligenceFindings)
                (gcp.global/explain :gcp.storage-control.core/ListIntelligenceFindings <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-intelligence-findings\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListIntelligenceFindings (vec args))))

(defn list-managed-folders
  "Invokes gcp.storage-control/list-managed-folders.

Preferred:
  (gcp.storage-control/list-managed-folders {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/list-managed-folders <cmd>)
    (gcp.storage-control/list-managed-folders <request>)
  2 args:
    (gcp.storage-control/list-managed-folders <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ListManagedFolders — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ListManagedFolders} (opt), :request :gcp.storage.control.v2/ListManagedFoldersRequest (req)}
  <request> :gcp.storage.control.v2/ListManagedFoldersRequest — Request message for ListManagedFolders.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-managed-folders [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListManagedFolders {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListManagedFoldersRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListManagedFolders)
                (gcp.global/explain :gcp.storage-control.core/ListManagedFolders <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-managed-folders\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListManagedFolders (vec args))))

(defn list-rapid-caches
  "Invokes gcp.storage-control/list-rapid-caches.

Preferred:
  (gcp.storage-control/list-rapid-caches {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/list-rapid-caches <cmd>)
    (gcp.storage-control/list-rapid-caches <request>)
  2 args:
    (gcp.storage-control/list-rapid-caches <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ListRapidCaches — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ListRapidCaches} (opt), :request :gcp.storage.control.v2/ListRapidCachesRequest (req)}
  <request> :gcp.storage.control.v2/ListRapidCachesRequest — Request message for ListRapidCaches.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-rapid-caches [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListRapidCaches {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListRapidCachesRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListRapidCaches)
                (gcp.global/explain :gcp.storage-control.core/ListRapidCaches <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-rapid-caches\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListRapidCaches (vec args))))

(defn pause-anywhere-cache
  "Invokes gcp.storage-control/pause-anywhere-cache.

Preferred:
  (gcp.storage-control/pause-anywhere-cache {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/pause-anywhere-cache <cmd>)
    (gcp.storage-control/pause-anywhere-cache <request>)
  2 args:
    (gcp.storage-control/pause-anywhere-cache <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/PauseAnywhereCache — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/PauseAnywhereCache} (opt), :request :gcp.storage.control.v2/PauseAnywhereCacheRequest (req)}
  <request> :gcp.storage.control.v2/PauseAnywhereCacheRequest — Request message for PauseAnywhereCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'pause-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/PauseAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/PauseAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/PauseAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/PauseAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"pause-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->PauseAnywhereCache (vec args))))

(defn rename-folder-async
  "Invokes gcp.storage-control/rename-folder-async.

Preferred:
  (gcp.storage-control/rename-folder-async {:request {:destinationFolderId \"example\", :name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/rename-folder-async <cmd>)
    (gcp.storage-control/rename-folder-async <request>)
  2 args:
    (gcp.storage-control/rename-folder-async <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/RenameFolderAsync — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/RenameFolderAsync} (opt), :request :gcp.storage.control.v2/RenameFolderRequest (req)}
  <request> :gcp.storage.control.v2/RenameFolderRequest — Request message for RenameFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'rename-folder-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/RenameFolderAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RenameFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/RenameFolderAsync)
                (gcp.global/explain :gcp.storage-control.core/RenameFolderAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"rename-folder-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->RenameFolderAsync (vec args))))

(defn resume-anywhere-cache
  "Invokes gcp.storage-control/resume-anywhere-cache.

Preferred:
  (gcp.storage-control/resume-anywhere-cache {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/resume-anywhere-cache <cmd>)
    (gcp.storage-control/resume-anywhere-cache <request>)
  2 args:
    (gcp.storage-control/resume-anywhere-cache <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ResumeAnywhereCache — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ResumeAnywhereCache} (opt), :request :gcp.storage.control.v2/ResumeAnywhereCacheRequest (req)}
  <request> :gcp.storage.control.v2/ResumeAnywhereCacheRequest — Request message for ResumeAnywhereCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'resume-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ResumeAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ResumeAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ResumeAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/ResumeAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"resume-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ResumeAnywhereCache (vec args))))

(defn set-iam-policy
  "Invokes gcp.storage-control/set-iam-policy.

Arities:
  1 arg:
    (gcp.storage-control/set-iam-policy <cmd>)
    (gcp.storage-control/set-iam-policy <request>)
  2 args:
    (gcp.storage-control/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/SetIamPolicy — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/SetIamPolicy} (opt), :request \"not an instance of com.google.iam.v1.SetIamPolicyRequest\" (req)}
  <request> [:fn {:error/message \"not an instance of com.google.iam.v1.SetIamPolicyRequest\", :gcp/outer-type :scalar} (fn [v] (instance? com.google.iam.v1.SetIamPolicyRequest v))]

See Also:
  Validate:     (gcp.storage-control/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/SetIamPolicy {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/SetIamPolicy)
                (gcp.global/explain :gcp.storage-control.core/SetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->SetIamPolicy (vec args))))

(defn summarize-intelligence-findings
  "Invokes gcp.storage-control/summarize-intelligence-findings.

Preferred:
  (gcp.storage-control/summarize-intelligence-findings {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/summarize-intelligence-findings <cmd>)
    (gcp.storage-control/summarize-intelligence-findings <request>)
  2 args:
    (gcp.storage-control/summarize-intelligence-findings <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/SummarizeIntelligenceFindings — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/SummarizeIntelligenceFindings} (opt), :request :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest (req)}
  <request> :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest — Request message to summarize the intelligence findings for the specified scope (organization, folder or project).

See Also:
  Validate:     (gcp.storage-control/discover :validate 'summarize-intelligence-findings [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/SummarizeIntelligenceFindings {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/SummarizeIntelligenceFindings)
                (gcp.global/explain :gcp.storage-control.core/SummarizeIntelligenceFindings <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"summarize-intelligence-findings\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->SummarizeIntelligenceFindings (vec args))))

(defn test-iam-permissions
  "Invokes gcp.storage-control/test-iam-permissions.

Arities:
  1 arg:
    (gcp.storage-control/test-iam-permissions <cmd>)
    (gcp.storage-control/test-iam-permissions <request>)
  2 args:
    (gcp.storage-control/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/TestIamPermissions — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/TestIamPermissions} (opt), :request \"not an instance of com.google.iam.v1.TestIamPermissionsRequest\" (req)}
  <request> [:fn {:error/message \"not an instance of com.google.iam.v1.TestIamPermissionsRequest\", :gcp/outer-type :scalar} (fn [v] (instance? com.google.iam.v1.TestIamPermissionsRequest v))]

See Also:
  Validate:     (gcp.storage-control/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/TestIamPermissions {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/TestIamPermissions)
                (gcp.global/explain :gcp.storage-control.core/TestIamPermissions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"test-iam-permissions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->TestIamPermissions (vec args))))

(defn update-anywhere-cache-async
  "Invokes gcp.storage-control/update-anywhere-cache-async.

Arities:
  1 arg:
    (gcp.storage-control/update-anywhere-cache-async <cmd>)
    (gcp.storage-control/update-anywhere-cache-async <request>)
  2 args:
    (gcp.storage-control/update-anywhere-cache-async <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/UpdateAnywhereCacheAsync — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/UpdateAnywhereCacheAsync} (opt), :request :gcp.storage.control.v2/UpdateAnywhereCacheRequest (req)}
  <request> :gcp.storage.control.v2/UpdateAnywhereCacheRequest — Request message for UpdateAnywhereCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-anywhere-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateAnywhereCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateAnywhereCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/UpdateAnywhereCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-anywhere-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->UpdateAnywhereCacheAsync (vec args))))

(defn update-folder-intelligence-config
  "Invokes gcp.storage-control/update-folder-intelligence-config.

Arities:
  1 arg:
    (gcp.storage-control/update-folder-intelligence-config <cmd>)
    (gcp.storage-control/update-folder-intelligence-config <request>)
  2 args:
    (gcp.storage-control/update-folder-intelligence-config <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/UpdateFolderIntelligenceConfig — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/UpdateFolderIntelligenceConfig} (opt), :request :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest (req)}
  <request> :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest — Request message to update the `IntelligenceConfig` resource associated with your folder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-folder-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateFolderIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateFolderIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/UpdateFolderIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-folder-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->UpdateFolderIntelligenceConfig (vec args))))

(defn update-managed-folder
  "Invokes gcp.storage-control/update-managed-folder.

Arities:
  1 arg:
    (gcp.storage-control/update-managed-folder <cmd>)
    (gcp.storage-control/update-managed-folder <request>)
  2 args:
    (gcp.storage-control/update-managed-folder <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/UpdateManagedFolder — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/UpdateManagedFolder} (opt), :request :gcp.storage.control.v2/UpdateManagedFolderRequest (req)}
  <request> :gcp.storage.control.v2/UpdateManagedFolderRequest — Request message for UpdateManagedFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-managed-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateManagedFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateManagedFolder)
                (gcp.global/explain :gcp.storage-control.core/UpdateManagedFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-managed-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->UpdateManagedFolder (vec args))))

(defn update-organization-intelligence-config
  "Invokes gcp.storage-control/update-organization-intelligence-config.

Arities:
  1 arg:
    (gcp.storage-control/update-organization-intelligence-config <cmd>)
    (gcp.storage-control/update-organization-intelligence-config <request>)
  2 args:
    (gcp.storage-control/update-organization-intelligence-config <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig} (opt), :request :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest (req)}
  <request> :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest — Request message to update the `IntelligenceConfig` resource associated with your organization.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-organization-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-organization-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->UpdateOrganizationIntelligenceConfig (vec args))))

(defn update-project-intelligence-config
  "Invokes gcp.storage-control/update-project-intelligence-config.

Arities:
  1 arg:
    (gcp.storage-control/update-project-intelligence-config <cmd>)
    (gcp.storage-control/update-project-intelligence-config <request>)
  2 args:
    (gcp.storage-control/update-project-intelligence-config <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/UpdateProjectIntelligenceConfig — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/UpdateProjectIntelligenceConfig} (opt), :request :gcp.storage.control.v2/UpdateProjectIntelligenceConfigRequest (req)}
  <request> :gcp.storage.control.v2/UpdateProjectIntelligenceConfigRequest — Request message to update the `IntelligenceConfig` resource associated with your project.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-project-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateProjectIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateProjectIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateProjectIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/UpdateProjectIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-project-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->UpdateProjectIntelligenceConfig (vec args))))

(defn update-rapid-cache-async
  "Invokes gcp.storage-control/update-rapid-cache-async.

Arities:
  1 arg:
    (gcp.storage-control/update-rapid-cache-async <cmd>)
    (gcp.storage-control/update-rapid-cache-async <request>)
  2 args:
    (gcp.storage-control/update-rapid-cache-async <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/UpdateRapidCacheAsync — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/UpdateRapidCacheAsync} (opt), :request :gcp.storage.control.v2/UpdateRapidCacheRequest (req)}
  <request> :gcp.storage.control.v2/UpdateRapidCacheRequest — Request message for UpdateRapidCache.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-rapid-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateRapidCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateRapidCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateRapidCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/UpdateRapidCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-rapid-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->UpdateRapidCacheAsync (vec args))))

(defn view-object-full-context
  "Invokes gcp.storage-control/view-object-full-context.

Preferred:
  (gcp.storage-control/view-object-full-context {:request {:contextKey \"example\", :name \"example\"}})

Arities:
  1 arg:
    (gcp.storage-control/view-object-full-context <cmd>)
    (gcp.storage-control/view-object-full-context <request>)
  2 args:
    (gcp.storage-control/view-object-full-context <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/ViewObjectFullContext — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/ViewObjectFullContext} (opt), :request :gcp.storage.control.v2/ViewObjectFullContextRequest (req)}
  <request> :gcp.storage.control.v2/ViewObjectFullContextRequest — Request message for ViewObjectFullContext.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'view-object-full-context [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ViewObjectFullContext {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ViewObjectFullContextRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ViewObjectFullContext)
                (gcp.global/explain :gcp.storage-control.core/ViewObjectFullContext <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"view-object-full-context\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ViewObjectFullContext (vec args))))
