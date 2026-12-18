;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.DecisionInstructionContent
  {:doc nil
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.DecisionInstructionContent"
   :gcp.dev/certification
     {:base-seed 1797598504364
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598504364 :standard 1797598504365 :stress 1797598504366}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:05.206691890Z"}}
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