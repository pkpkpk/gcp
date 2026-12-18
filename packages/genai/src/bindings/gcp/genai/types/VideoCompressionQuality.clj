;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoCompressionQuality
  {:doc "Enum that controls the compression quality of the generated videos."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoCompressionQuality"
   :gcp.dev/certification
     {:base-seed 1797600161689
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600161689 :standard 1797600161690 :stress 1797600161691}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:42.594496701Z"}}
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