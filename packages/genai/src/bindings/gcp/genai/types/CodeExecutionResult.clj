;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CodeExecutionResult
  {:doc
     "Result of executing the ExecutableCode. Generated only when the `CodeExecution` tool is used."
   :file-git-sha "5716305543f07985b191b54882156a8385f35ea0"
   :fqcn "com.google.genai.types.CodeExecutionResult"
   :gcp.dev/certification
     {:base-seed 1797600578962
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600578962 :standard 1797600578963 :stress 1797600578964}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:29:39.791240798Z"}}
  (:require [gcp.genai.types.Outcome :as Outcome]
            [gcp.global :as global])
  (:import [com.google.genai.types CodeExecutionResult
            CodeExecutionResult$Builder]))

(declare from-edn to-edn)

(defn ^CodeExecutionResult from-edn
  [arg]
  (global/strict! :gcp.genai.types/CodeExecutionResult arg :from-edn)
  (let [builder (CodeExecutionResult/builder)]
    (when (some? (get arg :id)) (.id builder (get arg :id)))
    (when (some? (get arg :outcome))
      (.outcome builder (Outcome/from-edn (get arg :outcome))))
    (when (some? (get arg :output)) (.output builder (get arg :output)))
    (.build builder)))

(defn to-edn
  [^CodeExecutionResult arg]
  {:post [(global/strict! :gcp.genai.types/CodeExecutionResult % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.id arg)) (assoc :id
                               (when (.isPresent (.id arg)) (.get (.id arg))))
      (.isPresent (.outcome arg)) (assoc :outcome
                                    (when (.isPresent (.outcome arg))
                                      (Outcome/to-edn (.get (.outcome arg)))))
      (.isPresent (.output arg)) (assoc :output
                                   (when (.isPresent (.output arg))
                                     (.get (.output arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Result of executing the ExecutableCode. Generated only when the `CodeExecution` tool is used.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CodeExecutionResult}
   [:id
    {:optional true,
     :getter-doc
       "Optional. The identifier of the `ExecutableCode` part this result is for. Only populated if the\ncorresponding `ExecutableCode` has an id.",
     :setter-doc
       "Setter for id.\n\n<p>id: Optional. The identifier of the `ExecutableCode` part this result is for. Only\npopulated if the corresponding `ExecutableCode` has an id."}
    [:string {:min 1, :gen/max 1}]]
   [:outcome
    {:optional true,
     :getter-doc "Required. Outcome of the code execution.",
     :setter-doc
       "Setter for outcome.\n\n<p>outcome: Required. Outcome of the code execution."}
    :gcp.genai.types/Outcome]
   [:output
    {:optional true,
     :getter-doc
       "Optional. Contains stdout when code execution is successful, stderr or other description\notherwise.",
     :setter-doc
       "Setter for output.\n\n<p>output: Optional. Contains stdout when code execution is successful, stderr or other\ndescription otherwise."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.CodeExecutionResult"
                          {:gcp.genai.types/CodeExecutionResult schema})