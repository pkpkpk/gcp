;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoCompressionQuality
  {:doc "Enum that controls the compression quality of the generated videos."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoCompressionQuality"
   :gcp.dev/certification
     {:base-seed 1798637241105
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241105 :standard 1798637241106 :stress 1798637241107}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.107661734Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/VideoCompressionQuality res :to-edn)
      res)))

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