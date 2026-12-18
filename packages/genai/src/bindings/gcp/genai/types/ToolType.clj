;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolType
  {:doc "The type of tool that was called."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ToolType"
   :gcp.dev/certification
     {:base-seed 1797599545389
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599545389 :standard 1797599545390 :stress 1797599545391}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:26.283267697Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ToolType ToolType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ToolType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ToolType.Known} "TOOL_TYPE_UNSPECIFIED"
   "GOOGLE_SEARCH_WEB" "GOOGLE_SEARCH_IMAGE" "URL_CONTEXT" "GOOGLE_MAPS"
   "FILE_SEARCH" "MEDIA_PROCESSING"])

(defn ^ToolType from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolType arg :from-edn)
  (ToolType. arg))

(defn to-edn
  [^ToolType arg]
  {:post [(global/strict! :gcp.genai.types/ToolType % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The type of tool that was called.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ToolType} "TOOL_TYPE_UNSPECIFIED"
   "GOOGLE_SEARCH_WEB" "GOOGLE_SEARCH_IMAGE" "URL_CONTEXT" "GOOGLE_MAPS"
   "FILE_SEARCH" "MEDIA_PROCESSING"])

(global/include-registry! "gcp.genai.types.ToolType"
                          {:gcp.genai.types/ToolType schema,
                           :gcp.genai.types/ToolType.Known Known-schema})