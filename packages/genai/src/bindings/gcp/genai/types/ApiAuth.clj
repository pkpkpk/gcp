;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiAuth
  {:doc
     "The generic reusable api auth config. Deprecated. Please use AuthConfig\n(google/cloud/aiplatform/master/auth.proto) instead. This data type is not supported in Gemini\nAPI."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiAuth"
   :gcp.dev/certification
     {:base-seed 1797534227735
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534227735 :standard 1797534227736 :stress 1797534227737}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:03:48.629542900Z"}}
  (:require [gcp.genai.types.ApiAuthApiKeyConfig :as ApiAuthApiKeyConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types ApiAuth ApiAuth$Builder]))

(declare from-edn to-edn)

(defn ^ApiAuth from-edn
  [arg]
  (global/strict! :gcp.genai.types/ApiAuth arg :from-edn)
  (let [builder (ApiAuth/builder)]
    (when (some? (get arg :apiKeyConfig))
      (.apiKeyConfig builder
                     (ApiAuthApiKeyConfig/from-edn (get arg :apiKeyConfig))))
    (.build builder)))

(defn to-edn
  [^ApiAuth arg]
  {:post [(global/strict! :gcp.genai.types/ApiAuth % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.apiKeyConfig arg)) (assoc :apiKeyConfig
                                         (when (.isPresent (.apiKeyConfig arg))
                                           (ApiAuthApiKeyConfig/to-edn
                                             (.get (.apiKeyConfig arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The generic reusable api auth config. Deprecated. Please use AuthConfig\n(google/cloud/aiplatform/master/auth.proto) instead. This data type is not supported in Gemini\nAPI.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ApiAuth}
   [:apiKeyConfig
    {:optional true,
     :getter-doc "The API secret.",
     :setter-doc "Setter for apiKeyConfig.\n\n<p>apiKeyConfig: The API secret."}
    :gcp.genai.types/ApiAuthApiKeyConfig]])

(global/include-registry! "gcp.genai.types.ApiAuth"
                          {:gcp.genai.types/ApiAuth schema})