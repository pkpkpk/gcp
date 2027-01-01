;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Outcome
  {:doc "Outcome of the code execution."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.Outcome"
   :gcp.dev/certification
     {:base-seed 1798637220664
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220664 :standard 1798637220665 :stress 1798637220666}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.666334153Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Outcome Outcome$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Outcome.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Outcome.Known} "OUTCOME_UNSPECIFIED" "OUTCOME_OK"
   "OUTCOME_FAILED" "OUTCOME_DEADLINE_EXCEEDED"])

(defn ^Outcome from-edn
  [arg]
  (global/strict! :gcp.genai.types/Outcome arg :from-edn)
  (Outcome. arg))

(defn to-edn
  [^Outcome arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/Outcome res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "Outcome of the code execution.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Outcome} "OUTCOME_UNSPECIFIED" "OUTCOME_OK"
   "OUTCOME_FAILED" "OUTCOME_DEADLINE_EXCEEDED"])

(global/include-registry! "gcp.genai.types.Outcome"
                          {:gcp.genai.types/Outcome schema,
                           :gcp.genai.types/Outcome.Known Known-schema})