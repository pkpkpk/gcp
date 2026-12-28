;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.policy-bindings
  {:gcp.dev/facade-hash "209b65d9-b828-526d-bda8-f51526d6c566"}
  (:require
   [gcp.iam-policy.policy-bindings.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.iam-policy.policy-bindings."
  ([] (discovery/discover 'gcp.iam-policy.policy-bindings))
  ([action & args] (apply discovery/discover 'gcp.iam-policy.policy-bindings action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.iam-policy.policy-bindings."
  []
  (manifest/build-info 'gcp.iam-policy.policy-bindings))

#!----------------------------------------------------------------------------------------------------------------------
#! POLICY-BINDINGS

(defn create-policy-binding-async
  "Creates a policy binding asynchronously, returning a wrapped OperationFuture that yields the created binding as EDN on @fut. Callers will need the IAM permissions on both the policy and target.

Semantics: Async · Create/Write · Admin/IAM

Pitfalls:
  - The policy binding ID must start with a lowercase letter followed by up to 62 lowercase letters, numbers, hyphens, or dots, matching /[a-z][a-z0-9-\\.]{2,62}/.

Arities:
  1 arg:
    (gcp.iam-policy.policy-bindings/create-policy-binding-async <cmd>)
    (gcp.iam-policy.policy-bindings/create-policy-binding-async <request>)
  2 args:
    (gcp.iam-policy.policy-bindings/create-policy-binding-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync} (opt), :request :gcp.iam-policy.v3/CreatePolicyBindingRequest (req)}
  <request> :gcp.iam-policy.v3/CreatePolicyBindingRequest — Request message for CreatePolicyBinding method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v3/PolicyBinding; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Create a policy binding asynchronously

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'create-policy-binding-async [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/CreatePolicyBindingRequest {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync}
  ([cmd]
   (g/check-return! (:returns core/CreatePolicyBindingAsync-command)
                    (core/execute! (core/->CreatePolicyBindingAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreatePolicyBindingAsync-command)
                    (core/execute! (core/->CreatePolicyBindingAsync [client request])))))

(defn delete-policy-binding-async
  "Deletes a policy binding asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive · Admin/IAM

Preferred:
  (gcp.iam-policy.policy-bindings/delete-policy-binding-async {:request {:name \"projects/my-project/locations/global/policyBindings/my-binding\"}})
  (gcp.iam-policy.policy-bindings/delete-policy-binding-async \"projects/my-project/locations/global/policyBindings/my-binding\")

Pitfalls:
  - Callers need IAM permissions on both the policy and target; after deletion, the policy no longer applies to the target.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.policy-bindings/delete-policy-binding-async <cmd>)
    (gcp.iam-policy.policy-bindings/delete-policy-binding-async <request>)
    (gcp.iam-policy.policy-bindings/delete-policy-binding-async <name>)
  2 args:
    (gcp.iam-policy.policy-bindings/delete-policy-binding-async <client> <request>)
    (gcp.iam-policy.policy-bindings/delete-policy-binding-async <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync} (opt), :request :gcp.iam-policy.v3/DeletePolicyBindingRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/DeletePolicyBindingRequest — Request message for DeletePolicyBinding method.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Delete a policy binding asynchronously by resource name
  (gcp.iam-policy.policy-bindings/delete-policy-binding-async \"projects/my-project/locations/global/policyBindings/my-binding\")
  ;; Delete a policy binding using a request map with an etag and validation check
  (gcp.iam-policy.policy-bindings/delete-policy-binding-async {:request {:name \"projects/my-project/locations/global/policyBindings/my-binding\" :etag \"etag3123477\" :validateOnly true}})

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'delete-policy-binding-async [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/DeletePolicyBindingRequest {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync}
  ([cmd]
   (g/check-return! (:returns core/DeletePolicyBindingAsync-command)
                    (core/execute! (core/->DeletePolicyBindingAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeletePolicyBindingAsync-command)
                    (core/execute! (core/->DeletePolicyBindingAsync [client request])))))

(defn get-policy-binding
  "Gets a policy binding by name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-policy.policy-bindings/get-policy-binding \"projects/my-project/locations/global/policyBindings/my-binding\")
  (gcp.iam-policy.policy-bindings/get-policy-binding nil {:name \"projects/my-project/locations/global/policyBindings/my-binding\"})

Arities:
  1 arg:
    (gcp.iam-policy.policy-bindings/get-policy-binding <cmd>)
    (gcp.iam-policy.policy-bindings/get-policy-binding <request>)
    (gcp.iam-policy.policy-bindings/get-policy-binding <name>)
  2 args:
    (gcp.iam-policy.policy-bindings/get-policy-binding <client> <request>)
    (gcp.iam-policy.policy-bindings/get-policy-binding <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policy-bindings.core/GetPolicyBinding — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/GetPolicyBinding} (opt), :request :gcp.iam-policy.v3/GetPolicyBindingRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/GetPolicyBindingRequest — Request message for GetPolicyBinding method.

Returns:
  :gcp.iam-policy.v3/PolicyBinding.

Examples:
  ;; Get a policy binding by resource name
  (gcp.iam-policy.policy-bindings/get-policy-binding \"projects/my-project/locations/global/policyBindings/my-binding\")

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'get-policy-binding [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/GetPolicyBinding {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/GetPolicyBindingRequest {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/GetPolicyBinding)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/GetPolicyBinding <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policy-bindings.core/GetPolicyBinding}
  ([cmd]
   (g/check-return! (:returns core/GetPolicyBinding-command)
                    (core/execute! (core/->GetPolicyBinding [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetPolicyBinding-command)
                    (core/execute! (core/->GetPolicyBinding [client request])))))

(defn list-policy-bindings
  "Lists policy bindings.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.policy-bindings/list-policy-bindings \"projects/my-project/locations/global\")
  (gcp.iam-policy.policy-bindings/list-policy-bindings {:parent \"projects/my-project/locations/global\" :pageSize 50})

Arities:
  1 arg:
    (gcp.iam-policy.policy-bindings/list-policy-bindings <cmd>)
    (gcp.iam-policy.policy-bindings/list-policy-bindings <request>)
    (gcp.iam-policy.policy-bindings/list-policy-bindings <parent>)
  2 args:
    (gcp.iam-policy.policy-bindings/list-policy-bindings <client> <request>)
    (gcp.iam-policy.policy-bindings/list-policy-bindings <client> <parent>)

Parameters:
  <client>  :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policy-bindings.core/ListPolicyBindings — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/ListPolicyBindings} (opt), :request :gcp.iam-policy.v3/ListPolicyBindingsRequest (req)}
  <parent>  :string
  <request> :gcp.iam-policy.v3/ListPolicyBindingsRequest — Request message for ListPolicyBindings method.

Returns:
  lazy-seq of :gcp.iam-policy.v3/PolicyBinding.

Examples:
  ;; List policy bindings for a project location
  (gcp.iam-policy.policy-bindings/list-policy-bindings \"projects/my-project/locations/global\")
  (gcp.iam-policy.policy-bindings/list-policy-bindings {:parent \"projects/my-project/locations/global\" :pageSize 10 :filter \"target:ex*\"})

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'list-policy-bindings [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/ListPolicyBindings {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/ListPolicyBindingsRequest {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/ListPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/ListPolicyBindings <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policy-bindings.core/ListPolicyBindings}
  ([cmd]
   (g/check-return! (:returns core/ListPolicyBindings-command)
                    (core/execute! (core/->ListPolicyBindings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListPolicyBindings-command)
                    (core/execute! (core/->ListPolicyBindings [client request])))))

(defn search-target-policy-bindings
  "Search policy bindings by target. Returns all policy binding objects bound directly to target.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.policy-bindings/search-target-policy-bindings {:parent \"projects/my-project/locations/global\" :target \"//cloudresourcemanager.googleapis.com/projects/123456789\"})
  (gcp.iam-policy.policy-bindings/search-target-policy-bindings \"projects/my-project/locations/global\" \"//cloudresourcemanager.googleapis.com/projects/123456789\")

Pitfalls:
  - Returns a lazy sequence; operations executing the RPC may throw during iteration if credentials or permissions are invalid.
  - The filter parameter supports only 'policy_kind=PRINCIPAL_ACCESS_BOUNDARY' or 'policy_kind=ACCESS'.

Arities:
  1 arg:
    (gcp.iam-policy.policy-bindings/search-target-policy-bindings <cmd>)
    (gcp.iam-policy.policy-bindings/search-target-policy-bindings <request>)
  2 args:
    (gcp.iam-policy.policy-bindings/search-target-policy-bindings <client> <request>)
    (gcp.iam-policy.policy-bindings/search-target-policy-bindings <parent> <target>)
  3 args:
    (gcp.iam-policy.policy-bindings/search-target-policy-bindings <client> <parent> <target>)

Parameters:
  <client>  :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings} (opt), :request :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest (req)}
  <parent>  :string
  <request> :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest — Request message for SearchTargetPolicyBindings method.
  <target>  :string

Returns:
  lazy-seq of :gcp.iam-policy.v3/PolicyBinding.

Examples:
  ;; Search policy bindings by target using parent and target strings
  (gcp.iam-policy.policy-bindings/search-target-policy-bindings \"projects/123456789/locations/global\" \"//cloudresourcemanager.googleapis.com/projects/123456789\")
  ;; Search policy bindings using a request map
  (gcp.iam-policy.policy-bindings/search-target-policy-bindings {:parent \"projects/123456789/locations/global\" :target \"//cloudresourcemanager.googleapis.com/projects/123456789\" :filter \"policy_kind=ACCESS\"})

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'search-target-policy-bindings [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings}
  ([cmd]
   (g/check-return! (:returns core/SearchTargetPolicyBindings-command)
                    (core/execute! (core/->SearchTargetPolicyBindings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SearchTargetPolicyBindings-command)
                    (core/execute! (core/->SearchTargetPolicyBindings [client request]))))
  ([client parent target]
   (g/check-return! (:returns core/SearchTargetPolicyBindings-command)
                    (core/execute! (core/->SearchTargetPolicyBindings [client parent target])))))

(defn update-policy-binding-async
  "Asynchronously updates an IAM policy binding, returning a wrapped OperationFuture that yields the updated binding as EDN on @fut.

Semantics: Async · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-policy.policy-bindings/update-policy-binding-async nil {:policyBinding {:name \"projects/123456789/locations/global/policyBindings/my-binding\" :policy \"locations/global/principalAccessBoundaryPolicies/my-pab\" :target {:principalSet \"//cloudresourcemanager.googleapis.com/projects/123456789\"}}})

Pitfalls:
  - The `target` and `policy` fields in a policy binding are immutable and cannot be changed during an update.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.policy-bindings/update-policy-binding-async <cmd>)
    (gcp.iam-policy.policy-bindings/update-policy-binding-async <request>)
  2 args:
    (gcp.iam-policy.policy-bindings/update-policy-binding-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync} (opt), :request :gcp.iam-policy.v3/UpdatePolicyBindingRequest (req)}
  <request> :gcp.iam-policy.v3/UpdatePolicyBindingRequest — Request message for UpdatePolicyBinding method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v3/PolicyBinding; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Update a policy binding asynchronously using a 1-arg command map
  (gcp.iam-policy.policy-bindings/update-policy-binding-async
    {:request {:policyBinding {:name \"projects/123456789/locations/global/policyBindings/my-binding\"
                               :policy \"locations/global/principalAccessBoundaryPolicies/my-pab\"
                               :target {:principalSet \"//cloudresourcemanager.googleapis.com/projects/123456789\"}}
               :validateOnly true}})
  ;; Update a policy binding using client and request args
  (gcp.iam-policy.policy-bindings/update-policy-binding-async
    nil
    {:policyBinding {:name \"projects/123456789/locations/global/policyBindings/my-binding\"
                     :policy \"locations/global/principalAccessBoundaryPolicies/my-pab\"
                     :target {:principalSet \"//cloudresourcemanager.googleapis.com/projects/123456789\"}}})

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'update-policy-binding-async [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/UpdatePolicyBindingRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdatePolicyBindingAsync-command)
                    (core/execute! (core/->UpdatePolicyBindingAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdatePolicyBindingAsync-command)
                    (core/execute! (core/->UpdatePolicyBindingAsync [client request])))))
