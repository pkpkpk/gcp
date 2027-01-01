;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfigHttpBasicAuthConfig
  {:doc
     "Config for HTTP Basic Authentication. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthConfigHttpBasicAuthConfig"
   :gcp.dev/certification
     {:base-seed 1798637219537
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219537 :standard 1798637219538 :stress 1798637219539}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.540325690Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.credentialSecret arg))
                  (assoc :credentialSecret
                    (when (.isPresent (.credentialSecret arg))
                      (.get (.credentialSecret arg)))))]
      (global/strict! :gcp.genai.types/AuthConfigHttpBasicAuthConfig
                      res
                      :to-edn)
      res)))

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