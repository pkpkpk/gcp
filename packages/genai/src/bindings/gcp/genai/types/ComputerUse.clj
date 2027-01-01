;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ComputerUse
  {:doc
     "A tool that enables the model to interact directly with a computer environment."
   :file-git-sha "c00afaf6b4b30e27ee82a8e04e548a0b8212d85c"
   :fqcn "com.google.genai.types.ComputerUse"
   :gcp.dev/certification
     {:base-seed 1798637222663
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637222663 :standard 1798637222664 :stress 1798637222665}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:02.670761139Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get let mapv seq some? when])
  (:require [gcp.genai.types.Environment :as Environment]
            [gcp.genai.types.SafetyPolicy :as SafetyPolicy]
            [gcp.global :as global])
  (:import [com.google.genai.types ComputerUse ComputerUse$Builder
            SafetyPolicy$Known]))

(declare from-edn to-edn)

(defn ^ComputerUse from-edn
  [arg]
  (global/strict! :gcp.genai.types/ComputerUse arg :from-edn)
  (let [builder (ComputerUse/builder)]
    (when (seq (get arg :disabledSafetyPolicies))
      (.disabledSafetyPolicies builder
                               (mapv SafetyPolicy/from-edn
                                 (get arg :disabledSafetyPolicies))))
    (when (seq (get arg :disabledSafetyPoliciesFromKnown))
      (.disabledSafetyPoliciesFromKnown
        builder
        (mapv SafetyPolicy$Known/valueOf
          (get arg :disabledSafetyPoliciesFromKnown))))
    (when (seq (get arg :disabledSafetyPoliciesFromString))
      (.disabledSafetyPoliciesFromString
        builder
        (seq (get arg :disabledSafetyPoliciesFromString))))
    (when (some? (get arg :enablePromptInjectionDetection))
      (.enablePromptInjectionDetection builder
                                       (get arg
                                            :enablePromptInjectionDetection)))
    (when (some? (get arg :environment))
      (.environment builder (Environment/from-edn (get arg :environment))))
    (when (seq (get arg :excludedPredefinedFunctions))
      (.excludedPredefinedFunctions builder
                                    (seq (get arg
                                              :excludedPredefinedFunctions))))
    (.build builder)))

(defn to-edn
  [^ComputerUse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.disabledSafetyPolicies arg))
                  (assoc :disabledSafetyPolicies
                    (when (.isPresent (.disabledSafetyPolicies arg))
                      (mapv SafetyPolicy/to-edn
                        (.get (.disabledSafetyPolicies arg)))))
                (.isPresent (.enablePromptInjectionDetection arg))
                  (assoc :enablePromptInjectionDetection
                    (when (.isPresent (.enablePromptInjectionDetection arg))
                      (.get (.enablePromptInjectionDetection arg))))
                (.isPresent (.environment arg))
                  (assoc :environment
                    (when (.isPresent (.environment arg))
                      (Environment/to-edn (.get (.environment arg)))))
                (.isPresent (.excludedPredefinedFunctions arg))
                  (assoc :excludedPredefinedFunctions
                    (when (.isPresent (.excludedPredefinedFunctions arg))
                      (seq (.get (.excludedPredefinedFunctions arg))))))]
      (global/strict! :gcp.genai.types/ComputerUse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A tool that enables the model to interact directly with a computer environment.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ComputerUse}
   [:disabledSafetyPolicies
    {:optional true,
     :getter-doc
       "Optional. A list of safety policies to disable for the computer use tool.",
     :setter-doc
       "Setter for disabledSafetyPolicies.\n\n<p>disabledSafetyPolicies: Optional. A list of safety policies to disable for the computer\nuse tool."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/SafetyPolicy]]
   [:enablePromptInjectionDetection
    {:optional true,
     :getter-doc
       "Optional. Whether to enable the prompt injection detection check on the computer use request.",
     :setter-doc
       "Setter for enablePromptInjectionDetection.\n\n<p>enablePromptInjectionDetection: Optional. Whether to enable the prompt injection detection\ncheck on the computer use request."}
    :boolean]
   [:environment
    {:optional true,
     :getter-doc
       "Required. The target environment where the computer use tool operates.",
     :setter-doc
       "Setter for environment.\n\n<p>environment: Required. The target environment where the computer use tool operates."}
    :gcp.genai.types/Environment]
   [:excludedPredefinedFunctions
    {:optional true,
     :getter-doc
       "Optional. A list of predefined functions to explicitly exclude from the model call. By default,\n[predefined\nfunctions](https://cloud.google.com/vertex-ai/generative-ai/docs/computer-use#supported-actions)\nare included. Excluding functions allows for a more restricted action space or custom\ndefinitions for predefined functions.",
     :setter-doc
       "Setter for excludedPredefinedFunctions.\n\n<p>excludedPredefinedFunctions: Optional. A list of predefined functions to explicitly\nexclude from the model call. By default, [predefined\nfunctions](https://cloud.google.com/vertex-ai/generative-ai/docs/computer-use#supported-actions)\nare included. Excluding functions allows for a more restricted action space or custom\ndefinitions for predefined functions."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.ComputerUse"
                          {:gcp.genai.types/ComputerUse schema})