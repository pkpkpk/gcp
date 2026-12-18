;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.Answer
  {:doc
     "Answer\n\n<p>Decision answer for a single `CreateDecisionRequest.Question`."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.Answer"
   :gcp.dev/certification
     {:base-seed 1797598580667
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598580667 :standard 1797598580668 :stress 1797598580669}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:21.554296922Z"}}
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
  {:post [(global/strict! :gcp.genai.gaos.models.decisions/Answer % :to-edn)]}
  (when arg
    (case (.type arg)
      "choice" (ChoiceAnswer/to-edn arg)
      "score" (ScoreAnswer/to-edn arg)
      "noul" (NoulAnswer/to-edn arg))))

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