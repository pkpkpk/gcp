;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ThinkingLevel
  {:doc "The number of thoughts tokens that the model should generate."
   :file-git-sha "f5f483e4a2d110f9112b732195eb885c2605e809"
   :fqcn "com.google.genai.types.ThinkingLevel"
   :gcp.dev/certification
     {:base-seed 1798842845872
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842845872 :standard 1798842845873 :stress 1798842845874}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:05.875609312Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ThinkingLevel ThinkingLevel$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ThinkingLevel.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ThinkingLevel.Known} "THINKING_LEVEL_UNSPECIFIED"
   "MINIMAL" "LOW" "MEDIUM" "HIGH" "XHIGH"])

(defn ^ThinkingLevel from-edn
  [arg]
  (global/strict! :gcp.genai.types/ThinkingLevel arg :from-edn)
  (ThinkingLevel. arg))

(defn to-edn
  [^ThinkingLevel arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ThinkingLevel res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The number of thoughts tokens that the model should generate.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ThinkingLevel} "THINKING_LEVEL_UNSPECIFIED"
   "MINIMAL" "LOW" "MEDIUM" "HIGH" "XHIGH"])

(global/include-registry! "gcp.genai.types.ThinkingLevel"
                          {:gcp.genai.types/ThinkingLevel schema,
                           :gcp.genai.types/ThinkingLevel.Known Known-schema})