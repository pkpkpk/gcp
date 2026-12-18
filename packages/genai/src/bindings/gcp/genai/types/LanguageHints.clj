;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LanguageHints
  {:doc "Deprecated: Use AudioTranscriptionConfig.language_codes instead."
   :file-git-sha "b0712f63d8d91427e5c92c50162265757bff4b33"
   :fqcn "com.google.genai.types.LanguageHints"
   :gcp.dev/certification
     {:base-seed 1797534404867
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534404867 :standard 1797534404868 :stress 1797534404869}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:45.786833487Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types LanguageHints LanguageHints$Builder]))

(declare from-edn to-edn)

(defn ^LanguageHints from-edn
  [arg]
  (global/strict! :gcp.genai.types/LanguageHints arg :from-edn)
  (let [builder (LanguageHints/builder)]
    (when (seq (get arg :languageCodes))
      (.languageCodes builder (seq (get arg :languageCodes))))
    (.build builder)))

(defn to-edn
  [^LanguageHints arg]
  {:post [(global/strict! :gcp.genai.types/LanguageHints % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.languageCodes arg))
        (assoc :languageCodes
          (when (.isPresent (.languageCodes arg))
            (seq (.get (.languageCodes arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Deprecated: Use AudioTranscriptionConfig.language_codes instead.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/LanguageHints}
   [:languageCodes
    {:optional true,
     :getter-doc "Deprecated. BCP-47 language codes.",
     :setter-doc
       "Setter for languageCodes.\n\n<p>languageCodes: Deprecated. BCP-47 language codes."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.LanguageHints"
                          {:gcp.genai.types/LanguageHints schema})