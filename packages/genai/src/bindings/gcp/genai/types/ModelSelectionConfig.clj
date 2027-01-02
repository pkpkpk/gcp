;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelSelectionConfig
  {:doc "Config for model selection."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ModelSelectionConfig"
   :gcp.dev/certification
     {:base-seed 1798842845142
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842845142 :standard 1798842845143 :stress 1798842845144}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:05.146809439Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.featureSelectionPreference arg))
                  (assoc :featureSelectionPreference
                    (when (.isPresent (.featureSelectionPreference arg))
                      (FeatureSelectionPreference/to-edn
                        (.get (.featureSelectionPreference arg))))))]
      (global/strict! :gcp.genai.types/ModelSelectionConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for model selection.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ModelSelectionConfig}
   [:featureSelectionPreference
    {:optional true,
     :doc
       "Setter for featureSelectionPreference.\n\nfeatureSelectionPreference: Options for feature selection preference."}
    :gcp.genai.types/FeatureSelectionPreference]])

(global/include-registry! "gcp.genai.types.ModelSelectionConfig"
                          {:gcp.genai.types/ModelSelectionConfig schema})