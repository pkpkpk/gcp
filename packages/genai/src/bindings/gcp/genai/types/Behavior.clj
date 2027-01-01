;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Behavior
  {:doc
     "Specifies the function Behavior. If not specified, the system keeps the current function call\nbehavior. This field is currently only supported by the BidiGenerateContent method."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.Behavior"
   :gcp.dev/certification
     {:base-seed 1798637222777
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637222777 :standard 1798637222778 :stress 1798637222779}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:02.779152450Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Behavior Behavior$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Behavior.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Behavior.Known} "UNSPECIFIED" "BLOCKING"
   "NON_BLOCKING" "BEHAVIOR_UNSPECIFIED"])

(defn ^Behavior from-edn
  [arg]
  (global/strict! :gcp.genai.types/Behavior arg :from-edn)
  (Behavior. arg))

(defn to-edn
  [^Behavior arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/Behavior res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Specifies the function Behavior. If not specified, the system keeps the current function call\nbehavior. This field is currently only supported by the BidiGenerateContent method.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Behavior} "UNSPECIFIED" "BLOCKING" "NON_BLOCKING"
   "BEHAVIOR_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.Behavior"
                          {:gcp.genai.types/Behavior schema,
                           :gcp.genai.types/Behavior.Known Known-schema})