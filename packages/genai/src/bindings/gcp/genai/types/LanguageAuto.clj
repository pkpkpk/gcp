;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LanguageAuto
  {:doc
     "Deprecated: Language auto-detection is now the default when language_codes is omitted."
   :file-git-sha "b0712f63d8d91427e5c92c50162265757bff4b33"
   :fqcn "com.google.genai.types.LanguageAuto"
   :gcp.dev/certification
     {:base-seed 1798405337135
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405337135 :standard 1798405337136 :stress 1798405337137}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:02:19.279363036Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LanguageAuto LanguageAuto$Builder]))

(declare from-edn to-edn)

(defn ^LanguageAuto from-edn
  [arg]
  (global/strict! :gcp.genai.types/LanguageAuto arg :from-edn)
  (let [builder (LanguageAuto/builder)] (.build builder)))

(defn to-edn
  [^LanguageAuto arg]
  {:post [(global/strict! :gcp.genai.types/LanguageAuto % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "Deprecated: Language auto-detection is now the default when language_codes is omitted.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LanguageAuto}])

(global/include-registry! "gcp.genai.types.LanguageAuto"
                          {:gcp.genai.types/LanguageAuto schema})