;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LanguageHints
  {:doc "Deprecated: Use AudioTranscriptionConfig.language_codes instead."
   :file-git-sha "b0712f63d8d91427e5c92c50162265757bff4b33"
   :fqcn "com.google.genai.types.LanguageHints"
   :gcp.dev/certification
     {:base-seed 1798405648976
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405648976 :standard 1798405648977 :stress 1798405648978}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:07:31.324390174Z"}}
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