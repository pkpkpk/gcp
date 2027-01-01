;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelRoutingPreference
  {:doc "The model routing preference."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ModelRoutingPreference"
   :gcp.dev/certification
     {:base-seed 1798637225433
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225433 :standard 1798637225434 :stress 1798637225435}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.435481079Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ModelRoutingPreference res :to-edn)
      res)))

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