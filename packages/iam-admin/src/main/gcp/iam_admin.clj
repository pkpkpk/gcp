;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin
  {:gcp.dev/facade-hash "2a78e6d3-94cb-55cc-bcc6-baa7c041e686"}
  (:require
   [gcp.iam-admin.core :as core]
   [gcp.global :as g]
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
  "Gets the IAM policy attached to a resource such as a ServiceAccount.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.iam-admin/get-iam-policy \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/get-iam-policy {:resource \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"})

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

Examples:
  ;; Get IAM policy for a service account by resource string
  (gcp.iam-admin/get-iam-policy \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\")
  ;; Get IAM policy using a request map
  (gcp.iam-admin/get-iam-policy {:request {:resource \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"}})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetIamPolicy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetIamPolicy)
                (gcp.global/explain :gcp.iam-admin.core/GetIamPolicy <args>)
  Docs:         https://cloud.google.com/resource-manager/reference/rest/v1/projects/getIamPolicy
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn lint-policy
  "Lints and validates an IAM policy, checking condition expressions for role bindings.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.iam-admin/lint-policy {:fullResourceName \"//cloudresourcemanager.googleapis.com/projects/my-project\"})
  (gcp.iam-admin/lint-policy nil {:fullResourceName \"//cloudresourcemanager.googleapis.com/projects/my-project\"})

Pitfalls:
  - Returns a successful HTTP 200 response even when linter issues or policy errors are detected.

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

Examples:
  ;; Lint an IAM policy for a GCP project resource
  (gcp.iam-admin/lint-policy {:fullResourceName \"//cloudresourcemanager.googleapis.com/projects/my-project\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'lint-policy [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/LintPolicy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/LintPolicyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/LintPolicyResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/LintPolicy)
                (gcp.global/explain :gcp.iam-admin.core/LintPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/LintPolicy}
  ([cmd]
   (g/check-return! (:returns core/LintPolicy-command)
                    (core/execute! (core/->LintPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/LintPolicy-command)
                    (core/execute! (core/->LintPolicy [client request])))))

(defn set-iam-policy
  "Sets the IAM policy attached to a ServiceAccount, granting or revoking access.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/set-iam-policy \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" {:etag \"etag-value\" :version 1})
  (gcp.iam-admin/set-iam-policy nil \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" {:etag \"etag-value\" :version 1})

Pitfalls:
  - The policy is limited to a few tens of kilobytes; empty policies may be rejected by certain services.
  - Requires correct formatting of the resource name (e.g., projects/-/serviceAccounts/[ACCOUNT]).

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

Examples:
  ;; Set IAM policy on a service account
  (gcp.iam-admin/set-iam-policy
   \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"
   {:etag \"CgUIAhIDGgQ=\" :version 1 :bindings []})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/SetIamPolicy {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/SetIamPolicy)
                (gcp.global/explain :gcp.iam-admin.core/SetIamPolicy <args>)
  Docs:         https://cloud.google.com/iam/help/access/manage-other-resources
                https://cloud.google.com/iam/help/service-accounts/granting-access-to-service-accounts
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request]))))
  ([client resource policy]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client resource policy])))))

(defn test-iam-permissions
  "Tests whether the caller has the specified permissions on a ServiceAccount resource.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.iam-admin/test-iam-permissions \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" [\"iam.serviceAccounts.get\"])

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

Examples:
  (gcp.iam-admin/test-iam-permissions \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" [\"iam.serviceAccounts.get\"])
  ;; => {:permissions [\"iam.serviceAccounts.get\"]}

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/TestIamPermissions {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/TestIamPermissions)
                (gcp.global/explain :gcp.iam-admin.core/TestIamPermissions <args>)
  Docs:         https://cloud.google.com/iam/docs/overview#permissions
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request]))))
  ([client resource permissions]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client resource permissions])))))

#!----------------------------------------------------------------------------------------------------------------------
#! KEYS

(defn create-service-account-key
  "Creates a new service account key for a specified service account.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/create-service-account-key {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"})
  (gcp.iam-admin/create-service-account-key nil {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\", :privateKeyType \"TYPE_GOOGLE_CREDENTIALS_FILE\", :keyAlgorithm \"KEY_ALG_RSA_2048\"})

Pitfalls:
  - The private key data is returned only once upon creation; store it securely immediately as it cannot be retrieved later.
  - Map keys must be camelCase (e.g., :privateKeyType, :keyAlgorithm).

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

Examples:
  ;; Create a service account key using request map
  (gcp.iam-admin/create-service-account-key {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"})
  ;; Create a service account key specifying client, key type, and algorithm
  (gcp.iam-admin/create-service-account-key nil {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\", :privateKeyType \"TYPE_GOOGLE_CREDENTIALS_FILE\", :keyAlgorithm \"KEY_ALG_RSA_2048\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'create-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/CreateServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/CreateServiceAccountKeyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccountKey {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/CreateServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/CreateServiceAccountKey <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/CreateServiceAccountKey}
  ([cmd]
   (g/check-return! (:returns core/CreateServiceAccountKey-command)
                    (core/execute! (core/->CreateServiceAccountKey [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateServiceAccountKey-command)
                    (core/execute! (core/->CreateServiceAccountKey [client request])))))

(defn delete-service-account-key
  "Deletes a ServiceAccountKey. Does not revoke short-lived credentials issued based on the key.

Semantics: Sync/Blocking · Destructive · Admin/IAM

Preferred:
  (gcp.iam-admin/delete-service-account-key \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com/keys/my-key\")
  (gcp.iam-admin/delete-service-account-key {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com/keys/my-key\"})

Pitfalls:
  - Deleting a service account key does not revoke short-lived credentials already issued.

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
  nil.

Examples:
  ;; Delete a service account key by resource name string
  (gcp.iam-admin/delete-service-account-key \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com/keys/my-key\")
  ;; Delete a service account key using a request map
  (gcp.iam-admin/delete-service-account-key {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com/keys/my-key\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'delete-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DeleteServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DeleteServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DeleteServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/DeleteServiceAccountKey <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/DeleteServiceAccountKey}
  ([cmd]
   (g/check-return! (:returns core/DeleteServiceAccountKey-command)
                    (core/execute! (core/->DeleteServiceAccountKey [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteServiceAccountKey-command)
                    (core/execute! (core/->DeleteServiceAccountKey [client request])))))

(defn disable-service-account-key
  "Disables a service account key. A disabled key can be re-enabled using enable-service-account-key.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/disable-service-account-key \"projects/my-project/serviceAccounts/sa@my-project.iam.gserviceaccount.com/keys/1234567890\")
  (gcp.iam-admin/disable-service-account-key {:name \"projects/my-project/serviceAccounts/sa@my-project.iam.gserviceaccount.com/keys/1234567890\"})

Pitfalls:
  - Disabling a key immediately revokes authentication capabilities for any application using that key.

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
  nil.

Examples:
  ;; Disable a service account key by key resource name
  (gcp.iam-admin/disable-service-account-key
    \"projects/my-project/serviceAccounts/sa@my-project.iam.gserviceaccount.com/keys/1234567890\")
  ;; Disable a service account key using a request map
  (gcp.iam-admin/disable-service-account-key
    {:name \"projects/my-project/serviceAccounts/sa@my-project.iam.gserviceaccount.com/keys/1234567890\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'disable-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DisableServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DisableServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DisableServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/DisableServiceAccountKey <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/DisableServiceAccountKey}
  ([cmd]
   (g/check-return! (:returns core/DisableServiceAccountKey-command)
                    (core/execute! (core/->DisableServiceAccountKey [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DisableServiceAccountKey-command)
                    (core/execute! (core/->DisableServiceAccountKey [client request])))))

(defn enable-service-account-key
  "Enable a ServiceAccountKey.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/enable-service-account-key \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/my-key\")
  (gcp.iam-admin/enable-service-account-key {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/my-key\"})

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
  nil.

Examples:
  ;; Enable a service account key by resource name string
  (gcp.iam-admin/enable-service-account-key \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/my-key\")
  ;; Enable a service account key using a request map
  (gcp.iam-admin/enable-service-account-key {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/my-key\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'enable-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/EnableServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/EnableServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/EnableServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/EnableServiceAccountKey <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/EnableServiceAccountKey}
  ([cmd]
   (g/check-return! (:returns core/EnableServiceAccountKey-command)
                    (core/execute! (core/->EnableServiceAccountKey [cmd]))))
  ([client request]
   (g/check-return! (:returns core/EnableServiceAccountKey-command)
                    (core/execute! (core/->EnableServiceAccountKey [client request])))))

(defn get-service-account-key
  "Gets a service account key.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/get-service-account-key {:name \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/123\"})
  (gcp.iam-admin/get-service-account-key \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/123\")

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

Examples:
  ;; Get a service account key by its resource name
  (gcp.iam-admin/get-service-account-key \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/123\")
  ;; Get a service account key with an explicit public key type
  (gcp.iam-admin/get-service-account-key {:name \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com/keys/123\" :publicKeyType \"TYPE_X509_PEM_FILE\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/GetServiceAccountKeyRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccountKey {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/GetServiceAccountKey <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/GetServiceAccountKey}
  ([cmd]
   (g/check-return! (:returns core/GetServiceAccountKey-command)
                    (core/execute! (core/->GetServiceAccountKey [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetServiceAccountKey-command)
                    (core/execute! (core/->GetServiceAccountKey [client request])))))

(defn list-service-account-keys
  "Lists every ServiceAccountKey for a service account.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/list-service-account-keys \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/list-service-account-keys {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\" :keyTypes [\"USER_MANAGED\"]})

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

Examples:
  ;; List all keys for a service account
  (gcp.iam-admin/list-service-account-keys \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  ;; List only user-managed keys for a service account using a request map
  (gcp.iam-admin/list-service-account-keys {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\" :keyTypes [\"USER_MANAGED\"]})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'list-service-account-keys [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/ListServiceAccountKeys {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListServiceAccountKeysRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListServiceAccountKeysResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/ListServiceAccountKeys)
                (gcp.global/explain :gcp.iam-admin.core/ListServiceAccountKeys <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/ListServiceAccountKeys}
  ([cmd]
   (g/check-return! (:returns core/ListServiceAccountKeys-command)
                    (core/execute! (core/->ListServiceAccountKeys [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListServiceAccountKeys-command)
                    (core/execute! (core/->ListServiceAccountKeys [client request])))))

(defn upload-service-account-key
  "Uploads the public key portion of a user-managed key pair wrapped in an X.509 v3 certificate and associates it with a service account.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/upload-service-account-key {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\", :publicKeyData \"-----BEGIN CERTIFICATE-----\\n...\\n-----END CERTIFICATE-----\"})
  (gcp.iam-admin/upload-service-account-key {:endpoint \"iam.googleapis.com:443\"} {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\", :publicKeyData \"-----BEGIN CERTIFICATE-----\\n...\\n-----END CERTIFICATE-----\"})

Pitfalls:
  - :publicKeyData must be an RSA public key wrapped in an X.509 v3 certificate, including header and footer lines.
  - Map keys use camelCase (:name, :publicKeyData).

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

Examples:
  ;; Upload an RSA public certificate to a service account using 1-arity request
  (gcp.iam-admin/upload-service-account-key
    {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"
     :publicKeyData \"-----BEGIN CERTIFICATE-----\\nMIIC...\\n-----END CERTIFICATE-----\"})
  ;; Upload with explicit client settings using 2-arity (client request)
  (gcp.iam-admin/upload-service-account-key
    {:endpoint \"iam.googleapis.com:443\"}
    {:name \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"
     :publicKeyData \"-----BEGIN CERTIFICATE-----\\nMIIC...\\n-----END CERTIFICATE-----\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'upload-service-account-key [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UploadServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccountKey {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UploadServiceAccountKeyRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UploadServiceAccountKey)
                (gcp.global/explain :gcp.iam-admin.core/UploadServiceAccountKey <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/UploadServiceAccountKey}
  ([cmd]
   (g/check-return! (:returns core/UploadServiceAccountKey-command)
                    (core/execute! (core/->UploadServiceAccountKey [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UploadServiceAccountKey-command)
                    (core/execute! (core/->UploadServiceAccountKey [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! QUERY

(defn query-auditable-services
  "Returns a list of services that allow you to opt into audit logs that are not generated by default.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/query-auditable-services \"//cloudresourcemanager.googleapis.com/projects/my-project\")
  (gcp.iam-admin/query-auditable-services {:fullResourceName \"//cloudresourcemanager.googleapis.com/projects/my-project\"})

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

Examples:
  ;; Query auditable services for a GCP project resource
  (gcp.iam-admin/query-auditable-services \"//cloudresourcemanager.googleapis.com/projects/my-project\")

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'query-auditable-services [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/QueryAuditableServices {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryAuditableServicesRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryAuditableServicesResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/QueryAuditableServices)
                (gcp.global/explain :gcp.iam-admin.core/QueryAuditableServices <args>)
  Docs:         https://cloud.google.com/logging/docs/audit
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/QueryAuditableServices}
  ([cmd]
   (g/check-return! (:returns core/QueryAuditableServices-command)
                    (core/execute! (core/->QueryAuditableServices [cmd]))))
  ([client request]
   (g/check-return! (:returns core/QueryAuditableServices-command)
                    (core/execute! (core/->QueryAuditableServices [client request])))))

(defn query-grantable-roles
  "Lists roles that can be granted on a Google Cloud resource.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/query-grantable-roles \"//cloudresourcemanager.googleapis.com/projects/my-project\")
  (gcp.iam-admin/query-grantable-roles {:fullResourceName \"//cloudresourcemanager.googleapis.com/projects/my-project\"})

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

Examples:
  ;; Query grantable roles by full resource name
  (gcp.iam-admin/query-grantable-roles \"//cloudresourcemanager.googleapis.com/projects/my-project\")
  ;; Query grantable roles with a request map
  (gcp.iam-admin/query-grantable-roles {:fullResourceName \"//cloudresourcemanager.googleapis.com/projects/my-project\" :pageSize 50 :view \"BASIC\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'query-grantable-roles [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/QueryGrantableRoles {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryGrantableRolesRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/QueryGrantableRoles)
                (gcp.global/explain :gcp.iam-admin.core/QueryGrantableRoles <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/QueryGrantableRoles}
  ([cmd]
   (g/check-return! (:returns core/QueryGrantableRoles-command)
                    (core/execute! (core/->QueryGrantableRoles [cmd]))))
  ([client request]
   (g/check-return! (:returns core/QueryGrantableRoles-command)
                    (core/execute! (core/->QueryGrantableRoles [client request])))))

(defn query-testable-permissions
  "Lists every permission that you can test on a resource (where you can check whether a principal has that permission).

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/query-testable-permissions \"//cloudresourcemanager.googleapis.com/projects/my-project\")
  (gcp.iam-admin/query-testable-permissions {:fullResourceName \"//cloudresourcemanager.googleapis.com/projects/my-project\" :pageSize 100})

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

Examples:
  ;; Query testable permissions for a specific GCP project resource
  (gcp.iam-admin/query-testable-permissions \"//cloudresourcemanager.googleapis.com/projects/my-project\")

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'query-testable-permissions [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/QueryTestablePermissions {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Permission {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/QueryTestablePermissionsRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/QueryTestablePermissions)
                (gcp.global/explain :gcp.iam-admin.core/QueryTestablePermissions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/QueryTestablePermissions}
  ([cmd]
   (g/check-return! (:returns core/QueryTestablePermissions-command)
                    (core/execute! (core/->QueryTestablePermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/QueryTestablePermissions-command)
                    (core/execute! (core/->QueryTestablePermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! ROLES

(defn create-role
  "Creates a new custom role at the project or organization level.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/create-role {:parent \"projects/my-project\" :roleId \"myRoleId\" :role {:title \"My Role\"}})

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

Examples:
  (gcp.iam-admin/create-role {:parent \"projects/my-project\" :roleId \"customRole\" :role {:title \"Custom Admin\" :description \"Custom description\"}}) ;; => {:name \"projects/my-project/roles/customRole\" ...}

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'create-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/CreateRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/CreateRoleRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/CreateRole)
                (gcp.global/explain :gcp.iam-admin.core/CreateRole <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/CreateRole}
  ([cmd]
   (g/check-return! (:returns core/CreateRole-command)
                    (core/execute! (core/->CreateRole [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateRole-command)
                    (core/execute! (core/->CreateRole [client request])))))

(defn delete-role
  "Deletes a custom IAM role at the project or organization level. Deleted roles enter a 7-day soft-delete window before permanent removal.

Semantics: Sync/Blocking · Destructive · Admin/IAM

Preferred:
  (gcp.iam-admin/delete-role \"projects/my-project/roles/customRole\")
  (gcp.iam-admin/delete-role {:request {:name \"projects/my-project/roles/customRole\"}})

Pitfalls:
  - Only deletes custom roles; predefined GCP roles cannot be deleted.
  - Custom roles enter a 7-day soft-deleted state during which they can be undeleted before permanent removal.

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

Examples:
  ;; Delete a custom role by name string
  (gcp.iam-admin/delete-role \"projects/my-project/roles/customRole\")
  ;; Delete a custom role using a request map
  (gcp.iam-admin/delete-role {:name \"projects/my-project/roles/customRole\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'delete-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DeleteRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DeleteRoleRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DeleteRole)
                (gcp.global/explain :gcp.iam-admin.core/DeleteRole <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/DeleteRole}
  ([cmd]
   (g/check-return! (:returns core/DeleteRole-command)
                    (core/execute! (core/->DeleteRole [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteRole-command)
                    (core/execute! (core/->DeleteRole [client request])))))

(defn get-role
  "Gets the definition of an IAM role.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/get-role \"roles/viewer\")
  (gcp.iam-admin/get-role nil {:name \"roles/viewer\"})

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

Examples:
  ;; Get a predefined IAM role definition
  (gcp.iam-admin/get-role \"roles/viewer\")
  ;; Get a project custom role definition using a request map
  (gcp.iam-admin/get-role nil {:name \"projects/my-project-id/roles/my-custom-role\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/GetRoleRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetRole)
                (gcp.global/explain :gcp.iam-admin.core/GetRole <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/GetRole}
  ([cmd]
   (g/check-return! (:returns core/GetRole-command)
                    (core/execute! (core/->GetRole [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetRole-command)
                    (core/execute! (core/->GetRole [client request])))))

(defn list-roles
  "Lists predefined IAM roles or custom roles defined for an organization or project.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/list-roles {:parent \"projects/my-project-id\"})

Pitfalls:
  - The parent parameter format dictates the response: empty string \"\" returns predefined IAM roles, \"projects/{PROJECT_ID}\" returns project custom roles, and \"organizations/{ORGANIZATION_ID}\" returns organization custom roles. Wildcards are invalid.
  - By default view is \"BASIC\". Set view to \"FULL\" to include the includedPermissions list for each role.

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

Examples:
  ;; List custom roles for a project
  (gcp.iam-admin/list-roles {:parent \"projects/my-project-id\", :pageSize 100})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'list-roles [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/ListRoles {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListRolesRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/ListRoles)
                (gcp.global/explain :gcp.iam-admin.core/ListRoles <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/ListRoles}
  ([cmd]
   (g/check-return! (:returns core/ListRoles-command)
                    (core/execute! (core/->ListRoles [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListRoles-command)
                    (core/execute! (core/->ListRoles [client request])))))

(defn undelete-role
  "Undeletes a custom IAM role.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/undelete-role \"projects/my-project/roles/my_custom_role\")
  (gcp.iam-admin/undelete-role nil {:name \"projects/my-project/roles/my_custom_role\"})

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

Examples:
  ;; Undelete a project-level custom role by name
  (gcp.iam-admin/undelete-role \"projects/my-project/roles/my_custom_role\")
  ;; Undelete an organization-level custom role using a request map
  (gcp.iam-admin/undelete-role {:name \"organizations/123456/roles/my_custom_role\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'undelete-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UndeleteRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UndeleteRoleRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UndeleteRole)
                (gcp.global/explain :gcp.iam-admin.core/UndeleteRole <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/UndeleteRole}
  ([cmd]
   (g/check-return! (:returns core/UndeleteRole-command)
                    (core/execute! (core/->UndeleteRole [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UndeleteRole-command)
                    (core/execute! (core/->UndeleteRole [client request])))))

(defn update-role
  "Updates the definition of a custom IAM role.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/update-role {:name \"projects/my-project/roles/myRole\" :role {:title \"Updated Role Title\"} :updateMask [\"title\"]})
  (gcp.iam-admin/update-role {:request {:name \"projects/my-project/roles/myRole\" :role {:title \"Updated Role Title\"} :updateMask [\"title\"]}})

Pitfalls:
  - The name parameter must be a full project or organization role path: projects/{PROJECT_ID}/roles/{ROLE_ID} or organizations/{ORG_ID}/roles/{ROLE_ID}.
  - The updateMask field expects a vector of string field paths (e.g. [\"title\" \"description\"]), not a FieldMask map.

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

Examples:
  (comment
    ;; Update a custom role's title using an update mask
    (gcp.iam-admin/update-role
      {:name \"projects/my-project/roles/myRole\"
       :role {:title \"Updated Role Title\"}
       :updateMask [\"title\"]}))

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'update-role [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UpdateRole {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/Role {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UpdateRoleRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UpdateRole)
                (gcp.global/explain :gcp.iam-admin.core/UpdateRole <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/UpdateRole}
  ([cmd]
   (g/check-return! (:returns core/UpdateRole-command)
                    (core/execute! (core/->UpdateRole [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateRole-command)
                    (core/execute! (core/->UpdateRole [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! SERVICE-ACCOUNTS

(defn create-service-account
  "Creates a ServiceAccount.

Semantics: Sync/Blocking · Create/Write · Admin/IAM

Preferred:
  (gcp.iam-admin/create-service-account \"projects/my-project\" \"my-account-id\")
  (gcp.iam-admin/create-service-account {:name \"projects/my-project\" :accountId \"my-account-id\"})

Pitfalls:
  - Requires 6-30 characters matching `[a-z]([-a-z0-9]*[a-z0-9])` for the accountId.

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

Examples:
  (gcp.iam-admin/create-service-account \"projects/my-project\" \"my-account-id\")

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'create-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/CreateServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/CreateServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/CreateServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/CreateServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/CreateServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/CreateServiceAccount-command)
                    (core/execute! (core/->CreateServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateServiceAccount-command)
                    (core/execute! (core/->CreateServiceAccount [client request]))))
  ([client name accountId]
   (g/check-return! (:returns core/CreateServiceAccount-command)
                    (core/execute! (core/->CreateServiceAccount [client name accountId])))))

(defn delete-service-account
  "Deletes a ServiceAccount. Warning: Deleted service accounts are permanently removed after 30 days and cannot be recovered.

Semantics: Sync/Blocking · Destructive · Admin/IAM

Preferred:
  (gcp.iam-admin/delete-service-account \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/delete-service-account {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\"})

Pitfalls:
  - Deleted service accounts are permanently removed by IAM after 30 days; consider using disable-service-account first.
  - Using '-' as a wildcard for PROJECT_ID in the name infers the project from the account.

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
  nil.

Examples:
  ;; Delete a service account by its resource name string
  (gcp.iam-admin/delete-service-account \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  ;; Delete a service account using a request map
  (gcp.iam-admin/delete-service-account {:request {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\"}})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'delete-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DeleteServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DeleteServiceAccountRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DeleteServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/DeleteServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/DeleteServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/DeleteServiceAccount-command)
                    (core/execute! (core/->DeleteServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteServiceAccount-command)
                    (core/execute! (core/->DeleteServiceAccount [client request])))))

(defn disable-service-account
  "Disables a service account immediately, preventing its use for authentication and API access.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/disable-service-account \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/disable-service-account {:name \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\"})

Pitfalls:
  - Destructive action: disables the service account immediately; any applications using it will lose access to Google Cloud resources.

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
  nil.

Examples:
  (gcp.iam-admin/disable-service-account \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/disable-service-account {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'disable-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/DisableServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/DisableServiceAccountRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/DisableServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/DisableServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/DisableServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/DisableServiceAccount-command)
                    (core/execute! (core/->DisableServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DisableServiceAccount-command)
                    (core/execute! (core/->DisableServiceAccount [client request])))))

(defn enable-service-account
  "Enables a disabled IAM service account. No-op if already enabled.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/enable-service-account \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/enable-service-account {:name \"projects/-/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\"})

Pitfalls:
  - Cannot enable service accounts disabled by Google (e.g. due to compromise).
  - Using '-' as a wildcard for PROJECT_ID infers the project from the account name.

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
  nil.

Examples:
  ;; Enable a service account by name
  (gcp.iam-admin/enable-service-account \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'enable-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/EnableServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/EnableServiceAccountRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/EnableServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/EnableServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/EnableServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/EnableServiceAccount-command)
                    (core/execute! (core/->EnableServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/EnableServiceAccount-command)
                    (core/execute! (core/->EnableServiceAccount [client request])))))

(defn get-service-account
  "Gets a ServiceAccount by its resource name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.iam-admin/get-service-account \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/get-service-account {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\"})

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

Examples:
  ;; Get service account by resource name string
  (gcp.iam-admin/get-service-account \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\")
  (gcp.iam-admin/get-service-account {:name \"projects/my-project/serviceAccounts/my-account@my-project.iam.gserviceaccount.com\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'get-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/GetServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/GetServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/GetServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/GetServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/GetServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/GetServiceAccount-command)
                    (core/execute! (core/->GetServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetServiceAccount-command)
                    (core/execute! (core/->GetServiceAccount [client request])))))

(defn list-service-accounts
  "Lists every ServiceAccount that belongs to a specific project.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.iam-admin/list-service-accounts \"projects/my-project-123\")
  (gcp.iam-admin/list-service-accounts {:name \"projects/my-project-123\"})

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

Examples:
  ;; List service accounts for a project using just the name string
  (gcp.iam-admin/list-service-accounts \"projects/my-project-123\")
  ;; List service accounts using a request map with pagination
  (gcp.iam-admin/list-service-accounts {:name \"projects/my-project-123\" :pageSize 50})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'list-service-accounts [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/ListServiceAccounts {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ListServiceAccountsRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/ListServiceAccounts)
                (gcp.global/explain :gcp.iam-admin.core/ListServiceAccounts <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/ListServiceAccounts}
  ([cmd]
   (g/check-return! (:returns core/ListServiceAccounts-command)
                    (core/execute! (core/->ListServiceAccounts [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListServiceAccounts-command)
                    (core/execute! (core/->ListServiceAccounts [client request])))))

(defn patch-service-account
  "Patches a ServiceAccount.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/patch-service-account {:request {:serviceAccount {:name \"projects/-/serviceAccounts/example@example.com\" :displayName \"New Name\"} :updateMask [\"display_name\"]}})
  (gcp.iam-admin/patch-service-account nil {:serviceAccount {:name \"projects/-/serviceAccounts/example@example.com\" :description \"New Description\"} :updateMask [\"description\"]})

Pitfalls:
  - You can patch only the `display_name` and `description` fields. You must use the `update_mask` field to specify which of these fields you want to patch.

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

Examples:
  ;; Patch a service account display name
  (gcp.iam-admin/patch-service-account
    {:request
     {:serviceAccount
      {:name \"projects/my-project/serviceAccounts/sa@my-project.iam.gserviceaccount.com\"
       :displayName \"Updated Name\"}
      :updateMask [\"display_name\"]}})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'patch-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/PatchServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/PatchServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/PatchServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/PatchServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/PatchServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/PatchServiceAccount-command)
                    (core/execute! (core/->PatchServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/PatchServiceAccount-command)
                    (core/execute! (core/->PatchServiceAccount [client request])))))

(defn undelete-service-account
  "Restores a deleted service account. Note that restoration is not always possible and deleted accounts are permanently removed after 30 days.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/undelete-service-account \"projects/my-project/serviceAccounts/123456789\")
  (gcp.iam-admin/undelete-service-account nil {:name \"projects/my-project/serviceAccounts/123456789\"})

Pitfalls:
  - It is not always possible to restore a deleted service account; use as a last resort.
  - Service accounts are permanently removed by IAM 30 days after deletion and cannot be restored thereafter.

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

Examples:
  ;; Undelete a service account using its resource name
  (gcp.iam-admin/undelete-service-account \"projects/my-project/serviceAccounts/123456789\")

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'undelete-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UndeleteServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UndeleteServiceAccountRequest {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/UndeleteServiceAccountResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UndeleteServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/UndeleteServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/UndeleteServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/UndeleteServiceAccount-command)
                    (core/execute! (core/->UndeleteServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UndeleteServiceAccount-command)
                    (core/execute! (core/->UndeleteServiceAccount [client request])))))

(defn update-service-account
  "Updates a ServiceAccount resource. Note: This method is deprecated; use PatchServiceAccount instead.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.iam-admin/update-service-account {:request {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" :displayName \"new-name\"}})
  (gcp.iam-admin/update-service-account nil {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" :displayName \"new-name\"})

Pitfalls:
  - Note that this method is in the process of deprecation; use PatchServiceAccount instead.
  - You can update only the `display_name` field.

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

Examples:
  ;; Update a service account's display name
  (gcp.iam-admin/update-service-account
    {:request {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"
               :displayName \"Updated Name\"}})
  ;; Update using an explicit client
  (gcp.iam-admin/update-service-account
    nil
    {:name \"projects/my-project/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\"
     :displayName \"Updated Name\"})

See Also:
  Validate:     (gcp.iam-admin/discover :validate 'update-service-account [...])
  Schemas:      (gcp.iam-admin/discover :schema :gcp.iam-admin.core/UpdateServiceAccount {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.core/client {:depth 2})
                (gcp.iam-admin/discover :schema :gcp.iam-admin.v1/ServiceAccount {:depth 2})
                (gcp.global/get-schema :gcp.iam-admin.core/UpdateServiceAccount)
                (gcp.global/explain :gcp.iam-admin.core/UpdateServiceAccount <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-admin.core/UpdateServiceAccount}
  ([cmd]
   (g/check-return! (:returns core/UpdateServiceAccount-command)
                    (core/execute! (core/->UpdateServiceAccount [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateServiceAccount-command)
                    (core/execute! (core/->UpdateServiceAccount [client request])))))
