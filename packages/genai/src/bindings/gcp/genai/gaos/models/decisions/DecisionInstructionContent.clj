;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.DecisionInstructionContent
  {:file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.DecisionInstructionContent"
   :gcp.dev/certification
     {:base-seed 1798842858093
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842858093 :standard 1798842858094 :stress 1798842858095}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:18.113907370Z"}}
  (:refer-clojure :only [case declare defn get let when])
  (:require [gcp.genai.gaos.models.interactions.TextContent :as TextContent]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions DecisionInstructionContent]))

(declare from-edn to-edn)

(defn ^DecisionInstructionContent from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/DecisionInstructionContent
                  arg
                  :from-edn)
  (case (get arg :type) "text" (TextContent/from-edn arg)))

(defn to-edn
  [^DecisionInstructionContent arg]
  (when arg
    (let [res (case (.type arg) "text" (TextContent/to-edn arg))]
      (global/strict!
        :gcp.genai.gaos.models.decisions/DecisionInstructionContent
        res
        :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :gcp/category :union-abstract,
    :gcp/key :gcp.genai.gaos.models.decisions/DecisionInstructionContent}
   :gcp.genai.gaos.models.interactions/TextContent])

(global/include-registry!
  "gcp.genai.gaos.models.decisions.DecisionInstructionContent"
  {:gcp.genai.gaos.models.decisions/DecisionInstructionContent schema})