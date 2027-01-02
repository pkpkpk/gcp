;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DocumentMetadataContentLayer
  {:doc "DocumentMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.DocumentMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1798842838865
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842838865 :standard 1798842838866 :stress 1798842838867}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:58.868030320Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/DocumentMetadataContentLayer res :to-edn)
      res)))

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