;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.HarmCategory
  {:doc "The harm category to be blocked."
   :file-git-sha "5716305543f07985b191b54882156a8385f35ea0"
   :fqcn "com.google.genai.types.HarmCategory"
   :gcp.dev/certification
     {:base-seed 1798637225869
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225869 :standard 1798637225870 :stress 1798637225871}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.871584931Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/HarmCategory res :to-edn)
      res)))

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