;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.PartMediaResolutionLevel
  {:doc "The tokenization quality used for given media."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.PartMediaResolutionLevel"
   :gcp.dev/certification
     {:base-seed 1798405411020
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405411020 :standard 1798405411021 :stress 1798405411022}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:33.173484780Z"}}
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