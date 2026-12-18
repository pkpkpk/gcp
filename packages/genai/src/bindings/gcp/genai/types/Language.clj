;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Language
  {:doc "Programming language of the `code`."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.Language"
   :gcp.dev/certification
     {:base-seed 1797599507248
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599507248 :standard 1797599507249 :stress 1797599507250}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:11:48.031075716Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Language Language$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Language.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Language.Known} "LANGUAGE_UNSPECIFIED" "PYTHON"])

(defn ^Language from-edn
  [arg]
  (global/strict! :gcp.genai.types/Language arg :from-edn)
  (Language. arg))

(defn to-edn
  [^Language arg]
  {:post [(global/strict! :gcp.genai.types/Language % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Programming language of the `code`.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Language} "LANGUAGE_UNSPECIFIED" "PYTHON"])

(global/include-registry! "gcp.genai.types.Language"
                          {:gcp.genai.types/Language schema,
                           :gcp.genai.types/Language.Known Known-schema})