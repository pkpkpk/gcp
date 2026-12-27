;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PersonGeneration
  {:doc "Enum that controls the generation of people."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PersonGeneration"
   :gcp.dev/certification
     {:base-seed 1798405609274
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405609274 :standard 1798405609275 :stress 1798405609276}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:06:51.477626700Z"}}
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