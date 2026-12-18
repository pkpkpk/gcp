;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ThinkingLevel
  {:doc "The number of thoughts tokens that the model should generate."
   :file-git-sha "f5f483e4a2d110f9112b732195eb885c2605e809"
   :fqcn "com.google.genai.types.ThinkingLevel"
   :gcp.dev/certification
     {:base-seed 1797534451890
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534451890 :standard 1797534451891 :stress 1797534451892}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:32.709404926Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ThinkingLevel ThinkingLevel$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ThinkingLevel.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ThinkingLevel.Known} "THINKING_LEVEL_UNSPECIFIED"
   "MINIMAL" "LOW" "MEDIUM" "HIGH" "XHIGH"])

(defn ^ThinkingLevel from-edn
  [arg]
  (global/strict! :gcp.genai.types/ThinkingLevel arg :from-edn)
  (ThinkingLevel. arg))

(defn to-edn
  [^ThinkingLevel arg]
  {:post [(global/strict! :gcp.genai.types/ThinkingLevel % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The number of thoughts tokens that the model should generate.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ThinkingLevel} "THINKING_LEVEL_UNSPECIFIED"
   "MINIMAL" "LOW" "MEDIUM" "HIGH" "XHIGH"])

(global/include-registry! "gcp.genai.types.ThinkingLevel"
                          {:gcp.genai.types/ThinkingLevel schema,
                           :gcp.genai.types/ThinkingLevel.Known Known-schema})