;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Type
  {:doc "Data type of the schema field."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.Type"
   :gcp.dev/certification
     {:base-seed 1798842841366
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842841366 :standard 1798842841367 :stress 1798842841368}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:01.369088079Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/Type res :to-edn)
      res)))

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