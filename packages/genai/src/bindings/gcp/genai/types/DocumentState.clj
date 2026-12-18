;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DocumentState
  {:doc
     "Output only. Current state of the `Document`. This enum is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.DocumentState"
   :gcp.dev/certification
     {:base-seed 1797600054309
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600054309 :standard 1797600054310 :stress 1797600054311}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:20:55.283109892Z"}}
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