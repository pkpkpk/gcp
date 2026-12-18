;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileSource
  {:doc "Source of the File."
   :file-git-sha "10bfaecf4b100f16f2e7252b568aef346d9329de"
   :fqcn "com.google.genai.types.FileSource"
   :gcp.dev/certification
     {:base-seed 1797534500750
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534500750 :standard 1797534500751 :stress 1797534500752}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:21.667688841Z"}}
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