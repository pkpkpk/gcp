;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsPlaces
  {:doc
     "Grounding with Google Maps Places data (e.g. QueryPlaces). This is the default Google Maps\ngrounding type when no other type is specified. This data type is not supported in Gemini API."
   :file-git-sha "d8d061341d667e7983f12610003bf37955f004dc"
   :fqcn "com.google.genai.types.GoogleMapsPlaces"
   :gcp.dev/certification
     {:base-seed 1798842841895
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842841895 :standard 1798842841896 :stress 1798842841897}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:01.897800421Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GoogleMapsPlaces GoogleMapsPlaces$Builder]))

(declare from-edn to-edn)

(defn ^GoogleMapsPlaces from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleMapsPlaces arg :from-edn)
  (let [builder (GoogleMapsPlaces/builder)] (.build builder)))

(defn to-edn
  [^GoogleMapsPlaces arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/GoogleMapsPlaces res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Grounding with Google Maps Places data (e.g. QueryPlaces). This is the default Google Maps\ngrounding type when no other type is specified. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleMapsPlaces}])

(global/include-registry! "gcp.genai.types.GoogleMapsPlaces"
                          {:gcp.genai.types/GoogleMapsPlaces schema})