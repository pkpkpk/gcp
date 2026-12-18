;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmProbability
  {:doc "Output only. The probability of harm for this category."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmProbability"
   :gcp.dev/certification
     {:base-seed 1797600007033
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600007033 :standard 1797600007034 :stress 1797600007035}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:20:07.968644504Z"}}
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
  {:post [(global/strict! :gcp.genai.types/HarmProbability % :to-edn)]}
  (when arg (.toString arg)))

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