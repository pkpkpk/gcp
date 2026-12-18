;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TuningExample
  {:doc
     "A single example for tuning. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.TuningExample"
   :gcp.dev/certification
     {:base-seed 1797534608735
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534608735 :standard 1797534608736 :stress 1797534608737}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:09.671297708Z"}}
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
  {:post [(global/strict! :gcp.genai.types/TuningExample % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.output arg))
        (assoc :output (when (.isPresent (.output arg)) (.get (.output arg))))
      (.isPresent (.textInput arg)) (assoc :textInput
                                      (when (.isPresent (.textInput arg))
                                        (.get (.textInput arg)))))))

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