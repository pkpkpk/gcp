;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Type
  {:doc "Data type of the schema field."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Type"
   :gcp.dev/certification
     {:base-seed 1797534342342
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534342342 :standard 1797534342343 :stress 1797534342344}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:43.216475098Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Type Type$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Type.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Type.Known} "TYPE_UNSPECIFIED" "STRING" "NUMBER"
   "INTEGER" "BOOLEAN" "ARRAY" "OBJECT" "NULL"])

(defn ^Type from-edn
  [arg]
  (global/strict! :gcp.genai.types/Type arg :from-edn)
  (Type. arg))

(defn to-edn
  [^Type arg]
  {:post [(global/strict! :gcp.genai.types/Type % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Data type of the schema field.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Type} "TYPE_UNSPECIFIED" "STRING" "NUMBER"
   "INTEGER" "BOOLEAN" "ARRAY" "OBJECT" "NULL"])

(global/include-registry! "gcp.genai.types.Type"
                          {:gcp.genai.types/Type schema,
                           :gcp.genai.types/Type.Known Known-schema})