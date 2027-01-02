;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SafetyFilterLevel
  {:doc "Enum that controls the safety filter level for objectionable content."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.SafetyFilterLevel"
   :gcp.dev/certification
     {:base-seed 1798842843857
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842843857 :standard 1798842843858 :stress 1798842843859}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:03.859872221Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SafetyFilterLevel SafetyFilterLevel$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for SafetyFilterLevel.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/SafetyFilterLevel.Known} "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE"
   "SAFETY_FILTER_LEVEL_UNSPECIFIED"])

(defn ^SafetyFilterLevel from-edn
  [arg]
  (global/strict! :gcp.genai.types/SafetyFilterLevel arg :from-edn)
  (SafetyFilterLevel. arg))

(defn to-edn
  [^SafetyFilterLevel arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/SafetyFilterLevel res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Enum that controls the safety filter level for objectionable content.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/SafetyFilterLevel} "BLOCK_LOW_AND_ABOVE"
   "BLOCK_MEDIUM_AND_ABOVE" "BLOCK_ONLY_HIGH" "BLOCK_NONE"
   "SAFETY_FILTER_LEVEL_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.SafetyFilterLevel"
                          {:gcp.genai.types/SafetyFilterLevel schema,
                           :gcp.genai.types/SafetyFilterLevel.Known
                             Known-schema})