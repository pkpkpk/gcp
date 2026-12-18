;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfigHttpBasicAuthConfig
  {:doc
     "Config for HTTP Basic Authentication. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthConfigHttpBasicAuthConfig"
   :gcp.dev/certification
     {:base-seed 1797598503104
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598503104 :standard 1797598503105 :stress 1797598503106}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:03.928005221Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AuthConfigHttpBasicAuthConfig
            AuthConfigHttpBasicAuthConfig$Builder]))

(declare from-edn to-edn)

(defn ^AuthConfigHttpBasicAuthConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AuthConfigHttpBasicAuthConfig arg :from-edn)
  (let [builder (AuthConfigHttpBasicAuthConfig/builder)]
    (when (some? (get arg :credentialSecret))
      (.credentialSecret builder (get arg :credentialSecret)))
    (.build builder)))

(defn to-edn
  [^AuthConfigHttpBasicAuthConfig arg]
  {:post [(global/strict! :gcp.genai.types/AuthConfigHttpBasicAuthConfig
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.credentialSecret arg))
        (assoc :credentialSecret
          (when (.isPresent (.credentialSecret arg))
            (.get (.credentialSecret arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for HTTP Basic Authentication. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AuthConfigHttpBasicAuthConfig}
   [:credentialSecret
    {:optional true,
     :getter-doc
       "Required. The name of the SecretManager secret version resource storing the base64 encoded\ncredentials. Format: `projects/{project}/secrets/{secrete}/versions/{version}` - If specified,\nthe `secretmanager.versions.access` permission should be granted to Vertex AI Extension Service\nAgent (https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nspecified resource.",
     :setter-doc
       "Setter for credentialSecret.\n\n<p>credentialSecret: Required. The name of the SecretManager secret version resource storing\nthe base64 encoded credentials. Format:\n`projects/{project}/secrets/{secrete}/versions/{version}` - If specified, the\n`secretmanager.versions.access` permission should be granted to Vertex AI Extension Service\nAgent (https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nspecified resource."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.AuthConfigHttpBasicAuthConfig"
                          {:gcp.genai.types/AuthConfigHttpBasicAuthConfig
                             schema})