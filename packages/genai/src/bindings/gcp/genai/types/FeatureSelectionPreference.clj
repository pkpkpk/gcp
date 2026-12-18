;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FeatureSelectionPreference
  {:doc "Options for feature selection preference."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FeatureSelectionPreference"
   :gcp.dev/certification
     {:base-seed 1797534427475
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534427475 :standard 1797534427476 :stress 1797534427477}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:08.384625073Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FeatureSelectionPreference
            FeatureSelectionPreference$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for FeatureSelectionPreference.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/FeatureSelectionPreference.Known}
   "FEATURE_SELECTION_PREFERENCE_UNSPECIFIED" "PRIORITIZE_QUALITY" "BALANCED"
   "PRIORITIZE_COST"])

(defn ^FeatureSelectionPreference from-edn
  [arg]
  (global/strict! :gcp.genai.types/FeatureSelectionPreference arg :from-edn)
  (FeatureSelectionPreference. arg))

(defn to-edn
  [^FeatureSelectionPreference arg]
  {:post
     [(global/strict! :gcp.genai.types/FeatureSelectionPreference % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Options for feature selection preference.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/FeatureSelectionPreference}
   "FEATURE_SELECTION_PREFERENCE_UNSPECIFIED" "PRIORITIZE_QUALITY" "BALANCED"
   "PRIORITIZE_COST"])

(global/include-registry! "gcp.genai.types.FeatureSelectionPreference"
                          {:gcp.genai.types/FeatureSelectionPreference schema,
                           :gcp.genai.types/FeatureSelectionPreference.Known
                             Known-schema})