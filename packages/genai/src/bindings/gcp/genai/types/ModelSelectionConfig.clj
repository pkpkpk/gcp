;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelSelectionConfig
  {:doc "Config for model selection."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ModelSelectionConfig"
   :gcp.dev/certification
     {:base-seed 1797534428973
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534428973 :standard 1797534428974 :stress 1797534428975}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:09.856624362Z"}}
  (:require [gcp.genai.types.FeatureSelectionPreference :as
             FeatureSelectionPreference]
            [gcp.global :as global])
  (:import [com.google.genai.types ModelSelectionConfig
            ModelSelectionConfig$Builder]))

(declare from-edn to-edn)

(defn ^ModelSelectionConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ModelSelectionConfig arg :from-edn)
  (let [builder (ModelSelectionConfig/builder)]
    (when (some? (get arg :featureSelectionPreference))
      (.featureSelectionPreference builder
                                   (FeatureSelectionPreference/from-edn
                                     (get arg :featureSelectionPreference))))
    (.build builder)))

(defn to-edn
  [^ModelSelectionConfig arg]
  {:post [(global/strict! :gcp.genai.types/ModelSelectionConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.featureSelectionPreference arg))
        (assoc :featureSelectionPreference
          (when (.isPresent (.featureSelectionPreference arg))
            (FeatureSelectionPreference/to-edn
              (.get (.featureSelectionPreference arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for model selection.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ModelSelectionConfig}
   [:featureSelectionPreference
    {:optional true,
     :getter-doc "Options for feature selection preference.",
     :setter-doc
       "Setter for featureSelectionPreference.\n\n<p>featureSelectionPreference: Options for feature selection preference."}
    :gcp.genai.types/FeatureSelectionPreference]])

(global/include-registry! "gcp.genai.types.ModelSelectionConfig"
                          {:gcp.genai.types/ModelSelectionConfig schema})