;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileSource
  {:doc "Source of the File."
   :file-git-sha "10bfaecf4b100f16f2e7252b568aef346d9329de"
   :fqcn "com.google.genai.types.FileSource"
   :gcp.dev/certification
     {:base-seed 1798405854305
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405854305 :standard 1798405854306 :stress 1798405854307}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:10:56.504223249Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileSource FileSource$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for FileSource.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/FileSource.Known} "SOURCE_UNSPECIFIED" "UPLOADED"
   "GENERATED" "REGISTERED" "FILE_SOURCE_UNSPECIFIED"])

(defn ^FileSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileSource arg :from-edn)
  (FileSource. arg))

(defn to-edn
  [^FileSource arg]
  {:post [(global/strict! :gcp.genai.types/FileSource % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Source of the File.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/FileSource} "SOURCE_UNSPECIFIED" "UPLOADED"
   "GENERATED" "REGISTERED" "FILE_SOURCE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.FileSource"
                          {:gcp.genai.types/FileSource schema,
                           :gcp.genai.types/FileSource.Known Known-schema})