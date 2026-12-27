;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmSeverity
  {:doc
     "Output only. The severity of harm for this category. This enum is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmSeverity"
   :gcp.dev/certification
     {:base-seed 1798405976997
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405976997 :standard 1798405976998 :stress 1798405976999}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:59.224235122Z"}}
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