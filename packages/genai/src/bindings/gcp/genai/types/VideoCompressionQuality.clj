;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoCompressionQuality
  {:doc "Enum that controls the compression quality of the generated videos."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoCompressionQuality"
   :gcp.dev/certification
     {:base-seed 1798406343746
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406343746 :standard 1798406343747 :stress 1798406343748}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:19:06.191353986Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VideoCompressionQuality
            VideoCompressionQuality$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VideoCompressionQuality.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VideoCompressionQuality.Known} "OPTIMIZED"
   "LOSSLESS" "VIDEO_COMPRESSION_QUALITY_UNSPECIFIED"])

(defn ^VideoCompressionQuality from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoCompressionQuality arg :from-edn)
  (VideoCompressionQuality. arg))

(defn to-edn
  [^VideoCompressionQuality arg]
  {:post [(global/strict! :gcp.genai.types/VideoCompressionQuality % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum that controls the compression quality of the generated videos.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VideoCompressionQuality} "OPTIMIZED" "LOSSLESS"
   "VIDEO_COMPRESSION_QUALITY_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VideoCompressionQuality"
                          {:gcp.genai.types/VideoCompressionQuality schema,
                           :gcp.genai.types/VideoCompressionQuality.Known
                             Known-schema})