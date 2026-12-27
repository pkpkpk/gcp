;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentMode
  {:doc "Enum that represents the segmentation mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentMode"
   :gcp.dev/certification
     {:base-seed 1798406518727
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406518727 :standard 1798406518728 :stress 1798406518729}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:22:01.153677188Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SegmentMode SegmentMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for SegmentMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/SegmentMode.Known} "FOREGROUND" "BACKGROUND"
   "PROMPT" "SEMANTIC" "INTERACTIVE" "SEGMENT_MODE_UNSPECIFIED"])

(defn ^SegmentMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/SegmentMode arg :from-edn)
  (SegmentMode. arg))

(defn to-edn
  [^SegmentMode arg]
  {:post [(global/strict! :gcp.genai.types/SegmentMode % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum that represents the segmentation mode.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/SegmentMode} "FOREGROUND" "BACKGROUND" "PROMPT"
   "SEMANTIC" "INTERACTIVE" "SEGMENT_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.SegmentMode"
                          {:gcp.genai.types/SegmentMode schema,
                           :gcp.genai.types/SegmentMode.Known Known-schema})