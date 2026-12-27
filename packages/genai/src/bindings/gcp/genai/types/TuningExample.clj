;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.TuningExample
  {:doc
     "A single example for tuning. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.TuningExample"
   :gcp.dev/certification
     {:base-seed 1798406168666
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406168666 :standard 1798406168667 :stress 1798406168668}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:11.375486216Z"}}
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