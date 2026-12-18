;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleMapsGroundingTypes
  {:doc
     "Defines the types of Google Maps grounding that can be enabled and their configurations. This\ndata type is not supported in Gemini API."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.GoogleMapsGroundingTypes"
   :gcp.dev/certification
     {:base-seed 1797599753884
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599753884 :standard 1797599753885 :stress 1797599753886}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:15:54.767559830Z"}}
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
  {:post [(global/strict! :gcp.genai.types/GoogleMapsGroundingTypes % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.places arg)) (assoc :places
                                   (when (.isPresent (.places arg))
                                     (GoogleMapsPlaces/to-edn (.get (.places
                                                                      arg)))))
      (.isPresent (.routing arg)) (assoc :routing
                                    (when (.isPresent (.routing arg))
                                      (GoogleMapsRouting/to-edn
                                        (.get (.routing arg))))))))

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