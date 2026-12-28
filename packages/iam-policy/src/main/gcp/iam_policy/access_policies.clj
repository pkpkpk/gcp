;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.access-policies
  {:gcp.dev/facade-hash "17906d36-d988-5b3c-906b-8e54f404d9b7"}
  (:require
   [gcp.iam-policy.access-policies.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.iam-policy.access-policies."
  ([] (discovery/discover 'gcp.iam-policy.access-policies))
  ([action & args] (apply discovery/discover 'gcp.iam-policy.access-policies action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.iam-policy.access-policies."
  []
  (manifest/build-info 'gcp.iam-policy.access-policies))

#!----------------------------------------------------------------------------------------------------------------------
#! ACCESS-POLICIES

(defn create-access-policy-async
  "Asynchronously creates an access policy resource, returning a wrapped OperationFuture that yields the created policy as EDN on @fut.

Semantics: Async · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-policy.access-policies/create-access-policy-async {:request {:parent \"projects/my-project/locations/global\" :accessPolicyId \"my-policy\" :accessPolicy {:displayName \"My Policy\"}}})
  (gcp.iam-policy.access-policies/create-access-policy-async nil {:parent \"projects/my-project/locations/global\" :accessPolicyId \"my-policy\" :accessPolicy {:displayName \"My Policy\"}})

Pitfalls:
  - Operation failures surface as ExecutionException wrapping ApiException when resolving the future.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/create-access-policy-async <cmd>)
    (gcp.iam-policy.access-policies/create-access-policy-async <request>)
  2 args:
    (gcp.iam-policy.access-policies/create-access-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync} (opt), :request :gcp.iam-policy.v3/CreateAccessPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/CreateAccessPolicyRequest — Request message for CreateAccessPolicy method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v3/AccessPolicy; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Asynchronously create an access policy with a command map
  (gcp.iam-policy.access-policies/create-access-policy-async
    {:request {:parent \"projects/my-project/locations/global\"
               :accessPolicyId \"my-policy\"
               :accessPolicy {:displayName \"My Policy\"}}})

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'create-access-policy-async [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/AccessPolicy {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/CreateAccessPolicyRequest {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateAccessPolicyAsync-command)
                    (core/execute! (core/->CreateAccessPolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateAccessPolicyAsync-command)
                    (core/execute! (core/->CreateAccessPolicyAsync [client request])))))

(defn delete-access-policy-async
  "Deletes an access policy asynchronously, returning a wrapped OperationFuture (@fut yields nil).

Semantics: Async · Destructive · Admin/IAM

Preferred:
  (gcp.iam-policy.access-policies/delete-access-policy-async \"projects/my-project/locations/global/accessPolicies/12345\")
  (gcp.iam-policy.access-policies/delete-access-policy-async {:name \"projects/my-project/locations/global/accessPolicies/12345\", :force true})

Pitfalls:
  - Destructive operation: permanently deletes the target access policy.
  - If the access policy still has associated PolicyBindings, deletion fails unless :force is set to true.
  - If :etag is provided, it must match the server's current etag or the operation will fail.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion (@fut yields nil; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/delete-access-policy-async <cmd>)
    (gcp.iam-policy.access-policies/delete-access-policy-async <request>)
    (gcp.iam-policy.access-policies/delete-access-policy-async <name>)
  2 args:
    (gcp.iam-policy.access-policies/delete-access-policy-async <client> <request>)
    (gcp.iam-policy.access-policies/delete-access-policy-async <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync} (opt), :request :gcp.iam-policy.v3/DeleteAccessPolicyRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/DeleteAccessPolicyRequest — Request message for DeleteAccessPolicy method.

Returns:
  wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Asynchronously delete an access policy by name
  (gcp.iam-policy.access-policies/delete-access-policy-async \"projects/my-project/locations/global/accessPolicies/12345\")
  ;; Force delete an access policy with etag validation
  (gcp.iam-policy.access-policies/delete-access-policy-async {:name \"projects/my-project/locations/global/accessPolicies/12345\", :etag \"1a2b3c4d\", :force true})

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'delete-access-policy-async [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/DeleteAccessPolicyRequest {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteAccessPolicyAsync-command)
                    (core/execute! (core/->DeleteAccessPolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteAccessPolicyAsync-command)
                    (core/execute! (core/->DeleteAccessPolicyAsync [client request])))))

(defn get-access-policy
  "Retrieves an access policy by its resource name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-policy.access-policies/get-access-policy \"projects/my-project/locations/global/accessPolicies/my-policy\")
  (gcp.iam-policy.access-policies/get-access-policy nil {:name \"projects/my-project/locations/global/accessPolicies/my-policy\"})

Pitfalls:
  - The name parameter must follow the full resource path format (e.g., projects/{project}/locations/{location}/accessPolicies/{policy}).

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/get-access-policy <cmd>)
    (gcp.iam-policy.access-policies/get-access-policy <request>)
    (gcp.iam-policy.access-policies/get-access-policy <name>)
  2 args:
    (gcp.iam-policy.access-policies/get-access-policy <client> <request>)
    (gcp.iam-policy.access-policies/get-access-policy <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/GetAccessPolicy — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/GetAccessPolicy} (opt), :request :gcp.iam-policy.v3/GetAccessPolicyRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/GetAccessPolicyRequest — Request message for GetAccessPolicy method.

Returns:
  :gcp.iam-policy.v3/AccessPolicy.

Examples:
  ;; Get an access policy by its full resource name string
  (gcp.iam-policy.access-policies/get-access-policy \"organizations/123456/locations/global/accessPolicies/my-policy\")

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'get-access-policy [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/GetAccessPolicy {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/AccessPolicy {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/GetAccessPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/GetAccessPolicy)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/GetAccessPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.access-policies.core/GetAccessPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetAccessPolicy-command)
                    (core/execute! (core/->GetAccessPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetAccessPolicy-command)
                    (core/execute! (core/->GetAccessPolicy [client request])))))

(defn list-access-policies
  "Lists access policies.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.access-policies/list-access-policies \"organizations/123/locations/global\")
  (gcp.iam-policy.access-policies/list-access-policies {:parent \"organizations/123/locations/global\" :pageSize 50})

Pitfalls:
  - If unspecified, at most 50 access policies will be returned; valid page size ranges from 1 to 1000.

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/list-access-policies <cmd>)
    (gcp.iam-policy.access-policies/list-access-policies <request>)
    (gcp.iam-policy.access-policies/list-access-policies <parent>)
  2 args:
    (gcp.iam-policy.access-policies/list-access-policies <client> <request>)
    (gcp.iam-policy.access-policies/list-access-policies <client> <parent>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/ListAccessPolicies — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/ListAccessPolicies} (opt), :request :gcp.iam-policy.v3/ListAccessPoliciesRequest (req)}
  <parent>  :string
  <request> :gcp.iam-policy.v3/ListAccessPoliciesRequest — Request message for ListAccessPolicies method.

Returns:
  lazy-seq of :gcp.iam-policy.v3/AccessPolicy.

Examples:
  ;; List access policies for an organization location
  (gcp.iam-policy.access-policies/list-access-policies \"organizations/123/locations/global\")

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'list-access-policies [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/ListAccessPolicies {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/AccessPolicy {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/ListAccessPoliciesRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/ListAccessPolicies)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/ListAccessPolicies <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.access-policies.core/ListAccessPolicies}
  ([cmd]
   (g/check-return! (:returns core/ListAccessPolicies-command)
                    (core/execute! (core/->ListAccessPolicies [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListAccessPolicies-command)
                    (core/execute! (core/->ListAccessPolicies [client request])))))

(defn search-access-policy-bindings
  "Returns all policy bindings that bind a specific policy if the user has searchPolicyBindings permission.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.access-policies/search-access-policy-bindings \"organizations/123/locations/global/accessPolicies/my-policy\")
  (gcp.iam-policy.access-policies/search-access-policy-bindings nil {:name \"organizations/123/locations/global/accessPolicies/my-policy\"})

Pitfalls:
  - Returns a lazy sequence or iterable; ensure realization if underlying client resources need scoping.
  - The name parameter requires a fully-qualified access policy resource path.

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/search-access-policy-bindings <cmd>)
    (gcp.iam-policy.access-policies/search-access-policy-bindings <request>)
    (gcp.iam-policy.access-policies/search-access-policy-bindings <name>)
  2 args:
    (gcp.iam-policy.access-policies/search-access-policy-bindings <client> <request>)
    (gcp.iam-policy.access-policies/search-access-policy-bindings <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings} (opt), :request :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest — Request message for SearchAccessPolicyBindings rpc.

Returns:
  lazy-seq of :gcp.iam-policy.v3/PolicyBinding.

Examples:
  ;; Search access policy bindings by policy name
  (gcp.iam-policy.access-policies/search-access-policy-bindings \"organizations/123/locations/global/accessPolicies/my-policy\")
  ;; Search access policy bindings with a request map specifying page size
  (gcp.iam-policy.access-policies/search-access-policy-bindings {:name \"organizations/123/locations/global/accessPolicies/my-policy\" :pageSize 50})

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'search-access-policy-bindings [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings}
  ([cmd]
   (g/check-return! (:returns core/SearchAccessPolicyBindings-command)
                    (core/execute! (core/->SearchAccessPolicyBindings [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SearchAccessPolicyBindings-command)
                    (core/execute! (core/->SearchAccessPolicyBindings [client request])))))

(defn update-access-policy-async
  "Asynchronously updates an access policy, returning a wrapped OperationFuture that yields the updated policy as EDN on @fut.

Semantics: Async · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-policy.access-policies/update-access-policy-async {:accessPolicy {:displayName \"Updated Policy\", :name \"projects/my-project/locations/global/accessPolicies/my-policy\"}})
  (gcp.iam-policy.access-policies/update-access-policy-async nil {:accessPolicy {:displayName \"Updated Policy\", :name \"projects/my-project/locations/global/accessPolicies/my-policy\"}})

Pitfalls:
  - If etag is provided in accessPolicy, it must match the server's current etag to prevent concurrent edit conflicts.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/update-access-policy-async <cmd>)
    (gcp.iam-policy.access-policies/update-access-policy-async <request>)
  2 args:
    (gcp.iam-policy.access-policies/update-access-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync} (opt), :request :gcp.iam-policy.v3/UpdateAccessPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/UpdateAccessPolicyRequest — Request message for UpdateAccessPolicy method.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v3/AccessPolicy; g/operation-metadata -> :gcp.iam-policy.v3/OperationMetadata).

Examples:
  ;; Asynchronously update an access policy's display name
  (gcp.iam-policy.access-policies/update-access-policy-async
   {:accessPolicy {:displayName \"New Display Name\"
                  :name \"projects/my-project/locations/global/accessPolicies/my-policy\"}})
  ;; Validate the update request without applying changes
  (gcp.iam-policy.access-policies/update-access-policy-async
   nil
   {:accessPolicy {:displayName \"Preview Name\"
                  :name \"projects/my-project/locations/global/accessPolicies/my-policy\"}
    :validateOnly true})

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'update-access-policy-async [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/AccessPolicy {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/OperationMetadata {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/UpdateAccessPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdateAccessPolicyAsync-command)
                    (core/execute! (core/->UpdateAccessPolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateAccessPolicyAsync-command)
                    (core/execute! (core/->UpdateAccessPolicyAsync [client request])))))
