;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiKeyConfig
  {:doc
     "Config for authentication with API key. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiKeyConfig"
   :gcp.dev/certification
     {:base-seed 1797534232219
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534232219 :standard 1797534232220 :stress 1797534232221}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:03:53.133943666Z"}}
  (:require [gcp.genai.types.HttpElementLocation :as HttpElementLocation]
            [gcp.global :as global])
  (:import [com.google.genai.types ApiKeyConfig ApiKeyConfig$Builder]))

(declare from-edn to-edn)

(defn ^ApiKeyConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ApiKeyConfig arg :from-edn)
  (let [builder (ApiKeyConfig/builder)]
    (when (some? (get arg :apiKeySecret))
      (.apiKeySecret builder (get arg :apiKeySecret)))
    (when (some? (get arg :apiKeyString))
      (.apiKeyString builder (get arg :apiKeyString)))
    (when (some? (get arg :httpElementLocation))
      (.httpElementLocation builder
                            (HttpElementLocation/from-edn
                              (get arg :httpElementLocation))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ApiKeyConfig arg]
  {:post [(global/strict! :gcp.genai.types/ApiKeyConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.apiKeySecret arg)) (assoc :apiKeySecret
                                         (when (.isPresent (.apiKeySecret arg))
                                           (.get (.apiKeySecret arg))))
      (.isPresent (.apiKeyString arg)) (assoc :apiKeyString
                                         (when (.isPresent (.apiKeyString arg))
                                           (.get (.apiKeyString arg))))
      (.isPresent (.httpElementLocation arg))
        (assoc :httpElementLocation
          (when (.isPresent (.httpElementLocation arg))
            (HttpElementLocation/to-edn (.get (.httpElementLocation arg)))))
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for authentication with API key. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ApiKeyConfig}
   [:apiKeySecret
    {:optional true,
     :getter-doc
       "Optional. The name of the SecretManager secret version resource storing the API key. Format:\n`projects/{project}/secrets/{secrete}/versions/{version}` - If both `api_key_secret` and\n`api_key_string` are specified, this field takes precedence over `api_key_string`. - If\nspecified, the `secretmanager.versions.access` permission should be granted to Vertex AI\nExtension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nspecified resource.",
     :setter-doc
       "Setter for apiKeySecret.\n\n<p>apiKeySecret: Optional. The name of the SecretManager secret version resource storing the\nAPI key. Format: `projects/{project}/secrets/{secrete}/versions/{version}` - If both\n`api_key_secret` and `api_key_string` are specified, this field takes precedence over\n`api_key_string`. - If specified, the `secretmanager.versions.access` permission should be\ngranted to Vertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nspecified resource."}
    [:string {:min 1, :gen/max 1}]]
   [:apiKeyString
    {:optional true,
     :getter-doc "Optional. The API key to be used in the request directly.",
     :setter-doc
       "Setter for apiKeyString.\n\n<p>apiKeyString: Optional. The API key to be used in the request directly."}
    [:string {:min 1, :gen/max 1}]]
   [:httpElementLocation
    {:optional true,
     :getter-doc "Optional. The location of the API key.",
     :setter-doc
       "Setter for httpElementLocation.\n\n<p>httpElementLocation: Optional. The location of the API key."}
    :gcp.genai.types/HttpElementLocation]
   [:name
    {:optional true,
     :getter-doc
       "Optional. The parameter name of the API key. E.g. If the API request is\n\"https://example.com/act?api_key=\", \"api_key\" would be the parameter name.",
     :setter-doc
       "Setter for name.\n\n<p>name: Optional. The parameter name of the API key. E.g. If the API request is\n\"https://example.com/act?api_key=\", \"api_key\" would be the parameter name."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ApiKeyConfig"
                          {:gcp.genai.types/ApiKeyConfig schema})