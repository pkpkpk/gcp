;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.access-policies
  {:gcp.dev/facade-hash "27e84242-f36b-5b37-ac10-340a6bf7db57"}
  (:require
   [gcp.iam-policy.access-policies.core :as core]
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
#! OPERATIONS

(defn create-access-policy-async
  "Invokes gcp.iam-policy.access-policies/create-access-policy-async.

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

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'create-access-policy-async [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/CreateAccessPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/CreateAccessPolicyAsync <args>)"
  [& args]
  (core/execute! (core/->CreateAccessPolicyAsync (vec args))))

(defn delete-access-policy-async
  "Invokes gcp.iam-policy.access-policies/delete-access-policy-async.

Preferred:
  (gcp.iam-policy.access-policies/delete-access-policy-async {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/delete-access-policy-async <cmd>)
    (gcp.iam-policy.access-policies/delete-access-policy-async <request>)
  2 args:
    (gcp.iam-policy.access-policies/delete-access-policy-async <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync} (opt), :request :gcp.iam-policy.v3/DeleteAccessPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/DeleteAccessPolicyRequest — Request message for DeleteAccessPolicy method.

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'delete-access-policy-async [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/DeleteAccessPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/DeleteAccessPolicyAsync <args>)"
  [& args]
  (core/execute! (core/->DeleteAccessPolicyAsync (vec args))))

(defn get-access-policy
  "Invokes gcp.iam-policy.access-policies/get-access-policy.

Preferred:
  (gcp.iam-policy.access-policies/get-access-policy {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/get-access-policy <cmd>)
    (gcp.iam-policy.access-policies/get-access-policy <request>)
  2 args:
    (gcp.iam-policy.access-policies/get-access-policy <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/GetAccessPolicy — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/GetAccessPolicy} (opt), :request :gcp.iam-policy.v3/GetAccessPolicyRequest (req)}
  <request> :gcp.iam-policy.v3/GetAccessPolicyRequest — Request message for GetAccessPolicy method.

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'get-access-policy [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/GetAccessPolicy {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/GetAccessPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/GetAccessPolicy)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/GetAccessPolicy <args>)"
  [& args]
  (core/execute! (core/->GetAccessPolicy (vec args))))

(defn get-http-json-operations-client
  "Invokes gcp.iam-policy.access-policies/get-http-json-operations-client.

Preferred:
  (gcp.iam-policy.access-policies/get-http-json-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.access-policies/get-http-json-operations-client)
  1 arg:
    (gcp.iam-policy.access-policies/get-http-json-operations-client <cmd>)
    (gcp.iam-policy.access-policies/get-http-json-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'get-http-json-operations-client [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/GetHttpJsonOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetHttpJsonOperationsClient (vec args))))

(defn get-operations-client
  "Invokes gcp.iam-policy.access-policies/get-operations-client.

Preferred:
  (gcp.iam-policy.access-policies/get-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.access-policies/get-operations-client)
  1 arg:
    (gcp.iam-policy.access-policies/get-operations-client <cmd>)
    (gcp.iam-policy.access-policies/get-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.access-policies.core/GetOperationsClient — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/GetOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'get-operations-client [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/GetOperationsClient {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/GetOperationsClient)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/GetOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetOperationsClient (vec args))))

(defn list-access-policies
  "Invokes gcp.iam-policy.access-policies/list-access-policies.

Preferred:
  (gcp.iam-policy.access-policies/list-access-policies {:request {:parent \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/list-access-policies <cmd>)
    (gcp.iam-policy.access-policies/list-access-policies <request>)
  2 args:
    (gcp.iam-policy.access-policies/list-access-policies <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/ListAccessPolicies — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/ListAccessPolicies} (opt), :request :gcp.iam-policy.v3/ListAccessPoliciesRequest (req)}
  <request> :gcp.iam-policy.v3/ListAccessPoliciesRequest — Request message for ListAccessPolicies method.

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'list-access-policies [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/ListAccessPolicies {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/ListAccessPoliciesRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/ListAccessPolicies)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/ListAccessPolicies <args>)"
  [& args]
  (core/execute! (core/->ListAccessPolicies (vec args))))

(defn search-access-policy-bindings
  "Invokes gcp.iam-policy.access-policies/search-access-policy-bindings.

Preferred:
  (gcp.iam-policy.access-policies/search-access-policy-bindings {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-policy.access-policies/search-access-policy-bindings <cmd>)
    (gcp.iam-policy.access-policies/search-access-policy-bindings <request>)
  2 args:
    (gcp.iam-policy.access-policies/search-access-policy-bindings <client> <request>)

Parameters:
  <client>  :gcp.iam-policy.access-policies.core/client — A AccessPoliciesClient instance, AccessPoliciesSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings — {:client :gcp.iam-policy.access-policies.core/client (opt), :op {:= :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings} (opt), :request :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest (req)}
  <request> :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest — Request message for SearchAccessPolicyBindings rpc.

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'search-access-policy-bindings [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/SearchAccessPolicyBindings <args>)"
  [& args]
  (core/execute! (core/->SearchAccessPolicyBindings (vec args))))

(defn update-access-policy-async
  "Invokes gcp.iam-policy.access-policies/update-access-policy-async.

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

See Also:
  Validate:     (gcp.iam-policy.access-policies/discover :validate 'update-access-policy-async [...])
  Schemas:      (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.access-policies.core/client {:depth 2})
                (gcp.iam-policy.access-policies/discover :schema :gcp.iam-policy.v3/UpdateAccessPolicyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync)
                (gcp.global/explain :gcp.iam-policy.access-policies.core/UpdateAccessPolicyAsync <args>)"
  [& args]
  (core/execute! (core/->UpdateAccessPolicyAsync (vec args))))
