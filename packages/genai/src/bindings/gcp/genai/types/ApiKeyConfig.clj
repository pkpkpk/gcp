;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiKeyConfig
  {:doc
     "Config for authentication with API key. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiKeyConfig"
   :gcp.dev/certification
     {:base-seed 1798842836986
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842836986 :standard 1798842836987 :stress 1798842836988}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.992333490Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.apiKeySecret arg))
                  (assoc :apiKeySecret
                    (when (.isPresent (.apiKeySecret arg))
                      (.get (.apiKeySecret arg))))
                (.isPresent (.apiKeyString arg))
                  (assoc :apiKeyString
                    (when (.isPresent (.apiKeyString arg))
                      (.get (.apiKeyString arg))))
                (.isPresent (.httpElementLocation arg))
                  (assoc :httpElementLocation
                    (when (.isPresent (.httpElementLocation arg))
                      (HttpElementLocation/to-edn (.get (.httpElementLocation
                                                          arg)))))
                (.isPresent (.name arg)) (assoc :name
                                           (when (.isPresent (.name arg))
                                             (.get (.name arg)))))]
      (global/strict! :gcp.genai.types/ApiKeyConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for authentication with API key. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ApiKeyConfig}
   [:apiKeySecret
    {:optional true,
     :doc
       "Setter for apiKeySecret.\n\napiKeySecret: Optional. The name of the SecretManager secret version resource storing the\nAPI key. Format: `projects/{project}/secrets/{secrete}/versions/{version}` - If both\n`api_key_secret` and `api_key_string` are specified, this field takes precedence over\n`api_key_string`. - If specified, the `secretmanager.versions.access` permission should be\ngranted to Vertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nspecified resource."}
    [:string {:min 1, :gen/max 1}]]
   [:apiKeyString
    {:optional true,
     :doc
       "Setter for apiKeyString.\n\napiKeyString: Optional. The API key to be used in the request directly."}
    [:string {:min 1, :gen/max 1}]]
   [:httpElementLocation
    {:optional true,
     :doc
       "Setter for httpElementLocation.\n\nhttpElementLocation: Optional. The location of the API key."}
    :gcp.genai.types/HttpElementLocation]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Optional. The parameter name of the API key. E.g. If the API request is\n\"https://example.com/act?api_key=\", \"api_key\" would be the parameter name."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.ApiKeyConfig"
                          {:gcp.genai.types/ApiKeyConfig schema})