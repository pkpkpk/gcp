;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsPlaces
  {:doc
     "Grounding with Google Maps Places data (e.g. QueryPlaces). This is the default Google Maps\ngrounding type when no other type is specified. This data type is not supported in Gemini API."
   :file-git-sha "d8d061341d667e7983f12610003bf37955f004dc"
   :fqcn "com.google.genai.types.GoogleMapsPlaces"
   :gcp.dev/certification
     {:base-seed 1798405519572
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405519572 :standard 1798405519573 :stress 1798405519574}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:21.749204643Z"}}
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