;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiAuth
  {:doc
     "The generic reusable api auth config. Deprecated. Please use AuthConfig\n(google/cloud/aiplatform/master/auth.proto) instead. This data type is not supported in Gemini\nAPI."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiAuth"
   :gcp.dev/certification
     {:base-seed 1798637219413
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219413 :standard 1798637219414 :stress 1798637219415}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.416911610Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.apiKeyConfig arg))
                  (assoc :apiKeyConfig
                    (when (.isPresent (.apiKeyConfig arg))
                      (ApiAuthApiKeyConfig/to-edn (.get (.apiKeyConfig
                                                          arg))))))]
      (global/strict! :gcp.genai.types/ApiAuth res :to-edn)
      res)))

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