;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.Answer
  {:doc
     "Answer\n\n<p>Decision answer for a single `CreateDecisionRequest.Question`."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.Answer"
   :gcp.dev/certification
     {:base-seed 1798406490621
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406490621 :standard 1798406490622 :stress 1798406490623}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:21:33.597342145Z"}}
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