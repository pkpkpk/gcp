;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthType
  {:doc "Type of auth scheme. This enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthType"
   :gcp.dev/certification
     {:base-seed 1797598508377
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598508377 :standard 1797598508378 :stress 1797598508379}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:09.201908239Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AuthType AuthType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for AuthType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/AuthType.Known} "AUTH_TYPE_UNSPECIFIED" "NO_AUTH"
   "API_KEY_AUTH" "HTTP_BASIC_AUTH" "GOOGLE_SERVICE_ACCOUNT_AUTH" "OAUTH"
   "OIDC_AUTH"])

(defn ^AuthType from-edn
  [arg]
  (global/strict! :gcp.genai.types/AuthType arg :from-edn)
  (AuthType. arg))

(defn to-edn
  [^AuthType arg]
  {:post [(global/strict! :gcp.genai.types/AuthType % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Type of auth scheme. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/AuthType} "AUTH_TYPE_UNSPECIFIED" "NO_AUTH"
   "API_KEY_AUTH" "HTTP_BASIC_AUTH" "GOOGLE_SERVICE_ACCOUNT_AUTH" "OAUTH"
   "OIDC_AUTH"])

(global/include-registry! "gcp.genai.types.AuthType"
                          {:gcp.genai.types/AuthType schema,
                           :gcp.genai.types/AuthType.Known Known-schema})