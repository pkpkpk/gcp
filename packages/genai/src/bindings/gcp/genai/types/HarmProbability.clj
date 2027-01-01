;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmProbability
  {:doc "Output only. The probability of harm for this category."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmProbability"
   :gcp.dev/certification
     {:base-seed 1798637230661
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230661 :standard 1798637230662 :stress 1798637230663}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.663608623Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HarmProbability HarmProbability$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HarmProbability.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HarmProbability.Known}
   "HARM_PROBABILITY_UNSPECIFIED" "NEGLIGIBLE" "LOW" "MEDIUM" "HIGH"])

(defn ^HarmProbability from-edn
  [arg]
  (global/strict! :gcp.genai.types/HarmProbability arg :from-edn)
  (HarmProbability. arg))

(defn to-edn
  [^HarmProbability arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/HarmProbability res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Output only. The probability of harm for this category.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HarmProbability} "HARM_PROBABILITY_UNSPECIFIED"
   "NEGLIGIBLE" "LOW" "MEDIUM" "HIGH"])

(global/include-registry! "gcp.genai.types.HarmProbability"
                          {:gcp.genai.types/HarmProbability schema,
                           :gcp.genai.types/HarmProbability.Known Known-schema})