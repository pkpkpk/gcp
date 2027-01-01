;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TuningExample
  {:doc
     "A single example for tuning. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.TuningExample"
   :gcp.dev/certification
     {:base-seed 1798637238526
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238526 :standard 1798637238527 :stress 1798637238528}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.529559251Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types TuningExample TuningExample$Builder]))

(declare from-edn to-edn)

(defn ^TuningExample from-edn
  [arg]
  (global/strict! :gcp.genai.types/TuningExample arg :from-edn)
  (let [builder (TuningExample/builder)]
    (when (some? (get arg :output)) (.output builder (get arg :output)))
    (when (some? (get arg :textInput))
      (.textInput builder (get arg :textInput)))
    (.build builder)))

(defn to-edn
  [^TuningExample arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.output arg)) (assoc :output
                                             (when (.isPresent (.output arg))
                                               (.get (.output arg))))
                (.isPresent (.textInput arg)) (assoc :textInput
                                                (when (.isPresent (.textInput
                                                                    arg))
                                                  (.get (.textInput arg)))))]
      (global/strict! :gcp.genai.types/TuningExample res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A single example for tuning. This data type is not supported in Gemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/TuningExample}
   [:output
    {:optional true,
     :getter-doc "Required. The expected model output.",
     :setter-doc
       "Setter for output.\n\n<p>output: Required. The expected model output."}
    [:string {:min 1, :gen/max 1}]]
   [:textInput
    {:optional true,
     :getter-doc "Optional. Text model input.",
     :setter-doc
       "Setter for textInput.\n\n<p>textInput: Optional. Text model input."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.TuningExample"
                          {:gcp.genai.types/TuningExample schema})