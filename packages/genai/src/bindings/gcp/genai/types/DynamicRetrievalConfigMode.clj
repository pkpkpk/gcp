;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DynamicRetrievalConfigMode
  {:doc "The mode of the predictor to be used in dynamic retrieval."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.DynamicRetrievalConfigMode"
   :gcp.dev/certification
     {:base-seed 1797599766911
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599766911 :standard 1797599766912 :stress 1797599766913}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:07.796327533Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types DynamicRetrievalConfigMode
            DynamicRetrievalConfigMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for DynamicRetrievalConfigMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/DynamicRetrievalConfigMode.Known}
   "MODE_UNSPECIFIED" "MODE_DYNAMIC"
   "DYNAMIC_RETRIEVAL_CONFIG_MODE_UNSPECIFIED"])

(defn ^DynamicRetrievalConfigMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/DynamicRetrievalConfigMode arg :from-edn)
  (DynamicRetrievalConfigMode. arg))

(defn to-edn
  [^DynamicRetrievalConfigMode arg]
  {:post
     [(global/strict! :gcp.genai.types/DynamicRetrievalConfigMode % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The mode of the predictor to be used in dynamic retrieval.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/DynamicRetrievalConfigMode} "MODE_UNSPECIFIED"
   "MODE_DYNAMIC" "DYNAMIC_RETRIEVAL_CONFIG_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.DynamicRetrievalConfigMode"
                          {:gcp.genai.types/DynamicRetrievalConfigMode schema,
                           :gcp.genai.types/DynamicRetrievalConfigMode.Known
                             Known-schema})