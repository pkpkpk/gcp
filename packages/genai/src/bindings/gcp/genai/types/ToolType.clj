;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolType
  {:doc "The type of tool that was called."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ToolType"
   :gcp.dev/certification
     {:base-seed 1798842839974
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839974 :standard 1798842839975 :stress 1798842839976}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.977491268Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ToolType res :to-edn)
      res)))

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