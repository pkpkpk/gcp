;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TranslationConfig
  {:doc "Config for stream translation."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.TranslationConfig"
   :gcp.dev/certification
     {:base-seed 1798842840872
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842840872 :standard 1798842840873 :stress 1798842840874}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:00.877490857Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TranslationConfig
            TranslationConfig$Builder]))

(declare from-edn to-edn)

(defn ^TranslationConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/TranslationConfig arg :from-edn)
  (let [builder (TranslationConfig/builder)]
    (when (some? (get arg :echoTargetLanguage))
      (.echoTargetLanguage builder (get arg :echoTargetLanguage)))
    (when (some? (get arg :targetLanguageCode))
      (.targetLanguageCode builder (get arg :targetLanguageCode)))
    (.build builder)))

(defn to-edn
  [^TranslationConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.echoTargetLanguage arg))
                  (assoc :echoTargetLanguage
                    (when (.isPresent (.echoTargetLanguage arg))
                      (.get (.echoTargetLanguage arg))))
                (.isPresent (.targetLanguageCode arg))
                  (assoc :targetLanguageCode
                    (when (.isPresent (.targetLanguageCode arg))
                      (.get (.targetLanguageCode arg)))))]
      (global/strict! :gcp.genai.types/TranslationConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for stream translation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TranslationConfig}
   [:echoTargetLanguage
    {:optional true,
     :doc
       "Setter for echoTargetLanguage.\n\nechoTargetLanguage: Optional. If `true`, the model will generate audio when the target\nlanguage is spoken, essentially it will parrot the input. If `false`, we will not produce\naudio for the target language."}
    :boolean]
   [:targetLanguageCode
    {:optional true,
     :doc
       "Setter for targetLanguageCode.\n\ntargetLanguageCode: Required. The target language for translation. Supported values are\nBCP-47 language codes (e.g. \"en\", \"es\", \"fr\")."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.TranslationConfig"
                          {:gcp.genai.types/TranslationConfig schema})