;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Modality
  {:doc "Server content modalities."
   :file-git-sha "db8f5b5002559246cbf87223dbc327aa1bee341c"
   :fqcn "com.google.genai.types.Modality"
   :gcp.dev/certification
     {:base-seed 1798637239158
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637239158 :standard 1798637239159 :stress 1798637239160}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.160352411Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/Modality res :to-edn)
      res)))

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