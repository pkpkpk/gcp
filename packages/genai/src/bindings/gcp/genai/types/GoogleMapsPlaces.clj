;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsPlaces
  {:doc
     "Grounding with Google Maps Places data (e.g. QueryPlaces). This is the default Google Maps\ngrounding type when no other type is specified. This data type is not supported in Gemini API."
   :file-git-sha "d8d061341d667e7983f12610003bf37955f004dc"
   :fqcn "com.google.genai.types.GoogleMapsPlaces"
   :gcp.dev/certification
     {:base-seed 1797599750207
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599750207 :standard 1797599750208 :stress 1797599750209}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:15:51.071490426Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GoogleMapsPlaces GoogleMapsPlaces$Builder]))

(declare from-edn to-edn)

(defn ^GoogleMapsPlaces from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleMapsPlaces arg :from-edn)
  (let [builder (GoogleMapsPlaces/builder)] (.build builder)))

(defn to-edn
  [^GoogleMapsPlaces arg]
  {:post [(global/strict! :gcp.genai.types/GoogleMapsPlaces % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "Grounding with Google Maps Places data (e.g. QueryPlaces). This is the default Google Maps\ngrounding type when no other type is specified. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleMapsPlaces}])

(global/include-registry! "gcp.genai.types.GoogleMapsPlaces"
                          {:gcp.genai.types/GoogleMapsPlaces schema})