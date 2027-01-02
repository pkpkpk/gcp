;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageContentMimeType
  {:doc "ImageContentMimeType\n\nThe mime type of the image."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.ImageContentMimeType"
   :gcp.dev/certification
     {:base-seed 1798842836294
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842836294 :standard 1798842836295 :stress 1798842836296}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:56.296748262Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/ImageContentMimeType
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "ImageContentMimeType\n\nThe mime type of the image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageContentMimeType}
   "image/png" "image/jpeg" "image/webp" "image/heic" "image/heif" "image/gif"
   "image/bmp" "image/tiff"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ImageContentMimeType"
  {:gcp.genai.gaos.models.interactions/ImageContentMimeType schema,
   :gcp.genai.gaos.models.interactions/ImageContentMimeType.ImageContentMimeTypeEnum
     ImageContentMimeTypeEnum-schema})