;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelRoutingPreference
  {:doc "The model routing preference."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ModelRoutingPreference"
   :gcp.dev/certification
     {:base-seed 1797599824398
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599824398 :standard 1797599824399 :stress 1797599824400}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:05.311404841Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ModelRoutingPreference
            ModelRoutingPreference$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ModelRoutingPreference.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ModelRoutingPreference.Known} "UNKNOWN"
   "PRIORITIZE_QUALITY" "BALANCED" "PRIORITIZE_COST"
   "MODEL_ROUTING_PREFERENCE_UNSPECIFIED"])

(defn ^ModelRoutingPreference from-edn
  [arg]
  (global/strict! :gcp.genai.types/ModelRoutingPreference arg :from-edn)
  (ModelRoutingPreference. arg))

(defn to-edn
  [^ModelRoutingPreference arg]
  {:post [(global/strict! :gcp.genai.types/ModelRoutingPreference % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The model routing preference.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ModelRoutingPreference} "UNKNOWN"
   "PRIORITIZE_QUALITY" "BALANCED" "PRIORITIZE_COST"
   "MODEL_ROUTING_PREFERENCE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ModelRoutingPreference"
                          {:gcp.genai.types/ModelRoutingPreference schema,
                           :gcp.genai.types/ModelRoutingPreference.Known
                             Known-schema})