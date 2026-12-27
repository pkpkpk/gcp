;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmProbability
  {:doc "Output only. The probability of harm for this category."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmProbability"
   :gcp.dev/certification
     {:base-seed 1798405973672
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405973672 :standard 1798405973673 :stress 1798405973674}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:55.931319830Z"}}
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