;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageAnnotation
  {:doc "ImageAnnotation\n\n<p>Metadata and annotations for an image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageAnnotation"
   :gcp.dev/certification
     {:base-seed 1798637219093
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219093 :standard 1798637219094 :stress 1798637219095}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.099025171Z"}}
  (:refer-clojure :only [case declare defn get let when])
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
  (when arg
    (let [res (case (.type arg)
                "image_metadata" (ImageMetadata/to-edn arg)
                "url_citation" (ImageURLCitation/to-edn arg))]
      (global/strict! :gcp.genai.gaos.models.interactions/ImageAnnotation
                      res
                      :to-edn)
      res)))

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