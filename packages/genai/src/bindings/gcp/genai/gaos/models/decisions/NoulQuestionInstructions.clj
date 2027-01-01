;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulQuestionInstructions
  {:doc
     "NoulQuestionInstructions\n\n<p>Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.NoulQuestionInstructions"
   :gcp.dev/certification
     {:base-seed 1798637237628
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637237628 :standard 1798637237629 :stress 1798637237630}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:17.670947040Z"}}
  (:refer-clojure :only
                  [and cond contains? declare defn ex-info get let map? mapv
                   string? when])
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
  (when arg
    (let
      [res (cond
             (.isPresent (.decisionInstructionContent arg))
               {:value (when (.isPresent (.decisionInstructionContent arg))
                         (DecisionInstructionContent/to-edn
                           (.get (.decisionInstructionContent arg))))}
             (.isPresent (.arrayOfDecisionInstructionContent arg))
               {:value (when (.isPresent (.arrayOfDecisionInstructionContent
                                           arg))
                         (mapv DecisionInstructionContent/to-edn
                           (.get (.arrayOfDecisionInstructionContent arg))))}
             (.isPresent (.string arg)) {:value (when (.isPresent (.string arg))
                                                  (.get (.string arg)))}
             :else
               (throw
                 (clojure.core/ex-info
                   "failed to match edn for static-factory cond body"
                   {:key
                      :gcp.genai.gaos.models.decisions/NoulQuestionInstructions,
                    :arg arg})))]
      (global/strict! :gcp.genai.gaos.models.decisions/NoulQuestionInstructions
                      res
                      :to-edn)
      res)))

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