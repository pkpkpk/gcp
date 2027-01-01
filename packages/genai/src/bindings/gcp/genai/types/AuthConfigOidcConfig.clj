;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfigOidcConfig
  {:doc
     "Config for user OIDC auth. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthConfigOidcConfig"
   :gcp.dev/certification
     {:base-seed 1798637219143
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219143 :standard 1798637219144 :stress 1798637219145}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.146854667Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AuthConfigOidcConfig
            AuthConfigOidcConfig$Builder]))

(declare from-edn to-edn)

(defn ^AuthConfigOidcConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AuthConfigOidcConfig arg :from-edn)
  (let [builder (AuthConfigOidcConfig/builder)]
    (when (some? (get arg :idToken)) (.idToken builder (get arg :idToken)))
    (when (some? (get arg :serviceAccount))
      (.serviceAccount builder (get arg :serviceAccount)))
    (.build builder)))

(defn to-edn
  [^AuthConfigOidcConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.idToken arg)) (assoc :idToken
                                              (when (.isPresent (.idToken arg))
                                                (.get (.idToken arg))))
                (.isPresent (.serviceAccount arg))
                  (assoc :serviceAccount
                    (when (.isPresent (.serviceAccount arg))
                      (.get (.serviceAccount arg)))))]
      (global/strict! :gcp.genai.types/AuthConfigOidcConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for user OIDC auth. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AuthConfigOidcConfig}
   [:idToken
    {:optional true,
     :getter-doc
       "OpenID Connect formatted ID token for extension endpoint. Only used to propagate token from\n[[ExecuteExtensionRequest.runtime_auth_config]] at request time.",
     :setter-doc
       "Setter for idToken.\n\n<p>idToken: OpenID Connect formatted ID token for extension endpoint. Only used to propagate\ntoken from [[ExecuteExtensionRequest.runtime_auth_config]] at request time."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "The service account used to generate an OpenID Connect (OIDC)-compatible JWT token signed by\nthe Google OIDC Provider (accounts.google.com) for extension endpoint\n(https://cloud.google.com/iam/docs/create-short-lived-credentials-direct#sa-credentials-oidc).\n- The audience for the token will be set to the URL in the server url defined in the OpenApi\nspec. - If the service account is provided, the service account should grant\n`iam.serviceAccounts.getOpenIdToken` permission to Vertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents).",
     :setter-doc
       "Setter for serviceAccount.\n\n<p>serviceAccount: The service account used to generate an OpenID Connect (OIDC)-compatible\nJWT token signed by the Google OIDC Provider (accounts.google.com) for extension endpoint\n(https://cloud.google.com/iam/docs/create-short-lived-credentials-direct#sa-credentials-oidc).\n- The audience for the token will be set to the URL in the server url defined in the OpenApi\nspec. - If the service account is provided, the service account should grant\n`iam.serviceAccounts.getOpenIdToken` permission to Vertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents)."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.AuthConfigOidcConfig"
                          {:gcp.genai.types/AuthConfigOidcConfig schema})