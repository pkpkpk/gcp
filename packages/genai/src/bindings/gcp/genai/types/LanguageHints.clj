;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.LanguageHints
  {:doc "Deprecated: Use AudioTranscriptionConfig.language_codes instead."
   :file-git-sha "b0712f63d8d91427e5c92c50162265757bff4b33"
   :fqcn "com.google.genai.types.LanguageHints"
   :gcp.dev/certification
     {:base-seed 1798637225324
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225324 :standard 1798637225325 :stress 1798637225326}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.329095209Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.languageCodes arg))
                  (assoc :languageCodes
                    (when (.isPresent (.languageCodes arg))
                      (seq (.get (.languageCodes arg))))))]
      (global/strict! :gcp.genai.types/LanguageHints res :to-edn)
      res)))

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