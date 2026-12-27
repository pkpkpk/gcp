;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaModality
  {:doc "The modality that this token count applies to."
   :file-git-sha "df1288b41fb885186781caa62321085034cac6eb"
   :fqcn "com.google.genai.types.MediaModality"
   :gcp.dev/certification
     {:base-seed 1798405315140
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405315140 :standard 1798405315141 :stress 1798405315142}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:57.349154769Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types MediaModality MediaModality$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for MediaModality.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/MediaModality.Known} "MODALITY_UNSPECIFIED" "TEXT"
   "IMAGE" "VIDEO" "AUDIO" "DOCUMENT" "MEDIA_MODALITY_UNSPECIFIED"])

(defn ^MediaModality from-edn
  [arg]
  (global/strict! :gcp.genai.types/MediaModality arg :from-edn)
  (MediaModality. arg))

(defn to-edn
  [^MediaModality arg]
  {:post [(global/strict! :gcp.genai.types/MediaModality % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The modality that this token count applies to.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/MediaModality} "MODALITY_UNSPECIFIED" "TEXT"
   "IMAGE" "VIDEO" "AUDIO" "DOCUMENT" "MEDIA_MODALITY_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.MediaModality"
                          {:gcp.genai.types/MediaModality schema,
                           :gcp.genai.types/MediaModality.Known Known-schema})