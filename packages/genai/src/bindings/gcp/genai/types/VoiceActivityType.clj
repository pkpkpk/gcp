;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceActivityType
  {:doc "The type of the voice activity signal."
   :file-git-sha "5ffcf2b20c95bf7cd84070700383b105e849d7a3"
   :fqcn "com.google.genai.types.VoiceActivityType"
   :gcp.dev/certification
     {:base-seed 1797600069524
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600069524 :standard 1797600069525 :stress 1797600069526}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:10.467969763Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VoiceActivityType VoiceActivityType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VoiceActivityType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VoiceActivityType.Known} "TYPE_UNSPECIFIED"
   "ACTIVITY_START" "ACTIVITY_END" "VOICE_ACTIVITY_TYPE_UNSPECIFIED"])

(defn ^VoiceActivityType from-edn
  [arg]
  (global/strict! :gcp.genai.types/VoiceActivityType arg :from-edn)
  (VoiceActivityType. arg))

(defn to-edn
  [^VoiceActivityType arg]
  {:post [(global/strict! :gcp.genai.types/VoiceActivityType % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The type of the voice activity signal.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VoiceActivityType} "TYPE_UNSPECIFIED"
   "ACTIVITY_START" "ACTIVITY_END" "VOICE_ACTIVITY_TYPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VoiceActivityType"
                          {:gcp.genai.types/VoiceActivityType schema,
                           :gcp.genai.types/VoiceActivityType.Known
                             Known-schema})