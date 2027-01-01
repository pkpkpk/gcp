;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageReferenceType
  {:doc "ImageReferenceType\n\n<p>How the model uses this image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageReferenceType"
   :gcp.dev/certification
     {:base-seed 1798637219002
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219002 :standard 1798637219003 :stress 1798637219004}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.004412026Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ImageReferenceType
            ImageReferenceType$ImageReferenceTypeEnum]))

(declare from-edn
         to-edn
         ImageReferenceTypeEnum-from-edn
         ImageReferenceTypeEnum-to-edn)

(def ImageReferenceTypeEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/ImageReferenceType.ImageReferenceTypeEnum}
   "BASE_IMAGE" "MASK"])

(defn ^ImageReferenceType from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ImageReferenceType
                  arg
                  :from-edn)
  (ImageReferenceType/of arg))

(defn to-edn
  [^ImageReferenceType arg]
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/ImageReferenceType
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "ImageReferenceType\n\n<p>How the model uses this image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageReferenceType}
   "base_image" "mask"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ImageReferenceType"
  {:gcp.genai.gaos.models.interactions/ImageReferenceType schema,
   :gcp.genai.gaos.models.interactions/ImageReferenceType.ImageReferenceTypeEnum
     ImageReferenceTypeEnum-schema})