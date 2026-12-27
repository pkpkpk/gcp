;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FeatureSelectionPreference
  {:doc "Options for feature selection preference."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FeatureSelectionPreference"
   :gcp.dev/certification
     {:base-seed 1798405698833
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405698833 :standard 1798405698834 :stress 1798405698835}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:21.106387598Z"}}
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