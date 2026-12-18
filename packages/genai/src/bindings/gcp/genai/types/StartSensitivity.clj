;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StartSensitivity
  {:doc "Start of speech sensitivity."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.StartSensitivity"
   :gcp.dev/certification
     {:base-seed 1797534618017
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534618017 :standard 1797534618018 :stress 1797534618019}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:19.004212258Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types StartSensitivity StartSensitivity$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for StartSensitivity.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/StartSensitivity.Known}
   "START_SENSITIVITY_UNSPECIFIED" "START_SENSITIVITY_HIGH"
   "START_SENSITIVITY_LOW"])

(defn ^StartSensitivity from-edn
  [arg]
  (global/strict! :gcp.genai.types/StartSensitivity arg :from-edn)
  (StartSensitivity. arg))

(defn to-edn
  [^StartSensitivity arg]
  {:post [(global/strict! :gcp.genai.types/StartSensitivity % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Start of speech sensitivity.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/StartSensitivity} "START_SENSITIVITY_UNSPECIFIED"
   "START_SENSITIVITY_HIGH" "START_SENSITIVITY_LOW"])

(global/include-registry! "gcp.genai.types.StartSensitivity"
                          {:gcp.genai.types/StartSensitivity schema,
                           :gcp.genai.types/StartSensitivity.Known
                             Known-schema})