;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelStage
  {:doc
     "The stage of the underlying model. This enum is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ModelStage"
   :gcp.dev/certification
     {:base-seed 1797534545041
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534545041 :standard 1797534545042 :stress 1797534545043}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:05.967814391Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ModelStage ModelStage$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ModelStage.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ModelStage.Known} "MODEL_STAGE_UNSPECIFIED"
   "UNSTABLE_EXPERIMENTAL" "EXPERIMENTAL" "PREVIEW" "STABLE" "LEGACY"
   "DEPRECATED" "RETIRED"])

(defn ^ModelStage from-edn
  [arg]
  (global/strict! :gcp.genai.types/ModelStage arg :from-edn)
  (ModelStage. arg))

(defn to-edn
  [^ModelStage arg]
  {:post [(global/strict! :gcp.genai.types/ModelStage % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "The stage of the underlying model. This enum is not supported in Gemini platform.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ModelStage} "MODEL_STAGE_UNSPECIFIED"
   "UNSTABLE_EXPERIMENTAL" "EXPERIMENTAL" "PREVIEW" "STABLE" "LEGACY"
   "DEPRECATED" "RETIRED"])

(global/include-registry! "gcp.genai.types.ModelStage"
                          {:gcp.genai.types/ModelStage schema,
                           :gcp.genai.types/ModelStage.Known Known-schema})