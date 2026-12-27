;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Outcome
  {:doc "Outcome of the code execution."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.Outcome"
   :gcp.dev/certification
     {:base-seed 1798405362802
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405362802 :standard 1798405362803 :stress 1798405362804}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:02:45.016542328Z"}}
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