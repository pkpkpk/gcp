;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelSelectionConfig
  {:doc "Config for model selection."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ModelSelectionConfig"
   :gcp.dev/certification
     {:base-seed 1798405702083
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405702083 :standard 1798405702084 :stress 1798405702085}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:08:24.269915867Z"}}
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