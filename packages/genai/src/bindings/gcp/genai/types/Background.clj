;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Background
  {:doc "Background transparency mode for generated images."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.Background"
   :gcp.dev/certification
     {:base-seed 1797599833721
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599833721 :standard 1797599833722 :stress 1797599833723}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:14.640302158Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types Background Background$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for Background.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/Background.Known} "BACKGROUND_UNSPECIFIED" "AUTO"
   "TRANSPARENT" "OPAQUE"])

(defn ^Background from-edn
  [arg]
  (global/strict! :gcp.genai.types/Background arg :from-edn)
  (Background. arg))

(defn to-edn
  [^Background arg]
  {:post [(global/strict! :gcp.genai.types/Background % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Background transparency mode for generated images.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/Background} "BACKGROUND_UNSPECIFIED" "AUTO"
   "TRANSPARENT" "OPAQUE"])

(global/include-registry! "gcp.genai.types.Background"
                          {:gcp.genai.types/Background schema,
                           :gcp.genai.types/Background.Known Known-schema})