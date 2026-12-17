;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaModality
  {:doc "The modality that this token count applies to."
   :file-git-sha "df1288b41fb885186781caa62321085034cac6eb"
   :fqcn "com.google.genai.types.MediaModality"
   :gcp.dev/certification
     {:base-seed 1797517265866
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797517265866 :standard 1797517265867 :stress 1797517265868}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T14:21:06.675023314Z"}}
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