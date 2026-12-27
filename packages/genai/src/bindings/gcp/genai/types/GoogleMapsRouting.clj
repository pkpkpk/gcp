;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsRouting
  {:doc
     "Grounding with Google Maps Routing APIs (ComputeRoutes and SearchAlongRoute). Also enabled by\ndefault for Gemini 4 and later models when no grounding type is specified. This data type is not\nsupported in Gemini API."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.GoogleMapsRouting"
   :gcp.dev/certification
     {:base-seed 1798405522689
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405522689 :standard 1798405522690 :stress 1798405522691}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:24.870116659Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GoogleMapsRouting
            GoogleMapsRouting$Builder]))

(declare from-edn to-edn)

(defn ^GoogleMapsRouting from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleMapsRouting arg :from-edn)
  (let [builder (GoogleMapsRouting/builder)] (.build builder)))

(defn to-edn
  [^GoogleMapsRouting arg]
  {:post [(global/strict! :gcp.genai.types/GoogleMapsRouting % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "Grounding with Google Maps Routing APIs (ComputeRoutes and SearchAlongRoute). Also enabled by\ndefault for Gemini 4 and later models when no grounding type is specified. This data type is not\nsupported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleMapsRouting}])

(global/include-registry! "gcp.genai.types.GoogleMapsRouting"
                          {:gcp.genai.types/GoogleMapsRouting schema})