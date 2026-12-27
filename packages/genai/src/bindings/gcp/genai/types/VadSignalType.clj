;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VadSignalType
  {:doc "The type of the VAD signal."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VadSignalType"
   :gcp.dev/certification
     {:base-seed 1798406053069
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406053069 :standard 1798406053070 :stress 1798406053071}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:15.363473590Z"}}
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