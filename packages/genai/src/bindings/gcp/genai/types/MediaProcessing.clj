;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaProcessing
  {:doc
     "The strategy used by the model to process this part's media. This field is only meaningful for\nvideo parts (`inline_data` or `file_data` with a video MIME type). Non-video parts ignore this\nfield."
   :file-git-sha "b8494ccd48e85642ca968f81edde3bb70f27c236"
   :fqcn "com.google.genai.types.MediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798637221145
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221145 :standard 1798637221146 :stress 1798637221147}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.148164193Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/MediaProcessing res :to-edn)
      res)))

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