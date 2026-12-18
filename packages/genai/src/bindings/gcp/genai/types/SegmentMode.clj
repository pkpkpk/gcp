;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentMode
  {:doc "Enum that represents the segmentation mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentMode"
   :gcp.dev/certification
     {:base-seed 1797534726831
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534726831 :standard 1797534726832 :stress 1797534726833}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:12:07.743510188Z"}}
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