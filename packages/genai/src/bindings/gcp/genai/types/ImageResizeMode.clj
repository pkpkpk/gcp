;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageResizeMode
  {:doc "Resize mode for the image input for video generation."
   :file-git-sha "e089fcb3d99a03cc1ecb7786b8ef58966c25ac4d"
   :fqcn "com.google.genai.types.ImageResizeMode"
   :gcp.dev/certification
     {:base-seed 1798406620922
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406620922 :standard 1798406620923 :stress 1798406620924}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:23:43.280601635Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ImageResizeMode % :to-edn)]}
  (when arg (.toString arg)))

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