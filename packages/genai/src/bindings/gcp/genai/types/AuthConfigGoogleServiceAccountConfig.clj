;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfigGoogleServiceAccountConfig
  {:doc
     "Config for Google Service Account Authentication. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthConfigGoogleServiceAccountConfig"
   :gcp.dev/certification
     {:base-seed 1797598500458
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598500458 :standard 1797598500459 :stress 1797598500460}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:01.324506016Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AuthConfigGoogleServiceAccountConfig
            AuthConfigGoogleServiceAccountConfig$Builder]))

(declare from-edn to-edn)

(defn ^AuthConfigGoogleServiceAccountConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AuthConfigGoogleServiceAccountConfig
                  arg
                  :from-edn)
  (let [builder (AuthConfigGoogleServiceAccountConfig/builder)]
    (when (some? (get arg :serviceAccount))
      (.serviceAccount builder (get arg :serviceAccount)))
    (.build builder)))

(defn to-edn
  [^AuthConfigGoogleServiceAccountConfig arg]
  {:post [(global/strict! :gcp.genai.types/AuthConfigGoogleServiceAccountConfig
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.serviceAccount arg)) (assoc :serviceAccount
                                           (when (.isPresent (.serviceAccount
                                                               arg))
                                             (.get (.serviceAccount arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for Google Service Account Authentication. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AuthConfigGoogleServiceAccountConfig}
   [:serviceAccount
    {:optional true,
     :getter-doc
       "Optional. The service account that the extension execution service runs as. - If the service\naccount is specified, the `iam.serviceAccounts.getAccessToken` permission should be granted to\nVertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nspecified service account. - If not specified, the Vertex AI Extension Service Agent will be\nused to execute the Extension.",
     :setter-doc
       "Setter for serviceAccount.\n\n<p>serviceAccount: Optional. The service account that the extension execution service runs\nas. - If the service account is specified, the `iam.serviceAccounts.getAccessToken`\npermission should be granted to Vertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nspecified service account. - If not specified, the Vertex AI Extension Service Agent will be\nused to execute the Extension."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.AuthConfigGoogleServiceAccountConfig"
                          {:gcp.genai.types/AuthConfigGoogleServiceAccountConfig
                             schema})