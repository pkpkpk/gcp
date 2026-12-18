;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PersonGeneration
  {:doc "Enum that controls the generation of people."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PersonGeneration"
   :gcp.dev/certification
     {:base-seed 1797534386410
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534386410 :standard 1797534386411 :stress 1797534386412}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:27.313206536Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types PersonGeneration PersonGeneration$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for PersonGeneration.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/PersonGeneration.Known} "DONT_ALLOW" "ALLOW_ADULT"
   "ALLOW_ALL" "PERSON_GENERATION_UNSPECIFIED"])

(defn ^PersonGeneration from-edn
  [arg]
  (global/strict! :gcp.genai.types/PersonGeneration arg :from-edn)
  (PersonGeneration. arg))

(defn to-edn
  [^PersonGeneration arg]
  {:post [(global/strict! :gcp.genai.types/PersonGeneration % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum that controls the generation of people.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/PersonGeneration} "DONT_ALLOW" "ALLOW_ADULT"
   "ALLOW_ALL" "PERSON_GENERATION_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.PersonGeneration"
                          {:gcp.genai.types/PersonGeneration schema,
                           :gcp.genai.types/PersonGeneration.Known
                             Known-schema})