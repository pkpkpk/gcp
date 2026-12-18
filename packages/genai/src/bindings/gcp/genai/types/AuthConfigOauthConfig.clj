;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfigOauthConfig
  {:doc "Config for user oauth. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthConfigOauthConfig"
   :gcp.dev/certification
     {:base-seed 1797598505689
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598505689 :standard 1797598505690 :stress 1797598505691}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:06.542884354Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AuthConfigOauthConfig
            AuthConfigOauthConfig$Builder]))

(declare from-edn to-edn)

(defn ^AuthConfigOauthConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AuthConfigOauthConfig arg :from-edn)
  (let [builder (AuthConfigOauthConfig/builder)]
    (when (some? (get arg :accessToken))
      (.accessToken builder (get arg :accessToken)))
    (when (some? (get arg :serviceAccount))
      (.serviceAccount builder (get arg :serviceAccount)))
    (.build builder)))

(defn to-edn
  [^AuthConfigOauthConfig arg]
  {:post [(global/strict! :gcp.genai.types/AuthConfigOauthConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.accessToken arg)) (assoc :accessToken
                                        (when (.isPresent (.accessToken arg))
                                          (.get (.accessToken arg))))
      (.isPresent (.serviceAccount arg)) (assoc :serviceAccount
                                           (when (.isPresent (.serviceAccount
                                                               arg))
                                             (.get (.serviceAccount arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for user oauth. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AuthConfigOauthConfig}
   [:accessToken
    {:optional true,
     :getter-doc
       "Access token for extension endpoint. Only used to propagate token from\n[[ExecuteExtensionRequest.runtime_auth_config]] at request time.",
     :setter-doc
       "Setter for accessToken.\n\n<p>accessToken: Access token for extension endpoint. Only used to propagate token from\n[[ExecuteExtensionRequest.runtime_auth_config]] at request time."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "The service account used to generate access tokens for executing the Extension. - If the\nservice account is specified, the `iam.serviceAccounts.getAccessToken` permission should be\ngranted to Vertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the provided\nservice account.",
     :setter-doc
       "Setter for serviceAccount.\n\n<p>serviceAccount: The service account used to generate access tokens for executing the\nExtension. - If the service account is specified, the `iam.serviceAccounts.getAccessToken`\npermission should be granted to Vertex AI Extension Service Agent\n(https://cloud.google.com/vertex-ai/docs/general/access-control#service-agents) on the\nprovided service account."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.AuthConfigOauthConfig"
                          {:gcp.genai.types/AuthConfigOauthConfig schema})