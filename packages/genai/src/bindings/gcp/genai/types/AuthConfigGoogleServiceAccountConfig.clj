;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthConfigGoogleServiceAccountConfig
  {:doc
     "Config for Google Service Account Authentication. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthConfigGoogleServiceAccountConfig"
   :gcp.dev/certification
     {:base-seed 1798637219510
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219510 :standard 1798637219511 :stress 1798637219512}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.513670646Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.serviceAccount arg))
                  (assoc :serviceAccount
                    (when (.isPresent (.serviceAccount arg))
                      (.get (.serviceAccount arg)))))]
      (global/strict! :gcp.genai.types/AuthConfigGoogleServiceAccountConfig
                      res
                      :to-edn)
      res)))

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