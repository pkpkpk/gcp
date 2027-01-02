;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.NullValue
  {:doc "Optional. Represents a null value."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.NullValue"
   :gcp.dev/certification
     {:base-seed 1798842839061
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839061 :standard 1798842839062 :stress 1798842839063}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.063942281Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/NullValue res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Optional. Represents a null value.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/NullValue} "NULL_VALUE" "NULL_VALUE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.NullValue"
                          {:gcp.genai.types/NullValue schema,
                           :gcp.genai.types/NullValue.Known Known-schema})