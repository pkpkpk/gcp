;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageResizeMode
  {:doc "Resize mode for the image input for video generation."
   :file-git-sha "e089fcb3d99a03cc1ecb7786b8ef58966c25ac4d"
   :fqcn "com.google.genai.types.ImageResizeMode"
   :gcp.dev/certification
     {:base-seed 1797600301746
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600301746 :standard 1797600301747 :stress 1797600301748}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:25:02.699635336Z"}}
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