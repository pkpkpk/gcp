;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationMaskMode
  {:doc "Enum for the mask mode of a video generation mask."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationMaskMode"
   :gcp.dev/certification
     {:base-seed 1798842865199
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842865199 :standard 1798842865200 :stress 1798842865201}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:25.201458277Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VideoGenerationMaskMode
            VideoGenerationMaskMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VideoGenerationMaskMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VideoGenerationMaskMode.Known} "INSERT" "REMOVE"
   "REMOVE_STATIC" "OUTPAINT" "VIDEO_GENERATION_MASK_MODE_UNSPECIFIED"])

(defn ^VideoGenerationMaskMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoGenerationMaskMode arg :from-edn)
  (VideoGenerationMaskMode. arg))

(defn to-edn
  [^VideoGenerationMaskMode arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/VideoGenerationMaskMode res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum for the mask mode of a video generation mask.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VideoGenerationMaskMode} "INSERT" "REMOVE"
   "REMOVE_STATIC" "OUTPAINT" "VIDEO_GENERATION_MASK_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VideoGenerationMaskMode"
                          {:gcp.genai.types/VideoGenerationMaskMode schema,
                           :gcp.genai.types/VideoGenerationMaskMode.Known
                             Known-schema})