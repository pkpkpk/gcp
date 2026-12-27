;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolType
  {:doc "The type of tool that was called."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ToolType"
   :gcp.dev/certification
     {:base-seed 1798405449972
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405449972 :standard 1798405449973 :stress 1798405449974}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:04:12.440819766Z"}}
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