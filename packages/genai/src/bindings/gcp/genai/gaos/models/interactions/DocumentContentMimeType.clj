;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentContentMimeType
  {:doc "DocumentContentMimeType\n\n<p>The mime type of the document."
   :file-git-sha "e8448b2de3b7f4929b2228b1d014d9385ded0c7a"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentContentMimeType"
   :gcp.dev/certification
     {:base-seed 1798637238730
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238730 :standard 1798637238731 :stress 1798637238732}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.732205814Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions DocumentContentMimeType
            DocumentContentMimeType$DocumentContentMimeTypeEnum]))

(declare from-edn
         to-edn
         DocumentContentMimeTypeEnum-from-edn
         DocumentContentMimeTypeEnum-to-edn)

(def DocumentContentMimeTypeEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/DocumentContentMimeType.DocumentContentMimeTypeEnum}
   "APPLICATION_PDF" "TEXT_CSV"
   "APPLICATION_VND_OPENXMLFORMATS_OFFICEDOCUMENT_PRESENTATIONML_PRESENTATION"
   "APPLICATION_VND_MS_POWERPOINT"
   "APPLICATION_VND_OASIS_OPENDOCUMENT_PRESENTATION"
   "APPLICATION_VND_OPENXMLFORMATS_OFFICEDOCUMENT_WORDPROCESSINGML_DOCUMENT"
   "APPLICATION_MSWORD"
   "APPLICATION_VND_OPENXMLFORMATS_OFFICEDOCUMENT_WORDPROCESSINGML_TEMPLATE"
   "APPLICATION_VND_OASIS_OPENDOCUMENT_TEXT"
   "APPLICATION_VND_OPENXMLFORMATS_OFFICEDOCUMENT_SPREADSHEETML_SHEET"
   "APPLICATION_VND_MS_EXCEL" "APPLICATION_VND_OASIS_OPENDOCUMENT_SPREADSHEET"])

(defn ^DocumentContentMimeType from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/DocumentContentMimeType
                  arg
                  :from-edn)
  (DocumentContentMimeType/of arg))

(defn to-edn
  [^DocumentContentMimeType arg]
  (when arg
    (let [res (.value arg)]
      (global/strict!
        :gcp.genai.gaos.models.interactions/DocumentContentMimeType
        res
        :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "DocumentContentMimeType\n\n<p>The mime type of the document.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/DocumentContentMimeType}
   "application/pdf" "text/csv"
   "application/vnd.openxmlformats-officedocument.presentationml.presentation"
   "application/vnd.ms-powerpoint"
   "application/vnd.oasis.opendocument.presentation"
   "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
   "application/msword"
   "application/vnd.openxmlformats-officedocument.wordprocessingml.template"
   "application/vnd.oasis.opendocument.text"
   "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
   "application/vnd.ms-excel" "application/vnd.oasis.opendocument.spreadsheet"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.DocumentContentMimeType"
  {:gcp.genai.gaos.models.interactions/DocumentContentMimeType schema,
   :gcp.genai.gaos.models.interactions/DocumentContentMimeType.DocumentContentMimeTypeEnum
     DocumentContentMimeTypeEnum-schema})