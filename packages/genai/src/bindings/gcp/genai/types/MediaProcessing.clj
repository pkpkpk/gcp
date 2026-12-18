;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaProcessing
  {:doc
     "The strategy used by the model to process this part's media. This field is only meaningful for\nvideo parts (`inline_data` or `file_data` with a video MIME type). Non-video parts ignore this\nfield."
   :file-git-sha "b8494ccd48e85642ca968f81edde3bb70f27c236"
   :fqcn "com.google.genai.types.MediaProcessing"
   :gcp.dev/certification
     {:base-seed 1797599521590
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599521590 :standard 1797599521591 :stress 1797599521592}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:02.427545337Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types MediaProcessing MediaProcessing$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for MediaProcessing.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/MediaProcessing.Known}
   "MEDIA_PROCESSING_UNSPECIFIED" "STATIC" "AGENTIC" "AUTO"])

(defn ^MediaProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.types/MediaProcessing arg :from-edn)
  (MediaProcessing. arg))

(defn to-edn
  [^MediaProcessing arg]
  {:post [(global/strict! :gcp.genai.types/MediaProcessing % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The strategy used by the model to process this part's media. This field is only meaningful for\nvideo parts (`inline_data` or `file_data` with a video MIME type). Non-video parts ignore this\nfield.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/MediaProcessing} "MEDIA_PROCESSING_UNSPECIFIED"
   "STATIC" "AGENTIC" "AUTO"])

(global/include-registry! "gcp.genai.types.MediaProcessing"
                          {:gcp.genai.types/MediaProcessing schema,
                           :gcp.genai.types/MediaProcessing.Known Known-schema})