;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TextNormalization
  {:doc "Controls text normalization before speech synthesis."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.TextNormalization"
   :gcp.dev/certification
     {:base-seed 1797534448878
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534448878 :standard 1797534448879 :stress 1797534448880}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:29.702328845Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TextNormalization TextNormalization$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for TextNormalization.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/TextNormalization.Known}
   "TEXT_NORMALIZATION_UNSPECIFIED" "AUTO" "ENABLED" "DISABLED"])

(defn ^TextNormalization from-edn
  [arg]
  (global/strict! :gcp.genai.types/TextNormalization arg :from-edn)
  (TextNormalization. arg))

(defn to-edn
  [^TextNormalization arg]
  {:post [(global/strict! :gcp.genai.types/TextNormalization % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Controls text normalization before speech synthesis.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/TextNormalization}
   "TEXT_NORMALIZATION_UNSPECIFIED" "AUTO" "ENABLED" "DISABLED"])

(global/include-registry! "gcp.genai.types.TextNormalization"
                          {:gcp.genai.types/TextNormalization schema,
                           :gcp.genai.types/TextNormalization.Known
                             Known-schema})