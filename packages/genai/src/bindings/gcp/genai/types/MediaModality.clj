;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaModality
  {:doc "The modality that this token count applies to."
   :file-git-sha "df1288b41fb885186781caa62321085034cac6eb"
   :fqcn "com.google.genai.types.MediaModality"
   :gcp.dev/certification
     {:base-seed 1798637220196
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220196 :standard 1798637220197 :stress 1798637220198}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.198877449Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/MediaModality res :to-edn)
      res)))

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