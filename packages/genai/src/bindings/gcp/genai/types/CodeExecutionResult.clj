;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CodeExecutionResult
  {:doc
     "Result of executing the ExecutableCode. Generated only when the `CodeExecution` tool is used."
   :file-git-sha "5716305543f07985b191b54882156a8385f35ea0"
   :fqcn "com.google.genai.types.CodeExecutionResult"
   :gcp.dev/certification
     {:base-seed 1798637220694
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220694 :standard 1798637220695 :stress 1798637220696}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.699244379Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.id arg))
                  (assoc :id (when (.isPresent (.id arg)) (.get (.id arg))))
                (.isPresent (.outcome arg)) (assoc :outcome
                                              (when (.isPresent (.outcome arg))
                                                (Outcome/to-edn (.get (.outcome
                                                                        arg)))))
                (.isPresent (.output arg)) (assoc :output
                                             (when (.isPresent (.output arg))
                                               (.get (.output arg)))))]
      (global/strict! :gcp.genai.types/CodeExecutionResult res :to-edn)
      res)))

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