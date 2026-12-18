;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Modality
  {:doc "Server content modalities."
   :file-git-sha "db8f5b5002559246cbf87223dbc327aa1bee341c"
   :fqcn "com.google.genai.types.Modality"
   :gcp.dev/certification
     {:base-seed 1797534613374
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534613374 :standard 1797534613375 :stress 1797534613376}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:14.330240985Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Modality Modality$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Modality.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Modality.Known} "MODALITY_UNSPECIFIED" "TEXT"
   "IMAGE" "AUDIO" "VIDEO"])

(defn ^Modality from-edn
  [arg]
  (global/strict! :gcp.genai.types/Modality arg :from-edn)
  (Modality. arg))

(defn to-edn
  [^Modality arg]
  {:post [(global/strict! :gcp.genai.types/Modality % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Server content modalities.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Modality} "MODALITY_UNSPECIFIED" "TEXT" "IMAGE"
   "AUDIO" "VIDEO"])

(global/include-registry! "gcp.genai.types.Modality"
                          {:gcp.genai.types/Modality schema,
                           :gcp.genai.types/Modality.Known Known-schema})