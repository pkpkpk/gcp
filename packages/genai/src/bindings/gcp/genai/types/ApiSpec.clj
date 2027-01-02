;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ApiSpec
  {:doc
     "The API spec that the external API implements. This enum is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ApiSpec"
   :gcp.dev/certification
     {:base-seed 1798842836917
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842836917 :standard 1798842836918 :stress 1798842836919}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.920371781Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ApiSpec res :to-edn)
      res)))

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