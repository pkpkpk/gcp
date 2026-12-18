;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ScoreQuestion
  {:doc
     "ScoreQuestion\n\n<p>A quantitative rubric scoring question over discrete numeric levels."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.ScoreQuestion"
   :gcp.dev/certification
     {:base-seed 1797598523320
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598523320 :standard 1797598523321 :stress 1797598523322}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:24.244690796Z"}}
  (:require [gcp.genai.gaos.models.decisions.ScoreQuestionInstructions :as
             ScoreQuestionInstructions]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions ScoreQuestion
            ScoreQuestion$Builder]))

(declare from-edn to-edn)

(defn ^ScoreQuestion from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/ScoreQuestion arg :from-edn)
  (let [builder (ScoreQuestion/builder)]
    (when (some? (get arg :criteria))
      (.criteria builder (seq (get arg :criteria))))
    (when (some? (get arg :instructions))
      (.instructions builder
                     (ScoreQuestionInstructions/from-edn (get arg
                                                              :instructions))))
    (.build builder)))

(defn to-edn
  [^ScoreQuestion arg]
  {:post [(global/strict! :gcp.genai.gaos.models.decisions/ScoreQuestion
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:criteria (when (.isPresent (.criteria arg))
                         (seq (.get (.criteria arg)))),
             :instructions (when (.isPresent (.instructions arg))
                             (ScoreQuestionInstructions/to-edn
                               (.get (.instructions arg))))}
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "ScoreQuestion\n\n<p>A quantitative rubric scoring question over discrete numeric levels.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/ScoreQuestion}
   [:criteria
    {:getter-doc
       "Required. Discrete score levels in the rubric (between 2 and 255 non-empty levels),\nwhere 0-based index `i` corresponds to numeric level value `i` and rubric\ndescription `criteria[i]`.",
     :setter-doc
       "Required. Discrete score levels in the rubric (between 2 and 255 non-empty levels),\nwhere 0-based index `i` corresponds to numeric level value `i` and rubric\ndescription `criteria[i]`."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:instructions
    {:getter-doc
       "Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required.",
     :setter-doc
       "Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required."}
    :gcp.genai.gaos.models.decisions/ScoreQuestionInstructions]
   [:type {:read-only? true} [:= "score"]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.ScoreQuestion"
                          {:gcp.genai.gaos.models.decisions/ScoreQuestion
                             schema})