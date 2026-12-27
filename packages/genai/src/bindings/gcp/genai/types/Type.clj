;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Type
  {:doc "Data type of the schema field."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Type"
   :gcp.dev/certification
     {:base-seed 1798405509066
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405509066 :standard 1798405509067 :stress 1798405509068}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:05:11.559583485Z"}}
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