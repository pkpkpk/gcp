;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Modality
  {:doc "Server content modalities."
   :file-git-sha "db8f5b5002559246cbf87223dbc327aa1bee341c"
   :fqcn "com.google.genai.types.Modality"
   :gcp.dev/certification
     {:base-seed 1798406239626
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406239626 :standard 1798406239627 :stress 1798406239628}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:22.088832685Z"}}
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