;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TextNormalization
  {:doc "Controls text normalization before speech synthesis."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.TextNormalization"
   :gcp.dev/certification
     {:base-seed 1798405746006
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405746006 :standard 1798405746007 :stress 1798405746008}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:09:08.272856Z"}}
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