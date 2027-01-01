;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TextNormalization
  {:doc "Controls text normalization before speech synthesis."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.TextNormalization"
   :gcp.dev/certification
     {:base-seed 1798637226213
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637226213 :standard 1798637226214 :stress 1798637226215}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:06.215573588Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/TextNormalization res :to-edn)
      res)))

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