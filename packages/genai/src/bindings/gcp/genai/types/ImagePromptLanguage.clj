;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImagePromptLanguage
  {:doc "Enum that specifies the language of the text in the prompt."
   :file-git-sha "d4641e422c4dff90fc6a62cdbbe3e0d634b64740"
   :fqcn "com.google.genai.types.ImagePromptLanguage"
   :gcp.dev/certification
     {:base-seed 1798406479973
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406479973 :standard 1798406479974 :stress 1798406479975}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:21:22.362973329Z"}}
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