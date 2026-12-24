;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.principal-access-boundary-policies
  {:gcp.dev/facade-hash "0f4268d3-2162-5f1a-8500-1bd8695c6a0d"}
  (:require
   [gcp.iam-policy.principal-access-boundary-policies.core :as core]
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
#! OPERATIONS

(defn create-principal-access-boundary-policy-async
  "Invokes gcp.iam-policy.principal-access-boundary-policies/create-principal-access-boundary-policy-async.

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

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'create-principal-access-boundary-policy-async [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/CreatePrincipalAccessBoundaryPolicyAsync <args>)"
  [& args]
  (core/execute! (core/->CreatePrincipalAccessBoundaryPolicyAsync (vec args))))

(defn delete-principal-access-boundary-policy-async
  "Invokes gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async.

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <request>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/delete-principal-access-boundary-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync} (opt), :request :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest — Request message for DeletePrincipalAccessBoundaryPolicy method.

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'delete-principal-access-boundary-policy-async [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/DeletePrincipalAccessBoundaryPolicyAsync <args>)"
  [& args]
  (core/execute! (core/->DeletePrincipalAccessBoundaryPolicyAsync (vec args))))

(defn get-http-json-operations-client
  "Invokes gcp.iam-policy.principal-access-boundary-policies/get-http-json-operations-client.

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/get-http-json-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.principal-access-boundary-policies/get-http-json-operations-client)
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/get-http-json-operations-client <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/get-http-json-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.principal-access-boundary-policies.core/GetHttpJsonOperationsClient — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/GetHttpJsonOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'get-http-json-operations-client [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/GetHttpJsonOperationsClient {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/GetHttpJsonOperationsClient)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/GetHttpJsonOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetHttpJsonOperationsClient (vec args))))

(defn get-operations-client
  "Invokes gcp.iam-policy.principal-access-boundary-policies/get-operations-client.

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/get-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.principal-access-boundary-policies/get-operations-client)
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/get-operations-client <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/get-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.principal-access-boundary-policies.core/GetOperationsClient — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/GetOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'get-operations-client [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/GetOperationsClient {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/GetOperationsClient)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/GetOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetOperationsClient (vec args))))

(defn get-principal-access-boundary-policy
  "Invokes gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy.

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <request>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/get-principal-access-boundary-policy <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy} (opt), :request :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest — Request message for GetPrincipalAccessBoundaryPolicy method.

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'get-principal-access-boundary-policy [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/GetPrincipalAccessBoundaryPolicy <args>)"
  [& args]
  (core/execute! (core/->GetPrincipalAccessBoundaryPolicy (vec args))))

(defn list-principal-access-boundary-policies
  "Invokes gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies.

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <request>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/list-principal-access-boundary-policies <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies} (opt), :request :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest (req)}
  <request> :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest — Request message for ListPrincipalAccessBoundaryPolicies method.

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'list-principal-access-boundary-policies [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/ListPrincipalAccessBoundaryPolicies <args>)"
  [& args]
  (core/execute! (core/->ListPrincipalAccessBoundaryPolicies (vec args))))

(defn search-principal-access-boundary-policy-bindings
  "Invokes gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings.

Preferred:
  (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <cmd>)
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <request>)
  2 args:
    (gcp.iam-policy.principal-access-boundary-policies/search-principal-access-boundary-policy-bindings <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.principal-access-boundary-policies.core/client — A PrincipalAccessBoundaryPoliciesClient instance, PrincipalAccessBoundaryPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings — {:client :gcp.iam-policy.principal-access-boundary-policies.core/client (opt), :op {:= :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings} (opt), :request :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest (req)}
  <request> :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest — Request message for SearchPrincipalAccessBoundaryPolicyBindings rpc.

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'search-principal-access-boundary-policy-bindings [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/SearchPrincipalAccessBoundaryPolicyBindings <args>)"
  [& args]
  (core/execute! (core/->SearchPrincipalAccessBoundaryPolicyBindings (vec args))))

(defn update-principal-access-boundary-policy-async
  "Invokes gcp.iam-policy.principal-access-boundary-policies/update-principal-access-boundary-policy-async.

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

See Also:
  Validate:     (gcp.iam-policy.principal-access-boundary-policies/discover :validate 'update-principal-access-boundary-policy-async [...])
  Schemas:      (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.principal-access-boundary-policies.core/client {:depth 2})
                (gcp.iam-policy.principal-access-boundary-policies/discover :schema :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.principal-access-boundary-policies.core/UpdatePrincipalAccessBoundaryPolicyAsync <args>)"
  [& args]
  (core/execute! (core/->UpdatePrincipalAccessBoundaryPolicyAsync (vec args))))
