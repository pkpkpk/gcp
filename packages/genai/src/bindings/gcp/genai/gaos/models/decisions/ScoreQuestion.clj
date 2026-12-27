;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ScoreQuestion
  {:doc
     "ScoreQuestion\n\n<p>A quantitative rubric scoring question over discrete numeric levels."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.ScoreQuestion"
   :gcp.dev/certification
     {:base-seed 1798406118355
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406118355 :standard 1798406118356 :stress 1798406118357}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:15:20.723918779Z"}}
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
    (when (seq (get arg :criteria))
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