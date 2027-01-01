;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfig
  {:doc "The authentication config to access the API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.AuthConfig"
   :gcp.dev/certification
     {:base-seed 1798637219625
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219625 :standard 1798637219626 :stress 1798637219627}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.635636812Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.ApiKeyConfig :as ApiKeyConfig]
            [gcp.genai.types.AuthConfigGoogleServiceAccountConfig :as
             AuthConfigGoogleServiceAccountConfig]
            [gcp.genai.types.AuthConfigHttpBasicAuthConfig :as
             AuthConfigHttpBasicAuthConfig]
            [gcp.genai.types.AuthConfigOauthConfig :as AuthConfigOauthConfig]
            [gcp.genai.types.AuthConfigOidcConfig :as AuthConfigOidcConfig]
            [gcp.genai.types.AuthType :as AuthType]
            [gcp.global :as global])
  (:import [com.google.genai.types AuthConfig AuthConfig$Builder]))

(declare from-edn to-edn)

(defn ^AuthConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AuthConfig arg :from-edn)
  (let [builder (AuthConfig/builder)]
    (when (some? (get arg :apiKey)) (.apiKey builder (get arg :apiKey)))
    (when (some? (get arg :apiKeyConfig))
      (.apiKeyConfig builder (ApiKeyConfig/from-edn (get arg :apiKeyConfig))))
    (when (some? (get arg :authType))
      (.authType builder (AuthType/from-edn (get arg :authType))))
    (when (some? (get arg :googleServiceAccountConfig))
      (.googleServiceAccountConfig
        builder
        (AuthConfigGoogleServiceAccountConfig/from-edn
          (get arg :googleServiceAccountConfig))))
    (when (some? (get arg :httpBasicAuthConfig))
      (.httpBasicAuthConfig builder
                            (AuthConfigHttpBasicAuthConfig/from-edn
                              (get arg :httpBasicAuthConfig))))
    (when (some? (get arg :oauthConfig))
      (.oauthConfig builder
                    (AuthConfigOauthConfig/from-edn (get arg :oauthConfig))))
    (when (some? (get arg :oidcConfig))
      (.oidcConfig builder
                   (AuthConfigOidcConfig/from-edn (get arg :oidcConfig))))
    (.build builder)))

(defn to-edn
  [^AuthConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.apiKey arg)) (assoc :apiKey
                                             (when (.isPresent (.apiKey arg))
                                               (.get (.apiKey arg))))
                (.isPresent (.apiKeyConfig arg))
                  (assoc :apiKeyConfig
                    (when (.isPresent (.apiKeyConfig arg))
                      (ApiKeyConfig/to-edn (.get (.apiKeyConfig arg)))))
                (.isPresent (.authType arg))
                  (assoc :authType
                    (when (.isPresent (.authType arg))
                      (AuthType/to-edn (.get (.authType arg)))))
                (.isPresent (.googleServiceAccountConfig arg))
                  (assoc :googleServiceAccountConfig
                    (when (.isPresent (.googleServiceAccountConfig arg))
                      (AuthConfigGoogleServiceAccountConfig/to-edn
                        (.get (.googleServiceAccountConfig arg)))))
                (.isPresent (.httpBasicAuthConfig arg))
                  (assoc :httpBasicAuthConfig
                    (when (.isPresent (.httpBasicAuthConfig arg))
                      (AuthConfigHttpBasicAuthConfig/to-edn
                        (.get (.httpBasicAuthConfig arg)))))
                (.isPresent (.oauthConfig arg))
                  (assoc :oauthConfig
                    (when (.isPresent (.oauthConfig arg))
                      (AuthConfigOauthConfig/to-edn (.get (.oauthConfig arg)))))
                (.isPresent (.oidcConfig arg))
                  (assoc :oidcConfig
                    (when (.isPresent (.oidcConfig arg))
                      (AuthConfigOidcConfig/to-edn (.get (.oidcConfig arg))))))]
      (global/strict! :gcp.genai.types/AuthConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The authentication config to access the API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AuthConfig}
   [:apiKey
    {:optional true,
     :getter-doc
       "The authentication config to access the API. Only API key is supported. This field is not\nsupported in Gemini API.",
     :setter-doc
       "Setter for apiKey.\n\n<p>apiKey: The authentication config to access the API. Only API key is supported. This field\nis not supported in Gemini API."}
    [:string {:min 1, :gen/max 1}]]
   [:apiKeyConfig
    {:optional true,
     :getter-doc "Config for API key auth.",
     :setter-doc
       "Setter for apiKeyConfig.\n\n<p>apiKeyConfig: Config for API key auth."}
    :gcp.genai.types/ApiKeyConfig]
   [:authType
    {:optional true,
     :getter-doc "Type of auth scheme.",
     :setter-doc "Setter for authType.\n\n<p>authType: Type of auth scheme."}
    :gcp.genai.types/AuthType]
   [:googleServiceAccountConfig
    {:optional true,
     :getter-doc "Config for Google Service Account auth.",
     :setter-doc
       "Setter for googleServiceAccountConfig.\n\n<p>googleServiceAccountConfig: Config for Google Service Account auth."}
    :gcp.genai.types/AuthConfigGoogleServiceAccountConfig]
   [:httpBasicAuthConfig
    {:optional true,
     :getter-doc "Config for HTTP Basic auth.",
     :setter-doc
       "Setter for httpBasicAuthConfig.\n\n<p>httpBasicAuthConfig: Config for HTTP Basic auth."}
    :gcp.genai.types/AuthConfigHttpBasicAuthConfig]
   [:oauthConfig
    {:optional true,
     :getter-doc "Config for user oauth.",
     :setter-doc
       "Setter for oauthConfig.\n\n<p>oauthConfig: Config for user oauth."}
    :gcp.genai.types/AuthConfigOauthConfig]
   [:oidcConfig
    {:optional true,
     :getter-doc "Config for user OIDC auth.",
     :setter-doc
       "Setter for oidcConfig.\n\n<p>oidcConfig: Config for user OIDC auth."}
    :gcp.genai.types/AuthConfigOidcConfig]])

(global/include-registry! "gcp.genai.types.AuthConfig"
                          {:gcp.genai.types/AuthConfig schema})