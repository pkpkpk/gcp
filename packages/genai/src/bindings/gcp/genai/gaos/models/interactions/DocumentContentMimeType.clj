;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentContentMimeType
  {:doc "DocumentContentMimeType\n\n<p>The mime type of the document."
   :file-git-sha "e8448b2de3b7f4929b2228b1d014d9385ded0c7a"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentContentMimeType"
   :gcp.dev/certification
     {:base-seed 1797598542278
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598542278 :standard 1797598542279 :stress 1797598542280}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:43.164337131Z"}}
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
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/DocumentContentMimeType
            %
            :to-edn)]}
  (when arg (.value arg)))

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