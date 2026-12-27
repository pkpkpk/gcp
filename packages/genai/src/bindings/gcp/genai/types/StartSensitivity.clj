;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.StartSensitivity
  {:doc "Start of speech sensitivity."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.StartSensitivity"
   :gcp.dev/certification
     {:base-seed 1798406250806
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406250806 :standard 1798406250807 :stress 1798406250808}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:33.324461565Z"}}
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