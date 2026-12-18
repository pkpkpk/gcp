;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyFilterLevel
  {:doc "Enum that controls the safety filter level for objectionable content."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SafetyFilterLevel"
   :gcp.dev/certification
     {:base-seed 1797534387890
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534387890 :standard 1797534387891 :stress 1797534387892}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:28.775998032Z"}}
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