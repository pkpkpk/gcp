;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin
  {:gcp.dev/facade-hash "2d4278f7-43b5-5802-b83b-be1730c8234a"}
  (:require
   [gcp.iam-admin.core :as core]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.iam-admin."
  ([] (discovery/discover 'gcp.iam-admin))
  ([action & args] (apply discovery/discover 'gcp.iam-admin action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.iam-admin."
  []
  (manifest/build-info 'gcp.iam-admin))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM-POLICY

(defn get-iam-policy
  "Invokes gcp.iam-admin/get-iam-policy.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.iam-admin/get-iam-policy {:request {:resource \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/get-iam-policy <cmd>)
    (gcp.iam-admin/get-iam-policy <request>)
    (gcp.iam-admin/get-iam-policy <resource>)
  2 args:
    (gcp.iam-admin/get-iam-policy <client> <request>)
    (gcp.iam-admin/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>      :gcp.iam-admin.core/GetIamPolicy — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetIamPolicy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetIamPolicy)
                (gcp.global/explain :gcp.iam-admin.core/GetIamPolicy <args>)"
  [& args]
  (core/execute! (core/->GetIamPolicy (vec args))))

(defn lint-policy
  "Invokes gcp.iam-admin/lint-policy.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.iam-admin/lint-policy {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/lint-policy <cmd>)
    (gcp.iam-admin/lint-policy <request>)
  2 args:
    (gcp.iam-admin/lint-policy <client> <request>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/LintPolicy — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/LintPolicy} (opt), :request :gcp.iam-admin.v1/LintPolicyRequest (req)}
  <request> :gcp.iam-admin.v1/LintPolicyRequest — The request to lint a Cloud IAM policy object.

Returns:
  :gcp.iam-admin.v1/LintPolicyResponse.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'lint-policy [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/LintPolicy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/LintPolicyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/LintPolicyResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/LintPolicy)
                (gcp.global/explain :gcp.iam-admin.core/LintPolicy <args>)"
  [& args]
  (core/execute! (core/->LintPolicy (vec args))))

(defn set-iam-policy
  "Invokes gcp.iam-admin/set-iam-policy.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Arities:
  1 arg:
    (gcp.iam-admin/set-iam-policy <cmd>)
    (gcp.iam-admin/set-iam-policy <request>)
  2 args:
    (gcp.iam-admin/set-iam-policy <client> <request>)
    (gcp.iam-admin/set-iam-policy <resource> <policy>)
  3 args:
    (gcp.iam-admin/set-iam-policy <client> <resource> <policy>)

Parameters:
  <client>   :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>      :gcp.iam-admin.core/SetIamPolicy — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <policy>   :gcp.foreign.com.google.iam.v1/Policy
  <request>  :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/SetIamPolicy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/SetIamPolicy)
                (gcp.global/explain :gcp.iam-admin.core/SetIamPolicy <args>)"
  [& args]
  (core/execute! (core/->SetIamPolicy (vec args))))

(defn test-iam-permissions
  "Invokes gcp.iam-admin/test-iam-permissions.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Arities:
  1 arg:
    (gcp.iam-admin/test-iam-permissions <cmd>)
    (gcp.iam-admin/test-iam-permissions <request>)
  2 args:
    (gcp.iam-admin/test-iam-permissions <client> <request>)
    (gcp.iam-admin/test-iam-permissions <resource> <permissions>)
  3 args:
    (gcp.iam-admin/test-iam-permissions <client> <resource> <permissions>)

Parameters:
  <client>      :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>         :gcp.iam-admin.core/TestIamPermissions — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <permissions> [:string ...]
  <request>     :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest
  <resource>    :string

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/TestIamPermissions {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/TestIamPermissions)
                (gcp.global/explain :gcp.iam-admin.core/TestIamPermissions <args>)"
  [& args]
  (core/execute! (core/->TestIamPermissions (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! KEYS

(defn create-service-account-key
  "Invokes gcp.iam-admin/create-service-account-key.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/create-service-account-key {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/create-service-account-key <cmd>)
    (gcp.iam-admin/create-service-account-key <request>)
    (gcp.iam-admin/create-service-account-key <name>)
  2 args:
    (gcp.iam-admin/create-service-account-key <client> <request>)
    (gcp.iam-admin/create-service-account-key <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/CreateServiceAccountKey — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/CreateServiceAccountKey} (opt), :request :gcp.iam-admin.v1/CreateServiceAccountKeyRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/CreateServiceAccountKeyRequest — The service account key create request.

Returns:
  :gcp.iam-admin.v1/ServiceAccountKey.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'create-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/CreateServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/CreateServiceAccountKeyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccountKey {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/CreateServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/CreateServiceAccountKey <args>)"
  [& args]
  (core/execute! (core/->CreateServiceAccountKey (vec args))))

(defn delete-service-account-key
  "Invokes gcp.iam-admin/delete-service-account-key.

Semantics: Sync/Blocking · Destructive · Admin/IAM

Preferred:
  (gcp.iam-admin/delete-service-account-key {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/delete-service-account-key <cmd>)
    (gcp.iam-admin/delete-service-account-key <request>)
    (gcp.iam-admin/delete-service-account-key <name>)
  2 args:
    (gcp.iam-admin/delete-service-account-key <client> <request>)
    (gcp.iam-admin/delete-service-account-key <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/DeleteServiceAccountKey — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/DeleteServiceAccountKey} (opt), :request :gcp.iam-admin.v1/DeleteServiceAccountKeyRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/DeleteServiceAccountKeyRequest — The service account key delete request.

Returns:
  any — nil.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'delete-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DeleteServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DeleteServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DeleteServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/DeleteServiceAccountKey <args>)"
  [& args]
  (core/execute! (core/->DeleteServiceAccountKey (vec args))))

(defn disable-service-account-key
  "Invokes gcp.iam-admin/disable-service-account-key.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/disable-service-account-key {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/disable-service-account-key <cmd>)
    (gcp.iam-admin/disable-service-account-key <request>)
    (gcp.iam-admin/disable-service-account-key <name>)
  2 args:
    (gcp.iam-admin/disable-service-account-key <client> <request>)
    (gcp.iam-admin/disable-service-account-key <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/DisableServiceAccountKey — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/DisableServiceAccountKey} (opt), :request :gcp.iam-admin.v1/DisableServiceAccountKeyRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/DisableServiceAccountKeyRequest — The service account key disable request.

Returns:
  any — nil.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'disable-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DisableServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DisableServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DisableServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/DisableServiceAccountKey <args>)"
  [& args]
  (core/execute! (core/->DisableServiceAccountKey (vec args))))

(defn enable-service-account-key
  "Invokes gcp.iam-admin/enable-service-account-key.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/enable-service-account-key {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/enable-service-account-key <cmd>)
    (gcp.iam-admin/enable-service-account-key <request>)
    (gcp.iam-admin/enable-service-account-key <name>)
  2 args:
    (gcp.iam-admin/enable-service-account-key <client> <request>)
    (gcp.iam-admin/enable-service-account-key <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/EnableServiceAccountKey — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/EnableServiceAccountKey} (opt), :request :gcp.iam-admin.v1/EnableServiceAccountKeyRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/EnableServiceAccountKeyRequest — The service account key enable request.

Returns:
  any — nil.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'enable-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/EnableServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/EnableServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/EnableServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/EnableServiceAccountKey <args>)"
  [& args]
  (core/execute! (core/->EnableServiceAccountKey (vec args))))

(defn get-service-account-key
  "Invokes gcp.iam-admin/get-service-account-key.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/get-service-account-key {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/get-service-account-key <cmd>)
    (gcp.iam-admin/get-service-account-key <request>)
    (gcp.iam-admin/get-service-account-key <name>)
  2 args:
    (gcp.iam-admin/get-service-account-key <client> <request>)
    (gcp.iam-admin/get-service-account-key <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/GetServiceAccountKey — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/GetServiceAccountKey} (opt), :request :gcp.iam-admin.v1/GetServiceAccountKeyRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/GetServiceAccountKeyRequest — The service account key get by id request.

Returns:
  :gcp.iam-admin.v1/ServiceAccountKey.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/GetServiceAccountKeyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccountKey {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/GetServiceAccountKey <args>)"
  [& args]
  (core/execute! (core/->GetServiceAccountKey (vec args))))

(defn list-service-account-keys
  "Invokes gcp.iam-admin/list-service-account-keys.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/list-service-account-keys {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/list-service-account-keys <cmd>)
    (gcp.iam-admin/list-service-account-keys <request>)
    (gcp.iam-admin/list-service-account-keys <name>)
  2 args:
    (gcp.iam-admin/list-service-account-keys <client> <request>)
    (gcp.iam-admin/list-service-account-keys <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/ListServiceAccountKeys — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/ListServiceAccountKeys} (opt), :request :gcp.iam-admin.v1/ListServiceAccountKeysRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/ListServiceAccountKeysRequest — The service account keys list request.

Returns:
  :gcp.iam-admin.v1/ListServiceAccountKeysResponse.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'list-service-account-keys [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/ListServiceAccountKeys {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListServiceAccountKeysRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListServiceAccountKeysResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/ListServiceAccountKeys)
                (gcp.global/explain :gcp.iam-admin.core/ListServiceAccountKeys <args>)"
  [& args]
  (core/execute! (core/->ListServiceAccountKeys (vec args))))

(defn upload-service-account-key
  "Invokes gcp.iam-admin/upload-service-account-key.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/upload-service-account-key {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/upload-service-account-key <cmd>)
    (gcp.iam-admin/upload-service-account-key <request>)
  2 args:
    (gcp.iam-admin/upload-service-account-key <client> <request>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/UploadServiceAccountKey — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/UploadServiceAccountKey} (opt), :request :gcp.iam-admin.v1/UploadServiceAccountKeyRequest (req)}
  <request> :gcp.iam-admin.v1/UploadServiceAccountKeyRequest — The service account key upload request.

Returns:
  :gcp.iam-admin.v1/ServiceAccountKey.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'upload-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UploadServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UploadServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UploadServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/UploadServiceAccountKey <args>)"
  [& args]
  (core/execute! (core/->UploadServiceAccountKey (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! QUERY

(defn query-auditable-services
  "Invokes gcp.iam-admin/query-auditable-services.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/query-auditable-services {:request {:fullResourceName \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/query-auditable-services <cmd>)
    (gcp.iam-admin/query-auditable-services <request>)
    (gcp.iam-admin/query-auditable-services <fullResourceName>)
  2 args:
    (gcp.iam-admin/query-auditable-services <client> <request>)
    (gcp.iam-admin/query-auditable-services <client> <fullResourceName>)

Parameters:
  <client>           :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>              :gcp.iam-admin.core/QueryAuditableServices — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/QueryAuditableServices} (opt), :request :gcp.iam-admin.v1/QueryAuditableServicesRequest (req)}
  <fullResourceName> :string
  <request>          :gcp.iam-admin.v1/QueryAuditableServicesRequest — A request to get the list of auditable services for a resource.

Returns:
  :gcp.iam-admin.v1/QueryAuditableServicesResponse.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'query-auditable-services [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/QueryAuditableServices {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryAuditableServicesRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryAuditableServicesResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/QueryAuditableServices)
                (gcp.global/explain :gcp.iam-admin.core/QueryAuditableServices <args>)"
  [& args]
  (core/execute! (core/->QueryAuditableServices (vec args))))

(defn query-grantable-roles
  "Invokes gcp.iam-admin/query-grantable-roles.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/query-grantable-roles {:request {:fullResourceName \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/query-grantable-roles <cmd>)
    (gcp.iam-admin/query-grantable-roles <request>)
    (gcp.iam-admin/query-grantable-roles <fullResourceName>)
  2 args:
    (gcp.iam-admin/query-grantable-roles <client> <request>)
    (gcp.iam-admin/query-grantable-roles <client> <fullResourceName>)

Parameters:
  <client>           :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>              :gcp.iam-admin.core/QueryGrantableRoles — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/QueryGrantableRoles} (opt), :request :gcp.iam-admin.v1/QueryGrantableRolesRequest (req)}
  <fullResourceName> :string
  <request>          :gcp.iam-admin.v1/QueryGrantableRolesRequest — The grantable role query request.

Returns:
  lazy-seq of :gcp.iam-admin.v1/Role.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'query-grantable-roles [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/QueryGrantableRoles {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryGrantableRolesRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/QueryGrantableRoles)
                (gcp.global/explain :gcp.iam-admin.core/QueryGrantableRoles <args>)"
  [& args]
  (core/execute! (core/->QueryGrantableRoles (vec args))))

(defn query-testable-permissions
  "Invokes gcp.iam-admin/query-testable-permissions.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/query-testable-permissions {:request {:fullResourceName \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/query-testable-permissions <cmd>)
    (gcp.iam-admin/query-testable-permissions <request>)
    (gcp.iam-admin/query-testable-permissions <fullResourceName>)
  2 args:
    (gcp.iam-admin/query-testable-permissions <client> <request>)
    (gcp.iam-admin/query-testable-permissions <client> <fullResourceName>)

Parameters:
  <client>           :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>              :gcp.iam-admin.core/QueryTestablePermissions — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/QueryTestablePermissions} (opt), :request :gcp.iam-admin.v1/QueryTestablePermissionsRequest (req)}
  <fullResourceName> :string
  <request>          :gcp.iam-admin.v1/QueryTestablePermissionsRequest — A request to get permissions which can be tested on a resource.

Returns:
  lazy-seq of :gcp.iam-admin.v1/Permission.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'query-testable-permissions [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/QueryTestablePermissions {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Permission {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryTestablePermissionsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/QueryTestablePermissions)
                (gcp.global/explain :gcp.iam-admin.core/QueryTestablePermissions <args>)"
  [& args]
  (core/execute! (core/->QueryTestablePermissions (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! ROLES

(defn create-role
  "Invokes gcp.iam-admin/create-role.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/create-role {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/create-role <cmd>)
    (gcp.iam-admin/create-role <request>)
  2 args:
    (gcp.iam-admin/create-role <client> <request>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/CreateRole — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/CreateRole} (opt), :request :gcp.iam-admin.v1/CreateRoleRequest (req)}
  <request> :gcp.iam-admin.v1/CreateRoleRequest — The request to create a new role.

Returns:
  :gcp.iam-admin.v1/Role.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'create-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/CreateRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/CreateRoleRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/CreateRole)
                (gcp.global/explain :gcp.iam-admin.core/CreateRole <args>)"
  [& args]
  (core/execute! (core/->CreateRole (vec args))))

(defn delete-role
  "Invokes gcp.iam-admin/delete-role.

Semantics: Sync/Blocking · Destructive · Admin/IAM

Preferred:
  (gcp.iam-admin/delete-role {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/delete-role <cmd>)
    (gcp.iam-admin/delete-role <request>)
    (gcp.iam-admin/delete-role <name>)
  2 args:
    (gcp.iam-admin/delete-role <client> <request>)
    (gcp.iam-admin/delete-role <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/DeleteRole — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/DeleteRole} (opt), :request :gcp.iam-admin.v1/DeleteRoleRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/DeleteRoleRequest — The request to delete an existing role.

Returns:
  :gcp.iam-admin.v1/Role.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'delete-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DeleteRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DeleteRoleRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DeleteRole)
                (gcp.global/explain :gcp.iam-admin.core/DeleteRole <args>)"
  [& args]
  (core/execute! (core/->DeleteRole (vec args))))

(defn get-role
  "Invokes gcp.iam-admin/get-role.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/get-role {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/get-role <cmd>)
    (gcp.iam-admin/get-role <request>)
    (gcp.iam-admin/get-role <name>)
  2 args:
    (gcp.iam-admin/get-role <client> <request>)
    (gcp.iam-admin/get-role <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/GetRole — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/GetRole} (opt), :request :gcp.iam-admin.v1/GetRoleRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/GetRoleRequest — The request to get the definition of an existing role.

Returns:
  :gcp.iam-admin.v1/Role.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/GetRoleRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetRole)
                (gcp.global/explain :gcp.iam-admin.core/GetRole <args>)"
  [& args]
  (core/execute! (core/->GetRole (vec args))))

(defn list-roles
  "Invokes gcp.iam-admin/list-roles.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/list-roles {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/list-roles <cmd>)
    (gcp.iam-admin/list-roles <request>)
    (gcp.iam-admin/list-roles <parent>)
  2 args:
    (gcp.iam-admin/list-roles <client> <request>)
    (gcp.iam-admin/list-roles <client> <parent>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/ListRoles — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/ListRoles} (opt), :request :gcp.iam-admin.v1/ListRolesRequest (req)}
  <parent>  :string
  <request> :gcp.iam-admin.v1/ListRolesRequest — The request to get all roles defined under a resource.

Returns:
  lazy-seq of :gcp.iam-admin.v1/Role.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'list-roles [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/ListRoles {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListRolesRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/ListRoles)
                (gcp.global/explain :gcp.iam-admin.core/ListRoles <args>)"
  [& args]
  (core/execute! (core/->ListRoles (vec args))))

(defn undelete-role
  "Invokes gcp.iam-admin/undelete-role.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/undelete-role {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/undelete-role <cmd>)
    (gcp.iam-admin/undelete-role <request>)
    (gcp.iam-admin/undelete-role <name>)
  2 args:
    (gcp.iam-admin/undelete-role <client> <request>)
    (gcp.iam-admin/undelete-role <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/UndeleteRole — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/UndeleteRole} (opt), :request :gcp.iam-admin.v1/UndeleteRoleRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/UndeleteRoleRequest — The request to undelete an existing role.

Returns:
  :gcp.iam-admin.v1/Role.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'undelete-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UndeleteRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UndeleteRoleRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UndeleteRole)
                (gcp.global/explain :gcp.iam-admin.core/UndeleteRole <args>)"
  [& args]
  (core/execute! (core/->UndeleteRole (vec args))))

(defn update-role
  "Invokes gcp.iam-admin/update-role.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/update-role {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/update-role <cmd>)
    (gcp.iam-admin/update-role <request>)
  2 args:
    (gcp.iam-admin/update-role <client> <request>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/UpdateRole — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/UpdateRole} (opt), :request :gcp.iam-admin.v1/UpdateRoleRequest (req)}
  <request> :gcp.iam-admin.v1/UpdateRoleRequest — The request to update a role.

Returns:
  :gcp.iam-admin.v1/Role.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'update-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UpdateRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UpdateRoleRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UpdateRole)
                (gcp.global/explain :gcp.iam-admin.core/UpdateRole <args>)"
  [& args]
  (core/execute! (core/->UpdateRole (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! SERVICE-ACCOUNTS

(defn create-service-account
  "Invokes gcp.iam-admin/create-service-account.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/create-service-account {:request {:accountId \"example\", :name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/create-service-account <cmd>)
    (gcp.iam-admin/create-service-account <request>)
  2 args:
    (gcp.iam-admin/create-service-account <client> <request>)
    (gcp.iam-admin/create-service-account <name> <accountId>)
  3 args:
    (gcp.iam-admin/create-service-account <client> <name> <accountId>)

Parameters:
  <accountId> :string
  <client>    :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>       :gcp.iam-admin.core/CreateServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/CreateServiceAccount} (opt), :request :gcp.iam-admin.v1/CreateServiceAccountRequest (req)}
  <name>      :string
  <request>   :gcp.iam-admin.v1/CreateServiceAccountRequest — The service account create request.

Returns:
  :gcp.iam-admin.v1/ServiceAccount.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'create-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/CreateServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/CreateServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/CreateServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/CreateServiceAccount <args>)"
  [& args]
  (core/execute! (core/->CreateServiceAccount (vec args))))

(defn delete-service-account
  "Invokes gcp.iam-admin/delete-service-account.

Semantics: Sync/Blocking · Destructive · Admin/IAM

Preferred:
  (gcp.iam-admin/delete-service-account {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/delete-service-account <cmd>)
    (gcp.iam-admin/delete-service-account <request>)
    (gcp.iam-admin/delete-service-account <name>)
  2 args:
    (gcp.iam-admin/delete-service-account <client> <request>)
    (gcp.iam-admin/delete-service-account <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/DeleteServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/DeleteServiceAccount} (opt), :request :gcp.iam-admin.v1/DeleteServiceAccountRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/DeleteServiceAccountRequest — The service account delete request.

Returns:
  any — nil.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'delete-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DeleteServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DeleteServiceAccountRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DeleteServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/DeleteServiceAccount <args>)"
  [& args]
  (core/execute! (core/->DeleteServiceAccount (vec args))))

(defn disable-service-account
  "Invokes gcp.iam-admin/disable-service-account.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/disable-service-account {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/disable-service-account <cmd>)
    (gcp.iam-admin/disable-service-account <request>)
    (gcp.iam-admin/disable-service-account <name>)
  2 args:
    (gcp.iam-admin/disable-service-account <client> <request>)
    (gcp.iam-admin/disable-service-account <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/DisableServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/DisableServiceAccount} (opt), :request :gcp.iam-admin.v1/DisableServiceAccountRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/DisableServiceAccountRequest — The service account disable request.

Returns:
  any — nil.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'disable-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DisableServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DisableServiceAccountRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DisableServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/DisableServiceAccount <args>)"
  [& args]
  (core/execute! (core/->DisableServiceAccount (vec args))))

(defn enable-service-account
  "Invokes gcp.iam-admin/enable-service-account.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/enable-service-account {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/enable-service-account <cmd>)
    (gcp.iam-admin/enable-service-account <request>)
    (gcp.iam-admin/enable-service-account <name>)
  2 args:
    (gcp.iam-admin/enable-service-account <client> <request>)
    (gcp.iam-admin/enable-service-account <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/EnableServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/EnableServiceAccount} (opt), :request :gcp.iam-admin.v1/EnableServiceAccountRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/EnableServiceAccountRequest — The service account enable request.

Returns:
  any — nil.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'enable-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/EnableServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/EnableServiceAccountRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/EnableServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/EnableServiceAccount <args>)"
  [& args]
  (core/execute! (core/->EnableServiceAccount (vec args))))

(defn get-service-account
  "Invokes gcp.iam-admin/get-service-account.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/get-service-account {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/get-service-account <cmd>)
    (gcp.iam-admin/get-service-account <request>)
    (gcp.iam-admin/get-service-account <name>)
  2 args:
    (gcp.iam-admin/get-service-account <client> <request>)
    (gcp.iam-admin/get-service-account <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/GetServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/GetServiceAccount} (opt), :request :gcp.iam-admin.v1/GetServiceAccountRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/GetServiceAccountRequest — The service account get request.

Returns:
  :gcp.iam-admin.v1/ServiceAccount.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/GetServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/GetServiceAccount <args>)"
  [& args]
  (core/execute! (core/->GetServiceAccount (vec args))))

(defn list-service-accounts
  "Invokes gcp.iam-admin/list-service-accounts.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/list-service-accounts {:request {:name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-admin/list-service-accounts <cmd>)
    (gcp.iam-admin/list-service-accounts <request>)
    (gcp.iam-admin/list-service-accounts <name>)
  2 args:
    (gcp.iam-admin/list-service-accounts <client> <request>)
    (gcp.iam-admin/list-service-accounts <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/ListServiceAccounts — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/ListServiceAccounts} (opt), :request :gcp.iam-admin.v1/ListServiceAccountsRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/ListServiceAccountsRequest — The service account list request.

Returns:
  lazy-seq of :gcp.iam-admin.v1/ServiceAccount.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'list-service-accounts [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/ListServiceAccounts {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListServiceAccountsRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/ListServiceAccounts)
                (gcp.global/explain :gcp.iam-admin.core/ListServiceAccounts <args>)"
  [& args]
  (core/execute! (core/->ListServiceAccounts (vec args))))

(defn patch-service-account
  "Invokes gcp.iam-admin/patch-service-account.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/patch-service-account {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/patch-service-account <cmd>)
    (gcp.iam-admin/patch-service-account <request>)
  2 args:
    (gcp.iam-admin/patch-service-account <client> <request>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/PatchServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/PatchServiceAccount} (opt), :request :gcp.iam-admin.v1/PatchServiceAccountRequest (req)}
  <request> :gcp.iam-admin.v1/PatchServiceAccountRequest — The service account patch request.

Returns:
  :gcp.iam-admin.v1/ServiceAccount.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'patch-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/PatchServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/PatchServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/PatchServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/PatchServiceAccount <args>)"
  [& args]
  (core/execute! (core/->PatchServiceAccount (vec args))))

(defn undelete-service-account
  "Invokes gcp.iam-admin/undelete-service-account.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/undelete-service-account {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/undelete-service-account <cmd>)
    (gcp.iam-admin/undelete-service-account <request>)
    (gcp.iam-admin/undelete-service-account <name>)
  2 args:
    (gcp.iam-admin/undelete-service-account <client> <request>)
    (gcp.iam-admin/undelete-service-account <client> <name>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/UndeleteServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/UndeleteServiceAccount} (opt), :request :gcp.iam-admin.v1/UndeleteServiceAccountRequest (req)}
  <name>    :string
  <request> :gcp.iam-admin.v1/UndeleteServiceAccountRequest — The service account undelete request.

Returns:
  :gcp.iam-admin.v1/UndeleteServiceAccountResponse.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'undelete-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UndeleteServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UndeleteServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UndeleteServiceAccountResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UndeleteServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/UndeleteServiceAccount <args>)"
  [& args]
  (core/execute! (core/->UndeleteServiceAccount (vec args))))

(defn update-service-account
  "Invokes gcp.iam-admin/update-service-account.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/update-service-account {:request {}})

Arities:
  1 arg:
    (gcp.iam-admin/update-service-account <cmd>)
    (gcp.iam-admin/update-service-account <request>)
  2 args:
    (gcp.iam-admin/update-service-account <client> <request>)

Parameters:
  <client>  :gcp.iam-admin.core/client — A IAMClient instance, IAMSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-admin.core/UpdateServiceAccount — {:client :gcp.iam-admin.core/client (opt), :op {:= :gcp.iam-admin.core/UpdateServiceAccount} (opt), :request :gcp.iam-admin.v1/ServiceAccount (req)}
  <request> :gcp.iam-admin.v1/ServiceAccount — An IAM service account.

Returns:
  :gcp.iam-admin.v1/ServiceAccount.

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'update-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UpdateServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UpdateServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/UpdateServiceAccount <args>)"
  [& args]
  (core/execute! (core/->UpdateServiceAccount (vec args))))
