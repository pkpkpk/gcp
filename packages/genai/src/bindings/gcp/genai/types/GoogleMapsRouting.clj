;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsRouting
  {:doc
     "Grounding with Google Maps Routing APIs (ComputeRoutes and SearchAlongRoute). Also enabled by\ndefault for Gemini 4 and later models when no grounding type is specified. This data type is not\nsupported in Gemini API."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.GoogleMapsRouting"
   :gcp.dev/certification
     {:base-seed 1798637223256
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223256 :standard 1798637223257 :stress 1798637223258}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.258586375Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.genai.types/GoogleMapsRouting res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Grounding with Google Maps Routing APIs (ComputeRoutes and SearchAlongRoute). Also enabled by\ndefault for Gemini 4 and later models when no grounding type is specified. This data type is not\nsupported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleMapsRouting}])

(global/include-registry! "gcp.genai.types.GoogleMapsRouting"
                          {:gcp.genai.types/GoogleMapsRouting schema})