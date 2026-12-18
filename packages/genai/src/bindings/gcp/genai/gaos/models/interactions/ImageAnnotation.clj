;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageAnnotation
  {:doc "ImageAnnotation\n\n<p>Metadata and annotations for an image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageAnnotation"
   :gcp.dev/certification
     {:base-seed 1797598444457
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598444457 :standard 1797598444458 :stress 1797598444459}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:05.276130816Z"}}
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