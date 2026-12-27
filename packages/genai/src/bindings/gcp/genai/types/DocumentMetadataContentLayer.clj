;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DocumentMetadataContentLayer
  {:doc "DocumentMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.DocumentMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1798405375705
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405375705 :standard 1798405375706 :stress 1798405375707}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:02:57.919756922Z"}}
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