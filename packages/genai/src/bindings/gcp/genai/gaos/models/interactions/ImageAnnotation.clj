;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageAnnotation
  {:doc "ImageAnnotation\n\n<p>Metadata and annotations for an image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageAnnotation"
   :gcp.dev/certification
     {:base-seed 1798405210519
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405210519 :standard 1798405210520 :stress 1798405210521}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:00:12.781124223Z"}}
  (:require [gcp.genai.gaos.models.interactions.ImageMetadata :as ImageMetadata]
            [gcp.genai.gaos.models.interactions.ImageURLCitation :as
             ImageURLCitation]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ImageAnnotation]))

(declare from-edn to-edn)

(defn ^ImageAnnotation from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ImageAnnotation
                  arg
                  :from-edn)
  (case (get arg :type)
    "image_metadata" (ImageMetadata/from-edn arg)
    "url_citation" (ImageURLCitation/from-edn arg)))

(defn to-edn
  [^ImageAnnotation arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ImageAnnotation
                          %
                          :to-edn)]}
  (when arg
    (case (.type arg)
      "image_metadata" (ImageMetadata/to-edn arg)
      "url_citation" (ImageURLCitation/to-edn arg))))

(def schema
  [:or
   {:closed true,
    :doc "ImageAnnotation\n\n<p>Metadata and annotations for an image.",
    :gcp/category :union-abstract,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageAnnotation}
   :gcp.genai.gaos.models.interactions/ImageMetadata
   :gcp.genai.gaos.models.interactions/ImageURLCitation])

(global/include-registry! "gcp.genai.gaos.models.interactions.ImageAnnotation"
                          {:gcp.genai.gaos.models.interactions/ImageAnnotation
                             schema})