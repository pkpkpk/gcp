;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiAuthApiKeyConfig
  {:doc "The API secret. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiAuthApiKeyConfig"
   :gcp.dev/certification
     {:base-seed 1797598487174
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598487174 :standard 1797598487175 :stress 1797598487176}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:48.003703697Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ApiAuthApiKeyConfig
            ApiAuthApiKeyConfig$Builder]))

(declare from-edn to-edn)

(defn ^ApiAuthApiKeyConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ApiAuthApiKeyConfig arg :from-edn)
  (let [builder (ApiAuthApiKeyConfig/builder)]
    (when (some? (get arg :apiKeySecretVersion))
      (.apiKeySecretVersion builder (get arg :apiKeySecretVersion)))
    (when (some? (get arg :apiKeyString))
      (.apiKeyString builder (get arg :apiKeyString)))
    (.build builder)))

(defn to-edn
  [^ApiAuthApiKeyConfig arg]
  {:post [(global/strict! :gcp.genai.types/ApiAuthApiKeyConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.apiKeySecretVersion arg))
        (assoc :apiKeySecretVersion
          (when (.isPresent (.apiKeySecretVersion arg))
            (.get (.apiKeySecretVersion arg))))
      (.isPresent (.apiKeyString arg)) (assoc :apiKeyString
                                         (when (.isPresent (.apiKeyString arg))
                                           (.get (.apiKeyString arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "The API secret. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ApiAuthApiKeyConfig}
   [:apiKeySecretVersion
    {:optional true,
     :getter-doc
       "Required. The SecretManager secret version resource name storing API key. e.g.\nprojects/{project}/secrets/{secret}/versions/{version}",
     :setter-doc
       "Setter for apiKeySecretVersion.\n\n<p>apiKeySecretVersion: Required. The SecretManager secret version resource name storing API\nkey. e.g. projects/{project}/secrets/{secret}/versions/{version}"}
    [:string {:min 1, :gen/max 1}]]
   [:apiKeyString
    {:optional true,
     :getter-doc
       "The API key string. Either this or `api_key_secret_version` must be set.",
     :setter-doc
       "Setter for apiKeyString.\n\n<p>apiKeyString: The API key string. Either this or `api_key_secret_version` must be set."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ApiAuthApiKeyConfig"
                          {:gcp.genai.types/ApiAuthApiKeyConfig schema})