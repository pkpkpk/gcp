;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.AiGeneratedLikelihood
  {:doc "Categorical likelihood that the content was generated or modified by AI."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.AiGeneratedLikelihood"
   :gcp.dev/certification
     {:base-seed 1798888671599
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671599 :standard 1798888671600 :stress 1798888671601}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.602045968Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types AiGeneratedLikelihood
            AiGeneratedLikelihood$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for AiGeneratedLikelihood.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/AiGeneratedLikelihood.Known}
   "AI_GENERATED_LIKELIHOOD_UNSPECIFIED" "VERY_LOW" "LOW" "MEDIUM" "HIGH"
   "VERY_HIGH"])

(defn ^AiGeneratedLikelihood from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/AiGeneratedLikelihood arg :from-edn)
  (AiGeneratedLikelihood. arg))

(defn to-edn
  [^AiGeneratedLikelihood arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/AiGeneratedLikelihood
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Categorical likelihood that the content was generated or modified by AI.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/AiGeneratedLikelihood}
   "AI_GENERATED_LIKELIHOOD_UNSPECIFIED" "VERY_LOW" "LOW" "MEDIUM" "HIGH"
   "VERY_HIGH"])

(global/include-registry!
  "gcp.agentplatform.types.AiGeneratedLikelihood"
  {:gcp.agentplatform.types/AiGeneratedLikelihood schema,
   :gcp.agentplatform.types/AiGeneratedLikelihood.Known Known-schema})