;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ResponseModality
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.ResponseModality"
   :gcp.dev/certification
     {:base-seed 1797598467012
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598467012 :standard 1797598467013 :stress 1797598467014}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:27.846679339Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ResponseModality
            ResponseModality$ResponseModalityEnum]))

(declare from-edn
         to-edn
         ResponseModalityEnum-from-edn
         ResponseModalityEnum-to-edn)

(def ResponseModalityEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/ResponseModality.ResponseModalityEnum}
   "TEXT" "IMAGE" "AUDIO" "VIDEO" "DOCUMENT"])

(defn ^ResponseModality from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ResponseModality
                  arg
                  :from-edn)
  (ResponseModality/of arg))

(defn to-edn
  [^ResponseModality arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ResponseModality
                          %
                          :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/ResponseModality} "text"
   "image" "audio" "video" "document"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ResponseModality"
  {:gcp.genai.gaos.models.interactions/ResponseModality schema,
   :gcp.genai.gaos.models.interactions/ResponseModality.ResponseModalityEnum
     ResponseModalityEnum-schema})