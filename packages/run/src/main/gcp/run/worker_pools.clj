;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.worker-pools
  {:gcp.dev/facade-hash "276e7a9f-d5e9-5efb-84e7-94f27c4211ad"}
  (:require
   [gcp.run.worker-pools.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.worker-pools."
  ([] (discovery/discover 'gcp.run.worker-pools))
  ([action & args] (apply discovery/discover 'gcp.run.worker-pools action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.worker-pools."
  []
  (manifest/build-info 'gcp.run.worker-pools))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM-POLICY

(defn get-iam-policy
  "Gets the IAM Access Control policy currently in effect for the given Cloud Run WorkerPool.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.worker-pools/get-iam-policy \"projects/my-project/locations/my-location/workerPools/my-worker-pool\")
  (gcp.run.worker-pools/get-iam-policy {:resource \"projects/my-project/locations/my-location/workerPools/my-worker-pool\"})

Pitfalls:
  - Does not include any inherited policies.

Arities:
  1 arg:
    (gcp.run.worker-pools/get-iam-policy <cmd>)
    (gcp.run.worker-pools/get-iam-policy <request>)
    (gcp.run.worker-pools/get-iam-policy <resource>)
  2 args:
    (gcp.run.worker-pools/get-iam-policy <client> <request>)
    (gcp.run.worker-pools/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>      :gcp.run.worker-pools.core/GetIamPolicy — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  (gcp.run.worker-pools/get-iam-policy \"projects/my-project/locations/my-location/workerPools/my-worker-pool\")

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/GetIamPolicy {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/GetIamPolicy)
                (gcp.global/explain :gcp.run.worker-pools.core/GetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn set-iam-policy
  "Sets the IAM access control policy for the specified WorkerPool, overwriting any existing policy.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.run.worker-pools/set-iam-policy {:resource \"projects/my-project/locations/us-central1/workerPools/my-pool\" :policy {:version 1 :etag \"\" :bindings []}})
  (gcp.run.worker-pools/set-iam-policy {:request {:resource \"projects/my-project/locations/us-central1/workerPools/my-pool\" :policy {:version 1 :etag \"\" :bindings []}}})

Pitfalls:
  - Overwrites existing IAM policies completely; preserve existing bindings if additive changes are required.
  - Resource names must follow the format 'projects/{project}/locations/{location}/workerPools/{workerPool}'.

Arities:
  1 arg:
    (gcp.run.worker-pools/set-iam-policy <cmd>)
    (gcp.run.worker-pools/set-iam-policy <request>)
  2 args:
    (gcp.run.worker-pools/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.worker-pools.core/SetIamPolicy — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set the IAM access control policy for a worker pool
  (gcp.run.worker-pools/set-iam-policy
    {:resource \"projects/my-project/locations/us-central1/workerPools/my-pool\"
     :policy {:version 1
              :etag \"\"
              :bindings []}})

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/SetIamPolicy {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/SetIamPolicy)
                (gcp.global/explain :gcp.run.worker-pools.core/SetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn test-iam-permissions
  "Tests caller permissions for a Cloud Run worker pool resource.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.worker-pools/test-iam-permissions {:resource \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\" :permissions [\"run.workerPools.get\"]})
  (gcp.run.worker-pools/test-iam-permissions nil {:resource \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\" :permissions [\"run.workerPools.get\"]})

Arities:
  1 arg:
    (gcp.run.worker-pools/test-iam-permissions <cmd>)
    (gcp.run.worker-pools/test-iam-permissions <request>)
  2 args:
    (gcp.run.worker-pools/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.worker-pools.core/TestIamPermissions — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test permissions on a worker pool resource using request map
  (gcp.run.worker-pools/test-iam-permissions
    {:resource \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\"
     :permissions [\"run.workerPools.get\" \"run.workerPools.delete\"]})
  ;; => {:permissions [\"run.workerPools.get\"]}
  ;; Test permissions using 2-arg arity with default client
  (gcp.run.worker-pools/test-iam-permissions
    nil
    {:resource \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\"
     :permissions [\"run.workerPools.get\"]})

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/TestIamPermissions {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/TestIamPermissions)
                (gcp.global/explain :gcp.run.worker-pools.core/TestIamPermissions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! WORKER-POOLS

(defn create-worker-pool-async
  "Creates a new Cloud Run WorkerPool asynchronously, returning a wrapped OperationFuture that yields the created worker pool as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.run.worker-pools/create-worker-pool-async {:request {:parent \"projects/my-project/locations/us-central1\" :workerPoolId \"my-worker-pool\" :workerPool {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}}})
  (gcp.run.worker-pools/create-worker-pool-async nil {:parent \"projects/my-project/locations/us-central1\" :workerPoolId \"my-worker-pool\" :workerPool {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}})

Pitfalls:
  - The `:workerPool` map requires a `:template` key defining the worker pool revision specification.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).
  - Server-side creation continues asynchronously even if local polling is cancelled.

Arities:
  1 arg:
    (gcp.run.worker-pools/create-worker-pool-async <cmd>)
    (gcp.run.worker-pools/create-worker-pool-async <request>)
  2 args:
    (gcp.run.worker-pools/create-worker-pool-async <client> <request>)

Parameters:
  <client>  :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.worker-pools.core/CreateWorkerPoolAsync — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/CreateWorkerPoolAsync} (opt), :request :gcp.run.v2/CreateWorkerPoolRequest (req)}
  <request> :gcp.run.v2/CreateWorkerPoolRequest — Request message for creating a WorkerPool.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/WorkerPool; g/operation-metadata -> :gcp.run.v2/WorkerPool).

Examples:
  ;; Create a Cloud Run worker pool asynchronously using a command map
  (gcp.run.worker-pools/create-worker-pool-async
    {:request {:parent \"projects/my-project/locations/us-central1\"
               :workerPoolId \"my-worker-pool\"
               :workerPool {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}}})

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'create-worker-pool-async [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.run.v2/CreateWorkerPoolRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.v2/WorkerPool {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/CreateWorkerPoolAsync {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/CreateWorkerPoolAsync)
                (gcp.global/explain :gcp.run.worker-pools.core/CreateWorkerPoolAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/CreateWorkerPoolAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateWorkerPoolAsync-command)
                    (core/execute! (core/->CreateWorkerPoolAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateWorkerPoolAsync-command)
                    (core/execute! (core/->CreateWorkerPoolAsync [client request])))))

(defn delete-worker-pool-async
  "Deletes a WorkerPool asynchronously, returning a wrapped OperationFuture that yields the deleted worker pool as EDN on @fut.

Semantics: Async · Destructive

Preferred:
  (gcp.run.worker-pools/delete-worker-pool-async \"projects/my-project/locations/us-central1/workerPools/my-pool\")
  (gcp.run.worker-pools/delete-worker-pool-async {:name \"projects/my-project/locations/us-central1/workerPools/my-pool\"})

Arities:
  1 arg:
    (gcp.run.worker-pools/delete-worker-pool-async <cmd>)
    (gcp.run.worker-pools/delete-worker-pool-async <request>)
    (gcp.run.worker-pools/delete-worker-pool-async <name>)
  2 args:
    (gcp.run.worker-pools/delete-worker-pool-async <client> <request>)
    (gcp.run.worker-pools/delete-worker-pool-async <client> <name>)

Parameters:
  <client>  :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.worker-pools.core/DeleteWorkerPoolAsync — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/DeleteWorkerPoolAsync} (opt), :request :gcp.run.v2/DeleteWorkerPoolRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/DeleteWorkerPoolRequest — Request message to delete a WorkerPool by its full name.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/WorkerPool; g/operation-metadata -> :gcp.run.v2/WorkerPool).

Examples:
  ;; Delete a worker pool by its full resource name
  (gcp.run.worker-pools/delete-worker-pool-async \"projects/my-project/locations/us-central1/workerPools/my-pool\")

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'delete-worker-pool-async [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.run.v2/DeleteWorkerPoolRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.v2/WorkerPool {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/DeleteWorkerPoolAsync {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/DeleteWorkerPoolAsync)
                (gcp.global/explain :gcp.run.worker-pools.core/DeleteWorkerPoolAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/DeleteWorkerPoolAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteWorkerPoolAsync-command)
                    (core/execute! (core/->DeleteWorkerPoolAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteWorkerPoolAsync-command)
                    (core/execute! (core/->DeleteWorkerPoolAsync [client request])))))

(defn get-worker-pool
  "Gets information about a WorkerPool.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.run.worker-pools/get-worker-pool \"projects/my-project/locations/my-location/workerPools/my-worker-pool\")
  (gcp.run.worker-pools/get-worker-pool {:name \"projects/my-project/locations/my-location/workerPools/my-worker-pool\"})

Arities:
  1 arg:
    (gcp.run.worker-pools/get-worker-pool <cmd>)
    (gcp.run.worker-pools/get-worker-pool <request>)
    (gcp.run.worker-pools/get-worker-pool <name>)
  2 args:
    (gcp.run.worker-pools/get-worker-pool <client> <request>)
    (gcp.run.worker-pools/get-worker-pool <client> <name>)

Parameters:
  <client>  :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.worker-pools.core/GetWorkerPool — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/GetWorkerPool} (opt), :request :gcp.run.v2/GetWorkerPoolRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/GetWorkerPoolRequest — Request message for obtaining a WorkerPool by its full name.

Returns:
  :gcp.run.v2/WorkerPool.

Examples:
  ;; Get a worker pool by its full resource name
  (gcp.run.worker-pools/get-worker-pool \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\")

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'get-worker-pool [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.run.v2/GetWorkerPoolRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.v2/WorkerPool {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/GetWorkerPool {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/GetWorkerPool)
                (gcp.global/explain :gcp.run.worker-pools.core/GetWorkerPool <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/GetWorkerPool}
  ([cmd]
   (g/check-return! (:returns core/GetWorkerPool-command)
                    (core/execute! (core/->GetWorkerPool [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetWorkerPool-command)
                    (core/execute! (core/->GetWorkerPool [client request])))))

(defn list-worker-pools
  "Lists WorkerPools, sorted by creation time descending.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.run.worker-pools/list-worker-pools \"projects/my-project/locations/us-central1\")
  (gcp.run.worker-pools/list-worker-pools nil {:parent \"projects/my-project/locations/us-central1\"})

Arities:
  1 arg:
    (gcp.run.worker-pools/list-worker-pools <cmd>)
    (gcp.run.worker-pools/list-worker-pools <request>)
    (gcp.run.worker-pools/list-worker-pools <parent>)
  2 args:
    (gcp.run.worker-pools/list-worker-pools <client> <request>)
    (gcp.run.worker-pools/list-worker-pools <client> <parent>)

Parameters:
  <client>  :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.worker-pools.core/ListWorkerPools — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/ListWorkerPools} (opt), :request :gcp.run.v2/ListWorkerPoolsRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/ListWorkerPoolsRequest — Request message for retrieving a list of WorkerPools.

Returns:
  lazy-seq of :gcp.run.v2/WorkerPool.

Examples:
  ;; List worker pools by parent location string
  (gcp.run.worker-pools/list-worker-pools \"projects/my-project/locations/us-central1\")
  ;; List worker pools using a request map
  (gcp.run.worker-pools/list-worker-pools {:parent \"projects/my-project/locations/us-central1\" :pageSize 50})

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'list-worker-pools [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.run.v2/ListWorkerPoolsRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.v2/WorkerPool {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/ListWorkerPools {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/ListWorkerPools)
                (gcp.global/explain :gcp.run.worker-pools.core/ListWorkerPools <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/ListWorkerPools}
  ([cmd]
   (g/check-return! (:returns core/ListWorkerPools-command)
                    (core/execute! (core/->ListWorkerPools [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListWorkerPools-command)
                    (core/execute! (core/->ListWorkerPools [client request])))))

(defn update-worker-pool-async
  "Updates a Cloud Run worker pool asynchronously, returning a wrapped OperationFuture that yields the updated worker pool as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.worker-pools/update-worker-pool-async {:workerPool {:name \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\" :template {:containers [{:image \"gcr.io/my-project/my-worker:latest\"}]}}})
  (gcp.run.worker-pools/update-worker-pool-async nil {:workerPool {:name \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\" :template {:containers [{:image \"gcr.io/my-project/my-worker:latest\"}]}}})

Pitfalls:
  - Setting allowMissing to true requires 'run.workerpools.create' IAM permission if the target worker pool does not exist.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.worker-pools/update-worker-pool-async <cmd>)
    (gcp.run.worker-pools/update-worker-pool-async <request>)
  2 args:
    (gcp.run.worker-pools/update-worker-pool-async <client> <request>)

Parameters:
  <client>  :gcp.run.worker-pools.core/client — A WorkerPoolsClient instance, WorkerPoolsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.worker-pools.core/UpdateWorkerPoolAsync — {:client :gcp.run.worker-pools.core/client (opt), :op {:= :gcp.run.worker-pools.core/UpdateWorkerPoolAsync} (opt), :request :gcp.run.v2/UpdateWorkerPoolRequest (req)}
  <request> :gcp.run.v2/UpdateWorkerPoolRequest — Request message for updating a worker pool.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/WorkerPool; g/operation-metadata -> :gcp.run.v2/WorkerPool).

Examples:
  ;; Asynchronously update a Cloud Run worker pool image
  (gcp.run.worker-pools/update-worker-pool-async
   {:workerPool {:name \"projects/my-project/locations/us-central1/workerPools/my-worker-pool\"
                :template {:containers [{:image \"gcr.io/my-project/my-worker:v2\"}]}}})

See Also:
  Validate:     (gcp.run.worker-pools/discover :validate 'update-worker-pool-async [...])
  Schemas:      (gcp.run.worker-pools/discover :schema :gcp.run.v2/UpdateWorkerPoolRequest {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.v2/WorkerPool {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/UpdateWorkerPoolAsync {:depth 2})
                (gcp.run.worker-pools/discover :schema :gcp.run.worker-pools.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.worker-pools.core/UpdateWorkerPoolAsync)
                (gcp.global/explain :gcp.run.worker-pools.core/UpdateWorkerPoolAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.worker-pools.core/UpdateWorkerPoolAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdateWorkerPoolAsync-command)
                    (core/execute! (core/->UpdateWorkerPoolAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateWorkerPoolAsync-command)
                    (core/execute! (core/->UpdateWorkerPoolAsync [client request])))))
