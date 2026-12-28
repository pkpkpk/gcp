;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.policies
  {:gcp.dev/facade-hash "1ae8d778-99eb-534c-ae8c-6fae113f89df"}
  (:require
   [gcp.iam-policy.policies.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.iam-policy.policies."
  ([] (discovery/discover 'gcp.iam-policy.policies))
  ([action & args] (apply discovery/discover 'gcp.iam-policy.policies action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.iam-policy.policies."
  []
  (manifest/build-info 'gcp.iam-policy.policies))

#!----------------------------------------------------------------------------------------------------------------------
#! POLICIES

(defn create-policy-async
  "Creates a policy asynchronously, returning a wrapped OperationFuture that yields the created policy as EDN on @fut.

Semantics: Async · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-policy.policies/create-policy-async {:request {:parent \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies\" :policy {:displayName \"my-policy\"}}})

Pitfalls:
  - Polling timeouts throw `CancellationException`.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.policies/create-policy-async <cmd>)
    (gcp.iam-policy.policies/create-policy-async <request>)
  2 args:
    (gcp.iam-policy.policies/create-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.policies.core/client — A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policies.core/CreatePolicyAsync — {:client :gcp.iam-policy.policies.core/client (opt), :op {:= :gcp.iam-policy.policies.core/CreatePolicyAsync} (opt), :request :gcp.iam-policy.v2/CreatePolicyRequest (req)}
  <request> :gcp.iam-policy.v2/CreatePolicyRequest — Request message for `CreatePolicy`.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v2/Policy; g/operation-metadata -> :gcp.iam-policy.v2/PolicyOperationMetadata).

Examples:
  ;; Create a policy asynchronously using default client settings
  (gcp.iam-policy.policies/create-policy-async {:request {:parent \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies\" :policy {:displayName \"my-policy\"}}})

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'create-policy-async [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/CreatePolicyAsync {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/CreatePolicyRequest {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/Policy {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/PolicyOperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/CreatePolicyAsync)
                (gcp.global/explain :gcp.iam-policy.policies.core/CreatePolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policies.core/CreatePolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/CreatePolicyAsync-command)
                    (core/execute! (core/->CreatePolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreatePolicyAsync-command)
                    (core/execute! (core/->CreatePolicyAsync [client request])))))

(defn delete-policy-async
  "Deletes an IAM policy asynchronously, returning a wrapped OperationFuture that yields the deleted policy as EDN on @fut. Deletion is permanent.

Semantics: Async · Destructive · Admin/IAM

Preferred:
  (gcp.iam-policy.policies/delete-policy-async \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy\")
  (gcp.iam-policy.policies/delete-policy-async {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy\" :etag \"12345678\"})

Pitfalls:
  - Deletion is permanent and cannot be undone.
  - The resource name format requires URL-encoded forward slashes in the attachment point, e.g. `policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy`.
  - If an etag is specified in the request and does not match the server's current etag, the request fails with a 409 ABORTED status.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.policies/delete-policy-async <cmd>)
    (gcp.iam-policy.policies/delete-policy-async <request>)
    (gcp.iam-policy.policies/delete-policy-async <name>)
  2 args:
    (gcp.iam-policy.policies/delete-policy-async <client> <request>)
    (gcp.iam-policy.policies/delete-policy-async <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.policies.core/client — A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policies.core/DeletePolicyAsync — {:client :gcp.iam-policy.policies.core/client (opt), :op {:= :gcp.iam-policy.policies.core/DeletePolicyAsync} (opt), :request :gcp.iam-policy.v2/DeletePolicyRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v2/DeletePolicyRequest — Request message for `DeletePolicy`.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v2/Policy; g/operation-metadata -> :gcp.iam-policy.v2/PolicyOperationMetadata).

Examples:
  ;; Delete an IAM policy asynchronously by resource name
  (gcp.iam-policy.policies/delete-policy-async \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy\")
  ;; Delete an IAM policy with optimistic concurrency control using etag
  (gcp.iam-policy.policies/delete-policy-async {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy\" :etag \"12345678\"})

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'delete-policy-async [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/DeletePolicyAsync {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/DeletePolicyRequest {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/Policy {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/PolicyOperationMetadata {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/DeletePolicyAsync)
                (gcp.global/explain :gcp.iam-policy.policies.core/DeletePolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policies.core/DeletePolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/DeletePolicyAsync-command)
                    (core/execute! (core/->DeletePolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeletePolicyAsync-command)
                    (core/execute! (core/->DeletePolicyAsync [client request])))))

(defn get-policy
  "Gets a policy.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-policy.policies/get-policy \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy\")
  (gcp.iam-policy.policies/get-policy {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy\"})

Pitfalls:
  - Ensure the policy name is URL-encoded, replacing forward slashes with '%2F'.

Arities:
  1 arg:
    (gcp.iam-policy.policies/get-policy <cmd>)
    (gcp.iam-policy.policies/get-policy <request>)
    (gcp.iam-policy.policies/get-policy <name>)
  2 args:
    (gcp.iam-policy.policies/get-policy <client> <request>)
    (gcp.iam-policy.policies/get-policy <client> <name>)

Parameters:
  <client>  :gcp.iam-policy.policies.core/client — A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policies.core/GetPolicy — {:client :gcp.iam-policy.policies.core/client (opt), :op {:= :gcp.iam-policy.policies.core/GetPolicy} (opt), :request :gcp.iam-policy.v2/GetPolicyRequest (req)}
  <name>    :string
  <request> :gcp.iam-policy.v2/GetPolicyRequest — Request message for `GetPolicy`.

Returns:
  :gcp.iam-policy.v2/Policy.

Examples:
  ;; Get a policy by its URL-encoded resource name
  (gcp.iam-policy.policies/get-policy \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy\")

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'get-policy [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/GetPolicy {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/GetPolicyRequest {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/Policy {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/GetPolicy)
                (gcp.global/explain :gcp.iam-policy.policies.core/GetPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policies.core/GetPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetPolicy-command)
                    (core/execute! (core/->GetPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetPolicy-command)
                    (core/execute! (core/->GetPolicy [client request])))))

(defn list-policies
  "Retrieves the policies of the specified kind that are attached to a resource, returning only policy metadata.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.policies/list-policies \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies\")
  (gcp.iam-policy.policies/list-policies {:parent \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies\" :pageSize 1000})

Pitfalls:
  - IAM ignores `pageSize` and defaults to 1000.
  - The `parent` string must use URL-encoded full resource names (e.g., `/` as `%2F`).
  - Policy rules are omitted from the response; only metadata is returned.

Arities:
  1 arg:
    (gcp.iam-policy.policies/list-policies <cmd>)
    (gcp.iam-policy.policies/list-policies <request>)
    (gcp.iam-policy.policies/list-policies <parent>)
  2 args:
    (gcp.iam-policy.policies/list-policies <client> <request>)
    (gcp.iam-policy.policies/list-policies <client> <parent>)

Parameters:
  <client>  :gcp.iam-policy.policies.core/client — A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policies.core/ListPolicies — {:client :gcp.iam-policy.policies.core/client (opt), :op {:= :gcp.iam-policy.policies.core/ListPolicies} (opt), :request :gcp.iam-policy.v2/ListPoliciesRequest (req)}
  <parent>  :string
  <request> :gcp.iam-policy.v2/ListPoliciesRequest — Request message for `ListPolicies`.

Returns:
  lazy-seq of :gcp.iam-policy.v2/Policy.

Examples:
  ;; List policies attached to a project deny-policies resource
  (gcp.iam-policy.policies/list-policies \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies\")
  ;; List policies with explicit request options
  (gcp.iam-policy.policies/list-policies {:parent \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies\" :pageSize 1000 :pageToken \"token123\"})

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'list-policies [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/ListPolicies {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/ListPoliciesRequest {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/Policy {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/ListPolicies)
                (gcp.global/explain :gcp.iam-policy.policies.core/ListPolicies <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policies.core/ListPolicies}
  ([cmd]
   (g/check-return! (:returns core/ListPolicies-command)
                    (core/execute! (core/->ListPolicies [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListPolicies-command)
                    (core/execute! (core/->ListPolicies [client request])))))

(defn update-policy-async
  "Asynchronously updates a policy's rules and display name, returning a wrapped OperationFuture that yields the updated policy as EDN on @fut.

Semantics: Async · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-policy.policies/update-policy-async {:policy {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-deny-policy\" :etag \"12345678\" :displayName \"Updated Policy\"}})
  (gcp.iam-policy.policies/update-policy-async nil {:policy {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-deny-policy\" :etag \"12345678\" :displayName \"Updated Policy\"}})

Pitfalls:
  - Only the `rules` and `displayName` fields can be updated on an existing policy.
  - To prevent conflicting concurrent updates, `etag` must match the current etag in IAM; fetch the existing policy via `get-policy` first.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.iam-policy.policies/update-policy-async <cmd>)
    (gcp.iam-policy.policies/update-policy-async <request>)
  2 args:
    (gcp.iam-policy.policies/update-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.policies.core/client — A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.policies.core/UpdatePolicyAsync — {:client :gcp.iam-policy.policies.core/client (opt), :op {:= :gcp.iam-policy.policies.core/UpdatePolicyAsync} (opt), :request :gcp.iam-policy.v2/UpdatePolicyRequest (req)}
  <request> :gcp.iam-policy.v2/UpdatePolicyRequest — Request message for `UpdatePolicy`.

Returns:
  wrapped OperationFuture (@fut -> :gcp.iam-policy.v2/Policy; g/operation-metadata -> :gcp.iam-policy.v2/PolicyOperationMetadata).

Examples:
  ;; Asynchronously update a policy with new display name and etag
  (gcp.iam-policy.policies/update-policy-async
    {:policy {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-deny-policy\"
              :etag \"12345678\"
              :displayName \"Updated Policy\"}})
  ;; Update using explicit client argument (nil uses default client)
  (gcp.iam-policy.policies/update-policy-async
    nil
    {:policy {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-deny-policy\"
              :etag \"12345678\"
              :displayName \"Updated Policy\"}})
  ;; Update via command map wrapper
  (gcp.iam-policy.policies/update-policy-async
    {:request {:policy {:name \"policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-deny-policy\"
                        :etag \"12345678\"
                        :displayName \"Updated Policy\"}}})

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'update-policy-async [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/UpdatePolicyAsync {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/Policy {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/PolicyOperationMetadata {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/UpdatePolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/UpdatePolicyAsync)
                (gcp.global/explain :gcp.iam-policy.policies.core/UpdatePolicyAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-policy.policies.core/UpdatePolicyAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdatePolicyAsync-command)
                    (core/execute! (core/->UpdatePolicyAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdatePolicyAsync-command)
                    (core/execute! (core/->UpdatePolicyAsync [client request])))))
