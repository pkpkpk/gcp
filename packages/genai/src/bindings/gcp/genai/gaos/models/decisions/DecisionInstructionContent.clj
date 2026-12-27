;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.DecisionInstructionContent
  {:doc nil
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.DecisionInstructionContent"
   :gcp.dev/certification
     {:base-seed 1798406093267
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406093267 :standard 1798406093268 :stress 1798406093269}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:55.713545168Z"}}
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
  {:post [(global/strict!
            :gcp.genai.gaos.models.decisions/DecisionInstructionContent
            %
            :to-edn)]}
  (when arg (case (.type arg) "text" (TextContent/to-edn arg))))

(def schema
  [:or
   {:closed true,
    :doc nil,
    :gcp/category :union-abstract,
    :gcp/key :gcp.genai.gaos.models.decisions/DecisionInstructionContent}
   :gcp.genai.gaos.models.interactions/TextContent])

(global/include-registry!
  "gcp.genai.gaos.models.decisions.DecisionInstructionContent"
  {:gcp.genai.gaos.models.decisions/DecisionInstructionContent schema})