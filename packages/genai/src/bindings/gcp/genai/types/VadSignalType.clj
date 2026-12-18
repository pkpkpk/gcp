;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VadSignalType
  {:doc "The type of the VAD signal."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VadSignalType"
   :gcp.dev/certification
     {:base-seed 1797534575754
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534575754 :standard 1797534575755 :stress 1797534575756}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:36.700967559Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VadSignalType VadSignalType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VadSignalType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VadSignalType.Known} "VAD_SIGNAL_TYPE_UNSPECIFIED"
   "VAD_SIGNAL_TYPE_SOS" "VAD_SIGNAL_TYPE_EOS"])

(defn ^VadSignalType from-edn
  [arg]
  (global/strict! :gcp.genai.types/VadSignalType arg :from-edn)
  (VadSignalType. arg))

(defn to-edn
  [^VadSignalType arg]
  {:post [(global/strict! :gcp.genai.types/VadSignalType % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The type of the VAD signal.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VadSignalType} "VAD_SIGNAL_TYPE_UNSPECIFIED"
   "VAD_SIGNAL_TYPE_SOS" "VAD_SIGNAL_TYPE_EOS"])

(global/include-registry! "gcp.genai.types.VadSignalType"
                          {:gcp.genai.types/VadSignalType schema,
                           :gcp.genai.types/VadSignalType.Known Known-schema})