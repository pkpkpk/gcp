;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LanguageAuto
  {:doc
     "Deprecated: Language auto-detection is now the default when language_codes is omitted."
   :file-git-sha "b0712f63d8d91427e5c92c50162265757bff4b33"
   :fqcn "com.google.genai.types.LanguageAuto"
   :gcp.dev/certification
     {:base-seed 1797598570620
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598570620 :standard 1797598570621 :stress 1797598570622}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:11.495048945Z"}}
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