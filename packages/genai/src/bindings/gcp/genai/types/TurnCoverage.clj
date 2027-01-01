;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TurnCoverage
  {:doc "Options about which input is included in the user's turn."
   :file-git-sha "dbc4c33887d8d66cca0e474fde5faa8e98e13802"
   :fqcn "com.google.genai.types.TurnCoverage"
   :gcp.dev/certification
     {:base-seed 1798637239285
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239285 :standard 1798637239286 :stress 1798637239287}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.287630251Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/TurnCoverage res :to-edn)
      res)))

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