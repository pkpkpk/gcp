;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageContentMimeType
  {:doc "ImageContentMimeType\n\n<p>The mime type of the image."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.ImageContentMimeType"
   :gcp.dev/certification
     {:base-seed 1797598436652
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598436652 :standard 1797598436653 :stress 1797598436654}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:53:57.582468653Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ImageContentMimeType
            ImageContentMimeType$ImageContentMimeTypeEnum]))

(declare from-edn
         to-edn
         ImageContentMimeTypeEnum-from-edn
         ImageContentMimeTypeEnum-to-edn)

(def ImageContentMimeTypeEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/ImageContentMimeType.ImageContentMimeTypeEnum}
   "IMAGE_PNG" "IMAGE_JPEG" "IMAGE_WEBP" "IMAGE_HEIC" "IMAGE_HEIF" "IMAGE_GIF"
   "IMAGE_BMP" "IMAGE_TIFF"])

(defn ^ImageContentMimeType from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ImageContentMimeType
                  arg
                  :from-edn)
  (ImageContentMimeType/of arg))

(defn to-edn
  [^ImageContentMimeType arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/ImageContentMimeType
            %
            :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc "ImageContentMimeType\n\n<p>The mime type of the image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageContentMimeType}
   "image/png" "image/jpeg" "image/webp" "image/heic" "image/heif" "image/gif"
   "image/bmp" "image/tiff"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ImageContentMimeType"
  {:gcp.genai.gaos.models.interactions/ImageContentMimeType schema,
   :gcp.genai.gaos.models.interactions/ImageContentMimeType.ImageContentMimeTypeEnum
     ImageContentMimeTypeEnum-schema})