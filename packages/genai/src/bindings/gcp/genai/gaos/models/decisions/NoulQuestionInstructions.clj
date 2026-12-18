;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulQuestionInstructions
  {:doc
     "NoulQuestionInstructions\n\n<p>Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.NoulQuestionInstructions"
   :gcp.dev/certification
     {:base-seed 1797598515165
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598515165 :standard 1797598515166 :stress 1797598515167}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:16.070445636Z"}}
  (:require [gcp.genai.gaos.models.decisions.DecisionInstructionContent :as
             DecisionInstructionContent]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions NoulQuestionInstructions]))

(declare from-edn to-edn)

(defn ^NoulQuestionInstructions from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/NoulQuestionInstructions
                  arg
                  :from-edn)
  (cond
    (gcp.global/valid?
      :gcp.genai.gaos.models.decisions/DecisionInstructionContent
      arg)
      (NoulQuestionInstructions/of (DecisionInstructionContent/from-edn arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid?
           :gcp.genai.gaos.models.decisions/DecisionInstructionContent
           (get arg :value)))
      (NoulQuestionInstructions/of (DecisionInstructionContent/from-edn
                                     (get arg :value)))
    (gcp.global/valid?
      [:sequential :gcp.genai.gaos.models.decisions/DecisionInstructionContent]
      arg)
      (NoulQuestionInstructions/of (mapv DecisionInstructionContent/from-edn
                                     arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid?
           [:sequential
            :gcp.genai.gaos.models.decisions/DecisionInstructionContent]
           (get arg :value)))
      (NoulQuestionInstructions/of (mapv DecisionInstructionContent/from-edn
                                     (get arg :value)))
    (string? arg) (NoulQuestionInstructions/of arg)
    (and (map? arg) (contains? arg :value) (string? (get arg :value)))
      (NoulQuestionInstructions/of (get arg :value))
    true (ex-info
           "failed to match edn for static-factory cond body"
           {:arg arg,
            :key :gcp.genai.gaos.models.decisions/NoulQuestionInstructions})))

(defn to-edn
  [^NoulQuestionInstructions arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.decisions/NoulQuestionInstructions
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
                {:key :gcp.genai.gaos.models.decisions/NoulQuestionInstructions,
                 :arg arg})))))

(def schema
  [:or
   {:closed true,
    :doc
      "NoulQuestionInstructions\n\n<p>Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required.",
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.decisions/NoulQuestionInstructions}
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
  "gcp.genai.gaos.models.decisions.NoulQuestionInstructions"
  {:gcp.genai.gaos.models.decisions/NoulQuestionInstructions schema})