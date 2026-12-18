;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ChoiceQuestionInstructions
  {:doc
     "ChoiceQuestionInstructions\n\n<p>Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.ChoiceQuestionInstructions"
   :gcp.dev/certification
     {:base-seed 1797598507035
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598507035 :standard 1797598507036 :stress 1797598507037}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:07.988762263Z"}}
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