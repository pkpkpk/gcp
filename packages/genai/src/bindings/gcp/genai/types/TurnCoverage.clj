;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TurnCoverage
  {:doc "Options about which input is included in the user's turn."
   :file-git-sha "dbc4c33887d8d66cca0e474fde5faa8e98e13802"
   :fqcn "com.google.genai.types.TurnCoverage"
   :gcp.dev/certification
     {:base-seed 1798406258075
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406258075 :standard 1798406258076 :stress 1798406258077}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:40.453123668Z"}}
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