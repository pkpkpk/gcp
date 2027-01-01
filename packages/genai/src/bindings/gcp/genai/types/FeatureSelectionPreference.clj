;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FeatureSelectionPreference
  {:doc "Options for feature selection preference."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.FeatureSelectionPreference"
   :gcp.dev/certification
     {:base-seed 1798637225745
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225745 :standard 1798637225746 :stress 1798637225747}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.747941002Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/FeatureSelectionPreference res :to-edn)
      res)))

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