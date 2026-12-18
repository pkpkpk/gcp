;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartMediaResolutionLevel
  {:doc "The tokenization quality used for given media."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PartMediaResolutionLevel"
   :gcp.dev/certification
     {:base-seed 1797534296018
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534296018 :standard 1797534296019 :stress 1797534296020}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:56.909584951Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types PartMediaResolutionLevel
            PartMediaResolutionLevel$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for PartMediaResolutionLevel.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/PartMediaResolutionLevel.Known}
   "MEDIA_RESOLUTION_UNSPECIFIED" "MEDIA_RESOLUTION_LOW"
   "MEDIA_RESOLUTION_MEDIUM" "MEDIA_RESOLUTION_HIGH"
   "MEDIA_RESOLUTION_ULTRA_HIGH" "PART_MEDIA_RESOLUTION_LEVEL_UNSPECIFIED"])

(defn ^PartMediaResolutionLevel from-edn
  [arg]
  (global/strict! :gcp.genai.types/PartMediaResolutionLevel arg :from-edn)
  (PartMediaResolutionLevel. arg))

(defn to-edn
  [^PartMediaResolutionLevel arg]
  {:post [(global/strict! :gcp.genai.types/PartMediaResolutionLevel % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The tokenization quality used for given media.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/PartMediaResolutionLevel}
   "MEDIA_RESOLUTION_UNSPECIFIED" "MEDIA_RESOLUTION_LOW"
   "MEDIA_RESOLUTION_MEDIUM" "MEDIA_RESOLUTION_HIGH"
   "MEDIA_RESOLUTION_ULTRA_HIGH" "PART_MEDIA_RESOLUTION_LEVEL_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.PartMediaResolutionLevel"
                          {:gcp.genai.types/PartMediaResolutionLevel schema,
                           :gcp.genai.types/PartMediaResolutionLevel.Known
                             Known-schema})