;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.Question
  {:doc "Question\n\n<p>A single decision question."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.Question"
   :gcp.dev/certification
     {:base-seed 1798406121851
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406121851 :standard 1798406121852 :stress 1798406121853}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:15:24.762890608Z"}}
  (:require [gcp.genai.gaos.models.decisions.ChoiceQuestion :as ChoiceQuestion]
            [gcp.genai.gaos.models.decisions.NoulQuestion :as NoulQuestion]
            [gcp.genai.gaos.models.decisions.ScoreQuestion :as ScoreQuestion]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions Question]))

(declare from-edn to-edn)

(defn ^Question from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/Question arg :from-edn)
  (case (get arg :type)
    "score" (ScoreQuestion/from-edn arg)
    "choice" (ChoiceQuestion/from-edn arg)
    "noul" (NoulQuestion/from-edn arg)))

(defn to-edn
  [^Question arg]
  {:post [(global/strict! :gcp.genai.gaos.models.decisions/Question % :to-edn)]}
  (when arg
    (case (.type arg)
      "score" (ScoreQuestion/to-edn arg)
      "choice" (ChoiceQuestion/to-edn arg)
      "noul" (NoulQuestion/to-edn arg))))

(def schema
  [:or
   {:closed true,
    :doc "Question\n\n<p>A single decision question.",
    :gcp/category :union-abstract,
    :gcp/key :gcp.genai.gaos.models.decisions/Question}
   :gcp.genai.gaos.models.decisions/ScoreQuestion
   :gcp.genai.gaos.models.decisions/ChoiceQuestion
   :gcp.genai.gaos.models.decisions/NoulQuestion])

(global/include-registry! "gcp.genai.gaos.models.decisions.Question"
                          {:gcp.genai.gaos.models.decisions/Question schema})