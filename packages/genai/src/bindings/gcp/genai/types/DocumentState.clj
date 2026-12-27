;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DocumentState
  {:doc
     "Output only. Current state of the `Document`. This enum is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.DocumentState"
   :gcp.dev/certification
     {:base-seed 1798406049701
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406049701 :standard 1798406049702 :stress 1798406049703}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:11.997592268Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types DocumentState DocumentState$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for DocumentState.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/DocumentState.Known} "STATE_UNSPECIFIED"
   "STATE_PENDING" "STATE_ACTIVE" "STATE_FAILED" "DOCUMENT_STATE_UNSPECIFIED"])

(defn ^DocumentState from-edn
  [arg]
  (global/strict! :gcp.genai.types/DocumentState arg :from-edn)
  (DocumentState. arg))

(defn to-edn
  [^DocumentState arg]
  {:post [(global/strict! :gcp.genai.types/DocumentState % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Output only. Current state of the `Document`. This enum is not supported in Gemini platform.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/DocumentState} "STATE_UNSPECIFIED" "STATE_PENDING"
   "STATE_ACTIVE" "STATE_FAILED" "DOCUMENT_STATE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.DocumentState"
                          {:gcp.genai.types/DocumentState schema,
                           :gcp.genai.types/DocumentState.Known Known-schema})