;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Outcome
  {:doc "Outcome of the code execution."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.Outcome"
   :gcp.dev/certification
     {:base-seed 1797534273843
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534273843 :standard 1797534273844 :stress 1797534273845}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:34.736490283Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Outcome Outcome$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Outcome.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Outcome.Known} "OUTCOME_UNSPECIFIED" "OUTCOME_OK"
   "OUTCOME_FAILED" "OUTCOME_DEADLINE_EXCEEDED"])

(defn ^Outcome from-edn
  [arg]
  (global/strict! :gcp.genai.types/Outcome arg :from-edn)
  (Outcome. arg))

(defn to-edn
  [^Outcome arg]
  {:post [(global/strict! :gcp.genai.types/Outcome % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Outcome of the code execution.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Outcome} "OUTCOME_UNSPECIFIED" "OUTCOME_OK"
   "OUTCOME_FAILED" "OUTCOME_DEADLINE_EXCEEDED"])

(global/include-registry! "gcp.genai.types.Outcome"
                          {:gcp.genai.types/Outcome schema,
                           :gcp.genai.types/Outcome.Known Known-schema})