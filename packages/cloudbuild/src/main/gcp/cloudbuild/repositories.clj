;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.repositories
  {:gcp.dev/facade-hash "105c2cdd-4a8c-5a7a-9811-104e6a12848c"}
  (:require
   [gcp.cloudbuild.repositories.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(def new-client core/new-client)

(def close-clients! core/close-clients!)

(defn discover
  "Unified discovery & validation entry point for gcp.cloudbuild.repositories."
  ([] (discovery/discover 'gcp.cloudbuild.repositories))
  ([action & args] (apply discovery/discover 'gcp.cloudbuild.repositories action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.cloudbuild.repositories."
  []
  (manifest/build-info 'gcp.cloudbuild.repositories))

#!----------------------------------------------------------------------------------------------------------------------
#! CONNECTIONS

(defn create-connection-async
  "Invokes gcp.cloudbuild.repositories/create-connection-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/create-connection-async <cmd>)
    (gcp.cloudbuild.repositories/create-connection-async <request>)
  2 args:
    (gcp.cloudbuild.repositories/create-connection-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/CreateConnectionAsync — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/CreateConnectionAsync} (opt), :request :gcp.cloudbuild.v2/CreateConnectionRequest (req)}
  <request> :gcp.cloudbuild.v2/CreateConnectionRequest — Message for creating a Connection Protobuf type `google.devtools.cloudbuild.v2.CreateConnectionRequest`

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v2/Connection; g/operation-metadata -> :gcp.cloudbuild.v2/OperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'create-connection-async [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/CreateConnectionAsync {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Connection {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/CreateConnectionRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/CreateConnectionAsync)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/CreateConnectionAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/CreateConnectionAsync}
  [& args]
  (g/execute! (core/->CreateConnectionAsync (vec args))))

(defn delete-connection-async
  "Invokes gcp.cloudbuild.repositories/delete-connection-async.

Semantics: Async · Destructive

Preferred:
  (gcp.cloudbuild.repositories/delete-connection-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/delete-connection-async <cmd>)
    (gcp.cloudbuild.repositories/delete-connection-async <request>)
    (gcp.cloudbuild.repositories/delete-connection-async <name>)
  2 args:
    (gcp.cloudbuild.repositories/delete-connection-async <client> <request>)
    (gcp.cloudbuild.repositories/delete-connection-async <client> <name>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/DeleteConnectionAsync — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/DeleteConnectionAsync} (opt), :request :gcp.cloudbuild.v2/DeleteConnectionRequest (req)}
  <name>    :string
  <request> :gcp.cloudbuild.v2/DeleteConnectionRequest — Message for deleting a Connection.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.cloudbuild.v2/OperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'delete-connection-async [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/DeleteConnectionAsync {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/DeleteConnectionRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/DeleteConnectionAsync)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/DeleteConnectionAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/DeleteConnectionAsync}
  [& args]
  (g/execute! (core/->DeleteConnectionAsync (vec args))))

(defn get-connection
  "Invokes gcp.cloudbuild.repositories/get-connection.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild.repositories/get-connection {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/get-connection <cmd>)
    (gcp.cloudbuild.repositories/get-connection <request>)
    (gcp.cloudbuild.repositories/get-connection <name>)
  2 args:
    (gcp.cloudbuild.repositories/get-connection <client> <request>)
    (gcp.cloudbuild.repositories/get-connection <client> <name>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/GetConnection — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/GetConnection} (opt), :request :gcp.cloudbuild.v2/GetConnectionRequest (req)}
  <name>    :string
  <request> :gcp.cloudbuild.v2/GetConnectionRequest — Message for getting the details of a Connection.

Returns:
  :gcp.cloudbuild.v2/Connection.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'get-connection [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/GetConnection {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Connection {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/GetConnectionRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/GetConnection)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/GetConnection <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/GetConnection}
  [& args]
  (g/execute! (core/->GetConnection (vec args))))

(defn list-connections
  "Invokes gcp.cloudbuild.repositories/list-connections.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild.repositories/list-connections {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/list-connections <cmd>)
    (gcp.cloudbuild.repositories/list-connections <request>)
    (gcp.cloudbuild.repositories/list-connections <parent>)
  2 args:
    (gcp.cloudbuild.repositories/list-connections <client> <request>)
    (gcp.cloudbuild.repositories/list-connections <client> <parent>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/ListConnections — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/ListConnections} (opt), :request :gcp.cloudbuild.v2/ListConnectionsRequest (req)}
  <parent>  :string
  <request> :gcp.cloudbuild.v2/ListConnectionsRequest — Message for requesting list of Connections.

Returns:
  lazy-seq of :gcp.cloudbuild.v2/Connection.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'list-connections [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/ListConnections {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Connection {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/ListConnectionsRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/ListConnections)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/ListConnections <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/ListConnections}
  [& args]
  (g/execute! (core/->ListConnections (vec args))))

(defn update-connection-async
  "Invokes gcp.cloudbuild.repositories/update-connection-async.

Semantics: Async · Update/Mutate

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/update-connection-async <cmd>)
    (gcp.cloudbuild.repositories/update-connection-async <request>)
  2 args:
    (gcp.cloudbuild.repositories/update-connection-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/UpdateConnectionAsync — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/UpdateConnectionAsync} (opt), :request :gcp.cloudbuild.v2/UpdateConnectionRequest (req)}
  <request> :gcp.cloudbuild.v2/UpdateConnectionRequest — Message for updating a Connection.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v2/Connection; g/operation-metadata -> :gcp.cloudbuild.v2/OperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'update-connection-async [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/UpdateConnectionAsync {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Connection {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/OperationMetadata {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/UpdateConnectionRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/UpdateConnectionAsync)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/UpdateConnectionAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/UpdateConnectionAsync}
  [& args]
  (g/execute! (core/->UpdateConnectionAsync (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM-POLICY

(defn get-iam-policy
  "Invokes gcp.cloudbuild.repositories/get-iam-policy.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.cloudbuild.repositories/get-iam-policy {:request {:resource \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/get-iam-policy <cmd>)
    (gcp.cloudbuild.repositories/get-iam-policy <request>)
  2 args:
    (gcp.cloudbuild.repositories/get-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/GetIamPolicy — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/GetIamPolicy {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/GetIamPolicy)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/GetIamPolicy <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/GetIamPolicy}
  [& args]
  (g/execute! (core/->GetIamPolicy (vec args))))

(defn set-iam-policy
  "Invokes gcp.cloudbuild.repositories/set-iam-policy.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/set-iam-policy <cmd>)
    (gcp.cloudbuild.repositories/set-iam-policy <request>)
  2 args:
    (gcp.cloudbuild.repositories/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/SetIamPolicy — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/SetIamPolicy {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/SetIamPolicy)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/SetIamPolicy <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/SetIamPolicy}
  [& args]
  (g/execute! (core/->SetIamPolicy (vec args))))

(defn test-iam-permissions
  "Invokes gcp.cloudbuild.repositories/test-iam-permissions.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/test-iam-permissions <cmd>)
    (gcp.cloudbuild.repositories/test-iam-permissions <request>)
  2 args:
    (gcp.cloudbuild.repositories/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/TestIamPermissions — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/TestIamPermissions {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/TestIamPermissions)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/TestIamPermissions <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/TestIamPermissions}
  [& args]
  (g/execute! (core/->TestIamPermissions (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! REPOSITORIES

(defn batch-create-repositories-async
  "Invokes gcp.cloudbuild.repositories/batch-create-repositories-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/batch-create-repositories-async <cmd>)
    (gcp.cloudbuild.repositories/batch-create-repositories-async <request>)
  2 args:
    (gcp.cloudbuild.repositories/batch-create-repositories-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync} (opt), :request :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest (req)}
  <request> :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest — Message for creating repositoritories in batch.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v2/BatchCreateRepositoriesResponse; g/operation-metadata -> :gcp.cloudbuild.v2/OperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'batch-create-repositories-async [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/BatchCreateRepositoriesResponse {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/BatchCreateRepositoriesAsync}
  [& args]
  (g/execute! (core/->BatchCreateRepositoriesAsync (vec args))))

(defn create-repository-async
  "Invokes gcp.cloudbuild.repositories/create-repository-async.

Semantics: Async · Create/Write

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/create-repository-async <cmd>)
    (gcp.cloudbuild.repositories/create-repository-async <request>)
  2 args:
    (gcp.cloudbuild.repositories/create-repository-async <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/CreateRepositoryAsync — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/CreateRepositoryAsync} (opt), :request :gcp.cloudbuild.v2/CreateRepositoryRequest (req)}
  <request> :gcp.cloudbuild.v2/CreateRepositoryRequest — Message for creating a Repository.

Returns:
  wrapped OperationFuture (@fut -> :gcp.cloudbuild.v2/Repository; g/operation-metadata -> :gcp.cloudbuild.v2/OperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'create-repository-async [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/CreateRepositoryAsync {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/CreateRepositoryRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/OperationMetadata {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Repository {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/CreateRepositoryAsync)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/CreateRepositoryAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/CreateRepositoryAsync}
  [& args]
  (g/execute! (core/->CreateRepositoryAsync (vec args))))

(defn delete-repository-async
  "Invokes gcp.cloudbuild.repositories/delete-repository-async.

Semantics: Async · Destructive

Preferred:
  (gcp.cloudbuild.repositories/delete-repository-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/delete-repository-async <cmd>)
    (gcp.cloudbuild.repositories/delete-repository-async <request>)
    (gcp.cloudbuild.repositories/delete-repository-async <name>)
  2 args:
    (gcp.cloudbuild.repositories/delete-repository-async <client> <request>)
    (gcp.cloudbuild.repositories/delete-repository-async <client> <name>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync} (opt), :request :gcp.cloudbuild.v2/DeleteRepositoryRequest (req)}
  <name>    :string
  <request> :gcp.cloudbuild.v2/DeleteRepositoryRequest — Message for deleting a Repository.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.cloudbuild.v2/OperationMetadata).

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'delete-repository-async [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/DeleteRepositoryRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/DeleteRepositoryAsync}
  [& args]
  (g/execute! (core/->DeleteRepositoryAsync (vec args))))

(defn fetch-git-refs
  "Invokes gcp.cloudbuild.repositories/fetch-git-refs.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild.repositories/fetch-git-refs {:request {:repository \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/fetch-git-refs <cmd>)
    (gcp.cloudbuild.repositories/fetch-git-refs <request>)
  2 args:
    (gcp.cloudbuild.repositories/fetch-git-refs <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/FetchGitRefs — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/FetchGitRefs} (opt), :request :gcp.cloudbuild.v2/FetchGitRefsRequest (req)}
  <request> :gcp.cloudbuild.v2/FetchGitRefsRequest — Request for fetching git refs Protobuf type `google.devtools.cloudbuild.v2.FetchGitRefsRequest`

Returns:
  :gcp.cloudbuild.v2/FetchGitRefsResponse.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'fetch-git-refs [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/FetchGitRefs {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/FetchGitRefsRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/FetchGitRefsResponse {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/FetchGitRefs)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/FetchGitRefs <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/FetchGitRefs}
  [& args]
  (g/execute! (core/->FetchGitRefs (vec args))))

(defn fetch-linkable-repositories
  "Invokes gcp.cloudbuild.repositories/fetch-linkable-repositories.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild.repositories/fetch-linkable-repositories {:request {:connection \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/fetch-linkable-repositories <cmd>)
    (gcp.cloudbuild.repositories/fetch-linkable-repositories <request>)
  2 args:
    (gcp.cloudbuild.repositories/fetch-linkable-repositories <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/FetchLinkableRepositories — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/FetchLinkableRepositories} (opt), :request :gcp.cloudbuild.v2/FetchLinkableRepositoriesRequest (req)}
  <request> :gcp.cloudbuild.v2/FetchLinkableRepositoriesRequest — Request message for FetchLinkableRepositories.

Returns:
  lazy-seq of :gcp.cloudbuild.v2/Repository.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'fetch-linkable-repositories [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/FetchLinkableRepositories {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/FetchLinkableRepositoriesRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Repository {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/FetchLinkableRepositories)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/FetchLinkableRepositories <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/FetchLinkableRepositories}
  [& args]
  (g/execute! (core/->FetchLinkableRepositories (vec args))))

(defn fetch-read-token
  "Invokes gcp.cloudbuild.repositories/fetch-read-token.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild.repositories/fetch-read-token {:request {:repository \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/fetch-read-token <cmd>)
    (gcp.cloudbuild.repositories/fetch-read-token <request>)
  2 args:
    (gcp.cloudbuild.repositories/fetch-read-token <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/FetchReadToken — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/FetchReadToken} (opt), :request :gcp.cloudbuild.v2/FetchReadTokenRequest (req)}
  <request> :gcp.cloudbuild.v2/FetchReadTokenRequest — Message for fetching SCM read token.

Returns:
  :gcp.cloudbuild.v2/FetchReadTokenResponse.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'fetch-read-token [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/FetchReadToken {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/FetchReadTokenRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/FetchReadTokenResponse {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/FetchReadToken)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/FetchReadToken <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/FetchReadToken}
  [& args]
  (g/execute! (core/->FetchReadToken (vec args))))

(defn fetch-read-write-token
  "Invokes gcp.cloudbuild.repositories/fetch-read-write-token.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild.repositories/fetch-read-write-token {:request {:repository \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/fetch-read-write-token <cmd>)
    (gcp.cloudbuild.repositories/fetch-read-write-token <request>)
  2 args:
    (gcp.cloudbuild.repositories/fetch-read-write-token <client> <request>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/FetchReadWriteToken — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/FetchReadWriteToken} (opt), :request :gcp.cloudbuild.v2/FetchReadWriteTokenRequest (req)}
  <request> :gcp.cloudbuild.v2/FetchReadWriteTokenRequest — Message for fetching SCM read/write token.

Returns:
  :gcp.cloudbuild.v2/FetchReadWriteTokenResponse.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'fetch-read-write-token [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/FetchReadWriteToken {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/FetchReadWriteTokenRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/FetchReadWriteTokenResponse {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/FetchReadWriteToken)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/FetchReadWriteToken <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/FetchReadWriteToken}
  [& args]
  (g/execute! (core/->FetchReadWriteToken (vec args))))

(defn get-repository
  "Invokes gcp.cloudbuild.repositories/get-repository.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.cloudbuild.repositories/get-repository {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/get-repository <cmd>)
    (gcp.cloudbuild.repositories/get-repository <request>)
    (gcp.cloudbuild.repositories/get-repository <name>)
  2 args:
    (gcp.cloudbuild.repositories/get-repository <client> <request>)
    (gcp.cloudbuild.repositories/get-repository <client> <name>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/GetRepository — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/GetRepository} (opt), :request :gcp.cloudbuild.v2/GetRepositoryRequest (req)}
  <name>    :string
  <request> :gcp.cloudbuild.v2/GetRepositoryRequest — Message for getting the details of a Repository.

Returns:
  :gcp.cloudbuild.v2/Repository.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'get-repository [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/GetRepository {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/GetRepositoryRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Repository {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/GetRepository)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/GetRepository <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/GetRepository}
  [& args]
  (g/execute! (core/->GetRepository (vec args))))

(defn list-repositories
  "Invokes gcp.cloudbuild.repositories/list-repositories.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.cloudbuild.repositories/list-repositories {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.cloudbuild.repositories/list-repositories <cmd>)
    (gcp.cloudbuild.repositories/list-repositories <request>)
    (gcp.cloudbuild.repositories/list-repositories <parent>)
  2 args:
    (gcp.cloudbuild.repositories/list-repositories <client> <request>)
    (gcp.cloudbuild.repositories/list-repositories <client> <parent>)

Parameters:
  <client>  :gcp.cloudbuild.repositories.core/client — A RepositoryManagerClient instance, RepositoryManagerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.cloudbuild.repositories.core/ListRepositories — {:client :gcp.cloudbuild.repositories.core/client (opt), :op {:= :gcp.cloudbuild.repositories.core/ListRepositories} (opt), :request :gcp.cloudbuild.v2/ListRepositoriesRequest (req)}
  <parent>  :string
  <request> :gcp.cloudbuild.v2/ListRepositoriesRequest — Message for requesting list of Repositories.

Returns:
  lazy-seq of :gcp.cloudbuild.v2/Repository.

See Also:
  Validate:     (gcp.cloudbuild.repositories/discover :validate 'list-repositories [...])
  Schemas:      (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/ListRepositories {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.repositories.core/client {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/ListRepositoriesRequest {:depth 2})
                (gcp.cloudbuild.repositories/discover :schema :gcp.cloudbuild.v2/Repository {:depth 2})
                (gcp.global/get-schema :gcp.cloudbuild.repositories.core/ListRepositories)
                (gcp.global/explain :gcp.cloudbuild.repositories.core/ListRepositories <args>)"
  {:gcp/cmd :gcp.cloudbuild.repositories.core/ListRepositories}
  [& args]
  (g/execute! (core/->ListRepositories (vec args))))
