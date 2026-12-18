;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TranslationConfig
  {:doc "Config for stream translation."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.TranslationConfig"
   :gcp.dev/certification
     {:base-seed 1797599723730
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599723730 :standard 1797599723731 :stress 1797599723732}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:15:24.509908344Z"}}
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
  {:post [(global/strict! :gcp.genai.types/TranslationConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.echoTargetLanguage arg))
        (assoc :echoTargetLanguage
          (when (.isPresent (.echoTargetLanguage arg))
            (.get (.echoTargetLanguage arg))))
      (.isPresent (.targetLanguageCode arg))
        (assoc :targetLanguageCode
          (when (.isPresent (.targetLanguageCode arg))
            (.get (.targetLanguageCode arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for stream translation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TranslationConfig}
   [:echoTargetLanguage
    {:optional true,
     :getter-doc
       "Optional. If `true`, the model will generate audio when the target language is spoken,\nessentially it will parrot the input. If `false`, we will not produce audio for the target\nlanguage.",
     :setter-doc
       "Setter for echoTargetLanguage.\n\n<p>echoTargetLanguage: Optional. If `true`, the model will generate audio when the target\nlanguage is spoken, essentially it will parrot the input. If `false`, we will not produce\naudio for the target language."}
    :boolean]
   [:targetLanguageCode
    {:optional true,
     :getter-doc
       "Required. The target language for translation. Supported values are BCP-47 language codes (e.g.\n\"en\", \"es\", \"fr\").",
     :setter-doc
       "Setter for targetLanguageCode.\n\n<p>targetLanguageCode: Required. The target language for translation. Supported values are\nBCP-47 language codes (e.g. \"en\", \"es\", \"fr\")."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.TranslationConfig"
                          {:gcp.genai.types/TranslationConfig schema})