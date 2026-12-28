;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.principal-access-boundary-policies
  {:gcp.dev/facade-hash "0fe5201f-baae-56d9-a772-701fb544f651"}
  (:require
   [gcp.iam-policy.principal-access-boundary-policies.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.iam-policy.principal-access-boundary-policies."
  ([] (discovery/discover 'gcp.iam-policy.principal-access-boundary-policies))
  ([action & args] (apply discovery/discover 'gcp.iam-policy.principal-access-boundary-policies action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.iam-policy.principal-access-boundary-policies."
  []
  (manifest/build-info 'gcp.iam-policy.principal-access-boundary-policies))

#!----------------------------------------------------------------------------------------------------------------------
#! PAB-POLICIES

(defn create-principal-access-boundary-policy-async
  "Creates a principal access boundary policy asynchronously, returning a wrapped OperationFuture that yields the created policy as EDN on @fut.

Semantics: Async · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async {:request {:parent \"organizations/123456/locations/global\" :principalAccessBoundaryPolicyId \"my-policy-id\" :principalAccessBoundaryPolicy {}}})
  (gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async nil {:parent \"organizations/123456/locations/global\" :principalAccessBoundaryPolicyId \"my-policy-id\" :principalAccessBoundaryPolicy {}})

Pitfalls:
  - The parent must be formatted as `organizations/{organization_id}/locations/{location}`.
  - The principalAccessBoundaryPolicyId must match the pattern `/[a-z][a-z0-9-\\.]{2,62}/`.

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async <request>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync} (opt), :request :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest — Request message for CreatePrincipalAccessBoundaryPolicyRequest method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Create a principal access boundary policy asynchronously
  (gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async
    {:request {:parent \"organizations/123456/locations/global\"
               :principalAccessBoundaryPolicyId \"my-policy-id\"
               :principalAccessBoundaryPolicy {:displayName \"My Policy\"}}})

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'create-principal-access-boundary-policy-async [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/CreatePrincipalAccessBoundaryPolicyAsync-command)
                    (core/execute! (core/->CreatePrincipalAccessBoundaryPolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreatePrincipalAccessBoundaryPolicyAsync-command)
                    (core/execute! (core/->CreatePrincipalAccessBoundaryPolicyAsync [client request])))))

(defn delete-principal-access-boundary-policy-async
  "Deletes a principal access boundary policy asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive · Admin/IAM

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async {:request {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"}})
  (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\")

Pitfalls:
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <request>)
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <name>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <client> <request>)
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync} (opt), :request :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest — Request message for DeletePrincipalAccessBoundaryPolicy method.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Delete a principal access boundary policy asynchronously by name
  (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\")
  ;; Delete a principal access boundary policy with options
  (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async {:request {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\" :force true :validateOnly false}})

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'delete-principal-access-boundary-policy-async [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/DeletePrincipalAccessBoundaryPolicyAsync-command)
                    (core/execute! (core/->DeletePrincipalAccessBoundaryPolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeletePrincipalAccessBoundaryPolicyAsync-command)
                    (core/execute! (core/->DeletePrincipalAccessBoundaryPolicyAsync [client request])))))

(defn get-principal-access-boundary-policy
  "Gets a principal access boundary policy.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\")
  (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy {:request {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"}})
  (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy nil {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <request>)
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <name>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <client> <request>)
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy} (opt), :request :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest — Request message for GetPrincipalAccessBoundaryPolicy method.

Returns:
  :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy.

Examples:
  ;; Get a principal access boundary policy by its resource name
  (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\")

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'get-principal-access-boundary-policy [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetPrincipalAccessBoundaryPolicy-command)
                    (core/execute! (core/->GetPrincipalAccessBoundaryPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetPrincipalAccessBoundaryPolicy-command)
                    (core/execute! (core/->GetPrincipalAccessBoundaryPolicy [client request])))))

(defn list-principal-access-boundary-policies
  "Lists principal access boundary policies for a given parent resource.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies \"organizations/12345/locations/global\")
  (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies {:parent \"organizations/12345/locations/global\" :pageSize 50})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <request>)
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <parent>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <client> <request>)
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <client> <parent>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies} (opt), :request :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest (req)}
  <parent>  :string
  <request> :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest — Request message for ListPrincipalAccessBoundaryPolicies method.

Returns:
  lazy-seq of :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy.

Examples:
  ;; List principal access boundary policies by parent path
  (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies \"organizations/12345/locations/global\")
  ;; List principal access boundary policies using a request map with pagination
  (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies {:parent \"organizations/12345/locations/global\" :pageSize 100 :pageToken \"token-abc\"})

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'list-principal-access-boundary-policies [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies}
  ([cmd]
   (g/check-return! (:returns core/ListPrincipalAccessBoundaryPolicies-command)
                    (core/execute! (core/->ListPrincipalAccessBoundaryPolicies [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListPrincipalAccessBoundaryPolicies-command)
                    (core/execute! (core/->ListPrincipalAccessBoundaryPolicies [client request])))))

(defn search-principal-access-boundary-policy-bindings
  "Returns all policy bindings that bind a specific principal access boundary policy if the user has searchPolicyBindings permission.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\")
  (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings {:request {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"}})
  (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings nil {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <request>)
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <name>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <client> <request>)
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings} (opt), :request :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest — Request message for SearchPrincipalAccessBoundaryPolicyBindings rpc.

Returns:
  lazy-seq of :gcp.iam-policy.v3/PolicyBinding.

Examples:
  ;; Search policy bindings by policy name string
  (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\")
  ;; Search policy bindings using a request map with pagination
  (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings {:request {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\" :pageSize 50}})

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'search-principal-access-boundary-policy-bindings [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings}
  ([cmd]
   (g/check-return! (:returns core/SearchPrincipalAccessBoundaryPolicyBindings-command)
                    (core/execute! (core/->SearchPrincipalAccessBoundaryPolicyBindings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SearchPrincipalAccessBoundaryPolicyBindings-command)
                    (core/execute! (core/->SearchPrincipalAccessBoundaryPolicyBindings [client request])))))

(defn update-principal-access-boundary-policy-async
  "Updates a principal access boundary policy asynchronously, returning a wrapped OperationFuture that yields the updated policy as EDN on @fut.

Semantics: Async · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async {:request {:principalAccessBoundaryPolicy {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"}}})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async <request>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync} (opt), :request :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest — Request message for UpdatePrincipalAccessBoundaryPolicy method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Update a principal access boundary policy asynchronously
  (gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async {:request {:principalAccessBoundaryPolicy {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"} :validateOnly true}})
  ;; Update using an explicit client and request map
  (gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async nil {:principalAccessBoundaryPolicy {:name \"organizations/123/locations/global/principalAccessBoundaryPolicies/my-policy\"}})

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'update-principal-access-boundary-policy-async [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdatePrincipalAccessBoundaryPolicyAsync-command)
                    (core/execute! (core/->UpdatePrincipalAccessBoundaryPolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdatePrincipalAccessBoundaryPolicyAsync-command)
                    (core/execute! (core/->UpdatePrincipalAccessBoundaryPolicyAsync [client request])))))
