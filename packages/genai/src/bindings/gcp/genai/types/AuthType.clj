;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthType
  {:doc "Type of auth scheme. This enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthType"
   :gcp.dev/certification
     {:base-seed 1798405264174
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405264174 :standard 1798405264175 :stress 1798405264176}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:06.595961759Z"}}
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