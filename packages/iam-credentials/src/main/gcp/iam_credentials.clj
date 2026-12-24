;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials
  {:gcp.dev/facade-hash "30a39c31-c8aa-553a-9249-cae0ec2ea15d"}
  (:require
   [gcp.iam-credentials.core :as core]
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
#! OPERATIONS

(defn generate-access-token
  "Invokes gcp.iam-credentials/generate-access-token.

Arities:
  1 arg:
    (gcp.iam-credentials/generate-access-token <cmd>)
    (gcp.iam-credentials/generate-access-token <request>)
  2 args:
    (gcp.iam-credentials/generate-access-token <client> <request>)

Parameters:
  <client>  :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-credentials.core/GenerateAccessToken — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/GenerateAccessToken} (opt), :request :gcp.iam-credentials.v1/GenerateAccessTokenRequest (req)}
  <request> :gcp.iam-credentials.v1/GenerateAccessTokenRequest — Protobuf type `google.iam.credentials.v1.GenerateAccessTokenRequest`

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'generate-access-token [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/GenerateAccessToken {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/GenerateAccessTokenRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/GenerateAccessToken)
                (gcp.global/explain :gcp.iam-credentials.core/GenerateAccessToken <args>)"
  [& args]
  (core/execute! (core/->GenerateAccessToken (vec args))))

(defn generate-id-token
  "Invokes gcp.iam-credentials/generate-id-token.

Preferred:
  (gcp.iam-credentials/generate-id-token {:request {:audience \"example\", :name \"example\"}})

Arities:
  1 arg:
    (gcp.iam-credentials/generate-id-token <cmd>)
    (gcp.iam-credentials/generate-id-token <request>)
  2 args:
    (gcp.iam-credentials/generate-id-token <client> <request>)

Parameters:
  <client>  :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-credentials.core/GenerateIdToken — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/GenerateIdToken} (opt), :request :gcp.iam-credentials.v1/GenerateIdTokenRequest (req)}
  <request> :gcp.iam-credentials.v1/GenerateIdTokenRequest — Protobuf type `google.iam.credentials.v1.GenerateIdTokenRequest`

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'generate-id-token [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/GenerateIdToken {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/GenerateIdTokenRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/GenerateIdToken)
                (gcp.global/explain :gcp.iam-credentials.core/GenerateIdToken <args>)"
  [& args]
  (core/execute! (core/->GenerateIdToken (vec args))))

(defn sign-blob
  "Invokes gcp.iam-credentials/sign-blob.

Arities:
  1 arg:
    (gcp.iam-credentials/sign-blob <cmd>)
    (gcp.iam-credentials/sign-blob <request>)
  2 args:
    (gcp.iam-credentials/sign-blob <client> <request>)

Parameters:
  <client>  :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-credentials.core/SignBlob — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/SignBlob} (opt), :request :gcp.iam-credentials.v1/SignBlobRequest (req)}
  <request> :gcp.iam-credentials.v1/SignBlobRequest — Protobuf type `google.iam.credentials.v1.SignBlobRequest`

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'sign-blob [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/SignBlob {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/SignBlobRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/SignBlob)
                (gcp.global/explain :gcp.iam-credentials.core/SignBlob <args>)"
  [& args]
  (core/execute! (core/->SignBlob (vec args))))

(defn sign-jwt
  "Invokes gcp.iam-credentials/sign-jwt.

Preferred:
  (gcp.iam-credentials/sign-jwt {:request {:name \"example\", :payload \"example\"}})

Arities:
  1 arg:
    (gcp.iam-credentials/sign-jwt <cmd>)
    (gcp.iam-credentials/sign-jwt <request>)
  2 args:
    (gcp.iam-credentials/sign-jwt <client> <request>)

Parameters:
  <client>  :gcp.iam-credentials.core/client — A IamCredentialsClient instance, IamCredentialsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.iam-credentials.core/SignJwt — {:client :gcp.iam-credentials.core/client (opt), :op {:= :gcp.iam-credentials.core/SignJwt} (opt), :request :gcp.iam-credentials.v1/SignJwtRequest (req)}
  <request> :gcp.iam-credentials.v1/SignJwtRequest — Protobuf type `google.iam.credentials.v1.SignJwtRequest`

See Also:
  Validate:     (gcp.iam-credentials/discover :validate 'sign-jwt [...])
  Schemas:      (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/SignJwt {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.core/client {:depth 2})
                (gcp.iam-credentials/discover :schema :gcp.iam-credentials.v1/SignJwtRequest {:depth 2})
                (gcp.global/get-schema :gcp.iam-credentials.core/SignJwt)
                (gcp.global/explain :gcp.iam-credentials.core/SignJwt <args>)"
  [& args]
  (core/execute! (core/->SignJwt (vec args))))
