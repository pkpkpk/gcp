;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ThinkingLevel
  {:doc "The number of thoughts tokens that the model should generate."
   :file-git-sha "f5f483e4a2d110f9112b732195eb885c2605e809"
   :fqcn "com.google.genai.types.ThinkingLevel"
   :gcp.dev/certification
     {:base-seed 1798405752645
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405752645 :standard 1798405752646 :stress 1798405752647}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:09:14.784711913Z"}}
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