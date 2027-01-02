;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImagePromptLanguage
  {:doc "Enum that specifies the language of the text in the prompt."
   :file-git-sha "d4641e422c4dff90fc6a62cdbbe3e0d634b64740"
   :fqcn "com.google.genai.types.ImagePromptLanguage"
   :gcp.dev/certification
     {:base-seed 1798842865434
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842865434 :standard 1798842865435 :stress 1798842865436}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:25.437228232Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ImagePromptLanguage res :to-edn)
      res)))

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