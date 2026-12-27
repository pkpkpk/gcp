;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmCategory
  {:doc "The harm category to be blocked."
   :file-git-sha "5716305543f07985b191b54882156a8385f35ea0"
   :fqcn "com.google.genai.types.HarmCategory"
   :gcp.dev/certification
     {:base-seed 1798405718792
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405718792 :standard 1798405718793 :stress 1798405718794}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:40.953710779Z"}}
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