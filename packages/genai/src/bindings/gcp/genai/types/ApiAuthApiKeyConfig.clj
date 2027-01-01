;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiAuthApiKeyConfig
  {:doc "The API secret. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiAuthApiKeyConfig"
   :gcp.dev/certification
     {:base-seed 1798637219386
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219386 :standard 1798637219387 :stress 1798637219388}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.389678085Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.apiKeySecretVersion arg))
                  (assoc :apiKeySecretVersion
                    (when (.isPresent (.apiKeySecretVersion arg))
                      (.get (.apiKeySecretVersion arg))))
                (.isPresent (.apiKeyString arg))
                  (assoc :apiKeyString
                    (when (.isPresent (.apiKeyString arg))
                      (.get (.apiKeyString arg)))))]
      (global/strict! :gcp.genai.types/ApiAuthApiKeyConfig res :to-edn)
      res)))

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