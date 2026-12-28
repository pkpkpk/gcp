;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials
  {:gcp.dev/facade-hash "0408da0c-4617-57cd-a18f-ba923b341c7b"}
  (:require
   [gcp.iam-credentials.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.iam-credentials."
  ([] (discovery/discover 'gcp.iam-credentials))
  ([action & args] (apply discovery/discover 'gcp.iam-credentials action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.iam-credentials."
  []
  (manifest/build-info 'gcp.iam-credentials))

#!----------------------------------------------------------------------------------------------------------------------
#! SIGNING

(defn sign-blob
  "Signs a blob using a service account's system-managed private key.

Semantics: Sync/Blocking

Preferred:
  (gcp.iam-credentials/sign-blob {:request {:name \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" :payload \"my-payload\"}})
  (gcp.iam-credentials/sign-blob \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" \"my-payload\")

Arities:
  1 arg:
    (gcp.iam-credentials/sign-blob <cmd>)
    (gcp.iam-credentials/sign-blob <request>)
  2 args:
    (gcp.iam-credentials/sign-blob <client> <request>)
    (gcp.iam-credentials/sign-blob <name> <payload>)
  3 args:
    (gcp.iam-credentials/sign-blob <client> <name> <payload>)

Parameters:
  <client>  :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-credentials.core/SignBlob — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/SignBlob} (opt), :request :gcp.iam-credentials.v1/SignBlobRequest (req)}
  <name>    :string
  <payload> :gcp.foreign.com.google.protobuf/ByteString — schema for com.google.protobuf.ByteString
  <request> :gcp.iam-credentials.v1/SignBlobRequest — Protobuf type `google.iam.credentials.v1.SignBlobRequest`

Returns:
  :gcp.iam-credentials.v1/SignBlobResponse.

Examples:
  (gcp.iam-credentials/sign-blob {:request {:name \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" :payload \"my-payload\"}})
  (gcp.iam-credentials/sign-blob \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" \"my-payload\")

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'sign-blob [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.foreign.com.google.protobuf/ByteString {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/SignBlob {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/SignBlobRequest {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/SignBlobResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/SignBlob)
                (gcp.global/explain :gcp.iam-credentials.core/SignBlob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-credentials.core/SignBlob}
  ([cmd]
   (g/check-return! (:returns core/SignBlob-command)
                    (core/execute! (core/->SignBlob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SignBlob-command)
                    (core/execute! (core/->SignBlob [client request]))))
  ([client name payload]
   (g/check-return! (:returns core/SignBlob-command)
                    (core/execute! (core/->SignBlob [client name payload])))))

(defn sign-jwt
  "Signs a JWT using a service account's system-managed private key.

Semantics: Sync/Blocking

Preferred:
  (gcp.iam-credentials/sign-jwt \"projects/-/serviceAccounts/sa@project.iam.gserviceaccount.com\" \"{\\\"sub\\\":\\\"user@example.com\\\"}\")
  (gcp.iam-credentials/sign-jwt {:name \"projects/-/serviceAccounts/sa@project.iam.gserviceaccount.com\" :payload \"{\\\"sub\\\":\\\"user@example.com\\\"}\"})

Pitfalls:
  - The service account resource name must strictly use the format `projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`; replacing the `-` wildcard with a project ID is invalid.
  - Requires `roles/iam.serviceAccountTokenCreator` on the target service account and on each intermediary delegate in the delegation chain.
  - The payload must be a JSON string representing a valid JWT Claims Set.

Arities:
  1 arg:
    (gcp.iam-credentials/sign-jwt <cmd>)
    (gcp.iam-credentials/sign-jwt <request>)
  2 args:
    (gcp.iam-credentials/sign-jwt <client> <request>)
    (gcp.iam-credentials/sign-jwt <name> <payload>)
  3 args:
    (gcp.iam-credentials/sign-jwt <client> <name> <payload>)

Parameters:
  <client>  :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-credentials.core/SignJwt — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/SignJwt} (opt), :request :gcp.iam-credentials.v1/SignJwtRequest (req)}
  <name>    :string
  <payload> :string
  <request> :gcp.iam-credentials.v1/SignJwtRequest — Protobuf type `google.iam.credentials.v1.SignJwtRequest`

Returns:
  :gcp.iam-credentials.v1/SignJwtResponse.

Examples:
  ;; Sign a JWT with service account name and JSON payload string
  (gcp.iam-credentials/sign-jwt \"projects/-/serviceAccounts/my-sa@my-project.iam.gserviceaccount.com\" \"{\\\"sub\\\":\\\"user@example.com\\\"}\")
  ;; Sign a JWT with a request map containing an optional delegation chain
  (gcp.iam-credentials/sign-jwt {:name \"projects/-/serviceAccounts/target-sa@my-project.iam.gserviceaccount.com\" :payload \"{\\\"sub\\\":\\\"user@example.com\\\"}\" :delegates [\"projects/-/serviceAccounts/delegate-sa@my-project.iam.gserviceaccount.com\"]})

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'sign-jwt [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/SignJwt {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/SignJwtRequest {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/SignJwtResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/SignJwt)
                (gcp.global/explain :gcp.iam-credentials.core/SignJwt <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-credentials.core/SignJwt}
  ([cmd]
   (g/check-return! (:returns core/SignJwt-command)
                    (core/execute! (core/->SignJwt [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SignJwt-command)
                    (core/execute! (core/->SignJwt [client request]))))
  ([client name payload]
   (g/check-return! (:returns core/SignJwt-command)
                    (core/execute! (core/->SignJwt [client name payload])))))

#!----------------------------------------------------------------------------------------------------------------------
#! TOKENS

(defn generate-access-token
  "Generates an OAuth 2.0 access token for a Google Cloud service account with specified scopes and token lifetime.

Semantics: Sync/Blocking

Preferred:
  (gcp.iam-credentials/generate-access-token \"projects/-/serviceAccounts/sa@project-id.iam.gserviceaccount.com\" [\"https://www.googleapis.com/auth/cloud-platform\"])
  (gcp.iam-credentials/generate-access-token {:name \"projects/-/serviceAccounts/sa@project-id.iam.gserviceaccount.com\" :scope [\"https://www.googleapis.com/auth/cloud-platform\"]})

Pitfalls:
  - Token lifetime must be less than or equal to 3600 seconds (1 hour); defaults to 3600 seconds if unspecified.
  - The resource name must strictly use the format `projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}` with the literal `-` wildcard.
  - Requires the `roles/iam.serviceAccountTokenCreator` IAM role on the target service account (and on each account in the delegation chain if delegates are used).

Arities:
  1 arg:
    (gcp.iam-credentials/generate-access-token <cmd>)
    (gcp.iam-credentials/generate-access-token <request>)
  2 args:
    (gcp.iam-credentials/generate-access-token <client> <request>)
    (gcp.iam-credentials/generate-access-token <name> <scope>)
  3 args:
    (gcp.iam-credentials/generate-access-token <client> <name> <scope>)

Parameters:
  <client>  :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-credentials.core/GenerateAccessToken — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/GenerateAccessToken} (opt), :request :gcp.iam-credentials.v1/GenerateAccessTokenRequest (req)}
  <name>    :string
  <request> :gcp.iam-credentials.v1/GenerateAccessTokenRequest — Protobuf type `google.iam.credentials.v1.GenerateAccessTokenRequest`
  <scope>   [:string ...]

Returns:
  :gcp.iam-credentials.v1/GenerateAccessTokenResponse.

Examples:
  ;; Generate an access token specifying scopes and custom duration
  (gcp.iam-credentials/generate-access-token
    {:name \"projects/-/serviceAccounts/sa@project-id.iam.gserviceaccount.com\"
     :scope [\"https://www.googleapis.com/auth/cloud-platform\"]
     :lifetime {:seconds 1800}})
  ;; Simple 2-arg form with default 1-hour token lifetime
  (gcp.iam-credentials/generate-access-token
    \"projects/-/serviceAccounts/sa@project-id.iam.gserviceaccount.com\"
    [\"https://www.googleapis.com/auth/cloud-platform\"])
  ;; => {:accessToken \"ya29.a0...\", :expireTime {:seconds 1710000000, :nanos 0}}

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'generate-access-token [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/GenerateAccessToken {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/GenerateAccessTokenRequest {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/GenerateAccessTokenResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/GenerateAccessToken)
                (gcp.global/explain :gcp.iam-credentials.core/GenerateAccessToken <args>)
  Docs:         https://developers.google.com/identity/protocols/googlescopes
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-credentials.core/GenerateAccessToken}
  ([cmd]
   (g/check-return! (:returns core/GenerateAccessToken-command)
                    (core/execute! (core/->GenerateAccessToken [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GenerateAccessToken-command)
                    (core/execute! (core/->GenerateAccessToken [client request]))))
  ([client name scope]
   (g/check-return! (:returns core/GenerateAccessToken-command)
                    (core/execute! (core/->GenerateAccessToken [client name scope])))))

(defn generate-id-token
  "Generates an OpenID Connect (OIDC) ID token for a specified Google Cloud service account.

Semantics: Sync/Blocking

Preferred:
  (gcp.iam-credentials/generate-id-token \"projects/-/serviceAccounts/sa@project.iam.gserviceaccount.com\" \"https://example.com\")
  (gcp.iam-credentials/generate-id-token {:request {:name \"projects/-/serviceAccounts/sa@project.iam.gserviceaccount.com\", :audience \"https://example.com\", :includeEmail true}})

Pitfalls:
  - Requires the `roles/iam.serviceAccountTokenCreator` IAM role on the target service account.
  - The `name` field must follow the format `projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}` using the literal `-` wildcard instead of a project ID.

Arities:
  1 arg:
    (gcp.iam-credentials/generate-id-token <cmd>)
    (gcp.iam-credentials/generate-id-token <request>)
  2 args:
    (gcp.iam-credentials/generate-id-token <client> <request>)
    (gcp.iam-credentials/generate-id-token <name> <audience>)
  3 args:
    (gcp.iam-credentials/generate-id-token <client> <name> <audience>)

Parameters:
  <audience> :string
  <client>   :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>      :gcp.iam-credentials.core/GenerateIdToken — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/GenerateIdToken} (opt), :request :gcp.iam-credentials.v1/GenerateIdTokenRequest (req)}
  <name>     :string
  <request>  :gcp.iam-credentials.v1/GenerateIdTokenRequest — Protobuf type `google.iam.credentials.v1.GenerateIdTokenRequest`

Returns:
  :gcp.iam-credentials.v1/GenerateIdTokenResponse.

Examples:
  ;; Generate an ID token using service account name and audience
  (gcp.iam-credentials/generate-id-token
    \"projects/-/serviceAccounts/sa@project.iam.gserviceaccount.com\"
    \"https://example.com\")
  ;; Generate an ID token with email included via request map
  (gcp.iam-credentials/generate-id-token
    {:name \"projects/-/serviceAccounts/sa@project.iam.gserviceaccount.com\"
     :audience \"https://example.com\"
     :includeEmail true})

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'generate-id-token [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/GenerateIdToken {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/GenerateIdTokenRequest {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/GenerateIdTokenResponse {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/GenerateIdToken)
                (gcp.global/explain :gcp.iam-credentials.core/GenerateIdToken <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.iam-credentials.core/GenerateIdToken}
  ([cmd]
   (g/check-return! (:returns core/GenerateIdToken-command)
                    (core/execute! (core/->GenerateIdToken [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GenerateIdToken-command)
                    (core/execute! (core/->GenerateIdToken [client request]))))
  ([client name audience]
   (g/check-return! (:returns core/GenerateIdToken-command)
                    (core/execute! (core/->GenerateIdToken [client name audience])))))
