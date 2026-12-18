;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsRouting
  {:doc
     "Grounding with Google Maps Routing APIs (ComputeRoutes and SearchAlongRoute). Also enabled by\ndefault for Gemini 4 and later models when no grounding type is specified. This data type is not\nsupported in Gemini API."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.GoogleMapsRouting"
   :gcp.dev/certification
     {:base-seed 1797534348945
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534348945 :standard 1797534348946 :stress 1797534348947}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:49.825259181Z"}}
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