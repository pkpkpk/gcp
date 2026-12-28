;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager
  {:gcp.dev/facade-hash "168b3bbd-b894-5ab5-813a-7ce8615f5a77"}
  (:require
   [gcp.secretmanager.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.secretmanager."
  ([] (discovery/discover 'gcp.secretmanager))
  ([action & args] (apply discovery/discover 'gcp.secretmanager action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.secretmanager."
  []
  (manifest/build-info 'gcp.secretmanager))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM

(defn get-iam-policy
  "Gets the access control policy for a secret, returning an empty policy if none is set.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.secretmanager/get-iam-policy \"projects/my-project/secrets/my-secret\")
  (gcp.secretmanager/get-iam-policy {:resource \"projects/my-project/secrets/my-secret\"})

Arities:
  1 arg:
    (gcp.secretmanager/get-iam-policy <cmd>)
    (gcp.secretmanager/get-iam-policy <request>)
    (gcp.secretmanager/get-iam-policy <resource>)
  2 args:
    (gcp.secretmanager/get-iam-policy <client> <request>)
    (gcp.secretmanager/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>      :gcp.secretmanager.core/GetIamPolicy — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy for a secret using a resource string
  (gcp.secretmanager/get-iam-policy \"projects/my-project/secrets/my-secret\")
  ;; Get IAM policy using a request map
  (gcp.secretmanager/get-iam-policy {:resource \"projects/my-project/secrets/my-secret\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/GetIamPolicy {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/GetIamPolicy)
                (gcp.global/explain :gcp.secretmanager.core/GetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn set-iam-policy
  "Sets the access control policy on the specified secret, replacing any existing policy.

Semantics: Sync/Blocking · Update/Mutate

Arities:
  1 arg:
    (gcp.secretmanager/set-iam-policy <cmd>)
    (gcp.secretmanager/set-iam-policy <request>)
  2 args:
    (gcp.secretmanager/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/SetIamPolicy — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set the IAM policy on a secret
  (gcp.secretmanager/set-iam-policy {:request {:resource \"projects/my-project/secrets/my-secret\" :policy {:etag #inst \"2023-01-01T00:00:00Z\" :version 1 :bindings []}}})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/SetIamPolicy {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/SetIamPolicy)
                (gcp.global/explain :gcp.secretmanager.core/SetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn test-iam-permissions
  "Tests specified IAM permissions for a caller on a secret resource.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.secretmanager/test-iam-permissions {:resource \"projects/my-project/secrets/my-secret\" :permissions [\"secretmanager.secrets.get\"]})
  (gcp.secretmanager/test-iam-permissions nil {:resource \"projects/my-project/secrets/my-secret\" :permissions [\"secretmanager.secrets.get\"]})

Pitfalls:
  - If the target secret does not exist, returns an empty set of permissions rather than throwing a NOT_FOUND error.
  - Designed for building permission-aware UIs and CLI tools, not for authorization enforcement (may fail open).

Arities:
  1 arg:
    (gcp.secretmanager/test-iam-permissions <cmd>)
    (gcp.secretmanager/test-iam-permissions <request>)
  2 args:
    (gcp.secretmanager/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/TestIamPermissions — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test caller permissions on a secret
  (gcp.secretmanager/test-iam-permissions
   {:resource \"projects/my-project/secrets/my-secret\"
    :permissions [\"secretmanager.secrets.get\" \"secretmanager.secrets.getPayload\"]})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/TestIamPermissions {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/TestIamPermissions)
                (gcp.global/explain :gcp.secretmanager.core/TestIamPermissions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! ROTATION

(defn enable-managed-rotation
  "Enables the managed rotation feature for a Secret, creating an initial secret version and updating Cloud SQL credentials.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.secretmanager/enable-managed-rotation {:parent \"projects/my-project/secrets/my-secret\" :cloudSqlSingleUserCredentials {:instanceId \"my-instance\" :username \"db-user\"}})
  (gcp.secretmanager/enable-managed-rotation nil {:parent \"projects/my-project/secrets/my-secret\" :cloudSqlSingleUserCredentials {:instanceId \"my-instance\" :username \"db-user\"}})

Pitfalls:
  - Can only be triggered once per secret; for subsequent rotations use rotate-secret.
  - Requires secretmanager.secrets.rotate IAM permission.

Arities:
  1 arg:
    (gcp.secretmanager/enable-managed-rotation <cmd>)
    (gcp.secretmanager/enable-managed-rotation <request>)
  2 args:
    (gcp.secretmanager/enable-managed-rotation <client> <request>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/EnableManagedRotation — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/EnableManagedRotation} (opt), :request :gcp.secretmanager.v1/EnableManagedRotationRequest (req)}
  <request> :gcp.secretmanager.v1/EnableManagedRotationRequest — Request message for [SecretManagerService.EnableManagedRotation][google.cloud.secretmanager.v1.SecretManagerService.EnableManagedRotation].

Returns:
  :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; Enable managed rotation for a Cloud SQL single-user secret
  (gcp.secretmanager/enable-managed-rotation
    {:parent \"projects/my-project/secrets/my-secret\"
     :cloudSqlSingleUserCredentials {:instanceId \"my-instance\"
                                     :username \"db-user\"}})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'enable-managed-rotation [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/EnableManagedRotation {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/EnableManagedRotationRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/EnableManagedRotation)
                (gcp.global/explain :gcp.secretmanager.core/EnableManagedRotation <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/EnableManagedRotation}
  ([cmd]
   (g/check-return! (:returns core/EnableManagedRotation-command)
                    (core/execute! (core/->EnableManagedRotation [cmd]))))
  ([client request]
   (g/check-return! (:returns core/EnableManagedRotation-command)
                    (core/execute! (core/->EnableManagedRotation [client request])))))

(defn rotate-secret
  "Do a managed rotation for a Secret. Can only be triggered after managed rotation has been enabled.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.secretmanager/rotate-secret {:request {:parent \"projects/my-project/secrets/my-secret\"}})
  (gcp.secretmanager/rotate-secret \"projects/my-project/secrets/my-secret\")

Arities:
  1 arg:
    (gcp.secretmanager/rotate-secret <cmd>)
    (gcp.secretmanager/rotate-secret <request>)
    (gcp.secretmanager/rotate-secret <parent>)
  2 args:
    (gcp.secretmanager/rotate-secret <client> <request>)
    (gcp.secretmanager/rotate-secret <client> <parent>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/RotateSecret — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/RotateSecret} (opt), :request :gcp.secretmanager.v1/RotateSecretRequest (req)}
  <parent>  :string
  <request> :gcp.secretmanager.v1/RotateSecretRequest — Request message for [SecretManagerService.RotateSecret][google.cloud.secretmanager.v1.SecretManagerService.RotateSecret].

Returns:
  :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; Rotate a secret using its resource name string
  (gcp.secretmanager/rotate-secret \"projects/my-project/secrets/my-secret\")

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'rotate-secret [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/RotateSecret {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/RotateSecretRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/RotateSecret)
                (gcp.global/explain :gcp.secretmanager.core/RotateSecret <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/RotateSecret}
  ([cmd]
   (g/check-return! (:returns core/RotateSecret-command)
                    (core/execute! (core/->RotateSecret [cmd]))))
  ([client request]
   (g/check-return! (:returns core/RotateSecret-command)
                    (core/execute! (core/->RotateSecret [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! SECRETS

(defn create-secret
  "Creates a new Secret metadata container containing no SecretVersions.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.secretmanager/create-secret {:parent \"projects/my-project\" :secretId \"my-secret\" :secret {}})
  (gcp.secretmanager/create-secret nil {:parent \"projects/my-project\" :secretId \"my-secret\" :secret {}})

Pitfalls:
  - Creates only the Secret metadata container; it does not store secret payload data. Call add-secret-version to add payload content.
  - The secretId must be unique within the project and contain only up to 255 alphanumeric characters, hyphens, or underscores.

Arities:
  1 arg:
    (gcp.secretmanager/create-secret <cmd>)
    (gcp.secretmanager/create-secret <request>)
  2 args:
    (gcp.secretmanager/create-secret <client> <request>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/CreateSecret — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/CreateSecret} (opt), :request :gcp.secretmanager.v1/CreateSecretRequest (req)}
  <request> :gcp.secretmanager.v1/CreateSecretRequest — Request message for [SecretManagerService.CreateSecret][google.cloud.secretmanager.v1.SecretManagerService.CreateSecret].

Returns:
  :gcp.secretmanager.v1/Secret.

Examples:
  ;; Create a new secret container in a project using the default client
  (gcp.secretmanager/create-secret
    {:parent \"projects/my-project\"
     :secretId \"db-password\"
     :secret {:replication {:automatic {}}}})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'create-secret [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/CreateSecret {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/CreateSecretRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/Secret {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/CreateSecret)
                (gcp.global/explain :gcp.secretmanager.core/CreateSecret <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/CreateSecret}
  ([cmd]
   (g/check-return! (:returns core/CreateSecret-command)
                    (core/execute! (core/->CreateSecret [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateSecret-command)
                    (core/execute! (core/->CreateSecret [client request])))))

(defn delete-secret
  "Deletes a Secret.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.secretmanager/delete-secret \"projects/my-project/secrets/my-secret\")
  (gcp.secretmanager/delete-secret nil {:name \"projects/my-project/secrets/my-secret\"})

Arities:
  1 arg:
    (gcp.secretmanager/delete-secret <cmd>)
    (gcp.secretmanager/delete-secret <request>)
    (gcp.secretmanager/delete-secret <name>)
  2 args:
    (gcp.secretmanager/delete-secret <client> <request>)
    (gcp.secretmanager/delete-secret <client> <name>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/DeleteSecret — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/DeleteSecret} (opt), :request :gcp.secretmanager.v1/DeleteSecretRequest (req)}
  <name>    :string
  <request> :gcp.secretmanager.v1/DeleteSecretRequest — Request message for [SecretManagerService.DeleteSecret][google.cloud.secretmanager.v1.SecretManagerService.DeleteSecret].

Returns:
  nil.

Examples:
  ;; Delete a secret by resource name string
  (gcp.secretmanager/delete-secret \"projects/my-project/secrets/my-secret\")
  ;; Delete a secret using a request map and explicit client
  (gcp.secretmanager/delete-secret nil {:name \"projects/my-project/secrets/my-secret\" :etag \"etag3123477\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'delete-secret [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/DeleteSecret {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/DeleteSecretRequest {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/DeleteSecret)
                (gcp.global/explain :gcp.secretmanager.core/DeleteSecret <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/DeleteSecret}
  ([cmd]
   (g/check-return! (:returns core/DeleteSecret-command)
                    (core/execute! (core/->DeleteSecret [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteSecret-command)
                    (core/execute! (core/->DeleteSecret [client request])))))

(defn get-secret
  "Gets metadata for a given Secret.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.secretmanager/get-secret \"projects/my-project/secrets/my-secret\")
  (gcp.secretmanager/get-secret {:name \"projects/my-project/secrets/my-secret\"})

Arities:
  1 arg:
    (gcp.secretmanager/get-secret <cmd>)
    (gcp.secretmanager/get-secret <request>)
    (gcp.secretmanager/get-secret <name>)
  2 args:
    (gcp.secretmanager/get-secret <client> <request>)
    (gcp.secretmanager/get-secret <client> <name>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/GetSecret — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/GetSecret} (opt), :request :gcp.secretmanager.v1/GetSecretRequest (req)}
  <name>    :string
  <request> :gcp.secretmanager.v1/GetSecretRequest — Request message for [SecretManagerService.GetSecret][google.cloud.secretmanager.v1.SecretManagerService.GetSecret].

Returns:
  :gcp.secretmanager.v1/Secret.

Examples:
  ;; Get secret metadata by resource name string
  (gcp.secretmanager/get-secret \"projects/my-project/secrets/my-secret\")
  ;; Get secret metadata using a request map
  (gcp.secretmanager/get-secret {:name \"projects/my-project/secrets/my-secret\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'get-secret [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/GetSecret {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/GetSecretRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/Secret {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/GetSecret)
                (gcp.global/explain :gcp.secretmanager.core/GetSecret <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/GetSecret}
  ([cmd]
   (g/check-return! (:returns core/GetSecret-command)
                    (core/execute! (core/->GetSecret [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetSecret-command)
                    (core/execute! (core/->GetSecret [client request])))))

(defn list-secrets
  "Lists Secrets in the specified project or location.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.secretmanager/list-secrets \"projects/my-project\")
  (gcp.secretmanager/list-secrets {:parent \"projects/my-project\" :pageSize 100})

Pitfalls:
  - Returns a paged response iterable; ensure proper pagination handling using pageToken if traversing large datasets.

Arities:
  1 arg:
    (gcp.secretmanager/list-secrets <cmd>)
    (gcp.secretmanager/list-secrets <request>)
    (gcp.secretmanager/list-secrets <parent>)
  2 args:
    (gcp.secretmanager/list-secrets <client> <request>)
    (gcp.secretmanager/list-secrets <client> <parent>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/ListSecrets — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/ListSecrets} (opt), :request :gcp.secretmanager.v1/ListSecretsRequest (req)}
  <parent>  :string
  <request> :gcp.secretmanager.v1/ListSecretsRequest — Request message for [SecretManagerService.ListSecrets][google.cloud.secretmanager.v1.SecretManagerService.ListSecrets].

Returns:
  lazy-seq of :gcp.secretmanager.v1/Secret.

Examples:
  ;; List secrets in a project
  (gcp.secretmanager/list-secrets \"projects/my-project\")
  ;; List secrets with a filter and page size
  (gcp.secretmanager/list-secrets {:parent \"projects/my-project\" :filter \"labels.env:prod\" :pageSize 50})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'list-secrets [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/ListSecrets {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/ListSecretsRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/Secret {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/ListSecrets)
                (gcp.global/explain :gcp.secretmanager.core/ListSecrets <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/ListSecrets}
  ([cmd]
   (g/check-return! (:returns core/ListSecrets-command)
                    (core/execute! (core/->ListSecrets [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListSecrets-command)
                    (core/execute! (core/->ListSecrets [client request])))))

(defn update-secret
  "Updates metadata of an existing Secret, such as its labels or annotations.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.secretmanager/update-secret {:secret {:name \"projects/my-project/secrets/my-secret\" :labels {\"env\" \"prod\"}} :updateMask [\"labels\"]})
  (gcp.secretmanager/update-secret nil {:secret {:name \"projects/my-project/secrets/my-secret\" :labels {\"env\" \"prod\"}} :updateMask [\"labels\"]})

Pitfalls:
  - The updateMask parameter must be a vector of field path strings (e.g., [\"labels\"]), not a FieldMask map object.

Arities:
  1 arg:
    (gcp.secretmanager/update-secret <cmd>)
    (gcp.secretmanager/update-secret <request>)
  2 args:
    (gcp.secretmanager/update-secret <client> <request>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/UpdateSecret — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/UpdateSecret} (opt), :request :gcp.secretmanager.v1/UpdateSecretRequest (req)}
  <request> :gcp.secretmanager.v1/UpdateSecretRequest — Request message for [SecretManagerService.UpdateSecret][google.cloud.secretmanager.v1.SecretManagerService.UpdateSecret].

Returns:
  :gcp.secretmanager.v1/Secret.

Examples:
  ;; Update labels on a secret using the default client
  (gcp.secretmanager/update-secret {:secret {:name \"projects/my-project/secrets/my-secret\" :labels {\"env\" \"prod\"}} :updateMask [\"labels\"]})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'update-secret [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/UpdateSecret {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/Secret {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/UpdateSecretRequest {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/UpdateSecret)
                (gcp.global/explain :gcp.secretmanager.core/UpdateSecret <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/UpdateSecret}
  ([cmd]
   (g/check-return! (:returns core/UpdateSecret-command)
                    (core/execute! (core/->UpdateSecret [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateSecret-command)
                    (core/execute! (core/->UpdateSecret [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! VERSIONS

(defn access-secret-version
  "Accesses a SecretVersion and returns the secret data.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.secretmanager/access-secret-version \"projects/my-project/secrets/my-secret/versions/latest\")
  (gcp.secretmanager/access-secret-version nil {:name \"projects/my-project/secrets/my-secret/versions/latest\"})

Arities:
  1 arg:
    (gcp.secretmanager/access-secret-version <cmd>)
    (gcp.secretmanager/access-secret-version <request>)
    (gcp.secretmanager/access-secret-version <name>)
  2 args:
    (gcp.secretmanager/access-secret-version <client> <request>)
    (gcp.secretmanager/access-secret-version <client> <name>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/AccessSecretVersion — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/AccessSecretVersion} (opt), :request :gcp.secretmanager.v1/AccessSecretVersionRequest (req)}
  <name>    :string
  <request> :gcp.secretmanager.v1/AccessSecretVersionRequest — Request message for [SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].

Returns:
  :gcp.secretmanager.v1/AccessSecretVersionResponse.

Examples:
  ;; Access the latest version of a secret
  (gcp.secretmanager/access-secret-version \"projects/my-project/secrets/my-secret/versions/latest\")

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'access-secret-version [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/AccessSecretVersion {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/AccessSecretVersionRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/AccessSecretVersionResponse {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/AccessSecretVersion)
                (gcp.global/explain :gcp.secretmanager.core/AccessSecretVersion <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/AccessSecretVersion}
  ([cmd]
   (g/check-return! (:returns core/AccessSecretVersion-command)
                    (core/execute! (core/->AccessSecretVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/AccessSecretVersion-command)
                    (core/execute! (core/->AccessSecretVersion [client request])))))

(defn add-secret-version
  "Creates a new secret version containing payload data and attaches it to an existing secret.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.secretmanager/add-secret-version {:parent \"projects/my-project/secrets/my-secret\" :payload {:data (com.google.protobuf.ByteString/copyFromUtf8 \"secret-data\")}})
  (gcp.secretmanager/add-secret-version nil {:parent \"projects/my-project/secrets/my-secret\" :payload {:data (com.google.protobuf.ByteString/copyFromUtf8 \"secret-data\")}})
  (gcp.secretmanager/add-secret-version {:request {:parent \"projects/my-project/secrets/my-secret\" :payload {:data (com.google.protobuf.ByteString/copyFromUtf8 \"secret-data\")}}})

Pitfalls:
  - Secret payload data must not exceed 64 KiB.
  - Payload integrity verification via dataCrc32C requires CRC32C checksum calculated over raw bytes.

Arities:
  1 arg:
    (gcp.secretmanager/add-secret-version <cmd>)
    (gcp.secretmanager/add-secret-version <request>)
  2 args:
    (gcp.secretmanager/add-secret-version <client> <request>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/AddSecretVersion — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/AddSecretVersion} (opt), :request :gcp.secretmanager.v1/AddSecretVersionRequest (req)}
  <request> :gcp.secretmanager.v1/AddSecretVersionRequest — Request message for [SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion].

Returns:
  :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; Add a new secret version to an existing secret
  (gcp.secretmanager/add-secret-version
    {:parent \"projects/my-project/secrets/my-secret\"
     :payload {:data (com.google.protobuf.ByteString/copyFromUtf8 \"my-secret-value\")}})
  ;; Add a secret version using explicit cmd map syntax
  (gcp.secretmanager/add-secret-version
    {:request {:parent \"projects/my-project/secrets/my-secret\"
               :payload {:data (com.google.protobuf.ByteString/copyFromUtf8 \"my-secret-value\")}}})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'add-secret-version [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/AddSecretVersion {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/AddSecretVersionRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/AddSecretVersion)
                (gcp.global/explain :gcp.secretmanager.core/AddSecretVersion <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/AddSecretVersion}
  ([cmd]
   (g/check-return! (:returns core/AddSecretVersion-command)
                    (core/execute! (core/->AddSecretVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/AddSecretVersion-command)
                    (core/execute! (core/->AddSecretVersion [client request])))))

(defn destroy-secret-version
  "Destroys a SecretVersion, setting its state to DESTROYED and irrevocably destroying the secret payload data.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.secretmanager/destroy-secret-version \"projects/my-project/secrets/my-secret/versions/1\")
  (gcp.secretmanager/destroy-secret-version {:name \"projects/my-project/secrets/my-secret/versions/1\"})

Pitfalls:
  - Irrevocably destroys secret version data; this action cannot be undone.
  - Requires secretmanager.versions.destroy IAM permission on the resource.

Arities:
  1 arg:
    (gcp.secretmanager/destroy-secret-version <cmd>)
    (gcp.secretmanager/destroy-secret-version <request>)
    (gcp.secretmanager/destroy-secret-version <name>)
  2 args:
    (gcp.secretmanager/destroy-secret-version <client> <request>)
    (gcp.secretmanager/destroy-secret-version <client> <name>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/DestroySecretVersion — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/DestroySecretVersion} (opt), :request :gcp.secretmanager.v1/DestroySecretVersionRequest (req)}
  <name>    :string
  <request> :gcp.secretmanager.v1/DestroySecretVersionRequest — Request message for [SecretManagerService.DestroySecretVersion][google.cloud.secretmanager.v1.SecretManagerService.DestroySecretVersion].

Returns:
  :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; Destroy a secret version by resource name
  (gcp.secretmanager/destroy-secret-version \"projects/my-project/secrets/my-secret/versions/1\")
  ;; Destroy a secret version with etag validation
  (gcp.secretmanager/destroy-secret-version {:name \"projects/my-project/secrets/my-secret/versions/1\"
                                             :etag \"123456789\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'destroy-secret-version [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/DestroySecretVersion {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/DestroySecretVersionRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/DestroySecretVersion)
                (gcp.global/explain :gcp.secretmanager.core/DestroySecretVersion <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/DestroySecretVersion}
  ([cmd]
   (g/check-return! (:returns core/DestroySecretVersion-command)
                    (core/execute! (core/->DestroySecretVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DestroySecretVersion-command)
                    (core/execute! (core/->DestroySecretVersion [client request])))))

(defn disable-secret-version
  "Disables a SecretVersion, setting its state to DISABLED.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.secretmanager/disable-secret-version \"projects/my-project/secrets/my-secret/versions/1\")
  (gcp.secretmanager/disable-secret-version nil {:name \"projects/my-project/secrets/my-secret/versions/1\"})

Arities:
  1 arg:
    (gcp.secretmanager/disable-secret-version <cmd>)
    (gcp.secretmanager/disable-secret-version <request>)
    (gcp.secretmanager/disable-secret-version <name>)
  2 args:
    (gcp.secretmanager/disable-secret-version <client> <request>)
    (gcp.secretmanager/disable-secret-version <client> <name>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/DisableSecretVersion — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/DisableSecretVersion} (opt), :request :gcp.secretmanager.v1/DisableSecretVersionRequest (req)}
  <name>    :string
  <request> :gcp.secretmanager.v1/DisableSecretVersionRequest — Request message for [SecretManagerService.DisableSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.DisableSecretVersion].

Returns:
  :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; Disable a secret version using its resource name string
  (gcp.secretmanager/disable-secret-version \"projects/my-project/secrets/my-secret/versions/1\")
  ;; Disable a secret version using a request map with an optional etag
  (gcp.secretmanager/disable-secret-version {:name \"projects/my-project/secrets/my-secret/versions/1\" :etag \"etag3123477\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'disable-secret-version [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/DisableSecretVersion {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/DisableSecretVersionRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/DisableSecretVersion)
                (gcp.global/explain :gcp.secretmanager.core/DisableSecretVersion <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/DisableSecretVersion}
  ([cmd]
   (g/check-return! (:returns core/DisableSecretVersion-command)
                    (core/execute! (core/->DisableSecretVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DisableSecretVersion-command)
                    (core/execute! (core/->DisableSecretVersion [client request])))))

(defn enable-secret-version
  "Enables a SecretVersion, setting its state to ENABLED.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.secretmanager/enable-secret-version \"projects/my-project/secrets/my-secret/versions/1\")
  (gcp.secretmanager/enable-secret-version {:name \"projects/my-project/secrets/my-secret/versions/1\"})

Arities:
  1 arg:
    (gcp.secretmanager/enable-secret-version <cmd>)
    (gcp.secretmanager/enable-secret-version <request>)
    (gcp.secretmanager/enable-secret-version <name>)
  2 args:
    (gcp.secretmanager/enable-secret-version <client> <request>)
    (gcp.secretmanager/enable-secret-version <client> <name>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/EnableSecretVersion — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/EnableSecretVersion} (opt), :request :gcp.secretmanager.v1/EnableSecretVersionRequest (req)}
  <name>    :string
  <request> :gcp.secretmanager.v1/EnableSecretVersionRequest — Request message for [SecretManagerService.EnableSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.EnableSecretVersion].

Returns:
  :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; Enable a secret version by its resource name
  (gcp.secretmanager/enable-secret-version \"projects/my-project/secrets/my-secret/versions/1\")
  ;; Enable a secret version using a request map with an etag
  (gcp.secretmanager/enable-secret-version {:name \"projects/my-project/secrets/my-secret/versions/1\" :etag \"etag3123477\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'enable-secret-version [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/EnableSecretVersion {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/EnableSecretVersionRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/EnableSecretVersion)
                (gcp.global/explain :gcp.secretmanager.core/EnableSecretVersion <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/EnableSecretVersion}
  ([cmd]
   (g/check-return! (:returns core/EnableSecretVersion-command)
                    (core/execute! (core/->EnableSecretVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/EnableSecretVersion-command)
                    (core/execute! (core/->EnableSecretVersion [client request])))))

(defn get-secret-version
  "Gets metadata for a SecretVersion. `projects/*/secrets/*/versions/latest` is an alias to the most recently created version.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.secretmanager/get-secret-version \"projects/my-project/secrets/my-secret/versions/latest\")
  (gcp.secretmanager/get-secret-version {:name \"projects/my-project/secrets/my-secret/versions/1\"})

Arities:
  1 arg:
    (gcp.secretmanager/get-secret-version <cmd>)
    (gcp.secretmanager/get-secret-version <request>)
    (gcp.secretmanager/get-secret-version <name>)
  2 args:
    (gcp.secretmanager/get-secret-version <client> <request>)
    (gcp.secretmanager/get-secret-version <client> <name>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/GetSecretVersion — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/GetSecretVersion} (opt), :request :gcp.secretmanager.v1/GetSecretVersionRequest (req)}
  <name>    :string
  <request> :gcp.secretmanager.v1/GetSecretVersionRequest — Request message for [SecretManagerService.GetSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.GetSecretVersion].

Returns:
  :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; Get metadata for a specific secret version by name
  (gcp.secretmanager/get-secret-version \"projects/my-project/secrets/my-secret/versions/1\")
  ;; Get metadata using a request map with an explicit client
  (gcp.secretmanager/get-secret-version nil {:name \"projects/my-project/secrets/my-secret/versions/latest\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'get-secret-version [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/GetSecretVersion {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/GetSecretVersionRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/GetSecretVersion)
                (gcp.global/explain :gcp.secretmanager.core/GetSecretVersion <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/GetSecretVersion}
  ([cmd]
   (g/check-return! (:returns core/GetSecretVersion-command)
                    (core/execute! (core/->GetSecretVersion [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetSecretVersion-command)
                    (core/execute! (core/->GetSecretVersion [client request])))))

(defn list-secret-versions
  "Lists SecretVersions for a secret. This call does not return secret data.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.secretmanager/list-secret-versions \"projects/my-project/secrets/my-secret\")
  (gcp.secretmanager/list-secret-versions {:parent \"projects/my-project/secrets/my-secret\"})

Arities:
  1 arg:
    (gcp.secretmanager/list-secret-versions <cmd>)
    (gcp.secretmanager/list-secret-versions <request>)
    (gcp.secretmanager/list-secret-versions <parent>)
  2 args:
    (gcp.secretmanager/list-secret-versions <client> <request>)
    (gcp.secretmanager/list-secret-versions <client> <parent>)

Parameters:
  <client>  :gcp.secretmanager.core/client — A SecretManagerServiceClient instance, SecretManagerServiceSettings map/instance, or nil for the default client.
  <cmd>     :gcp.secretmanager.core/ListSecretVersions — {:client :gcp.secretmanager.core/client (opt), :op {:= :gcp.secretmanager.core/ListSecretVersions} (opt), :request :gcp.secretmanager.v1/ListSecretVersionsRequest (req)}
  <parent>  :string
  <request> :gcp.secretmanager.v1/ListSecretVersionsRequest — Request message for [SecretManagerService.ListSecretVersions][google.cloud.secretmanager.v1.SecretManagerService.ListSecretVersions].

Returns:
  lazy-seq of :gcp.secretmanager.v1/SecretVersion.

Examples:
  ;; List secret versions for a given secret
  (gcp.secretmanager/list-secret-versions \"projects/my-project/secrets/my-secret\")
  ;; List secret versions with pagination and filtering
  (gcp.secretmanager/list-secret-versions {:parent \"projects/my-project/secrets/my-secret\" :pageSize 10 :filter \"state:ENABLED\"})

See Also:
  Validate:     (gcp.secretmanager/discover :validate 'list-secret-versions [...])
  Schemas:      (gcp.secretmanager/discover :schema :gcp.secretmanager.core/ListSecretVersions {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.core/client {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/ListSecretVersionsRequest {:depth 2})
                (gcp.secretmanager/discover :schema :gcp.secretmanager.v1/SecretVersion {:depth 2})
                (gcp.global/get-schema :gcp.secretmanager.core/ListSecretVersions)
                (gcp.global/explain :gcp.secretmanager.core/ListSecretVersions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.secretmanager.core/ListSecretVersions}
  ([cmd]
   (g/check-return! (:returns core/ListSecretVersions-command)
                    (core/execute! (core/->ListSecretVersions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListSecretVersions-command)
                    (core/execute! (core/->ListSecretVersions [client request])))))
