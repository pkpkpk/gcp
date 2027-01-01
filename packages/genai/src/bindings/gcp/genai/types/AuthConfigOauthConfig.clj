;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfigOauthConfig
  {:doc "Config for user oauth. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthConfigOauthConfig"
   :gcp.dev/certification
     {:base-seed 1798637219568
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219568 :standard 1798637219569 :stress 1798637219570}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.572224988Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.accessToken arg)) (assoc :accessToken
                                                  (when (.isPresent
                                                          (.accessToken arg))
                                                    (.get (.accessToken arg))))
                (.isPresent (.serviceAccount arg))
                  (assoc :serviceAccount
                    (when (.isPresent (.serviceAccount arg))
                      (.get (.serviceAccount arg)))))]
      (global/strict! :gcp.genai.types/AuthConfigOauthConfig res :to-edn)
      res)))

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