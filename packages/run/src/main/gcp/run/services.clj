;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.services
  {:gcp.dev/facade-hash "3d2a8fd2-0915-51b4-bc85-b17d542e2121"}
  (:require
   [gcp.run.services.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.services."
  ([] (discovery/discover 'gcp.run.services))
  ([action & args] (apply discovery/discover 'gcp.run.services action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.services."
  []
  (manifest/build-info 'gcp.run.services))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM-POLICY

(defn get-iam-policy
  "Gets the IAM Access Control policy currently in effect for the given Cloud Run service.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.services/get-iam-policy \"projects/my-project/locations/us-central1/services/my-service\")
  (gcp.run.services/get-iam-policy nil {:resource \"projects/my-project/locations/us-central1/services/my-service\"})

Arities:
  1 arg:
    (gcp.run.services/get-iam-policy <cmd>)
    (gcp.run.services/get-iam-policy <request>)
    (gcp.run.services/get-iam-policy <resource>)
  2 args:
    (gcp.run.services/get-iam-policy <client> <request>)
    (gcp.run.services/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>      :gcp.run.services.core/GetIamPolicy — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy for a Cloud Run service using its resource name string
  (gcp.run.services/get-iam-policy \"projects/my-project/locations/us-central1/services/my-service\")

See Also:
  Validate:     (gcp.run.services/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.run.services/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/GetIamPolicy {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/GetIamPolicy)
                (gcp.global/explain :gcp.run.services.core/GetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn set-iam-policy
  "Sets the IAM access control policy for a Cloud Run service, overwriting any existing policy.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.run.services/set-iam-policy {:resource \"projects/my-project/locations/us-central1/services/my-service\" :policy {:version 1 :bindings [{:role \"roles/run.invoker\" :members [\"allUsers\"]}] :etag \"etag-token\"}})
  (gcp.run.services/set-iam-policy nil {:resource \"projects/my-project/locations/us-central1/services/my-service\" :policy {:version 1 :bindings [{:role \"roles/run.invoker\" :members [\"allUsers\"]}] :etag \"etag-token\"}})

Pitfalls:
  - Overwrites all existing IAM bindings; retrieve the current policy via get-iam-policy first to perform concurrency-safe updates.
  - Requires IAM Policy Admin permissions (e.g. roles/run.admin) on the target service resource.

Arities:
  1 arg:
    (gcp.run.services/set-iam-policy <cmd>)
    (gcp.run.services/set-iam-policy <request>)
  2 args:
    (gcp.run.services/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.services.core/SetIamPolicy — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Grant public invoker permissions on a Cloud Run service
  (gcp.run.services/set-iam-policy {:resource \"projects/my-project/locations/us-central1/services/my-service\" :policy {:version 1 :bindings [{:role \"roles/run.invoker\" :members [\"allUsers\"]}] :etag \"etag-token\"}})
  ;; => {:version 1, :bindings [{:role \"roles/run.invoker\", :members [\"allUsers\"]}], :etag \"...\"}

See Also:
  Validate:     (gcp.run.services/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.services/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/SetIamPolicy {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/SetIamPolicy)
                (gcp.global/explain :gcp.run.services.core/SetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn test-iam-permissions
  "Returns permissions that a caller has on the specified Cloud Run service resource.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.services/test-iam-permissions {:resource \"projects/my-project/locations/us-central1/services/my-service\" :permissions [\"run.services.get\"]})
  (gcp.run.services/test-iam-permissions nil {:resource \"projects/my-project/locations/us-central1/services/my-service\" :permissions [\"run.services.get\"]})

Pitfalls:
  - Resource string must be a fully qualified GCP resource path (e.g. projects/PROJECT_ID/locations/LOCATION/services/SERVICE_NAME).

Arities:
  1 arg:
    (gcp.run.services/test-iam-permissions <cmd>)
    (gcp.run.services/test-iam-permissions <request>)
  2 args:
    (gcp.run.services/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.services.core/TestIamPermissions — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test whether the caller has specific permissions on a Cloud Run service
  (gcp.run.services/test-iam-permissions
    {:resource \"projects/my-project/locations/us-central1/services/my-service\"
     :permissions [\"run.services.get\" \"run.services.delete\"]})

See Also:
  Validate:     (gcp.run.services/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.run.services/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/TestIamPermissions {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/TestIamPermissions)
                (gcp.global/explain :gcp.run.services.core/TestIamPermissions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! SERVICES

(defn create-service-async
  "Creates a new Cloud Run Service asynchronously, returning a wrapped OperationFuture that yields the created service as EDN on @fut.

Semantics: Async · Create/Write

Preferred:
  (gcp.run.services/create-service-async {:request {:parent \"projects/my-project/locations/us-central1\" :service {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}}})

Arities:
  1 arg:
    (gcp.run.services/create-service-async <cmd>)
    (gcp.run.services/create-service-async <request>)
  2 args:
    (gcp.run.services/create-service-async <client> <request>)

Parameters:
  <client>  :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.services.core/CreateServiceAsync — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/CreateServiceAsync} (opt), :request :gcp.run.v2/CreateServiceRequest (req)}
  <request> :gcp.run.v2/CreateServiceRequest — Request message for creating a Service.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Service; g/operation-metadata -> :gcp.run.v2/Service).

Examples:
  ;; Create a Cloud Run service asynchronously
  (gcp.run.services/create-service-async {:request {:parent \"projects/my-project/locations/us-central1\" :service {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}}})

See Also:
  Validate:     (gcp.run.services/discover :validate 'create-service-async [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.run.services.core/CreateServiceAsync {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/CreateServiceRequest {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/Service {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/CreateServiceAsync)
                (gcp.global/explain :gcp.run.services.core/CreateServiceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/CreateServiceAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateServiceAsync-command)
                    (core/execute! (core/->CreateServiceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateServiceAsync-command)
                    (core/execute! (core/->CreateServiceAsync [client request])))))

(defn delete-service-async
  "Deletes a Cloud Run Service asynchronously, stopping traffic and removing all revisions, returning a wrapped OperationFuture that yields the deleted service as EDN on @fut.

Semantics: Async · Destructive

Preferred:
  (gcp.run.services/delete-service-async \"projects/my-project/locations/us-central1/services/my-service\")
  (gcp.run.services/delete-service-async nil {:name \"projects/my-project/locations/us-central1/services/my-service\"})

Arities:
  1 arg:
    (gcp.run.services/delete-service-async <cmd>)
    (gcp.run.services/delete-service-async <request>)
    (gcp.run.services/delete-service-async <name>)
  2 args:
    (gcp.run.services/delete-service-async <client> <request>)
    (gcp.run.services/delete-service-async <client> <name>)

Parameters:
  <client>  :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.services.core/DeleteServiceAsync — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/DeleteServiceAsync} (opt), :request :gcp.run.v2/DeleteServiceRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/DeleteServiceRequest — Request message to delete a Service by its full name.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Service; g/operation-metadata -> :gcp.run.v2/Service).

Examples:
  ;; Delete a Service by its resource name
  (gcp.run.services/delete-service-async \"projects/my-project/locations/us-central1/services/my-service\")
  ;; Delete a Service using a request map with validation flag
  (gcp.run.services/delete-service-async {:name \"projects/my-project/locations/us-central1/services/my-service\" :validateOnly true})

See Also:
  Validate:     (gcp.run.services/discover :validate 'delete-service-async [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.run.services.core/DeleteServiceAsync {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/DeleteServiceRequest {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/Service {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/DeleteServiceAsync)
                (gcp.global/explain :gcp.run.services.core/DeleteServiceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/DeleteServiceAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteServiceAsync-command)
                    (core/execute! (core/->DeleteServiceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteServiceAsync-command)
                    (core/execute! (core/->DeleteServiceAsync [client request])))))

(defn get-service
  "Gets information about a Cloud Run Service by its full resource name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.run.services/get-service \"projects/my-project/locations/us-central1/services/my-service\")
  (gcp.run.services/get-service nil {:name \"projects/my-project/locations/us-central1/services/my-service\"})

Arities:
  1 arg:
    (gcp.run.services/get-service <cmd>)
    (gcp.run.services/get-service <request>)
    (gcp.run.services/get-service <name>)
  2 args:
    (gcp.run.services/get-service <client> <request>)
    (gcp.run.services/get-service <client> <name>)

Parameters:
  <client>  :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.services.core/GetService — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/GetService} (opt), :request :gcp.run.v2/GetServiceRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/GetServiceRequest — Request message for obtaining a Service by its full name.

Returns:
  :gcp.run.v2/Service.

Examples:
  ;; Get service by full resource name string
  (gcp.run.services/get-service \"projects/my-project/locations/us-central1/services/my-service\")

See Also:
  Validate:     (gcp.run.services/discover :validate 'get-service [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.run.services.core/GetService {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/GetServiceRequest {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/Service {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/GetService)
                (gcp.global/explain :gcp.run.services.core/GetService <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/GetService}
  ([cmd]
   (g/check-return! (:returns core/GetService-command)
                    (core/execute! (core/->GetService [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetService-command)
                    (core/execute! (core/->GetService [client request])))))

(defn list-services
  "Lists Cloud Run Services in a given location, sorted by creation time descending.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.run.services/list-services \"projects/my-project/locations/us-central1\")
  (gcp.run.services/list-services {:parent \"projects/my-project/locations/us-central1\" :pageSize 50})

Arities:
  1 arg:
    (gcp.run.services/list-services <cmd>)
    (gcp.run.services/list-services <request>)
    (gcp.run.services/list-services <parent>)
  2 args:
    (gcp.run.services/list-services <client> <request>)
    (gcp.run.services/list-services <client> <parent>)

Parameters:
  <client>  :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.services.core/ListServices — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/ListServices} (opt), :request :gcp.run.v2/ListServicesRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/ListServicesRequest — Request message for retrieving a list of Services.

Returns:
  lazy-seq of :gcp.run.v2/Service.

Examples:
  ;; List services with a parent path string
  (gcp.run.services/list-services \"projects/my-project/locations/us-central1\")
  ;; List services using a request map with page size and showDeleted flags
  (gcp.run.services/list-services {:parent \"projects/my-project/locations/us-central1\" :pageSize 10 :showDeleted true})

See Also:
  Validate:     (gcp.run.services/discover :validate 'list-services [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.run.services.core/ListServices {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/ListServicesRequest {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/Service {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/ListServices)
                (gcp.global/explain :gcp.run.services.core/ListServices <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/ListServices}
  ([cmd]
   (g/check-return! (:returns core/ListServices-command)
                    (core/execute! (core/->ListServices [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListServices-command)
                    (core/execute! (core/->ListServices [client request])))))

(defn update-service-async
  "Updates a Cloud Run service asynchronously, returning a wrapped OperationFuture that yields the updated service as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.services/update-service-async {:request {:service {:name \"projects/my-project/locations/us-central1/services/my-service\" :template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}} :allowMissing true}})
  (gcp.run.services/update-service-async nil {:service {:name \"projects/my-project/locations/us-central1/services/my-service\" :template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}})

Pitfalls:
  - Requires `:template` within the `:service` request map.
  - If `:allowMissing` is set to true, the caller must have `run.services.create` permission in addition to update permissions.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.services/update-service-async <cmd>)
    (gcp.run.services/update-service-async <request>)
  2 args:
    (gcp.run.services/update-service-async <client> <request>)

Parameters:
  <client>  :gcp.run.services.core/client — A ServicesClient instance, ServicesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.services.core/UpdateServiceAsync — {:client :gcp.run.services.core/client (opt), :op {:= :gcp.run.services.core/UpdateServiceAsync} (opt), :request :gcp.run.v2/UpdateServiceRequest (req)}
  <request> :gcp.run.v2/UpdateServiceRequest — Request message for updating a service.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Service; g/operation-metadata -> :gcp.run.v2/Service).

Examples:
  ;; Update a service asynchronously with fallback creation if missing
  (gcp.run.services/update-service-async
    {:request {:service {:name \"projects/my-project/locations/us-central1/services/my-service\"
                         :template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}
               :allowMissing true}})
  ;; Update a service using default client (arity 2)
  (gcp.run.services/update-service-async
    nil
    {:service {:name \"projects/my-project/locations/us-central1/services/my-service\"
               :template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello\"}]}}})

See Also:
  Validate:     (gcp.run.services/discover :validate 'update-service-async [...])
  Schemas:      (gcp.run.services/discover :schema :gcp.run.services.core/UpdateServiceAsync {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.services.core/client {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/Service {:depth 2})
                (gcp.run.services/discover :schema :gcp.run.v2/UpdateServiceRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.services.core/UpdateServiceAsync)
                (gcp.global/explain :gcp.run.services.core/UpdateServiceAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.services.core/UpdateServiceAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdateServiceAsync-command)
                    (core/execute! (core/->UpdateServiceAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateServiceAsync-command)
                    (core/execute! (core/->UpdateServiceAsync [client request])))))
