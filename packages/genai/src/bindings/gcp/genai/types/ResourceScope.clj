;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ResourceScope
  {:doc "Resource scope."
   :file-git-sha "5b3872897a68d00f536b94bb11bb580c45e8cd55"
   :fqcn "com.google.genai.types.ResourceScope"
   :gcp.dev/certification
     {:base-seed 1797534221705
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534221705 :standard 1797534221706 :stress 1797534221707}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:03:42.591272775Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ResourceScope ResourceScope$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ResourceScope.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ResourceScope.Known} "COLLECTION"
   "RESOURCE_SCOPE_UNSPECIFIED"])

(defn ^ResourceScope from-edn
  [arg]
  (global/strict! :gcp.genai.types/ResourceScope arg :from-edn)
  (ResourceScope. arg))

(defn to-edn
  [^ResourceScope arg]
  {:post [(global/strict! :gcp.genai.types/ResourceScope % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Resource scope.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ResourceScope} "COLLECTION"
   "RESOURCE_SCOPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ResourceScope"
                          {:gcp.genai.types/ResourceScope schema,
                           :gcp.genai.types/ResourceScope.Known Known-schema})