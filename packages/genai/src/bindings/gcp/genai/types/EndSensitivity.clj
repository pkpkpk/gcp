;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EndSensitivity
  {:doc "End of speech sensitivity."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EndSensitivity"
   :gcp.dev/certification
     {:base-seed 1797600050463
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600050463 :standard 1797600050464 :stress 1797600050465}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:20:51.421796861Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types EndSensitivity EndSensitivity$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for EndSensitivity.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/EndSensitivity.Known}
   "END_SENSITIVITY_UNSPECIFIED" "END_SENSITIVITY_HIGH" "END_SENSITIVITY_LOW"])

(defn ^EndSensitivity from-edn
  [arg]
  (global/strict! :gcp.genai.types/EndSensitivity arg :from-edn)
  (EndSensitivity. arg))

(defn to-edn
  [^EndSensitivity arg]
  {:post [(global/strict! :gcp.genai.types/EndSensitivity % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "End of speech sensitivity.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/EndSensitivity} "END_SENSITIVITY_UNSPECIFIED"
   "END_SENSITIVITY_HIGH" "END_SENSITIVITY_LOW"])

(global/include-registry! "gcp.genai.types.EndSensitivity"
                          {:gcp.genai.types/EndSensitivity schema,
                           :gcp.genai.types/EndSensitivity.Known Known-schema})