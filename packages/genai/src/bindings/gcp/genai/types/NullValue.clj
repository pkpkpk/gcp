;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.NullValue
  {:doc "Optional. Represents a null value."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.NullValue"
   :gcp.dev/certification
     {:base-seed 1797534287215
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534287215 :standard 1797534287216 :stress 1797534287217}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:48.081722043Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types NullValue NullValue$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for NullValue.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/NullValue.Known} "NULL_VALUE"
   "NULL_VALUE_UNSPECIFIED"])

(defn ^NullValue from-edn
  [arg]
  (global/strict! :gcp.genai.types/NullValue arg :from-edn)
  (NullValue. arg))

(defn to-edn
  [^NullValue arg]
  {:post [(global/strict! :gcp.genai.types/NullValue % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Optional. Represents a null value.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/NullValue} "NULL_VALUE" "NULL_VALUE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.NullValue"
                          {:gcp.genai.types/NullValue schema,
                           :gcp.genai.types/NullValue.Known Known-schema})