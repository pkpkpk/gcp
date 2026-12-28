;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage-control
  {:gcp.dev/facade-hash "071a8044-1e08-5f74-8bd7-8b06895b43d3"}
  (:require
   [gcp.storage-control.core :as core]
   [gcp.global :as g]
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
  "Asynchronously creates an Anywhere Cache instance for a Cloud Storage bucket, returning a wrapped OperationFuture that yields the created cache as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.storage-control/create-anywhere-cache-async {:request {:parent \"projects/my-project/buckets/my-bucket\" :anywhereCache {:admissionPolicy \"admit-on-first-miss\"}}})
  (gcp.storage-control/create-anywhere-cache-async nil {:parent \"projects/my-project/buckets/my-bucket\" :anywhereCache {:admissionPolicy \"admit-on-first-miss\"}})

Pitfalls:
  - Requires nested maps with exact camelCase EDN keys such as `:anywhereCache`, `:parent`, and `:admissionPolicy`.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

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

Returns:
  wrapped OperationFuture (@fut -> :gcp.storage.control.v2/AnywhereCache; g/operation-metadata -> :gcp.storage.control.v2/CreateAnywhereCacheMetadata).

Examples:
  (comment
    ;; Asynchronously create an Anywhere Cache instance using the single-arg cmd map
    (let [fut (gcp.storage-control/create-anywhere-cache-async
                {:request {:parent \"projects/my-project/buckets/my-bucket\"
                           :anywhereCache {:admissionPolicy \"admit-on-first-miss\"}}})]
      ;; dereference wrapped OperationFuture for EDN result
      @fut))

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-anywhere-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateAnywhereCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/AnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateAnywhereCacheMetadata {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateAnywhereCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/CreateAnywhereCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-anywhere-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/CreateAnywhereCacheAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateAnywhereCacheAsync-command)
                    (core/execute! (core/->CreateAnywhereCacheAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateAnywhereCacheAsync-command)
                    (core/execute! (core/->CreateAnywhereCacheAsync [client request])))))

(defn create-folder
  "Creates a new folder in a Google Cloud Storage bucket with hierarchical namespace enabled.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage-control/create-folder {:parent \"projects/my-project/buckets/my-hns-bucket\" :folder {} :folderId \"books/biographies/\"})
  (gcp.storage-control/create-folder nil {:parent \"projects/my-project/buckets/my-hns-bucket\" :folder {} :folderId \"books/scifi/\"})

Pitfalls:
  - Only works on buckets with hierarchical namespace enabled.
  - The :folderId field must end with a trailing slash (e.g. \"books/biographies/\").
  - Do not set name or parent inside the nested :folder map; specify them via top-level :parent and :folderId.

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

Returns:
  :gcp.storage.control.v2/Folder.

Examples:
  ;; Create a folder in a hierarchical namespace bucket
  (gcp.storage-control/create-folder
   {:parent \"projects/my-project/buckets/my-hns-bucket\"
    :folder {}
    :folderId \"books/biographies/\"})
  ;; => {:name \"projects/my-project/buckets/my-hns-bucket/folders/books/biographies/\", :metageneration 1}
  ;; Create nested missing ancestor folders atomically using recursive mode
  (gcp.storage-control/create-folder
   {:endpoint \"storage.googleapis.com:443\"}
   {:parent \"projects/my-project/buckets/my-hns-bucket\"
    :folder {}
    :folderId \"books/scifi/dune/\"
    :recursive true})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateFolderRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/Folder {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateFolder)
                (gcp.global/explain :gcp.storage-control.core/CreateFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/CreateFolder}
  ([cmd]
   (g/check-return! (:returns core/CreateFolder-command)
                    (core/execute! (core/->CreateFolder [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateFolder-command)
                    (core/execute! (core/->CreateFolder [client request])))))

(defn create-managed-folder
  "Creates a new managed folder within a Cloud Storage bucket.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage-control/create-managed-folder {:request {:parent \"projects/_/buckets/my-bucket\" :managedFolderId \"my-folder/\" :managedFolder {}}})
  (gcp.storage-control/create-managed-folder nil {:parent \"projects/_/buckets/my-bucket\" :managedFolderId \"my-folder/\" :managedFolder {}})

Pitfalls:
  - Do not set name or parent fields inside the `:managedFolder` map; specify them via top-level `:parent` and `:managedFolderId` instead.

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

Returns:
  :gcp.storage.control.v2/ManagedFolder.

Examples:
  ;; Create a managed folder using a direct request map
  (gcp.storage-control/create-managed-folder {:parent \"projects/_/buckets/my-bucket\"
                                              :managedFolderId \"my-folder/\"
                                              :managedFolder {}})
  \\n
  ;; Create a managed folder using explicit client and request maps
  (gcp.storage-control/create-managed-folder nil {:parent \"projects/_/buckets/my-bucket\"
                                                  :managedFolderId \"my-folder/\"
                                                  :managedFolder {}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-managed-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateManagedFolderRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ManagedFolder {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateManagedFolder)
                (gcp.global/explain :gcp.storage-control.core/CreateManagedFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-managed-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/CreateManagedFolder}
  ([cmd]
   (g/check-return! (:returns core/CreateManagedFolder-command)
                    (core/execute! (core/->CreateManagedFolder [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateManagedFolder-command)
                    (core/execute! (core/->CreateManagedFolder [client request])))))

(defn create-rapid-cache-async
  "Creates a Rapid Cache instance asynchronously, returning a wrapped OperationFuture that yields the created cache as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.storage-control/create-rapid-cache-async {:request {:parent \"projects/my-project/buckets/my-bucket\" :rapidCache {:cacheType \"rapid-cache\"}}})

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

Returns:
  wrapped OperationFuture (@fut -> :gcp.storage.control.v2/RapidCache; g/operation-metadata -> :gcp.storage.control.v2/CreateRapidCacheMetadata).

Examples:
  ;; Create a rapid cache asynchronously
  (gcp.storage-control/create-rapid-cache-async {:request {:parent \"projects/my-project/buckets/my-bucket\" :rapidCache {:cacheType \"rapid-cache\"}}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'create-rapid-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/CreateRapidCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateRapidCacheMetadata {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/CreateRapidCacheRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RapidCache {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/CreateRapidCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/CreateRapidCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-rapid-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/CreateRapidCacheAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateRapidCacheAsync-command)
                    (core/execute! (core/->CreateRapidCacheAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateRapidCacheAsync-command)
                    (core/execute! (core/->CreateRapidCacheAsync [client request])))))

(defn delete-folder
  "Permanently deletes an empty folder in a hierarchical namespace enabled bucket.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage-control/delete-folder {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"})
  (gcp.storage-control/delete-folder nil {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"})

Pitfalls:
  - The folder must be empty before deletion; attempting to delete a non-empty folder will fail.
  - This operation is only supported on buckets with hierarchical namespace enabled.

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

Returns:
  nil.

Examples:
  ;; Delete an empty folder using request map
  (gcp.storage-control/delete-folder {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"})
  ;; Delete an empty folder conditionally using metageneration precondition
  (gcp.storage-control/delete-folder nil {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\" :ifMetagenerationMatch 1})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/DeleteFolder}
  ([cmd]
   (g/check-return! (:returns core/DeleteFolder-command)
                    (core/execute! (core/->DeleteFolder [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteFolder-command)
                    (core/execute! (core/->DeleteFolder [client request])))))

(defn delete-folder-recursive-async
  "Deletes a folder recursively, returning a wrapped OperationFuture (@fut yields nil). This operation is only applicable to a hierarchical namespace enabled bucket.

Semantics: Async · Destructive

Preferred:
  (gcp.storage-control/delete-folder-recursive-async {:request {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"}})

Pitfalls:
  - Only applicable to buckets with hierarchical namespace enabled.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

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

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.storage.control.v2/DeleteFolderRecursiveMetadata).

Examples:
  ;; Delete a folder recursively with metageneration conditions
  (gcp.storage-control/delete-folder-recursive-async {:request {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\" :ifMetagenerationMatch 1043427781}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'delete-folder-recursive-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DeleteFolderRecursiveAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DeleteFolderRecursiveMetadata {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DeleteFolderRecursiveRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DeleteFolderRecursiveAsync)
                (gcp.global/explain :gcp.storage-control.core/DeleteFolderRecursiveAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-folder-recursive-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/DeleteFolderRecursiveAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteFolderRecursiveAsync-command)
                    (core/execute! (core/->DeleteFolderRecursiveAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteFolderRecursiveAsync-command)
                    (core/execute! (core/->DeleteFolderRecursiveAsync [client request])))))

(defn delete-managed-folder
  "Permanently deletes a managed folder from a Storage bucket.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage-control/delete-managed-folder {:name \"projects/my-project/buckets/my-bucket/managedFolders/my-folder\"})
  (gcp.storage-control/delete-managed-folder nil {:name \"projects/my-project/buckets/my-bucket/managedFolders/my-folder\", :allowNonEmpty true})

Pitfalls:
  - Deleting a non-empty managed folder requires setting `:allowNonEmpty true` and holding `storage.managedFolders.setIamPolicy` permission.
  - This operation is permanent and cannot be undone.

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

Returns:
  nil.

Examples:
  ;; Permanently delete an empty managed folder
  (gcp.storage-control/delete-managed-folder
    {:name \"projects/my-project/buckets/my-bucket/managedFolders/my-folder\"})
  ;; => nil
  ;; Delete a managed folder including non-empty child managed folders/objects
  (gcp.storage-control/delete-managed-folder
    nil
    {:name \"projects/my-project/buckets/my-bucket/managedFolders/my-folder\"
     :allowNonEmpty true})
  ;; => nil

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/DeleteManagedFolder}
  ([cmd]
   (g/check-return! (:returns core/DeleteManagedFolder-command)
                    (core/execute! (core/->DeleteManagedFolder [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteManagedFolder-command)
                    (core/execute! (core/->DeleteManagedFolder [client request])))))

(defn disable-anywhere-cache
  "Disables an Anywhere Cache instance, making it read-only. A disabled cache can be resumed or will be automatically deleted after remaining disabled for one hour.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage-control/disable-anywhere-cache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})
  (gcp.storage-control/disable-anywhere-cache nil {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})

Pitfalls:
  - Disabled Anywhere Cache instances are automatically deleted if left in a disabled state for at least one hour.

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

Returns:
  :gcp.storage.control.v2/AnywhereCache.

Examples:
  ;; Disable an Anywhere Cache instance by resource name
  (gcp.storage-control/disable-anywhere-cache
    {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'disable-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DisableAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/AnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DisableAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DisableAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/DisableAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"disable-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/DisableAnywhereCache}
  ([cmd]
   (g/check-return! (:returns core/DisableAnywhereCache-command)
                    (core/execute! (core/->DisableAnywhereCache [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DisableAnywhereCache-command)
                    (core/execute! (core/->DisableAnywhereCache [client request])))))

(defn disable-rapid-cache-async
  "Disables a Rapid Cache instance asynchronously, returning a wrapped OperationFuture that yields the updated cache as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.storage-control/disable-rapid-cache-async {:name \"projects/my-project/buckets/my-bucket/rapidCaches/my-cache\"})
  (gcp.storage-control/disable-rapid-cache-async nil {:name \"projects/my-project/buckets/my-bucket/rapidCaches/my-cache\"})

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

Returns:
  wrapped OperationFuture (@fut -> :gcp.storage.control.v2/RapidCache; g/operation-metadata -> :gcp.storage.control.v2/DisableRapidCacheMetadata).

Examples:
  ;; Disable a Rapid Cache instance asynchronously
     (gcp.storage-control/disable-rapid-cache-async
       {:name \"projects/my-project/buckets/my-bucket/rapidCaches/my-cache\"
        :requestId \"req-123\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'disable-rapid-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/DisableRapidCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DisableRapidCacheMetadata {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/DisableRapidCacheRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RapidCache {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/DisableRapidCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/DisableRapidCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"disable-rapid-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/DisableRapidCacheAsync}
  ([cmd]
   (g/check-return! (:returns core/DisableRapidCacheAsync-command)
                    (core/execute! (core/->DisableRapidCacheAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DisableRapidCacheAsync-command)
                    (core/execute! (core/->DisableRapidCacheAsync [client request])))))

(defn get-anywhere-cache
  "Gets an Anywhere Cache instance for a Cloud Storage bucket.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-anywhere-cache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})
  (gcp.storage-control/get-anywhere-cache nil {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})

Pitfalls:
  - The name field must strictly follow the format `projects/{project}/buckets/{bucket}/anywhereCaches/{anywhere_cache}`.
  - Throws an exception if the specified Anywhere Cache instance is not found (does not return nil on 404).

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

Returns:
  :gcp.storage.control.v2/AnywhereCache.

Examples:
  ;; Get an Anywhere Cache instance by resource name
  (gcp.storage-control/get-anywhere-cache
    {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})
  ;; Get an Anywhere Cache instance with custom client settings and requestId
  (gcp.storage-control/get-anywhere-cache
    {:endpoint \"storage.googleapis.com:443\"}
    {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"
     :requestId \"req-123\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/AnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/GetAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetAnywhereCache}
  ([cmd]
   (g/check-return! (:returns core/GetAnywhereCache-command)
                    (core/execute! (core/->GetAnywhereCache [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetAnywhereCache-command)
                    (core/execute! (core/->GetAnywhereCache [client request])))))

(defn get-folder
  "Returns metadata for the specified folder in a hierarchical namespace enabled bucket.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-folder {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"})
  (gcp.storage-control/get-folder nil {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"})

Pitfalls:
  - Only applicable to buckets with hierarchical namespace enabled.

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

Returns:
  :gcp.storage.control.v2/Folder.

Examples:
  ;; Fetch folder metadata by folder resource name
  (gcp.storage-control/get-folder {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"})
  ;; Get folder metadata using a command map with client options
  (gcp.storage-control/get-folder {:client {:quotaProjectId \"my-project\"}, :request {:name \"projects/my-project/buckets/my-bucket/folders/my-folder\"}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/Folder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetFolder)
                (gcp.global/explain :gcp.storage-control.core/GetFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetFolder}
  ([cmd]
   (g/check-return! (:returns core/GetFolder-command)
                    (core/execute! (core/->GetFolder [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetFolder-command)
                    (core/execute! (core/->GetFolder [client request])))))

(defn get-folder-intelligence-config
  "Gets the folder-scoped singleton `IntelligenceConfig` resource associated with a Google Cloud Storage folder.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-folder-intelligence-config {:name \"folders/123456789/locations/global/intelligenceConfig\"})
  (gcp.storage-control/get-folder-intelligence-config nil {:name \"folders/123456789/locations/global/intelligenceConfig\"})

Pitfalls:
  - The `:name` parameter must strictly follow the format `folders/{id}/locations/global/intelligenceConfig`.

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

Returns:
  :gcp.storage.control.v2/IntelligenceConfig.

Examples:
  ;; Retrieve the intelligence config for a folder by resource name
  (gcp.storage-control/get-folder-intelligence-config
    {:name \"folders/123456789/locations/global/intelligenceConfig\"})
  ;; Retrieve using a command map
  (gcp.storage-control/get-folder-intelligence-config
    {:request {:name \"folders/123456789/locations/global/intelligenceConfig\"}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-folder-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetFolderIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceConfig {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetFolderIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/GetFolderIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-folder-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetFolderIntelligenceConfig}
  ([cmd]
   (g/check-return! (:returns core/GetFolderIntelligenceConfig-command)
                    (core/execute! (core/->GetFolderIntelligenceConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetFolderIntelligenceConfig-command)
                    (core/execute! (core/->GetFolderIntelligenceConfig [client request])))))

(defn get-iam-policy
  "Gets the IAM policy for a specified Google Cloud Storage bucket or managed folder.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-iam-policy {:resource \"projects/_/buckets/my-bucket\"})
  (gcp.storage-control/get-iam-policy nil {:resource \"projects/_/buckets/my-bucket\"})

Pitfalls:
  - The resource field must be formatted as 'projects/_/buckets/{bucket}' for buckets or 'projects/_/buckets/{bucket}/managedFolders/{managedFolder}' for managed folders.

Arities:
  1 arg:
    (gcp.storage-control/get-iam-policy <cmd>)
    (gcp.storage-control/get-iam-policy <request>)
  2 args:
    (gcp.storage-control/get-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/GetIamPolicy — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy for a storage bucket using the default client
  (gcp.storage-control/get-iam-policy {:resource \"projects/_/buckets/my-bucket\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/GetIamPolicy {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetIamPolicy)
                (gcp.global/explain :gcp.storage-control.core/GetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn get-intelligence-finding
  "Gets an IntelligenceFinding resource associated with a project and location.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-intelligence-finding {:name \"projects/my-project/locations/us-central1/intelligenceFindings/finding-123\"})
  (gcp.storage-control/get-intelligence-finding nil {:name \"projects/my-project/locations/us-central1/intelligenceFindings/finding-123\"})

Pitfalls:
  - Resource name must follow the pattern `projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}`.
  - Throws API exceptions if the resource is not found rather than returning nil.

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

Returns:
  :gcp.storage.control.v2/IntelligenceFinding.

Examples:
  ;; Fetch an intelligence finding resource using a request map
  (gcp.storage-control/get-intelligence-finding
   {:name \"projects/my-project/locations/us-central1/intelligenceFindings/finding-123\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-intelligence-finding [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetIntelligenceFinding {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetIntelligenceFindingRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceFinding {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetIntelligenceFinding)
                (gcp.global/explain :gcp.storage-control.core/GetIntelligenceFinding <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-intelligence-finding\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetIntelligenceFinding}
  ([cmd]
   (g/check-return! (:returns core/GetIntelligenceFinding-command)
                    (core/execute! (core/->GetIntelligenceFinding [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIntelligenceFinding-command)
                    (core/execute! (core/->GetIntelligenceFinding [client request])))))

(defn get-intelligence-finding-revision
  "Gets an IntelligenceFindingRevision resource associated with a project and location.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-intelligence-finding-revision {:name \"projects/my-project/locations/us-central1/intelligenceFindings/my-finding/revisions/rev1\"})
  (gcp.storage-control/get-intelligence-finding-revision {:request {:name \"projects/my-project/locations/us-central1/intelligenceFindings/my-finding/revisions/rev1\"}})

Pitfalls:
  - Throws an exception if the intelligence finding revision does not exist rather than returning nil.
  - Resource name must follow the format `projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}/revisions/{revision}`.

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

Returns:
  :gcp.storage.control.v2/IntelligenceFindingRevision.

Examples:
  ;; Retrieve an IntelligenceFindingRevision resource by name
  (gcp.storage-control/get-intelligence-finding-revision
   {:name \"projects/my-project/locations/us-central1/intelligenceFindings/my-finding/revisions/rev1\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-intelligence-finding-revision [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetIntelligenceFindingRevision {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceFindingRevision {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetIntelligenceFindingRevision)
                (gcp.global/explain :gcp.storage-control.core/GetIntelligenceFindingRevision <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-intelligence-finding-revision\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetIntelligenceFindingRevision}
  ([cmd]
   (g/check-return! (:returns core/GetIntelligenceFindingRevision-command)
                    (core/execute! (core/->GetIntelligenceFindingRevision [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIntelligenceFindingRevision-command)
                    (core/execute! (core/->GetIntelligenceFindingRevision [client request])))))

(defn get-managed-folder
  "Returns metadata for the specified managed folder.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-managed-folder {:name \"projects/my-project/buckets/my-bucket/managedFolders/my-folder\"})
  (gcp.storage-control/get-managed-folder nil {:name \"projects/my-project/buckets/my-bucket/managedFolders/my-folder\"})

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

Returns:
  :gcp.storage.control.v2/ManagedFolder.

Examples:
  ;; Get managed folder metadata with conditional metageneration checks
  (gcp.storage-control/get-managed-folder
    {:name \"projects/my-project/buckets/my-bucket/managedFolders/my-folder\"
     :ifMetagenerationMatch 1043427781
     :ifMetagenerationNotMatch 1025430873
     :requestId \"requestId693933066\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-managed-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetManagedFolderRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ManagedFolder {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetManagedFolder)
                (gcp.global/explain :gcp.storage-control.core/GetManagedFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-managed-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetManagedFolder}
  ([cmd]
   (g/check-return! (:returns core/GetManagedFolder-command)
                    (core/execute! (core/->GetManagedFolder [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetManagedFolder-command)
                    (core/execute! (core/->GetManagedFolder [client request])))))

(defn get-organization-intelligence-config
  "Returns the Organization scoped singleton IntelligenceConfig resource.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-organization-intelligence-config {:request {:name \"organizations/123456/locations/global/intelligenceConfig\"}})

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

Returns:
  :gcp.storage.control.v2/IntelligenceConfig.

Examples:
  (gcp.storage-control/get-organization-intelligence-config {:request {:name \"organizations/123456/locations/global/intelligenceConfig\"}})
  ;; => {:name \"organizations/123456/locations/global/intelligenceConfig\"}

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-organization-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetOrganizationIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceConfig {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetOrganizationIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/GetOrganizationIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-organization-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetOrganizationIntelligenceConfig}
  ([cmd]
   (g/check-return! (:returns core/GetOrganizationIntelligenceConfig-command)
                    (core/execute! (core/->GetOrganizationIntelligenceConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetOrganizationIntelligenceConfig-command)
                    (core/execute! (core/->GetOrganizationIntelligenceConfig [client request])))))

(defn get-project-intelligence-config
  "Returns the project-scoped singleton IntelligenceConfig resource.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-project-intelligence-config {:name \"projects/my-project/locations/global/intelligenceConfig\"})
  (gcp.storage-control/get-project-intelligence-config nil {:name \"projects/my-project/locations/global/intelligenceConfig\"})

Pitfalls:
  - Throws an exception if the resource is not found or required permissions are missing.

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

Returns:
  :gcp.storage.control.v2/IntelligenceConfig.

Examples:
  ;; Fetch the IntelligenceConfig resource for a project
  (gcp.storage-control/get-project-intelligence-config
    {:name \"projects/my-project/locations/global/intelligenceConfig\"})
  ;; Fetch using explicit client (nil uses default) and request map
  (gcp.storage-control/get-project-intelligence-config
    nil
    {:name \"projects/my-project/locations/global/intelligenceConfig\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-project-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetProjectIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceConfig {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetProjectIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/GetProjectIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-project-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetProjectIntelligenceConfig}
  ([cmd]
   (g/check-return! (:returns core/GetProjectIntelligenceConfig-command)
                    (core/execute! (core/->GetProjectIntelligenceConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetProjectIntelligenceConfig-command)
                    (core/execute! (core/->GetProjectIntelligenceConfig [client request])))))

(defn get-rapid-cache
  "Gets details for a Storage Control Rapid Cache instance.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-rapid-cache {:name \"projects/my-project/buckets/my-bucket/rapidCaches/my-cache\"})
  (gcp.storage-control/get-rapid-cache nil {:name \"projects/my-project/buckets/my-bucket/rapidCaches/my-cache\", :requestId \"req-123\"})

Pitfalls:
  - Requires resource name in format `projects/{project}/buckets/{bucket}/rapidCaches/{rapid_cache}`.
  - Throws an exception if the specified Rapid Cache does not exist.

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

Returns:
  :gcp.storage.control.v2/RapidCache.

Examples:
  ;; Get Rapid Cache details by resource name
  (gcp.storage-control/get-rapid-cache
    {:name \"projects/my-project/buckets/my-bucket/rapidCaches/my-cache\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-rapid-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetRapidCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetRapidCacheRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RapidCache {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetRapidCache)
                (gcp.global/explain :gcp.storage-control.core/GetRapidCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-rapid-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetRapidCache}
  ([cmd]
   (g/check-return! (:returns core/GetRapidCache-command)
                    (core/execute! (core/->GetRapidCache [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetRapidCache-command)
                    (core/execute! (core/->GetRapidCache [client request])))))

(defn get-storage-layout
  "Returns the storage layout configuration for a specified Cloud Storage bucket.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/get-storage-layout {:name \"projects/my-project/buckets/my-bucket/storageLayout\"})
  (gcp.storage-control/get-storage-layout nil {:name \"projects/my-project/buckets/my-bucket/storageLayout\"})

Pitfalls:
  - The name field must follow the exact resource format `projects/{project}/buckets/{bucket}/storageLayout`.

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

Returns:
  :gcp.storage.control.v2/StorageLayout.

Examples:
  ;; Fetch storage layout configuration for a bucket
  (gcp.storage-control/get-storage-layout
    {:name \"projects/my-project/buckets/my-bucket/storageLayout\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'get-storage-layout [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/GetStorageLayout {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/GetStorageLayoutRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/StorageLayout {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/GetStorageLayout)
                (gcp.global/explain :gcp.storage-control.core/GetStorageLayout <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-storage-layout\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/GetStorageLayout}
  ([cmd]
   (g/check-return! (:returns core/GetStorageLayout-command)
                    (core/execute! (core/->GetStorageLayout [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetStorageLayout-command)
                    (core/execute! (core/->GetStorageLayout [client request])))))

(defn list-anywhere-caches
  "Lists Anywhere Cache instances for a given bucket.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage-control/list-anywhere-caches {:parent \"projects/_/buckets/my-bucket\"})
  (gcp.storage-control/list-anywhere-caches nil {:parent \"projects/_/buckets/my-bucket\"})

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

Returns:
  lazy-seq of :gcp.storage.control.v2/AnywhereCache.

Examples:
  ;; List Anywhere Caches for a bucket with a page size limit
  (gcp.storage-control/list-anywhere-caches {:parent \"projects/_/buckets/my-bucket\" :pageSize 50})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-anywhere-caches [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListAnywhereCaches {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/AnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListAnywhereCachesRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListAnywhereCaches)
                (gcp.global/explain :gcp.storage-control.core/ListAnywhereCaches <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-anywhere-caches\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ListAnywhereCaches}
  ([cmd]
   (g/check-return! (:returns core/ListAnywhereCaches-command)
                    (core/execute! (core/->ListAnywhereCaches [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListAnywhereCaches-command)
                    (core/execute! (core/->ListAnywhereCaches [client request])))))

(defn list-folders
  "Retrieves a list of folders within a hierarchical namespace-enabled bucket.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage-control/list-folders {:request {:parent \"projects/_/buckets/my-bucket\"}})

Pitfalls:
  - Only applicable to buckets with hierarchical namespaces enabled.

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

Returns:
  lazy-seq of :gcp.storage.control.v2/Folder.

Examples:
  ;; List folders in a hierarchical namespace bucket with a prefix
  (gcp.storage-control/list-folders {:request {:parent \"projects/_/buckets/my-bucket\" :prefix \"folder-prefix/\"}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-folders [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListFolders {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/Folder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListFoldersRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListFolders)
                (gcp.global/explain :gcp.storage-control.core/ListFolders <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-folders\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ListFolders}
  ([cmd]
   (g/check-return! (:returns core/ListFolders-command)
                    (core/execute! (core/->ListFolders [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListFolders-command)
                    (core/execute! (core/->ListFolders [client request])))))

(defn list-intelligence-finding-revisions
  "Lists all revisions of an IntelligenceFinding resource.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage-control/list-intelligence-finding-revisions {:parent \"projects/my-project/locations/us-central1/intelligenceFindings/my-finding\"})
  (gcp.storage-control/list-intelligence-finding-revisions {:request {:parent \"projects/my-project/locations/us-central1/intelligenceFindings/my-finding\" :pageSize 50}})

Pitfalls:
  - The `:parent` field must strictly follow the format `projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}`.
  - Pagination requires passing `:pageToken` from the previous response to fetch subsequent pages.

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

Returns:
  lazy-seq of :gcp.storage.control.v2/IntelligenceFindingRevision.

Examples:
  ;; List intelligence finding revisions with page size limit
  (gcp.storage-control/list-intelligence-finding-revisions
    {:parent \"projects/my-project/locations/us-central1/intelligenceFindings/my-finding\"
     :pageSize 50})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-intelligence-finding-revisions [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListIntelligenceFindingRevisions {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceFindingRevision {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListIntelligenceFindingRevisionsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListIntelligenceFindingRevisions)
                (gcp.global/explain :gcp.storage-control.core/ListIntelligenceFindingRevisions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-intelligence-finding-revisions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ListIntelligenceFindingRevisions}
  ([cmd]
   (g/check-return! (:returns core/ListIntelligenceFindingRevisions-command)
                    (core/execute! (core/->ListIntelligenceFindingRevisions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListIntelligenceFindingRevisions-command)
                    (core/execute! (core/->ListIntelligenceFindingRevisions [client request])))))

(defn list-intelligence-findings
  "Lists the IntelligenceFinding resources associated with a specified project and location.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage-control/list-intelligence-findings {:parent \"projects/my-project/locations/global\"})
  (gcp.storage-control/list-intelligence-findings nil {:parent \"projects/my-project/locations/global\", :pageSize 50})

Pitfalls:
  - Returns a lazy sequence of IntelligenceFinding maps that automatically paginates across pages.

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

Returns:
  lazy-seq of :gcp.storage.control.v2/IntelligenceFinding.

Examples:
  ;; List intelligence findings for a location in a project using a request map
  (gcp.storage-control/list-intelligence-findings {:parent \"projects/my-project/locations/global\"})
  ;; List intelligence findings with filtering and pagination using default client
  (gcp.storage-control/list-intelligence-findings nil {:parent \"projects/my-project/locations/global\"
                                                        :filter \"type = \\\"EXACT\\\"\"
                                                        :pageSize 50})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-intelligence-findings [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListIntelligenceFindings {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceFinding {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListIntelligenceFindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListIntelligenceFindings)
                (gcp.global/explain :gcp.storage-control.core/ListIntelligenceFindings <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-intelligence-findings\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ListIntelligenceFindings}
  ([cmd]
   (g/check-return! (:returns core/ListIntelligenceFindings-command)
                    (core/execute! (core/->ListIntelligenceFindings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListIntelligenceFindings-command)
                    (core/execute! (core/->ListIntelligenceFindings [client request])))))

(defn list-managed-folders
  "Retrieves a list of managed folders for a specified Google Cloud Storage bucket.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage-control/list-managed-folders {:parent \"projects/_/buckets/my-bucket\"})
  (gcp.storage-control/list-managed-folders nil {:parent \"projects/_/buckets/my-bucket\", :pageSize 100})

Pitfalls:
  - The parent field must be a valid bucket resource name (e.g., 'projects/_/buckets/my-bucket').
  - Request map keys must use camelCase.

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

Returns:
  lazy-seq of :gcp.storage.control.v2/ManagedFolder.

Examples:
  ;; List managed folders in a bucket
  (gcp.storage-control/list-managed-folders {:parent \"projects/_/buckets/my-bucket\"})
  ;; List managed folders matching a prefix with an explicit client
  (gcp.storage-control/list-managed-folders nil {:parent \"projects/_/buckets/my-bucket\", :prefix \"docs/\", :pageSize 50})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-managed-folders [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListManagedFolders {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListManagedFoldersRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ManagedFolder {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListManagedFolders)
                (gcp.global/explain :gcp.storage-control.core/ListManagedFolders <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-managed-folders\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ListManagedFolders}
  ([cmd]
   (g/check-return! (:returns core/ListManagedFolders-command)
                    (core/execute! (core/->ListManagedFolders [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListManagedFolders-command)
                    (core/execute! (core/->ListManagedFolders [client request])))))

(defn list-rapid-caches
  "Lists Rapid Cache instances for a specified Google Cloud Storage bucket.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage-control/list-rapid-caches {:parent \"projects/my-project/buckets/my-bucket\"})
  (gcp.storage-control/list-rapid-caches nil {:parent \"projects/my-project/buckets/my-bucket\"})

Pitfalls:
  - Use camelCase keys for request fields (:parent, :pageSize, :pageToken, :requestId).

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

Returns:
  lazy-seq of :gcp.storage.control.v2/RapidCache.

Examples:
  ;; List rapid caches for a bucket using default client
  (gcp.storage-control/list-rapid-caches {:parent \"projects/my-project/buckets/my-bucket\"})
  ;; List rapid caches with a specific page size
  (gcp.storage-control/list-rapid-caches {:parent \"projects/my-project/buckets/my-bucket\"
                                           :pageSize 50})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'list-rapid-caches [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ListRapidCaches {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ListRapidCachesRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RapidCache {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ListRapidCaches)
                (gcp.global/explain :gcp.storage-control.core/ListRapidCaches <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-rapid-caches\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ListRapidCaches}
  ([cmd]
   (g/check-return! (:returns core/ListRapidCaches-command)
                    (core/execute! (core/->ListRapidCaches [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListRapidCaches-command)
                    (core/execute! (core/->ListRapidCaches [client request])))))

(defn pause-anywhere-cache
  "Pauses an Anywhere Cache instance in Google Cloud Storage Control.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage-control/pause-anywhere-cache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})
  (gcp.storage-control/pause-anywhere-cache nil {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})

Pitfalls:
  - Resource name must follow the pattern `projects/{project}/buckets/{bucket}/anywhereCaches/{anywhere_cache}`.
  - Pass `requestId` if request idempotency is required.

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

Returns:
  :gcp.storage.control.v2/AnywhereCache.

Examples:
  ;; Pause an Anywhere Cache instance by resource name
  (gcp.storage-control/pause-anywhere-cache
    {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'pause-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/PauseAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/AnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/PauseAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/PauseAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/PauseAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"pause-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/PauseAnywhereCache}
  ([cmd]
   (g/check-return! (:returns core/PauseAnywhereCache-command)
                    (core/execute! (core/->PauseAnywhereCache [cmd]))))
  ([client request]
   (g/check-return! (:returns core/PauseAnywhereCache-command)
                    (core/execute! (core/->PauseAnywhereCache [client request])))))

(defn rename-folder-async
  "Asynchronously renames a source folder to a destination folder in a hierarchical namespace enabled bucket, returning a wrapped OperationFuture that yields the renamed folder as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.storage-control/rename-folder-async {:name \"projects/my-project/buckets/my-bucket/folders/source-folder\" :destinationFolderId \"destination-folder\"})
  (gcp.storage-control/rename-folder-async nil {:name \"projects/my-project/buckets/my-bucket/folders/source-folder\" :destinationFolderId \"destination-folder\"})

Pitfalls:
  - Only applicable to buckets with hierarchical namespace enabled.
  - Source and destination folders are locked until the long-running operation completes.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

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

Returns:
  wrapped OperationFuture (@fut -> :gcp.storage.control.v2/Folder; g/operation-metadata -> :gcp.storage.control.v2/RenameFolderMetadata).

Examples:
  ;; Initiate an asynchronous folder rename operation
  (gcp.storage-control/rename-folder-async {:name \"projects/my-project/buckets/my-bucket/folders/old-folder\" :destinationFolderId \"new-folder\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'rename-folder-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/RenameFolderAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/Folder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RenameFolderMetadata {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RenameFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/RenameFolderAsync)
                (gcp.global/explain :gcp.storage-control.core/RenameFolderAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"rename-folder-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/RenameFolderAsync}
  ([cmd]
   (g/check-return! (:returns core/RenameFolderAsync-command)
                    (core/execute! (core/->RenameFolderAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/RenameFolderAsync-command)
                    (core/execute! (core/->RenameFolderAsync [client request])))))

(defn resume-anywhere-cache
  "Resumes a disabled or paused Anywhere Cache instance for a Cloud Storage bucket.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage-control/resume-anywhere-cache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})
  (gcp.storage-control/resume-anywhere-cache nil {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})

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

Returns:
  :gcp.storage.control.v2/AnywhereCache.

Examples:
  ;; Resume a paused Anywhere Cache instance
  (gcp.storage-control/resume-anywhere-cache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'resume-anywhere-cache [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ResumeAnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/AnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ResumeAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ResumeAnywhereCache)
                (gcp.global/explain :gcp.storage-control.core/ResumeAnywhereCache <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"resume-anywhere-cache\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ResumeAnywhereCache}
  ([cmd]
   (g/check-return! (:returns core/ResumeAnywhereCache-command)
                    (core/execute! (core/->ResumeAnywhereCache [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ResumeAnywhereCache-command)
                    (core/execute! (core/->ResumeAnywhereCache [client request])))))

(defn set-iam-policy
  "Updates the IAM policy for a specified Cloud Storage bucket or managed folder.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.storage-control/set-iam-policy {:resource \"projects/_/buckets/my-bucket\" :policy {:version 1 :etag \"\" :bindings [{:role \"roles/storage.objectViewer\" :members [\"user:alice@example.com\"]}]}})
  (gcp.storage-control/set-iam-policy nil {:resource \"projects/_/buckets/my-bucket\" :policy {:version 1 :etag \"\" :bindings [{:role \"roles/storage.objectViewer\" :members [\"user:alice@example.com\"]}]}})

Pitfalls:
  - Resource paths in the request must be formatted as `projects/_/buckets/{bucket}` for buckets, or `projects/_/buckets/{bucket}/managedFolders/{managedFolder}` for managed folders.
  - Passing an empty policy is valid in IAM but may be rejected by specific Google Cloud services.

Arities:
  1 arg:
    (gcp.storage-control/set-iam-policy <cmd>)
    (gcp.storage-control/set-iam-policy <request>)
  2 args:
    (gcp.storage-control/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/SetIamPolicy — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set IAM policy for a Cloud Storage bucket
  (gcp.storage-control/set-iam-policy
    {:resource \"projects/_/buckets/my-bucket\"
     :policy {:version 1
              :etag \"\"
              :bindings [{:role \"roles/storage.objectViewer\"
                          :members [\"user:alice@example.com\"]}]}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.storage-control/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/SetIamPolicy {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/SetIamPolicy)
                (gcp.global/explain :gcp.storage-control.core/SetIamPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn summarize-intelligence-findings
  "Summarizes intelligence findings for a specified organization, folder, or project location.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage-control/summarize-intelligence-findings {:parent \"projects/my-project/locations/us-central1\"})
  (gcp.storage-control/summarize-intelligence-findings {:request {:parent \"projects/my-project/locations/us-central1\", :pageSize 50, :resourceScope \"PROJECT\"}})

Pitfalls:
  - The parent scope path must match `organizations/{organization}/locations/{location}`, `folders/{folder}/locations/{location}`, or `projects/{project}/locations/{location}`.
  - The maximum page size value is 100; values greater than 100 are automatically coerced to 100 by the API.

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

Returns:
  lazy-seq of :gcp.storage.control.v2/FindingSummary.

Examples:
  ;; Summarize intelligence findings for a project scope
  (gcp.storage-control/summarize-intelligence-findings
   {:parent \"projects/my-project/locations/us-central1\"
    :pageSize 50
    :resourceScope \"PROJECT\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'summarize-intelligence-findings [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/SummarizeIntelligenceFindings {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/FindingSummary {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/SummarizeIntelligenceFindings)
                (gcp.global/explain :gcp.storage-control.core/SummarizeIntelligenceFindings <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"summarize-intelligence-findings\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/SummarizeIntelligenceFindings}
  ([cmd]
   (g/check-return! (:returns core/SummarizeIntelligenceFindings-command)
                    (core/execute! (core/->SummarizeIntelligenceFindings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SummarizeIntelligenceFindings-command)
                    (core/execute! (core/->SummarizeIntelligenceFindings [client request])))))

(defn test-iam-permissions
  "Tests whether the caller holds specified IAM permissions on a Storage Control bucket, object, or managed folder resource.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/test-iam-permissions {:resource \"projects/_/buckets/sample-bucket\" :permissions [\"storage.buckets.get\"]})
  (gcp.storage-control/test-iam-permissions nil {:resource \"projects/_/buckets/sample-bucket\" :permissions [\"storage.buckets.get\"]})

Pitfalls:
  - Resource names must follow `projects/_/buckets/{bucket}`, `projects/_/buckets/{bucket}/objects/{object}`, or `projects/_/buckets/{bucket}/managedFolders/{managedFolder}` format.
  - Wildcard characters (such as `*` or `storage.*`) are not supported in permission names.

Arities:
  1 arg:
    (gcp.storage-control/test-iam-permissions <cmd>)
    (gcp.storage-control/test-iam-permissions <request>)
  2 args:
    (gcp.storage-control/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.storage-control.core/client — A StorageControlClient instance, StorageControlSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage-control.core/TestIamPermissions — {:client :gcp.storage-control.core/client (opt), :op {:= :gcp.storage-control.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test IAM permissions on a Cloud Storage bucket
  (gcp.storage-control/test-iam-permissions
    {:resource \"projects/_/buckets/sample-bucket\"
     :permissions [\"storage.buckets.get\"]})
  ;; Test IAM permissions specifying a client argument
  (gcp.storage-control/test-iam-permissions
    nil
    {:resource \"projects/_/buckets/sample-bucket/objects/sample-object\"
     :permissions [\"storage.objects.get\"]})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.storage-control/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/TestIamPermissions {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/TestIamPermissions)
                (gcp.global/explain :gcp.storage-control.core/TestIamPermissions <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"test-iam-permissions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/iam/docs/overview#permissions
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

(defn update-anywhere-cache-async
  "Asynchronously updates an Anywhere Cache instance, returning a wrapped OperationFuture that yields the updated cache as EDN on @fut. Mutable fields include `ttl` and `admissionPolicy`.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.storage-control/update-anywhere-cache-async {:request {:anywhereCache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\" :ttl {:seconds 7200}} :updateMask [\"ttl\"]}})
  (gcp.storage-control/update-anywhere-cache-async {:anywhereCache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\" :ttl {:seconds 7200}} :updateMask [\"ttl\"]})

Pitfalls:
  - `updateMask` is required and must be passed as a vector of field paths (e.g., `[\"ttl\"]`), not a Protobuf map.
  - Field names in `updateMask` use camelCase strings corresponding to the request fields.
  - Requests fail if `pendingUpdate` is true on the cache instance.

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

Returns:
  wrapped OperationFuture (@fut -> :gcp.storage.control.v2/AnywhereCache; g/operation-metadata -> :gcp.storage.control.v2/UpdateAnywhereCacheMetadata).

Examples:
  ;; Asynchronously update the TTL of an Anywhere Cache instance
  (gcp.storage-control/update-anywhere-cache-async {:request {:anywhereCache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\" :ttl {:seconds 7200}} :updateMask [\"ttl\"]}})
  ;; Asynchronously update the admission policy using a direct request map
  (gcp.storage-control/update-anywhere-cache-async {:anywhereCache {:name \"projects/my-project/buckets/my-bucket/anywhereCaches/my-cache\" :admissionPolicy \"admit-on-second-miss\"} :updateMask [\"admissionPolicy\"]})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-anywhere-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateAnywhereCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/AnywhereCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateAnywhereCacheMetadata {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateAnywhereCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateAnywhereCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/UpdateAnywhereCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-anywhere-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/UpdateAnywhereCacheAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdateAnywhereCacheAsync-command)
                    (core/execute! (core/->UpdateAnywhereCacheAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateAnywhereCacheAsync-command)
                    (core/execute! (core/->UpdateAnywhereCacheAsync [client request])))))

(defn update-folder-intelligence-config
  "Updates the folder-scoped singleton IntelligenceConfig resource.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage-control/update-folder-intelligence-config {:request {:intelligenceConfig {:name \"folders/123456/locations/global/intelligenceConfig\" :editionConfig \"STANDARD\"} :updateMask [\"edition_config\"]}})
  (gcp.storage-control/update-folder-intelligence-config nil {:intelligenceConfig {:name \"folders/123456/locations/global/intelligenceConfig\" :editionConfig \"STANDARD\"} :updateMask [\"edition_config\"]})

Pitfalls:
  - Requires both :intelligenceConfig and :updateMask fields in the update request.
  - :updateMask must be a vector of field path strings (e.g. [\"edition_config\"]).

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

Returns:
  :gcp.storage.control.v2/IntelligenceConfig.

Examples:
  ;; Update folder intelligence config using the single-arg cmd map format
  (gcp.storage-control/update-folder-intelligence-config
    {:request {:intelligenceConfig {:name \"folders/123456/locations/global/intelligenceConfig\"
                                     :editionConfig \"STANDARD\"}
               :updateMask [\"edition_config\"]}})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-folder-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateFolderIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateFolderIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/UpdateFolderIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-folder-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/UpdateFolderIntelligenceConfig}
  ([cmd]
   (g/check-return! (:returns core/UpdateFolderIntelligenceConfig-command)
                    (core/execute! (core/->UpdateFolderIntelligenceConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateFolderIntelligenceConfig-command)
                    (core/execute! (core/->UpdateFolderIntelligenceConfig [client request])))))

(defn update-managed-folder
  "Updates a managed folder. Currently, this RPC only supports updating the `rapid_cache_config` field.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage-control/update-managed-folder {:request {:managedFolder {:name \"projects/_/buckets/my-bucket/managedFolders/my-folder\"}}})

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

Returns:
  :gcp.storage.control.v2/ManagedFolder.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-managed-folder [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ManagedFolder {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateManagedFolderRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateManagedFolder)
                (gcp.global/explain :gcp.storage-control.core/UpdateManagedFolder <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-managed-folder\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/UpdateManagedFolder}
  ([cmd]
   (g/check-return! (:returns core/UpdateManagedFolder-command)
                    (core/execute! (core/->UpdateManagedFolder [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateManagedFolder-command)
                    (core/execute! (core/->UpdateManagedFolder [client request])))))

(defn update-organization-intelligence-config
  "Updates the organization-scoped IntelligenceConfig resource.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage-control/update-organization-intelligence-config {:request {:intelligenceConfig {:name \"organizations/123456789/locations/global/intelligenceConfig\" :editionConfig \"STANDARD\"} :updateMask [\"edition_config\"]}})
  (gcp.storage-control/update-organization-intelligence-config nil {:intelligenceConfig {:name \"organizations/123456789/locations/global/intelligenceConfig\" :editionConfig \"STANDARD\"} :updateMask [\"edition_config\"]})

Pitfalls:
  - FieldMask updateMask must be supplied as a vector of field path strings, e.g. [\"edition_config\"].
  - The resource name must follow the pattern organizations/{org_id}/locations/global/intelligenceConfig.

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

Returns:
  :gcp.storage.control.v2/IntelligenceConfig.

Examples:
  ;; Update organization intelligence config using a command map
  (gcp.storage-control/update-organization-intelligence-config
    {:request {:intelligenceConfig {:name \"organizations/123456789/locations/global/intelligenceConfig\"
                                     :editionConfig \"STANDARD\"}
               :updateMask [\"edition_config\"]
               :requestId \"req-123\"}})
  ;; Update organization intelligence config using explicit client settings and request map
  (gcp.storage-control/update-organization-intelligence-config
    {:endpoint \"storage.googleapis.com:443\"}
    {:intelligenceConfig {:name \"organizations/123456789/locations/global/intelligenceConfig\"
                          :editionConfig \"STANDARD\"}
     :updateMask [\"edition_config\"]})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-organization-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-organization-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/UpdateOrganizationIntelligenceConfig}
  ([cmd]
   (g/check-return! (:returns core/UpdateOrganizationIntelligenceConfig-command)
                    (core/execute! (core/->UpdateOrganizationIntelligenceConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateOrganizationIntelligenceConfig-command)
                    (core/execute! (core/->UpdateOrganizationIntelligenceConfig [client request])))))

(defn update-project-intelligence-config
  "Updates the Project scoped singleton IntelligenceConfig resource.

Semantics: Sync/Blocking · Update/Mutate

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

Returns:
  :gcp.storage.control.v2/IntelligenceConfig.

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-project-intelligence-config [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateProjectIntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/IntelligenceConfig {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateProjectIntelligenceConfigRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateProjectIntelligenceConfig)
                (gcp.global/explain :gcp.storage-control.core/UpdateProjectIntelligenceConfig <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-project-intelligence-config\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/UpdateProjectIntelligenceConfig}
  ([cmd]
   (g/check-return! (:returns core/UpdateProjectIntelligenceConfig-command)
                    (core/execute! (core/->UpdateProjectIntelligenceConfig [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateProjectIntelligenceConfig-command)
                    (core/execute! (core/->UpdateProjectIntelligenceConfig [client request])))))

(defn update-rapid-cache-async
  "Updates a Rapid Cache instance asynchronously, returning a wrapped OperationFuture that yields the updated cache as EDN on @fut.

Semantics: Async · Update/Mutate

Pitfalls:
  - Not specifying any fields in `updateMask` is an error.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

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

Returns:
  wrapped OperationFuture (@fut -> :gcp.storage.control.v2/RapidCache; g/operation-metadata -> :gcp.storage.control.v2/UpdateRapidCacheMetadata).

See Also:
  Validate:     (gcp.storage-control/discover :validate 'update-rapid-cache-async [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/UpdateRapidCacheAsync {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/RapidCache {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateRapidCacheMetadata {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/UpdateRapidCacheRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/UpdateRapidCacheAsync)
                (gcp.global/explain :gcp.storage-control.core/UpdateRapidCacheAsync <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-rapid-cache-async\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/UpdateRapidCacheAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdateRapidCacheAsync-command)
                    (core/execute! (core/->UpdateRapidCacheAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateRapidCacheAsync-command)
                    (core/execute! (core/->UpdateRapidCacheAsync [client request])))))

(defn view-object-full-context
  "Retrieves the full content of an object context, including its key, value, and any associated extended data for a given context key.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage-control/view-object-full-context {:contextKey \"my-context-key\" :name \"projects/my-project/buckets/my-bucket/objects/my-object\"})
  (gcp.storage-control/view-object-full-context nil {:contextKey \"my-context-key\" :generation 1000 :name \"projects/my-project/buckets/my-bucket/objects/my-object\"})

Pitfalls:
  - Expect camelCase keys in the request map such as :contextKey, :name, and :generation.
  - The :name parameter must follow the format projects/{project}/buckets/{bucket}/objects/{object}.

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

Returns:
  :gcp.storage.control.v2/ObjectFullContext.

Examples:
  ;; Retrieve full object context using a request map
  (gcp.storage-control/view-object-full-context {:contextKey \"custom-context-1\" :name \"projects/my-project/buckets/my-bucket/objects/file.txt\"})
  ;; Retrieve full context for a specific generation using default client
  (gcp.storage-control/view-object-full-context nil {:contextKey \"custom-context-1\" :generation 1000 :name \"projects/my-project/buckets/my-bucket/objects/file.txt\"})

See Also:
  Validate:     (gcp.storage-control/discover :validate 'view-object-full-context [...])
  Schemas:      (gcp.storage-control/discover :schema :gcp.storage-control.core/ViewObjectFullContext {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage-control.core/client {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ObjectFullContext {:depth 2})
                (gcp.storage-control/discover :schema :gcp.storage.control.v2/ViewObjectFullContextRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage-control.core/ViewObjectFullContext)
                (gcp.global/explain :gcp.storage-control.core/ViewObjectFullContext <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"view-object-full-context\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.storage-control.core/ViewObjectFullContext}
  ([cmd]
   (g/check-return! (:returns core/ViewObjectFullContext-command)
                    (core/execute! (core/->ViewObjectFullContext [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ViewObjectFullContext-command)
                    (core/execute! (core/->ViewObjectFullContext [client request])))))
