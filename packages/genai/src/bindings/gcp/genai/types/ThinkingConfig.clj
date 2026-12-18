;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ThinkingConfig
  {:doc "The thinking features configuration."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ThinkingConfig"
   :gcp.dev/certification
     {:base-seed 1797534453385
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534453385 :standard 1797534453386 :stress 1797534453387}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:34.436730629Z"}}
  (:require [gcp.genai.types.ThinkingLevel :as ThinkingLevel]
            [gcp.global :as global])
  (:import [com.google.genai.types ThinkingConfig ThinkingConfig$Builder]))

(declare from-edn to-edn)

(defn ^ThinkingConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ThinkingConfig arg :from-edn)
  (let [builder (ThinkingConfig/builder)]
    (when (some? (get arg :includeThoughts))
      (.includeThoughts builder (get arg :includeThoughts)))
    (when (some? (get arg :thinkingBudget))
      (.thinkingBudget builder (int (get arg :thinkingBudget))))
    (when (some? (get arg :thinkingLevel))
      (.thinkingLevel builder
                      (ThinkingLevel/from-edn (get arg :thinkingLevel))))
    (.build builder)))

(defn to-edn
  [^ThinkingConfig arg]
  {:post [(global/strict! :gcp.genai.types/ThinkingConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.includeThoughts arg)) (assoc :includeThoughts
                                            (when (.isPresent (.includeThoughts
                                                                arg))
                                              (.get (.includeThoughts arg))))
      (.isPresent (.thinkingBudget arg)) (assoc :thinkingBudget
                                           (when (.isPresent (.thinkingBudget
                                                               arg))
                                             (.get (.thinkingBudget arg))))
      (.isPresent (.thinkingLevel arg))
        (assoc :thinkingLevel
          (when (.isPresent (.thinkingLevel arg))
            (ThinkingLevel/to-edn (.get (.thinkingLevel arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "The thinking features configuration.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ThinkingConfig}
   [:includeThoughts
    {:optional true,
     :getter-doc
       "Optional. If true, the model will include its thoughts in the response. \"Thoughts\" are the\nintermediate steps the model takes to arrive at the final response. They can provide insights\ninto the model's reasoning process and help with debugging. If this is true, thoughts are\nreturned only when available.",
     :setter-doc
       "Setter for includeThoughts.\n\n<p>includeThoughts: Optional. If true, the model will include its thoughts in the response.\n\"Thoughts\" are the intermediate steps the model takes to arrive at the final response. They\ncan provide insights into the model's reasoning process and help with debugging. If this is\ntrue, thoughts are returned only when available."}
    :boolean]
   [:thinkingBudget
    {:optional true,
     :getter-doc
       "Indicates the thinking budget in tokens. 0 is DISABLED. -1 is AUTOMATIC. The default values and\nallowed ranges are model dependent.",
     :setter-doc
       "Setter for thinkingBudget.\n\n<p>thinkingBudget: Indicates the thinking budget in tokens. 0 is DISABLED. -1 is AUTOMATIC.\nThe default values and allowed ranges are model dependent."}
    :i32]
   [:thinkingLevel
    {:optional true,
     :getter-doc
       "Optional. The number of thoughts tokens that the model should generate.",
     :setter-doc
       "Setter for thinkingLevel.\n\n<p>thinkingLevel: Optional. The number of thoughts tokens that the model should generate."}
    :gcp.genai.types/ThinkingLevel]])

(global/include-registry! "gcp.genai.types.ThinkingConfig"
                          {:gcp.genai.types/ThinkingConfig schema})