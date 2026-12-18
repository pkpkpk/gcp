;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.Question
  {:doc "Question\n\n<p>A single decision question."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.Question"
   :gcp.dev/certification
     {:base-seed 1797598526016
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598526016 :standard 1797598526017 :stress 1797598526018}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:27.027226916Z"}}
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