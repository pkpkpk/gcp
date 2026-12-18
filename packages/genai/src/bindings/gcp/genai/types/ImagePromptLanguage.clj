;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImagePromptLanguage
  {:doc "Enum that specifies the language of the text in the prompt."
   :file-git-sha "d4641e422c4dff90fc6a62cdbbe3e0d634b64740"
   :fqcn "com.google.genai.types.ImagePromptLanguage"
   :gcp.dev/certification
     {:base-seed 1797600230557
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600230557 :standard 1797600230558 :stress 1797600230559}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:23:51.507745004Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImagePromptLanguage
            ImagePromptLanguage$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ImagePromptLanguage.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ImagePromptLanguage.Known} "AUTO" "EN" "JA" "KO"
   "HI" "ZH" "PT" "ES" "IMAGE_PROMPT_LANGUAGE_UNSPECIFIED"])

(defn ^ImagePromptLanguage from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImagePromptLanguage arg :from-edn)
  (ImagePromptLanguage. arg))

(defn to-edn
  [^ImagePromptLanguage arg]
  {:post [(global/strict! :gcp.genai.types/ImagePromptLanguage % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum that specifies the language of the text in the prompt.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ImagePromptLanguage} "AUTO" "EN" "JA" "KO" "HI"
   "ZH" "PT" "ES" "IMAGE_PROMPT_LANGUAGE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ImagePromptLanguage"
                          {:gcp.genai.types/ImagePromptLanguage schema,
                           :gcp.genai.types/ImagePromptLanguage.Known
                             Known-schema})