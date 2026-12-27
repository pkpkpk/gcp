;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MediaProcessing
  {:doc
     "The strategy used by the model to process this part's media. This field is only meaningful for\nvideo parts (`inline_data` or `file_data` with a video MIME type). Non-video parts ignore this\nfield."
   :file-git-sha "b8494ccd48e85642ca968f81edde3bb70f27c236"
   :fqcn "com.google.genai.types.MediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798405407876
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405407876 :standard 1798405407877 :stress 1798405407878}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:30.104496158Z"}}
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