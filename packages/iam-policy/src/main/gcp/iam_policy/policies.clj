;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.policies
  {:gcp.dev/facade-hash "2effbae3-94f6-5be5-91cd-354eaab50ce0"}
  (:require
   [gcp.iam-policy.policies.core :as core]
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
#! OPERATIONS

(defn get-http-json-operations-client
  "Invokes gcp.iam-policy.policies/get-http-json-operations-client.

Preferred:
  (gcp.iam-policy.policies/get-http-json-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.policies/get-http-json-operations-client)
  1 arg:
    (gcp.iam-policy.policies/get-http-json-operations-client <cmd>)
    (gcp.iam-policy.policies/get-http-json-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.policies.core/client — A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient — {:client :gcp.iam-policy.policies.core/client (opt), :op {:= :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'get-http-json-operations-client [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient)
                (gcp.global/explain :gcp.iam-policy.policies.core/GetHttpJsonOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetHttpJsonOperationsClient (vec args))))

(defn get-operations-client
  "Invokes gcp.iam-policy.policies/get-operations-client.

Preferred:
  (gcp.iam-policy.policies/get-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.policies/get-operations-client)
  1 arg:
    (gcp.iam-policy.policies/get-operations-client <cmd>)
    (gcp.iam-policy.policies/get-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.policies.core/client — A PoliciesClient instance, PoliciesSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.policies.core/GetOperationsClient — {:client :gcp.iam-policy.policies.core/client (opt), :op {:= :gcp.iam-policy.policies.core/GetOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'get-operations-client [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/GetOperationsClient {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/GetOperationsClient)
                (gcp.global/explain :gcp.iam-policy.policies.core/GetOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetOperationsClient (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! POLICIES

(defn create-policy-async
  "Invokes gcp.iam-policy.policies/create-policy-async.

Semantics: Async · Create/Write · Admin/IAM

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
  any — OperationFuture<Policy, PolicyOperationMetadata>.

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'create-policy-async [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/CreatePolicyAsync {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/CreatePolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/CreatePolicyAsync)
                (gcp.global/explain :gcp.iam-policy.policies.core/CreatePolicyAsync <args>)"
  [& args]
  (core/execute! (core/->CreatePolicyAsync (vec args))))

(defn delete-policy-async
  "Invokes gcp.iam-policy.policies/delete-policy-async.

Semantics: Async · Destructive · Admin/IAM

Preferred:
  (gcp.iam-policy.policies/delete-policy-async {:request {:name \"example\"}})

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
  any — OperationFuture<Policy, PolicyOperationMetadata>.

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'delete-policy-async [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/DeletePolicyAsync {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/DeletePolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/DeletePolicyAsync)
                (gcp.global/explain :gcp.iam-policy.policies.core/DeletePolicyAsync <args>)"
  [& args]
  (core/execute! (core/->DeletePolicyAsync (vec args))))

(defn get-policy
  "Invokes gcp.iam-policy.policies/get-policy.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-policy.policies/get-policy {:request {:name \"example\"}})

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

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'get-policy [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/GetPolicy {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/GetPolicyRequest {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/Policy {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/GetPolicy)
                (gcp.global/explain :gcp.iam-policy.policies.core/GetPolicy <args>)"
  [& args]
  (core/execute! (core/->GetPolicy (vec args))))

(defn list-policies
  "Invokes gcp.iam-policy.policies/list-policies.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.policies/list-policies {:request {:parent \"example\"}})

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

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'list-policies [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/ListPolicies {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/ListPoliciesRequest {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/Policy {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/ListPolicies)
                (gcp.global/explain :gcp.iam-policy.policies.core/ListPolicies <args>)"
  [& args]
  (core/execute! (core/->ListPolicies (vec args))))

(defn update-policy-async
  "Invokes gcp.iam-policy.policies/update-policy-async.

Semantics: Async · Update/Mutate · Admin/IAM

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
  any — OperationFuture<Policy, PolicyOperationMetadata>.

See Also:
  Validate:     (gcp.iam-policy.policies/discover :validate 'update-policy-async [...])
  Schemas:      (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/UpdatePolicyAsync {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.policies.core/client {:depth 2})
                (gcp.iam-policy.policies/discover :schema :gcp.iam-policy.v2/UpdatePolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policies.core/UpdatePolicyAsync)
                (gcp.global/explain :gcp.iam-policy.policies.core/UpdatePolicyAsync <args>)"
  [& args]
  (core/execute! (core/->UpdatePolicyAsync (vec args))))
