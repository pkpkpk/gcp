;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.NullValue
  {:doc "Optional. Represents a null value."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.NullValue"
   :gcp.dev/certification
     {:base-seed 1798405391730
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405391730 :standard 1798405391731 :stress 1798405391732}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:13.946202811Z"}}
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