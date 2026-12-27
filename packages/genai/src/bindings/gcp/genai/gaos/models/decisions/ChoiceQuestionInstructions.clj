;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ChoiceQuestionInstructions
  {:doc
     "ChoiceQuestionInstructions\n\n<p>Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.ChoiceQuestionInstructions"
   :gcp.dev/certification
     {:base-seed 1798406096941
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406096941 :standard 1798406096942 :stress 1798406096943}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:59.375915238Z"}}
  (:require [gcp.genai.gaos.models.decisions.DecisionInstructionContent :as
             DecisionInstructionContent]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions ChoiceQuestionInstructions]))

(declare from-edn to-edn)

(defn ^ChoiceQuestionInstructions from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/ChoiceQuestionInstructions
                  arg
                  :from-edn)
  (cond
    (gcp.global/valid?
      :gcp.genai.gaos.models.decisions/DecisionInstructionContent
      arg)
      (ChoiceQuestionInstructions/of (DecisionInstructionContent/from-edn arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid?
           :gcp.genai.gaos.models.decisions/DecisionInstructionContent
           (get arg :value)))
      (ChoiceQuestionInstructions/of (DecisionInstructionContent/from-edn
                                       (get arg :value)))
    (gcp.global/valid?
      [:sequential :gcp.genai.gaos.models.decisions/DecisionInstructionContent]
      arg)
      (ChoiceQuestionInstructions/of (mapv DecisionInstructionContent/from-edn
                                       arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid?
           [:sequential
            :gcp.genai.gaos.models.decisions/DecisionInstructionContent]
           (get arg :value)))
      (ChoiceQuestionInstructions/of (mapv DecisionInstructionContent/from-edn
                                       (get arg :value)))
    (string? arg) (ChoiceQuestionInstructions/of arg)
    (and (map? arg) (contains? arg :value) (string? (get arg :value)))
      (ChoiceQuestionInstructions/of (get arg :value))
    true (ex-info
           "failed to match edn for static-factory cond body"
           {:arg arg,
            :key :gcp.genai.gaos.models.decisions/ChoiceQuestionInstructions})))

(defn to-edn
  [^ChoiceQuestionInstructions arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.decisions/ChoiceQuestionInstructions
            %
            :to-edn)]}
  (when arg
    (cond (.isPresent (.decisionInstructionContent arg))
            {:value (when (.isPresent (.decisionInstructionContent arg))
                      (DecisionInstructionContent/to-edn
                        (.get (.decisionInstructionContent arg))))}
          (.isPresent (.arrayOfDecisionInstructionContent arg))
            {:value (when (.isPresent (.arrayOfDecisionInstructionContent arg))
                      (mapv DecisionInstructionContent/to-edn
                        (.get (.arrayOfDecisionInstructionContent arg))))}
          (.isPresent (.string arg)) {:value (when (.isPresent (.string arg))
                                               (.get (.string arg)))}
          :else
            (throw
              (clojure.core/ex-info
                "failed to match edn for static-factory cond body"
                {:key
                   :gcp.genai.gaos.models.decisions/ChoiceQuestionInstructions,
                 :arg arg})))))

(def schema
  [:or
   {:closed true,
    :doc
      "ChoiceQuestionInstructions\n\n<p>Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required.",
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.decisions/ChoiceQuestionInstructions}
   :gcp.genai.gaos.models.decisions/DecisionInstructionContent
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.decisions/DecisionInstructionContent]]
   [:sequential {:min 1, :gen/max 2}
    :gcp.genai.gaos.models.decisions/DecisionInstructionContent]
   [:map {:closed true}
    [:value
     [:sequential {:min 1, :gen/max 2}
      :gcp.genai.gaos.models.decisions/DecisionInstructionContent]]]
   [:string {:min 1, :gen/max 1}]
   [:map {:closed true} [:value [:string {:min 1, :gen/max 1}]]]])

(global/include-registry!
  "gcp.genai.gaos.models.decisions.ChoiceQuestionInstructions"
  {:gcp.genai.gaos.models.decisions/ChoiceQuestionInstructions schema})