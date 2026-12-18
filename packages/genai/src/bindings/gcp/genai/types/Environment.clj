;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Environment
  {:doc "The target environment where the computer use tool operates."
   :file-git-sha "c00afaf6b4b30e27ee82a8e04e548a0b8212d85c"
   :fqcn "com.google.genai.types.Environment"
   :gcp.dev/certification
     {:base-seed 1797534331919
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534331919 :standard 1797534331920 :stress 1797534331921}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:32.788827457Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Environment Environment$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Environment.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Environment.Known} "ENVIRONMENT_UNSPECIFIED"
   "ENVIRONMENT_BROWSER" "ENVIRONMENT_MOBILE" "ENVIRONMENT_DESKTOP"])

(defn ^Environment from-edn
  [arg]
  (global/strict! :gcp.genai.types/Environment arg :from-edn)
  (Environment. arg))

(defn to-edn
  [^Environment arg]
  {:post [(global/strict! :gcp.genai.types/Environment % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The target environment where the computer use tool operates.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Environment} "ENVIRONMENT_UNSPECIFIED"
   "ENVIRONMENT_BROWSER" "ENVIRONMENT_MOBILE" "ENVIRONMENT_DESKTOP"])

(global/include-registry! "gcp.genai.types.Environment"
                          {:gcp.genai.types/Environment schema,
                           :gcp.genai.types/Environment.Known Known-schema})