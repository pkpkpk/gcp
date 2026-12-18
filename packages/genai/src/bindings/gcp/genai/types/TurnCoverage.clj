;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TurnCoverage
  {:doc "Options about which input is included in the user's turn."
   :file-git-sha "dbc4c33887d8d66cca0e474fde5faa8e98e13802"
   :fqcn "com.google.genai.types.TurnCoverage"
   :gcp.dev/certification
     {:base-seed 1797600115369
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600115369 :standard 1797600115370 :stress 1797600115371}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:56.311552419Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TurnCoverage TurnCoverage$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for TurnCoverage.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/TurnCoverage.Known} "TURN_COVERAGE_UNSPECIFIED"
   "TURN_INCLUDES_ONLY_ACTIVITY" "TURN_INCLUDES_ALL_INPUT"
   "TURN_INCLUDES_AUDIO_ACTIVITY_AND_ALL_VIDEO"])

(defn ^TurnCoverage from-edn
  [arg]
  (global/strict! :gcp.genai.types/TurnCoverage arg :from-edn)
  (TurnCoverage. arg))

(defn to-edn
  [^TurnCoverage arg]
  {:post [(global/strict! :gcp.genai.types/TurnCoverage % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Options about which input is included in the user's turn.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/TurnCoverage} "TURN_COVERAGE_UNSPECIFIED"
   "TURN_INCLUDES_ONLY_ACTIVITY" "TURN_INCLUDES_ALL_INPUT"
   "TURN_INCLUDES_AUDIO_ACTIVITY_AND_ALL_VIDEO"])

(global/include-registry! "gcp.genai.types.TurnCoverage"
                          {:gcp.genai.types/TurnCoverage schema,
                           :gcp.genai.types/TurnCoverage.Known Known-schema})