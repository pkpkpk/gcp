;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ProminentPeople
  {:doc
     "Controls whether prominent people (celebrities) generation is allowed. If used with\npersonGeneration, personGeneration enum would take precedence. For instance, if ALLOW_NONE is\nset, all person generation would be blocked. If this field is unspecified, the default behavior\nis to allow prominent people. This enum is not supported in Gemini API."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.ProminentPeople"
   :gcp.dev/certification
     {:base-seed 1797534421466
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534421466 :standard 1797534421467 :stress 1797534421468}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:02.375893560Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ProminentPeople ProminentPeople$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ProminentPeople.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ProminentPeople.Known}
   "PROMINENT_PEOPLE_UNSPECIFIED" "ALLOW_PROMINENT_PEOPLE"
   "BLOCK_PROMINENT_PEOPLE"])

(defn ^ProminentPeople from-edn
  [arg]
  (global/strict! :gcp.genai.types/ProminentPeople arg :from-edn)
  (ProminentPeople. arg))

(defn to-edn
  [^ProminentPeople arg]
  {:post [(global/strict! :gcp.genai.types/ProminentPeople % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Controls whether prominent people (celebrities) generation is allowed. If used with\npersonGeneration, personGeneration enum would take precedence. For instance, if ALLOW_NONE is\nset, all person generation would be blocked. If this field is unspecified, the default behavior\nis to allow prominent people. This enum is not supported in Gemini API.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ProminentPeople} "PROMINENT_PEOPLE_UNSPECIFIED"
   "ALLOW_PROMINENT_PEOPLE" "BLOCK_PROMINENT_PEOPLE"])

(global/include-registry! "gcp.genai.types.ProminentPeople"
                          {:gcp.genai.types/ProminentPeople schema,
                           :gcp.genai.types/ProminentPeople.Known Known-schema})