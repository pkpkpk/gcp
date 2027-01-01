;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageReferenceType
  {:doc "How the model uses this image."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageReferenceType"
   :gcp.dev/certification
     {:base-seed 1798637221598
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221598 :standard 1798637221599 :stress 1798637221600}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.600844313Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageReferenceType
            ImageReferenceType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ImageReferenceType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ImageReferenceType.Known}
   "REFERENCE_TYPE_UNSPECIFIED" "BASE_IMAGE" "MASK"
   "IMAGE_REFERENCE_TYPE_UNSPECIFIED"])

(defn ^ImageReferenceType from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageReferenceType arg :from-edn)
  (ImageReferenceType. arg))

(defn to-edn
  [^ImageReferenceType arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ImageReferenceType res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "How the model uses this image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ImageReferenceType} "REFERENCE_TYPE_UNSPECIFIED"
   "BASE_IMAGE" "MASK" "IMAGE_REFERENCE_TYPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ImageReferenceType"
                          {:gcp.genai.types/ImageReferenceType schema,
                           :gcp.genai.types/ImageReferenceType.Known
                             Known-schema})