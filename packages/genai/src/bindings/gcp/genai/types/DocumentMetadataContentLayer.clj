;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DocumentMetadataContentLayer
  {:doc "DocumentMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.DocumentMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1797534279819
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534279819 :standard 1797534279820 :stress 1797534279821}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:40.681143415Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types DocumentMetadataContentLayer
            DocumentMetadataContentLayer$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for DocumentMetadataContentLayer.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/DocumentMetadataContentLayer.Known}
   "CONTENT_LAYER_UNSPECIFIED" "PAGE_IMAGE" "PAGE_TEXT"
   "DOCUMENT_METADATA_CONTENT_LAYER_UNSPECIFIED"])

(defn ^DocumentMetadataContentLayer from-edn
  [arg]
  (global/strict! :gcp.genai.types/DocumentMetadataContentLayer arg :from-edn)
  (DocumentMetadataContentLayer. arg))

(defn to-edn
  [^DocumentMetadataContentLayer arg]
  {:post
     [(global/strict! :gcp.genai.types/DocumentMetadataContentLayer % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "DocumentMetadataContentLayer",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/DocumentMetadataContentLayer}
   "CONTENT_LAYER_UNSPECIFIED" "PAGE_IMAGE" "PAGE_TEXT"
   "DOCUMENT_METADATA_CONTENT_LAYER_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.DocumentMetadataContentLayer"
                          {:gcp.genai.types/DocumentMetadataContentLayer schema,
                           :gcp.genai.types/DocumentMetadataContentLayer.Known
                             Known-schema})