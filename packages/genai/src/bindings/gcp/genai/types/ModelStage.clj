;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ModelStage
  {:doc
     "The stage of the underlying model. This enum is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ModelStage"
   :gcp.dev/certification
     {:base-seed 1798842851851
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842851851 :standard 1798842851852 :stress 1798842851853}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:11.854924116Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/ModelStage res :to-edn)
      res)))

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