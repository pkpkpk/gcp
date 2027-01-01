;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsGroundingTypes
  {:doc
     "Defines the types of Google Maps grounding that can be enabled and their configurations. This\ndata type is not supported in Gemini API."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.GoogleMapsGroundingTypes"
   :gcp.dev/certification
     {:base-seed 1798637223286
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223286 :standard 1798637223287 :stress 1798637223288}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.289735247Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.GoogleMapsPlaces :as GoogleMapsPlaces]
            [gcp.genai.types.GoogleMapsRouting :as GoogleMapsRouting]
            [gcp.global :as global])
  (:import [com.google.genai.types GoogleMapsGroundingTypes
            GoogleMapsGroundingTypes$Builder]))

(declare from-edn to-edn)

(defn ^GoogleMapsGroundingTypes from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleMapsGroundingTypes arg :from-edn)
  (let [builder (GoogleMapsGroundingTypes/builder)]
    (when (some? (get arg :places))
      (.places builder (GoogleMapsPlaces/from-edn (get arg :places))))
    (when (some? (get arg :routing))
      (.routing builder (GoogleMapsRouting/from-edn (get arg :routing))))
    (.build builder)))

(defn to-edn
  [^GoogleMapsGroundingTypes arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.places arg)) (assoc :places
                                             (when (.isPresent (.places arg))
                                               (GoogleMapsPlaces/to-edn
                                                 (.get (.places arg)))))
                (.isPresent (.routing arg)) (assoc :routing
                                              (when (.isPresent (.routing arg))
                                                (GoogleMapsRouting/to-edn
                                                  (.get (.routing arg))))))]
      (global/strict! :gcp.genai.types/GoogleMapsGroundingTypes res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Defines the types of Google Maps grounding that can be enabled and their configurations. This\ndata type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleMapsGroundingTypes}
   [:places
    {:optional true,
     :getter-doc
       "Optional. Enables grounding with Google Maps Places. This is the default grounding type when no\n`GroundingTypes` are specified.",
     :setter-doc
       "Setter for places.\n\n<p>places: Optional. Enables grounding with Google Maps Places. This is the default grounding\ntype when no `GroundingTypes` are specified."}
    :gcp.genai.types/GoogleMapsPlaces]
   [:routing
    {:optional true,
     :getter-doc
       "Optional. Enables grounding with Google Maps Routing APIs (ComputeRoutes and SearchAlongRoute).\nAlso enabled by default for Gemini 4 and later models when no `GroundingTypes` are specified.",
     :setter-doc
       "Setter for routing.\n\n<p>routing: Optional. Enables grounding with Google Maps Routing APIs (ComputeRoutes and\nSearchAlongRoute). Also enabled by default for Gemini 4 and later models when no\n`GroundingTypes` are specified."}
    :gcp.genai.types/GoogleMapsRouting]])

(global/include-registry! "gcp.genai.types.GoogleMapsGroundingTypes"
                          {:gcp.genai.types/GoogleMapsGroundingTypes schema})