;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AuthType
  {:doc "Type of auth scheme. This enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.AuthType"
   :gcp.dev/certification
     {:base-seed 1798842837133
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837133 :standard 1798842837134 :stress 1798842837135}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.135898494Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/AuthType res :to-edn)
      res)))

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