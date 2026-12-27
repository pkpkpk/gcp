;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageContentMimeType
  {:doc "ImageContentMimeType\n\n<p>The mime type of the image."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.ImageContentMimeType"
   :gcp.dev/certification
     {:base-seed 1798405197606
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405197606 :standard 1798405197607 :stress 1798405197608}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:59:59.812465202Z"}}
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