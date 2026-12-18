;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HttpElementLocation
  {:doc "The location of the API key. This enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.HttpElementLocation"
   :gcp.dev/certification
     {:base-seed 1797598495183
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598495183 :standard 1797598495184 :stress 1797598495185}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:56.049823097Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HttpElementLocation
            HttpElementLocation$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HttpElementLocation.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HttpElementLocation.Known} "HTTP_IN_UNSPECIFIED"
   "HTTP_IN_QUERY" "HTTP_IN_HEADER" "HTTP_IN_PATH" "HTTP_IN_BODY"
   "HTTP_IN_COOKIE" "HTTP_ELEMENT_LOCATION_UNSPECIFIED"])

(defn ^HttpElementLocation from-edn
  [arg]
  (global/strict! :gcp.genai.types/HttpElementLocation arg :from-edn)
  (HttpElementLocation. arg))

(defn to-edn
  [^HttpElementLocation arg]
  {:post [(global/strict! :gcp.genai.types/HttpElementLocation % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The location of the API key. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HttpElementLocation} "HTTP_IN_UNSPECIFIED"
   "HTTP_IN_QUERY" "HTTP_IN_HEADER" "HTTP_IN_PATH" "HTTP_IN_BODY"
   "HTTP_IN_COOKIE" "HTTP_ELEMENT_LOCATION_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.HttpElementLocation"
                          {:gcp.genai.types/HttpElementLocation schema,
                           :gcp.genai.types/HttpElementLocation.Known
                             Known-schema})