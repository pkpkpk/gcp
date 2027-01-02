;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageResizeMode
  {:doc "Resize mode for the image input for video generation."
   :file-git-sha "e089fcb3d99a03cc1ecb7786b8ef58966c25ac4d"
   :fqcn "com.google.genai.types.ImageResizeMode"
   :gcp.dev/certification
     {:base-seed 1798842869794
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842869794 :standard 1798842869795 :stress 1798842869796}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:29.796418498Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageResizeMode ImageResizeMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ImageResizeMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ImageResizeMode.Known} "CROP" "PAD"
   "IMAGE_RESIZE_MODE_UNSPECIFIED"])

(defn ^ImageResizeMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageResizeMode arg :from-edn)
  (ImageResizeMode. arg))

(defn to-edn
  [^ImageResizeMode arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ImageResizeMode res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Resize mode for the image input for video generation.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ImageResizeMode} "CROP" "PAD"
   "IMAGE_RESIZE_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ImageResizeMode"
                          {:gcp.genai.types/ImageResizeMode schema,
                           :gcp.genai.types/ImageResizeMode.Known Known-schema})