;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmCategory
  {:doc "The harm category to be blocked."
   :file-git-sha "5716305543f07985b191b54882156a8385f35ea0"
   :fqcn "com.google.genai.types.HarmCategory"
   :gcp.dev/certification
     {:base-seed 1797534436453
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534436453 :standard 1797534436454 :stress 1797534436455}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:17.386602929Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types HarmCategory HarmCategory$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for HarmCategory.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/HarmCategory.Known} "HARM_CATEGORY_UNSPECIFIED"
   "HARM_CATEGORY_HARASSMENT" "HARM_CATEGORY_HATE_SPEECH"
   "HARM_CATEGORY_SEXUALLY_EXPLICIT" "HARM_CATEGORY_DANGEROUS_CONTENT"
   "HARM_CATEGORY_CIVIC_INTEGRITY" "HARM_CATEGORY_JAILBREAK"
   "HARM_CATEGORY_IMAGE_HATE" "HARM_CATEGORY_IMAGE_DANGEROUS_CONTENT"
   "HARM_CATEGORY_IMAGE_HARASSMENT" "HARM_CATEGORY_IMAGE_SEXUALLY_EXPLICIT"])

(defn ^HarmCategory from-edn
  [arg]
  (global/strict! :gcp.genai.types/HarmCategory arg :from-edn)
  (HarmCategory. arg))

(defn to-edn
  [^HarmCategory arg]
  {:post [(global/strict! :gcp.genai.types/HarmCategory % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The harm category to be blocked.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/HarmCategory} "HARM_CATEGORY_UNSPECIFIED"
   "HARM_CATEGORY_HARASSMENT" "HARM_CATEGORY_HATE_SPEECH"
   "HARM_CATEGORY_SEXUALLY_EXPLICIT" "HARM_CATEGORY_DANGEROUS_CONTENT"
   "HARM_CATEGORY_CIVIC_INTEGRITY" "HARM_CATEGORY_JAILBREAK"
   "HARM_CATEGORY_IMAGE_HATE" "HARM_CATEGORY_IMAGE_DANGEROUS_CONTENT"
   "HARM_CATEGORY_IMAGE_HARASSMENT" "HARM_CATEGORY_IMAGE_SEXUALLY_EXPLICIT"])

(global/include-registry! "gcp.genai.types.HarmCategory"
                          {:gcp.genai.types/HarmCategory schema,
                           :gcp.genai.types/HarmCategory.Known Known-schema})