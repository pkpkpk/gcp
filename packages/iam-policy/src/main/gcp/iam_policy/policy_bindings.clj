;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.policy-bindings
  {:gcp.dev/facade-hash "05661969-cd59-56de-8577-444f0d2f2cd8"}
  (:require
   [gcp.iam-policy.policy-bindings.core :as core]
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
#! OPERATIONS

(defn get-http-json-operations-client
  "Invokes gcp.iam-policy.policy-bindings/get-http-json-operations-client.

Preferred:
  (gcp.iam-policy.policy-bindings/get-http-json-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.policy-bindings/get-http-json-operations-client)
  1 arg:
    (gcp.iam-policy.policy-bindings/get-http-json-operations-client <cmd>)
    (gcp.iam-policy.policy-bindings/get-http-json-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.policy-bindings.core/GetHttpJsonOperationsClient — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/GetHttpJsonOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'get-http-json-operations-client [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/GetHttpJsonOperationsClient {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/GetHttpJsonOperationsClient)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/GetHttpJsonOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetHttpJsonOperationsClient (vec args))))

(defn get-operations-client
  "Invokes gcp.iam-policy.policy-bindings/get-operations-client.

Preferred:
  (gcp.iam-policy.policy-bindings/get-operations-client {})

Arities:
  0 args:
    (gcp.iam-policy.policy-bindings/get-operations-client)
  1 arg:
    (gcp.iam-policy.policy-bindings/get-operations-client <cmd>)
    (gcp.iam-policy.policy-bindings/get-operations-client <client>)

Parameters:
  <client> :gcp.iam-policy.policy-bindings.core/client — A PolicyBindingsClient instance, PolicyBindingsSettings map/instance, or nil for the default client.
  <cmd>    :gcp.iam-policy.policy-bindings.core/GetOperationsClient — {:client :gcp.iam-policy.policy-bindings.core/client (opt), :op {:= :gcp.iam-policy.policy-bindings.core/GetOperationsClient} (opt)}

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'get-operations-client [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/GetOperationsClient {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/GetOperationsClient)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/GetOperationsClient <args>)"
  [& args]
  (core/execute! (core/->GetOperationsClient (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! POLICY-BINDINGS

(defn create-policy-binding-async
  "Invokes gcp.iam-policy.policy-bindings/create-policy-binding-async.

Semantics: Async · Create/Write · Admin/IAM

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
  any — OperationFuture<PolicyBinding, OperationMetadata>.

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'create-policy-binding-async [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/CreatePolicyBindingRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/CreatePolicyBindingAsync <args>)"
  [& args]
  (core/execute! (core/->CreatePolicyBindingAsync (vec args))))

(defn delete-policy-binding-async
  "Invokes gcp.iam-policy.policy-bindings/delete-policy-binding-async.

Semantics: Async · Destructive · Admin/IAM

Preferred:
  (gcp.iam-policy.policy-bindings/delete-policy-binding-async {:request {:name \"example\"}})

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
  any — OperationFuture<Empty, OperationMetadata>.

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'delete-policy-binding-async [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/DeletePolicyBindingRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/DeletePolicyBindingAsync <args>)"
  [& args]
  (core/execute! (core/->DeletePolicyBindingAsync (vec args))))

(defn get-policy-binding
  "Invokes gcp.iam-policy.policy-bindings/get-policy-binding.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-policy.policy-bindings/get-policy-binding {:request {:name \"example\"}})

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

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'get-policy-binding [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/GetPolicyBinding {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/GetPolicyBindingRequest {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/GetPolicyBinding)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/GetPolicyBinding <args>)"
  [& args]
  (core/execute! (core/->GetPolicyBinding (vec args))))

(defn list-policy-bindings
  "Invokes gcp.iam-policy.policy-bindings/list-policy-bindings.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.policy-bindings/list-policy-bindings {:request {:parent \"example\"}})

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

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'list-policy-bindings [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/ListPolicyBindings {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/ListPolicyBindingsRequest {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/ListPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/ListPolicyBindings <args>)"
  [& args]
  (core/execute! (core/->ListPolicyBindings (vec args))))

(defn search-target-policy-bindings
  "Invokes gcp.iam-policy.policy-bindings/search-target-policy-bindings.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-policy.policy-bindings/search-target-policy-bindings {:request {:parent \"example\", :target \"example\"}})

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

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'search-target-policy-bindings [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/PolicyBinding {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/SearchTargetPolicyBindings <args>)"
  [& args]
  (core/execute! (core/->SearchTargetPolicyBindings (vec args))))

(defn update-policy-binding-async
  "Invokes gcp.iam-policy.policy-bindings/update-policy-binding-async.

Semantics: Async · Update/Mutate · Admin/IAM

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
  any — OperationFuture<PolicyBinding, OperationMetadata>.

See Also:
  Validate:     (gcp.iam-policy.policy-bindings/discover :validate 'update-policy-binding-async [...])
  Schemas:      (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.policy-bindings.core/client {:depth 2})
                (gcp.iam-policy.policy-bindings/discover :schema :gcp.iam-policy.v3/UpdatePolicyBindingRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync)
                (gcp.global/explain :gcp.iam-policy.policy-bindings.core/UpdatePolicyBindingAsync <args>)"
  [& args]
  (core/execute! (core/->UpdatePolicyBindingAsync (vec args))))
