;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmSeverity
  {:doc
     "Output only. The severity of harm for this category. This enum is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmSeverity"
   :gcp.dev/certification
     {:base-seed 1797600008906
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600008906 :standard 1797600008907 :stress 1797600008908}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:20:09.859002755Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HarmSeverity HarmSeverity$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HarmSeverity.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HarmSeverity.Known} "HARM_SEVERITY_UNSPECIFIED"
   "HARM_SEVERITY_NEGLIGIBLE" "HARM_SEVERITY_LOW" "HARM_SEVERITY_MEDIUM"
   "HARM_SEVERITY_HIGH"])

(defn ^HarmSeverity from-edn
  [arg]
  (global/strict! :gcp.genai.types/HarmSeverity arg :from-edn)
  (HarmSeverity. arg))

(defn to-edn
  [^HarmSeverity arg]
  {:post [(global/strict! :gcp.genai.types/HarmSeverity % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Output only. The severity of harm for this category. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HarmSeverity} "HARM_SEVERITY_UNSPECIFIED"
   "HARM_SEVERITY_NEGLIGIBLE" "HARM_SEVERITY_LOW" "HARM_SEVERITY_MEDIUM"
   "HARM_SEVERITY_HIGH"])

(global/include-registry! "gcp.genai.types.HarmSeverity"
                          {:gcp.genai.types/HarmSeverity schema,
                           :gcp.genai.types/HarmSeverity.Known Known-schema})