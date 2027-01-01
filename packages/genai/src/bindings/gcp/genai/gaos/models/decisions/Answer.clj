;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.Answer
  {:doc
     "Answer\n\n<p>Decision answer for a single `CreateDecisionRequest.Question`."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.Answer"
   :gcp.dev/certification
     {:base-seed 1798637243295
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637243295 :standard 1798637243296 :stress 1798637243297}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:23.307518407Z"}}
  (:refer-clojure :only [case declare defn get let when])
  (:require [gcp.genai.gaos.models.decisions.ChoiceAnswer :as ChoiceAnswer]
            [gcp.genai.gaos.models.decisions.NoulAnswer :as NoulAnswer]
            [gcp.genai.gaos.models.decisions.ScoreAnswer :as ScoreAnswer]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions Answer]))

(declare from-edn to-edn)

(defn ^Answer from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/Answer arg :from-edn)
  (case (get arg :type)
    "choice" (ChoiceAnswer/from-edn arg)
    "score" (ScoreAnswer/from-edn arg)
    "noul" (NoulAnswer/from-edn arg)))

(defn to-edn
  [^Answer arg]
  (when arg
    (let [res (case (.type arg)
                "choice" (ChoiceAnswer/to-edn arg)
                "score" (ScoreAnswer/to-edn arg)
                "noul" (NoulAnswer/to-edn arg))]
      (global/strict! :gcp.genai.gaos.models.decisions/Answer res :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :doc
      "Answer\n\n<p>Decision answer for a single `CreateDecisionRequest.Question`.",
    :gcp/category :union-abstract,
    :gcp/key :gcp.genai.gaos.models.decisions/Answer}
   :gcp.genai.gaos.models.decisions/ChoiceAnswer
   :gcp.genai.gaos.models.decisions/ScoreAnswer
   :gcp.genai.gaos.models.decisions/NoulAnswer])

(global/include-registry! "gcp.genai.gaos.models.decisions.Answer"
                          {:gcp.genai.gaos.models.decisions/Answer schema})