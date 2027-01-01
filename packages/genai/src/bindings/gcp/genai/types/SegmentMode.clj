;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SegmentMode
  {:doc "Enum that represents the segmentation mode."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SegmentMode"
   :gcp.dev/certification
     {:base-seed 1798637244898
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637244898 :standard 1798637244899 :stress 1798637244900}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:24.900819898Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/SegmentMode res :to-edn)
      res)))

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