;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Behavior
  {:doc
     "Specifies the function Behavior. If not specified, the system keeps the current function call\nbehavior. This field is currently only supported by the BidiGenerateContent method."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.Behavior"
   :gcp.dev/certification
     {:base-seed 1797534340805
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534340805 :standard 1797534340806 :stress 1797534340807}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:41.694792807Z"}}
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
  {:post [(global/strict! :gcp.genai.types/Behavior % :to-edn)]}
  (when arg (.toString arg)))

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