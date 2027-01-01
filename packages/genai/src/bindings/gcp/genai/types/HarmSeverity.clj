;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmSeverity
  {:doc
     "Output only. The severity of harm for this category. This enum is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.HarmSeverity"
   :gcp.dev/certification
     {:base-seed 1798637230680
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230680 :standard 1798637230681 :stress 1798637230682}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.682093975Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/HarmSeverity res :to-edn)
      res)))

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