;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiSpec
  {:doc
     "The API spec that the external API implements. This enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiSpec"
   :gcp.dev/certification
     {:base-seed 1797517233813
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797517233813 :standard 1797517233814 :stress 1797517233815}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T14:20:34.586747624Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ApiSpec ApiSpec$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ApiSpec.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ApiSpec.Known} "API_SPEC_UNSPECIFIED"
   "SIMPLE_SEARCH" "ELASTIC_SEARCH"])

(defn ^ApiSpec from-edn
  [arg]
  (global/strict! :gcp.genai.types/ApiSpec arg :from-edn)
  (ApiSpec. arg))

(defn to-edn
  [^ApiSpec arg]
  {:post [(global/strict! :gcp.genai.types/ApiSpec % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The API spec that the external API implements. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ApiSpec} "API_SPEC_UNSPECIFIED" "SIMPLE_SEARCH"
   "ELASTIC_SEARCH"])

(global/include-registry! "gcp.genai.types.ApiSpec"
                          {:gcp.genai.types/ApiSpec schema,
                           :gcp.genai.types/ApiSpec.Known Known-schema})