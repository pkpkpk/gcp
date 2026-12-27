;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyFilterLevel
  {:doc "Enum that controls the safety filter level for objectionable content."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SafetyFilterLevel"
   :gcp.dev/certification
     {:base-seed 1798405612453
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405612453 :standard 1798405612454 :stress 1798405612455}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:06:54.630242710Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SafetyFilterLevel SafetyFilterLevel$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for SafetyFilterLevel.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/SafetyFilterLevel.Known} "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE"
   "SAFETY_FILTER_LEVEL_UNSPECIFIED"])

(defn ^SafetyFilterLevel from-edn
  [arg]
  (global/strict! :gcp.genai.types/SafetyFilterLevel arg :from-edn)
  (SafetyFilterLevel. arg))

(defn to-edn
  [^SafetyFilterLevel arg]
  {:post [(global/strict! :gcp.genai.types/SafetyFilterLevel % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Enum that controls the safety filter level for objectionable content.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/SafetyFilterLevel} "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE"
   "SAFETY_FILTER_LEVEL_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.SafetyFilterLevel"
                          {:gcp.genai.types/SafetyFilterLevel schema,
                           :gcp.genai.types/SafetyFilterLevel.Known
                             Known-schema})